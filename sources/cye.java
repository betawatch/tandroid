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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cye extends sm6 {
    public static final bb4[] w = {xy7.c};
    public static final jqf x = jqf.c;
    public final Context d;
    public final akb e;
    public final zpf f;
    public final qib h;
    public boolean n;
    public boolean r;
    public sqf s;

    public cye(pk7 pk7Var, akb akbVar, zpf zpfVar, qib qibVar) {
        super((byte) 1);
        this.n = true;
        u2f.i(pk7Var, "MlKitContext can not be null");
        u2f.i(akbVar, "SubjectSegmenterOptions can not be null");
        this.d = pk7Var.b();
        this.e = akbVar;
        this.f = zpfVar;
        this.h = qibVar;
    }

    @Override // qs2
    public final synchronized void d() {
        wqf uqfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((al7) Tasks.await(new jd4(this.d, jd4.p, ko.g, r35.c).f(new lgf(w, (byte) 1)).addOnFailureListener(new ohd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                xy7.b(this.d, w);
                this.r = true;
            }
            i(ugf.c, elapsedRealtime);
            throw new qk7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            sqf sqfVar = this.s;
            if (sqfVar == null) {
                IBinder b = yu3.c(this.d, yu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = vqf.a;
                if (b == null) {
                    uqfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    uqfVar = queryLocalInterface instanceof wqf ? (wqf) queryLocalInterface : new uqf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                zv7 zv7Var = new zv7(this.d);
                this.e.getClass();
                akb akbVar = this.e;
                sqfVar = ((uqf) uqfVar).Z(zv7Var, new crf(false, akbVar.a, akbVar.b, false, akbVar.c));
                this.s = sqfVar;
            }
            try {
                sqfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(sqfVar.c);
                sqfVar.V(obtain, 1);
                i(ugf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                i(ugf.d, elapsedRealtime);
                throw new qk7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(ugf.f, elapsedRealtime);
            throw new qk7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // qs2
    public final synchronized void e() {
        try {
            try {
                sqf sqfVar = this.s;
                if (sqfVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(sqfVar.c);
                    sqfVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            zpf zpfVar = this.f;
            xgf xgfVar = xgf.R4;
            zpfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (zpfVar.d(xgfVar, elapsedRealtime)) {
                zpfVar.i.put(xgfVar, Long.valueOf(elapsedRealtime));
                ag4 ag4Var = new ag4();
                ag4Var.c = dgf.b;
                zzb.c(1, new ee1(zpfVar, new ey(ag4Var, 0), xgfVar, zpfVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // sm6
    public final Object h(eu5 eu5Var) {
        yjb yjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sqf sqfVar = this.s;
            u2f.h(sqfVar);
            mqf mqfVar = new mqf(-1, eu5Var.b, eu5Var.c, SystemClock.elapsedRealtime(), p3e.a(eu5Var.d));
            Bitmap bitmap = eu5Var.a;
            u2f.h(bitmap);
            try {
                arf Z = sqfVar.Z(new zv7(bitmap), mqfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        yqf yqfVar = (yqf) obj;
                        float[] fArr = yqfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new xjb(yqfVar.b, yqfVar.c, yqfVar.d, yqfVar.e, yqfVar.f));
                    }
                }
                j(ugf.b, elapsedRealtime, this.n, eu5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                yjbVar = new yjb(arrayList);
            } catch (RemoteException e) {
                j(ugf.e, elapsedRealtime, this.n, eu5Var, null);
                throw new qk7("Failed to run thin subject segmenter.", e);
            }
        }
        return yjbVar;
    }

    public final void i(ugf ugfVar, long j) {
        this.f.b(new k30(j, this, ugfVar), xgf.P4);
    }

    public final void j(ugf ugfVar, long j, boolean z, eu5 eu5Var, arf arfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new dpc(this, elapsedRealtime, ugfVar, z, eu5Var, arfVar), xgf.Q4);
        myd mydVar = new myd((byte) 4);
        mydVar.d = this.e.a();
        mydVar.b = ugfVar;
        mydVar.c = Boolean.valueOf(z);
        q3e q3eVar = new q3e(mydVar);
        xgf xgfVar = xgf.b;
        zzb.c(1, new bff(this.f, q3eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qib qibVar = this.h;
        short s = ugfVar.a;
        synchronized (qibVar) {
            AtomicLong atomicLong = (AtomicLong) qibVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) qibVar.c).get() > 1800000) {
                ((jd4) qibVar.b).i(new gqb(0, Arrays.asList(new hk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pi2((Object) qibVar, elapsedRealtime2, (byte) 12));
            }
        }
    }
}
