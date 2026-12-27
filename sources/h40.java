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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h40 extends p7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yp3 yp3Var = (yp3) obj;
                t7 t7Var = yp3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (yp3Var.s2 == null) {
                    return true;
                }
                yp3Var.finishFragment();
                return false;
            case 19:
                ((jp8) obj).finishFragment();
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
                yp3 yp3Var = (yp3) this.b;
                aVar = ((e) yp3Var).actionBar;
                return !aVar.D() && yp3Var.a4 == null;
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
                    v3b v3bVar = profileActivity.X0;
                    v3bVar.e.clearFocus();
                    an.x1(v3bVar.e);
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
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                u1f u1fVar = wallpapersListActivity.L;
                u1fVar.n = null;
                u1fVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(oo6.M0(2131745378, null));
                break;
        }
    }

    @Override // p7
    public final void h() {
        da5 da5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y40 y40Var = (y40) obj;
                if (y40Var.p1) {
                    y40Var.o1 = false;
                    y40Var.p1 = false;
                    y40Var.s0 = true;
                    y40Var.s1.E(null);
                    t7 t7Var = y40Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                ti1 ti1Var = (ti1) obj;
                ti1Var.A0 = "";
                ti1Var.M.setVisibility(0);
                if (ti1Var.Y) {
                    ti1Var.Y = false;
                    ti1Var.f1(true);
                    break;
                }
                break;
            case 2:
                y62 y62Var = (y62) obj;
                y62Var.q0 = false;
                y62Var.V.setVisibility(0);
                m62 m62Var = y62Var.N;
                un9 adapter = m62Var.getAdapter();
                q62 q62Var = y62Var.P;
                if (adapter != q62Var) {
                    m62Var.setAdapter(q62Var);
                    int i = y62Var.r0;
                    if (i != -1 && i < q62Var.b()) {
                        y62Var.T.g1(y62Var.r0, y62Var.s0);
                    }
                }
                y62Var.r0 = -1;
                q62Var.f();
                y62Var.S.Y(null, true);
                break;
            case 3:
                z72 z72Var = (z72) obj;
                z72Var.x0 = false;
                z72Var.y0 = false;
                z72Var.l0.G(null);
                z72Var.y0();
                z72Var.j0.setVisibility(0);
                z72Var.h0.setVisibility(0);
                z72Var.k0.setVisibility(8);
                z72Var.O.setVisibility(8);
                z72Var.z0();
                break;
            case 4:
                ke2 ke2Var = (ke2) obj;
                ke2Var.e.F(null);
                ke2Var.R = false;
                ke2Var.b.setAdapter(ke2Var.a);
                ke2Var.a.f();
                ke2Var.b.setFastScrollVisible(true);
                ke2Var.b.setVerticalScrollBarEnabled(false);
                ke2Var.d.setShowAtCenter(false);
                ke2Var.d.b();
                break;
            case 5:
                gk2 gk2Var = (gk2) obj;
                gk2Var.e.F(null);
                gk2Var.r1 = false;
                cw cwVar = gk2Var.c;
                cwVar.a2 = false;
                cwVar.b2 = false;
                cwVar.setAdapter(gk2Var.a);
                gk2Var.a.f();
                gk2Var.c.setFastScrollVisible(true);
                gk2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                il2 il2Var = (il2) obj;
                il2Var.n = null;
                za zaVar = il2Var.a;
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
                contactsActivity.m0();
                break;
            case 8:
                z23 z23Var = (z23) obj;
                q62 q62Var2 = z23Var.d;
                q62Var2.getClass();
                q62Var2.e = null;
                z23Var.f = false;
                z23Var.e = false;
                z23Var.a.setAdapter(z23Var.c);
                z23Var.a.setFastScrollVisible(true);
                break;
            case 9:
                hm3 hm3Var = (hm3) obj;
                hm3Var.a.getActionBar().t(false);
                hm3Var.b.getSimpleActionBar().y(false);
                break;
            case 10:
                yp3 yp3Var = (yp3) obj;
                lp3 lp3Var = yp3Var.b0;
                if (lp3Var != null) {
                    ArrayList arrayList = lp3Var.K;
                    if (!arrayList.isEmpty() && lp3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((dq4) arrayList.get(i2)).h) {
                                ((cp3) lp3Var.M).a((dq4) arrayList.get(i2));
                            }
                        }
                    }
                }
                yp3Var.o2 = false;
                yp3Var.p2 = false;
                xp3 xp3Var = yp3Var.i0[0];
                if (xp3Var != null) {
                    xp3Var.a.setEmptyView(yp3Var.b3 == 0 ? xp3Var.x : null);
                    yp3Var.s5(false, false, true, false);
                }
                yp3Var.E5(false, false);
                q28.e().k(q28.A4, Boolean.TRUE);
                yp3Var.b0.setCloseButtonVisible(false);
                yp3Var.D5(true);
                yp3Var.e3();
                da5Var = ((e) yp3Var).glassEngine;
                da5Var.g();
                break;
            case 11:
                ((a85) obj).a1(null);
                break;
            case 12:
                np5 np5Var = (np5) obj;
                if (np5Var.Q) {
                    np5Var.f.E(null);
                    np5Var.Q = false;
                    np5Var.d.setAdapter(np5Var.e);
                    break;
                }
                break;
            case 13:
                ((w46) obj).k0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.u0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vp6 vp6Var = (vp6) obj;
                vp6Var.x0 = false;
                vp6Var.y0 = false;
                vp6Var.W.G(null);
                vp6Var.W0();
                v3b v3bVar = vp6Var.Z;
                if (v3bVar != null) {
                    v3bVar.setVisibility(0);
                }
                vp6Var.U.setVisibility(0);
                vp6Var.S.setVisibility(0);
                vp6Var.V.setAdapter(null);
                vp6Var.V.setVisibility(8);
                vp6Var.V0(false);
                break;
            case 16:
                id7 id7Var = (id7) ((hx0) obj).b;
                id7Var.y = false;
                id7Var.j(null);
                break;
            case 17:
                q08 q08Var = (q08) obj;
                q08Var.J = false;
                q08Var.p0(null);
                q08Var.r0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(oo6.M0(2131747780, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                nu9 nu9Var = (nu9) obj;
                nu9Var.f = null;
                if (nu9Var.b != null) {
                    nu9Var.d.setVisibility(8);
                    nu9Var.b.setAdapter(nu9Var.a);
                    break;
                }
                break;
            case 22:
                jta jtaVar = (jta) obj;
                jtaVar.a.a(false, true);
                jtaVar.w0(false, true);
                jtaVar.c.j3.O(false);
                break;
            case 23:
                nvd nvdVar = (nvd) obj;
                nvdVar.d = false;
                nvdVar.e = null;
                nvdVar.a.j3.O(true);
                nvdVar.a.B0(0);
                break;
            case 24:
                ((h2e) obj).F0(false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.K);
                wallpapersListActivity.J.invalidate();
                wallpapersListActivity.L.E(null, true);
                wallpapersListActivity.N.setSearchFieldCaption(null);
                f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0191, code lost:
    
        if (r7.O == false) goto L86;
     */
    @Override // p7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        View I;
        a aVar;
        da5 da5Var;
        eea eeaVar;
        eea eeaVar2;
        byte b = this.a;
        qo9 qo9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                y40 y40Var = (y40) obj;
                vh6 vh6Var = y40Var.r1;
                int M0 = vh6Var.M0();
                y40Var.k2 = M0;
                View m = vh6Var.m(M0);
                y40Var.l2 = m == null ? 0 : m.getTop();
                y40Var.p1 = true;
                y40Var.o0(false);
                y40Var.s1.f();
                t7 t7Var = y40Var.c2;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((ti1) obj).M.setVisibility(8);
                break;
            case 2:
                y62 y62Var = (y62) obj;
                y62Var.q0 = true;
                m62 m62Var = y62Var.N;
                View childAt = m62Var.getChildAt(0);
                if (childAt != null && (I = m62Var.I(childAt)) != null) {
                    qo9Var = m62Var.W(I);
                }
                y62Var.r0 = qo9Var != null ? qo9Var.b() : -1;
                y62Var.s0 = childAt != null ? childAt.getTop() - m62Var.getPaddingTop() : 0;
                y62Var.V.setVisibility(8);
                y62Var.d.A0(y62Var.U.getSearchField(), true);
                break;
            case 3:
                z72 z72Var = (z72) obj;
                z72Var.x0 = true;
                z72Var.d.A0(z72Var.Q.getSearchField(), true);
                break;
            case 4:
                ke2 ke2Var = (ke2) obj;
                ke2Var.R = true;
                ke2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((gk2) obj).r1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.H = true;
                contactsActivity.m0();
                break;
            case 8:
                ((z23) obj).f = true;
                break;
            case 9:
                hm3 hm3Var = (hm3) obj;
                hm3Var.a.getActionBar().I("");
                o3b simpleActionBar = hm3Var.b.getSimpleActionBar();
                if (simpleActionBar.V(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                hm3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                yp3 yp3Var = (yp3) obj;
                yp3Var.o2 = true;
                t7 t7Var2 = yp3Var.I1;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                yp3Var.p3();
                xp3 xp3Var = yp3Var.i0[0];
                if (xp3Var != null) {
                    if (yp3Var.s2 != null) {
                        xp3Var.a.i1();
                        fp3 fp3Var = yp3Var.G0;
                        if (fp3Var != null) {
                            uca ucaVar = fp3Var.e0;
                            if (ucaVar.k1) {
                                ucaVar.k1 = false;
                                ucaVar.R0(false);
                            }
                        }
                    }
                    if (!yp3Var.q2) {
                        ls5 ls5Var = yp3Var.t0;
                        if (ls5Var != null) {
                            ls5Var.f(true);
                        }
                        ls5 ls5Var2 = yp3Var.u0;
                        if (ls5Var2 != null) {
                            ls5Var2.f(true);
                        }
                    }
                }
                no3 no3Var = yp3Var.I0;
                if (no3Var != null && no3Var.getPremiumHint() != null) {
                    yp3Var.I0.getPremiumHint().f(true);
                }
                if (!yp3Var.O) {
                    yp3Var.e5(0.0f);
                }
                yp3Var.E5(false, false);
                aVar = ((e) yp3Var).actionBar;
                aVar.setBackButtonContentDescription(oo6.M0(2131754874, null));
                q28.e().k(q28.A4, new Object[0]);
                da5Var = ((e) yp3Var).glassEngine;
                da5Var.g();
                fp3 fp3Var2 = yp3Var.G0;
                if (fp3Var2 != null && (eeaVar2 = fp3Var2.h0) != null) {
                    eeaVar2.c = ur3.d;
                }
                if (fp3Var2 == null || (eeaVar = fp3Var2.h0) == null || !eeaVar.M()) {
                    ArrayList arrayList = (ArrayList) yp3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!yp3Var.y3) {
                            break;
                        }
                    }
                }
                yp3Var.p2 = true;
                if (!yp3Var.v3) {
                    yp3Var.s5(true, false, true, false);
                }
                yp3Var.b0.setCloseButtonVisible(true);
                yp3Var.D5(true);
                yp3Var.e3();
                break;
            case 11:
                a85 a85Var = (a85) obj;
                pn9 pn9Var = a85Var.m1;
                float Y0 = a85Var.Y0();
                if (Y0 != -3.4028235E38f) {
                    float f = an.m;
                    if (Y0 > f && Y0 != Float.MAX_VALUE) {
                        a85Var.l2 = true;
                        pn9Var.C0(0, ((int) (Y0 - f)) + 1, c93.h);
                        break;
                    }
                } else {
                    a85Var.l1.g1(1, (an.m - 1) - ((int) pn9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((vp6) obj).x0 = true;
                break;
            case 16:
                ((id7) ((hx0) obj).b).y = true;
                break;
            case 17:
                ((q08) obj).J = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                jp8 jp8Var = (jp8) obj;
                jp8Var.a.getActionBar().I("");
                jp8Var.b.getActionBar().I("");
                jp8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                jta jtaVar = (jta) obj;
                jtaVar.a.a(true, true);
                jtaVar.f.J("");
                jtaVar.w0(false, true);
                jtaVar.c.j3.O(false);
                break;
            case 23:
                nvd nvdVar = (nvd) obj;
                nvdVar.d = true;
                nvdVar.a.j3.O(true);
                nvdVar.a.B0(0);
                break;
            case 24:
                h2e h2eVar = (h2e) obj;
                h2eVar.F0(true);
                d2e d2eVar = h2eVar.v0;
                if (!d2eVar.h0.equals("")) {
                    d2eVar.M(d2eVar.e[0], d2eVar.getCurrentPosition(), "", false);
                }
                h2eVar.v0.setAlpha(0.0f);
                h2eVar.v0.t0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.L);
                wallpapersListActivity.J.invalidate();
                break;
        }
    }

    @Override // p7
    public final void j(dq4 dq4Var) {
        switch (this.a) {
            case 2:
                y62 y62Var = (y62) this.b;
                x62 x62Var = y62Var.S;
                x62Var.V.remove(dq4Var);
                x62Var.Y(y62Var.U.getSearchField().getText().toString(), false);
                x62Var.a0(null, null, true);
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ti1 ti1Var = (ti1) obj;
                ti1Var.Y = true;
                ti1Var.A0 = editTextBoldCursor.getText().toString();
                ti1Var.f1(true);
                break;
            case 19:
                jp8 jp8Var = (jp8) obj;
                jp8Var.a.getActionBar().H();
                jp8Var.b.getActionBar().H();
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        pn9 pn9Var;
        cw cwVar;
        fp3 fp3Var;
        eea eeaVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                y40 y40Var = (y40) obj;
                x40 x40Var = y40Var.s1;
                if (length > 0) {
                    x40Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    y40Var.o1 = false;
                    x40Var.E(null);
                    break;
                }
            case 2:
                ((y62) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                z72 z72Var = (z72) obj;
                me meVar = z72Var.h0;
                cw cwVar2 = z72Var.j0;
                pn9 pn9Var2 = z72Var.k0;
                w72 w72Var = z72Var.l0;
                if (w72Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        z72Var.y0 = true;
                        z72Var.Q.setShowSearchProgress(true);
                        cwVar2.setVisibility(8);
                        meVar.setVisibility(8);
                        z72Var.z0();
                        if (pn9Var2.getAdapter() != w72Var) {
                            pn9Var2.setAdapter(w72Var);
                        }
                        pn9Var2.setVisibility(0);
                        z72Var.z0 = w72Var.f.isEmpty();
                        z72Var.y0();
                    } else {
                        cwVar2.setVisibility(0);
                        meVar.setVisibility(0);
                        pn9Var2.setAdapter(null);
                        z72Var.z0();
                        pn9Var2.setVisibility(8);
                        z72Var.O.setVisibility(8);
                    }
                    w72Var.G(obj2);
                    break;
                }
                break;
            case 4:
                ke2 ke2Var = (ke2) obj;
                if (ke2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (pn9Var = ke2Var.b) != null) {
                        un9 adapter = pn9Var.getAdapter();
                        je2 je2Var = ke2Var.e;
                        if (adapter != je2Var) {
                            ke2Var.b.setAdapter(je2Var);
                            ke2Var.e.f();
                            ke2Var.b.setFastScrollVisible(false);
                            ke2Var.b.setVerticalScrollBarEnabled(true);
                            ke2Var.d.b();
                        }
                    }
                    ke2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                gk2 gk2Var = (gk2) obj;
                if (gk2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = gk2Var.c.getAdapter() == null ? 0 : gk2Var.c.getAdapter().b();
                    gk2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cwVar = gk2Var.c) != null) {
                        un9 adapter2 = cwVar.getAdapter();
                        ck2 ck2Var = gk2Var.a;
                        if (adapter2 != ck2Var) {
                            cw cwVar3 = gk2Var.c;
                            cwVar3.a2 = false;
                            cwVar3.b2 = false;
                            cwVar3.setAdapter(ck2Var);
                            if (b3 == 0) {
                                gk2Var.K0(0);
                            }
                        }
                    }
                    gk2Var.G1.setVisibility(8);
                    gk2Var.F1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                il2 il2Var = (il2) obj;
                il2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = il2Var.a;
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
                        pn9 pn9Var3 = contactsActivity.d;
                        if (pn9Var3 != null) {
                            pn9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        pn9 pn9Var4 = contactsActivity.d;
                        if (pn9Var4 != null) {
                            pn9Var4.setAdapter(contactsActivity.h);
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
                z23 z23Var = (z23) obj;
                q62 q62Var = z23Var.d;
                if (isEmpty) {
                    q62Var.getClass();
                    q62Var.e = null;
                    z23Var.e = false;
                    z23Var.a.setAdapter(z23Var.c);
                    z23Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    q62Var.getClass();
                    if (obj6 == null) {
                        q62Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) q62Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        q62Var.h = timer2;
                        timer2.schedule(new x23(q62Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        z23Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                hm3 hm3Var = (hm3) obj;
                hm3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                hm3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                yp3 yp3Var = (yp3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((fp3Var = yp3Var.G0) != null && (eeaVar = fp3Var.h0) != null && eeaVar.M()) || yp3Var.y3 || yp3Var.O)) {
                    yp3Var.p2 = true;
                    if (!yp3Var.v3) {
                        yp3Var.s5(true, false, true, false);
                    }
                }
                fp3 fp3Var2 = yp3Var.G0;
                if (fp3Var2 != null) {
                    View currentView = fp3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(fp3Var2.Q0) ? true : !fp3Var2.k0;
                    fp3Var2.Q0 = obj7;
                    fp3Var2.P(currentView, fp3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((a85) obj).a1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                np5 np5Var = (np5) obj;
                np5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != np5Var.Q) {
                    np5Var.Q = z2;
                    pn9 pn9Var5 = np5Var.d;
                    if (pn9Var5 != null) {
                        pn9Var5.setAdapter(!isEmpty2 ? np5Var.f : np5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                w46 w46Var = (w46) obj;
                if (editTextBoldCursor.length() != 0) {
                    w46Var.y = true;
                    t46 t46Var = w46Var.s;
                    if (!t46Var.h) {
                        t46Var.h = true;
                        t46Var.f();
                    }
                    w46Var.s.E(editTextBoldCursor.getText().toString());
                    w46Var.h.setFastScrollVisible(false);
                    w46Var.h.setVerticalScrollBarEnabled(true);
                    w46Var.r.e(true, true);
                    w46Var.r.setStickerType(1);
                    w46Var.r.d.setText(oo6.M0(2131747736, null));
                    w46Var.r.e.setText(oo6.M0(2131745369, null));
                    break;
                } else {
                    w46Var.k0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.u0(obj9);
                int length2 = obj9.length();
                pn9 pn9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (pn9Var6 != null) {
                        pn9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (pn9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vp6 vp6Var = (vp6) obj;
                if (vp6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vp6Var.y0 = true;
                        vp6Var.r.setShowSearchProgress(true);
                        v3b v3bVar = vp6Var.Z;
                        if (v3bVar != null) {
                            v3bVar.setVisibility(8);
                        }
                        vp6Var.U.setVisibility(8);
                        vp6Var.S.setVisibility(8);
                        un9 adapter3 = vp6Var.V.getAdapter();
                        w72 w72Var2 = vp6Var.W;
                        if (adapter3 != w72Var2) {
                            vp6Var.V.setAdapter(w72Var2);
                        }
                        vp6Var.V.setVisibility(0);
                        vp6Var.z0 = vp6Var.W.b() == 0;
                    } else {
                        v3b v3bVar2 = vp6Var.Z;
                        if (v3bVar2 != null) {
                            v3bVar2.setVisibility(0);
                        }
                        vp6Var.U.setVisibility(0);
                        vp6Var.S.setVisibility(0);
                        vp6Var.V.setAdapter(null);
                        vp6Var.V.setVisibility(8);
                    }
                    vp6Var.W0();
                    vp6Var.X0();
                    vp6Var.W.G(obj10);
                    break;
                }
                break;
            case 16:
                ((id7) ((hx0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((q08) obj).p0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(oo6.M0(2131747736, "NoResult"));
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
                jp8 jp8Var = (jp8) obj;
                jp8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                jp8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                nu9 nu9Var = (nu9) obj;
                if (obj12 == null) {
                    nu9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = nu9Var.f;
                    if (arrayList == null) {
                        nu9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < nu9Var.h.size(); i++) {
                        r7e r7eVar = (r7e) nu9Var.h.get(i);
                        if (r7eVar.d.startsWith(lowerCase)) {
                            nu9Var.f.add(0, r7eVar);
                        } else if (r7eVar.d.contains(lowerCase)) {
                            nu9Var.f.add(r7eVar);
                        }
                    }
                    nu9Var.c.f();
                }
                int length3 = obj12.length();
                pn9 pn9Var7 = nu9Var.b;
                if (length3 != 0) {
                    if (pn9Var7 != null) {
                        pn9Var7.setAdapter(nu9Var.c);
                        break;
                    }
                } else if (pn9Var7 != null) {
                    nu9Var.d.setVisibility(8);
                    nu9Var.b.setAdapter(nu9Var.a);
                    break;
                }
                break;
            case 22:
                ((jta) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                nvd nvdVar = (nvd) obj;
                nvdVar.e = editTextBoldCursor.getText().toString();
                nvdVar.a.j3.O(true);
                nvdVar.a.B0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                d2e d2eVar = ((h2e) obj).v0;
                if (!d2eVar.h0.equals(obj13)) {
                    d2eVar.M(d2eVar.e[0], d2eVar.getCurrentPosition(), obj13, false);
                    break;
                }
                break;
            case 25:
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

    private final void r(dq4 dq4Var) {
    }
}
