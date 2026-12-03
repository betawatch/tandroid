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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dye extends rm6 {
    public static final bb4[] w = {xy7.c};
    public static final kqf x = kqf.c;
    public final Context d;
    public final akb e;
    public final aqf f;
    public final qib h;
    public boolean n;
    public boolean r;
    public tqf s;

    public dye(pk7 pk7Var, akb akbVar, aqf aqfVar, qib qibVar) {
        super((byte) 1);
        this.n = true;
        v2f.i(pk7Var, "MlKitContext can not be null");
        v2f.i(akbVar, "SubjectSegmenterOptions can not be null");
        this.d = pk7Var.b();
        this.e = akbVar;
        this.f = aqfVar;
        this.h = qibVar;
    }

    @Override // ps2
    public final synchronized void d() {
        xqf vqfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((al7) Tasks.await(new jd4(this.d, jd4.p, jo.g, q35.c).f(new mgf(w, (byte) 1)).addOnFailureListener(new phd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                xy7.b(this.d, w);
                this.r = true;
            }
            i(vgf.c, elapsedRealtime);
            throw new qk7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            tqf tqfVar = this.s;
            if (tqfVar == null) {
                IBinder b = xu3.c(this.d, xu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = wqf.a;
                if (b == null) {
                    vqfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    vqfVar = queryLocalInterface instanceof xqf ? (xqf) queryLocalInterface : new vqf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                zv7 zv7Var = new zv7(this.d);
                this.e.getClass();
                akb akbVar = this.e;
                tqfVar = ((vqf) vqfVar).Z(zv7Var, new drf(false, akbVar.a, akbVar.b, false, akbVar.c));
                this.s = tqfVar;
            }
            try {
                tqfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tqfVar.c);
                tqfVar.V(obtain, 1);
                i(vgf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                i(vgf.d, elapsedRealtime);
                throw new qk7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(vgf.f, elapsedRealtime);
            throw new qk7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // ps2
    public final synchronized void e() {
        try {
            try {
                tqf tqfVar = this.s;
                if (tqfVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(tqfVar.c);
                    tqfVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            aqf aqfVar = this.f;
            ygf ygfVar = ygf.R4;
            aqfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (aqfVar.d(ygfVar, elapsedRealtime)) {
                aqfVar.i.put(ygfVar, Long.valueOf(elapsedRealtime));
                zf4 zf4Var = new zf4();
                zf4Var.c = egf.b;
                utb.c(1, new de1(aqfVar, new dy(zf4Var, 0), ygfVar, aqfVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // rm6
    public final Object h(du5 du5Var) {
        yjb yjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            tqf tqfVar = this.s;
            v2f.h(tqfVar);
            nqf nqfVar = new nqf(-1, du5Var.b, du5Var.c, SystemClock.elapsedRealtime(), q3e.a(du5Var.d));
            Bitmap bitmap = du5Var.a;
            v2f.h(bitmap);
            try {
                brf Z = tqfVar.Z(new zv7(bitmap), nqfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        zqf zqfVar = (zqf) obj;
                        float[] fArr = zqfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new xjb(zqfVar.b, zqfVar.c, zqfVar.d, zqfVar.e, zqfVar.f));
                    }
                }
                j(vgf.b, elapsedRealtime, this.n, du5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                yjbVar = new yjb(arrayList);
            } catch (RemoteException e) {
                j(vgf.e, elapsedRealtime, this.n, du5Var, null);
                throw new qk7("Failed to run thin subject segmenter.", e);
            }
        }
        return yjbVar;
    }

    public final void i(vgf vgfVar, long j) {
        this.f.b(new j30(j, this, vgfVar), ygf.P4);
    }

    public final void j(vgf vgfVar, long j, boolean z, du5 du5Var, brf brfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new dpc(this, elapsedRealtime, vgfVar, z, du5Var, brfVar), ygf.Q4);
        nyd nydVar = new nyd((byte) 4);
        nydVar.d = this.e.a();
        nydVar.b = vgfVar;
        nydVar.c = Boolean.valueOf(z);
        r3e r3eVar = new r3e(nydVar);
        ygf ygfVar = ygf.b;
        utb.c(1, new cff(this.f, r3eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qib qibVar = this.h;
        short s = vgfVar.a;
        synchronized (qibVar) {
            AtomicLong atomicLong = (AtomicLong) qibVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) qibVar.c).get() > 1800000) {
                ((jd4) qibVar.b).i(new gqb(0, Arrays.asList(new hk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2((Object) qibVar, elapsedRealtime2, (byte) 12));
            }
        }
    }
}
