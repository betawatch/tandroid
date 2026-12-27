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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class axg extends uv6 {
    public static final hg4[] w = {n98.c};
    public static final yn2 x = yn2.c;
    public final Context d;
    public final zwb e;
    public final woh f;
    public final m7b h;
    public boolean n;
    public boolean r;
    public pph s;

    public axg(nt7 nt7Var, zwb zwbVar, woh wohVar, m7b m7bVar) {
        super((byte) 1);
        this.n = true;
        t2h.i(nt7Var, "MlKitContext can not be null");
        t2h.i(zwbVar, "SubjectSegmenterOptions can not be null");
        this.d = nt7Var.b();
        this.e = zwbVar;
        this.f = wohVar;
        this.h = m7bVar;
    }

    @Override // jv2
    public final synchronized void h() {
        tph rphVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((yt7) Tasks.await(new zi4(this.d, zi4.p, wp.g, tb5.c).f(new ifh(w, (byte) 1)).addOnFailureListener(new wte()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                n98.b(this.d, w);
                this.r = true;
            }
            v(rfh.c, elapsedRealtime);
            throw new ot7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            pph pphVar = this.s;
            if (pphVar == null) {
                IBinder b = kz3.c(this.d, kz3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = sph.a;
                if (b == null) {
                    rphVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    rphVar = queryLocalInterface instanceof tph ? (tph) queryLocalInterface : new rph(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                h68 h68Var = new h68(this.d);
                this.e.getClass();
                zwb zwbVar = this.e;
                pphVar = ((rph) rphVar).Z(h68Var, new zph(false, zwbVar.a, zwbVar.b, false, zwbVar.c));
                this.s = pphVar;
            }
            try {
                pphVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(pphVar.c);
                pphVar.V(obtain, 1);
                v(rfh.b, elapsedRealtime);
            } catch (RemoteException e2) {
                v(rfh.d, elapsedRealtime);
                throw new ot7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(rfh.f, elapsedRealtime);
            throw new ot7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // jv2
    public final synchronized void l() {
        try {
            try {
                pph pphVar = this.s;
                if (pphVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(pphVar.c);
                    pphVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            woh wohVar = this.f;
            ufh ufhVar = ufh.U4;
            wohVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (wohVar.d(ufhVar, elapsedRealtime)) {
                wohVar.i.put(ufhVar, Long.valueOf(elapsedRealtime));
                f0e f0eVar = new f0e((byte) 4);
                f0eVar.d = afh.b;
                vsf.a(1, new bg1(wohVar, new rz(f0eVar, 0), ufhVar, wohVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // uv6
    public final Object u(n26 n26Var) {
        xwb xwbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            pph pphVar = this.s;
            t2h.h(pphVar);
            jph jphVar = new jph(-1, n26Var.b, n26Var.c, SystemClock.elapsedRealtime(), bjg.a(n26Var.d));
            Bitmap bitmap = n26Var.a;
            t2h.h(bitmap);
            try {
                xph Z = pphVar.Z(new h68(bitmap), jphVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        vph vphVar = (vph) obj;
                        float[] fArr = vphVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new wwb(vphVar.b, vphVar.c, vphVar.d, vphVar.e, vphVar.f));
                    }
                }
                w(rfh.b, elapsedRealtime, this.n, n26Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                xwbVar = new xwb(arrayList);
            } catch (RemoteException e) {
                w(rfh.e, elapsedRealtime, this.n, n26Var, null);
                throw new ot7("Failed to run thin subject segmenter.", e);
            }
        }
        return xwbVar;
    }

    public final void v(rfh rfhVar, long j) {
        this.f.b(new c50(j, this, rfhVar), ufh.S4);
    }

    public final void w(rfh rfhVar, long j, boolean z, n26 n26Var, xph xphVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new wne(this, elapsedRealtime, rfhVar, z, n26Var, xphVar), ufh.T4);
        ymf ymfVar = new ymf((byte) 10);
        ymfVar.d = this.e.a();
        ymfVar.b = rfhVar;
        ymfVar.c = Boolean.valueOf(z);
        q2g q2gVar = new q2g(ymfVar);
        ufh ufhVar = ufh.b;
        vsf.a(1, new ydh(this.f, q2gVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        m7b m7bVar = this.h;
        short s = rfhVar.a;
        synchronized (m7bVar) {
            AtomicLong atomicLong = (AtomicLong) m7bVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) m7bVar.c).get() > 1800000) {
                ((zi4) m7bVar.b).i(new mmd(0, Arrays.asList(new ft7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new fl2((Object) m7bVar, elapsedRealtime2, (byte) 15));
            }
        }
    }
}
