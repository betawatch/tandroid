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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3c implements anc, n8, wf9, u56, vd, rwa, zqb, vj9, r4a, Continuation, thb, au5, NativeLifecycleLock.NativeDisposer, yz7, OnCompleteListener, x1d, ead, ui9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h3c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r4a
    public final wo6 S0() {
        return null;
    }

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // u56
    public final void a(String str) {
        lec lecVar = (lec) this.b;
        lecVar.V1 = str;
        lecVar.a2.O(true);
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        igd igdVar = (igd) this.b;
        egd egdVar = (egd) obj;
        egdVar.getClass();
        rgd rgdVar = new rgd((TaskCompletionSource) obj2);
        pgd pgdVar = (pgd) egdVar.k();
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        lgd lgdVar = (lgd) pgdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = mfd.a;
        obtain.writeStrongBinder(rgdVar);
        obtain.writeInt(1);
        igdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            lgdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // n8
    public final void b() {
        ((w3c) this.b).e();
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        ((n7c) this.b).K.c(i, view);
        return true;
    }

    @Override // x1d
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((y1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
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

    @Override // thb
    public final long get() {
        xpc xpcVar = ((nj8) this.b).a.G2;
        if (xpcVar != null) {
            return xpcVar.S();
        }
        return 0L;
    }

    @Override // ead
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, s16 s16Var) {
        s16 s16Var2;
        w9d w9dVar = (w9d) this.b;
        if (webView == w9dVar.o && z && uri != null && w9dVar.f.equals(uri.toString()) && w9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (w9dVar.a) {
                        if (w9dVar.u || (s16Var2 = w9dVar.p) == null || s16Var2 != s16Var) {
                            return;
                        }
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        w9dVar.k.execute(new l8d(w9dVar, bArr, (byte) 6));
                        return;
                    }
                }
                return;
            }
            oyVar.b(0);
            String str = (String) oyVar.c;
            if (w9dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                w9dVar.i(str, s16Var);
                return;
            }
            synchronized (w9dVar.a) {
                if (!w9dVar.u && w9dVar.r && w9dVar.p == s16Var) {
                    if (str.length() - 14 > 1398112) {
                        w9dVar.h();
                    } else {
                        w9dVar.k.execute(new l8d(w9dVar, str, (byte) 5));
                    }
                }
            }
        }
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((i3c) this.b).b0((kic) obj, (View) obj2);
    }

    @Override // rwa
    public final void k(int i) {
        cnc cncVar = ((kic) this.b).D;
        if (cncVar != null) {
            cncVar.a(Integer.valueOf(i));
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

    @Override // zqb
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                d1a d1aVar = (d1a) ((kb0) obj).i;
                SQLiteDatabase a = d1aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + d1aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                s9d s9dVar = (s9d) obj;
                Iterator it = ((Iterable) ((d1a) s9dVar.b).c(new jy9((byte) 18))).iterator();
                while (it.hasNext()) {
                    ((lp3) s9dVar.c).C((cc0) it.next(), 1, false);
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
                ((vhc) obj).a.F0(true);
                break;
            default:
                ((b4d) obj).e0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ltd.b((Intent) obj);
                break;
            case 26:
                ((hed) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        View fragmentView;
        bq6 bq6Var = (bq6) ((usc) this.b);
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.a;
        bq6Var.Q = i;
        int i2 = I0.c;
        bq6Var.R = i2;
        bq6Var.P = I0.d;
        boolean a = bq6Var.H.a();
        int M = a ? bm.M(44.0f) : 0;
        bq6Var.H.setPadding(0, 0, 0, bq6Var.P);
        int M2 = bm.M(72.0f) + bq6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bq6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            bq6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? bq6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bq6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            bq6Var.c.setLayoutParams(marginLayoutParams2);
        }
        bq6Var.I.setPadding(i, 0, i2, bq6Var.P);
        if (a) {
            rddVar = rddVar.a.m(0, 0, 0, bq6Var.P);
        }
        bq6Var.m0();
        bq6Var.k0();
        SparseArray sparseArray = bq6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            ssc sscVar = (ssc) sparseArray.valueAt(i4);
            if (sscVar != null && (fragmentView = sscVar.a.getFragmentView()) != null) {
                vrc.b(fragmentView, rddVar);
            }
        }
        return rdd.b;
    }

    @Override // r4a
    public final void s(int i) {
        nmc nmcVar = (nmc) this.b;
        if (nmcVar.h == null && !nmcVar.f.e()) {
            nmcVar.w.f.e(false, true);
        }
        nmcVar.f();
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        pqc pqcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                qqc qqcVar = (qqc) obj;
                ImageReceiver imageReceiver2 = qqcVar.R;
                if (z) {
                    if (qqcVar.O != null || qqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        jl8 jl8Var = qqcVar.O;
                        if (jl8Var != null) {
                            int i5 = (int) qqcVar.P;
                            ArrayList arrayList = jl8Var.w;
                            int indexOf = arrayList.indexOf(jl8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = jl8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            jl8 jl8Var2 = qqcVar.O;
                            int i6 = (int) qqcVar.P;
                            int videoDuration2 = jl8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            qqcVar.S = (int) ((min % 5) * q);
                            qqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            qqcVar.U = i;
                            i2 = (int) o;
                            qqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < qqcVar.e0.size()) {
                                    pqcVar = (pqc) qqcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : pqcVar.a;
                                    double d2 = i7 == qqcVar.e0.size() + (-1) ? 9.9999999E7d : ((pqc) qqcVar.e0.get(i7 + 1)).a;
                                    double d3 = qqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    pqcVar = null;
                                }
                            }
                            if (pqcVar != null) {
                                qqcVar.S = pqcVar.b;
                                qqcVar.T = pqcVar.c;
                                i = qqcVar.c0;
                                qqcVar.U = i;
                                i2 = qqcVar.d0;
                                qqcVar.V = i2;
                            }
                        }
                        qqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = qqcVar.getLayoutParams();
                        if (qqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            qqcVar.setVisibility(0);
                            qqcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((q3d) obj).d0.h0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // vj9
    public final void u(long j, v68 v68Var) {
        s6e.b(j, v68Var, ((p8a) this.b).c);
    }

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // r4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // rwa
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
