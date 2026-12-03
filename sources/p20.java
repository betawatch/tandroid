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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p20 extends n7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                sl3 sl3Var = (sl3) obj;
                r7 r7Var = sl3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (sl3Var.p2 == null) {
                    return true;
                }
                sl3Var.finishFragment();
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
                sl3 sl3Var = (sl3) this.b;
                aVar = ((e) sl3Var).actionBar;
                return !aVar.B() && sl3Var.X3 == null;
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
                    pl.v1(iraVar.e);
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
                wallpapersListActivity.K.setSearchFieldHint(qf6.M0(2131745528, null));
                break;
        }
    }

    @Override // n7
    public final void h() {
        f25 f25Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g30 g30Var = (g30) obj;
                if (g30Var.m1) {
                    g30Var.l1 = false;
                    g30Var.m1 = false;
                    g30Var.p0 = true;
                    g30Var.p1.E(null);
                    r7 r7Var = g30Var.Z1;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                yg1 yg1Var = (yg1) obj;
                yg1Var.x0 = "";
                yg1Var.J.setVisibility(0);
                if (yg1Var.V) {
                    yg1Var.V = false;
                    yg1Var.X0(true);
                    break;
                }
                break;
            case 2:
                d52 d52Var = (d52) obj;
                d52Var.n0 = false;
                d52Var.S.setVisibility(0);
                r42 r42Var = d52Var.K;
                sc9 adapter = r42Var.getAdapter();
                v42 v42Var = d52Var.M;
                if (adapter != v42Var) {
                    r42Var.setAdapter(v42Var);
                    int i = d52Var.o0;
                    if (i != -1 && i < v42Var.b()) {
                        d52Var.Q.g1(d52Var.o0, d52Var.p0);
                    }
                }
                d52Var.o0 = -1;
                v42Var.f();
                d52Var.P.Y(null, true);
                break;
            case 3:
                d62 d62Var = (d62) obj;
                d62Var.u0 = false;
                d62Var.v0 = false;
                d62Var.i0.G(null);
                d62Var.x0();
                d62Var.g0.setVisibility(0);
                d62Var.e0.setVisibility(0);
                d62Var.h0.setVisibility(8);
                d62Var.L.setVisibility(8);
                d62Var.y0();
                break;
            case 4:
                dc2 dc2Var = (dc2) obj;
                dc2Var.e.F(null);
                dc2Var.O = false;
                dc2Var.b.setAdapter(dc2Var.a);
                dc2Var.a.f();
                dc2Var.b.setFastScrollVisible(true);
                dc2Var.b.setVerticalScrollBarEnabled(false);
                dc2Var.d.setShowAtCenter(false);
                dc2Var.d.b();
                break;
            case 5:
                sh2 sh2Var = (sh2) obj;
                sh2Var.e.F(null);
                sh2Var.o1 = false;
                su suVar = sh2Var.c;
                suVar.X1 = false;
                suVar.Y1 = false;
                suVar.setAdapter(sh2Var.a);
                sh2Var.a.f();
                sh2Var.c.setFastScrollVisible(true);
                sh2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                si2 si2Var = (si2) obj;
                si2Var.n = null;
                wa waVar = si2Var.a;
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
                contactsActivity.e0();
                break;
            case 8:
                i03 i03Var = (i03) obj;
                v42 v42Var2 = i03Var.d;
                v42Var2.getClass();
                v42Var2.e = null;
                i03Var.f = false;
                i03Var.e = false;
                i03Var.a.setAdapter(i03Var.c);
                i03Var.a.setFastScrollVisible(true);
                break;
            case 9:
                ai3 ai3Var = (ai3) obj;
                ai3Var.a.getActionBar().r(false);
                ai3Var.b.getSimpleActionBar().w(false);
                break;
            case 10:
                sl3 sl3Var = (sl3) obj;
                fl3 fl3Var = sl3Var.Y;
                if (fl3Var != null) {
                    ArrayList arrayList = fl3Var.H;
                    if (!arrayList.isEmpty() && fl3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((kk4) arrayList.get(i2)).h) {
                                ((wk3) fl3Var.J).a((kk4) arrayList.get(i2));
                            }
                        }
                    }
                }
                sl3Var.l2 = false;
                sl3Var.m2 = false;
                rl3 rl3Var = sl3Var.f0[0];
                if (rl3Var != null) {
                    rl3Var.a.setEmptyView(sl3Var.Y2 == 0 ? rl3Var.x : null);
                    sl3Var.k5(false, false, true, false);
                }
                sl3Var.w5(false, false);
                es7.e().k(es7.u4, Boolean.TRUE);
                sl3Var.Y.setCloseButtonVisible(false);
                sl3Var.v5(true);
                sl3Var.X2();
                f25Var = ((e) sl3Var).glassEngine;
                f25Var.g();
                break;
            case 11:
                ((l05) obj).Y0(null);
                break;
            case 12:
                ih5 ih5Var = (ih5) obj;
                if (ih5Var.N) {
                    ih5Var.f.E(null);
                    ih5Var.N = false;
                    ih5Var.d.setAdapter(ih5Var.e);
                    break;
                }
                break;
            case 13:
                ((ew5) obj).c0();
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
                wg6 wg6Var = (wg6) obj;
                wg6Var.u0 = false;
                wg6Var.v0 = false;
                wg6Var.T.G(null);
                wg6Var.O0();
                ira iraVar = wg6Var.W;
                if (iraVar != null) {
                    iraVar.setVisibility(0);
                }
                wg6Var.R.setVisibility(0);
                wg6Var.P.setVisibility(0);
                wg6Var.S.setAdapter(null);
                wg6Var.S.setVisibility(8);
                wg6Var.N0(false);
                break;
            case 16:
                s47 s47Var = (s47) ((pv0) obj).b;
                s47Var.y = false;
                s47Var.j(null);
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(qf6.M0(2131747929, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 20:
                yi9 yi9Var = (yi9) obj;
                yi9Var.p0(true);
                pl.r(yi9Var.L);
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
                syb sybVar = (syb) obj;
                sybVar.d = false;
                sybVar.e = null;
                sybVar.a.g3.O(true);
                sybVar.a.z0(0);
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
        f25 f25Var;
        s2a s2aVar;
        s2a s2aVar2;
        byte b = this.a;
        pd9 pd9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                g30 g30Var = (g30) obj;
                w86 w86Var = g30Var.o1;
                int M0 = w86Var.M0();
                g30Var.h2 = M0;
                View m = w86Var.m(M0);
                g30Var.i2 = m == null ? 0 : m.getTop();
                g30Var.m1 = true;
                g30Var.n0(false);
                g30Var.p1.f();
                r7 r7Var = g30Var.Z1;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((yg1) obj).J.setVisibility(8);
                break;
            case 2:
                d52 d52Var = (d52) obj;
                d52Var.n0 = true;
                r42 r42Var = d52Var.K;
                View childAt = r42Var.getChildAt(0);
                if (childAt != null && (G = r42Var.G(childAt)) != null) {
                    pd9Var = r42Var.U(G);
                }
                d52Var.o0 = pd9Var != null ? pd9Var.b() : -1;
                d52Var.p0 = childAt != null ? childAt.getTop() - r42Var.getPaddingTop() : 0;
                d52Var.S.setVisibility(8);
                d52Var.d.A0(d52Var.R.getSearchField(), true);
                break;
            case 3:
                d62 d62Var = (d62) obj;
                d62Var.u0 = true;
                d62Var.d.A0(d62Var.N.getSearchField(), true);
                break;
            case 4:
                dc2 dc2Var = (dc2) obj;
                dc2Var.O = true;
                dc2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((sh2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.e0();
                break;
            case 8:
                ((i03) obj).f = true;
                break;
            case 9:
                ai3 ai3Var = (ai3) obj;
                ai3Var.a.getActionBar().I("");
                bra simpleActionBar = ai3Var.b.getSimpleActionBar();
                if (simpleActionBar.U(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                ai3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                sl3 sl3Var = (sl3) obj;
                sl3Var.l2 = true;
                r7 r7Var2 = sl3Var.F1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                sl3Var.i3();
                rl3 rl3Var = sl3Var.f0[0];
                if (rl3Var != null) {
                    if (sl3Var.p2 != null) {
                        rl3Var.a.h1();
                        zk3 zk3Var = sl3Var.D0;
                        if (zk3Var != null) {
                            s1a s1aVar = zk3Var.b0;
                            if (s1aVar.h1) {
                                s1aVar.h1 = false;
                                s1aVar.O0(false);
                            }
                        }
                    }
                    if (!sl3Var.n2) {
                        gk5 gk5Var = sl3Var.q0;
                        if (gk5Var != null) {
                            gk5Var.f(true);
                        }
                        gk5 gk5Var2 = sl3Var.r0;
                        if (gk5Var2 != null) {
                            gk5Var2.f(true);
                        }
                    }
                }
                hk3 hk3Var = sl3Var.F0;
                if (hk3Var != null && hk3Var.getPremiumHint() != null) {
                    sl3Var.F0.getPremiumHint().f(true);
                }
                if (!sl3Var.L) {
                    sl3Var.W4(0.0f);
                }
                sl3Var.w5(false, false);
                aVar = ((e) sl3Var).actionBar;
                aVar.setBackButtonContentDescription(qf6.M0(2131754874, null));
                es7.e().k(es7.u4, new Object[0]);
                f25Var = ((e) sl3Var).glassEngine;
                f25Var.g();
                zk3 zk3Var2 = sl3Var.D0;
                if (zk3Var2 != null && (s2aVar2 = zk3Var2.e0) != null) {
                    s2aVar2.c = on3.d;
                }
                if (zk3Var2 == null || (s2aVar = zk3Var2.e0) == null || !s2aVar.M()) {
                    ArrayList arrayList = (ArrayList) sl3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!sl3Var.v3) {
                            break;
                        }
                    }
                }
                sl3Var.m2 = true;
                if (!sl3Var.s3) {
                    sl3Var.k5(true, false, true, false);
                }
                sl3Var.Y.setCloseButtonVisible(true);
                sl3Var.v5(true);
                sl3Var.X2();
                break;
            case 11:
                l05 l05Var = (l05) obj;
                mc9 mc9Var = l05Var.j1;
                float W0 = l05Var.W0();
                if (W0 != -3.4028235E38f) {
                    float f = pl.m;
                    if (W0 > f && W0 != Float.MAX_VALUE) {
                        l05Var.i2 = true;
                        mc9Var.A0(0, ((int) (W0 - f)) + 1, k63.h);
                        break;
                    }
                } else {
                    l05Var.i1.g1(1, (pl.m - 1) - ((int) mc9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((wg6) obj).u0 = true;
                break;
            case 16:
                ((s47) ((pv0) obj).b).y = true;
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 18:
                se8 se8Var = (se8) obj;
                se8Var.a.getActionBar().I("");
                se8Var.b.getActionBar().I("");
                se8Var.c.getSearchField().requestFocus();
                break;
            case 20:
                ((yi9) obj).p0(false);
                break;
            case 22:
                gha ghaVar = (gha) obj;
                ghaVar.a.a(true, true);
                ghaVar.f.J("");
                ghaVar.o0(false, true);
                ghaVar.c.g3.O(false);
                break;
            case 23:
                syb sybVar = (syb) obj;
                sybVar.d = true;
                sybVar.a.g3.O(true);
                sybVar.a.z0(0);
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
                d52 d52Var = (d52) this.b;
                c52 c52Var = d52Var.P;
                c52Var.S.remove(kk4Var);
                c52Var.Y(d52Var.R.getSearchField().getText().toString(), false);
                c52Var.a0(null, null, true);
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                yg1 yg1Var = (yg1) obj;
                yg1Var.V = true;
                yg1Var.x0 = editTextBoldCursor.getText().toString();
                yg1Var.X0(true);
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
        su suVar;
        zk3 zk3Var;
        s2a s2aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                g30 g30Var = (g30) obj;
                f30 f30Var = g30Var.p1;
                if (length > 0) {
                    f30Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    g30Var.l1 = false;
                    f30Var.E(null);
                    break;
                }
            case 2:
                ((d52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                d62 d62Var = (d62) obj;
                hd hdVar = d62Var.e0;
                su suVar2 = d62Var.g0;
                mc9 mc9Var2 = d62Var.h0;
                a62 a62Var = d62Var.i0;
                if (a62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        d62Var.v0 = true;
                        d62Var.N.setShowSearchProgress(true);
                        suVar2.setVisibility(8);
                        hdVar.setVisibility(8);
                        d62Var.y0();
                        if (mc9Var2.getAdapter() != a62Var) {
                            mc9Var2.setAdapter(a62Var);
                        }
                        mc9Var2.setVisibility(0);
                        d62Var.w0 = a62Var.f.isEmpty();
                        d62Var.x0();
                    } else {
                        suVar2.setVisibility(0);
                        hdVar.setVisibility(0);
                        mc9Var2.setAdapter(null);
                        d62Var.y0();
                        mc9Var2.setVisibility(8);
                        d62Var.L.setVisibility(8);
                    }
                    a62Var.G(obj2);
                    break;
                }
                break;
            case 4:
                dc2 dc2Var = (dc2) obj;
                if (dc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (mc9Var = dc2Var.b) != null) {
                        sc9 adapter = mc9Var.getAdapter();
                        cc2 cc2Var = dc2Var.e;
                        if (adapter != cc2Var) {
                            dc2Var.b.setAdapter(cc2Var);
                            dc2Var.e.f();
                            dc2Var.b.setFastScrollVisible(false);
                            dc2Var.b.setVerticalScrollBarEnabled(true);
                            dc2Var.d.b();
                        }
                    }
                    dc2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                sh2 sh2Var = (sh2) obj;
                if (sh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = sh2Var.c.getAdapter() == null ? 0 : sh2Var.c.getAdapter().b();
                    sh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (suVar = sh2Var.c) != null) {
                        sc9 adapter2 = suVar.getAdapter();
                        oh2 oh2Var = sh2Var.a;
                        if (adapter2 != oh2Var) {
                            su suVar3 = sh2Var.c;
                            suVar3.X1 = false;
                            suVar3.Y1 = false;
                            suVar3.setAdapter(oh2Var);
                            if (b3 == 0) {
                                sh2Var.C0(0);
                            }
                        }
                    }
                    sh2Var.D1.setVisibility(8);
                    sh2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                si2 si2Var = (si2) obj;
                si2Var.n = editTextBoldCursor.getText().toString();
                wa waVar = si2Var.a;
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
                i03 i03Var = (i03) obj;
                v42 v42Var = i03Var.d;
                if (isEmpty) {
                    v42Var.getClass();
                    v42Var.e = null;
                    i03Var.e = false;
                    i03Var.a.setAdapter(i03Var.c);
                    i03Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    v42Var.getClass();
                    if (obj6 == null) {
                        v42Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) v42Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        v42Var.h = timer2;
                        timer2.schedule(new g03(v42Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        i03Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                ai3 ai3Var = (ai3) obj;
                ai3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ai3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                sl3 sl3Var = (sl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((zk3Var = sl3Var.D0) != null && (s2aVar = zk3Var.e0) != null && s2aVar.M()) || sl3Var.v3 || sl3Var.L)) {
                    sl3Var.m2 = true;
                    if (!sl3Var.s3) {
                        sl3Var.k5(true, false, true, false);
                    }
                }
                zk3 zk3Var2 = sl3Var.D0;
                if (zk3Var2 != null) {
                    View currentView = zk3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(zk3Var2.N0) ? true : !zk3Var2.h0;
                    zk3Var2.N0 = obj7;
                    zk3Var2.O(currentView, zk3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((l05) obj).Y0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ih5 ih5Var = (ih5) obj;
                ih5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != ih5Var.N) {
                    ih5Var.N = z2;
                    mc9 mc9Var5 = ih5Var.d;
                    if (mc9Var5 != null) {
                        mc9Var5.setAdapter(!isEmpty2 ? ih5Var.f : ih5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                ew5 ew5Var = (ew5) obj;
                if (editTextBoldCursor.length() != 0) {
                    ew5Var.y = true;
                    bw5 bw5Var = ew5Var.s;
                    if (!bw5Var.h) {
                        bw5Var.h = true;
                        bw5Var.f();
                    }
                    ew5Var.s.E(editTextBoldCursor.getText().toString());
                    ew5Var.h.setFastScrollVisible(false);
                    ew5Var.h.setVerticalScrollBarEnabled(true);
                    ew5Var.r.e(true, true);
                    ew5Var.r.setStickerType(1);
                    ew5Var.r.d.setText(qf6.M0(2131747885, null));
                    ew5Var.r.e.setText(qf6.M0(2131745519, null));
                    break;
                } else {
                    ew5Var.c0();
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
                wg6 wg6Var = (wg6) obj;
                if (wg6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        wg6Var.v0 = true;
                        wg6Var.r.setShowSearchProgress(true);
                        ira iraVar = wg6Var.W;
                        if (iraVar != null) {
                            iraVar.setVisibility(8);
                        }
                        wg6Var.R.setVisibility(8);
                        wg6Var.P.setVisibility(8);
                        sc9 adapter3 = wg6Var.S.getAdapter();
                        a62 a62Var2 = wg6Var.T;
                        if (adapter3 != a62Var2) {
                            wg6Var.S.setAdapter(a62Var2);
                        }
                        wg6Var.S.setVisibility(0);
                        wg6Var.w0 = wg6Var.T.b() == 0;
                    } else {
                        ira iraVar2 = wg6Var.W;
                        if (iraVar2 != null) {
                            iraVar2.setVisibility(0);
                        }
                        wg6Var.R.setVisibility(0);
                        wg6Var.P.setVisibility(0);
                        wg6Var.S.setAdapter(null);
                        wg6Var.S.setVisibility(8);
                    }
                    wg6Var.O0();
                    wg6Var.P0();
                    wg6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((s47) ((pv0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(qf6.M0(2131747885, "NoResult"));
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
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 20:
                yi9 yi9Var = (yi9) obj;
                yi9Var.K = editTextBoldCursor.getText().toString();
                mh9 mh9Var = yi9Var.L;
                pl.r(mh9Var);
                pl.f3(mh9Var, 350L);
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
                ((gha) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                syb sybVar = (syb) obj;
                sybVar.e = editTextBoldCursor.getText().toString();
                sybVar.a.g3.O(true);
                sybVar.a.z0(0);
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
