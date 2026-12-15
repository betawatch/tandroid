// default package

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f3c implements xmc, n8, uf9, s56, vd, pwa, xqb, tj9, p4a, Continuation, rhb, yt5, NativeLifecycleLock.NativeDisposer, wz7, OnCompleteListener, v1d, cad, si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f3c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p4a
    public final uo6 S0() {
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // s56
    public final void a(String str) {
        jec jecVar = (jec) this.b;
        jecVar.V1 = str;
        jecVar.a2.O(true);
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        ggd ggdVar = (ggd) this.b;
        cgd cgdVar = (cgd) obj;
        cgdVar.getClass();
        pgd pgdVar = new pgd((TaskCompletionSource) obj2);
        ngd ngdVar = (ngd) cgdVar.k();
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        jgd jgdVar = (jgd) ngdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = kfd.a;
        obtain.writeStrongBinder(pgdVar);
        obtain.writeInt(1);
        ggdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            jgdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // n8
    public final void b() {
        ((u3c) this.b).e();
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        ((l7c) this.b).K.c(i, view);
        return true;
    }

    @Override // v1d
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((w1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((io) obj).s(f, f2, i);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // rhb
    public final long get() {
        vpc vpcVar = ((lj8) this.b).a.G2;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        return 0L;
    }

    @Override // cad
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, q16 q16Var) {
        q16 q16Var2;
        u9d u9dVar = (u9d) this.b;
        if (webView == u9dVar.o && z && uri != null && u9dVar.f.equals(uri.toString()) && u9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (u9dVar.a) {
                        if (u9dVar.u || (q16Var2 = u9dVar.p) == null || q16Var2 != q16Var) {
                            return;
                        }
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        u9dVar.k.execute(new j8d(u9dVar, bArr, (byte) 6));
                        return;
                    }
                }
                return;
            }
            oyVar.b(0);
            String str = (String) oyVar.c;
            if (u9dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                u9dVar.i(str, q16Var);
                return;
            }
            synchronized (u9dVar.a) {
                if (!u9dVar.u && u9dVar.r && u9dVar.p == q16Var) {
                    if (str.length() - 14 > 1398112) {
                        u9dVar.h();
                    } else {
                        u9dVar.k.execute(new j8d(u9dVar, str, (byte) 5));
                    }
                }
            }
        }
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((g3c) this.b).b0((iic) obj, (View) obj2);
    }

    @Override // pwa
    public final void k(int i) {
        zmc zmcVar = ((iic) this.b).D;
        if (zmcVar != null) {
            zmcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream l(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override // xqb
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                b1a b1aVar = (b1a) ((kb0) obj).i;
                SQLiteDatabase a = b1aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + b1aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                q9d q9dVar = (q9d) obj;
                Iterator it = ((Iterable) ((b1a) q9dVar.b).c(new hy9((byte) 18))).iterator();
                while (it.hasNext()) {
                    ((lp3) q9dVar.c).C((cc0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((thc) obj).a.F0(true);
                break;
            default:
                ((z3d) obj).e0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                jtd.b((Intent) obj);
                break;
            case 26:
                ((fed) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        View fragmentView;
        zp6 zp6Var = (zp6) ((ssc) this.b);
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.a;
        zp6Var.Q = i;
        int i2 = I0.c;
        zp6Var.R = i2;
        zp6Var.P = I0.d;
        boolean a = zp6Var.H.a();
        int M = a ? bm.M(44.0f) : 0;
        zp6Var.H.setPadding(0, 0, 0, zp6Var.P);
        int M2 = bm.M(72.0f) + zp6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            zp6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? zp6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) zp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            zp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        zp6Var.I.setPadding(i, 0, i2, zp6Var.P);
        if (a) {
            pddVar = pddVar.a.m(0, 0, 0, zp6Var.P);
        }
        zp6Var.m0();
        zp6Var.k0();
        SparseArray sparseArray = zp6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            qsc qscVar = (qsc) sparseArray.valueAt(i4);
            if (qscVar != null && (fragmentView = qscVar.a.getFragmentView()) != null) {
                trc.b(fragmentView, pddVar);
            }
        }
        return pdd.b;
    }

    @Override // p4a
    public final void s(int i) {
        kmc kmcVar = (kmc) this.b;
        if (kmcVar.h == null && !kmcVar.f.e()) {
            kmcVar.w.f.e(false, true);
        }
        kmcVar.f();
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        nqc nqcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                oqc oqcVar = (oqc) obj;
                ImageReceiver imageReceiver2 = oqcVar.R;
                if (z) {
                    if (oqcVar.O != null || oqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        gl8 gl8Var = oqcVar.O;
                        if (gl8Var != null) {
                            int i5 = (int) oqcVar.P;
                            ArrayList arrayList = gl8Var.w;
                            int indexOf = arrayList.indexOf(gl8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = gl8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            gl8 gl8Var2 = oqcVar.O;
                            int i6 = (int) oqcVar.P;
                            int videoDuration2 = gl8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            oqcVar.S = (int) ((min % 5) * q);
                            oqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            oqcVar.U = i;
                            i2 = (int) o;
                            oqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < oqcVar.e0.size()) {
                                    nqcVar = (nqc) oqcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : nqcVar.a;
                                    double d2 = i7 == oqcVar.e0.size() + (-1) ? 9.9999999E7d : ((nqc) oqcVar.e0.get(i7 + 1)).a;
                                    double d3 = oqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    nqcVar = null;
                                }
                            }
                            if (nqcVar != null) {
                                oqcVar.S = nqcVar.b;
                                oqcVar.T = nqcVar.c;
                                i = oqcVar.c0;
                                oqcVar.U = i;
                                i2 = oqcVar.d0;
                                oqcVar.V = i2;
                            }
                        }
                        oqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = oqcVar.getLayoutParams();
                        if (oqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            oqcVar.setVisibility(0);
                            oqcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((o3d) obj).d0.h0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // tj9
    public final void u(long j, t68 t68Var) {
        q6e.b(j, t68Var, ((n8a) this.b).c);
    }

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // pwa
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
