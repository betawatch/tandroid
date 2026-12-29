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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s30 extends n7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                an3 an3Var = (an3) obj;
                r7 r7Var = an3Var.I1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (an3Var.s2 == null) {
                    return true;
                }
                an3Var.finishFragment();
                return false;
            case 19:
                ((sj8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // n7
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                an3 an3Var = (an3) this.b;
                aVar = ((e) an3Var).actionBar;
                return !aVar.D() && an3Var.a4 == null;
            default:
                return super.c();
        }
    }

    @Override // n7
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.a2;
                profileActivity.a2 = !z;
                if (z) {
                    nva nvaVar = profileActivity.X0;
                    nvaVar.e.clearFocus();
                    nm.x1(nvaVar.e);
                }
                if (profileActivity.a2) {
                    profileActivity.X0.getSearchField().setText("");
                }
                return profileActivity.I3(profileActivity.a2);
            default:
                return super.e();
        }
    }

    @Override // n7
    public final void f() {
        switch (this.a) {
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                pxf pxfVar = wallpapersListActivity.L;
                pxfVar.n = null;
                pxfVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(fj6.M0(2131745345, null));
                break;
        }
    }

    @Override // n7
    public final void g() {
        switch (this.a) {
            case 23:
                ((nsa) this.b).e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
                break;
        }
    }

    @Override // n7
    public final void h() {
        d65 d65Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j40 j40Var = (j40) obj;
                if (j40Var.p1) {
                    j40Var.o1 = false;
                    j40Var.p1 = false;
                    j40Var.s0 = true;
                    j40Var.s1.E(null);
                    r7 r7Var = j40Var.c2;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                kh1 kh1Var = (kh1) obj;
                kh1Var.A0 = "";
                kh1Var.M.setVisibility(0);
                if (kh1Var.Y) {
                    kh1Var.Y = false;
                    kh1Var.f1(true);
                    break;
                }
                break;
            case 2:
                c52 c52Var = (c52) obj;
                c52Var.q0 = false;
                c52Var.V.setVisibility(0);
                q42 q42Var = c52Var.N;
                gh9 adapter = q42Var.getAdapter();
                u42 u42Var = c52Var.P;
                if (adapter != u42Var) {
                    q42Var.setAdapter(u42Var);
                    int i = c52Var.r0;
                    if (i != -1 && i < u42Var.b()) {
                        c52Var.T.g1(c52Var.r0, c52Var.s0);
                    }
                }
                c52Var.r0 = -1;
                u42Var.f();
                c52Var.S.Y(null, true);
                break;
            case 3:
                b62 b62Var = (b62) obj;
                b62Var.x0 = false;
                b62Var.y0 = false;
                b62Var.l0.G(null);
                b62Var.y0();
                b62Var.j0.setVisibility(0);
                b62Var.h0.setVisibility(0);
                b62Var.k0.setVisibility(8);
                b62Var.O.setVisibility(8);
                b62Var.z0();
                break;
            case 4:
                ec2 ec2Var = (ec2) obj;
                ec2Var.e.G(null);
                ec2Var.R = false;
                ec2Var.b.setAdapter(ec2Var.a);
                ec2Var.a.f();
                ec2Var.b.setFastScrollVisible(true);
                ec2Var.b.setVerticalScrollBarEnabled(false);
                ec2Var.d.setShowAtCenter(false);
                ec2Var.d.b();
                break;
            case 5:
                vh2 vh2Var = (vh2) obj;
                vh2Var.e.F(null);
                vh2Var.r1 = false;
                ov ovVar = vh2Var.c;
                ovVar.a2 = false;
                ovVar.b2 = false;
                ovVar.setAdapter(vh2Var.a);
                vh2Var.a.f();
                vh2Var.c.setFastScrollVisible(true);
                vh2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                xi2 xi2Var = (xi2) obj;
                xi2Var.n = null;
                xa xaVar = xi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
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
                contactsActivity.m0();
                break;
            case 8:
                h03 h03Var = (h03) obj;
                u42 u42Var2 = h03Var.d;
                u42Var2.getClass();
                u42Var2.e = null;
                h03Var.f = false;
                h03Var.e = false;
                h03Var.a.setAdapter(h03Var.c);
                h03Var.a.setFastScrollVisible(true);
                break;
            case 9:
                lj3 lj3Var = (lj3) obj;
                lj3Var.a.getActionBar().t(false);
                lj3Var.b.getSimpleActionBar().y(false);
                break;
            case 10:
                an3 an3Var = (an3) obj;
                nm3 nm3Var = an3Var.b0;
                if (nm3Var != null) {
                    ArrayList arrayList = nm3Var.K;
                    if (!arrayList.isEmpty() && nm3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((lm4) arrayList.get(i2)).h) {
                                ((hm3) nm3Var.M).a((lm4) arrayList.get(i2));
                            }
                        }
                    }
                }
                an3Var.o2 = false;
                an3Var.p2 = false;
                zm3 zm3Var = an3Var.i0[0];
                if (zm3Var != null) {
                    zm3Var.a.setEmptyView(an3Var.b3 == 0 ? zm3Var.x : null);
                    an3Var.s5(false, false, true, false);
                }
                an3Var.E5(false, false);
                ex7.e().k(ex7.A4, Boolean.TRUE);
                an3Var.b0.setCloseButtonVisible(false);
                an3Var.D5(true);
                an3Var.e3();
                d65Var = ((e) an3Var).glassEngine;
                d65Var.g();
                break;
            case 11:
                ((a45) obj).a1(null);
                break;
            case 12:
                ek5 ek5Var = (ek5) obj;
                if (ek5Var.Q) {
                    ek5Var.f.E(null);
                    ek5Var.Q = false;
                    ek5Var.d.setAdapter(ek5Var.e);
                    break;
                }
                break;
            case 13:
                ((mz5) obj).k0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.p0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                lk6 lk6Var = (lk6) obj;
                lk6Var.x0 = false;
                lk6Var.y0 = false;
                lk6Var.W.G(null);
                lk6Var.W0();
                nva nvaVar = lk6Var.Z;
                if (nvaVar != null) {
                    nvaVar.setVisibility(0);
                }
                lk6Var.U.setVisibility(0);
                lk6Var.S.setVisibility(0);
                lk6Var.V.setAdapter(null);
                lk6Var.V.setVisibility(8);
                lk6Var.V0(false);
                break;
            case 16:
                g87 g87Var = (g87) ((hw0) obj).b;
                g87Var.y = false;
                g87Var.j(null);
                break;
            case 17:
                dv7 dv7Var = (dv7) obj;
                dv7Var.J = false;
                dv7Var.p0(null);
                dv7Var.r0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(fj6.M0(2131747747, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                zn9 zn9Var = (zn9) obj;
                zn9Var.f = null;
                if (zn9Var.b != null) {
                    zn9Var.d.setVisibility(8);
                    zn9Var.b.setAdapter(zn9Var.a);
                    break;
                }
                break;
            case 22:
                ula ulaVar = (ula) obj;
                ulaVar.a.a(false, true);
                ulaVar.w0(false, true);
                ulaVar.c.j3.O(false);
                break;
            case 23:
                nsa nsaVar = (nsa) obj;
                dt1 dt1Var = nsaVar.A0;
                ImageView imageView = nsaVar.i0;
                nsaVar.M0 = false;
                nsaVar.N0 = null;
                r7 r7Var2 = nsaVar.d0;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(0);
                }
                if (imageView != null && nsaVar.W(0.0f) > 0.5f) {
                    imageView.setVisibility(0);
                }
                if (dt1Var != null) {
                    dt1Var.d.P(new c62((byte) 2));
                    dt1Var.h = 0L;
                    dt1Var.g(false);
                }
                zqa zqaVar = nsaVar.M;
                if (zqaVar != null) {
                    wh1 wh1Var = zqaVar.a;
                    rv1 rv1Var = wh1Var.Ed;
                    if (rv1Var != null) {
                        rv1Var.h();
                    }
                    wh1Var.L3 = false;
                    wh1Var.v0 = false;
                    wh1Var.hd(false);
                    wh1Var.Ld();
                }
                nsaVar.L0 = false;
                nsaVar.setSearchItemVisibility(0);
                nsaVar.U.G(null, true);
                nsaVar.W.G(null, true);
                nsaVar.V.G(null, true);
                nsaVar.a0.F(null, true);
                asa asaVar = nsaVar.L;
                if (asaVar != null) {
                    asaVar.E(null, null);
                }
                nsaVar.Y0(false);
                lc9 lc9Var = nsaVar.j0;
                if (lc9Var != null) {
                    lc9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(i63.h).start();
                }
                if (nsaVar.q0) {
                    nsaVar.q0 = false;
                    break;
                } else {
                    nsaVar.E1(false);
                    break;
                }
                break;
            case 24:
                cre creVar = (cre) obj;
                creVar.d = false;
                creVar.e = null;
                creVar.a.j3.O(true);
                creVar.a.B0(0);
                break;
            case 25:
                ((xxe) obj).F0(false);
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
    @Override // n7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View I;
        a aVar;
        d65 d65Var;
        e7a e7aVar;
        e7a e7aVar2;
        byte b = this.a;
        ci9 ci9Var = null;
        r5 = false;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                j40 j40Var = (j40) obj;
                xb6 xb6Var = j40Var.r1;
                int M0 = xb6Var.M0();
                j40Var.k2 = M0;
                View m = xb6Var.m(M0);
                j40Var.l2 = m == null ? 0 : m.getTop();
                j40Var.p1 = true;
                j40Var.o0(false);
                j40Var.s1.f();
                r7 r7Var = j40Var.c2;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((kh1) obj).M.setVisibility(8);
                break;
            case 2:
                c52 c52Var = (c52) obj;
                c52Var.q0 = true;
                q42 q42Var = c52Var.N;
                View childAt = q42Var.getChildAt(0);
                if (childAt != null && (I = q42Var.I(childAt)) != null) {
                    ci9Var = q42Var.W(I);
                }
                c52Var.r0 = ci9Var != null ? ci9Var.b() : -1;
                c52Var.s0 = childAt != null ? childAt.getTop() - q42Var.getPaddingTop() : 0;
                c52Var.V.setVisibility(8);
                c52Var.d.A0(c52Var.U.getSearchField(), true);
                break;
            case 3:
                b62 b62Var = (b62) obj;
                b62Var.x0 = true;
                b62Var.d.A0(b62Var.Q.getSearchField(), true);
                break;
            case 4:
                ec2 ec2Var = (ec2) obj;
                ec2Var.R = true;
                ec2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((vh2) obj).r1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.H = true;
                contactsActivity.m0();
                break;
            case 8:
                ((h03) obj).f = true;
                break;
            case 9:
                lj3 lj3Var = (lj3) obj;
                lj3Var.a.getActionBar().J("");
                gva simpleActionBar = lj3Var.b.getSimpleActionBar();
                if (simpleActionBar.W(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                lj3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                an3 an3Var = (an3) obj;
                an3Var.o2 = true;
                r7 r7Var2 = an3Var.I1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                an3Var.p3();
                zm3 zm3Var = an3Var.i0[0];
                if (zm3Var != null) {
                    if (an3Var.s2 != null) {
                        zm3Var.a.i1();
                        im3 im3Var = an3Var.G0;
                        if (im3Var != null) {
                            le8 le8Var = im3Var.e0;
                            if (le8Var.k1) {
                                le8Var.k1 = false;
                                le8Var.R0(false);
                            }
                        }
                    }
                    if (!an3Var.q2) {
                        an5 an5Var = an3Var.t0;
                        if (an5Var != null) {
                            an5Var.f(true);
                        }
                        an5 an5Var2 = an3Var.u0;
                        if (an5Var2 != null) {
                            an5Var2.f(true);
                        }
                    }
                }
                rl3 rl3Var = an3Var.I0;
                if (rl3Var != null && rl3Var.getPremiumHint() != null) {
                    an3Var.I0.getPremiumHint().f(true);
                }
                if (!an3Var.O) {
                    an3Var.e5(0.0f);
                }
                an3Var.E5(false, false);
                aVar = ((e) an3Var).actionBar;
                aVar.setBackButtonContentDescription(fj6.M0(2131754874, null));
                ex7.e().k(ex7.A4, new Object[0]);
                d65Var = ((e) an3Var).glassEngine;
                d65Var.g();
                im3 im3Var2 = an3Var.G0;
                if (im3Var2 != null && (e7aVar2 = im3Var2.h0) != null) {
                    e7aVar2.c = vo3.d;
                }
                if (im3Var2 == null || (e7aVar = im3Var2.h0) == null || !e7aVar.M()) {
                    ArrayList arrayList = (ArrayList) an3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!an3Var.y3) {
                            break;
                        }
                    }
                }
                an3Var.p2 = true;
                if (!an3Var.v3) {
                    an3Var.s5(true, false, true, false);
                }
                an3Var.b0.setCloseButtonVisible(true);
                an3Var.D5(true);
                an3Var.e3();
                break;
            case 11:
                a45 a45Var = (a45) obj;
                ch9 ch9Var = a45Var.m1;
                float Y0 = a45Var.Y0();
                if (Y0 != -3.4028235E38f) {
                    float f = nm.m;
                    if (Y0 > f && Y0 != Float.MAX_VALUE) {
                        a45Var.l2 = true;
                        ch9Var.C0(0, ((int) (Y0 - f)) + 1, i63.h);
                        break;
                    }
                } else {
                    a45Var.l1.g1(1, (nm.m - 1) - ((int) ch9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((lk6) obj).x0 = true;
                break;
            case 16:
                ((g87) ((hw0) obj).b).y = true;
                break;
            case 17:
                ((dv7) obj).J = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                sj8 sj8Var = (sj8) obj;
                sj8Var.a.getActionBar().J("");
                sj8Var.b.getActionBar().J("");
                sj8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                ula ulaVar = (ula) obj;
                ulaVar.a.a(true, true);
                ulaVar.f.J("");
                ulaVar.w0(false, true);
                ulaVar.c.j3.O(false);
                break;
            case 23:
                nsa nsaVar = (nsa) obj;
                nsaVar.M0 = true;
                dt1 dt1Var = nsaVar.A0;
                if (dt1Var != null) {
                    if ((nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && dt1Var.a()) {
                        z = true;
                    }
                    dt1Var.g(z);
                }
                ImageView imageView = nsaVar.i0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                r7 r7Var3 = nsaVar.d0;
                if (r7Var3 != null) {
                    r7Var3.setVisibility(8);
                }
                nsaVar.setSearchItemVisibility(8);
                nsaVar.Y0(true);
                lc9 lc9Var = nsaVar.j0;
                if (lc9Var != null) {
                    lc9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(i63.h).start();
                    break;
                }
                break;
            case 24:
                cre creVar = (cre) obj;
                creVar.d = true;
                creVar.a.j3.O(true);
                creVar.a.B0(0);
                break;
            case 25:
                xxe xxeVar = (xxe) obj;
                xxeVar.F0(true);
                txe txeVar = xxeVar.v0;
                if (!txeVar.h0.equals("")) {
                    txeVar.M(txeVar.e[0], txeVar.getCurrentPosition(), "", false);
                }
                xxeVar.v0.setAlpha(0.0f);
                xxeVar.v0.t0.e(true, false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.L);
                wallpapersListActivity.J.invalidate();
                break;
        }
    }

    @Override // n7
    public final void j(lm4 lm4Var) {
        switch (this.a) {
            case 2:
                c52 c52Var = (c52) this.b;
                b52 b52Var = c52Var.S;
                b52Var.V.remove(lm4Var);
                b52Var.Y(c52Var.U.getSearchField().getText().toString(), false);
                b52Var.a0(null, null, true);
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                kh1 kh1Var = (kh1) obj;
                kh1Var.Y = true;
                kh1Var.A0 = editTextBoldCursor.getText().toString();
                kh1Var.f1(true);
                break;
            case 19:
                sj8 sj8Var = (sj8) obj;
                sj8Var.a.getActionBar().I();
                sj8Var.b.getActionBar().I();
                break;
            case 23:
                zqa zqaVar = ((nsa) obj).M;
                if (zqaVar != null) {
                    zqaVar.a.U7();
                    break;
                }
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ch9 ch9Var;
        ov ovVar;
        im3 im3Var;
        e7a e7aVar;
        asa asaVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                j40 j40Var = (j40) obj;
                i40 i40Var = j40Var.s1;
                if (length > 0) {
                    i40Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    j40Var.o1 = false;
                    i40Var.E(null);
                    break;
                }
            case 2:
                ((c52) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                b62 b62Var = (b62) obj;
                ie ieVar = b62Var.h0;
                ov ovVar2 = b62Var.j0;
                ch9 ch9Var2 = b62Var.k0;
                y52 y52Var = b62Var.l0;
                if (y52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        b62Var.y0 = true;
                        b62Var.Q.setShowSearchProgress(true);
                        ovVar2.setVisibility(8);
                        ieVar.setVisibility(8);
                        b62Var.z0();
                        if (ch9Var2.getAdapter() != y52Var) {
                            ch9Var2.setAdapter(y52Var);
                        }
                        ch9Var2.setVisibility(0);
                        b62Var.z0 = y52Var.f.isEmpty();
                        b62Var.y0();
                    } else {
                        ovVar2.setVisibility(0);
                        ieVar.setVisibility(0);
                        ch9Var2.setAdapter(null);
                        b62Var.z0();
                        ch9Var2.setVisibility(8);
                        b62Var.O.setVisibility(8);
                    }
                    y52Var.G(obj2);
                    break;
                }
                break;
            case 4:
                ec2 ec2Var = (ec2) obj;
                if (ec2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ch9Var = ec2Var.b) != null) {
                        gh9 adapter = ch9Var.getAdapter();
                        u42 u42Var = ec2Var.e;
                        if (adapter != u42Var) {
                            ec2Var.b.setAdapter(u42Var);
                            ec2Var.e.f();
                            ec2Var.b.setFastScrollVisible(false);
                            ec2Var.b.setVerticalScrollBarEnabled(true);
                            ec2Var.d.b();
                        }
                    }
                    ec2Var.e.G(obj3);
                    break;
                }
                break;
            case 5:
                vh2 vh2Var = (vh2) obj;
                if (vh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = vh2Var.c.getAdapter() == null ? 0 : vh2Var.c.getAdapter().b();
                    vh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ovVar = vh2Var.c) != null) {
                        gh9 adapter2 = ovVar.getAdapter();
                        rh2 rh2Var = vh2Var.a;
                        if (adapter2 != rh2Var) {
                            ov ovVar3 = vh2Var.c;
                            ovVar3.a2 = false;
                            ovVar3.b2 = false;
                            ovVar3.setAdapter(rh2Var);
                            if (b3 == 0) {
                                vh2Var.K0(0);
                            }
                        }
                    }
                    vh2Var.G1.setVisibility(8);
                    vh2Var.F1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                xi2 xi2Var = (xi2) obj;
                xi2Var.n = editTextBoldCursor.getText().toString();
                xa xaVar = xi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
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
                        ch9 ch9Var3 = contactsActivity.d;
                        if (ch9Var3 != null) {
                            ch9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        ch9 ch9Var4 = contactsActivity.d;
                        if (ch9Var4 != null) {
                            ch9Var4.setAdapter(contactsActivity.h);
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
                h03 h03Var = (h03) obj;
                u42 u42Var2 = h03Var.d;
                if (isEmpty) {
                    u42Var2.getClass();
                    u42Var2.e = null;
                    h03Var.e = false;
                    h03Var.a.setAdapter(h03Var.c);
                    h03Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    u42Var2.getClass();
                    if (obj6 == null) {
                        u42Var2.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) u42Var2.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        u42Var2.h = timer2;
                        timer2.schedule(new f03(u42Var2, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        h03Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                lj3 lj3Var = (lj3) obj;
                lj3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                lj3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                an3 an3Var = (an3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((im3Var = an3Var.G0) != null && (e7aVar = im3Var.h0) != null && e7aVar.M()) || an3Var.y3 || an3Var.O)) {
                    an3Var.p2 = true;
                    if (!an3Var.v3) {
                        an3Var.s5(true, false, true, false);
                    }
                }
                im3 im3Var2 = an3Var.G0;
                if (im3Var2 != null) {
                    View currentView = im3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(im3Var2.Q0) ? true : !im3Var2.k0;
                    im3Var2.Q0 = obj7;
                    im3Var2.P(currentView, im3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((a45) obj).a1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ek5 ek5Var = (ek5) obj;
                ek5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != ek5Var.Q) {
                    ek5Var.Q = z2;
                    ch9 ch9Var5 = ek5Var.d;
                    if (ch9Var5 != null) {
                        ch9Var5.setAdapter(!isEmpty2 ? ek5Var.f : ek5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                mz5 mz5Var = (mz5) obj;
                if (editTextBoldCursor.length() != 0) {
                    mz5Var.y = true;
                    jz5 jz5Var = mz5Var.s;
                    if (!jz5Var.h) {
                        jz5Var.h = true;
                        jz5Var.f();
                    }
                    mz5Var.s.E(editTextBoldCursor.getText().toString());
                    mz5Var.h.setFastScrollVisible(false);
                    mz5Var.h.setVerticalScrollBarEnabled(true);
                    mz5Var.r.e(true, true);
                    mz5Var.r.setStickerType(1);
                    mz5Var.r.d.setText(fj6.M0(2131747703, null));
                    mz5Var.r.e.setText(fj6.M0(2131745336, null));
                    break;
                } else {
                    mz5Var.k0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.p0(obj9);
                int length2 = obj9.length();
                ch9 ch9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ch9Var6 != null) {
                        ch9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (ch9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                lk6 lk6Var = (lk6) obj;
                if (lk6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        lk6Var.y0 = true;
                        lk6Var.r.setShowSearchProgress(true);
                        nva nvaVar = lk6Var.Z;
                        if (nvaVar != null) {
                            nvaVar.setVisibility(8);
                        }
                        lk6Var.U.setVisibility(8);
                        lk6Var.S.setVisibility(8);
                        gh9 adapter3 = lk6Var.V.getAdapter();
                        y52 y52Var2 = lk6Var.W;
                        if (adapter3 != y52Var2) {
                            lk6Var.V.setAdapter(y52Var2);
                        }
                        lk6Var.V.setVisibility(0);
                        lk6Var.z0 = lk6Var.W.b() == 0;
                    } else {
                        nva nvaVar2 = lk6Var.Z;
                        if (nvaVar2 != null) {
                            nvaVar2.setVisibility(0);
                        }
                        lk6Var.U.setVisibility(0);
                        lk6Var.S.setVisibility(0);
                        lk6Var.V.setAdapter(null);
                        lk6Var.V.setVisibility(8);
                    }
                    lk6Var.W0();
                    lk6Var.X0();
                    lk6Var.W.G(obj10);
                    break;
                }
                break;
            case 16:
                ((g87) ((hw0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((dv7) obj).p0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(fj6.M0(2131747703, "NoResult"));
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
                sj8 sj8Var = (sj8) obj;
                sj8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                sj8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                zn9 zn9Var = (zn9) obj;
                if (obj12 == null) {
                    zn9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = zn9Var.f;
                    if (arrayList == null) {
                        zn9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < zn9Var.h.size(); i++) {
                        p3f p3fVar = (p3f) zn9Var.h.get(i);
                        if (p3fVar.d.startsWith(lowerCase)) {
                            zn9Var.f.add(0, p3fVar);
                        } else if (p3fVar.d.contains(lowerCase)) {
                            zn9Var.f.add(p3fVar);
                        }
                    }
                    zn9Var.c.f();
                }
                int length3 = obj12.length();
                ch9 ch9Var7 = zn9Var.b;
                if (length3 != 0) {
                    if (ch9Var7 != null) {
                        ch9Var7.setAdapter(zn9Var.c);
                        break;
                    }
                } else if (ch9Var7 != null) {
                    zn9Var.d.setVisibility(8);
                    zn9Var.b.setAdapter(zn9Var.a);
                    break;
                }
                break;
            case 22:
                ((ula) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                String obj13 = editTextBoldCursor.getText().toString();
                nsa nsaVar = (nsa) obj;
                zqa zqaVar = nsaVar.M;
                if (zqaVar != null) {
                    wh1 wh1Var = zqaVar.a;
                    r7 r7Var = wh1Var.o0;
                    if (r7Var != null) {
                        wh1Var.M3 = obj13;
                        r7Var.Q(obj13, false);
                    }
                    if (TextUtils.isEmpty(obj13) && nsaVar.N0 == null) {
                        wh1 wh1Var2 = zqaVar.a;
                        rv1 rv1Var = wh1Var2.Ed;
                        if (rv1Var != null) {
                            rv1Var.h();
                        }
                        wh1Var2.L3 = false;
                        wh1Var2.v0 = false;
                        wh1Var2.hd(false);
                        wh1Var2.Ld();
                    }
                }
                nsaVar.setSearchItemVisibility(8);
                nsaVar.L0 = (obj13.length() == 0 && nsaVar.N0 == null) ? false : true;
                nsaVar.post(new l8a(this, (byte) 22));
                int i2 = nsaVar.b0[0].y;
                if (i2 == 1) {
                    mra mraVar = nsaVar.U;
                    if (mraVar != null) {
                        mraVar.G(obj13, true);
                        break;
                    }
                } else if (i2 == 3) {
                    mra mraVar2 = nsaVar.W;
                    if (mraVar2 != null) {
                        mraVar2.G(obj13, true);
                        break;
                    }
                } else if (i2 == 4) {
                    mra mraVar3 = nsaVar.V;
                    if (mraVar3 != null) {
                        mraVar3.G(obj13, true);
                        break;
                    }
                } else if (i2 == 7) {
                    jra jraVar = nsaVar.a0;
                    if (jraVar != null) {
                        jraVar.F(obj13, true);
                        break;
                    }
                } else if (i2 == 11 && (asaVar = nsaVar.L) != null) {
                    asaVar.E(nsaVar.N0, obj13);
                    break;
                }
                break;
            case 24:
                cre creVar = (cre) obj;
                creVar.e = editTextBoldCursor.getText().toString();
                creVar.a.j3.O(true);
                creVar.a.B0(0);
                break;
            case 25:
                String obj14 = editTextBoldCursor.getText().toString();
                txe txeVar = ((xxe) obj).v0;
                if (!txeVar.h0.equals(obj14)) {
                    txeVar.M(txeVar.e[0], txeVar.getCurrentPosition(), obj14, false);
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

    private final void r(lm4 lm4Var) {
    }
}
