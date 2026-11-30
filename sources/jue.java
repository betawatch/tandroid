// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jue extends vj6 {
    public static final j94[] k = {vv7.c};
    public static final pmf l = pmf.c;
    public final Context d;
    public final ugb e;
    public final fmf f;
    public final qkc g;
    public boolean h = true;
    public boolean i;
    public ymf j;

    public jue(rh7 rh7Var, ugb ugbVar, fmf fmfVar, qkc qkcVar) {
        vye.i(rh7Var, "MlKitContext can not be null");
        vye.i(ugbVar, "SubjectSegmenterOptions can not be null");
        this.d = rh7Var.b();
        this.e = ugbVar;
        this.f = fmfVar;
        this.g = qkcVar;
    }

    @Override // ai7
    public final synchronized void b() {
        cnf anfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((di7) Tasks.await(new mb4(this.d, mb4.p, vn.g, d15.c).f(new rcf(k, (byte) 1)).addOnFailureListener(new udd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                vv7.b(this.d, k);
                this.i = true;
            }
            f(adf.c, elapsedRealtime);
            throw new sh7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            ymf ymfVar = this.j;
            if (ymfVar == null) {
                IBinder b = ft3.c(this.d, ft3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = bnf.a;
                if (b == null) {
                    anfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    anfVar = queryLocalInterface instanceof cnf ? (cnf) queryLocalInterface : new anf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                ws7 ws7Var = new ws7(this.d);
                this.e.getClass();
                ugb ugbVar = this.e;
                ymfVar = ((anf) anfVar).Z(ws7Var, new inf(false, ugbVar.a, ugbVar.b, false, ugbVar.c));
                this.j = ymfVar;
            }
            try {
                ymfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ymfVar.c);
                ymfVar.V(obtain, 1);
                f(adf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                f(adf.d, elapsedRealtime);
                throw new sh7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(adf.f, elapsedRealtime);
            throw new sh7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // ai7
    public final synchronized void c() {
        try {
            try {
                ymf ymfVar = this.j;
                if (ymfVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(ymfVar.c);
                    ymfVar.V(obtain, 2);
                }
                this.j = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.h = true;
            fmf fmfVar = this.f;
            ddf ddfVar = ddf.R4;
            fmfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (fmfVar.d(ddfVar, elapsedRealtime)) {
                fmfVar.i.put(ddfVar, Long.valueOf(elapsedRealtime));
                f0c f0cVar = new f0c();
                f0cVar.c = jcf.b;
                mqb.c(1, new fd1(fmfVar, new qx(f0cVar, 0), ddfVar, fmfVar.c(), (byte) 4));
            }
        } finally {
            this.j = null;
        }
    }

    @Override // vj6
    public final Object e(ir5 ir5Var) {
        sgb sgbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ymf ymfVar = this.j;
            vye.h(ymfVar);
            smf smfVar = new smf(-1, ir5Var.b, ir5Var.c, SystemClock.elapsedRealtime(), izd.a(ir5Var.d));
            Bitmap bitmap = ir5Var.a;
            vye.h(bitmap);
            try {
                gnf Z = ymfVar.Z(new ws7(bitmap), smfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        enf enfVar = (enf) obj;
                        float[] fArr = enfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new rgb(enfVar.b, enfVar.c, enfVar.d, enfVar.e, enfVar.f));
                    }
                }
                g(adf.b, elapsedRealtime, this.h, ir5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                sgbVar = new sgb(arrayList);
            } catch (RemoteException e) {
                g(adf.e, elapsedRealtime, this.h, ir5Var, null);
                throw new sh7("Failed to run thin subject segmenter.", e);
            }
        }
        return sgbVar;
    }

    public final void f(adf adfVar, long j) {
        this.f.b(new m20(j, this, adfVar), ddf.P4);
    }

    public final void g(adf adfVar, long j, boolean z, ir5 ir5Var, gnf gnfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new slc(this, elapsedRealtime, adfVar, z, ir5Var, gnfVar), ddf.Q4);
        ewd ewdVar = new ewd((byte) 3);
        ewdVar.d = this.e.a();
        ewdVar.b = adfVar;
        ewdVar.c = Boolean.valueOf(z);
        vzd vzdVar = new vzd(ewdVar);
        ddf ddfVar = ddf.b;
        mqb.c(1, new hbf(this.f, vzdVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qkc qkcVar = this.g;
        short s = adfVar.a;
        synchronized (qkcVar) {
            AtomicLong atomicLong = (AtomicLong) qkcVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) qkcVar.c).get() > 1800000) {
                ((mb4) qkcVar.b).i(new xmb(0, Arrays.asList(new jh7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2((Object) qkcVar, elapsedRealtime2, (byte) 12));
            }
        }
    }
}
