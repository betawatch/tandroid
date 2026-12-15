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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class lv8 implements vpc, omb, hrc, r7a, bk, fo9, ap9, lna, yz7, pga, rra, e93, w58, gt6, u7a, sd2, l87, ml2, r4a, lad, jhd {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ lv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e93
    public final long A0(long j, long j2) {
        return 0L;
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override // rra
    public final c8 B0(String str) {
        c8 g = ((v06) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return i == ((f1c) this.b).E;
    }

    @Override // sd2
    public final kwb B2() {
        return null;
    }

    @Override // l87
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        return false;
    }

    @Override // hrc
    public final View C1(int i) {
        return ((sg9) this.b).q(i);
    }

    @Override // fo9
    public final jwb E0() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            return ((ir9) bs9Var).a.getTextSelectionHelper();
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

    @Override // ap9
    public final void F1(bp9 bp9Var) {
        wl0 wl0Var;
        ou9 ou9Var = (ou9) this.b;
        mu9 mu9Var = ou9Var.s;
        if (mu9Var == null || (wl0Var = ou9Var.a) == null) {
            return;
        }
        mr9 mr9Var = ((tq9) mu9Var).a;
        ArrayList arrayList = mr9Var.u3;
        long j = wl0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                aq9 aq9Var = mr9Var.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = wl0Var.k;
                ArrayList arrayList3 = wl0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    jo4.v(1, arrayList3);
                }
                arrayList.add(i + 1, wl0Var2);
                mr9Var.A4();
                mr9Var.h3.O(false);
                aq9 aq9Var2 = mr9Var.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
                mr9Var.post(new iq9(mr9Var, wl0Var2, (byte) 26));
            }
        }
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 2;
            yd2Var.invalidate();
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        wp9 wp9Var = (wp9) this.b;
        wp9Var.x0(i, i2, z);
        ed7 ed7Var = wp9Var.P0;
        if (ed7Var != null) {
            ed7Var.g();
            wp9Var.P0 = null;
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // ap9
    public final void I(bp9 bp9Var, int i, int i2) {
        mu9 mu9Var;
        jwb textSelectionHelper;
        ou9 ou9Var = (ou9) this.b;
        if (ou9Var.x || i == i2 || (mu9Var = ou9Var.s) == null || (textSelectionHelper = ((tq9) mu9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        bp9Var.post(new q01((Object) this, (Object) bp9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 2;
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((pkc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // w58
    public final void K1(float f) {
        ((ldb) this.b).setOutlineWidth(f);
    }

    @Override // hrc
    public final int L(View view) {
        return sg9.w(view) - ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).leftMargin;
    }

    @Override // fo9
    public final void L0(CharSequence charSequence) {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            ir9 ir9Var = (ir9) bs9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            ir9Var.a.B4(charSequence.toString());
        }
    }

    @Override // ml2
    public final void M(float f, float f2) {
        Runnable runnable = ((pkc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // lad
    public final String[] M0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
        f1c f1cVar = (f1c) this.b;
        wrb wrbVar = f1cVar.F;
        if (f1cVar.a()) {
            f1cVar.E = 0;
            yd2Var.invalidate();
            bm.r(wrbVar);
            bm.g3(wrbVar, 5000L);
        }
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    public final qka N2(JSONObject jSONObject) {
        hla bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new ilf((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.h0((cff) this.b, jSONObject);
    }

    @Override // hrc
    public final int O0() {
        sg9 sg9Var = (sg9) this.b;
        return sg9Var.m - sg9Var.D();
    }

    @Override // ap9
    public final boolean O1(boolean z) {
        return false;
    }

    public final void O2(hh9 hh9Var, r99 r99Var, r99 r99Var2) {
        int i;
        int i2;
        boolean z;
        hh9 V;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(hh9Var);
        recyclerView.h(hh9Var);
        hh9Var.q(false);
        wva wvaVar = (wva) recyclerView.d0;
        wvaVar.getClass();
        int i4 = r99Var.b;
        int i5 = r99Var.c;
        View view = hh9Var.a;
        if (r99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = r99Var2.b;
            i = r99Var2.c;
            i2 = i6;
        }
        if (hh9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = hh9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (V = recyclerView.V(childAt)) != null && !V.j() && (i3 = V.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            hh9Var.i = (hh9Var.h - i8) + (i8 * 1000);
            wvaVar.s(hh9Var, r99Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = wvaVar.r(hh9Var, r99Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.q0();
        }
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // fo9
    public final iwb P0() {
        return (ds9) this.b;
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

    public final void Q2(hh9 hh9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        sg9 sg9Var = recyclerView.y;
        View view = hh9Var.a;
        yj2 yj2Var = recyclerView.b;
        y37 y37Var = sg9Var.a;
        nx8 nx8Var = (nx8) y37Var.b;
        int indexOfChild = ((RecyclerView) nx8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) y37Var.c).x(indexOfChild)) {
                y37Var.v0(view);
            }
            nx8Var.Q(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // l87
    public final void R1(n87 n87Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.K;
        if (e9Var == null || !e9Var.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((bu4) it.next()).a.t();
            }
        }
    }

    @Override // lna
    public final void S() {
        byte b = this.a;
    }

    @Override // r4a
    public final wo6 S0() {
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

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // ap9
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override // hrc
    public final int U1(View view) {
        return sg9.x(view) + ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).rightMargin;
    }

    @Override // e93
    public final sb9 V(long j) {
        return (sb9) this.b;
    }

    @Override // fo9
    public final wl0 V0() {
        return ((ds9) this.b).a;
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

    @Override // fo9
    public final boolean Y0() {
        bs9 bs9Var = ((ds9) this.b).H;
        return bs9Var != null && ((ir9) bs9Var).a.c5();
    }

    @Override // sd2
    public final an8 Y1() {
        return null;
    }

    @Override // e93
    public final long Z1(long j) {
        return 1L;
    }

    @Override // jhd
    public final void a() {
        lhd lhdVar = (lhd) this.b;
        ReentrantLock reentrantLock = lhdVar.a;
        reentrantLock.lock();
        try {
            lhdVar.m = new dhd(lhdVar, lhdVar.j, lhdVar.k, lhdVar.d, lhdVar.l, reentrantLock, lhdVar.c);
            lhdVar.m.x1();
            lhdVar.b.signalAll();
        } finally {
            lhdVar.a.unlock();
        }
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // sd2
    public final boolean b() {
        return ((f1c) this.b).a();
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // e93
    public final long c(long j) {
        return 0L;
    }

    @Override // jhd
    public final boolean c1() {
        return true;
    }

    @Override // lad
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // fo9
    public final void d(bp9 bp9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                bs9 bs9Var = ((ds9) obj).H;
                if (bs9Var != null) {
                    mr9 mr9Var = ((ir9) bs9Var).a;
                    mr9Var.p4(bp9Var);
                    mr9Var.q3.r(bp9Var, true);
                    break;
                }
                break;
            default:
                mu9 mu9Var = ((ou9) obj).s;
                if (mu9Var != null) {
                    mr9 mr9Var2 = ((tq9) mu9Var).a;
                    mr9Var2.p4(bp9Var);
                    mr9Var2.q3.r(bp9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // fo9
    public final void d1(int i, int i2) {
        aq9 aq9Var;
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var == null || (aq9Var = ((ir9) bs9Var).a.S3) == null) {
            return;
        }
        aq9Var.f(i, i2);
    }

    @Override // gt6
    public final void e(int i, b73 b73Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // rra
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        v06 v06Var = (v06) this.b;
        int A = v06Var.A();
        v06Var.b(i, str, new ky6((Object) runnable, z2, (Object) v06Var, (byte) 23), z);
        View z3 = v06Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // r7a
    public final void f(float f) {
        vn9 vn9Var = (vn9) this.b;
        db7 db7Var = vn9Var.Q;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(vn9Var.Q, f);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(db7 db7Var) {
        return true;
    }

    @Override // jhd
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // pga
    public final void g1() {
        tga tgaVar = (tga) this.b;
        HashMap hashMap = tgaVar.n;
        tgaVar.getNotificationCenter().k(uv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // e93
    public final long g2(long j, long j2) {
        return 1L;
    }

    @Override // w58
    public final float get() {
        return ((ldb) this.b).G;
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        bzb bzbVar = (bzb) this.b;
        return String.valueOf(Math.round((bzbVar.b.getProgress() * (bzbVar.d - r0)) + bzbVar.c));
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // lad
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // r7a
    public final void h(float f) {
        db7 db7Var = ((vn9) this.b).Q;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
    }

    @Override // hrc
    public final int h0() {
        return ((sg9) this.b).C();
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // e93
    public final boolean i1() {
        return true;
    }

    @Override // gt6
    public final void j(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // omb
    public final void j0(long j, int i, qe8 qe8Var) {
        nz8 nz8Var = (nz8) this.b;
        int i2 = ProfileStoriesView.t0;
        nz8Var.f(true, false);
        qe8Var.run();
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // u7a
    public final void k(boolean z, float f) {
        bzb bzbVar = (bzb) this.b;
        bzbVar.I.F0(Math.round(((bzbVar.d - r0) * f) + bzbVar.c));
    }

    @Override // sd2
    public final boolean k0() {
        return ((f1c) this.b).a();
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // ap9
    public final boolean l() {
        return false;
    }

    @Override // ap9
    public final void l1(Editable editable) {
        ((ou9) this.b).g();
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // ml2
    public final void m0() {
        ((pkc) this.b).h.c(true);
    }

    @Override // fo9
    public final void m1() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            mr9 mr9Var = ((ir9) bs9Var).a;
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.g();
            }
            mr9Var.q3.onContentChanged();
        }
    }

    @Override // ml2
    public final boolean m2() {
        return false;
    }

    @Override // fo9
    public final void n2() {
        bs9 bs9Var = ((ds9) this.b).H;
        if (bs9Var != null) {
            ((ir9) bs9Var).a.d4();
        }
    }

    public final void o2() {
        pj9 pj9Var = ((rj9) this.b).d;
        if (pj9Var != null) {
            oj9 oj9Var = pj9Var.s;
            if (oj9Var != null) {
                pj9Var.cancelRunnable(oj9Var);
                pj9Var.s = null;
            }
            oj9 oj9Var2 = new oj9(pj9Var, (byte) 2);
            pj9Var.s = oj9Var2;
            pj9Var.postRunnable(oj9Var2, 1L);
        }
    }

    @Override // vpc
    public final void onError(xpc xpcVar, Exception exc) {
        byte b = this.a;
    }

    @Override // vpc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                bm.f3(new du9(this, (byte) 19));
                break;
        }
    }

    @Override // vpc
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override // vpc
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override // vpc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mv8 mv8Var = (mv8) obj;
                xpc xpcVar = mv8Var.y;
                if (xpcVar != null) {
                    boolean c0 = xpcVar.c0();
                    kv8 kv8Var = mv8Var.N;
                    if (!c0) {
                        bm.r(kv8Var);
                        break;
                    } else {
                        bm.f3(kv8Var);
                        break;
                    }
                }
                break;
            default:
                j7a j7aVar = (j7a) obj;
                if (i != 4) {
                    bm.r(j7aVar.a0);
                    bm.g3(j7aVar.a0, 16L);
                    break;
                } else {
                    j7aVar.dismiss();
                    break;
                }
        }
    }

    @Override // vpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // vpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // vpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                qy9 qy9Var = ((mv8) this.b).x;
                if (qy9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(qy9Var.A0 - f2) >= 1.0E-4f) {
                        qy9Var.A0 = f2;
                        qy9Var.requestLayout();
                        break;
                    }
                }
                break;
        }
    }

    @Override // fo9
    public final void p() {
        ds9 ds9Var = (ds9) this.b;
        bs9 bs9Var = ds9Var.H;
        if (bs9Var != null) {
            ((ir9) bs9Var).a.a4(ds9Var.a);
        }
    }

    @Override // u7a
    public final int p0() {
        bzb bzbVar = (bzb) this.b;
        return bzbVar.d - bzbVar.c;
    }

    @Override // lna
    public final boolean q0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (bm.F3()) {
                    ((f0a) obj).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                e41 k = ((v4b) obj).j().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    @Override // pga
    public final void q1(Location location) {
        tga tgaVar = (tga) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = tgaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            db7 db7Var = (db7) ((Map.Entry) it.next()).getValue();
            tgaVar.q0(rga.d(tL_messageMediaGeo, db7.B0(db7Var.k), db7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // ml2
    public final void r0() {
        ((pkc) this.b).h.c(false);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        m3a m3aVar = (m3a) this.b;
        m3aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
        m3aVar.s.requestLayout();
        return rdd.b;
    }

    @Override // r4a
    public final void s(int i) {
        f5d f5dVar = (f5d) this.b;
        if (f5dVar.r || i != f5dVar.K) {
            return;
        }
        f5dVar.k0(f5dVar.O.getText().toString().trim());
    }

    @Override // ap9
    public final boolean s0(bp9 bp9Var) {
        return false;
    }

    @Override // gt6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    public void v2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // omb
    public final boolean w(long j, int i, int i2, int i3, pmb pmbVar) {
        ImageReceiver imageReceiver;
        q49 q49Var;
        q49 q49Var2;
        pmbVar.b = null;
        pmbVar.c = null;
        nz8 nz8Var = (nz8) this.b;
        kz8 kz8Var = nz8Var.h;
        ArrayList arrayList = nz8Var.x;
        if (nz8Var.O < 0.2f) {
            pmbVar.b = kz8Var.getImageReceiver();
            pmbVar.c = null;
            pmbVar.a = kz8Var;
            pmbVar.h = 0.0f;
            pmbVar.i = bm.q.y;
            pmbVar.g = (View) nz8Var.getParent();
            pmbVar.d = nz8Var.E;
            pmbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                q49Var = null;
                q49Var2 = null;
                break;
            }
            q49 q49Var3 = (q49) arrayList.get(i4);
            if (q49Var3.e < 1.0f || q49Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                q49 d = ProfileStoriesView.d(i5 >= 0 ? (q49) arrayList.get(i5) : null, i6 >= 0 ? (q49) arrayList.get(i6) : null, q49Var3);
                imageReceiver = q49Var3.b;
                q49Var2 = d;
                q49Var = q49Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        pmbVar.c = imageReceiver;
        pmbVar.b = null;
        pmbVar.a = nz8Var;
        pmbVar.h = 0.0f;
        pmbVar.i = bm.q.y;
        pmbVar.g = (View) nz8Var.getParent();
        if (q49Var == null || q49Var2 == null) {
            pmbVar.f = null;
            return true;
        }
        pmbVar.f = new rh(this, new RectF(q49Var.m), q49Var, new RectF(q49Var2.m), q49Var2);
        return true;
    }

    @Override // rra
    public final void w0() {
        ((v06) this.b).k();
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // jhd
    public final void x1() {
        lhd lhdVar = (lhd) this.b;
        Iterator it = ((jt) lhdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((b65) it.next()).c();
        }
        lhdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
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

    @Override // vpc
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void C2() {
    }

    private final void p2() {
    }

    private final void r2() {
    }

    @Override // u7a
    public final void A() {
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // gt6
    public final void W0() {
    }

    @Override // gt6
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

    @Override // gt6
    public final void shutdown() {
    }

    @Override // gt6
    public final void start() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // ap9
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
    public final void E1(ab7 ab7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // jhd
    public final void J0(int i) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // jhd
    public final void O(Bundle bundle) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // ap9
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
    public final void b0(db7 db7Var) {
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

    @Override // omb
    public final void i(boolean z) {
    }

    @Override // sd2
    public final void l0(db7 db7Var) {
    }

    @Override // r4a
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

    private final void A2(xpc xpcVar, Exception exc) {
    }

    private final void x2(xpc xpcVar, Exception exc) {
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
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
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

    @Override // ap9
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

    @Override // jhd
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
