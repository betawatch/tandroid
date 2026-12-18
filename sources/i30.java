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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i30 extends p7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                bp3 bp3Var = (bp3) obj;
                t7 t7Var = bp3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (bp3Var.s2 == null) {
                    return true;
                }
                bp3Var.finishFragment();
                return false;
            case 19:
                ((ap8) obj).finishFragment();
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
                bp3 bp3Var = (bp3) this.b;
                aVar = ((e) bp3Var).actionBar;
                return !aVar.B() && bp3Var.a4 == null;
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
                    g3b g3bVar = profileActivity.X0;
                    g3bVar.e.clearFocus();
                    cm.w1(g3bVar.e);
                }
                if (profileActivity.a2) {
                    profileActivity.X0.getSearchField().setText("");
                }
                return profileActivity.D3(profileActivity.a2);
            default:
                return super.e();
        }
    }

    @Override // p7
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                ohd ohdVar = wallpapersListActivity.L;
                ohdVar.n = null;
                ohdVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(on6.M0(2131745420, null));
                break;
        }
    }

    @Override // p7
    public final void h() {
        b95 b95Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                if (z30Var.p1) {
                    z30Var.o1 = false;
                    z30Var.p1 = false;
                    z30Var.s0 = true;
                    z30Var.s1.E(null);
                    t7 t7Var = z30Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                ci1 ci1Var = (ci1) obj;
                ci1Var.A0 = "";
                ci1Var.M.setVisibility(0);
                if (ci1Var.Y) {
                    ci1Var.Y = false;
                    ci1Var.f1(true);
                    break;
                }
                break;
            case 2:
                j62 j62Var = (j62) obj;
                j62Var.q0 = false;
                j62Var.V.setVisibility(0);
                x52 x52Var = j62Var.N;
                gn9 adapter = x52Var.getAdapter();
                b62 b62Var = j62Var.P;
                if (adapter != b62Var) {
                    x52Var.setAdapter(b62Var);
                    int i = j62Var.r0;
                    if (i != -1 && i < b62Var.b()) {
                        j62Var.T.g1(j62Var.r0, j62Var.s0);
                    }
                }
                j62Var.r0 = -1;
                b62Var.f();
                j62Var.S.Y(null, true);
                break;
            case 3:
                k72 k72Var = (k72) obj;
                k72Var.x0 = false;
                k72Var.y0 = false;
                k72Var.l0.G(null);
                k72Var.x0();
                k72Var.j0.setVisibility(0);
                k72Var.h0.setVisibility(0);
                k72Var.k0.setVisibility(8);
                k72Var.O.setVisibility(8);
                k72Var.y0();
                break;
            case 4:
                sd2 sd2Var = (sd2) obj;
                sd2Var.e.F(null);
                sd2Var.R = false;
                sd2Var.b.setAdapter(sd2Var.a);
                sd2Var.a.f();
                sd2Var.b.setFastScrollVisible(true);
                sd2Var.b.setVerticalScrollBarEnabled(false);
                sd2Var.d.setShowAtCenter(false);
                sd2Var.d.b();
                break;
            case 5:
                mj2 mj2Var = (mj2) obj;
                mj2Var.e.F(null);
                mj2Var.r1 = false;
                ev evVar = mj2Var.c;
                evVar.a2 = false;
                evVar.b2 = false;
                evVar.setAdapter(mj2Var.a);
                mj2Var.a.f();
                mj2Var.c.setFastScrollVisible(true);
                mj2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                pk2 pk2Var = (pk2) obj;
                pk2Var.n = null;
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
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
                g23 g23Var = (g23) obj;
                b62 b62Var2 = g23Var.d;
                b62Var2.getClass();
                b62Var2.e = null;
                g23Var.f = false;
                g23Var.e = false;
                g23Var.a.setAdapter(g23Var.c);
                g23Var.a.setFastScrollVisible(true);
                break;
            case 9:
                ll3 ll3Var = (ll3) obj;
                ll3Var.a.getActionBar().r(false);
                ll3Var.b.getSimpleActionBar().w(false);
                break;
            case 10:
                bp3 bp3Var = (bp3) obj;
                oo3 oo3Var = bp3Var.b0;
                if (oo3Var != null) {
                    ArrayList arrayList = oo3Var.K;
                    if (!arrayList.isEmpty() && oo3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((hp4) arrayList.get(i2)).h) {
                                ((fo3) oo3Var.M).a((hp4) arrayList.get(i2));
                            }
                        }
                    }
                }
                bp3Var.o2 = false;
                bp3Var.p2 = false;
                ap3 ap3Var = bp3Var.i0[0];
                if (ap3Var != null) {
                    ap3Var.a.setEmptyView(bp3Var.b3 == 0 ? ap3Var.x : null);
                    bp3Var.t5(false, false, true, false);
                }
                bp3Var.F5(false, false);
                v18.e().k(v18.w4, Boolean.TRUE);
                bp3Var.b0.setCloseButtonVisible(false);
                bp3Var.E5(true);
                bp3Var.e3();
                b95Var = ((e) bp3Var).glassEngine;
                b95Var.g();
                break;
            case 11:
                ((y65) obj).Z0(null);
                break;
            case 12:
                ro5 ro5Var = (ro5) obj;
                if (ro5Var.Q) {
                    ro5Var.f.E(null);
                    ro5Var.Q = false;
                    ro5Var.d.setAdapter(ro5Var.e);
                    break;
                }
                break;
            case 13:
                ((y36) obj).j0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vo6 vo6Var = (vo6) obj;
                vo6Var.x0 = false;
                vo6Var.y0 = false;
                vo6Var.W.G(null);
                vo6Var.W0();
                g3b g3bVar = vo6Var.Z;
                if (g3bVar != null) {
                    g3bVar.setVisibility(0);
                }
                vo6Var.U.setVisibility(0);
                vo6Var.S.setVisibility(0);
                vo6Var.V.setAdapter(null);
                vo6Var.V.setVisibility(8);
                vo6Var.V0(false);
                break;
            case 16:
                rc7 rc7Var = (rc7) ((nw0) obj).b;
                rc7Var.y = false;
                rc7Var.j(null);
                break;
            case 17:
                vz7 vz7Var = (vz7) obj;
                vz7Var.J = false;
                vz7Var.o0(null);
                vz7Var.q0();
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(on6.M0(2131747821, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 21:
                au9 au9Var = (au9) obj;
                au9Var.f = null;
                if (au9Var.b != null) {
                    au9Var.d.setVisibility(8);
                    au9Var.b.setAdapter(au9Var.a);
                    break;
                }
                break;
            case 22:
                ata ataVar = (ata) obj;
                ataVar.a.a(false, true);
                ataVar.v0(false, true);
                ataVar.c.k3.O(false);
                break;
            case 23:
                qbc qbcVar = (qbc) obj;
                qbcVar.d = false;
                qbcVar.e = null;
                qbcVar.a.k3.O(true);
                qbcVar.a.B0(0);
                break;
            case 24:
                ((lic) obj).F0(false);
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
        b95 b95Var;
        wda wdaVar;
        wda wdaVar2;
        byte b = this.a;
        co9 co9Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                ug6 ug6Var = z30Var.r1;
                int M0 = ug6Var.M0();
                z30Var.k2 = M0;
                View m = ug6Var.m(M0);
                z30Var.l2 = m == null ? 0 : m.getTop();
                z30Var.p1 = true;
                z30Var.m0(false);
                z30Var.s1.f();
                t7 t7Var = z30Var.c2;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((ci1) obj).M.setVisibility(8);
                break;
            case 2:
                j62 j62Var = (j62) obj;
                j62Var.q0 = true;
                x52 x52Var = j62Var.N;
                View childAt = x52Var.getChildAt(0);
                if (childAt != null && (I = x52Var.I(childAt)) != null) {
                    co9Var = x52Var.W(I);
                }
                j62Var.r0 = co9Var != null ? co9Var.b() : -1;
                j62Var.s0 = childAt != null ? childAt.getTop() - x52Var.getPaddingTop() : 0;
                j62Var.V.setVisibility(8);
                j62Var.d.A0(j62Var.U.getSearchField(), true);
                break;
            case 3:
                k72 k72Var = (k72) obj;
                k72Var.x0 = true;
                k72Var.d.A0(k72Var.Q.getSearchField(), true);
                break;
            case 4:
                sd2 sd2Var = (sd2) obj;
                sd2Var.R = true;
                sd2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((mj2) obj).r1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.H = true;
                contactsActivity.l0();
                break;
            case 8:
                ((g23) obj).f = true;
                break;
            case 9:
                ll3 ll3Var = (ll3) obj;
                ll3Var.a.getActionBar().G("");
                z2b simpleActionBar = ll3Var.b.getSimpleActionBar();
                if (simpleActionBar.T(true, false)) {
                    simpleActionBar.setSearchFieldText("");
                }
                ll3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                bp3 bp3Var = (bp3) obj;
                bp3Var.o2 = true;
                t7 t7Var2 = bp3Var.I1;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                bp3Var.p3();
                ap3 ap3Var = bp3Var.i0[0];
                if (ap3Var != null) {
                    if (bp3Var.s2 != null) {
                        ap3Var.a.h1();
                        io3 io3Var = bp3Var.G0;
                        if (io3Var != null) {
                            mca mcaVar = io3Var.e0;
                            if (mcaVar.k1) {
                                mcaVar.k1 = false;
                                mcaVar.Q0(false);
                            }
                        }
                    }
                    if (!bp3Var.q2) {
                        pr5 pr5Var = bp3Var.t0;
                        if (pr5Var != null) {
                            pr5Var.f(true);
                        }
                        pr5 pr5Var2 = bp3Var.u0;
                        if (pr5Var2 != null) {
                            pr5Var2.f(true);
                        }
                    }
                }
                qn3 qn3Var = bp3Var.I0;
                if (qn3Var != null && qn3Var.getPremiumHint() != null) {
                    bp3Var.I0.getPremiumHint().f(true);
                }
                if (!bp3Var.O) {
                    bp3Var.e5(0.0f);
                }
                bp3Var.F5(false, false);
                aVar = ((e) bp3Var).actionBar;
                aVar.setBackButtonContentDescription(on6.M0(2131754874, null));
                v18.e().k(v18.w4, new Object[0]);
                b95Var = ((e) bp3Var).glassEngine;
                b95Var.g();
                io3 io3Var2 = bp3Var.G0;
                if (io3Var2 != null && (wdaVar2 = io3Var2.h0) != null) {
                    wdaVar2.c = xq3.d;
                }
                if (io3Var2 == null || (wdaVar = io3Var2.h0) == null || !wdaVar.M()) {
                    ArrayList arrayList = (ArrayList) bp3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!bp3Var.y3) {
                            break;
                        }
                    }
                }
                bp3Var.p2 = true;
                if (!bp3Var.v3) {
                    bp3Var.t5(true, false, true, false);
                }
                bp3Var.b0.setCloseButtonVisible(true);
                bp3Var.E5(true);
                bp3Var.e3();
                break;
            case 11:
                y65 y65Var = (y65) obj;
                bn9 bn9Var = y65Var.m1;
                float X0 = y65Var.X0();
                if (X0 != -3.4028235E38f) {
                    float f = cm.m;
                    if (X0 > f && X0 != Float.MAX_VALUE) {
                        y65Var.l2 = true;
                        bn9Var.C0(0, ((int) (X0 - f)) + 1, i83.h);
                        break;
                    }
                } else {
                    y65Var.l1.g1(1, (cm.m - 1) - ((int) bn9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((vo6) obj).x0 = true;
                break;
            case 16:
                ((rc7) ((nw0) obj).b).y = true;
                break;
            case 17:
                ((vz7) obj).J = true;
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 19:
                ap8 ap8Var = (ap8) obj;
                ap8Var.a.getActionBar().G("");
                ap8Var.b.getActionBar().G("");
                ap8Var.c.getSearchField().requestFocus();
                break;
            case 22:
                ata ataVar = (ata) obj;
                ataVar.a.a(true, true);
                ataVar.f.J("");
                ataVar.v0(false, true);
                ataVar.c.k3.O(false);
                break;
            case 23:
                qbc qbcVar = (qbc) obj;
                qbcVar.d = true;
                qbcVar.a.k3.O(true);
                qbcVar.a.B0(0);
                break;
            case 24:
                lic licVar = (lic) obj;
                licVar.F0(true);
                hic hicVar = licVar.v0;
                if (!hicVar.h0.equals("")) {
                    hicVar.M(hicVar.e[0], hicVar.getCurrentPosition(), "", false);
                }
                licVar.v0.setAlpha(0.0f);
                licVar.v0.t0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.L);
                wallpapersListActivity.J.invalidate();
                break;
        }
    }

    @Override // p7
    public final void j(hp4 hp4Var) {
        switch (this.a) {
            case 2:
                j62 j62Var = (j62) this.b;
                i62 i62Var = j62Var.S;
                i62Var.V.remove(hp4Var);
                i62Var.Y(j62Var.U.getSearchField().getText().toString(), false);
                i62Var.a0(null, null, true);
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ci1 ci1Var = (ci1) obj;
                ci1Var.Y = true;
                ci1Var.A0 = editTextBoldCursor.getText().toString();
                ci1Var.f1(true);
                break;
            case 19:
                ap8 ap8Var = (ap8) obj;
                ap8Var.a.getActionBar().F();
                ap8Var.b.getActionBar().F();
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        bn9 bn9Var;
        ev evVar;
        io3 io3Var;
        wda wdaVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                z30 z30Var = (z30) obj;
                y30 y30Var = z30Var.s1;
                if (length > 0) {
                    y30Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    z30Var.o1 = false;
                    y30Var.E(null);
                    break;
                }
            case 2:
                ((j62) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                k72 k72Var = (k72) obj;
                ld ldVar = k72Var.h0;
                ev evVar2 = k72Var.j0;
                bn9 bn9Var2 = k72Var.k0;
                h72 h72Var = k72Var.l0;
                if (h72Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        k72Var.y0 = true;
                        k72Var.Q.setShowSearchProgress(true);
                        evVar2.setVisibility(8);
                        ldVar.setVisibility(8);
                        k72Var.y0();
                        if (bn9Var2.getAdapter() != h72Var) {
                            bn9Var2.setAdapter(h72Var);
                        }
                        bn9Var2.setVisibility(0);
                        k72Var.z0 = h72Var.f.isEmpty();
                        k72Var.x0();
                    } else {
                        evVar2.setVisibility(0);
                        ldVar.setVisibility(0);
                        bn9Var2.setAdapter(null);
                        k72Var.y0();
                        bn9Var2.setVisibility(8);
                        k72Var.O.setVisibility(8);
                    }
                    h72Var.G(obj2);
                    break;
                }
                break;
            case 4:
                sd2 sd2Var = (sd2) obj;
                if (sd2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (bn9Var = sd2Var.b) != null) {
                        gn9 adapter = bn9Var.getAdapter();
                        rd2 rd2Var = sd2Var.e;
                        if (adapter != rd2Var) {
                            sd2Var.b.setAdapter(rd2Var);
                            sd2Var.e.f();
                            sd2Var.b.setFastScrollVisible(false);
                            sd2Var.b.setVerticalScrollBarEnabled(true);
                            sd2Var.d.b();
                        }
                    }
                    sd2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                mj2 mj2Var = (mj2) obj;
                if (mj2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = mj2Var.c.getAdapter() == null ? 0 : mj2Var.c.getAdapter().b();
                    mj2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (evVar = mj2Var.c) != null) {
                        gn9 adapter2 = evVar.getAdapter();
                        ij2 ij2Var = mj2Var.a;
                        if (adapter2 != ij2Var) {
                            ev evVar3 = mj2Var.c;
                            evVar3.a2 = false;
                            evVar3.b2 = false;
                            evVar3.setAdapter(ij2Var);
                            if (b3 == 0) {
                                mj2Var.K0(0);
                            }
                        }
                    }
                    mj2Var.G1.setVisibility(8);
                    mj2Var.F1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                pk2 pk2Var = (pk2) obj;
                pk2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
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
                        bn9 bn9Var3 = contactsActivity.d;
                        if (bn9Var3 != null) {
                            bn9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        bn9 bn9Var4 = contactsActivity.d;
                        if (bn9Var4 != null) {
                            bn9Var4.setAdapter(contactsActivity.h);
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
                g23 g23Var = (g23) obj;
                b62 b62Var = g23Var.d;
                if (isEmpty) {
                    b62Var.getClass();
                    b62Var.e = null;
                    g23Var.e = false;
                    g23Var.a.setAdapter(g23Var.c);
                    g23Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    b62Var.getClass();
                    if (obj6 == null) {
                        b62Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) b62Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        b62Var.h = timer2;
                        timer2.schedule(new e23(b62Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        g23Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                ll3 ll3Var = (ll3) obj;
                ll3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ll3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                bp3 bp3Var = (bp3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((io3Var = bp3Var.G0) != null && (wdaVar = io3Var.h0) != null && wdaVar.M()) || bp3Var.y3 || bp3Var.O)) {
                    bp3Var.p2 = true;
                    if (!bp3Var.v3) {
                        bp3Var.t5(true, false, true, false);
                    }
                }
                io3 io3Var2 = bp3Var.G0;
                if (io3Var2 != null) {
                    View currentView = io3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(io3Var2.Q0) ? true : !io3Var2.k0;
                    io3Var2.Q0 = obj7;
                    io3Var2.P(currentView, io3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((y65) obj).Z0(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ro5 ro5Var = (ro5) obj;
                ro5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != ro5Var.Q) {
                    ro5Var.Q = z2;
                    bn9 bn9Var5 = ro5Var.d;
                    if (bn9Var5 != null) {
                        bn9Var5.setAdapter(!isEmpty2 ? ro5Var.f : ro5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                y36 y36Var = (y36) obj;
                if (editTextBoldCursor.length() != 0) {
                    y36Var.y = true;
                    v36 v36Var = y36Var.s;
                    if (!v36Var.h) {
                        v36Var.h = true;
                        v36Var.f();
                    }
                    y36Var.s.E(editTextBoldCursor.getText().toString());
                    y36Var.h.setFastScrollVisible(false);
                    y36Var.h.setVerticalScrollBarEnabled(true);
                    y36Var.r.e(true, true);
                    y36Var.r.setStickerType(1);
                    y36Var.r.d.setText(on6.M0(2131747777, null));
                    y36Var.r.e.setText(on6.M0(2131745411, null));
                    break;
                } else {
                    y36Var.j0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(obj9);
                int length2 = obj9.length();
                bn9 bn9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (bn9Var6 != null) {
                        bn9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (bn9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                vo6 vo6Var = (vo6) obj;
                if (vo6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vo6Var.y0 = true;
                        vo6Var.r.setShowSearchProgress(true);
                        g3b g3bVar = vo6Var.Z;
                        if (g3bVar != null) {
                            g3bVar.setVisibility(8);
                        }
                        vo6Var.U.setVisibility(8);
                        vo6Var.S.setVisibility(8);
                        gn9 adapter3 = vo6Var.V.getAdapter();
                        h72 h72Var2 = vo6Var.W;
                        if (adapter3 != h72Var2) {
                            vo6Var.V.setAdapter(h72Var2);
                        }
                        vo6Var.V.setVisibility(0);
                        vo6Var.z0 = vo6Var.W.b() == 0;
                    } else {
                        g3b g3bVar2 = vo6Var.Z;
                        if (g3bVar2 != null) {
                            g3bVar2.setVisibility(0);
                        }
                        vo6Var.U.setVisibility(0);
                        vo6Var.S.setVisibility(0);
                        vo6Var.V.setAdapter(null);
                        vo6Var.V.setVisibility(8);
                    }
                    vo6Var.W0();
                    vo6Var.X0();
                    vo6Var.W.G(obj10);
                    break;
                }
                break;
            case 16:
                ((rc7) ((nw0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                ((vz7) obj).o0(editTextBoldCursor.getText().toString().trim());
                break;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(on6.M0(2131747777, "NoResult"));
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
                ap8 ap8Var = (ap8) obj;
                ap8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ap8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                au9 au9Var = (au9) obj;
                if (obj12 == null) {
                    au9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = au9Var.f;
                    if (arrayList == null) {
                        au9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < au9Var.h.size(); i++) {
                        tnc tncVar = (tnc) au9Var.h.get(i);
                        if (tncVar.d.startsWith(lowerCase)) {
                            au9Var.f.add(0, tncVar);
                        } else if (tncVar.d.contains(lowerCase)) {
                            au9Var.f.add(tncVar);
                        }
                    }
                    au9Var.c.f();
                }
                int length3 = obj12.length();
                bn9 bn9Var7 = au9Var.b;
                if (length3 != 0) {
                    if (bn9Var7 != null) {
                        bn9Var7.setAdapter(au9Var.c);
                        break;
                    }
                } else if (bn9Var7 != null) {
                    au9Var.d.setVisibility(8);
                    au9Var.b.setAdapter(au9Var.a);
                    break;
                }
                break;
            case 22:
                ((ata) obj).f.J(editTextBoldCursor.getText().toString());
                break;
            case 23:
                qbc qbcVar = (qbc) obj;
                qbcVar.e = editTextBoldCursor.getText().toString();
                qbcVar.a.k3.O(true);
                qbcVar.a.B0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                hic hicVar = ((lic) obj).v0;
                if (!hicVar.h0.equals(obj13)) {
                    hicVar.M(hicVar.e[0], hicVar.getCurrentPosition(), obj13, false);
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

    private final void r(hp4 hp4Var) {
    }
}
