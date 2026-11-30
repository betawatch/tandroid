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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cwe extends zk6 {
    public static final l94[] k = {cx7.c};
    public static final hof l = hof.c;
    public final Context d;
    public final bib e;
    public final xnf f;
    public final ylc g;
    public boolean h = true;
    public boolean i;
    public qof j;

    public cwe(ui7 ui7Var, bib bibVar, xnf xnfVar, ylc ylcVar) {
        r0f.i(ui7Var, "MlKitContext can not be null");
        r0f.i(bibVar, "SubjectSegmenterOptions can not be null");
        this.d = ui7Var.b();
        this.e = bibVar;
        this.f = xnfVar;
        this.g = ylcVar;
    }

    @Override // dj7
    public final synchronized void b() {
        uof sofVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((gj7) Tasks.await(new sb4(this.d, sb4.p, wn.g, x15.c).f(new jef(k, (byte) 1)).addOnFailureListener(new mfd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                cx7.b(this.d, k);
                this.i = true;
            }
            f(sef.c, elapsedRealtime);
            throw new vi7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            qof qofVar = this.j;
            if (qofVar == null) {
                IBinder b = jt3.c(this.d, jt3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = tof.a;
                if (b == null) {
                    sofVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    sofVar = queryLocalInterface instanceof uof ? (uof) queryLocalInterface : new sof(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                eu7 eu7Var = new eu7(this.d);
                this.e.getClass();
                bib bibVar = this.e;
                qofVar = ((sof) sofVar).Z(eu7Var, new apf(false, bibVar.a, bibVar.b, false, bibVar.c));
                this.j = qofVar;
            }
            try {
                qofVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qofVar.c);
                qofVar.V(obtain, 1);
                f(sef.b, elapsedRealtime);
            } catch (RemoteException e2) {
                f(sef.d, elapsedRealtime);
                throw new vi7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(sef.f, elapsedRealtime);
            throw new vi7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // dj7
    public final synchronized void c() {
        try {
            try {
                qof qofVar = this.j;
                if (qofVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(qofVar.c);
                    qofVar.V(obtain, 2);
                }
                this.j = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.h = true;
            xnf xnfVar = this.f;
            vef vefVar = vef.R4;
            xnfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (xnfVar.d(vefVar, elapsedRealtime)) {
                xnfVar.i.put(vefVar, Long.valueOf(elapsedRealtime));
                ie4 ie4Var = new ie4();
                ie4Var.c = bef.b;
                irb.c(1, new fd1(xnfVar, new qx(ie4Var, 0), vefVar, xnfVar.c(), (byte) 4));
            }
        } finally {
            this.j = null;
        }
    }

    @Override // zk6
    public final Object e(ms5 ms5Var) {
        zhb zhbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qof qofVar = this.j;
            r0f.h(qofVar);
            kof kofVar = new kof(-1, ms5Var.b, ms5Var.c, SystemClock.elapsedRealtime(), j1e.a(ms5Var.d));
            Bitmap bitmap = ms5Var.a;
            r0f.h(bitmap);
            try {
                yof Z = qofVar.Z(new eu7(bitmap), kofVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        wof wofVar = (wof) obj;
                        float[] fArr = wofVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new yhb(wofVar.b, wofVar.c, wofVar.d, wofVar.e, wofVar.f));
                    }
                }
                g(sef.b, elapsedRealtime, this.h, ms5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                zhbVar = new zhb(arrayList);
            } catch (RemoteException e) {
                g(sef.e, elapsedRealtime, this.h, ms5Var, null);
                throw new vi7("Failed to run thin subject segmenter.", e);
            }
        }
        return zhbVar;
    }

    public final void f(sef sefVar, long j) {
        this.f.b(new m20(j, this, sefVar), vef.P4);
    }

    public final void g(sef sefVar, long j, boolean z, ms5 ms5Var, yof yofVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new anc(this, elapsedRealtime, sefVar, z, ms5Var, yofVar), vef.Q4);
        jwd jwdVar = new jwd((byte) 4);
        jwdVar.d = this.e.a();
        jwdVar.b = sefVar;
        jwdVar.c = Boolean.valueOf(z);
        o1e o1eVar = new o1e(jwdVar);
        vef vefVar = vef.b;
        irb.c(1, new zcf(this.f, o1eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        ylc ylcVar = this.g;
        short s = sefVar.a;
        synchronized (ylcVar) {
            AtomicLong atomicLong = (AtomicLong) ylcVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) ylcVar.c).get() > 1800000) {
                ((sb4) ylcVar.b).i(new fob(0, Arrays.asList(new mi7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ih2((Object) ylcVar, elapsedRealtime2, (byte) 11));
            }
        }
    }
}
