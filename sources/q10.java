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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                dk3 dk3Var = (dk3) obj;
                r7 r7Var = dk3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (dk3Var.p2 == null) {
                    return true;
                }
                dk3Var.finishFragment();
                return false;
            case 18:
                ((rb8) obj).finishFragment();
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
                dk3 dk3Var = (dk3) this.b;
                aVar = ((e) dk3Var).actionBar;
                return !aVar.z() && dk3Var.X3 == null;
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
                    doa doaVar = profileActivity.U0;
                    doaVar.e.clearFocus();
                    gl.u1(doaVar.e);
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
                yyc yycVar = wallpapersListActivity.I;
                yycVar.n = null;
                yycVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(sc6.M0(2131745536, null));
                break;
        }
    }

    @Override // n7
    public final void h() {
        sz4 sz4Var;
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
                r99 adapter = n32Var.getAdapter();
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
                x42Var.h0();
                x42Var.M.setVisibility(0);
                x42Var.K.setVisibility(0);
                x42Var.N.setVisibility(8);
                x42Var.s.setVisibility(8);
                break;
            case 4:
                ua2 ua2Var = (ua2) obj;
                ua2Var.e.F(null);
                ua2Var.O = false;
                ua2Var.b.setAdapter(ua2Var.a);
                ua2Var.a.f();
                ua2Var.b.setFastScrollVisible(true);
                ua2Var.b.setVerticalScrollBarEnabled(false);
                ua2Var.d.setShowAtCenter(false);
                ua2Var.d.b();
                break;
            case 5:
                kg2 kg2Var = (kg2) obj;
                kg2Var.e.F(null);
                kg2Var.o1 = false;
                fu fuVar = kg2Var.c;
                fuVar.X1 = false;
                fuVar.Y1 = false;
                fuVar.setAdapter(kg2Var.a);
                kg2Var.a.f();
                kg2Var.c.setFastScrollVisible(true);
                kg2Var.c.setVerticalScrollBarEnabled(false);
                break;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = null;
                va vaVar = kh2Var.a;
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
                contactsActivity.d0();
                break;
            case 8:
                ty2 ty2Var = (ty2) obj;
                r32 r32Var2 = ty2Var.d;
                r32Var2.getClass();
                r32Var2.e = null;
                ty2Var.f = false;
                ty2Var.e = false;
                ty2Var.a.setAdapter(ty2Var.c);
                ty2Var.a.setFastScrollVisible(true);
                break;
            case 9:
                kg3 kg3Var = (kg3) obj;
                kg3Var.a.getActionBar().o(false);
                kg3Var.b.getActionBar().o(false);
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                qj3 qj3Var = dk3Var.Y;
                if (qj3Var != null) {
                    ArrayList arrayList = qj3Var.H;
                    if (!arrayList.isEmpty() && qj3Var.J != null) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (((mi4) arrayList.get(i)).h) {
                                ((gj3) qj3Var.J).a((mi4) arrayList.get(i));
                            }
                        }
                    }
                }
                dk3Var.l2 = false;
                dk3Var.m2 = false;
                ck3 ck3Var = dk3Var.f0[0];
                if (ck3Var != null) {
                    ck3Var.a.setEmptyView(dk3Var.Y2 == 0 ? ck3Var.x : null);
                    dk3Var.j5(false, false, true, false);
                }
                dk3Var.v5(false, false);
                ep7.e().k(ep7.u4, Boolean.TRUE);
                dk3Var.Y.setCloseButtonVisible(false);
                dk3Var.u5(true);
                dk3Var.W2();
                sz4Var = ((e) dk3Var).glassEngine;
                sz4Var.g();
                break;
            case 11:
                ((yx4) obj).e1(null);
                break;
            case 12:
                le5 le5Var = (le5) obj;
                if (le5Var.N) {
                    le5Var.f.E(null);
                    le5Var.N = false;
                    le5Var.d.setAdapter(le5Var.e);
                    break;
                }
                break;
            case 13:
                ((ht5) obj).a0();
                break;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.k0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                yd6 yd6Var = (yd6) obj;
                yd6Var.u0 = false;
                yd6Var.v0 = false;
                yd6Var.T.G(null);
                yd6Var.N0();
                doa doaVar = yd6Var.W;
                if (doaVar != null) {
                    doaVar.setVisibility(0);
                }
                yd6Var.R.setVisibility(0);
                yd6Var.P.setVisibility(0);
                yd6Var.S.setAdapter(null);
                yd6Var.S.setVisibility(8);
                yd6Var.M0(false);
                break;
            case 16:
                x17 x17Var = (x17) ((qu0) obj).b;
                x17Var.y = false;
                x17Var.j(null);
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(sc6.M0(2131747934, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                break;
            case 20:
                xf9 xf9Var = (xf9) obj;
                xf9Var.n0(true);
                gl.r(xf9Var.L);
                xf9Var.K = null;
                xf9Var.e.s(null);
                break;
            case 21:
                og9 og9Var = (og9) obj;
                og9Var.f = null;
                if (og9Var.b != null) {
                    og9Var.d.setVisibility(8);
                    og9Var.b.setAdapter(og9Var.a);
                    break;
                }
                break;
            case 22:
                gea geaVar = (gea) obj;
                geaVar.a.a(false, true);
                geaVar.m0(false, true);
                geaVar.c.g3.O(false);
                break;
            case 23:
                mvb mvbVar = (mvb) obj;
                mvbVar.d = false;
                mvbVar.e = null;
                mvbVar.a.g3.O(true);
                mvbVar.a.y0(0);
                break;
            case 24:
                ((k2c) obj).w0(false);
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
        sz4 sz4Var;
        sz9 sz9Var;
        sz9 sz9Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i20 i20Var = (i20) obj;
                a66 a66Var = i20Var.s1;
                int M0 = a66Var.M0();
                i20Var.l2 = M0;
                View m = a66Var.m(M0);
                i20Var.m2 = m == null ? 0 : m.getTop();
                i20Var.q1 = true;
                i20Var.r0(false);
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
                ua2 ua2Var = (ua2) obj;
                ua2Var.O = true;
                ua2Var.d.setShowAtCenter(true);
                break;
            case 5:
                ((kg2) obj).o1 = true;
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.E = true;
                contactsActivity.d0();
                break;
            case 8:
                ((ty2) obj).f = true;
                break;
            case 9:
                kg3 kg3Var = (kg3) obj;
                kg3Var.a.getActionBar().E();
                kg3Var.b.getActionBar().E();
                kg3Var.c.getSearchField().requestFocus();
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                dk3Var.l2 = true;
                r7 r7Var2 = dk3Var.F1;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                dk3Var.h3();
                ck3 ck3Var = dk3Var.f0[0];
                if (ck3Var != null) {
                    if (dk3Var.p2 != null) {
                        ck3Var.a.g1();
                        kj3 kj3Var = dk3Var.D0;
                        if (kj3Var != null) {
                            ry9 ry9Var = kj3Var.b0;
                            if (ry9Var.h1) {
                                ry9Var.h1 = false;
                                ry9Var.N0(false);
                            }
                        }
                    }
                    if (!dk3Var.n2) {
                        jh5 jh5Var = dk3Var.q0;
                        if (jh5Var != null) {
                            jh5Var.f(true);
                        }
                        jh5 jh5Var2 = dk3Var.r0;
                        if (jh5Var2 != null) {
                            jh5Var2.f(true);
                        }
                    }
                }
                ri3 ri3Var = dk3Var.F0;
                if (ri3Var != null && ri3Var.getPremiumHint() != null) {
                    dk3Var.F0.getPremiumHint().f(true);
                }
                if (!dk3Var.L) {
                    dk3Var.V4(0.0f);
                }
                dk3Var.v5(false, false);
                aVar = ((e) dk3Var).actionBar;
                aVar.setBackButtonContentDescription(sc6.M0(2131754874, null));
                ep7.e().k(ep7.u4, new Object[0]);
                sz4Var = ((e) dk3Var).glassEngine;
                sz4Var.g();
                kj3 kj3Var2 = dk3Var.D0;
                if (kj3Var2 != null && (sz9Var2 = kj3Var2.e0) != null) {
                    sz9Var2.c = am3.d;
                }
                if (kj3Var2 == null || (sz9Var = kj3Var2.e0) == null || !sz9Var.M()) {
                    ArrayList arrayList = (ArrayList) dk3Var.getMessagesController().w.get(0);
                    if ((arrayList != null ? arrayList.size() : 0) <= 10) {
                        if (!dk3Var.v3) {
                            break;
                        }
                    }
                }
                dk3Var.m2 = true;
                if (!dk3Var.s3) {
                    dk3Var.j5(true, false, true, false);
                }
                dk3Var.Y.setCloseButtonVisible(true);
                dk3Var.u5(true);
                dk3Var.W2();
                break;
            case 11:
                yx4 yx4Var = (yx4) obj;
                l99 l99Var = yx4Var.n1;
                float c1 = yx4Var.c1();
                if (c1 != -3.4028235E38f) {
                    float f = gl.m;
                    if (c1 > f && c1 != Float.MAX_VALUE) {
                        yx4Var.m2 = true;
                        l99Var.z0(0, ((int) (c1 - f)) + 1, t43.h);
                        break;
                    }
                } else {
                    yx4Var.m1.g1(1, (gl.m - 1) - ((int) l99Var.getY()));
                    break;
                }
                break;
            case 15:
                ((yd6) obj).u0 = true;
                break;
            case 16:
                ((x17) ((qu0) obj).b).y = true;
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.f = true;
                notificationsCustomSettingsActivity.c.setShowAtCenter(true);
                break;
            case 18:
                rb8 rb8Var = (rb8) obj;
                rb8Var.a.getActionBar().E();
                rb8Var.b.getActionBar().E();
                rb8Var.c.getSearchField().requestFocus();
                break;
            case 20:
                ((xf9) obj).n0(false);
                break;
            case 22:
                gea geaVar = (gea) obj;
                geaVar.a.a(true, true);
                geaVar.f.I("");
                geaVar.m0(false, true);
                geaVar.c.g3.O(false);
                break;
            case 23:
                mvb mvbVar = (mvb) obj;
                mvbVar.d = true;
                mvbVar.a.g3.O(true);
                mvbVar.a.y0(0);
                break;
            case 24:
                k2c k2cVar = (k2c) obj;
                k2cVar.w0(true);
                f2c f2cVar = k2cVar.s0;
                if (!f2cVar.e0.equals("")) {
                    f2cVar.N(f2cVar.e[0], f2cVar.getCurrentPosition(), "", false);
                }
                k2cVar.s0.setAlpha(0.0f);
                k2cVar.s0.q0.e(true, false);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.I);
                wallpapersListActivity.G.invalidate();
                break;
        }
    }

    @Override // n7
    public final void j(mi4 mi4Var) {
        switch (this.a) {
            case 2:
                z32 z32Var = (z32) this.b;
                y32 y32Var = z32Var.E;
                y32Var.S.remove(mi4Var);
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
                rb8 rb8Var = (rb8) obj;
                rb8Var.a.getActionBar().D();
                rb8Var.b.getActionBar().D();
                break;
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        l99 l99Var;
        fu fuVar;
        kj3 kj3Var;
        sz9 sz9Var;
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
                yc ycVar = x42Var.K;
                fu fuVar2 = x42Var.M;
                l99 l99Var2 = x42Var.N;
                v42 v42Var = x42Var.O;
                if (v42Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        x42Var.e0 = true;
                        x42Var.x.setShowSearchProgress(true);
                        fuVar2.setVisibility(8);
                        ycVar.setVisibility(8);
                        if (l99Var2.getAdapter() != v42Var) {
                            l99Var2.setAdapter(v42Var);
                        }
                        l99Var2.setVisibility(0);
                        x42Var.f0 = v42Var.f.isEmpty();
                        x42Var.h0();
                    } else {
                        fuVar2.setVisibility(0);
                        ycVar.setVisibility(0);
                        l99Var2.setAdapter(null);
                        l99Var2.setVisibility(8);
                        x42Var.s.setVisibility(8);
                    }
                    v42Var.G(obj2);
                    break;
                }
                break;
            case 4:
                ua2 ua2Var = (ua2) obj;
                if (ua2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (l99Var = ua2Var.b) != null) {
                        r99 adapter = l99Var.getAdapter();
                        ta2 ta2Var = ua2Var.e;
                        if (adapter != ta2Var) {
                            ua2Var.b.setAdapter(ta2Var);
                            ua2Var.e.f();
                            ua2Var.b.setFastScrollVisible(false);
                            ua2Var.b.setVerticalScrollBarEnabled(true);
                            ua2Var.d.b();
                        }
                    }
                    ua2Var.e.F(obj3);
                    break;
                }
                break;
            case 5:
                kg2 kg2Var = (kg2) obj;
                if (kg2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    int b3 = kg2Var.c.getAdapter() == null ? 0 : kg2Var.c.getAdapter().b();
                    kg2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (fuVar = kg2Var.c) != null) {
                        r99 adapter2 = fuVar.getAdapter();
                        gg2 gg2Var = kg2Var.a;
                        if (adapter2 != gg2Var) {
                            fu fuVar3 = kg2Var.c;
                            fuVar3.X1 = false;
                            fuVar3.Y1 = false;
                            fuVar3.setAdapter(gg2Var);
                            if (b3 == 0) {
                                kg2Var.B0(0);
                            }
                        }
                    }
                    kg2Var.D1.setVisibility(8);
                    kg2Var.C1.setVisibility(0);
                    break;
                }
                break;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = editTextBoldCursor.getText().toString();
                va vaVar = kh2Var.a;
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
                        l99 l99Var3 = contactsActivity.d;
                        if (l99Var3 != null) {
                            l99Var3.setAdapter(contactsActivity.b);
                            contactsActivity.d.setSectionsType(1);
                            contactsActivity.d.setFastScrollVisible(true);
                            contactsActivity.d.setVerticalScrollBarEnabled(false);
                            break;
                        }
                    } else {
                        contactsActivity.y = true;
                        l99 l99Var4 = contactsActivity.d;
                        if (l99Var4 != null) {
                            l99Var4.setAdapter(contactsActivity.h);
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
                ty2 ty2Var = (ty2) obj;
                r32 r32Var = ty2Var.d;
                if (isEmpty) {
                    r32Var.getClass();
                    r32Var.e = null;
                    ty2Var.e = false;
                    ty2Var.a.setAdapter(ty2Var.c);
                    ty2Var.a.setFastScrollVisible(true);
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
                            yc4.g(e, true);
                        }
                        Timer timer2 = new Timer();
                        r32Var.h = timer2;
                        timer2.schedule(new ry2(r32Var, obj6, b2), 100L, 300L);
                    }
                    if (obj6.length() != 0) {
                        ty2Var.e = true;
                        break;
                    }
                }
                break;
            case 9:
                kg3 kg3Var = (kg3) obj;
                kg3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                kg3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((kj3Var = dk3Var.D0) != null && (sz9Var = kj3Var.e0) != null && sz9Var.M()) || dk3Var.v3 || dk3Var.L)) {
                    dk3Var.m2 = true;
                    if (!dk3Var.s3) {
                        dk3Var.j5(true, false, true, false);
                    }
                }
                kj3 kj3Var2 = dk3Var.D0;
                if (kj3Var2 != null) {
                    View currentView = kj3Var2.getCurrentView();
                    boolean z = TextUtils.isEmpty(kj3Var2.N0) ? true : !kj3Var2.h0;
                    kj3Var2.N0 = obj7;
                    kj3Var2.Q(currentView, kj3Var2.getCurrentPosition(), obj7, z);
                    break;
                }
                break;
            case 11:
                ((yx4) obj).e1(editTextBoldCursor.getText().toString());
                break;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                le5 le5Var = (le5) obj;
                le5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z2 = !isEmpty2;
                if (z2 != le5Var.N) {
                    le5Var.N = z2;
                    l99 l99Var5 = le5Var.d;
                    if (l99Var5 != null) {
                        l99Var5.setAdapter(!isEmpty2 ? le5Var.f : le5Var.e);
                        break;
                    }
                }
                break;
            case 13:
                ht5 ht5Var = (ht5) obj;
                if (editTextBoldCursor.length() != 0) {
                    ht5Var.y = true;
                    et5 et5Var = ht5Var.s;
                    if (!et5Var.h) {
                        et5Var.h = true;
                        et5Var.f();
                    }
                    ht5Var.s.E(editTextBoldCursor.getText().toString());
                    ht5Var.h.setFastScrollVisible(false);
                    ht5Var.h.setVerticalScrollBarEnabled(true);
                    ht5Var.r.e(true, true);
                    ht5Var.r.setStickerType(1);
                    ht5Var.r.d.setText(sc6.M0(2131747890, null));
                    ht5Var.r.e.setText(sc6.M0(2131745527, null));
                    break;
                } else {
                    ht5Var.a0();
                    break;
                }
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.k0(obj9);
                int length2 = obj9.length();
                l99 l99Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (l99Var6 != null) {
                        l99Var6.setAdapter(languageSelectActivity.c);
                        break;
                    }
                } else if (l99Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    break;
                }
                break;
            case 15:
                yd6 yd6Var = (yd6) obj;
                if (yd6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        yd6Var.v0 = true;
                        yd6Var.r.setShowSearchProgress(true);
                        doa doaVar = yd6Var.W;
                        if (doaVar != null) {
                            doaVar.setVisibility(8);
                        }
                        yd6Var.R.setVisibility(8);
                        yd6Var.P.setVisibility(8);
                        r99 adapter3 = yd6Var.S.getAdapter();
                        v42 v42Var2 = yd6Var.T;
                        if (adapter3 != v42Var2) {
                            yd6Var.S.setAdapter(v42Var2);
                        }
                        yd6Var.S.setVisibility(0);
                        yd6Var.w0 = yd6Var.T.b() == 0;
                    } else {
                        doa doaVar2 = yd6Var.W;
                        if (doaVar2 != null) {
                            doaVar2.setVisibility(0);
                        }
                        yd6Var.R.setVisibility(0);
                        yd6Var.P.setVisibility(0);
                        yd6Var.S.setAdapter(null);
                        yd6Var.S.setVisibility(8);
                    }
                    yd6Var.N0();
                    yd6Var.O0();
                    yd6Var.T.G(obj10);
                    break;
                }
                break;
            case 16:
                ((x17) ((qu0) obj).b).j(editTextBoldCursor.getText().toString());
                break;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(sc6.M0(2131747890, "NoResult"));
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
                rb8 rb8Var = (rb8) obj;
                rb8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                rb8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                break;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                break;
            case 20:
                xf9 xf9Var = (xf9) obj;
                xf9Var.K = editTextBoldCursor.getText().toString();
                le9 le9Var = xf9Var.L;
                gl.r(le9Var);
                gl.e3(le9Var, 350L);
                break;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                og9 og9Var = (og9) obj;
                if (obj12 == null) {
                    og9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = og9Var.f;
                    if (arrayList == null) {
                        og9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < og9Var.h.size(); i++) {
                        k7c k7cVar = (k7c) og9Var.h.get(i);
                        if (k7cVar.d.startsWith(lowerCase)) {
                            og9Var.f.add(0, k7cVar);
                        } else if (k7cVar.d.contains(lowerCase)) {
                            og9Var.f.add(k7cVar);
                        }
                    }
                    og9Var.c.f();
                }
                int length3 = obj12.length();
                l99 l99Var7 = og9Var.b;
                if (length3 != 0) {
                    if (l99Var7 != null) {
                        l99Var7.setAdapter(og9Var.c);
                        break;
                    }
                } else if (l99Var7 != null) {
                    og9Var.d.setVisibility(8);
                    og9Var.b.setAdapter(og9Var.a);
                    break;
                }
                break;
            case 22:
                ((gea) obj).f.I(editTextBoldCursor.getText().toString());
                break;
            case 23:
                mvb mvbVar = (mvb) obj;
                mvbVar.e = editTextBoldCursor.getText().toString();
                mvbVar.a.g3.O(true);
                mvbVar.a.y0(0);
                break;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                f2c f2cVar = ((k2c) obj).s0;
                if (!f2cVar.e0.equals(obj13)) {
                    f2cVar.N(f2cVar.e[0], f2cVar.getCurrentPosition(), obj13, false);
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

    private final void r(mi4 mi4Var) {
    }
}
