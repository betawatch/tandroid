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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p2f extends np6 {
    public static final yb4[] w = {q28.c};
    public static final wuf x = wuf.c;
    public final Context d;
    public final kob e;
    public final muf f;
    public final ugc h;
    public boolean n;
    public boolean r;
    public fvf s;

    public p2f(cn7 cn7Var, kob kobVar, muf mufVar, ugc ugcVar) {
        super((byte) 1);
        this.n = true;
        n7f.i(cn7Var, "MlKitContext can not be null");
        n7f.i(kobVar, "SubjectSegmenterOptions can not be null");
        this.d = cn7Var.b();
        this.e = kobVar;
        this.f = mufVar;
        this.h = ugcVar;
    }

    @Override // kt2
    public final synchronized void d() {
        jvf hvfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((nn7) Tasks.await(new qe4(this.d, qe4.p, xo.g, e65.c).f(new xkf(w, (byte) 1)).addOnFailureListener(new bmd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                q28.b(this.d, w);
                this.r = true;
            }
            i(glf.c, elapsedRealtime);
            throw new dn7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            fvf fvfVar = this.s;
            if (fvfVar == null) {
                IBinder b = wv3.c(this.d, wv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = ivf.a;
                if (b == null) {
                    hvfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    hvfVar = queryLocalInterface instanceof jvf ? (jvf) queryLocalInterface : new hvf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                kz7 kz7Var = new kz7(this.d);
                this.e.getClass();
                kob kobVar = this.e;
                fvfVar = ((hvf) hvfVar).Z(kz7Var, new pvf(false, kobVar.a, kobVar.b, false, kobVar.c));
                this.s = fvfVar;
            }
            try {
                fvfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(fvfVar.c);
                fvfVar.V(obtain, 1);
                i(glf.b, elapsedRealtime);
            } catch (RemoteException e2) {
                i(glf.d, elapsedRealtime);
                throw new dn7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(glf.f, elapsedRealtime);
            throw new dn7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // kt2
    public final synchronized void e() {
        try {
            try {
                fvf fvfVar = this.s;
                if (fvfVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(fvfVar.c);
                    fvfVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            muf mufVar = this.f;
            jlf jlfVar = jlf.R4;
            mufVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (mufVar.d(jlfVar, elapsedRealtime)) {
                mufVar.i.put(jlfVar, Long.valueOf(elapsedRealtime));
                hh4 hh4Var = new hh4();
                hh4Var.c = pkf.b;
                n4c.c(1, new re1(mufVar, new oy(hh4Var, 0), jlfVar, mufVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // np6
    public final Object h(vw5 vw5Var) {
        iob iobVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            fvf fvfVar = this.s;
            n7f.h(fvfVar);
            zuf zufVar = new zuf(-1, vw5Var.b, vw5Var.c, SystemClock.elapsedRealtime(), u8e.a(vw5Var.d));
            Bitmap bitmap = vw5Var.a;
            n7f.h(bitmap);
            try {
                nvf Z = fvfVar.Z(new kz7(bitmap), zufVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        lvf lvfVar = (lvf) obj;
                        float[] fArr = lvfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new hob(lvfVar.b, lvfVar.c, lvfVar.d, lvfVar.e, lvfVar.f));
                    }
                }
                j(glf.b, elapsedRealtime, this.n, vw5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                iobVar = new iob(arrayList);
            } catch (RemoteException e) {
                j(glf.e, elapsedRealtime, this.n, vw5Var, null);
                throw new dn7("Failed to run thin subject segmenter.", e);
            }
        }
        return iobVar;
    }

    public final void i(glf glfVar, long j) {
        this.f.b(new t30(j, this, glfVar), jlf.P4);
    }

    public final void j(glf glfVar, long j, boolean z, vw5 vw5Var, nvf nvfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new ntc(this, elapsedRealtime, glfVar, z, vw5Var, nvfVar), jlf.Q4);
        dyd dydVar = new dyd((byte) 6);
        dydVar.d = this.e.a();
        dydVar.b = glfVar;
        dydVar.c = Boolean.valueOf(z);
        d8e d8eVar = new d8e(dydVar);
        jlf jlfVar = jlf.b;
        n4c.c(1, new ojf(this.f, d8eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        ugc ugcVar = this.h;
        short s = glfVar.a;
        synchronized (ugcVar) {
            AtomicLong atomicLong = (AtomicLong) ugcVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) ugcVar.c).get() > 1800000) {
                ((qe4) ugcVar.b).i(new qub(0, Arrays.asList(new um7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2((Object) ugcVar, elapsedRealtime2, (byte) 13));
            }
        }
    }
}
