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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q10 extends n7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n7
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                gk3 gk3Var = (gk3) obj;
                r7 r7Var = gk3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (gk3Var.p2 == null) {
                    return true;
                }
                gk3Var.finishFragment();
                return false;
            case 18:
                ((yc8) obj).finishFragment();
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
                gk3 gk3Var = (gk3) this.b;
                aVar = ((e) gk3Var).actionBar;
                return !aVar.y() && gk3Var.X3 == null;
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
                    kpa kpaVar = profileActivity.U0;
                    kpaVar.e.clearFocus();
                    hl.u1(kpaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.k3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override // n7
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                p0d p0dVar = wallpapersListActivity.I;
                p0dVar.n = null;
                p0dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(xd6.M0(2131745536, null));
                break;
        }
    }

    @Override // n7
    public final void h() {
        n05 n05Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i20 i20Var = (i20) obj;
                if (i20Var.q1) {
                    i20Var.p1 = false;
                    i20Var.q1 = false;
                    i20Var.r0 = true;
                    i20Var.t1.E(null);
                    r7 r7Var = i20Var.d2;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        break;
                    }
                }
                break;
            case 1:
                yf1 yf1Var = (yf1) obj;
                yf1Var.x0 = "";
                yf1Var.J.setVisibility(0);
                if (yf1Var.V) {
                    yf1Var.V = false;
                    yf1Var.W0(true);
                    break;
                }
                break;
            case 2:
                z32 z32Var = (z32) obj;
                z32Var.c0 = false;
                z32Var.H.setVisibility(0);
                n32 n32Var = z32Var.r;
                xa9 adapter = n32Var.getAdapter();
                r32 r32Var = z32Var.w;
                if (adapter != r32Var) {
                    n32Var.setAdapter(r32Var);
                }
                r32Var.f();
                z32Var.E.Y(null, true);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                x42Var.d0 = false;
                x42Var.e0 = false;
                x42Var.O.G(null);
                x42Var.i0();
                x42Var.M.setVisibility(0);
                x42Var.K.setVisibility(0);
                x42Var.N.setVisibility(8);
                x42Var.s.setVisibility(8);
                break;
            case 4:
                va2 va2Var = (va2) obj;
                va2Var.e.F(null);
                va2Var.O = false;
                va2Var.b.setAdapter(va2Var.a);
                va2Var.a.f();
                va2Var.b.setFastScrollVisible(true);
                va2Var.b.setVerticalScrollBarEnabled(false);
                va2Var.d.setShowAtCenter(false);
                va2Var.d.b();
                break;
            case 5:
                lg2 lg2Var = (lg2) obj;
                lg2Var.e.F(null);
                lg2Var.o1 = false;
                fu fuVar = lg2Var.c;
                fuVar.X1 = false;
                fuVar.Y1 = false;
                fuVar.setAdapter(lg2Var.a);
                lg2Var.a.f();
                lg2Var.c.setFastScrollVisible(true);
                lg2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                lh2 lh2Var = (lh2) obj;
                lh2Var.n = null;
                wa waVar = lh2Var.a;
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
                vy2 vy2Var = (vy2) obj;
                r32 r32Var2 = vy2Var.d;
                r32Var2.getClass();
                r32Var2.e = null;
                vy2Var.f = false;
                vy2Var.e = false;
                vy2Var.a.setAdapter(vy2Var.c);
                vy2Var.a.setFastScrollVisible(true);
                break;
            case 9:
                ng3 ng3Var = (ng3) obj;
                ng3Var.a.getActionBar().o(false);
                ng3Var.b.getActionBar().o(false);
                break;
            case 10:
                gk3 gk3Var = (gk3) obj;
                sj3 sj3Var = gk3Var.Y;
                if (sj3Var != null) {
                    ArrayList arrayList = sj3Var.H;
                    if (!arrayList.isEmpty() && sj3Var.J != null) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (((ti4) arrayList.get(i)).h) {
                                ((jj3) sj3Var.J).a((ti4) arrayList.get(i));
                            }
                        }
                    }
                }
                gk3Var.l2 = false;
                gk3Var.m2 = false;
                fk3 fk3Var = gk3Var.f0[0];
                if (fk3Var != null) {
                    fk3Var.a.setEmptyView(gk3Var.Y2 == 0 ? fk3Var.x : null);
                    gk3Var.j5(false, false, true, false);
                }
                gk3Var.v5(false, false);
                lq7.e().k(lq7.u4, Boolean.TRUE);
                gk3Var.Y.setCloseButtonVisible(false);
                gk3Var.u5(true);
                gk3Var.W2();
                n05Var = ((e) gk3Var).glassEngine;
                n05Var.g();
                break;
            case 11:
                ((ty4) obj).e1(null);
                break;
            case 12:
                pf5 pf5Var = (pf5) obj;
                if (pf5Var.N) {
                    pf5Var.f.E(null);
                    pf5Var.N = false;
                    pf5Var.d.setAdapter(pf5Var.e);
                    break;
                }
                break;
            case 13:
                ((ku5) obj).b0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.l0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                df6 df6Var = (df6) obj;
                df6Var.u0 = false;
                df6Var.v0 = false;
                df6Var.T.G(null);
                df6Var.N0();
                kpa kpaVar = df6Var.W;
                if (kpaVar != null) {
                    kpaVar.setVisibility(0);
                }
                df6Var.R.setVisibility(0);
                df6Var.P.setVisibility(0);
                df6Var.S.setAdapter(null);
                df6Var.S.setVisibility(8);
                df6Var.M0(false);
                break;
            case 16:
                z27 z27Var = (z27) ((qu0) obj).b;
                z27Var.y = false;
                z27Var.j(null);
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(xd6.M0(2131747934, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 20:
                eh9 eh9Var = (eh9) obj;
                eh9Var.o0(true);
                hl.r(eh9Var.L);
                eh9Var.K = null;
                eh9Var.e.s(null);
                break;
            case 21:
                vh9 vh9Var = (vh9) obj;
                vh9Var.f = null;
                if (vh9Var.b != null) {
                    vh9Var.d.setVisibility(8);
                    vh9Var.b.setAdapter(vh9Var.a);
                    break;
                }
                break;
            case 22:
                mfa mfaVar = (mfa) obj;
                mfaVar.a.a(false, true);
                mfaVar.n0(false, true);
                mfaVar.c.g3.O(false);
                break;
            case 23:
                swb swbVar = (swb) obj;
                swbVar.d = false;
                swbVar.e = null;
                swbVar.a.g3.O(true);
                swbVar.a.y0(0);
                break;
            case 24:
                ((r3c) obj).w0(false);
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
        a aVar;
        n05 n05Var;
        z0a z0aVar;
        z0a z0aVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i20 i20Var = (i20) obj;
                e76 e76Var = i20Var.s1;
                int M0 = e76Var.M0();
                i20Var.l2 = M0;
                View m = e76Var.m(M0);
                i20Var.m2 = m == null ? 0 : m.getTop();
                i20Var.q1 = true;
                i20Var.s0(false);
                i20Var.t1.f();
                r7 r7Var = i20Var.d2;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((yf1) obj).J.setVisibility(8);
                break;
            case 2:
                z32 z32Var = (z32) obj;
                z32Var.c0 = true;
                z32Var.H.setVisibility(8);
                z32Var.b.d1(z32Var.G.getSearchField(), true);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                x42Var.d0 = true;
                x42Var.b.d1(x42Var.x.getSearchField(), true);
                break;
            case 4:
                va2 va2Var = (va2) obj;
                va2Var.O = true;
                va2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((lg2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.e0();
                break;
            case 8:
                ((vy2) obj).f = true;
                break;
            case 9:
                ng3 ng3Var = (ng3) obj;
                ng3Var.a.getActionBar().E();
                ng3Var.b.getActionBar().E();
                ng3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                gk3 gk3Var = (gk3) obj;
                gk3Var.l2 = true;
                r7 r7Var2 = gk3Var.F1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                gk3Var.h3();
                fk3 fk3Var = gk3Var.f0[0];
                if (fk3Var != null) {
                    if (gk3Var.p2 != null) {
                        fk3Var.a.g1();
                        mj3 mj3Var = gk3Var.D0;
                        if (mj3Var != null) {
                            yz9 yz9Var = mj3Var.b0;
                            if (yz9Var.h1) {
                                yz9Var.h1 = false;
                                yz9Var.N0(false);
                            }
                        }
                    }
                    if (!gk3Var.n2) {
                        ni5 ni5Var = gk3Var.q0;
                        if (ni5Var != null) {
                            ni5Var.f(true);
                        }
                        ni5 ni5Var2 = gk3Var.r0;
                        if (ni5Var2 != null) {
                            ni5Var2.f(true);
                        }
                    }
                }
                ui3 ui3Var = gk3Var.F0;
                if (ui3Var != null && ui3Var.getPremiumHint() != null) {
                    gk3Var.F0.getPremiumHint().f(true);
                }
                if (!gk3Var.L) {
                    gk3Var.V4(0.0f);
                }
                gk3Var.v5(false, false);
                aVar = ((e) gk3Var).actionBar;
                aVar.setBackButtonContentDescription(xd6.M0(2131754874, null));
                lq7.e().k(lq7.u4, new Object[0]);
                n05Var = ((e) gk3Var).glassEngine;
                n05Var.g();
                mj3 mj3Var2 = gk3Var.D0;
                if (mj3Var2 != null && (z0aVar2 = mj3Var2.e0) != null) {
                    z0aVar2.c = cm3.d;
                }
                if (mj3Var2 == null || (z0aVar = mj3Var2.e0) == null || !z0aVar.M()) {
                    ArrayList arrayList = (ArrayList) gk3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!gk3Var.v3) {
                            break;
                        }
                    }
                }
                gk3Var.m2 = true;
                if (!gk3Var.s3) {
                    gk3Var.j5(true, false, true, false);
                }
                gk3Var.Y.setCloseButtonVisible(true);
                gk3Var.u5(true);
                gk3Var.W2();
                break;
            case 11:
                ty4 ty4Var = (ty4) obj;
                ra9 ra9Var = ty4Var.n1;
                float c1 = ty4Var.c1();
                if (c1 != -3.4028235E38f) {
                    float f = hl.m;
                    if (c1 > f && c1 != Float.MAX_VALUE) {
                        ty4Var.m2 = true;
                        ra9Var.z0(0, ((int) (c1 - f)) + 1, v43.h);
                        break;
                    }
                } else {
                    ty4Var.m1.g1(1, (hl.m - 1) - ((int) ra9Var.getY()));
                    break;
                }
                break;
            case 15:
                ((df6) obj).u0 = true;
                break;
            case 16:
                ((z27) ((qu0) obj).b).y = true;
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 18:
                yc8 yc8Var = (yc8) obj;
                yc8Var.a.getActionBar().E();
                yc8Var.b.getActionBar().E();
                yc8Var.c.getSearchField().requestFocus();
                break;
            case 20:
                ((eh9) obj).o0(false);
                break;
            case 22:
                mfa mfaVar = (mfa) obj;
                mfaVar.a.a(true, true);
                mfaVar.f.I("");
                mfaVar.n0(false, true);
                mfaVar.c.g3.O(false);
                break;
            case 23:
                swb swbVar = (swb) obj;
                swbVar.d = true;
                swbVar.a.g3.O(true);
                swbVar.a.y0(0);
                break;
            case 24:
                r3c r3cVar = (r3c) obj;
                r3cVar.w0(true);
                m3c m3cVar = r3cVar.s0;
                if (!m3cVar.e0.equals("")) {
                    m3cVar.N(m3cVar.e[0], m3cVar.getCurrentPosition(), "", false);
                }
                r3cVar.s0.setAlpha(0.0f);
                r3cVar.s0.q0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // n7
    public final void j(ti4 ti4Var) {
        switch (this.a) {
            case 2:
                z32 z32Var = (z32) this.b;
                y32 y32Var = z32Var.E;
                y32Var.S.remove(ti4Var);
                y32Var.Y(z32Var.G.getSearchField().getText().toString(), false);
                y32Var.a0(null, null, true);
                break;
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                yf1 yf1Var = (yf1) obj;
                yf1Var.V = true;
                yf1Var.x0 = editTextBoldCursor.getText().toString();
                yf1Var.W0(true);
                break;
            case 18:
                yc8 yc8Var = (yc8) obj;
                yc8Var.a.getActionBar().D();
                yc8Var.b.getActionBar().D();
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ra9 ra9Var;
        fu fuVar;
        mj3 mj3Var;
        z0a z0aVar;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                int length = editTextBoldCursor.length();
                i20 i20Var = (i20) obj;
                h20 h20Var = i20Var.t1;
                if (length > 0) {
                    h20Var.E(editTextBoldCursor.getText().toString());
                    break;
                } else {
                    i20Var.p1 = false;
                    h20Var.E(null);
                    break;
                }
            case 2:
                ((z32) obj).E.Y(editTextBoldCursor.getText().toString(), false);
                break;
            case 3:
                x42 x42Var = (x42) obj;
                zc zcVar = x42Var.K;
                fu fuVar2 = x42Var.M;
                ra9 ra9Var2 = x42Var.N;
                v42 v42Var = x42Var.O;
                if (v42Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        x42Var.e0 = true;
                        x42Var.x.setShowSearchProgress(true);
                        fuVar2.setVisibility(8);
                        zcVar.setVisibility(8);
                        if (ra9Var2.getAdapter() != v42Var) {
                            ra9Var2.setAdapter(v42Var);
                        }
                        ra9Var2.setVisibility(0);
                        x42Var.f0 = v42Var.f.isEmpty();
                        x42Var.i0();
                    } else {
                        fuVar2.setVisibility(0);
                        zcVar.setVisibility(0);
                        ra9Var2.setAdapter(null);
                        ra9Var2.setVisibility(8);
                        x42Var.s.setVisibility(8);
                    }
                    v42Var.G(obj2);
                    break;
                }
                break;
            case 4:
                va2 va2Var = (va2) obj;
                if (va2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ra9Var = va2Var.b) != null) {
                        xa9 adapter = ra9Var.getAdapter();
                        ua2 ua2Var = va2Var.e;
                        if (adapter != ua2Var) {
                            va2Var.b.setAdapter(ua2Var);
                            va2Var.e.f();
                            va2Var.b.setFastScrollVisible(false);
                            va2Var.b.setVerticalScrollBarEnabled(true);
                            va2Var.d.b();
                        }
                    }
                    va2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                lg2 lg2Var = (lg2) obj;
                if (lg2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = lg2Var.c.getAdapter() == null ? 0 : lg2Var.c.getAdapter().b();
                    lg2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (fuVar = lg2Var.c) != null) {
                        xa9 adapter2 = fuVar.getAdapter();
                        hg2 hg2Var = lg2Var.a;
                        if (adapter2 != hg2Var) {
                            fu fuVar3 = lg2Var.c;
                            fuVar3.X1 = false;
                            fuVar3.Y1 = false;
                            fuVar3.setAdapter(hg2Var);
                            if (b3 == 0) {
                                lg2Var.B0(0);
                            }
                        }
                    }
                    lg2Var.D1.setVisibility(8);
                    lg2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                lh2 lh2Var = (lh2) obj;
                lh2Var.n = editTextBoldCursor.getText().toString();
                wa waVar = lh2Var.a;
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
                        ra9 ra9Var3 = contactsActivity.d;
                        if (ra9Var3 != null) {
                            ra9Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        ra9 ra9Var4 = contactsActivity.d;
                        if (ra9Var4 != null) {
                            ra9Var4.setAdapter(contactsActivity.h);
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
                vy2 vy2Var = (vy2) obj;
                r32 r32Var = vy2Var.d;
                if (isEmpty) {
                    r32Var.getClass();
                    r32Var.e = null;
                    vy2Var.e = false;
                    vy2Var.a.setAdapter(vy2Var.c);
                    vy2Var.a.setFastScrollVisible(true);
                    break;
                } else {
                    r32Var.getClass();
                    if (obj6 == null) {
                        r32Var.e = null;
                    } else {
                        try {
                            Timer timer = (Timer) r32Var.h;
                            if (timer != null) {
                                timer.cancel();
                            }
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        r32Var.h = timer2;
                        timer2.schedule(new ty2(r32Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        vy2Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                ng3 ng3Var = (ng3) obj;
                ng3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ng3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                gk3 gk3Var = (gk3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((mj3Var = gk3Var.D0) != null && (z0aVar = mj3Var.e0) != null && z0aVar.M()) || gk3Var.v3 || gk3Var.L)) {
                    gk3Var.m2 = true;
                    if (!gk3Var.s3) {
                        gk3Var.j5(true, false, true, false);
                    }
                }
                mj3 mj3Var2 = gk3Var.D0;
                if (mj3Var2 != null) {
                    View currentView = mj3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(mj3Var2.N0) ? true : !mj3Var2.h0;
                    mj3Var2.N0 = obj7;
                    mj3Var2.Q(currentView, mj3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((ty4) obj).e1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                pf5 pf5Var = (pf5) obj;
                pf5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != pf5Var.N) {
                    pf5Var.N = z2;
                    ra9 ra9Var5 = pf5Var.d;
                    if (ra9Var5 != null) {
                        ra9Var5.setAdapter(!isEmpty2 ? pf5Var.f : pf5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                ku5 ku5Var = (ku5) obj;
                if (editTextBoldCursor.length() != 0) {
                    ku5Var.y = true;
                    hu5 hu5Var = ku5Var.s;
                    if (!hu5Var.h) {
                        hu5Var.h = true;
                        hu5Var.f();
                    }
                    ku5Var.s.E(editTextBoldCursor.getText().toString());
                    ku5Var.h.setFastScrollVisible(false);
                    ku5Var.h.setVerticalScrollBarEnabled(true);
                    ku5Var.r.e(true, true);
                    ku5Var.r.setStickerType(1);
                    ku5Var.r.d.setText(xd6.M0(2131747890, null));
                    ku5Var.r.e.setText(xd6.M0(2131745527, null));
                    break;
                } else {
                    ku5Var.b0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.l0(obj9);
                int length2 = obj9.length();
                ra9 ra9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ra9Var6 != null) {
                        ra9Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (ra9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                df6 df6Var = (df6) obj;
                if (df6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        df6Var.v0 = true;
                        df6Var.r.setShowSearchProgress(true);
                        kpa kpaVar = df6Var.W;
                        if (kpaVar != null) {
                            kpaVar.setVisibility(8);
                        }
                        df6Var.R.setVisibility(8);
                        df6Var.P.setVisibility(8);
                        xa9 adapter3 = df6Var.S.getAdapter();
                        v42 v42Var2 = df6Var.T;
                        if (adapter3 != v42Var2) {
                            df6Var.S.setAdapter(v42Var2);
                        }
                        df6Var.S.setVisibility(0);
                        df6Var.w0 = df6Var.T.b() == 0;
                    } else {
                        kpa kpaVar2 = df6Var.W;
                        if (kpaVar2 != null) {
                            kpaVar2.setVisibility(0);
                        }
                        df6Var.R.setVisibility(0);
                        df6Var.P.setVisibility(0);
                        df6Var.S.setAdapter(null);
                        df6Var.S.setVisibility(8);
                    }
                    df6Var.N0();
                    df6Var.O0();
                    df6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((z27) ((qu0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(xd6.M0(2131747890, "NoResult"));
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
                yc8 yc8Var = (yc8) obj;
                yc8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                yc8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 20:
                eh9 eh9Var = (eh9) obj;
                eh9Var.K = editTextBoldCursor.getText().toString();
                sf9 sf9Var = eh9Var.L;
                hl.r(sf9Var);
                hl.e3(sf9Var, 350L);
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                vh9 vh9Var = (vh9) obj;
                if (obj12 == null) {
                    vh9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = vh9Var.f;
                    if (arrayList == null) {
                        vh9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < vh9Var.h.size(); i++) {
                        r8c r8cVar = (r8c) vh9Var.h.get(i);
                        if (r8cVar.d.startsWith(lowerCase)) {
                            vh9Var.f.add(0, r8cVar);
                        } else if (r8cVar.d.contains(lowerCase)) {
                            vh9Var.f.add(r8cVar);
                        }
                    }
                    vh9Var.c.f();
                }
                int length3 = obj12.length();
                ra9 ra9Var7 = vh9Var.b;
                if (length3 != 0) {
                    if (ra9Var7 != null) {
                        ra9Var7.setAdapter(vh9Var.c);
                        break;
                    }
                } else if (ra9Var7 != null) {
                    vh9Var.d.setVisibility(8);
                    vh9Var.b.setAdapter(vh9Var.a);
                    break;
                }
                break;
            case 22:
                ((mfa) obj).f.I(editTextBoldCursor.getText().toString());
                break;
            case 23:
                swb swbVar = (swb) obj;
                swbVar.e = editTextBoldCursor.getText().toString();
                swbVar.a.g3.O(true);
                swbVar.a.y0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                m3c m3cVar = ((r3c) obj).s0;
                if (!m3cVar.e0.equals(obj13)) {
                    m3cVar.N(m3cVar.e[0], m3cVar.getCurrentPosition(), obj13, false);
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

    private final void r(ti4 ti4Var) {
    }
}
