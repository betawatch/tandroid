// default package

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n30 extends p7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                jl3 jl3Var = (jl3) obj;
                t7 t7Var = jl3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (jl3Var.s2 == null) {
                    return true;
                }
                jl3Var.finishFragment();
                return false;
            case 19:
                ((xe8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // p7
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                jl3 jl3Var = (jl3) this.b;
                aVar = ((e) jl3Var).actionBar;
                return !aVar.D() && jl3Var.a4 == null;
            default:
                return super.c();
        }
    }

    @Override // p7
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.a2;
                profileActivity.a2 = !z;
                if (z) {
                    woa woaVar = profileActivity.X0;
                    woaVar.e.clearFocus();
                    pm.x1(woaVar.e);
                }
                if (profileActivity.a2) {
                    profileActivity.X0.getSearchField().setText("");
                }
                return profileActivity.I3(profileActivity.a2);
            default:
                return super.e();
        }
    }

    @Override // p7
    public final void f() {
        switch (this.a) {
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                i5g i5gVar = wallpapersListActivity.L;
                i5gVar.n = null;
                i5gVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(rf6.M0(2131745345, null));
                break;
        }
    }

    @Override // p7
    public final void g() {
        switch (this.a) {
            case 23:
                ((tla) this.b).e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
                break;
        }
    }

    @Override // p7
    public final void h() {
        j35 j35Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e40 e40Var = (e40) obj;
                if (e40Var.p1) {
                    e40Var.o1 = false;
                    e40Var.p1 = false;
                    e40Var.s0 = true;
                    e40Var.s1.E(null);
                    t7 t7Var = e40Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                vg1 vg1Var = (vg1) obj;
                vg1Var.A0 = "";
                vg1Var.M.setVisibility(0);
                if (vg1Var.Y) {
                    vg1Var.Y = false;
                    vg1Var.f1(true);
                    break;
                }
                break;
            case 2:
                y32 y32Var = (y32) obj;
                y32Var.q0 = false;
                y32Var.V.setVisibility(0);
                m32 m32Var = y32Var.N;
                vb9 adapter = m32Var.getAdapter();
                q32 q32Var = y32Var.P;
                if (adapter != q32Var) {
                    m32Var.setAdapter(q32Var);
                    int i = y32Var.r0;
                    if (i != -1 && i < q32Var.b()) {
                        y32Var.T.g1(y32Var.r0, y32Var.s0);
                    }
                }
                y32Var.r0 = -1;
                q32Var.f();
                y32Var.S.Y(null, true);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                x42Var.x0 = false;
                x42Var.y0 = false;
                x42Var.l0.G(null);
                x42Var.x0();
                x42Var.j0.setVisibility(0);
                x42Var.h0.setVisibility(0);
                x42Var.k0.setVisibility(8);
                x42Var.O.setVisibility(8);
                x42Var.y0();
                break;
            case 4:
                wa2 wa2Var = (wa2) obj;
                wa2Var.e.G(null);
                wa2Var.R = false;
                wa2Var.b.setAdapter(wa2Var.a);
                wa2Var.a.f();
                wa2Var.b.setFastScrollVisible(true);
                wa2Var.b.setVerticalScrollBarEnabled(false);
                wa2Var.d.setShowAtCenter(false);
                wa2Var.d.b();
                break;
            case 5:
                ig2 ig2Var = (ig2) obj;
                ig2Var.e.F(null);
                ig2Var.r1 = false;
                pv pvVar = ig2Var.c;
                pvVar.a2 = false;
                pvVar.b2 = false;
                pvVar.setAdapter(ig2Var.a);
                ig2Var.a.f();
                ig2Var.c.setFastScrollVisible(true);
                ig2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = null;
                za zaVar = kh2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.f0 = null;
                contactsActivity.H = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.l0();
                break;
            case 8:
                sy2 sy2Var = (sy2) obj;
                q32 q32Var2 = sy2Var.d;
                q32Var2.getClass();
                q32Var2.e = null;
                sy2Var.f = false;
                sy2Var.e = false;
                sy2Var.a.setAdapter(sy2Var.c);
                sy2Var.a.setFastScrollVisible(true);
                break;
            case 9:
                uh3 uh3Var = (uh3) obj;
                uh3Var.a.getActionBar().t(false);
                uh3Var.b.getSimpleActionBar().y(false);
                break;
            case 10:
                jl3 jl3Var = (jl3) obj;
                xk3 xk3Var = jl3Var.b0;
                if (xk3Var != null) {
                    ArrayList arrayList = xk3Var.K;
                    if (!arrayList.isEmpty() && xk3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((yj4) arrayList.get(i2)).h) {
                                ((rk3) xk3Var.M).a((yj4) arrayList.get(i2));
                            }
                        }
                    }
                }
                jl3Var.o2 = false;
                jl3Var.p2 = false;
                il3 il3Var = jl3Var.i0[0];
                if (il3Var != null) {
                    il3Var.a.setEmptyView(jl3Var.b3 == 0 ? il3Var.x : null);
                    jl3Var.u5(false, false, true, false);
                }
                jl3Var.G5(false, false);
                ws7.e().k(ws7.A4, Boolean.TRUE);
                jl3Var.b0.setCloseButtonVisible(false);
                jl3Var.F5(true);
                jl3Var.e3();
                j35Var = ((e) jl3Var).glassEngine;
                j35Var.g();
                break;
            case 11:
                ((i15) obj).a1(null);
                break;
            case 12:
                ch5 ch5Var = (ch5) obj;
                if (ch5Var.Q) {
                    ch5Var.f.E(null);
                    ch5Var.Q = false;
                    ch5Var.d.setAdapter(ch5Var.e);
                    break;
                }
                break;
            case 13:
                ((bw5) obj).j0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.o0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vg6 vg6Var = (vg6) obj;
                vg6Var.x0 = false;
                vg6Var.y0 = false;
                vg6Var.W.G(null);
                vg6Var.W0();
                woa woaVar = vg6Var.Z;
                if (woaVar != null) {
                    woaVar.setVisibility(0);
                }
                vg6Var.U.setVisibility(0);
                vg6Var.S.setVisibility(0);
                vg6Var.V.setAdapter(null);
                vg6Var.V.setVisibility(8);
                vg6Var.V0(false);
                break;
            case 16:
                i47 i47Var = (i47) ((wv0) obj).b;
                i47Var.y = false;
                i47Var.k(null);
                break;
            case 17:
                wq7 wq7Var = (wq7) obj;
                wq7Var.J = false;
                wq7Var.o0(null);
                wq7Var.q0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(rf6.M0(2131747747, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                mi9 mi9Var = (mi9) obj;
                mi9Var.f = null;
                if (mi9Var.b != null) {
                    mi9Var.d.setVisibility(8);
                    mi9Var.b.setAdapter(mi9Var.a);
                    break;
                }
                break;
            case 22:
                jfa jfaVar = (jfa) obj;
                jfaVar.a.a(false, true);
                jfaVar.v0(false, true);
                jfaVar.c.j3.O(false);
                break;
            case 23:
                tla tlaVar = (tla) obj;
                gs1 gs1Var = tlaVar.A0;
                ImageView imageView = tlaVar.i0;
                tlaVar.M0 = false;
                tlaVar.N0 = null;
                t7 t7Var2 = tlaVar.d0;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(0);
                }
                if (imageView != null && tlaVar.W(0.0f) > 0.5f) {
                    imageView.setVisibility(0);
                }
                if (gs1Var != null) {
                    gs1Var.d.P(new y42((byte) 3));
                    gs1Var.h = 0L;
                    gs1Var.g(false);
                }
                kka kkaVar = tlaVar.M;
                if (kkaVar != null) {
                    hh1 hh1Var = kkaVar.a;
                    pu1 pu1Var = hh1Var.Ed;
                    if (pu1Var != null) {
                        pu1Var.h();
                    }
                    hh1Var.L3 = false;
                    hh1Var.v0 = false;
                    hh1Var.hd(false);
                    hh1Var.Ld();
                }
                tlaVar.L0 = false;
                tlaVar.setSearchItemVisibility(0);
                tlaVar.U.G(null, true);
                tlaVar.W.G(null, true);
                tlaVar.V.G(null, true);
                tlaVar.a0.F(null, true);
                hla hlaVar = tlaVar.L;
                if (hlaVar != null) {
                    hlaVar.E(null, null);
                }
                tlaVar.Y0(false);
                d79 d79Var = tlaVar.j0;
                if (d79Var != null) {
                    d79Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(t43.h).start();
                }
                if (tlaVar.q0) {
                    tlaVar.q0 = false;
                    break;
                } else {
                    tlaVar.E1(false);
                    break;
                }
                break;
            case 24:
                xz7 xz7Var = (xz7) obj;
                xz7Var.c = false;
                xz7Var.d = null;
                xz7Var.b.j3.O(true);
                xz7Var.b.B0(0);
                break;
            case 25:
                ((l6f) obj).E0(false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.K);
                wallpapersListActivity.J.invalidate();
                wallpapersListActivity.L.E(null, true);
                wallpapersListActivity.N.setSearchFieldCaption(null);
                f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ee, code lost:
    
        if (r7.O == false) goto L106;
     */
    @Override // p7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View I;
        a aVar;
        j35 j35Var;
        e1a e1aVar;
        e1a e1aVar2;
        byte b = this.a;
        rc9 rc9Var = null;
        r5 = false;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                e40 e40Var = (e40) obj;
                l86 l86Var = e40Var.r1;
                int M0 = l86Var.M0();
                e40Var.k2 = M0;
                View m = l86Var.m(M0);
                e40Var.l2 = m == null ? 0 : m.getTop();
                e40Var.p1 = true;
                e40Var.n0(false);
                e40Var.s1.f();
                t7 t7Var = e40Var.c2;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((vg1) obj).M.setVisibility(8);
                break;
            case 2:
                y32 y32Var = (y32) obj;
                y32Var.q0 = true;
                m32 m32Var = y32Var.N;
                View childAt = m32Var.getChildAt(0);
                if (childAt != null && (I = m32Var.I(childAt)) != null) {
                    rc9Var = m32Var.W(I);
                }
                y32Var.r0 = rc9Var != null ? rc9Var.b() : -1;
                y32Var.s0 = childAt != null ? childAt.getTop() - m32Var.getPaddingTop() : 0;
                y32Var.V.setVisibility(8);
                y32Var.d.z0(y32Var.U.getSearchField(), true);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                x42Var.x0 = true;
                x42Var.d.z0(x42Var.Q.getSearchField(), true);
                break;
            case 4:
                wa2 wa2Var = (wa2) obj;
                wa2Var.R = true;
                wa2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((ig2) obj).r1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.H = true;
                contactsActivity.l0();
                break;
            case 8:
                ((sy2) obj).f = true;
                break;
            case 9:
                uh3 uh3Var = (uh3) obj;
                uh3Var.a.getActionBar().I("");
                poa simpleActionBar = uh3Var.b.getSimpleActionBar();
                if (simpleActionBar.V(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                uh3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                jl3 jl3Var = (jl3) obj;
                jl3Var.o2 = true;
                t7 t7Var2 = jl3Var.I1;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                jl3Var.p3();
                il3 il3Var = jl3Var.i0[0];
                if (il3Var != null) {
                    if (jl3Var.s2 != null) {
                        il3Var.a.i1();
                        sk3 sk3Var = jl3Var.G0;
                        if (sk3Var != null) {
                            u98 u98Var = sk3Var.e0;
                            if (u98Var.k1) {
                                u98Var.k1 = false;
                                u98Var.R0(false);
                            }
                        }
                    }
                    if (!jl3Var.q2) {
                        wj5 wj5Var = jl3Var.t0;
                        if (wj5Var != null) {
                            wj5Var.f(true);
                        }
                        wj5 wj5Var2 = jl3Var.u0;
                        if (wj5Var2 != null) {
                            wj5Var2.f(true);
                        }
                    }
                }
                bk3 bk3Var = jl3Var.I0;
                if (bk3Var != null && bk3Var.getPremiumHint() != null) {
                    jl3Var.I0.getPremiumHint().f(true);
                }
                if (!jl3Var.O) {
                    jl3Var.f5(0.0f);
                }
                jl3Var.G5(false, false);
                aVar = ((e) jl3Var).actionBar;
                aVar.setBackButtonContentDescription(rf6.M0(2131754874, null));
                ws7.e().k(ws7.A4, new Object[0]);
                j35Var = ((e) jl3Var).glassEngine;
                j35Var.g();
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null && (e1aVar2 = sk3Var2.h0) != null) {
                    e1aVar2.c = fn3.d;
                }
                if (sk3Var2 == null || (e1aVar = sk3Var2.h0) == null || !e1aVar.M()) {
                    ArrayList arrayList = (ArrayList) jl3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!jl3Var.y3) {
                            break;
                        }
                    }
                }
                jl3Var.p2 = true;
                if (!jl3Var.v3) {
                    jl3Var.u5(true, false, true, false);
                }
                jl3Var.b0.setCloseButtonVisible(true);
                jl3Var.F5(true);
                jl3Var.e3();
                break;
            case 11:
                i15 i15Var = (i15) obj;
                rb9 rb9Var = i15Var.m1;
                float Y0 = i15Var.Y0();
                if (Y0 != -3.4028235E38f) {
                    float f = pm.m;
                    if (Y0 > f && Y0 != Float.MAX_VALUE) {
                        i15Var.l2 = true;
                        rb9Var.C0(0, ((int) (Y0 - f)) + 1, t43.h);
                        break;
                    }
                } else {
                    i15Var.l1.g1(1, (pm.m - 1) - ((int) rb9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((vg6) obj).x0 = true;
                break;
            case 16:
                ((i47) ((wv0) obj).b).y = true;
                break;
            case 17:
                ((wq7) obj).J = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                xe8 xe8Var = (xe8) obj;
                xe8Var.a.getActionBar().I("");
                xe8Var.b.getActionBar().I("");
                xe8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                jfa jfaVar = (jfa) obj;
                jfaVar.a.a(true, true);
                jfaVar.f.J("");
                jfaVar.v0(false, true);
                jfaVar.c.j3.O(false);
                break;
            case 23:
                tla tlaVar = (tla) obj;
                tlaVar.M0 = true;
                gs1 gs1Var = tlaVar.A0;
                if (gs1Var != null) {
                    if ((tlaVar.getSelectedTab() == 11 || tlaVar.getSelectedTab() == 12) && gs1Var.a()) {
                        z = true;
                    }
                    gs1Var.g(z);
                }
                ImageView imageView = tlaVar.i0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                t7 t7Var3 = tlaVar.d0;
                if (t7Var3 != null) {
                    t7Var3.setVisibility(8);
                }
                tlaVar.setSearchItemVisibility(8);
                tlaVar.Y0(true);
                d79 d79Var = tlaVar.j0;
                if (d79Var != null) {
                    d79Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(t43.h).start();
                    break;
                }
                break;
            case 24:
                xz7 xz7Var = (xz7) obj;
                xz7Var.c = true;
                xz7Var.b.j3.O(true);
                xz7Var.b.B0(0);
                break;
            case 25:
                l6f l6fVar = (l6f) obj;
                l6fVar.E0(true);
                i6f i6fVar = l6fVar.v0;
                if (!i6fVar.h0.equals("")) {
                    i6fVar.L(i6fVar.e[0], i6fVar.getCurrentPosition(), "", false);
                }
                l6fVar.v0.setAlpha(0.0f);
                l6fVar.v0.t0.e(true, false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.L);
                wallpapersListActivity.J.invalidate();
                break;
        }
    }

    @Override // p7
    public final void j(yj4 yj4Var) {
        switch (this.a) {
            case 2:
                y32 y32Var = (y32) this.b;
                x32 x32Var = y32Var.S;
                x32Var.V.remove(yj4Var);
                x32Var.Y(y32Var.U.getSearchField().getText().toString(), false);
                x32Var.a0(null, null, true);
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                vg1 vg1Var = (vg1) obj;
                vg1Var.Y = true;
                vg1Var.A0 = editTextBoldCursor.getText().toString();
                vg1Var.f1(true);
                break;
            case 19:
                xe8 xe8Var = (xe8) obj;
                xe8Var.a.getActionBar().H();
                xe8Var.b.getActionBar().H();
                break;
            case 23:
                kka kkaVar = ((tla) obj).M;
                if (kkaVar != null) {
                    kkaVar.a.U7();
                    break;
                }
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        rb9 rb9Var;
        pv pvVar;
        sk3 sk3Var;
        e1a e1aVar;
        hla hlaVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                e40 e40Var = (e40) obj;
                d40 d40Var = e40Var.s1;
                if (length > 0) {
                    d40Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    e40Var.o1 = false;
                    d40Var.E(null);
                    break;
                }
            case 2:
                ((y32) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                ke keVar = x42Var.h0;
                pv pvVar2 = x42Var.j0;
                rb9 rb9Var2 = x42Var.k0;
                u42 u42Var = x42Var.l0;
                if (u42Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        x42Var.y0 = true;
                        x42Var.Q.setShowSearchProgress(true);
                        pvVar2.setVisibility(8);
                        keVar.setVisibility(8);
                        x42Var.y0();
                        if (rb9Var2.getAdapter() != u42Var) {
                            rb9Var2.setAdapter(u42Var);
                        }
                        rb9Var2.setVisibility(0);
                        x42Var.z0 = u42Var.f.isEmpty();
                        x42Var.x0();
                    } else {
                        pvVar2.setVisibility(0);
                        keVar.setVisibility(0);
                        rb9Var2.setAdapter(null);
                        x42Var.y0();
                        rb9Var2.setVisibility(8);
                        x42Var.O.setVisibility(8);
                    }
                    u42Var.G(obj2);
                    break;
                }
                break;
            case 4:
                wa2 wa2Var = (wa2) obj;
                if (wa2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (rb9Var = wa2Var.b) != null) {
                        vb9 adapter = rb9Var.getAdapter();
                        q32 q32Var = wa2Var.e;
                        if (adapter != q32Var) {
                            wa2Var.b.setAdapter(q32Var);
                            wa2Var.e.f();
                            wa2Var.b.setFastScrollVisible(false);
                            wa2Var.b.setVerticalScrollBarEnabled(true);
                            wa2Var.d.b();
                        }
                    }
                    wa2Var.e.G(obj3);
                    break;
                }
                break;
            case 5:
                ig2 ig2Var = (ig2) obj;
                if (ig2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = ig2Var.c.getAdapter() == null ? 0 : ig2Var.c.getAdapter().b();
                    ig2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (pvVar = ig2Var.c) != null) {
                        vb9 adapter2 = pvVar.getAdapter();
                        eg2 eg2Var = ig2Var.a;
                        if (adapter2 != eg2Var) {
                            pv pvVar3 = ig2Var.c;
                            pvVar3.a2 = false;
                            pvVar3.b2 = false;
                            pvVar3.setAdapter(eg2Var);
                            if (b3 == 0) {
                                ig2Var.K0(0);
                            }
                        }
                    }
                    ig2Var.G1.setVisibility(8);
                    ig2Var.F1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = kh2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.f0 = obj5;
                    if (obj5.isEmpty()) {
                        contactsActivity.y = false;
                        contactsActivity.h.G(null);
                        rb9 rb9Var3 = contactsActivity.d;
                        if (rb9Var3 != null) {
                            rb9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        rb9 rb9Var4 = contactsActivity.d;
                        if (rb9Var4 != null) {
                            rb9Var4.setAdapter(contactsActivity.h);
                            contactsActivity.d.setSectionsType(0);
                            contactsActivity.h.f();
                            contactsActivity.d.setFastScrollVisible(false);
                            contactsActivity.d.setVerticalScrollBarEnabled(true);
                        }
                        contactsActivity.c.e(true, true);
                        contactsActivity.h.G(obj5);
                        break;
                    }
                }
                break;
            case 8:
                String obj6 = editTextBoldCursor.getText().toString();
                boolean isEmpty = TextUtils.isEmpty(obj6);
                sy2 sy2Var = (sy2) obj;
                q32 q32Var2 = sy2Var.d;
                if (isEmpty) {
                    q32Var2.getClass();
                    q32Var2.e = null;
                    sy2Var.e = false;
                    sy2Var.a.setAdapter(sy2Var.c);
                    sy2Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    q32Var2.getClass();
                    if (obj6 == null) {
                        q32Var2.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) q32Var2.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        q32Var2.h = timer2;
                        timer2.schedule(new qy2(q32Var2, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        sy2Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                uh3 uh3Var = (uh3) obj;
                uh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                uh3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                jl3 jl3Var = (jl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((sk3Var = jl3Var.G0) != null && (e1aVar = sk3Var.h0) != null && e1aVar.M()) || jl3Var.y3 || jl3Var.O)) {
                    jl3Var.p2 = true;
                    if (!jl3Var.v3) {
                        jl3Var.u5(true, false, true, false);
                    }
                }
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null) {
                    View currentView = sk3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(sk3Var2.Q0) ? true : !sk3Var2.k0;
                    sk3Var2.Q0 = obj7;
                    sk3Var2.O(currentView, sk3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((i15) obj).a1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ch5 ch5Var = (ch5) obj;
                ch5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != ch5Var.Q) {
                    ch5Var.Q = z2;
                    rb9 rb9Var5 = ch5Var.d;
                    if (rb9Var5 != null) {
                        rb9Var5.setAdapter(!isEmpty2 ? ch5Var.f : ch5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                bw5 bw5Var = (bw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    bw5Var.y = true;
                    xv5 xv5Var = bw5Var.s;
                    if (!xv5Var.h) {
                        xv5Var.h = true;
                        xv5Var.f();
                    }
                    bw5Var.s.E(editTextBoldCursor.getText().toString());
                    bw5Var.h.setFastScrollVisible(false);
                    bw5Var.h.setVerticalScrollBarEnabled(true);
                    bw5Var.r.e(true, true);
                    bw5Var.r.setStickerType(1);
                    bw5Var.r.d.setText(rf6.M0(2131747703, null));
                    bw5Var.r.e.setText(rf6.M0(2131745336, null));
                    break;
                } else {
                    bw5Var.j0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.o0(obj9);
                int length2 = obj9.length();
                rb9 rb9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (rb9Var6 != null) {
                        rb9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (rb9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vg6 vg6Var = (vg6) obj;
                if (vg6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vg6Var.y0 = true;
                        vg6Var.r.setShowSearchProgress(true);
                        woa woaVar = vg6Var.Z;
                        if (woaVar != null) {
                            woaVar.setVisibility(8);
                        }
                        vg6Var.U.setVisibility(8);
                        vg6Var.S.setVisibility(8);
                        vb9 adapter3 = vg6Var.V.getAdapter();
                        u42 u42Var2 = vg6Var.W;
                        if (adapter3 != u42Var2) {
                            vg6Var.V.setAdapter(u42Var2);
                        }
                        vg6Var.V.setVisibility(0);
                        vg6Var.z0 = vg6Var.W.b() == 0;
                    } else {
                        woa woaVar2 = vg6Var.Z;
                        if (woaVar2 != null) {
                            woaVar2.setVisibility(0);
                        }
                        vg6Var.U.setVisibility(0);
                        vg6Var.S.setVisibility(0);
                        vg6Var.V.setAdapter(null);
                        vg6Var.V.setVisibility(8);
                    }
                    vg6Var.W0();
                    vg6Var.X0();
                    vg6Var.W.G(obj10);
                    break;
                }
                break;
            case 16:
                ((i47) ((wv0) obj).b).k(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((wq7) obj).o0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(rf6.M0(2131747703, "NoResult"));
                        notificationsCustomSettingsActivity.c.b();
                        notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.d);
                        notificationsCustomSettingsActivity.d.f();
                        notificationsCustomSettingsActivity.a.setFastScrollVisible(false);
                        notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(true);
                    }
                    notificationsCustomSettingsActivity.d.F(obj11);
                    break;
                }
                break;
            case 19:
                xe8 xe8Var = (xe8) obj;
                xe8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                xe8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                mi9 mi9Var = (mi9) obj;
                if (obj12 == null) {
                    mi9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = mi9Var.f;
                    if (arrayList == null) {
                        mi9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < mi9Var.h.size(); i++) {
                        xbf xbfVar = (xbf) mi9Var.h.get(i);
                        if (xbfVar.d.startsWith(lowerCase)) {
                            mi9Var.f.add(0, xbfVar);
                        } else if (xbfVar.d.contains(lowerCase)) {
                            mi9Var.f.add(xbfVar);
                        }
                    }
                    mi9Var.c.f();
                }
                int length3 = obj12.length();
                rb9 rb9Var7 = mi9Var.b;
                if (length3 != 0) {
                    if (rb9Var7 != null) {
                        rb9Var7.setAdapter(mi9Var.c);
                        break;
                    }
                } else if (rb9Var7 != null) {
                    mi9Var.d.setVisibility(8);
                    mi9Var.b.setAdapter(mi9Var.a);
                    break;
                }
                break;
            case 22:
                ((jfa) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                String obj13 = editTextBoldCursor.getText().toString();
                tla tlaVar = (tla) obj;
                kka kkaVar = tlaVar.M;
                if (kkaVar != null) {
                    hh1 hh1Var = kkaVar.a;
                    t7 t7Var = hh1Var.o0;
                    if (t7Var != null) {
                        hh1Var.M3 = obj13;
                        t7Var.Q(obj13, false);
                    }
                    if (TextUtils.isEmpty(obj13) && tlaVar.N0 == null) {
                        hh1 hh1Var2 = kkaVar.a;
                        pu1 pu1Var = hh1Var2.Ed;
                        if (pu1Var != null) {
                            pu1Var.h();
                        }
                        hh1Var2.L3 = false;
                        hh1Var2.v0 = false;
                        hh1Var2.hd(false);
                        hh1Var2.Ld();
                    }
                }
                tlaVar.setSearchItemVisibility(8);
                tlaVar.L0 = (obj13.length() == 0 && tlaVar.N0 == null) ? false : true;
                tlaVar.post(new d5a(this, (byte) 19));
                int i2 = tlaVar.b0[0].y;
                if (i2 == 1) {
                    xka xkaVar = tlaVar.U;
                    if (xkaVar != null) {
                        xkaVar.G(obj13, true);
                        break;
                    }
                } else if (i2 == 3) {
                    xka xkaVar2 = tlaVar.W;
                    if (xkaVar2 != null) {
                        xkaVar2.G(obj13, true);
                        break;
                    }
                } else if (i2 == 4) {
                    xka xkaVar3 = tlaVar.V;
                    if (xkaVar3 != null) {
                        xkaVar3.G(obj13, true);
                        break;
                    }
                } else if (i2 == 7) {
                    uka ukaVar = tlaVar.a0;
                    if (ukaVar != null) {
                        ukaVar.F(obj13, true);
                        break;
                    }
                } else if (i2 == 11 && (hlaVar = tlaVar.L) != null) {
                    hlaVar.E(tlaVar.N0, obj13);
                    break;
                }
                break;
            case 24:
                xz7 xz7Var = (xz7) obj;
                xz7Var.d = editTextBoldCursor.getText().toString();
                xz7Var.b.j3.O(true);
                xz7Var.b.B0(0);
                break;
            case 25:
                String obj14 = editTextBoldCursor.getText().toString();
                i6f i6fVar = ((l6f) obj).v0;
                if (!i6fVar.h0.equals(obj14)) {
                    i6fVar.L(i6fVar.e[0], i6fVar.getCurrentPosition(), obj14, false);
                    break;
                }
                break;
            case 26:
                ((WallpapersListActivity) obj).L.E(editTextBoldCursor.getText().toString(), false);
                break;
        }
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r(yj4 yj4Var) {
    }
}
