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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b20 extends n7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yk3 yk3Var = (yk3) obj;
                r7 r7Var = yk3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (yk3Var.p2 == null) {
                    return true;
                }
                yk3Var.finishFragment();
                return false;
            case 18:
                ((ce8) obj).finishFragment();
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
                yk3 yk3Var = (yk3) this.b;
                aVar = ((e) yk3Var).actionBar;
                return !aVar.C() && yk3Var.X3 == null;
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
                    sqa sqaVar = profileActivity.U0;
                    sqaVar.e.clearFocus();
                    gl.u1(sqaVar.e);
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
                t1d t1dVar = wallpapersListActivity.I;
                t1dVar.n = null;
                t1dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(ue6.M0(2131745531, null));
                break;
        }
    }

    @Override // n7
    public final void h() {
        j15 j15Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s20 s20Var = (s20) obj;
                if (s20Var.m1) {
                    s20Var.l1 = false;
                    s20Var.m1 = false;
                    s20Var.p0 = true;
                    s20Var.p1.E(null);
                    r7 r7Var = s20Var.Z1;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                kg1 kg1Var = (kg1) obj;
                kg1Var.x0 = "";
                kg1Var.J.setVisibility(0);
                if (kg1Var.V) {
                    kg1Var.V = false;
                    kg1Var.X0(true);
                    break;
                }
                break;
            case 2:
                p42 p42Var = (p42) obj;
                p42Var.n0 = false;
                p42Var.S.setVisibility(0);
                d42 d42Var = p42Var.K;
                cc9 adapter = d42Var.getAdapter();
                h42 h42Var = p42Var.M;
                if (adapter != h42Var) {
                    d42Var.setAdapter(h42Var);
                    int i = p42Var.o0;
                    if (i != -1 && i < h42Var.b()) {
                        p42Var.Q.g1(p42Var.o0, p42Var.p0);
                    }
                }
                p42Var.o0 = -1;
                h42Var.f();
                p42Var.P.Y(null, true);
                break;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.u0 = false;
                p52Var.v0 = false;
                p52Var.i0.G(null);
                p52Var.x0();
                p52Var.g0.setVisibility(0);
                p52Var.e0.setVisibility(0);
                p52Var.h0.setVisibility(8);
                p52Var.L.setVisibility(8);
                p52Var.y0();
                break;
            case 4:
                pb2 pb2Var = (pb2) obj;
                pb2Var.e.F(null);
                pb2Var.O = false;
                pb2Var.b.setAdapter(pb2Var.a);
                pb2Var.a.f();
                pb2Var.b.setFastScrollVisible(true);
                pb2Var.b.setVerticalScrollBarEnabled(false);
                pb2Var.d.setShowAtCenter(false);
                pb2Var.d.b();
                break;
            case 5:
                eh2 eh2Var = (eh2) obj;
                eh2Var.e.F(null);
                eh2Var.o1 = false;
                eu euVar = eh2Var.c;
                euVar.X1 = false;
                euVar.Y1 = false;
                euVar.setAdapter(eh2Var.a);
                eh2Var.a.f();
                eh2Var.c.setFastScrollVisible(true);
                eh2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                ei2 ei2Var = (ei2) obj;
                ei2Var.n = null;
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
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
                oz2 oz2Var = (oz2) obj;
                h42 h42Var2 = oz2Var.d;
                h42Var2.getClass();
                h42Var2.e = null;
                oz2Var.f = false;
                oz2Var.e = false;
                oz2Var.a.setAdapter(oz2Var.c);
                oz2Var.a.setFastScrollVisible(true);
                break;
            case 9:
                gh3 gh3Var = (gh3) obj;
                gh3Var.a.getActionBar().r(false);
                gh3Var.b.getActionBar().r(false);
                break;
            case 10:
                yk3 yk3Var = (yk3) obj;
                lk3 lk3Var = yk3Var.Y;
                if (lk3Var != null) {
                    ArrayList arrayList = lk3Var.H;
                    if (!arrayList.isEmpty() && lk3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((qj4) arrayList.get(i2)).h) {
                                ((ck3) lk3Var.J).a((qj4) arrayList.get(i2));
                            }
                        }
                    }
                }
                yk3Var.l2 = false;
                yk3Var.m2 = false;
                xk3 xk3Var = yk3Var.f0[0];
                if (xk3Var != null) {
                    xk3Var.a.setEmptyView(yk3Var.Y2 == 0 ? xk3Var.x : null);
                    yk3Var.k5(false, false, true, false);
                }
                yk3Var.w5(false, false);
                or7.e().k(or7.u4, Boolean.TRUE);
                yk3Var.Y.setCloseButtonVisible(false);
                yk3Var.v5(true);
                yk3Var.X2();
                j15Var = ((e) yk3Var).glassEngine;
                j15Var.g();
                break;
            case 11:
                ((pz4) obj).Y0(null);
                break;
            case 12:
                mg5 mg5Var = (mg5) obj;
                if (mg5Var.N) {
                    mg5Var.f.E(null);
                    mg5Var.N = false;
                    mg5Var.d.setAdapter(mg5Var.e);
                    break;
                }
                break;
            case 13:
                ((iv5) obj).c0();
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
                ag6 ag6Var = (ag6) obj;
                ag6Var.u0 = false;
                ag6Var.v0 = false;
                ag6Var.T.G(null);
                ag6Var.O0();
                sqa sqaVar = ag6Var.W;
                if (sqaVar != null) {
                    sqaVar.setVisibility(0);
                }
                ag6Var.R.setVisibility(0);
                ag6Var.P.setVisibility(0);
                ag6Var.S.setAdapter(null);
                ag6Var.S.setVisibility(8);
                ag6Var.N0(false);
                break;
            case 16:
                x37 x37Var = (x37) ((cv0) obj).b;
                x37Var.y = false;
                x37Var.j(null);
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(ue6.M0(2131747929, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 20:
                ii9 ii9Var = (ii9) obj;
                ii9Var.p0(true);
                gl.r(ii9Var.L);
                ii9Var.K = null;
                ii9Var.e.s(null);
                break;
            case 21:
                zi9 zi9Var = (zi9) obj;
                zi9Var.f = null;
                if (zi9Var.b != null) {
                    zi9Var.d.setVisibility(8);
                    zi9Var.b.setAdapter(zi9Var.a);
                    break;
                }
                break;
            case 22:
                rga rgaVar = (rga) obj;
                rgaVar.a.a(false, true);
                rgaVar.o0(false, true);
                rgaVar.c.g3.O(false);
                break;
            case 23:
                ayb aybVar = (ayb) obj;
                aybVar.d = false;
                aybVar.e = null;
                aybVar.a.g3.O(true);
                aybVar.a.z0(0);
                break;
            case 24:
                ((y4c) obj).x0(false);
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
        j15 j15Var;
        c2a c2aVar;
        c2a c2aVar2;
        byte b = this.a;
        zc9 zc9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                s20 s20Var = (s20) obj;
                a86 a86Var = s20Var.o1;
                int M0 = a86Var.M0();
                s20Var.h2 = M0;
                View m = a86Var.m(M0);
                s20Var.i2 = m == null ? 0 : m.getTop();
                s20Var.m1 = true;
                s20Var.n0(false);
                s20Var.p1.f();
                r7 r7Var = s20Var.Z1;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((kg1) obj).J.setVisibility(8);
                break;
            case 2:
                p42 p42Var = (p42) obj;
                p42Var.n0 = true;
                d42 d42Var = p42Var.K;
                View childAt = d42Var.getChildAt(0);
                if (childAt != null && (G = d42Var.G(childAt)) != null) {
                    zc9Var = d42Var.U(G);
                }
                p42Var.o0 = zc9Var != null ? zc9Var.b() : -1;
                p42Var.p0 = childAt != null ? childAt.getTop() - d42Var.getPaddingTop() : 0;
                p42Var.S.setVisibility(8);
                p42Var.d.A0(p42Var.R.getSearchField(), true);
                break;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.u0 = true;
                p52Var.d.A0(p52Var.N.getSearchField(), true);
                break;
            case 4:
                pb2 pb2Var = (pb2) obj;
                pb2Var.O = true;
                pb2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((eh2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.f0();
                break;
            case 8:
                ((oz2) obj).f = true;
                break;
            case 9:
                gh3 gh3Var = (gh3) obj;
                gh3Var.a.getActionBar().I();
                gh3Var.b.getActionBar().I();
                gh3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                yk3 yk3Var = (yk3) obj;
                yk3Var.l2 = true;
                r7 r7Var2 = yk3Var.F1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                yk3Var.i3();
                xk3 xk3Var = yk3Var.f0[0];
                if (xk3Var != null) {
                    if (yk3Var.p2 != null) {
                        xk3Var.a.h1();
                        fk3 fk3Var = yk3Var.D0;
                        if (fk3Var != null) {
                            c1a c1aVar = fk3Var.b0;
                            if (c1aVar.h1) {
                                c1aVar.h1 = false;
                                c1aVar.O0(false);
                            }
                        }
                    }
                    if (!yk3Var.n2) {
                        kj5 kj5Var = yk3Var.q0;
                        if (kj5Var != null) {
                            kj5Var.f(true);
                        }
                        kj5 kj5Var2 = yk3Var.r0;
                        if (kj5Var2 != null) {
                            kj5Var2.f(true);
                        }
                    }
                }
                nj3 nj3Var = yk3Var.F0;
                if (nj3Var != null && nj3Var.getPremiumHint() != null) {
                    yk3Var.F0.getPremiumHint().f(true);
                }
                if (!yk3Var.L) {
                    yk3Var.W4(0.0f);
                }
                yk3Var.w5(false, false);
                aVar = ((e) yk3Var).actionBar;
                aVar.setBackButtonContentDescription(ue6.M0(2131754874, null));
                or7.e().k(or7.u4, new Object[0]);
                j15Var = ((e) yk3Var).glassEngine;
                j15Var.g();
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null && (c2aVar2 = fk3Var2.e0) != null) {
                    c2aVar2.c = um3.d;
                }
                if (fk3Var2 == null || (c2aVar = fk3Var2.e0) == null || !c2aVar.M()) {
                    ArrayList arrayList = (ArrayList) yk3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!yk3Var.v3) {
                            break;
                        }
                    }
                }
                yk3Var.m2 = true;
                if (!yk3Var.s3) {
                    yk3Var.k5(true, false, true, false);
                }
                yk3Var.Y.setCloseButtonVisible(true);
                yk3Var.v5(true);
                yk3Var.X2();
                break;
            case 11:
                pz4 pz4Var = (pz4) obj;
                ub9 ub9Var = pz4Var.j1;
                float W0 = pz4Var.W0();
                if (W0 != -3.4028235E38f) {
                    float f = gl.m;
                    if (W0 > f && W0 != Float.MAX_VALUE) {
                        pz4Var.i2 = true;
                        ub9Var.A0(0, ((int) (W0 - f)) + 1, q53.h);
                        break;
                    }
                } else {
                    pz4Var.i1.g1(1, (gl.m - 1) - ((int) ub9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((ag6) obj).u0 = true;
                break;
            case 16:
                ((x37) ((cv0) obj).b).y = true;
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 18:
                ce8 ce8Var = (ce8) obj;
                ce8Var.a.getActionBar().I();
                ce8Var.b.getActionBar().I();
                ce8Var.c.getSearchField().requestFocus();
                break;
            case 20:
                ((ii9) obj).p0(false);
                break;
            case 22:
                rga rgaVar = (rga) obj;
                rgaVar.a.a(true, true);
                rgaVar.f.I("");
                rgaVar.o0(false, true);
                rgaVar.c.g3.O(false);
                break;
            case 23:
                ayb aybVar = (ayb) obj;
                aybVar.d = true;
                aybVar.a.g3.O(true);
                aybVar.a.z0(0);
                break;
            case 24:
                y4c y4cVar = (y4c) obj;
                y4cVar.x0(true);
                u4c u4cVar = y4cVar.s0;
                if (!u4cVar.e0.equals("")) {
                    u4cVar.M(u4cVar.e[0], u4cVar.getCurrentPosition(), "", false);
                }
                y4cVar.s0.setAlpha(0.0f);
                y4cVar.s0.q0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // n7
    public final void j(qj4 qj4Var) {
        switch (this.a) {
            case 2:
                p42 p42Var = (p42) this.b;
                o42 o42Var = p42Var.P;
                o42Var.S.remove(qj4Var);
                o42Var.Y(p42Var.R.getSearchField().getText().toString(), false);
                o42Var.a0(null, null, true);
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                kg1 kg1Var = (kg1) obj;
                kg1Var.V = true;
                kg1Var.x0 = editTextBoldCursor.getText().toString();
                kg1Var.X0(true);
                break;
            case 18:
                ce8 ce8Var = (ce8) obj;
                ce8Var.a.getActionBar().H();
                ce8Var.b.getActionBar().H();
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ub9 ub9Var;
        eu euVar;
        fk3 fk3Var;
        c2a c2aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                s20 s20Var = (s20) obj;
                r20 r20Var = s20Var.p1;
                if (length > 0) {
                    r20Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    s20Var.l1 = false;
                    r20Var.E(null);
                    break;
                }
            case 2:
                ((p42) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                p52 p52Var = (p52) obj;
                yc ycVar = p52Var.e0;
                eu euVar2 = p52Var.g0;
                ub9 ub9Var2 = p52Var.h0;
                m52 m52Var = p52Var.i0;
                if (m52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        p52Var.v0 = true;
                        p52Var.N.setShowSearchProgress(true);
                        euVar2.setVisibility(8);
                        ycVar.setVisibility(8);
                        p52Var.y0();
                        if (ub9Var2.getAdapter() != m52Var) {
                            ub9Var2.setAdapter(m52Var);
                        }
                        ub9Var2.setVisibility(0);
                        p52Var.w0 = m52Var.f.isEmpty();
                        p52Var.x0();
                    } else {
                        euVar2.setVisibility(0);
                        ycVar.setVisibility(0);
                        ub9Var2.setAdapter(null);
                        p52Var.y0();
                        ub9Var2.setVisibility(8);
                        p52Var.L.setVisibility(8);
                    }
                    m52Var.G(obj2);
                    break;
                }
                break;
            case 4:
                pb2 pb2Var = (pb2) obj;
                if (pb2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ub9Var = pb2Var.b) != null) {
                        cc9 adapter = ub9Var.getAdapter();
                        ob2 ob2Var = pb2Var.e;
                        if (adapter != ob2Var) {
                            pb2Var.b.setAdapter(ob2Var);
                            pb2Var.e.f();
                            pb2Var.b.setFastScrollVisible(false);
                            pb2Var.b.setVerticalScrollBarEnabled(true);
                            pb2Var.d.b();
                        }
                    }
                    pb2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                eh2 eh2Var = (eh2) obj;
                if (eh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = eh2Var.c.getAdapter() == null ? 0 : eh2Var.c.getAdapter().b();
                    eh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (euVar = eh2Var.c) != null) {
                        cc9 adapter2 = euVar.getAdapter();
                        ah2 ah2Var = eh2Var.a;
                        if (adapter2 != ah2Var) {
                            eu euVar3 = eh2Var.c;
                            euVar3.X1 = false;
                            euVar3.Y1 = false;
                            euVar3.setAdapter(ah2Var);
                            if (b3 == 0) {
                                eh2Var.C0(0);
                            }
                        }
                    }
                    eh2Var.D1.setVisibility(8);
                    eh2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                ei2 ei2Var = (ei2) obj;
                ei2Var.n = editTextBoldCursor.getText().toString();
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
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
                        ub9 ub9Var3 = contactsActivity.d;
                        if (ub9Var3 != null) {
                            ub9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        ub9 ub9Var4 = contactsActivity.d;
                        if (ub9Var4 != null) {
                            ub9Var4.setAdapter(contactsActivity.h);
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
                oz2 oz2Var = (oz2) obj;
                h42 h42Var = oz2Var.d;
                if (isEmpty) {
                    h42Var.getClass();
                    h42Var.e = null;
                    oz2Var.e = false;
                    oz2Var.a.setAdapter(oz2Var.c);
                    oz2Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    h42Var.getClass();
                    if (obj6 == null) {
                        h42Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) h42Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        h42Var.h = timer2;
                        timer2.schedule(new mz2(h42Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        oz2Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                gh3 gh3Var = (gh3) obj;
                gh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                gh3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                yk3 yk3Var = (yk3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((fk3Var = yk3Var.D0) != null && (c2aVar = fk3Var.e0) != null && c2aVar.M()) || yk3Var.v3 || yk3Var.L)) {
                    yk3Var.m2 = true;
                    if (!yk3Var.s3) {
                        yk3Var.k5(true, false, true, false);
                    }
                }
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null) {
                    View currentView = fk3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(fk3Var2.N0) ? true : !fk3Var2.h0;
                    fk3Var2.N0 = obj7;
                    fk3Var2.P(currentView, fk3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((pz4) obj).Y0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                mg5 mg5Var = (mg5) obj;
                mg5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != mg5Var.N) {
                    mg5Var.N = z2;
                    ub9 ub9Var5 = mg5Var.d;
                    if (ub9Var5 != null) {
                        ub9Var5.setAdapter(!isEmpty2 ? mg5Var.f : mg5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                iv5 iv5Var = (iv5) obj;
                if (editTextBoldCursor.length() != 0) {
                    iv5Var.y = true;
                    fv5 fv5Var = iv5Var.s;
                    if (!fv5Var.h) {
                        fv5Var.h = true;
                        fv5Var.f();
                    }
                    iv5Var.s.E(editTextBoldCursor.getText().toString());
                    iv5Var.h.setFastScrollVisible(false);
                    iv5Var.h.setVerticalScrollBarEnabled(true);
                    iv5Var.r.e(true, true);
                    iv5Var.r.setStickerType(1);
                    iv5Var.r.d.setText(ue6.M0(2131747885, null));
                    iv5Var.r.e.setText(ue6.M0(2131745522, null));
                    break;
                } else {
                    iv5Var.c0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                ub9 ub9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ub9Var6 != null) {
                        ub9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (ub9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                ag6 ag6Var = (ag6) obj;
                if (ag6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        ag6Var.v0 = true;
                        ag6Var.r.setShowSearchProgress(true);
                        sqa sqaVar = ag6Var.W;
                        if (sqaVar != null) {
                            sqaVar.setVisibility(8);
                        }
                        ag6Var.R.setVisibility(8);
                        ag6Var.P.setVisibility(8);
                        cc9 adapter3 = ag6Var.S.getAdapter();
                        m52 m52Var2 = ag6Var.T;
                        if (adapter3 != m52Var2) {
                            ag6Var.S.setAdapter(m52Var2);
                        }
                        ag6Var.S.setVisibility(0);
                        ag6Var.w0 = ag6Var.T.b() == 0;
                    } else {
                        sqa sqaVar2 = ag6Var.W;
                        if (sqaVar2 != null) {
                            sqaVar2.setVisibility(0);
                        }
                        ag6Var.R.setVisibility(0);
                        ag6Var.P.setVisibility(0);
                        ag6Var.S.setAdapter(null);
                        ag6Var.S.setVisibility(8);
                    }
                    ag6Var.O0();
                    ag6Var.P0();
                    ag6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((x37) ((cv0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(ue6.M0(2131747885, "NoResult"));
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
                ce8 ce8Var = (ce8) obj;
                ce8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ce8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 20:
                ii9 ii9Var = (ii9) obj;
                ii9Var.K = editTextBoldCursor.getText().toString();
                wg9 wg9Var = ii9Var.L;
                gl.r(wg9Var);
                gl.e3(wg9Var, 350L);
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                zi9 zi9Var = (zi9) obj;
                if (obj12 == null) {
                    zi9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = zi9Var.f;
                    if (arrayList == null) {
                        zi9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < zi9Var.h.size(); i++) {
                        z9c z9cVar = (z9c) zi9Var.h.get(i);
                        if (z9cVar.d.startsWith(lowerCase)) {
                            zi9Var.f.add(0, z9cVar);
                        } else if (z9cVar.d.contains(lowerCase)) {
                            zi9Var.f.add(z9cVar);
                        }
                    }
                    zi9Var.c.f();
                }
                int length3 = obj12.length();
                ub9 ub9Var7 = zi9Var.b;
                if (length3 != 0) {
                    if (ub9Var7 != null) {
                        ub9Var7.setAdapter(zi9Var.c);
                        break;
                    }
                } else if (ub9Var7 != null) {
                    zi9Var.d.setVisibility(8);
                    zi9Var.b.setAdapter(zi9Var.a);
                    break;
                }
                break;
            case 22:
                ((rga) obj).f.I(editTextBoldCursor.getText().toString());
                break;
            case 23:
                ayb aybVar = (ayb) obj;
                aybVar.e = editTextBoldCursor.getText().toString();
                aybVar.a.g3.O(true);
                aybVar.a.z0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                u4c u4cVar = ((y4c) obj).s0;
                if (!u4cVar.e0.equals(obj13)) {
                    u4cVar.M(u4cVar.e[0], u4cVar.getCurrentPosition(), obj13, false);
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

    private final void r(qj4 qj4Var) {
    }
}
