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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m30 extends p7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                dk3 dk3Var = (dk3) obj;
                t7 t7Var = dk3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (dk3Var.s2 == null) {
                    return true;
                }
                dk3Var.finishFragment();
                return false;
            case 19:
                ((ec8) obj).finishFragment();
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
                dk3 dk3Var = (dk3) this.b;
                aVar = ((e) dk3Var).actionBar;
                return !aVar.D() && dk3Var.a4 == null;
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
                    zja zjaVar = profileActivity.X0;
                    zjaVar.e.clearFocus();
                    pm.x1(zjaVar.e);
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
                d5g d5gVar = wallpapersListActivity.L;
                d5gVar.n = null;
                d5gVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(md6.M0(2131745345, null));
                break;
        }
    }

    @Override // p7
    public final void g() {
        switch (this.a) {
            case 23:
                ((yga) this.b).e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
                break;
        }
    }

    @Override // p7
    public final void h() {
        n15 n15Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d40 d40Var = (d40) obj;
                if (d40Var.p1) {
                    d40Var.o1 = false;
                    d40Var.p1 = false;
                    d40Var.s0 = true;
                    d40Var.s1.E(null);
                    t7 t7Var = d40Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                pg1 pg1Var = (pg1) obj;
                pg1Var.A0 = "";
                pg1Var.M.setVisibility(0);
                if (pg1Var.Y) {
                    pg1Var.Y = false;
                    pg1Var.f1(true);
                    break;
                }
                break;
            case 2:
                l32 l32Var = (l32) obj;
                l32Var.q0 = false;
                l32Var.V.setVisibility(0);
                z22 z22Var = l32Var.N;
                d89 adapter = z22Var.getAdapter();
                d32 d32Var = l32Var.P;
                if (adapter != d32Var) {
                    z22Var.setAdapter(d32Var);
                    int i = l32Var.r0;
                    if (i != -1 && i < d32Var.b()) {
                        l32Var.T.g1(l32Var.r0, l32Var.s0);
                    }
                }
                l32Var.r0 = -1;
                d32Var.f();
                l32Var.S.Y(null, true);
                break;
            case 3:
                k42 k42Var = (k42) obj;
                k42Var.x0 = false;
                k42Var.y0 = false;
                k42Var.l0.G(null);
                k42Var.y0();
                k42Var.j0.setVisibility(0);
                k42Var.h0.setVisibility(0);
                k42Var.k0.setVisibility(8);
                k42Var.O.setVisibility(8);
                k42Var.z0();
                break;
            case 4:
                ba2 ba2Var = (ba2) obj;
                ba2Var.e.G(null);
                ba2Var.R = false;
                ba2Var.b.setAdapter(ba2Var.a);
                ba2Var.a.f();
                ba2Var.b.setFastScrollVisible(true);
                ba2Var.b.setVerticalScrollBarEnabled(false);
                ba2Var.d.setShowAtCenter(false);
                ba2Var.d.b();
                break;
            case 5:
                nf2 nf2Var = (nf2) obj;
                nf2Var.e.F(null);
                nf2Var.r1 = false;
                pv pvVar = nf2Var.c;
                pvVar.a2 = false;
                pvVar.b2 = false;
                pvVar.setAdapter(nf2Var.a);
                nf2Var.a.f();
                nf2Var.c.setFastScrollVisible(true);
                nf2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                pg2 pg2Var = (pg2) obj;
                pg2Var.n = null;
                za zaVar = pg2Var.a;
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
                contactsActivity.k0();
                break;
            case 8:
                sx2 sx2Var = (sx2) obj;
                d32 d32Var2 = sx2Var.d;
                d32Var2.getClass();
                d32Var2.e = null;
                sx2Var.f = false;
                sx2Var.e = false;
                sx2Var.a.setAdapter(sx2Var.c);
                sx2Var.a.setFastScrollVisible(true);
                break;
            case 9:
                rg3 rg3Var = (rg3) obj;
                rg3Var.a.getActionBar().t(false);
                rg3Var.b.getSimpleActionBar().y(false);
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                rj3 rj3Var = dk3Var.b0;
                if (rj3Var != null) {
                    ArrayList arrayList = rj3Var.K;
                    if (!arrayList.isEmpty() && rj3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((ei4) arrayList.get(i2)).h) {
                                ((lj3) rj3Var.M).a((ei4) arrayList.get(i2));
                            }
                        }
                    }
                }
                dk3Var.o2 = false;
                dk3Var.p2 = false;
                ck3 ck3Var = dk3Var.i0[0];
                if (ck3Var != null) {
                    ck3Var.a.setEmptyView(dk3Var.b3 == 0 ? ck3Var.x : null);
                    dk3Var.u5(false, false, true, false);
                }
                dk3Var.G5(false, false);
                jq7.e().k(jq7.A4, Boolean.TRUE);
                dk3Var.b0.setCloseButtonVisible(false);
                dk3Var.F5(true);
                dk3Var.e3();
                n15Var = ((e) dk3Var).glassEngine;
                n15Var.g();
                break;
            case 11:
                ((mz4) obj).a1(null);
                break;
            case 12:
                gf5 gf5Var = (gf5) obj;
                if (gf5Var.Q) {
                    gf5Var.f.E(null);
                    gf5Var.Q = false;
                    gf5Var.d.setAdapter(gf5Var.e);
                    break;
                }
                break;
            case 13:
                ((zt5) obj).i0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                qe6 qe6Var = (qe6) obj;
                qe6Var.x0 = false;
                qe6Var.y0 = false;
                qe6Var.W.G(null);
                qe6Var.W0();
                zja zjaVar = qe6Var.Z;
                if (zjaVar != null) {
                    zjaVar.setVisibility(0);
                }
                qe6Var.U.setVisibility(0);
                qe6Var.S.setVisibility(0);
                qe6Var.V.setAdapter(null);
                qe6Var.V.setVisibility(8);
                qe6Var.V0(false);
                break;
            case 16:
                a27 a27Var = (a27) ((sv0) obj).b;
                a27Var.y = false;
                a27Var.k(null);
                break;
            case 17:
                jo7 jo7Var = (jo7) obj;
                jo7Var.J = false;
                jo7Var.n0(null);
                jo7Var.r0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(md6.M0(2131747747, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                re9 re9Var = (re9) obj;
                re9Var.f = null;
                if (re9Var.b != null) {
                    re9Var.d.setVisibility(8);
                    re9Var.b.setAdapter(re9Var.a);
                    break;
                }
                break;
            case 22:
                xaa xaaVar = (xaa) obj;
                xaaVar.a.a(false, true);
                xaaVar.w0(false, true);
                xaaVar.c.j3.O(false);
                break;
            case 23:
                yga ygaVar = (yga) obj;
                yr1 yr1Var = ygaVar.A0;
                ImageView imageView = ygaVar.i0;
                ygaVar.M0 = false;
                ygaVar.N0 = null;
                t7 t7Var2 = ygaVar.d0;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(0);
                }
                if (imageView != null && ygaVar.W(0.0f) > 0.5f) {
                    imageView.setVisibility(0);
                }
                if (yr1Var != null) {
                    yr1Var.d.P(new l42((byte) 3));
                    yr1Var.h = 0L;
                    yr1Var.g(false);
                }
                ufa ufaVar = ygaVar.M;
                if (ufaVar != null) {
                    bh1 bh1Var = ufaVar.a;
                    du1 du1Var = bh1Var.Ed;
                    if (du1Var != null) {
                        du1Var.h();
                    }
                    bh1Var.L3 = false;
                    bh1Var.v0 = false;
                    bh1Var.hd(false);
                    bh1Var.Ld();
                }
                ygaVar.L0 = false;
                ygaVar.setSearchItemVisibility(0);
                ygaVar.U.G(null, true);
                ygaVar.W.G(null, true);
                ygaVar.V.G(null, true);
                ygaVar.a0.F(null, true);
                nga ngaVar = ygaVar.L;
                if (ngaVar != null) {
                    ngaVar.E(null, null);
                }
                ygaVar.Y0(false);
                p39 p39Var = ygaVar.j0;
                if (p39Var != null) {
                    p39Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(q33.h).start();
                }
                if (ygaVar.q0) {
                    ygaVar.q0 = false;
                    break;
                } else {
                    ygaVar.E1(false);
                    break;
                }
                break;
            case 24:
                hx7 hx7Var = (hx7) obj;
                hx7Var.c = false;
                hx7Var.d = null;
                hx7Var.b.j3.O(true);
                hx7Var.b.B0(0);
                break;
            case 25:
                ((n6f) obj).F0(false);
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
        n15 n15Var;
        uw9 uw9Var;
        uw9 uw9Var2;
        byte b = this.a;
        z89 z89Var = null;
        r5 = false;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                d40 d40Var = (d40) obj;
                h66 h66Var = d40Var.r1;
                int M0 = h66Var.M0();
                d40Var.k2 = M0;
                View m = h66Var.m(M0);
                d40Var.l2 = m == null ? 0 : m.getTop();
                d40Var.p1 = true;
                d40Var.o0(false);
                d40Var.s1.f();
                t7 t7Var = d40Var.c2;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((pg1) obj).M.setVisibility(8);
                break;
            case 2:
                l32 l32Var = (l32) obj;
                l32Var.q0 = true;
                z22 z22Var = l32Var.N;
                View childAt = z22Var.getChildAt(0);
                if (childAt != null && (I = z22Var.I(childAt)) != null) {
                    z89Var = z22Var.W(I);
                }
                l32Var.r0 = z89Var != null ? z89Var.b() : -1;
                l32Var.s0 = childAt != null ? childAt.getTop() - z22Var.getPaddingTop() : 0;
                l32Var.V.setVisibility(8);
                l32Var.d.A0(l32Var.U.getSearchField(), true);
                break;
            case 3:
                k42 k42Var = (k42) obj;
                k42Var.x0 = true;
                k42Var.d.A0(k42Var.Q.getSearchField(), true);
                break;
            case 4:
                ba2 ba2Var = (ba2) obj;
                ba2Var.R = true;
                ba2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((nf2) obj).r1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.H = true;
                contactsActivity.k0();
                break;
            case 8:
                ((sx2) obj).f = true;
                break;
            case 9:
                rg3 rg3Var = (rg3) obj;
                rg3Var.a.getActionBar().I("");
                sja simpleActionBar = rg3Var.b.getSimpleActionBar();
                if (simpleActionBar.V(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                rg3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                dk3Var.o2 = true;
                t7 t7Var2 = dk3Var.I1;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                dk3Var.p3();
                ck3 ck3Var = dk3Var.i0[0];
                if (ck3Var != null) {
                    if (dk3Var.s2 != null) {
                        ck3Var.a.i1();
                        mj3 mj3Var = dk3Var.G0;
                        if (mj3Var != null) {
                            b78 b78Var = mj3Var.e0;
                            if (b78Var.k1) {
                                b78Var.k1 = false;
                                b78Var.R0(false);
                            }
                        }
                    }
                    if (!dk3Var.q2) {
                        yh5 yh5Var = dk3Var.t0;
                        if (yh5Var != null) {
                            yh5Var.f(true);
                        }
                        yh5 yh5Var2 = dk3Var.u0;
                        if (yh5Var2 != null) {
                            yh5Var2.f(true);
                        }
                    }
                }
                xi3 xi3Var = dk3Var.I0;
                if (xi3Var != null && xi3Var.getPremiumHint() != null) {
                    dk3Var.I0.getPremiumHint().f(true);
                }
                if (!dk3Var.O) {
                    dk3Var.f5(0.0f);
                }
                dk3Var.G5(false, false);
                aVar = ((e) dk3Var).actionBar;
                aVar.setBackButtonContentDescription(md6.M0(2131754874, null));
                jq7.e().k(jq7.A4, new Object[0]);
                n15Var = ((e) dk3Var).glassEngine;
                n15Var.g();
                mj3 mj3Var2 = dk3Var.G0;
                if (mj3Var2 != null && (uw9Var2 = mj3Var2.h0) != null) {
                    uw9Var2.c = yl3.d;
                }
                if (mj3Var2 == null || (uw9Var = mj3Var2.h0) == null || !uw9Var.M()) {
                    ArrayList arrayList = (ArrayList) dk3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!dk3Var.y3) {
                            break;
                        }
                    }
                }
                dk3Var.p2 = true;
                if (!dk3Var.v3) {
                    dk3Var.u5(true, false, true, false);
                }
                dk3Var.b0.setCloseButtonVisible(true);
                dk3Var.F5(true);
                dk3Var.e3();
                break;
            case 11:
                mz4 mz4Var = (mz4) obj;
                a89 a89Var = mz4Var.m1;
                float Y0 = mz4Var.Y0();
                if (Y0 != -3.4028235E38f) {
                    float f = pm.m;
                    if (Y0 > f && Y0 != Float.MAX_VALUE) {
                        mz4Var.l2 = true;
                        a89Var.C0(0, ((int) (Y0 - f)) + 1, q33.h);
                        break;
                    }
                } else {
                    mz4Var.l1.g1(1, (pm.m - 1) - ((int) a89Var.getY()));
                    break;
                }
                break;
            case 15:
                ((qe6) obj).x0 = true;
                break;
            case 16:
                ((a27) ((sv0) obj).b).y = true;
                break;
            case 17:
                ((jo7) obj).J = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                ec8 ec8Var = (ec8) obj;
                ec8Var.a.getActionBar().I("");
                ec8Var.b.getActionBar().I("");
                ec8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                xaa xaaVar = (xaa) obj;
                xaaVar.a.a(true, true);
                xaaVar.f.J("");
                xaaVar.w0(false, true);
                xaaVar.c.j3.O(false);
                break;
            case 23:
                yga ygaVar = (yga) obj;
                ygaVar.M0 = true;
                yr1 yr1Var = ygaVar.A0;
                if (yr1Var != null) {
                    if ((ygaVar.getSelectedTab() == 11 || ygaVar.getSelectedTab() == 12) && yr1Var.a()) {
                        z = true;
                    }
                    yr1Var.g(z);
                }
                ImageView imageView = ygaVar.i0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                t7 t7Var3 = ygaVar.d0;
                if (t7Var3 != null) {
                    t7Var3.setVisibility(8);
                }
                ygaVar.setSearchItemVisibility(8);
                ygaVar.Y0(true);
                p39 p39Var = ygaVar.j0;
                if (p39Var != null) {
                    p39Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(q33.h).start();
                    break;
                }
                break;
            case 24:
                hx7 hx7Var = (hx7) obj;
                hx7Var.c = true;
                hx7Var.b.j3.O(true);
                hx7Var.b.B0(0);
                break;
            case 25:
                n6f n6fVar = (n6f) obj;
                n6fVar.F0(true);
                k6f k6fVar = n6fVar.v0;
                if (!k6fVar.h0.equals("")) {
                    k6fVar.M(k6fVar.e[0], k6fVar.getCurrentPosition(), "", false);
                }
                n6fVar.v0.setAlpha(0.0f);
                n6fVar.v0.t0.e(true, false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.L);
                wallpapersListActivity.J.invalidate();
                break;
        }
    }

    @Override // p7
    public final void j(ei4 ei4Var) {
        switch (this.a) {
            case 2:
                l32 l32Var = (l32) this.b;
                k32 k32Var = l32Var.S;
                k32Var.V.remove(ei4Var);
                k32Var.Y(l32Var.U.getSearchField().getText().toString(), false);
                k32Var.a0(null, null, true);
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                pg1 pg1Var = (pg1) obj;
                pg1Var.Y = true;
                pg1Var.A0 = editTextBoldCursor.getText().toString();
                pg1Var.f1(true);
                break;
            case 19:
                ec8 ec8Var = (ec8) obj;
                ec8Var.a.getActionBar().H();
                ec8Var.b.getActionBar().H();
                break;
            case 23:
                ufa ufaVar = ((yga) obj).M;
                if (ufaVar != null) {
                    ufaVar.a.U7();
                    break;
                }
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        a89 a89Var;
        pv pvVar;
        mj3 mj3Var;
        uw9 uw9Var;
        nga ngaVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                d40 d40Var = (d40) obj;
                c40 c40Var = d40Var.s1;
                if (length > 0) {
                    c40Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    d40Var.o1 = false;
                    c40Var.E(null);
                    break;
                }
            case 2:
                ((l32) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                k42 k42Var = (k42) obj;
                ke keVar = k42Var.h0;
                pv pvVar2 = k42Var.j0;
                a89 a89Var2 = k42Var.k0;
                h42 h42Var = k42Var.l0;
                if (h42Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        k42Var.y0 = true;
                        k42Var.Q.setShowSearchProgress(true);
                        pvVar2.setVisibility(8);
                        keVar.setVisibility(8);
                        k42Var.z0();
                        if (a89Var2.getAdapter() != h42Var) {
                            a89Var2.setAdapter(h42Var);
                        }
                        a89Var2.setVisibility(0);
                        k42Var.z0 = h42Var.f.isEmpty();
                        k42Var.y0();
                    } else {
                        pvVar2.setVisibility(0);
                        keVar.setVisibility(0);
                        a89Var2.setAdapter(null);
                        k42Var.z0();
                        a89Var2.setVisibility(8);
                        k42Var.O.setVisibility(8);
                    }
                    h42Var.G(obj2);
                    break;
                }
                break;
            case 4:
                ba2 ba2Var = (ba2) obj;
                if (ba2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (a89Var = ba2Var.b) != null) {
                        d89 adapter = a89Var.getAdapter();
                        d32 d32Var = ba2Var.e;
                        if (adapter != d32Var) {
                            ba2Var.b.setAdapter(d32Var);
                            ba2Var.e.f();
                            ba2Var.b.setFastScrollVisible(false);
                            ba2Var.b.setVerticalScrollBarEnabled(true);
                            ba2Var.d.b();
                        }
                    }
                    ba2Var.e.G(obj3);
                    break;
                }
                break;
            case 5:
                nf2 nf2Var = (nf2) obj;
                if (nf2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = nf2Var.c.getAdapter() == null ? 0 : nf2Var.c.getAdapter().b();
                    nf2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (pvVar = nf2Var.c) != null) {
                        d89 adapter2 = pvVar.getAdapter();
                        jf2 jf2Var = nf2Var.a;
                        if (adapter2 != jf2Var) {
                            pv pvVar3 = nf2Var.c;
                            pvVar3.a2 = false;
                            pvVar3.b2 = false;
                            pvVar3.setAdapter(jf2Var);
                            if (b3 == 0) {
                                nf2Var.K0(0);
                            }
                        }
                    }
                    nf2Var.G1.setVisibility(8);
                    nf2Var.F1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                pg2 pg2Var = (pg2) obj;
                pg2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = pg2Var.a;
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
                        a89 a89Var3 = contactsActivity.d;
                        if (a89Var3 != null) {
                            a89Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        a89 a89Var4 = contactsActivity.d;
                        if (a89Var4 != null) {
                            a89Var4.setAdapter(contactsActivity.h);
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
                sx2 sx2Var = (sx2) obj;
                d32 d32Var2 = sx2Var.d;
                if (isEmpty) {
                    d32Var2.getClass();
                    d32Var2.e = null;
                    sx2Var.e = false;
                    sx2Var.a.setAdapter(sx2Var.c);
                    sx2Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    d32Var2.getClass();
                    if (obj6 == null) {
                        d32Var2.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) d32Var2.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        d32Var2.h = timer2;
                        timer2.schedule(new qx2(d32Var2, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        sx2Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                rg3 rg3Var = (rg3) obj;
                rg3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                rg3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((mj3Var = dk3Var.G0) != null && (uw9Var = mj3Var.h0) != null && uw9Var.M()) || dk3Var.y3 || dk3Var.O)) {
                    dk3Var.p2 = true;
                    if (!dk3Var.v3) {
                        dk3Var.u5(true, false, true, false);
                    }
                }
                mj3 mj3Var2 = dk3Var.G0;
                if (mj3Var2 != null) {
                    View currentView = mj3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(mj3Var2.Q0) ? true : !mj3Var2.k0;
                    mj3Var2.Q0 = obj7;
                    mj3Var2.P(currentView, mj3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((mz4) obj).a1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                gf5 gf5Var = (gf5) obj;
                gf5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != gf5Var.Q) {
                    gf5Var.Q = z2;
                    a89 a89Var5 = gf5Var.d;
                    if (a89Var5 != null) {
                        a89Var5.setAdapter(!isEmpty2 ? gf5Var.f : gf5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                zt5 zt5Var = (zt5) obj;
                if (editTextBoldCursor.length() != 0) {
                    zt5Var.y = true;
                    c40 c40Var2 = zt5Var.s;
                    if (!c40Var2.e) {
                        c40Var2.e = true;
                        c40Var2.f();
                    }
                    zt5Var.s.F(editTextBoldCursor.getText().toString());
                    zt5Var.h.setFastScrollVisible(false);
                    zt5Var.h.setVerticalScrollBarEnabled(true);
                    zt5Var.r.e(true, true);
                    zt5Var.r.setStickerType(1);
                    zt5Var.r.d.setText(md6.M0(2131747703, null));
                    zt5Var.r.e.setText(md6.M0(2131745336, null));
                    break;
                } else {
                    zt5Var.i0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(obj9);
                int length2 = obj9.length();
                a89 a89Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (a89Var6 != null) {
                        a89Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (a89Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                qe6 qe6Var = (qe6) obj;
                if (qe6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        qe6Var.y0 = true;
                        qe6Var.r.setShowSearchProgress(true);
                        zja zjaVar = qe6Var.Z;
                        if (zjaVar != null) {
                            zjaVar.setVisibility(8);
                        }
                        qe6Var.U.setVisibility(8);
                        qe6Var.S.setVisibility(8);
                        d89 adapter3 = qe6Var.V.getAdapter();
                        h42 h42Var2 = qe6Var.W;
                        if (adapter3 != h42Var2) {
                            qe6Var.V.setAdapter(h42Var2);
                        }
                        qe6Var.V.setVisibility(0);
                        qe6Var.z0 = qe6Var.W.b() == 0;
                    } else {
                        zja zjaVar2 = qe6Var.Z;
                        if (zjaVar2 != null) {
                            zjaVar2.setVisibility(0);
                        }
                        qe6Var.U.setVisibility(0);
                        qe6Var.S.setVisibility(0);
                        qe6Var.V.setAdapter(null);
                        qe6Var.V.setVisibility(8);
                    }
                    qe6Var.W0();
                    qe6Var.X0();
                    qe6Var.W.G(obj10);
                    break;
                }
                break;
            case 16:
                ((a27) ((sv0) obj).b).k(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((jo7) obj).n0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(md6.M0(2131747703, "NoResult"));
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
                ec8 ec8Var = (ec8) obj;
                ec8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ec8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                re9 re9Var = (re9) obj;
                if (obj12 == null) {
                    re9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = re9Var.f;
                    if (arrayList == null) {
                        re9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < re9Var.h.size(); i++) {
                        ybf ybfVar = (ybf) re9Var.h.get(i);
                        if (ybfVar.d.startsWith(lowerCase)) {
                            re9Var.f.add(0, ybfVar);
                        } else if (ybfVar.d.contains(lowerCase)) {
                            re9Var.f.add(ybfVar);
                        }
                    }
                    re9Var.c.f();
                }
                int length3 = obj12.length();
                a89 a89Var7 = re9Var.b;
                if (length3 != 0) {
                    if (a89Var7 != null) {
                        a89Var7.setAdapter(re9Var.c);
                        break;
                    }
                } else if (a89Var7 != null) {
                    re9Var.d.setVisibility(8);
                    re9Var.b.setAdapter(re9Var.a);
                    break;
                }
                break;
            case 22:
                ((xaa) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                String obj13 = editTextBoldCursor.getText().toString();
                yga ygaVar = (yga) obj;
                ufa ufaVar = ygaVar.M;
                if (ufaVar != null) {
                    bh1 bh1Var = ufaVar.a;
                    t7 t7Var = bh1Var.o0;
                    if (t7Var != null) {
                        bh1Var.M3 = obj13;
                        t7Var.Q(obj13, false);
                    }
                    if (TextUtils.isEmpty(obj13) && ygaVar.N0 == null) {
                        bh1 bh1Var2 = ufaVar.a;
                        du1 du1Var = bh1Var2.Ed;
                        if (du1Var != null) {
                            du1Var.h();
                        }
                        bh1Var2.L3 = false;
                        bh1Var2.v0 = false;
                        bh1Var2.hd(false);
                        bh1Var2.Ld();
                    }
                }
                ygaVar.setSearchItemVisibility(8);
                ygaVar.L0 = (obj13.length() == 0 && ygaVar.N0 == null) ? false : true;
                ygaVar.post(new j1a(this, (byte) 18));
                int i2 = ygaVar.b0[0].y;
                if (i2 == 1) {
                    fga fgaVar = ygaVar.U;
                    if (fgaVar != null) {
                        fgaVar.G(obj13, true);
                        break;
                    }
                } else if (i2 == 3) {
                    fga fgaVar2 = ygaVar.W;
                    if (fgaVar2 != null) {
                        fgaVar2.G(obj13, true);
                        break;
                    }
                } else if (i2 == 4) {
                    fga fgaVar3 = ygaVar.V;
                    if (fgaVar3 != null) {
                        fgaVar3.G(obj13, true);
                        break;
                    }
                } else if (i2 == 7) {
                    cga cgaVar = ygaVar.a0;
                    if (cgaVar != null) {
                        cgaVar.F(obj13, true);
                        break;
                    }
                } else if (i2 == 11 && (ngaVar = ygaVar.L) != null) {
                    ngaVar.E(ygaVar.N0, obj13);
                    break;
                }
                break;
            case 24:
                hx7 hx7Var = (hx7) obj;
                hx7Var.d = editTextBoldCursor.getText().toString();
                hx7Var.b.j3.O(true);
                hx7Var.b.B0(0);
                break;
            case 25:
                String obj14 = editTextBoldCursor.getText().toString();
                k6f k6fVar = ((n6f) obj).v0;
                if (!k6fVar.h0.equals(obj14)) {
                    k6fVar.M(k6fVar.e[0], k6fVar.getCurrentPosition(), obj14, false);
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

    private final void r(ei4 ei4Var) {
    }
}
