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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p20 extends o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                rl3 rl3Var = (rl3) obj;
                s7 s7Var = rl3Var.F1;
                if (s7Var != null) {
                    s7Var.setVisibility(0);
                }
                if (rl3Var.p2 == null) {
                    return true;
                }
                rl3Var.finishFragment();
                return false;
            case 19:
                ((ag8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // o7
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                rl3 rl3Var = (rl3) this.b;
                aVar = ((e) rl3Var).actionBar;
                return !aVar.C() && rl3Var.X3 == null;
            default:
                return super.c();
        }
    }

    @Override // o7
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    usa usaVar = profileActivity.U0;
                    usaVar.e.clearFocus();
                    pl.v1(usaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.l3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override // o7
    public final void f() {
        switch (this.a) {
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                h4d h4dVar = wallpapersListActivity.I;
                h4dVar.n = null;
                h4dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(ag6.M0(2131745488, null));
                break;
        }
    }

    @Override // o7
    public final void h() {
        n25 n25Var;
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
                    s7 s7Var = g30Var.Z1;
                    if (s7Var != null) {
                        s7Var.setVisibility(0);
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
                yd9 adapter = q42Var.getAdapter();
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
                su suVar = rh2Var.c;
                suVar.X1 = false;
                suVar.Y1 = false;
                suVar.setAdapter(rh2Var.a);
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
                contactsActivity.e0();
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
                zh3Var.b.getSimpleActionBar().w(false);
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                el3 el3Var = rl3Var.Y;
                if (el3Var != null) {
                    ArrayList arrayList = el3Var.H;
                    if (!arrayList.isEmpty() && el3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((vk4) arrayList.get(i2)).h) {
                                ((vk3) el3Var.J).a((vk4) arrayList.get(i2));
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
                rt7.e().k(rt7.w4, Boolean.TRUE);
                rl3Var.Y.setCloseButtonVisible(false);
                rl3Var.v5(true);
                rl3Var.X2();
                n25Var = ((e) rl3Var).glassEngine;
                n25Var.g();
                break;
            case 11:
                ((t05) obj).Y0(null);
                break;
            case 12:
                qh5 qh5Var = (qh5) obj;
                if (qh5Var.N) {
                    qh5Var.f.E(null);
                    qh5Var.N = false;
                    qh5Var.d.setAdapter(qh5Var.e);
                    break;
                }
                break;
            case 13:
                ((mw5) obj).c0();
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
                gh6 gh6Var = (gh6) obj;
                gh6Var.u0 = false;
                gh6Var.v0 = false;
                gh6Var.T.G(null);
                gh6Var.O0();
                usa usaVar = gh6Var.W;
                if (usaVar != null) {
                    usaVar.setVisibility(0);
                }
                gh6Var.R.setVisibility(0);
                gh6Var.P.setVisibility(0);
                gh6Var.S.setAdapter(null);
                gh6Var.S.setVisibility(8);
                gh6Var.N0(false);
                break;
            case 16:
                c57 c57Var = (c57) ((pv0) obj).b;
                c57Var.y = false;
                c57Var.j(null);
                break;
            case 17:
                sr7 sr7Var = (sr7) obj;
                sr7Var.G = false;
                sr7Var.h0(null);
                sr7Var.j0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(ag6.M0(2131747889, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                ek9 ek9Var = (ek9) obj;
                ek9Var.p0(true);
                pl.r(ek9Var.L);
                ek9Var.K = null;
                ek9Var.e.s(null);
                break;
            case 22:
                vk9 vk9Var = (vk9) obj;
                vk9Var.f = null;
                if (vk9Var.b != null) {
                    vk9Var.d.setVisibility(8);
                    vk9Var.b.setAdapter(vk9Var.a);
                    break;
                }
                break;
            case 23:
                nia niaVar = (nia) obj;
                niaVar.a.a(false, true);
                niaVar.o0(false, true);
                niaVar.c.g3.O(false);
                break;
            case 24:
                i0c i0cVar = (i0c) obj;
                i0cVar.d = false;
                i0cVar.e = null;
                i0cVar.a.g3.O(true);
                i0cVar.a.z0(0);
                break;
            case 25:
                ((f7c) obj).x0(false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0197, code lost:
    
        if (r7.L == false) goto L88;
     */
    @Override // o7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View G;
        a aVar;
        n25 n25Var;
        z3a z3aVar;
        z3a z3aVar2;
        byte b = this.a;
        ue9 ue9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                g30 g30Var = (g30) obj;
                g96 g96Var = g30Var.o1;
                int M0 = g96Var.M0();
                g30Var.h2 = M0;
                View m = g96Var.m(M0);
                g30Var.i2 = m == null ? 0 : m.getTop();
                g30Var.m1 = true;
                g30Var.n0(false);
                g30Var.p1.f();
                s7 s7Var = g30Var.Z1;
                if (s7Var != null) {
                    s7Var.setVisibility(8);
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
                    ue9Var = q42Var.U(G);
                }
                c52Var.o0 = ue9Var != null ? ue9Var.b() : -1;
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
                contactsActivity.e0();
                break;
            case 8:
                ((h03) obj).f = true;
                break;
            case 9:
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().H("");
                nsa simpleActionBar = zh3Var.b.getSimpleActionBar();
                if (simpleActionBar.U(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                zh3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                rl3Var.l2 = true;
                s7 s7Var2 = rl3Var.F1;
                if (s7Var2 != null) {
                    s7Var2.setVisibility(8);
                }
                rl3Var.i3();
                ql3 ql3Var = rl3Var.f0[0];
                if (ql3Var != null) {
                    if (rl3Var.p2 != null) {
                        ql3Var.a.g1();
                        yk3 yk3Var = rl3Var.D0;
                        if (yk3Var != null) {
                            y2a y2aVar = yk3Var.b0;
                            if (y2aVar.h1) {
                                y2aVar.h1 = false;
                                y2aVar.O0(false);
                            }
                        }
                    }
                    if (!rl3Var.n2) {
                        ok5 ok5Var = rl3Var.q0;
                        if (ok5Var != null) {
                            ok5Var.f(true);
                        }
                        ok5 ok5Var2 = rl3Var.r0;
                        if (ok5Var2 != null) {
                            ok5Var2.f(true);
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
                aVar.setBackButtonContentDescription(ag6.M0(2131754874, null));
                rt7.e().k(rt7.w4, new Object[0]);
                n25Var = ((e) rl3Var).glassEngine;
                n25Var.g();
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null && (z3aVar2 = yk3Var2.e0) != null) {
                    z3aVar2.c = nn3.d;
                }
                if (yk3Var2 == null || (z3aVar = yk3Var2.e0) == null || !z3aVar.M()) {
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
                t05 t05Var = (t05) obj;
                td9 td9Var = t05Var.j1;
                float W0 = t05Var.W0();
                if (W0 != -3.4028235E38f) {
                    float f = pl.m;
                    if (W0 > f && W0 != Float.MAX_VALUE) {
                        t05Var.i2 = true;
                        td9Var.A0(0, ((int) (W0 - f)) + 1, j63.h);
                        break;
                    }
                } else {
                    t05Var.i1.g1(1, (pl.m - 1) - ((int) td9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((gh6) obj).u0 = true;
                break;
            case 16:
                ((c57) ((pv0) obj).b).y = true;
                break;
            case 17:
                ((sr7) obj).G = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                ag8 ag8Var = (ag8) obj;
                ag8Var.a.getActionBar().H("");
                ag8Var.b.getActionBar().H("");
                ag8Var.c.getSearchField().requestFocus();
                break;
            case 21:
                ((ek9) obj).p0(false);
                break;
            case 23:
                nia niaVar = (nia) obj;
                niaVar.a.a(true, true);
                niaVar.f.J("");
                niaVar.o0(false, true);
                niaVar.c.g3.O(false);
                break;
            case 24:
                i0c i0cVar = (i0c) obj;
                i0cVar.d = true;
                i0cVar.a.g3.O(true);
                i0cVar.a.z0(0);
                break;
            case 25:
                f7c f7cVar = (f7c) obj;
                f7cVar.x0(true);
                b7c b7cVar = f7cVar.s0;
                if (!b7cVar.e0.equals("")) {
                    b7cVar.L(b7cVar.e[0], b7cVar.getCurrentPosition(), "", false);
                }
                f7cVar.s0.setAlpha(0.0f);
                f7cVar.s0.q0.e(true, false);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // o7
    public final void j(vk4 vk4Var) {
        switch (this.a) {
            case 2:
                c52 c52Var = (c52) this.b;
                b52 b52Var = c52Var.P;
                b52Var.S.remove(vk4Var);
                b52Var.Y(c52Var.R.getSearchField().getText().toString(), false);
                b52Var.a0(null, null, true);
                break;
        }
    }

    @Override // o7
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
            case 19:
                ag8 ag8Var = (ag8) obj;
                ag8Var.a.getActionBar().G();
                ag8Var.b.getActionBar().G();
                break;
        }
    }

    @Override // o7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        td9 td9Var;
        su suVar;
        yk3 yk3Var;
        z3a z3aVar;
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
                ((c52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                c62 c62Var = (c62) obj;
                hd hdVar = c62Var.e0;
                su suVar2 = c62Var.g0;
                td9 td9Var2 = c62Var.h0;
                z52 z52Var = c62Var.i0;
                if (z52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        c62Var.v0 = true;
                        c62Var.N.setShowSearchProgress(true);
                        suVar2.setVisibility(8);
                        hdVar.setVisibility(8);
                        c62Var.y0();
                        if (td9Var2.getAdapter() != z52Var) {
                            td9Var2.setAdapter(z52Var);
                        }
                        td9Var2.setVisibility(0);
                        c62Var.w0 = z52Var.f.isEmpty();
                        c62Var.x0();
                    } else {
                        suVar2.setVisibility(0);
                        hdVar.setVisibility(0);
                        td9Var2.setAdapter(null);
                        c62Var.y0();
                        td9Var2.setVisibility(8);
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
                    if (obj3.length() != 0 && (td9Var = cc2Var.b) != null) {
                        yd9 adapter = td9Var.getAdapter();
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
                    if (TextUtils.isEmpty(obj4) && (suVar = rh2Var.c) != null) {
                        yd9 adapter2 = suVar.getAdapter();
                        nh2 nh2Var = rh2Var.a;
                        if (adapter2 != nh2Var) {
                            su suVar3 = rh2Var.c;
                            suVar3.X1 = false;
                            suVar3.Y1 = false;
                            suVar3.setAdapter(nh2Var);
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
                        td9 td9Var3 = contactsActivity.d;
                        if (td9Var3 != null) {
                            td9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        td9 td9Var4 = contactsActivity.d;
                        if (td9Var4 != null) {
                            td9Var4.setAdapter(contactsActivity.h);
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
                            ef4.g(e, true);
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
                zh3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((yk3Var = rl3Var.D0) != null && (z3aVar = yk3Var.e0) != null && z3aVar.M()) || rl3Var.v3 || rl3Var.L)) {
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
                ((t05) obj).Y0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                qh5 qh5Var = (qh5) obj;
                qh5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != qh5Var.N) {
                    qh5Var.N = z2;
                    td9 td9Var5 = qh5Var.d;
                    if (td9Var5 != null) {
                        td9Var5.setAdapter(!isEmpty2 ? qh5Var.f : qh5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                mw5 mw5Var = (mw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    mw5Var.y = true;
                    jw5 jw5Var = mw5Var.s;
                    if (!jw5Var.h) {
                        jw5Var.h = true;
                        jw5Var.f();
                    }
                    mw5Var.s.E(editTextBoldCursor.getText().toString());
                    mw5Var.h.setFastScrollVisible(false);
                    mw5Var.h.setVerticalScrollBarEnabled(true);
                    mw5Var.r.e(true, true);
                    mw5Var.r.setStickerType(1);
                    mw5Var.r.d.setText(ag6.M0(2131747845, null));
                    mw5Var.r.e.setText(ag6.M0(2131745479, null));
                    break;
                } else {
                    mw5Var.c0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                td9 td9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (td9Var6 != null) {
                        td9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (td9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                gh6 gh6Var = (gh6) obj;
                if (gh6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        gh6Var.v0 = true;
                        gh6Var.r.setShowSearchProgress(true);
                        usa usaVar = gh6Var.W;
                        if (usaVar != null) {
                            usaVar.setVisibility(8);
                        }
                        gh6Var.R.setVisibility(8);
                        gh6Var.P.setVisibility(8);
                        yd9 adapter3 = gh6Var.S.getAdapter();
                        z52 z52Var2 = gh6Var.T;
                        if (adapter3 != z52Var2) {
                            gh6Var.S.setAdapter(z52Var2);
                        }
                        gh6Var.S.setVisibility(0);
                        gh6Var.w0 = gh6Var.T.b() == 0;
                    } else {
                        usa usaVar2 = gh6Var.W;
                        if (usaVar2 != null) {
                            usaVar2.setVisibility(0);
                        }
                        gh6Var.R.setVisibility(0);
                        gh6Var.P.setVisibility(0);
                        gh6Var.S.setAdapter(null);
                        gh6Var.S.setVisibility(8);
                    }
                    gh6Var.O0();
                    gh6Var.P0();
                    gh6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((c57) ((pv0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((sr7) obj).h0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(ag6.M0(2131747845, "NoResult"));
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
                ag8 ag8Var = (ag8) obj;
                ag8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ag8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                ek9 ek9Var = (ek9) obj;
                ek9Var.K = editTextBoldCursor.getText().toString();
                si9 si9Var = ek9Var.L;
                pl.r(si9Var);
                pl.f3(si9Var, 350L);
                break;
            case 22:
                String obj12 = editTextBoldCursor.getText().toString();
                vk9 vk9Var = (vk9) obj;
                if (obj12 == null) {
                    vk9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = vk9Var.f;
                    if (arrayList == null) {
                        vk9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < vk9Var.h.size(); i++) {
                        fcc fccVar = (fcc) vk9Var.h.get(i);
                        if (fccVar.d.startsWith(lowerCase)) {
                            vk9Var.f.add(0, fccVar);
                        } else if (fccVar.d.contains(lowerCase)) {
                            vk9Var.f.add(fccVar);
                        }
                    }
                    vk9Var.c.f();
                }
                int length3 = obj12.length();
                td9 td9Var7 = vk9Var.b;
                if (length3 != 0) {
                    if (td9Var7 != null) {
                        td9Var7.setAdapter(vk9Var.c);
                        break;
                    }
                } else if (td9Var7 != null) {
                    vk9Var.d.setVisibility(8);
                    vk9Var.b.setAdapter(vk9Var.a);
                    break;
                }
                break;
            case 23:
                ((nia) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 24:
                i0c i0cVar = (i0c) obj;
                i0cVar.e = editTextBoldCursor.getText().toString();
                i0cVar.a.g3.O(true);
                i0cVar.a.z0(0);
                break;
            case 25:
                String obj13 = editTextBoldCursor.getText().toString();
                b7c b7cVar = ((f7c) obj).s0;
                if (!b7cVar.e0.equals(obj13)) {
                    b7cVar.L(b7cVar.e[0], b7cVar.getCurrentPosition(), obj13, false);
                    break;
                }
                break;
            case 26:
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

    private final void r(vk4 vk4Var) {
    }
}
