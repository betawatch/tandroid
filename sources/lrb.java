// default package

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lrb implements fe, pfc, l8, k99, b16, tpa, sjb, ld9, jy9, Continuation, kab, jp5, NativeLifecycleLock.NativeDisposer, st7, OnCompleteListener, juc, f2d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lrb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        View fragmentView;
        fl6 fl6Var = (fl6) ((klc) this.b);
        gs5 H0 = hm.H0(t5dVar, false);
        int i = H0.a;
        fl6Var.P = i;
        int i2 = H0.c;
        fl6Var.Q = i2;
        fl6Var.O = H0.d;
        boolean a = fl6Var.G.a();
        int L = a ? hm.L(44.0f) : 0;
        fl6Var.G.setPadding(0, 0, 0, fl6Var.O);
        int L2 = hm.L(72.0f) + fl6Var.O + L;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fl6Var.K.getLayoutParams();
        if (marginLayoutParams.height != L2) {
            marginLayoutParams.height = L2;
            fl6Var.K.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? fl6Var.O + L : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fl6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            fl6Var.c.setLayoutParams(marginLayoutParams2);
        }
        fl6Var.H.setPadding(i, 0, i2, fl6Var.O);
        if (a) {
            t5dVar = t5dVar.a.m(0, 0, 0, fl6Var.O);
        }
        fl6Var.l0();
        fl6Var.j0();
        SparseArray sparseArray = fl6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            ilc ilcVar = (ilc) sparseArray.valueAt(i4);
            if (ilcVar != null && (fragmentView = ilcVar.a.getFragmentView()) != null) {
                lkc.b(fragmentView, t5dVar);
            }
        }
        return t5d.b;
    }

    @Override // b16
    public final void a(String str) {
        c7c c7cVar = (c7c) this.b;
        c7cVar.Z1 = str;
        c7cVar.e2.O(true);
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // juc
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((kuc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, co2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((io) obj).s(f, f2, i);
                break;
        }
    }

    @Override // l8
    public final void c() {
        ((lwb) this.b).e();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        ((b0c) this.b).K.d(i, view);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // f2d
    public final void e(WebView webView, ry ryVar, Uri uri, boolean z, yw5 yw5Var) {
        yw5 yw5Var2;
        x1d x1dVar = (x1d) this.b;
        if (webView == x1dVar.o && z && uri != null && x1dVar.f.equals(uri.toString()) && x1dVar.j(webView)) {
            boolean z2 = ryVar.b;
            if (z2) {
                if (z2) {
                    synchronized (x1dVar.a) {
                        if (x1dVar.u || (yw5Var2 = x1dVar.p) == null || yw5Var2 != yw5Var) {
                            return;
                        }
                        ryVar.b(1);
                        byte[] bArr = (byte[]) ryVar.d;
                        Objects.requireNonNull(bArr);
                        x1dVar.k.execute(new hzc(x1dVar, bArr, (byte) 10));
                        return;
                    }
                }
                return;
            }
            ryVar.b(0);
            String str = (String) ryVar.c;
            if (x1dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                x1dVar.i(str, yw5Var);
                return;
            }
            synchronized (x1dVar.a) {
                if (!x1dVar.u && x1dVar.r && x1dVar.p == yw5Var) {
                    if (str.length() - 14 > 1398112) {
                        x1dVar.h();
                    } else {
                        x1dVar.k.execute(new hzc(x1dVar, str, (byte) 9));
                    }
                }
            }
        }
    }

    @Override // kab, kd1
    public final long get() {
        mic micVar = ((dd8) this.b).a.G2;
        if (micVar != null) {
            return micVar.S();
        }
        return 0L;
    }

    public final InputStream j(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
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

    @Override // sjb
    public final Object k() {
        wu9 wu9Var = (wu9) ((bb0) this.b).i;
        SQLiteDatabase a = wu9Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + wu9Var.b.e()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override // tpa
    public final void l(int i) {
        rfc rfcVar = ((ebc) this.b).D;
        if (rfcVar != null) {
            rfcVar.a(Integer.valueOf(i));
        }
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((xvb) this.b).a0((ebc) obj, (View) obj2);
    }

    @Override // ld9
    public final void o(long j, n08 n08Var) {
        tyd.b(j, n08Var, ((h2a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                mld.b((Intent) obj);
                break;
            case 28:
                ((l6d) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // jy9
    public final void p(int i) {
        dfc dfcVar = (dfc) this.b;
        if (dfcVar.h == null && !dfcVar.f.e()) {
            dfcVar.w.f.e(false, true);
        }
        dfcVar.f();
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ThemeActivity themeActivity = ((mrb) obj).a;
                boolean D0 = themeActivity.D0(hm.O1() ? 18 : 16);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    arb O0 = brb.O0("Blue");
                    arb B0 = brb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = brb.n;
                    zqb zqbVar = (zqb) sparseArray.get(b2);
                    if (zqbVar != null) {
                        vqb vqbVar = new vqb();
                        vqbVar.c = "d";
                        vqbVar.a = "Blue_99_wp.jpg";
                        vqbVar.b = "Blue_99_wp.jpg";
                        zqbVar.y = vqbVar;
                        O0.v(vqbVar);
                    }
                    if (O0 == B0) {
                        if (O0.Z == b2) {
                            brb.s1(true);
                            break;
                        } else {
                            brb.I1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.r0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        brb.x1(O0, true, false, true, false, false);
                        themeActivity.c.D1(O0, null);
                        themeActivity.c.A0(0);
                        break;
                    }
                }
                break;
            case 1:
                stb stbVar = ((wsb) obj).a;
                arb arbVar = stbVar.g0;
                brb.j0(arbVar, stbVar.w, true);
                brb.o();
                brb.r1(false, false);
                op7.e().k(op7.w4, arbVar, Boolean.valueOf(stbVar.h0), null, -1);
                stbVar.finishFragment();
                break;
            case 6:
                ((oac) obj).a.J0(true);
                break;
            default:
                ((mwc) obj).d0();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        djc djcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ejc ejcVar = (ejc) obj;
                ImageReceiver imageReceiver2 = ejcVar.R;
                if (z) {
                    if (ejcVar.O != null || ejcVar.e0 != null) {
                        int L = hm.L(150.0f);
                        xe8 xe8Var = ejcVar.O;
                        if (xe8Var != null) {
                            int i5 = (int) ejcVar.P;
                            ArrayList arrayList = xe8Var.w;
                            int indexOf = arrayList.indexOf(xe8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = xe8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            xe8 xe8Var2 = ejcVar.O;
                            int i6 = (int) ejcVar.P;
                            int videoDuration2 = xe8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            ejcVar.S = (int) ((min % 5) * q);
                            ejcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            ejcVar.U = i;
                            i2 = (int) o;
                            ejcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < ejcVar.e0.size()) {
                                    djcVar = (djc) ejcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : djcVar.a;
                                    double d2 = i7 == ejcVar.e0.size() + (-1) ? 9.9999999E7d : ((djc) ejcVar.e0.get(i7 + 1)).a;
                                    double d3 = ejcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    djcVar = null;
                                }
                            }
                            if (djcVar != null) {
                                ejcVar.S = djcVar.b;
                                ejcVar.T = djcVar.c;
                                i = ejcVar.c0;
                                ejcVar.U = i;
                                i2 = ejcVar.d0;
                                ejcVar.V = i2;
                            }
                        }
                        ejcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (L / f);
                        } else {
                            L = (int) (L * f);
                            i3 = L;
                        }
                        ViewGroup.LayoutParams layoutParams = ejcVar.getLayoutParams();
                        if (ejcVar.getVisibility() != 0 || layoutParams.width != L || layoutParams.height != i3) {
                            layoutParams.width = L;
                            layoutParams.height = i3;
                            ejcVar.setVisibility(0);
                            ejcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((bwc) obj).d0.h0();
                break;
        }
    }

    @Override // tpa
    public final void n() {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
