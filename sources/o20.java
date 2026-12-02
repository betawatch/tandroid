// default package

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o20 extends n7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                rl3 rl3Var = (rl3) obj;
                r7 r7Var = rl3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (rl3Var.p2 == null) {
                    return true;
                }
                rl3Var.finishFragment();
                return false;
            case 18:
                ((se8) obj).finishFragment();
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
                rl3 rl3Var = (rl3) this.b;
                aVar = ((e) rl3Var).actionBar;
                return !aVar.B() && rl3Var.X3 == null;
            default:
                return super.c();
        }
    }

    @Override // n7
    public final Animator e() {
        switch (this.a) {
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    ira iraVar = profileActivity.U0;
                    iraVar.e.clearFocus();
                    ol.u1(iraVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.l3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override // n7
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                s2d s2dVar = wallpapersListActivity.I;
                s2dVar.n = null;
                s2dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(pf6.M0(2131745531, null));
                break;
        }
    }

    @Override // n7
    public final void h() {
        e25 e25Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f30 f30Var = (f30) obj;
                if (f30Var.m1) {
                    f30Var.l1 = false;
                    f30Var.m1 = false;
                    f30Var.p0 = true;
                    f30Var.p1.E(null);
                    r7 r7Var = f30Var.Z1;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                xg1 xg1Var = (xg1) obj;
                xg1Var.x0 = "";
                xg1Var.J.setVisibility(0);
                if (xg1Var.V) {
                    xg1Var.V = false;
                    xg1Var.X0(true);
                    break;
                }
                break;
            case 2:
                c52 c52Var = (c52) obj;
                c52Var.n0 = false;
                c52Var.S.setVisibility(0);
                q42 q42Var = c52Var.K;
                sc9 adapter = q42Var.getAdapter();
                u42 u42Var = c52Var.M;
                if (adapter != u42Var) {
                    q42Var.setAdapter(u42Var);
                    int i = c52Var.o0;
                    if (i != -1 && i < u42Var.b()) {
                        c52Var.Q.g1(c52Var.o0, c52Var.p0);
                    }
                }
                c52Var.o0 = -1;
                u42Var.f();
                c52Var.P.Y(null, true);
                break;
            case 3:
                c62 c62Var = (c62) obj;
                c62Var.u0 = false;
                c62Var.v0 = false;
                c62Var.i0.G(null);
                c62Var.x0();
                c62Var.g0.setVisibility(0);
                c62Var.e0.setVisibility(0);
                c62Var.h0.setVisibility(8);
                c62Var.L.setVisibility(8);
                c62Var.y0();
                break;
            case 4:
                cc2 cc2Var = (cc2) obj;
                cc2Var.e.F(null);
                cc2Var.O = false;
                cc2Var.b.setAdapter(cc2Var.a);
                cc2Var.a.f();
                cc2Var.b.setFastScrollVisible(true);
                cc2Var.b.setVerticalScrollBarEnabled(false);
                cc2Var.d.setShowAtCenter(false);
                cc2Var.d.b();
                break;
            case 5:
                rh2 rh2Var = (rh2) obj;
                rh2Var.e.F(null);
                rh2Var.o1 = false;
                ru ruVar = rh2Var.c;
                ruVar.X1 = false;
                ruVar.Y1 = false;
                ruVar.setAdapter(rh2Var.a);
                rh2Var.a.f();
                rh2Var.c.setFastScrollVisible(true);
                rh2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                ri2 ri2Var = (ri2) obj;
                ri2Var.n = null;
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.c0 = null;
                contactsActivity.E = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.f0();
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
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().r(false);
                zh3Var.b.getActionBar().r(false);
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                el3 el3Var = rl3Var.Y;
                if (el3Var != null) {
                    ArrayList arrayList = el3Var.H;
                    if (!arrayList.isEmpty() && el3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((kk4) arrayList.get(i2)).h) {
                                ((vk3) el3Var.J).a((kk4) arrayList.get(i2));
                            }
                        }
                    }
                }
                rl3Var.l2 = false;
                rl3Var.m2 = false;
                ql3 ql3Var = rl3Var.f0[0];
                if (ql3Var != null) {
                    ql3Var.a.setEmptyView(rl3Var.Y2 == 0 ? ql3Var.x : null);
                    rl3Var.k5(false, false, true, false);
                }
                rl3Var.w5(false, false);
                es7.e().k(es7.u4, Boolean.TRUE);
                rl3Var.Y.setCloseButtonVisible(false);
                rl3Var.v5(true);
                rl3Var.X2();
                e25Var = ((e) rl3Var).glassEngine;
                e25Var.g();
                break;
            case 11:
                ((k05) obj).Y0(null);
                break;
            case 12:
                hh5 hh5Var = (hh5) obj;
                if (hh5Var.N) {
                    hh5Var.f.E(null);
                    hh5Var.N = false;
                    hh5Var.d.setAdapter(hh5Var.e);
                    break;
                }
                break;
            case 13:
                ((dw5) obj).c0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vg6 vg6Var = (vg6) obj;
                vg6Var.u0 = false;
                vg6Var.v0 = false;
                vg6Var.T.G(null);
                vg6Var.O0();
                ira iraVar = vg6Var.W;
                if (iraVar != null) {
                    iraVar.setVisibility(0);
                }
                vg6Var.R.setVisibility(0);
                vg6Var.P.setVisibility(0);
                vg6Var.S.setAdapter(null);
                vg6Var.S.setVisibility(8);
                vg6Var.N0(false);
                break;
            case 16:
                r47 r47Var = (r47) ((ov0) obj).b;
                r47Var.y = false;
                r47Var.j(null);
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(pf6.M0(2131747929, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 20:
                yi9 yi9Var = (yi9) obj;
                yi9Var.p0(true);
                ol.r(yi9Var.L);
                yi9Var.K = null;
                yi9Var.e.s(null);
                break;
            case 21:
                pj9 pj9Var = (pj9) obj;
                pj9Var.f = null;
                if (pj9Var.b != null) {
                    pj9Var.d.setVisibility(8);
                    pj9Var.b.setAdapter(pj9Var.a);
                    break;
                }
                break;
            case 22:
                gha ghaVar = (gha) obj;
                ghaVar.a.a(false, true);
                ghaVar.o0(false, true);
                ghaVar.c.g3.O(false);
                break;
            case 23:
                tyb tybVar = (tyb) obj;
                tybVar.d = false;
                tybVar.e = null;
                tybVar.a.g3.O(true);
                tybVar.a.z0(0);
                break;
            case 24:
                ((r5c) obj).x0(false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0192, code lost:
    
        if (r7.L == false) goto L86;
     */
    @Override // n7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View G;
        a aVar;
        e25 e25Var;
        s2a s2aVar;
        s2a s2aVar2;
        byte b = this.a;
        pd9 pd9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                f30 f30Var = (f30) obj;
                v86 v86Var = f30Var.o1;
                int M0 = v86Var.M0();
                f30Var.h2 = M0;
                View m = v86Var.m(M0);
                f30Var.i2 = m == null ? 0 : m.getTop();
                f30Var.m1 = true;
                f30Var.n0(false);
                f30Var.p1.f();
                r7 r7Var = f30Var.Z1;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((xg1) obj).J.setVisibility(8);
                break;
            case 2:
                c52 c52Var = (c52) obj;
                c52Var.n0 = true;
                q42 q42Var = c52Var.K;
                View childAt = q42Var.getChildAt(0);
                if (childAt != null && (G = q42Var.G(childAt)) != null) {
                    pd9Var = q42Var.U(G);
                }
                c52Var.o0 = pd9Var != null ? pd9Var.b() : -1;
                c52Var.p0 = childAt != null ? childAt.getTop() - q42Var.getPaddingTop() : 0;
                c52Var.S.setVisibility(8);
                c52Var.d.A0(c52Var.R.getSearchField(), true);
                break;
            case 3:
                c62 c62Var = (c62) obj;
                c62Var.u0 = true;
                c62Var.d.A0(c62Var.N.getSearchField(), true);
                break;
            case 4:
                cc2 cc2Var = (cc2) obj;
                cc2Var.O = true;
                cc2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((rh2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.f0();
                break;
            case 8:
                ((h03) obj).f = true;
                break;
            case 9:
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().I();
                zh3Var.b.getActionBar().I();
                zh3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                rl3Var.l2 = true;
                r7 r7Var2 = rl3Var.F1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                rl3Var.i3();
                ql3 ql3Var = rl3Var.f0[0];
                if (ql3Var != null) {
                    if (rl3Var.p2 != null) {
                        ql3Var.a.h1();
                        yk3 yk3Var = rl3Var.D0;
                        if (yk3Var != null) {
                            s1a s1aVar = yk3Var.b0;
                            if (s1aVar.h1) {
                                s1aVar.h1 = false;
                                s1aVar.O0(false);
                            }
                        }
                    }
                    if (!rl3Var.n2) {
                        fk5 fk5Var = rl3Var.q0;
                        if (fk5Var != null) {
                            fk5Var.f(true);
                        }
                        fk5 fk5Var2 = rl3Var.r0;
                        if (fk5Var2 != null) {
                            fk5Var2.f(true);
                        }
                    }
                }
                gk3 gk3Var = rl3Var.F0;
                if (gk3Var != null && gk3Var.getPremiumHint() != null) {
                    rl3Var.F0.getPremiumHint().f(true);
                }
                if (!rl3Var.L) {
                    rl3Var.W4(0.0f);
                }
                rl3Var.w5(false, false);
                aVar = ((e) rl3Var).actionBar;
                aVar.setBackButtonContentDescription(pf6.M0(2131754874, null));
                es7.e().k(es7.u4, new Object[0]);
                e25Var = ((e) rl3Var).glassEngine;
                e25Var.g();
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null && (s2aVar2 = yk3Var2.e0) != null) {
                    s2aVar2.c = nn3.d;
                }
                if (yk3Var2 == null || (s2aVar = yk3Var2.e0) == null || !s2aVar.M()) {
                    ArrayList arrayList = (ArrayList) rl3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!rl3Var.v3) {
                            break;
                        }
                    }
                }
                rl3Var.m2 = true;
                if (!rl3Var.s3) {
                    rl3Var.k5(true, false, true, false);
                }
                rl3Var.Y.setCloseButtonVisible(true);
                rl3Var.v5(true);
                rl3Var.X2();
                break;
            case 11:
                k05 k05Var = (k05) obj;
                mc9 mc9Var = k05Var.j1;
                float W0 = k05Var.W0();
                if (W0 != -3.4028235E38f) {
                    float f = ol.m;
                    if (W0 > f && W0 != Float.MAX_VALUE) {
                        k05Var.i2 = true;
                        mc9Var.A0(0, ((int) (W0 - f)) + 1, j63.h);
                        break;
                    }
                } else {
                    k05Var.i1.g1(1, (ol.m - 1) - ((int) mc9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((vg6) obj).u0 = true;
                break;
            case 16:
                ((r47) ((ov0) obj).b).y = true;
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 18:
                se8 se8Var = (se8) obj;
                se8Var.a.getActionBar().I();
                se8Var.b.getActionBar().I();
                se8Var.c.getSearchField().requestFocus();
                break;
            case 20:
                ((yi9) obj).p0(false);
                break;
            case 22:
                gha ghaVar = (gha) obj;
                ghaVar.a.a(true, true);
                ghaVar.f.I("");
                ghaVar.o0(false, true);
                ghaVar.c.g3.O(false);
                break;
            case 23:
                tyb tybVar = (tyb) obj;
                tybVar.d = true;
                tybVar.a.g3.O(true);
                tybVar.a.z0(0);
                break;
            case 24:
                r5c r5cVar = (r5c) obj;
                r5cVar.x0(true);
                n5c n5cVar = r5cVar.s0;
                if (!n5cVar.e0.equals("")) {
                    n5cVar.L(n5cVar.e[0], n5cVar.getCurrentPosition(), "", false);
                }
                r5cVar.s0.setAlpha(0.0f);
                r5cVar.s0.q0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // n7
    public final void j(kk4 kk4Var) {
        switch (this.a) {
            case 2:
                c52 c52Var = (c52) this.b;
                b52 b52Var = c52Var.P;
                b52Var.S.remove(kk4Var);
                b52Var.Y(c52Var.R.getSearchField().getText().toString(), false);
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
                xg1 xg1Var = (xg1) obj;
                xg1Var.V = true;
                xg1Var.x0 = editTextBoldCursor.getText().toString();
                xg1Var.X0(true);
                break;
            case 18:
                se8 se8Var = (se8) obj;
                se8Var.a.getActionBar().H();
                se8Var.b.getActionBar().H();
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        mc9 mc9Var;
        ru ruVar;
        yk3 yk3Var;
        s2a s2aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                f30 f30Var = (f30) obj;
                e30 e30Var = f30Var.p1;
                if (length > 0) {
                    e30Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    f30Var.l1 = false;
                    e30Var.E(null);
                    break;
                }
            case 2:
                ((c52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                c62 c62Var = (c62) obj;
                gd gdVar = c62Var.e0;
                ru ruVar2 = c62Var.g0;
                mc9 mc9Var2 = c62Var.h0;
                z52 z52Var = c62Var.i0;
                if (z52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        c62Var.v0 = true;
                        c62Var.N.setShowSearchProgress(true);
                        ruVar2.setVisibility(8);
                        gdVar.setVisibility(8);
                        c62Var.y0();
                        if (mc9Var2.getAdapter() != z52Var) {
                            mc9Var2.setAdapter(z52Var);
                        }
                        mc9Var2.setVisibility(0);
                        c62Var.w0 = z52Var.f.isEmpty();
                        c62Var.x0();
                    } else {
                        ruVar2.setVisibility(0);
                        gdVar.setVisibility(0);
                        mc9Var2.setAdapter(null);
                        c62Var.y0();
                        mc9Var2.setVisibility(8);
                        c62Var.L.setVisibility(8);
                    }
                    z52Var.G(obj2);
                    break;
                }
                break;
            case 4:
                cc2 cc2Var = (cc2) obj;
                if (cc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (mc9Var = cc2Var.b) != null) {
                        sc9 adapter = mc9Var.getAdapter();
                        bc2 bc2Var = cc2Var.e;
                        if (adapter != bc2Var) {
                            cc2Var.b.setAdapter(bc2Var);
                            cc2Var.e.f();
                            cc2Var.b.setFastScrollVisible(false);
                            cc2Var.b.setVerticalScrollBarEnabled(true);
                            cc2Var.d.b();
                        }
                    }
                    cc2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                rh2 rh2Var = (rh2) obj;
                if (rh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = rh2Var.c.getAdapter() == null ? 0 : rh2Var.c.getAdapter().b();
                    rh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ruVar = rh2Var.c) != null) {
                        sc9 adapter2 = ruVar.getAdapter();
                        nh2 nh2Var = rh2Var.a;
                        if (adapter2 != nh2Var) {
                            ru ruVar3 = rh2Var.c;
                            ruVar3.X1 = false;
                            ruVar3.Y1 = false;
                            ruVar3.setAdapter(nh2Var);
                            if (b3 == 0) {
                                rh2Var.C0(0);
                            }
                        }
                    }
                    rh2Var.D1.setVisibility(8);
                    rh2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                ri2 ri2Var = (ri2) obj;
                ri2Var.n = editTextBoldCursor.getText().toString();
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.c0 = obj5;
                    if (obj5.isEmpty()) {
                        contactsActivity.y = false;
                        contactsActivity.h.G(null);
                        mc9 mc9Var3 = contactsActivity.d;
                        if (mc9Var3 != null) {
                            mc9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        mc9 mc9Var4 = contactsActivity.d;
                        if (mc9Var4 != null) {
                            mc9Var4.setAdapter(contactsActivity.h);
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
                u42 u42Var = h03Var.d;
                if (isEmpty) {
                    u42Var.getClass();
                    u42Var.e = null;
                    h03Var.e = false;
                    h03Var.a.setAdapter(h03Var.c);
                    h03Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    u42Var.getClass();
                    if (obj6 == null) {
                        u42Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) u42Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        u42Var.h = timer2;
                        timer2.schedule(new f03(u42Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        h03Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                zh3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((yk3Var = rl3Var.D0) != null && (s2aVar = yk3Var.e0) != null && s2aVar.M()) || rl3Var.v3 || rl3Var.L)) {
                    rl3Var.m2 = true;
                    if (!rl3Var.s3) {
                        rl3Var.k5(true, false, true, false);
                    }
                }
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null) {
                    View currentView = yk3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(yk3Var2.N0) ? true : !yk3Var2.h0;
                    yk3Var2.N0 = obj7;
                    yk3Var2.O(currentView, yk3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((k05) obj).Y0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                hh5 hh5Var = (hh5) obj;
                hh5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != hh5Var.N) {
                    hh5Var.N = z2;
                    mc9 mc9Var5 = hh5Var.d;
                    if (mc9Var5 != null) {
                        mc9Var5.setAdapter(!isEmpty2 ? hh5Var.f : hh5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                dw5 dw5Var = (dw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    dw5Var.y = true;
                    aw5 aw5Var = dw5Var.s;
                    if (!aw5Var.h) {
                        aw5Var.h = true;
                        aw5Var.f();
                    }
                    dw5Var.s.E(editTextBoldCursor.getText().toString());
                    dw5Var.h.setFastScrollVisible(false);
                    dw5Var.h.setVerticalScrollBarEnabled(true);
                    dw5Var.r.e(true, true);
                    dw5Var.r.setStickerType(1);
                    dw5Var.r.d.setText(pf6.M0(2131747885, null));
                    dw5Var.r.e.setText(pf6.M0(2131745522, null));
                    break;
                } else {
                    dw5Var.c0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                mc9 mc9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (mc9Var6 != null) {
                        mc9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (mc9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vg6 vg6Var = (vg6) obj;
                if (vg6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vg6Var.v0 = true;
                        vg6Var.r.setShowSearchProgress(true);
                        ira iraVar = vg6Var.W;
                        if (iraVar != null) {
                            iraVar.setVisibility(8);
                        }
                        vg6Var.R.setVisibility(8);
                        vg6Var.P.setVisibility(8);
                        sc9 adapter3 = vg6Var.S.getAdapter();
                        z52 z52Var2 = vg6Var.T;
                        if (adapter3 != z52Var2) {
                            vg6Var.S.setAdapter(z52Var2);
                        }
                        vg6Var.S.setVisibility(0);
                        vg6Var.w0 = vg6Var.T.b() == 0;
                    } else {
                        ira iraVar2 = vg6Var.W;
                        if (iraVar2 != null) {
                            iraVar2.setVisibility(0);
                        }
                        vg6Var.R.setVisibility(0);
                        vg6Var.P.setVisibility(0);
                        vg6Var.S.setAdapter(null);
                        vg6Var.S.setVisibility(8);
                    }
                    vg6Var.O0();
                    vg6Var.P0();
                    vg6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((r47) ((ov0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(pf6.M0(2131747885, "NoResult"));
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
            case 18:
                se8 se8Var = (se8) obj;
                se8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                se8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 20:
                yi9 yi9Var = (yi9) obj;
                yi9Var.K = editTextBoldCursor.getText().toString();
                mh9 mh9Var = yi9Var.L;
                ol.r(mh9Var);
                ol.e3(mh9Var, 350L);
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                pj9 pj9Var = (pj9) obj;
                if (obj12 == null) {
                    pj9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = pj9Var.f;
                    if (arrayList == null) {
                        pj9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < pj9Var.h.size(); i++) {
                        sac sacVar = (sac) pj9Var.h.get(i);
                        if (sacVar.d.startsWith(lowerCase)) {
                            pj9Var.f.add(0, sacVar);
                        } else if (sacVar.d.contains(lowerCase)) {
                            pj9Var.f.add(sacVar);
                        }
                    }
                    pj9Var.c.f();
                }
                int length3 = obj12.length();
                mc9 mc9Var7 = pj9Var.b;
                if (length3 != 0) {
                    if (mc9Var7 != null) {
                        mc9Var7.setAdapter(pj9Var.c);
                        break;
                    }
                } else if (mc9Var7 != null) {
                    pj9Var.d.setVisibility(8);
                    pj9Var.b.setAdapter(pj9Var.a);
                    break;
                }
                break;
            case 22:
                ((gha) obj).f.I(editTextBoldCursor.getText().toString());
                break;
            case 23:
                tyb tybVar = (tyb) obj;
                tybVar.e = editTextBoldCursor.getText().toString();
                tybVar.a.g3.O(true);
                tybVar.a.z0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                n5c n5cVar = ((r5c) obj).s0;
                if (!n5cVar.e0.equals(obj13)) {
                    n5cVar.L(n5cVar.e[0], n5cVar.getCurrentPosition(), obj13, false);
                    break;
                }
                break;
            case 25:
                ((WallpapersListActivity) obj).I.E(editTextBoldCursor.getText().toString(), false);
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

    private final void r(kk4 kk4Var) {
    }
}
