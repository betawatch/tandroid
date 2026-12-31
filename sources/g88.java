// default package

import android.R;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Editable;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class g88 implements q88, jj8, uc9, oe8, hmf, g31, lx7, hze, afb, rpf, pj9, xq5, fk9, y94, znf, dba, v19, zka, v63, lna {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ g88(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zka
    public final c8 A(String str) {
        c8 g = ((wx5) this.b).g();
        g.setText(str);
        return g;
    }

    public final void A0(rc9 rc9Var, n59 n59Var, n59 n59Var2) {
        int i;
        int i2;
        boolean z;
        rc9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(rc9Var);
        recyclerView.h(rc9Var);
        rc9Var.q(false);
        ipa ipaVar = (ipa) recyclerView.g0;
        ipaVar.getClass();
        int i4 = n59Var.b;
        int i5 = n59Var.c;
        View view = rc9Var.a;
        if (n59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = n59Var2.b;
            i = n59Var2.c;
            i2 = i6;
        }
        if (rc9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = rc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            rc9Var.i = (rc9Var.h - i8) + (i8 * 1000);
            ipaVar.s(rc9Var, n59Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ipaVar.r(rc9Var, n59Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override // dba
    public final void B() {
        hba hbaVar = (hba) this.b;
        HashMap hashMap = hbaVar.n;
        hbaVar.getNotificationCenter().k(ws7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public void B0() {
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
            view.post(new fe(view, (byte) 6));
        }
    }

    @Override // uc9
    public final void C(View view, boolean z) {
        if (z == ((pe8) this.b).b0 && (view instanceof id8)) {
            id8 id8Var = (id8) view;
            id8Var.y.C(id8Var);
        }
    }

    public final void C0(rc9 rc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        cc9 cc9Var = recyclerView.y;
        View view = rc9Var.a;
        xh2 xh2Var = recyclerView.b;
        f17 f17Var = cc9Var.a;
        fx6 fx6Var = (fx6) f17Var.b;
        int indexOfChild = ((RecyclerView) fx6Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((hh2) f17Var.c).H(indexOfChild)) {
                f17Var.y0(view);
            }
            fx6Var.w2(indexOfChild);
        }
        xh2Var.h(view);
    }

    @Override // hze
    public final void D(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.s0 = f;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override // rpf
    public final int D0() {
        cc9 cc9Var = (cc9) this.b;
        return cc9Var.m - cc9Var.D();
    }

    @Override // y94
    public final m8f D1(int i, int i2) {
        m8f D1 = ((y94) this.b).D1(i, i2);
        return i2 != 1 ? D1 : new lv9(D1);
    }

    @Override // fk9
    public final void E(gk9 gk9Var, int i, int i2) {
        wl9 wl9Var;
        ate textSelectionHelper;
        tp9 tp9Var = (tp9) this.b;
        if (tp9Var.K || i == i2 || (wl9Var = tp9Var.I) == null || (textSelectionHelper = wl9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == tp9Var) {
            return;
        }
        tp9Var.post(new o01((Object) this, (Object) gk9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // v63
    public final boolean F() {
        return true;
    }

    @Override // hze
    public final void G(boolean z) {
        ur8 ur8Var = (ur8) this.b;
        if (ur8Var.i()) {
            ur8Var.I.getClass();
        }
        ur8Var.x(-4, z);
    }

    @Override // q88
    public final void G0(fje fjeVar) {
        m mVar = (m) this.b;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override // rpf
    public final int H(View view) {
        return cc9.w(view) - ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).leftMargin;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
        vn9 vn9Var = (vn9) this.b;
        vn9Var.n(vn9Var.W, true);
    }

    @Override // lna
    public final float I0() {
        return c50.d(9.66f, xh0.h(((n2b) this.b).f0), 0);
    }

    @Override // hze
    public final void J(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null || (arrayList = bbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((bbb) ur8Var.d.T.get(i)).P = f;
    }

    @Override // fk9
    public final void J0(CharSequence charSequence) {
        wl9 wl9Var = ((tp9) this.b).I;
        if (wl9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        wl9Var.a.D4(charSequence.toString());
    }

    @Override // oe8
    public final void K(String str) {
        ((xe8) this.b).t0(str);
    }

    @Override // pj9
    public final ate L() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var == null) {
            return null;
        }
        return jm9Var.a.getTextSelectionHelper();
    }

    @Override // fk9
    public final boolean M(gk9 gk9Var) {
        return false;
    }

    @Override // hze
    public final void N(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.P = f;
        ur8Var.b();
    }

    @Override // pj9
    public final void O(CharSequence charSequence) {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jm9Var.a.D4(charSequence.toString());
    }

    @Override // y94
    public final void O0() {
        ((y94) this.b).O0();
    }

    @Override // hze
    public final void P(long j) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.r0 = j;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override // q88
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    @Override // fk9
    public final void R0(Editable editable) {
        tp9 tp9Var = (tp9) this.b;
        hm0 hm0Var = tp9Var.a;
        if (hm0Var != null) {
            hm0Var.s = true;
            hm0Var.r = tp9Var.r.u2;
        }
        tp9Var.w();
        wl9 wl9Var = tp9Var.I;
        if (wl9Var == null || tp9Var.a == null) {
            return;
        }
        wl9Var.a();
    }

    @Override // pj9
    public final zse S() {
        return (bk9) this.b;
    }

    @Override // y94
    public final void S1(a3a a3aVar) {
        ((y94) this.b).S1(a3aVar);
    }

    @Override // hze
    public final void U(boolean z) {
        wt9 wt9Var;
        neb nebVar = ((deb) ((ur8) this.b)).G0;
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            wt9 wt9Var2 = null;
            if (!z) {
                if (sdbVar.getSelectedEntity() instanceof wt9) {
                    nebVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (sdbVar.getSelectedEntity() instanceof wt9) {
                return;
            }
            c38 c38Var = nebVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= c38Var.getChildCount()) {
                    wt9Var = null;
                    break;
                }
                View childAt = c38Var.getChildAt(i2);
                if (childAt instanceof wt9) {
                    wt9Var = (wt9) childAt;
                    break;
                }
                i2++;
            }
            if (wt9Var != null) {
                sdb sdbVar2 = nebVar.z1;
                c38 c38Var2 = sdbVar2.v0;
                while (true) {
                    if (i >= c38Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = c38Var2.getChildAt(i);
                    if (childAt2 instanceof wt9) {
                        wt9Var2 = (wt9) childAt2;
                        break;
                    }
                    i++;
                }
                sdbVar2.x0(wt9Var2, true);
            }
        }
    }

    @Override // rpf
    public final View U0(int i) {
        return ((cc9) this.b).q(i);
    }

    @Override // jj8
    public final TextureView V() {
        return null;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        sn8 sn8Var = (sn8) this.b;
        ut5 g = qbgVar.a.g(519);
        sn8Var.r = g;
        sn8Var.d.setPadding(g.a, g.b, g.c, g.d);
        sn8Var.c.requestLayout();
        return qbg.b;
    }

    @Override // pj9
    public final hm0 W() {
        return ((bk9) this.b).a;
    }

    @Override // fk9
    public final boolean W0(boolean z) {
        return false;
    }

    @Override // pj9
    public final boolean X() {
        jm9 jm9Var = ((bk9) this.b).W;
        return jm9Var != null && jm9Var.a.e5();
    }

    @Override // dba
    public final void Z(Location location) {
        hba hbaVar = (hba) this.b;
        xfc xfcVar = new xfc();
        nyb nybVar = new nyb();
        xfcVar.geo = nybVar;
        nybVar.lat = pm.c0(location.getLatitude());
        xfcVar.geo._long = pm.c0(location.getLongitude());
        HashMap hashMap = hbaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            z77 z77Var = (z77) ((Map.Entry) it.next()).getValue();
            hbaVar.q0(fba.b(xfcVar, z77.E0(z77Var.k), z77Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // rpf
    public final int Z0(View view) {
        return cc9.x(view) + ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).rightMargin;
    }

    @Override // v63
    public final long a(long j) {
        return 0L;
    }

    @Override // rpf
    public final int a0() {
        return ((cc9) this.b).C();
    }

    @Override // hze
    public final void b(int i) {
        rl2 rl2Var = ((ur8) this.b).I;
        if (rl2Var != null) {
            ArrayList arrayList = rl2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ql2 ql2Var = (ql2) obj;
                if (ql2Var.a == i) {
                    ql2Var.b.f(true, 1.0f);
                    rl2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // pj9
    public final void b0(int i, int i2) {
        dl9 dl9Var;
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var == null || (dl9Var = jm9Var.a.U3) == null) {
            return;
        }
        dl9Var.f(i, i2);
    }

    @Override // lna
    public final int b1() {
        return ((n2b) this.b).g0;
    }

    @Override // hze
    public final void c0(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null || (arrayList = bbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((bbb) ur8Var.d.T.get(i)).V = f;
    }

    @Override // pj9, fk9
    public final void d(gk9 gk9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                jm9 jm9Var = ((bk9) obj).W;
                if (jm9Var != null) {
                    om9 om9Var = jm9Var.a;
                    om9Var.r4(gk9Var);
                    om9Var.s3.D(gk9Var, true);
                    break;
                }
                break;
            default:
                wl9 wl9Var = ((tp9) obj).I;
                if (wl9Var != null) {
                    om9 om9Var2 = wl9Var.a;
                    om9Var2.r4(gk9Var);
                    om9Var2.s3.D(gk9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // hze
    public final void d0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.F = f;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override // uc9
    public final void e(boolean z) {
        fo5 fo5Var;
        pe8 pe8Var = (pe8) this.b;
        pe8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            fo5Var = ((e) pe8Var).parentLayout;
            fo5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        pe8Var.O.j1(true);
    }

    @Override // pj9
    public final void e0() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null) {
            om9 om9Var = jm9Var.a;
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.g();
            }
            om9Var.s3.onContentChanged();
        }
    }

    @Override // oe8
    public final void f() {
        xe8 xe8Var = (xe8) this.b;
        xe8Var.a.j0();
        xe8Var.b.j0();
    }

    @Override // hze
    public final void f0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.E = f;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override // afb
    public final boolean g(long j, int i, int i2, int i3, bfb bfbVar) {
        ImageReceiver imageReceiver;
        l09 l09Var;
        l09 l09Var2;
        bfbVar.b = null;
        bfbVar.c = null;
        qv8 qv8Var = (qv8) this.b;
        ov8 ov8Var = qv8Var.h;
        ArrayList arrayList = qv8Var.x;
        if (qv8Var.R < 0.2f) {
            bfbVar.b = ov8Var.getImageReceiver();
            bfbVar.c = null;
            bfbVar.a = ov8Var;
            bfbVar.h = 0.0f;
            bfbVar.i = pm.q.y;
            bfbVar.g = (View) qv8Var.getParent();
            bfbVar.d = qv8Var.H;
            bfbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                l09Var = null;
                l09Var2 = null;
                break;
            }
            l09 l09Var3 = (l09) arrayList.get(i4);
            if (l09Var3.e < 1.0f || l09Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                l09 d = ProfileStoriesView.d(i5 >= 0 ? (l09) arrayList.get(i5) : null, i6 >= 0 ? (l09) arrayList.get(i6) : null, l09Var3);
                imageReceiver = l09Var3.b;
                l09Var2 = d;
                l09Var = l09Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        bfbVar.c = imageReceiver;
        bfbVar.b = null;
        bfbVar.a = qv8Var;
        bfbVar.h = 0.0f;
        bfbVar.i = pm.q.y;
        bfbVar.g = (View) qv8Var.getParent();
        if (l09Var == null || l09Var2 == null) {
            bfbVar.f = null;
            return true;
        }
        bfbVar.f = new si(this, new RectF(l09Var.m), l09Var, new RectF(l09Var2.m), l09Var2);
        return true;
    }

    @Override // v63
    public final long g0() {
        return 0L;
    }

    @Override // w19
    public final Object get() {
        return new pea((lma) ((v19) this.b).get());
    }

    @Override // g31
    public final void h(h31 h31Var, r21 r21Var, ct0 ct0Var, e52 e52Var) {
        ((fj8) this.b).g(true, r21Var, ct0Var, e52Var);
    }

    @Override // jj8
    public final void h0(z77 z77Var) {
        ((web) ((xb8) this.b).u1).f(false);
    }

    @Override // hze
    public final void i(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.u0 = f;
        bbbVar.j = true;
        ur8Var.b();
    }

    @Override // hze
    public final void i0(float f, int i) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null || (arrayList = bbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((bbb) ur8Var.d.T.get(i)).W = f;
    }

    @Override // hmf
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override // uc9
    public final boolean j(int i) {
        return ((pe8) this.b).P.d(i) == 0;
    }

    @Override // fk9
    public final boolean j0(gk9 gk9Var) {
        return false;
    }

    @Override // pj9
    public final void k() {
        bk9 bk9Var = (bk9) this.b;
        jm9 jm9Var = bk9Var.W;
        if (jm9Var != null) {
            jm9Var.a.c4(bk9Var.a);
        }
    }

    @Override // fk9
    public final boolean l() {
        tp9 tp9Var = (tp9) this.b;
        wl9 wl9Var = tp9Var.I;
        if (wl9Var == null || tp9Var.a == null) {
            return false;
        }
        return wl9Var.a.e5();
    }

    @Override // g31
    public final void l0(h31 h31Var, r21 r21Var, s21 s21Var, lx lxVar) {
        ((fj8) this.b).g(false, r21Var, s21Var, lxVar);
    }

    @Override // hze
    public final void m0(float f) {
        bbb bbbVar = ((ur8) this.b).d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.a0 = f;
        bbbVar.j = true;
    }

    @Override // v63
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override // hze
    public final void n0() {
        ((ur8) this.b).p(null);
    }

    @Override // v63
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // uc9
    public final boolean o0(int i) {
        pe8 pe8Var = (pe8) this.b;
        ur6 ur6Var = pe8Var.N;
        return pe8Var.b.containsKey(ur6Var != null ? Integer.valueOf(((ds6) ur6Var.e.get(i)).C) : ((hs6) pe8Var.f.get(i)).B);
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
        pm.h3(new jj9(this, (byte) 26));
    }

    @Override // znf
    public final void onStateChanged(boolean z, int i) {
        i2a i2aVar = (i2a) this.b;
        if (i == 4) {
            i2aVar.dismiss();
        } else {
            pm.r(i2aVar.e0);
            pm.i3(i2aVar.e0, 16L);
        }
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // jj8
    public final void p(z77 z77Var) {
        ((web) ((xb8) this.b).u1).f(true);
    }

    @Override // zka
    public final c8 p0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        wx5 wx5Var = (wx5) this.b;
        int A = wx5Var.A();
        wx5Var.b(i, str, new pv6((Object) runnable, z2, (Object) wx5Var, (byte) 24), z);
        View z3 = wx5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // hze
    public final void q(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.G = f;
        bbbVar.j = true;
        ur8Var.b();
    }

    @Override // v63
    public final long q0(long j) {
        return 1L;
    }

    @Override // v63
    public final n79 r(long j) {
        return (n79) this.b;
    }

    @Override // v63
    public final long r0(long j, long j2) {
        return 1L;
    }

    @Override // fk9
    public final void s(int i, int i2) {
        dl9 dl9Var;
        tp9 tp9Var = (tp9) this.b;
        wl9 wl9Var = tp9Var.I;
        if (wl9Var == null || tp9Var.a == null || (dl9Var = wl9Var.a.U3) == null) {
            return;
        }
        dl9Var.f(i, i2);
    }

    @Override // hze
    public final void s0(float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.t0 = f;
        bbbVar.j = true;
        ur8Var.y(true);
    }

    @Override // zka
    public final void t() {
        ((wx5) this.b).k();
    }

    @Override // hze
    public final void u(long j, boolean z) {
        ur8 ur8Var = (ur8) this.b;
        if (!z) {
            ur8Var.m(j);
            return;
        }
        bof bofVar = ur8Var.e;
        if (bofVar != null) {
            bofVar.p0(j, true);
            return;
        }
        if (ur8Var.i()) {
            ur8Var.I.m(j, true);
            return;
        }
        bof bofVar2 = ur8Var.H;
        if (bofVar2 != null) {
            bofVar2.p0(j, false);
        }
    }

    @Override // hze
    public final void u0(int i, long j) {
        ArrayList arrayList;
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null || (arrayList = bbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((bbb) ur8Var.d.T.get(i)).X = j;
    }

    @Override // hze
    public final void v() {
        ur8 ur8Var = (ur8) this.b;
        ur8Var.s(null, null, true);
        neb nebVar = ((deb) ur8Var).G0;
        deb debVar = nebVar.b1;
        if (debVar != null) {
            debVar.s(null, null, true);
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            sdbVar.h0();
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null) {
            eebVar.setHasRoundVideo(false);
        }
        bbb bbbVar = nebVar.O1;
        if (bbbVar != null) {
            File file = bbbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bbbVar = nebVar.O1;
                bbbVar.o0 = null;
            }
            if (bbbVar.p0 != null) {
                try {
                    new File(nebVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                nebVar.O1.p0 = null;
            }
        }
    }

    @Override // pj9
    public final void v0() {
        jm9 jm9Var = ((bk9) this.b).W;
        if (jm9Var != null) {
            jm9Var.a.f4();
        }
    }

    @Override // hze
    public final void w(boolean z, float f) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar != null) {
            bbbVar.Z = f;
            bbbVar.j = true;
            bof bofVar = ur8Var.e;
            if (bofVar == null || bofVar.U() == -9223372036854775807L) {
                return;
            }
            ur8Var.m((long) (f * ur8Var.e.U()));
        }
    }

    @Override // hze
    public final void w0(long j) {
        ur8 ur8Var = (ur8) this.b;
        bbb bbbVar = ur8Var.d;
        if (bbbVar == null) {
            return;
        }
        bbbVar.D = j;
        bbbVar.j = true;
        ur8Var.w(true);
    }

    @Override // lna
    public final void x(boolean z) {
        n2b n2bVar = (n2b) this.b;
        zn0 zn0Var = n2bVar.c0;
        if (zn0Var != null) {
            zn0Var.a(z, true);
        }
        d65 d65Var = n2bVar.s;
        if (d65Var != null) {
            d65Var.invalidate();
        }
    }

    public final void x0() {
        af9 af9Var = ((cf9) this.b).d;
        if (af9Var != null) {
            ze9 ze9Var = af9Var.s;
            if (ze9Var != null) {
                af9Var.cancelRunnable(ze9Var);
                af9Var.s = null;
            }
            ze9 ze9Var2 = new ze9(af9Var, (byte) 2);
            af9Var.s = ze9Var2;
            af9Var.postRunnable(ze9Var2, 1L);
        }
    }

    @Override // v63
    public final long y(long j, long j2) {
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0357, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup y0(Activity activity, int i) {
        boolean z;
        String str;
        uc8 uc8Var;
        om omVar;
        int i2;
        String str2;
        vc8 vc8Var = (vc8) this.b;
        ArrayList arrayList = vc8Var.E1;
        ArrayList arrayList2 = vc8Var.F1;
        boolean z2 = false;
        boolean z3 = i != 0;
        if (z3) {
            uc8 uc8Var2 = new uc8(activity);
            TextView textView = new TextView(activity);
            uc8Var2.a = textView;
            int i3 = ave.A6;
            int i4 = vc8.H1;
            wue wueVar = vc8Var.K0;
            boolean z4 = vc8Var.C1;
            bwe.X(textView, i3, wueVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((rf6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z5 = rf6.a0;
            uc8Var2.addView(textView, g2i.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 17 : 64 : 72.0f, 10.0f, z5 ? 72.0f : z4 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            uc8Var2.b = textView2;
            bwe.X(textView2, ave.t6, vc8Var.K0);
            qp8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(rf6.a0 ? 5 : 3);
            boolean z6 = rf6.a0;
            uc8Var2.addView(textView2, g2i.d(-2, -2.0f, z6 ? 5 : 3, z6 ? z4 ? 17 : 64 : 72.0f, 35.0f, z6 ? 72.0f : z4 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            uc8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            bwe.s(imageView, ave.g6, vc8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z7 = rf6.a0;
            uc8Var2.addView(imageView, g2i.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 20.0f, 20.0f, z7 ? 20.0f : 0.0f, 0.0f));
            uc8Var = uc8Var2;
            if (!z4) {
                Switch r8 = new Switch(activity, null);
                uc8Var2.d = r8;
                int i5 = ave.G6;
                int i6 = ave.H6;
                int i7 = ave.X5;
                r8.d(i5, i6, i7, i7);
                uc8Var2.addView(r8, g2i.d(37, 40.0f, (rf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                uc8Var = uc8Var2;
            }
        } else {
            ?? t1Var = new t1((byte) 9, activity, z2);
            t1Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = vc8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((om) arrayList2.get(0)).c(true);
                z = false;
            } else {
                t9d t9dVar = tL_userContact_old2.status;
                if (t9dVar == null || t9dVar.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = rf6.d0(vc8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.s(pm.M(30.0f));
            nd0Var.p(tL_userContact_old2);
            wf0 wf0Var = new wf0(activity);
            wf0Var.setRoundRadius(pm.M(40.0f));
            wf0Var.g(tL_userContact_old2, nd0Var);
            t1Var.addView(wf0Var, g2i.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            qp8.w(textView3, 1, 17.0f);
            bwe.X(textView3, ave.d5, vc8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            t1Var.addView(textView3, g2i.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            uc8Var = t1Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                bwe.X(textView4, ave.l5, vc8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                t1Var.addView(textView4, g2i.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                uc8Var = t1Var;
            }
        }
        if (z3) {
            uc8 uc8Var3 = uc8Var;
            int i8 = vc8Var.y1;
            char c = 2;
            if (i < i8 || i >= vc8Var.z1) {
                omVar = (om) arrayList.get(i - vc8Var.A1);
                int i9 = omVar.c;
                if (i9 == 1) {
                    i2 = org.telegram.messenger.beta.R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = org.telegram.messenger.beta.R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = org.telegram.messenger.beta.R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = org.telegram.messenger.beta.R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(omVar.a(true)) ? org.telegram.messenger.beta.R.drawable.msg_work : org.telegram.messenger.beta.R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = org.telegram.messenger.beta.R.drawable.msg_info;
                }
            } else {
                omVar = (om) arrayList2.get(i - i8);
                i2 = org.telegram.messenger.beta.R.drawable.msg_calls;
            }
            boolean z8 = i != vc8Var.x1 - 1;
            uc8Var3.a.setText(omVar.c(true));
            TextView textView5 = uc8Var3.b;
            int i10 = omVar.c;
            if (i10 == 4) {
                str2 = rf6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = rf6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = rf6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(omVar.a(true)) ? rf6.M0(2131751715, null) : rf6.M0(2131751714, null);
            } else {
                int indexOf = omVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = omVar.b.substring(0, indexOf);
                    if (omVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = rf6.M0(2131746823, null);
                                break;
                            case 2:
                                substring = rf6.M0(2131746825, null);
                                break;
                            case 3:
                                substring = rf6.M0(2131746824, null);
                                break;
                            case 4:
                                substring = rf6.M0(2131746813, null);
                                break;
                            case 5:
                                substring = rf6.M0(2131746814, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = uc8Var3.d;
            if (r2 != null) {
                r2.c(omVar.d, false);
            }
            uc8Var3.c.setImageResource(i2);
            uc8Var3.e = z8;
            uc8Var3.setWillNotDraw(!z8);
        }
        return uc8Var;
    }

    @Override // afb
    public final void z(long j, int i, hb8 hb8Var) {
        qv8 qv8Var = (qv8) this.b;
        int i2 = ProfileStoriesView.w0;
        qv8Var.f(true, false);
        hb8Var.run();
    }

    public void z0() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override // q88
    public final void Q() {
    }

    @Override // fk9
    public final void k0() {
    }

    @Override // fk9
    public final void T0(gk9 gk9Var) {
    }

    @Override // q88
    public final void Y(led ledVar) {
    }

    @Override // afb
    public final void c(boolean z) {
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // v63
    public final long m(long j, long j2) {
        return j2;
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
