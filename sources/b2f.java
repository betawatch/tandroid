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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b2f extends ip6 {
    public static final vb4[] w = {i28.c};
    public static final iuf x = iuf.c;
    public final Context d;
    public final ynb e;
    public final ytf f;
    public final bza h;
    public boolean n;
    public boolean r;
    public ruf s;

    public b2f(wm7 wm7Var, ynb ynbVar, ytf ytfVar, bza bzaVar) {
        super((byte) 1);
        this.n = true;
        z6f.i(wm7Var, "MlKitContext can not be null");
        z6f.i(ynbVar, "SubjectSegmenterOptions can not be null");
        this.d = wm7Var.b();
        this.e = ynbVar;
        this.f = ytfVar;
        this.h = bzaVar;
    }

    @Override // kt2
    public final synchronized void d() {
        vuf tufVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((hn7) Tasks.await(new ne4(this.d, ne4.p, xo.g, z55.c).f(new jkf(w, (byte) 1)).addOnFailureListener(new old()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                i28.b(this.d, w);
                this.r = true;
            }
            i(skf.c, elapsedRealtime);
            throw new xm7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            ruf rufVar = this.s;
            if (rufVar == null) {
                IBinder b = tv3.c(this.d, tv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = uuf.a;
                if (b == null) {
                    tufVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    tufVar = queryLocalInterface instanceof vuf ? (vuf) queryLocalInterface : new tuf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                ez7 ez7Var = new ez7(this.d);
                this.e.getClass();
                ynb ynbVar = this.e;
                rufVar = ((tuf) tufVar).Z(ez7Var, new bvf(false, ynbVar.a, ynbVar.b, false, ynbVar.c));
                this.s = rufVar;
            }
            try {
                rufVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(rufVar.c);
                rufVar.V(obtain, 1);
                i(skf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                i(skf.d, elapsedRealtime);
                throw new xm7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(skf.f, elapsedRealtime);
            throw new xm7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // kt2
    public final synchronized void e() {
        try {
            try {
                ruf rufVar = this.s;
                if (rufVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(rufVar.c);
                    rufVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            ytf ytfVar = this.f;
            vkf vkfVar = vkf.R4;
            ytfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (ytfVar.d(vkfVar, elapsedRealtime)) {
                ytfVar.i.put(vkfVar, Long.valueOf(elapsedRealtime));
                eh4 eh4Var = new eh4();
                eh4Var.c = bkf.b;
                c4c.c(1, new re1(ytfVar, new oy(eh4Var, 0), vkfVar, ytfVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // ip6
    public final Object h(qw5 qw5Var) {
        wnb wnbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ruf rufVar = this.s;
            z6f.h(rufVar);
            luf lufVar = new luf(-1, qw5Var.b, qw5Var.c, SystemClock.elapsedRealtime(), g8e.a(qw5Var.d));
            Bitmap bitmap = qw5Var.a;
            z6f.h(bitmap);
            try {
                zuf Z = rufVar.Z(new ez7(bitmap), lufVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        xuf xufVar = (xuf) obj;
                        float[] fArr = xufVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new vnb(xufVar.b, xufVar.c, xufVar.d, xufVar.e, xufVar.f));
                    }
                }
                j(skf.b, elapsedRealtime, this.n, qw5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                wnbVar = new wnb(arrayList);
            } catch (RemoteException e) {
                j(skf.e, elapsedRealtime, this.n, qw5Var, null);
                throw new xm7("Failed to run thin subject segmenter.", e);
            }
        }
        return wnbVar;
    }

    public final void i(skf skfVar, long j) {
        this.f.b(new t30(j, this, skfVar), vkf.P4);
    }

    public final void j(skf skfVar, long j, boolean z, qw5 qw5Var, zuf zufVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new btc(this, elapsedRealtime, skfVar, z, qw5Var, zufVar), vkf.Q4);
        pxd pxdVar = new pxd((byte) 6);
        pxdVar.d = this.e.a();
        pxdVar.b = skfVar;
        pxdVar.c = Boolean.valueOf(z);
        p7e p7eVar = new p7e(pxdVar);
        vkf vkfVar = vkf.b;
        c4c.c(1, new ajf(this.f, p7eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        bza bzaVar = this.h;
        short s = skfVar.a;
        synchronized (bzaVar) {
            AtomicLong atomicLong = (AtomicLong) bzaVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) bzaVar.c).get() > 1800000) {
                ((ne4) bzaVar.b).i(new fub(0, Arrays.asList(new om7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2((Object) bzaVar, elapsedRealtime2, (byte) 13));
            }
        }
    }
}
