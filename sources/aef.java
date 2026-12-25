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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aef extends aw6 {
    public static final ng4[] w = {s98.c};
    public static final fo2 x = fo2.c;
    public final Context d;
    public final gxb e;
    public final v5g f;
    public final t7b h;
    public boolean n;
    public boolean r;
    public o6g s;

    public aef(rt7 rt7Var, gxb gxbVar, v5g v5gVar, t7b t7bVar) {
        super((byte) 1);
        this.n = true;
        rjf.i(rt7Var, "MlKitContext can not be null");
        rjf.i(gxbVar, "SubjectSegmenterOptions can not be null");
        this.d = rt7Var.b();
        this.e = gxbVar;
        this.f = v5gVar;
        this.h = t7bVar;
    }

    @Override // qv2
    public final synchronized void h() {
        s6g q6gVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((cu7) Tasks.await(new fj4(this.d, fj4.p, yp.g, xb5.c).f(new iwf(w, (byte) 1)).addOnFailureListener(new tad()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                s98.b(this.d, w);
                this.r = true;
            }
            v(rwf.c, elapsedRealtime);
            throw new st7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            o6g o6gVar = this.s;
            if (o6gVar == null) {
                IBinder b = pz3.c(this.d, pz3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = r6g.a;
                if (b == null) {
                    q6gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    q6gVar = queryLocalInterface instanceof s6g ? (s6g) queryLocalInterface : new q6g(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                m68 m68Var = new m68(this.d);
                this.e.getClass();
                gxb gxbVar = this.e;
                o6gVar = ((q6g) q6gVar).Z(m68Var, new y6g(false, gxbVar.a, gxbVar.b, false, gxbVar.c));
                this.s = o6gVar;
            }
            try {
                o6gVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(o6gVar.c);
                o6gVar.V(obtain, 1);
                v(rwf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                v(rwf.d, elapsedRealtime);
                throw new st7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(rwf.f, elapsedRealtime);
            throw new st7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // qv2
    public final synchronized void l() {
        try {
            try {
                o6g o6gVar = this.s;
                if (o6gVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(o6gVar.c);
                    o6gVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            v5g v5gVar = this.f;
            uwf uwfVar = uwf.U4;
            v5gVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (v5gVar.d(uwfVar, elapsedRealtime)) {
                v5gVar.i.put(uwfVar, Long.valueOf(elapsedRealtime));
                ehc ehcVar = new ehc((byte) 4);
                ehcVar.d = awf.b;
                u9e.a(1, new gg1(v5gVar, new tz(ehcVar, 0), uwfVar, v5gVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // aw6
    public final Object u(t26 t26Var) {
        exb exbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            o6g o6gVar = this.s;
            rjf.h(o6gVar);
            i6g i6gVar = new i6g(-1, t26Var.b, t26Var.c, SystemClock.elapsedRealtime(), xqe.a(t26Var.d));
            Bitmap bitmap = t26Var.a;
            rjf.h(bitmap);
            try {
                w6g Z = o6gVar.Z(new m68(bitmap), i6gVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        u6g u6gVar = (u6g) obj;
                        float[] fArr = u6gVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new dxb(u6gVar.b, u6gVar.c, u6gVar.d, u6gVar.e, u6gVar.f));
                    }
                }
                w(rwf.b, elapsedRealtime, this.n, t26Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                exbVar = new exb(arrayList);
            } catch (RemoteException e) {
                w(rwf.e, elapsedRealtime, this.n, t26Var, null);
                throw new st7("Failed to run thin subject segmenter.", e);
            }
        }
        return exbVar;
    }

    public final void v(rwf rwfVar, long j) {
        this.f.b(new e50(j, this, rwfVar), uwf.S4);
    }

    public final void w(rwf rwfVar, long j, boolean z, t26 t26Var, w6g w6gVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new u4d(this, elapsedRealtime, rwfVar, z, t26Var, w6gVar), uwf.T4);
        x3e x3eVar = new x3e((byte) 10);
        x3eVar.d = this.e.a();
        x3eVar.b = rwfVar;
        x3eVar.c = Boolean.valueOf(z);
        qje qjeVar = new qje(x3eVar);
        uwf uwfVar = uwf.b;
        u9e.a(1, new yuf(this.f, qjeVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        t7b t7bVar = this.h;
        short s = rwfVar.a;
        synchronized (t7bVar) {
            AtomicLong atomicLong = (AtomicLong) t7bVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) t7bVar.c).get() > 1800000) {
                ((fj4) t7bVar.b).i(new k3c(0, Arrays.asList(new jt7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new nl2((Object) t7bVar, elapsedRealtime2, (byte) 15));
            }
        }
    }
}
