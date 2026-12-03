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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cye extends qm6 {
    public static final ab4[] w = {wy7.c};
    public static final jqf x = jqf.c;
    public final Context d;
    public final zjb e;
    public final zpf f;
    public final pib h;
    public boolean n;
    public boolean r;
    public sqf s;

    public cye(ok7 ok7Var, zjb zjbVar, zpf zpfVar, pib pibVar) {
        super((byte) 1);
        this.n = true;
        u2f.i(ok7Var, "MlKitContext can not be null");
        u2f.i(zjbVar, "SubjectSegmenterOptions can not be null");
        this.d = ok7Var.b();
        this.e = zjbVar;
        this.f = zpfVar;
        this.h = pibVar;
    }

    @Override // ps2
    public final synchronized void d() {
        wqf uqfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((zk7) Tasks.await(new id4(this.d, id4.p, jo.g, p35.c).f(new lgf(w, (byte) 1)).addOnFailureListener(new ohd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                wy7.b(this.d, w);
                this.r = true;
            }
            i(ugf.c, elapsedRealtime);
            throw new pk7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            sqf sqfVar = this.s;
            if (sqfVar == null) {
                IBinder b = xu3.c(this.d, xu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = vqf.a;
                if (b == null) {
                    uqfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    uqfVar = queryLocalInterface instanceof wqf ? (wqf) queryLocalInterface : new uqf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                yv7 yv7Var = new yv7(this.d);
                this.e.getClass();
                zjb zjbVar = this.e;
                sqfVar = ((uqf) uqfVar).Z(yv7Var, new crf(false, zjbVar.a, zjbVar.b, false, zjbVar.c));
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
                throw new pk7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(ugf.f, elapsedRealtime);
            throw new pk7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // ps2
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
                yf4 yf4Var = new yf4();
                yf4Var.c = dgf.b;
                ttb.c(1, new de1(zpfVar, new dy(yf4Var, 0), xgfVar, zpfVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // qm6
    public final Object h(cu5 cu5Var) {
        xjb xjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sqf sqfVar = this.s;
            u2f.h(sqfVar);
            mqf mqfVar = new mqf(-1, cu5Var.b, cu5Var.c, SystemClock.elapsedRealtime(), p3e.a(cu5Var.d));
            Bitmap bitmap = cu5Var.a;
            u2f.h(bitmap);
            try {
                arf Z = sqfVar.Z(new yv7(bitmap), mqfVar);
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
                        arrayList.add(new wjb(yqfVar.b, yqfVar.c, yqfVar.d, yqfVar.e, yqfVar.f));
                    }
                }
                j(ugf.b, elapsedRealtime, this.n, cu5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                xjbVar = new xjb(arrayList);
            } catch (RemoteException e) {
                j(ugf.e, elapsedRealtime, this.n, cu5Var, null);
                throw new pk7("Failed to run thin subject segmenter.", e);
            }
        }
        return xjbVar;
    }

    public final void i(ugf ugfVar, long j) {
        this.f.b(new j30(j, this, ugfVar), xgf.P4);
    }

    public final void j(ugf ugfVar, long j, boolean z, cu5 cu5Var, arf arfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new cpc(this, elapsedRealtime, ugfVar, z, cu5Var, arfVar), xgf.Q4);
        myd mydVar = new myd((byte) 4);
        mydVar.d = this.e.a();
        mydVar.b = ugfVar;
        mydVar.c = Boolean.valueOf(z);
        q3e q3eVar = new q3e(mydVar);
        xgf xgfVar = xgf.b;
        ttb.c(1, new bff(this.f, q3eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        pib pibVar = this.h;
        short s = ugfVar.a;
        synchronized (pibVar) {
            AtomicLong atomicLong = (AtomicLong) pibVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) pibVar.c).get() > 1800000) {
                ((id4) pibVar.b).i(new fqb(0, Arrays.asList(new gk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2((Object) pibVar, elapsedRealtime2, (byte) 12));
            }
        }
    }
}
