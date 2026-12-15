// default package

import android.R;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class fv8 implements kpc, cmb, vqc, l7a, bk, zn9, uo9, fna, sz7, jga, lra, e93, q58, bt6, o7a, sd2, f87, ml2, l4a, y9d, wgd {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ fv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e93
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override // lra
    public final c8 B0(String str) {
        c8 g = ((q06) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return i == ((u0c) this.b).E;
    }

    @Override // sd2
    public final zvb B2() {
        return null;
    }

    @Override // f87
    public final boolean C(h87 h87Var, MenuItem menuItem) {
        return false;
    }

    @Override // vqc
    public final View C1(int i) {
        return ((mg9) this.b).q(i);
    }

    @Override // zn9
    public final yvb E0() {
        vr9 vr9Var = ((xr9) this.b).H;
        if (vr9Var != null) {
            return ((cr9) vr9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // e93
    public final long F(long j, long j2) {
        return 0L;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // uo9
    public final void F1(vo9 vo9Var) {
        wl0 wl0Var;
        hu9 hu9Var = (hu9) this.b;
        fu9 fu9Var = hu9Var.s;
        if (fu9Var == null || (wl0Var = hu9Var.a) == null) {
            return;
        }
        gr9 gr9Var = ((nq9) fu9Var).a;
        ArrayList arrayList = gr9Var.u3;
        long j = wl0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                tp9 tp9Var = gr9Var.S3;
                if (tp9Var != null) {
                    tp9Var.d();
                }
                wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = wl0Var.k;
                ArrayList arrayList3 = wl0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    go4.v(1, arrayList3);
                }
                arrayList.add(i + 1, wl0Var2);
                gr9Var.A4();
                gr9Var.h3.O(false);
                tp9 tp9Var2 = gr9Var.S3;
                if (tp9Var2 != null) {
                    tp9Var2.h();
                }
                gr9Var.post(new bq9(gr9Var, wl0Var2, (byte) 26));
            }
        }
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        u0c u0cVar = (u0c) this.b;
        vtb vtbVar = u0cVar.F;
        if (u0cVar.a()) {
            u0cVar.E = 2;
            yd2Var.invalidate();
            bm.r(vtbVar);
            bm.g3(vtbVar, 5000L);
        }
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.x0(i, i2, z);
        yc7 yc7Var = pp9Var.P0;
        if (yc7Var != null) {
            yc7Var.g();
            pp9Var.P0 = null;
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // uo9
    public final void I(vo9 vo9Var, int i, int i2) {
        fu9 fu9Var;
        yvb textSelectionHelper;
        hu9 hu9Var = (hu9) this.b;
        if (hu9Var.x || i == i2 || (fu9Var = hu9Var.s) == null || (textSelectionHelper = ((nq9) fu9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        vo9Var.post(new q01((Object) this, (Object) vo9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        u0c u0cVar = (u0c) this.b;
        vtb vtbVar = u0cVar.F;
        if (u0cVar.a()) {
            u0cVar.E = 2;
            bm.r(vtbVar);
            bm.g3(vtbVar, 5000L);
        }
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((ekc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // q58
    public final void K1(float f) {
        ((fdb) this.b).setOutlineWidth(f);
    }

    @Override // vqc
    public final int L(View view) {
        return mg9.w(view) - ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).leftMargin;
    }

    @Override // zn9
    public final void L0(CharSequence charSequence) {
        vr9 vr9Var = ((xr9) this.b).H;
        if (vr9Var != null) {
            cr9 cr9Var = (cr9) vr9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            cr9Var.a.B4(charSequence.toString());
        }
    }

    @Override // ml2
    public final void M(float f, float f2) {
        Runnable runnable = ((ekc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // y9d
    public final String[] M0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
        u0c u0cVar = (u0c) this.b;
        vtb vtbVar = u0cVar.F;
        if (u0cVar.a()) {
            u0cVar.E = 0;
            yd2Var.invalidate();
            bm.r(vtbVar);
            bm.g3(vtbVar, 5000L);
        }
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    public final kka N2(JSONObject jSONObject) {
        bla bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new ukf((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.h0((oef) this.b, jSONObject);
    }

    @Override // vqc
    public final int O0() {
        mg9 mg9Var = (mg9) this.b;
        return mg9Var.m - mg9Var.D();
    }

    @Override // uo9
    public final boolean O1(boolean z) {
        return false;
    }

    public final void O2(bh9 bh9Var, l99 l99Var, l99 l99Var2) {
        int i;
        int i2;
        boolean z;
        bh9 V;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(bh9Var);
        recyclerView.h(bh9Var);
        bh9Var.q(false);
        qva qvaVar = (qva) recyclerView.d0;
        qvaVar.getClass();
        int i4 = l99Var.b;
        int i5 = l99Var.c;
        View view = bh9Var.a;
        if (l99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = l99Var2.b;
            i = l99Var2.c;
            i2 = i6;
        }
        if (bh9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = bh9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (V = recyclerView.V(childAt)) != null && !V.j() && (i3 = V.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            bh9Var.i = (bh9Var.h - i8) + (i8 * 1000);
            qvaVar.s(bh9Var, l99Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = qvaVar.r(bh9Var, l99Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.q0();
        }
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // zn9
    public final xvb P0() {
        return (xr9) this.b;
    }

    @Override // e93
    public final long P1() {
        return 0L;
    }

    public void P2() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new gd(view, (byte) 6));
        }
    }

    public final void Q2(bh9 bh9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        mg9 mg9Var = recyclerView.y;
        View view = bh9Var.a;
        yj2 yj2Var = recyclerView.b;
        s37 s37Var = mg9Var.a;
        hx8 hx8Var = (hx8) s37Var.b;
        int indexOfChild = ((RecyclerView) hx8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) s37Var.c).x(indexOfChild)) {
                s37Var.v0(view);
            }
            hx8Var.Q(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // f87
    public final void R1(h87 h87Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.K;
        if (e9Var == null || !e9Var.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((yt4) it.next()).a.t();
            }
        }
    }

    @Override // fna
    public final void S() {
        byte b = this.a;
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // e93
    public final long T(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // uo9
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override // vqc
    public final int U1(View view) {
        return mg9.x(view) + ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).rightMargin;
    }

    @Override // e93
    public final mb9 V(long j) {
        return (mb9) this.b;
    }

    @Override // zn9
    public final wl0 V0() {
        return ((xr9) this.b).a;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // zn9
    public final boolean Y0() {
        vr9 vr9Var = ((xr9) this.b).H;
        return vr9Var != null && ((cr9) vr9Var).a.c5();
    }

    @Override // sd2
    public final um8 Y1() {
        return null;
    }

    @Override // e93
    public final long Z1(long j) {
        return 1L;
    }

    @Override // wgd
    public final void a() {
        ygd ygdVar = (ygd) this.b;
        ReentrantLock reentrantLock = ygdVar.a;
        reentrantLock.lock();
        try {
            ygdVar.m = new qgd(ygdVar, ygdVar.j, ygdVar.k, ygdVar.d, ygdVar.l, reentrantLock, ygdVar.c);
            ygdVar.m.x1();
            ygdVar.b.signalAll();
        } finally {
            ygdVar.a.unlock();
        }
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // sd2
    public final boolean b() {
        return ((u0c) this.b).a();
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // e93
    public final long c(long j) {
        return 0L;
    }

    @Override // wgd
    public final boolean c1() {
        return true;
    }

    @Override // y9d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // zn9, uo9
    public final void d(vo9 vo9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                vr9 vr9Var = ((xr9) obj).H;
                if (vr9Var != null) {
                    gr9 gr9Var = ((cr9) vr9Var).a;
                    gr9Var.p4(vo9Var);
                    gr9Var.q3.r(vo9Var, true);
                    break;
                }
                break;
            default:
                fu9 fu9Var = ((hu9) obj).s;
                if (fu9Var != null) {
                    gr9 gr9Var2 = ((nq9) fu9Var).a;
                    gr9Var2.p4(vo9Var);
                    gr9Var2.q3.r(vo9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final void d1(int i, int i2) {
        tp9 tp9Var;
        vr9 vr9Var = ((xr9) this.b).H;
        if (vr9Var == null || (tp9Var = ((cr9) vr9Var).a.S3) == null) {
            return;
        }
        tp9Var.f(i, i2);
    }

    @Override // bt6
    public final void e(int i, b73 b73Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // lra
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        q06 q06Var = (q06) this.b;
        int A = q06Var.A();
        q06Var.b(i, str, new ey6((Object) runnable, z2, (Object) q06Var, (byte) 23), z);
        View z3 = q06Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // l7a
    public final void f(float f) {
        pn9 pn9Var = (pn9) this.b;
        xa7 xa7Var = pn9Var.Q;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.y().f0(pn9Var.Q, f);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    @Override // wgd
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // jga
    public final void g1() {
        nga ngaVar = (nga) this.b;
        HashMap hashMap = ngaVar.n;
        ngaVar.getNotificationCenter().k(ov7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // e93
    public final long g2(long j, long j2) {
        return 1L;
    }

    @Override // q58
    public final float get() {
        return ((fdb) this.b).G;
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        qyb qybVar = (qyb) this.b;
        return String.valueOf(Math.round((qybVar.b.getProgress() * (qybVar.d - r0)) + qybVar.c));
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // y9d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // l7a
    public final void h(float f) {
        xa7 xa7Var = ((pn9) this.b).Q;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
    }

    @Override // vqc
    public final int h0() {
        return ((mg9) this.b).C();
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // e93
    public final boolean i1() {
        return true;
    }

    @Override // bt6
    public final void j(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // cmb
    public final void j0(long j, int i, ke8 ke8Var) {
        gz8 gz8Var = (gz8) this.b;
        int i2 = ProfileStoriesView.t0;
        gz8Var.f(true, false);
        ke8Var.run();
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        qyb qybVar = (qyb) this.b;
        qybVar.I.F0(Math.round(((qybVar.d - r0) * f) + qybVar.c));
    }

    @Override // sd2
    public final boolean k0() {
        return ((u0c) this.b).a();
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // uo9
    public final boolean l() {
        return false;
    }

    @Override // uo9
    public final void l1(Editable editable) {
        ((hu9) this.b).g();
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // ml2
    public final void m0() {
        ((ekc) this.b).h.c(true);
    }

    @Override // zn9
    public final void m1() {
        vr9 vr9Var = ((xr9) this.b).H;
        if (vr9Var != null) {
            gr9 gr9Var = ((cr9) vr9Var).a;
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.g();
            }
            gr9Var.q3.onContentChanged();
        }
    }

    @Override // ml2
    public final boolean m2() {
        return false;
    }

    @Override // zn9
    public final void n2() {
        vr9 vr9Var = ((xr9) this.b).H;
        if (vr9Var != null) {
            ((cr9) vr9Var).a.d4();
        }
    }

    public final void o2() {
        jj9 jj9Var = ((lj9) this.b).d;
        if (jj9Var != null) {
            ij9 ij9Var = jj9Var.s;
            if (ij9Var != null) {
                jj9Var.cancelRunnable(ij9Var);
                jj9Var.s = null;
            }
            ij9 ij9Var2 = new ij9(jj9Var, (byte) 2);
            jj9Var.s = ij9Var2;
            jj9Var.postRunnable(ij9Var2, 1L);
        }
    }

    @Override // kpc
    public final void onError(mpc mpcVar, Exception exc) {
        byte b = this.a;
    }

    @Override // kpc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                bm.f3(new fv9(this, (byte) 18));
                break;
        }
    }

    @Override // kpc
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override // kpc
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override // kpc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gv8 gv8Var = (gv8) obj;
                mpc mpcVar = gv8Var.y;
                if (mpcVar != null) {
                    boolean c0 = mpcVar.c0();
                    ev8 ev8Var = gv8Var.N;
                    if (!c0) {
                        bm.r(ev8Var);
                        break;
                    } else {
                        bm.f3(ev8Var);
                        break;
                    }
                }
                break;
            default:
                d7a d7aVar = (d7a) obj;
                if (i != 4) {
                    bm.r(d7aVar.a0);
                    bm.g3(d7aVar.a0, 16L);
                    break;
                } else {
                    d7aVar.dismiss();
                    break;
                }
        }
    }

    @Override // kpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // kpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // kpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                ky9 ky9Var = ((gv8) this.b).x;
                if (ky9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(ky9Var.A0 - f2) >= 1.0E-4f) {
                        ky9Var.A0 = f2;
                        ky9Var.requestLayout();
                        break;
                    }
                }
                break;
        }
    }

    @Override // zn9
    public final void p() {
        xr9 xr9Var = (xr9) this.b;
        vr9 vr9Var = xr9Var.H;
        if (vr9Var != null) {
            ((cr9) vr9Var).a.a4(xr9Var.a);
        }
    }

    @Override // o7a
    public final int p0() {
        qyb qybVar = (qyb) this.b;
        return qybVar.d - qybVar.c;
    }

    @Override // fna
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (bm.F3()) {
                    ((zz9) obj).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                e41 k = ((p4b) obj).j().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    @Override // jga
    public final void q1(Location location) {
        nga ngaVar = (nga) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = ngaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            xa7 xa7Var = (xa7) ((Map.Entry) it.next()).getValue();
            ngaVar.q0(lga.d(tL_messageMediaGeo, xa7.B0(xa7Var.k), xa7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // ml2
    public final void r0() {
        ((ekc) this.b).h.c(false);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        g3a g3aVar = (g3a) this.b;
        g3aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
        g3aVar.s.requestLayout();
        return edd.b;
    }

    @Override // l4a
    public final void s(int i) {
        r4d r4dVar = (r4d) this.b;
        if (r4dVar.r || i != r4dVar.K) {
            return;
        }
        r4dVar.k0(r4dVar.O.getText().toString().trim());
    }

    @Override // uo9
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    @Override // bt6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    public void v2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // cmb
    public final boolean w(long j, int i, int i2, int i3, dmb dmbVar) {
        ImageReceiver imageReceiver;
        k49 k49Var;
        k49 k49Var2;
        dmbVar.b = null;
        dmbVar.c = null;
        gz8 gz8Var = (gz8) this.b;
        dz8 dz8Var = gz8Var.h;
        ArrayList arrayList = gz8Var.x;
        if (gz8Var.O < 0.2f) {
            dmbVar.b = dz8Var.getImageReceiver();
            dmbVar.c = null;
            dmbVar.a = dz8Var;
            dmbVar.h = 0.0f;
            dmbVar.i = bm.q.y;
            dmbVar.g = (View) gz8Var.getParent();
            dmbVar.d = gz8Var.E;
            dmbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                k49Var = null;
                k49Var2 = null;
                break;
            }
            k49 k49Var3 = (k49) arrayList.get(i4);
            if (k49Var3.e < 1.0f || k49Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                k49 d = ProfileStoriesView.d(i5 >= 0 ? (k49) arrayList.get(i5) : null, i6 >= 0 ? (k49) arrayList.get(i6) : null, k49Var3);
                imageReceiver = k49Var3.b;
                k49Var2 = d;
                k49Var = k49Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        dmbVar.c = imageReceiver;
        dmbVar.b = null;
        dmbVar.a = gz8Var;
        dmbVar.h = 0.0f;
        dmbVar.i = bm.q.y;
        dmbVar.g = (View) gz8Var.getParent();
        if (k49Var == null || k49Var2 == null) {
            dmbVar.f = null;
            return true;
        }
        dmbVar.f = new rh(this, new RectF(k49Var.m), k49Var, new RectF(k49Var2.m), k49Var2);
        return true;
    }

    @Override // lra
    public final void w0() {
        ((q06) this.b).k();
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // wgd
    public final void x1() {
        ygd ygdVar = (ygd) this.b;
        Iterator it = ((jt) ygdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w55) it.next()).c();
        }
        ygdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // kpc
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void C2() {
    }

    private final void p2() {
    }

    private final void r2() {
    }

    @Override // o7a
    public final void A() {
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // bt6
    public final void W0() {
    }

    @Override // bt6
    public final void flush() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // bt6
    public final void shutdown() {
    }

    @Override // bt6
    public final void start() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // uo9
    public final void v0() {
    }

    @Override // sd2
    public final void z2() {
    }

    private final void D2(ok okVar) {
    }

    private final void F2(ok okVar) {
    }

    private final void G2(ok okVar) {
    }

    private final void H2(ok okVar) {
    }

    private final void I2(ok okVar) {
    }

    private final void J2(ok okVar) {
    }

    private final void K2(SurfaceTexture surfaceTexture) {
    }

    private final void L2(SurfaceTexture surfaceTexture) {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ua7 ua7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // wgd
    public final void J0(int i) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // wgd
    public final void O(Bundle bundle) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // uo9
    public final void U0(CharSequence charSequence) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // cmb
    public final void i(boolean z) {
    }

    @Override // sd2
    public final void l0(xa7 xa7Var) {
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    private final void A2(mpc mpcVar, Exception exc) {
    }

    private final void x2(mpc mpcVar, Exception exc) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ml2
    public final void o(float f, float f2) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // e93
    public final long y(long j, long j2) {
        return j2;
    }

    @Override // uo9
    public final void z(int i, int i2) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override // wgd
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    private final void M2(int i, int i2, float f, int i3) {
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
