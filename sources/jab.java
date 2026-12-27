// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ jab(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0239, code lost:
    
        if (r2 != null) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0205  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        TL_stars.TL_starGiftUnique A1;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        byte b = this.a;
        byte b2 = 29;
        byte b3 = 0;
        final geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.f2();
                break;
            case 1:
                gebVar.onBackPressed();
                break;
            case 2:
                gebVar.X1();
                break;
            case 3:
                gebVar.M1(gebVar.z1());
                break;
            case 4:
                if (!gebVar.e1()) {
                    gebVar.w2();
                    break;
                } else {
                    gebVar.y2();
                    break;
                }
            case 5:
                gebVar.onBackPressed();
                break;
            case 6:
                gebVar.R1();
                break;
            case 7:
                sdb sdbVar = gebVar.M2;
                sdbVar.h.e();
                sdbVar.i.e();
                sdbVar.j.e();
                sdbVar.k.e();
                break;
            case 8:
                ywe yweVar = gebVar.i3;
                if (yweVar != null) {
                    gebVar.dismiss();
                    an.i3(new yja(yweVar, (byte) 29), 250L);
                    break;
                }
                break;
            case 9:
                gebVar.f2();
                break;
            case 10:
                gebVar.R1();
                break;
            case 11:
                if (gebVar.A1() != null && gebVar.A1().host_id != null) {
                    gebVar.S1();
                    break;
                } else {
                    sw2.v(null, 2131749698, gebVar.j(), R.raw.info, 36);
                    break;
                }
            case 12:
                gebVar.Z2 = true;
                gebVar.E2(false);
                break;
            case 13:
                gebVar.Z2 = true;
                gebVar.E2(false);
                break;
            case 14:
                gebVar.k1();
                break;
            case 15:
                gebVar.onBackPressed();
                break;
            case 16:
                gebVar.onBackPressed();
                break;
            case 17:
                gebVar.M1(gebVar.z1());
                break;
            case 18:
                gebVar.d2();
                break;
            case 19:
                gebVar.onBackPressed();
                break;
            case 20:
                gebVar.dismiss();
                break;
            case 21:
                gebVar.T1(true);
                break;
            case 22:
                gebVar.d2();
                break;
            case 23:
                if (view.getAlpha() >= 1.0f) {
                    z71 z71Var = gebVar.e2;
                    z71Var.i(qo6.M0(2131749653, null), true, true);
                    z71Var.g(null, true);
                    z71Var.setOnClickListener(new xbb(gebVar, (byte) 8));
                    gebVar.Z1.i(3, qo6.M0(2131749645, null), qo6.M0(2131749646, null), null);
                    gebVar.D2(3, true, null);
                    break;
                }
                break;
            case 24:
                if (!gebVar.e2.U && gebVar.g1()) {
                    b85 b85Var = gebVar.h2;
                    if (b85Var == null || !b85Var.isShowing()) {
                        if (u98.p(gebVar.A1()) && !kq7.w1(gebVar.a).r4.D0.f) {
                            gebVar.M1(gebVar.z1());
                            break;
                        } else {
                            z75 z75Var = new z75();
                            z75Var.a = qo6.M0(2131749613, null);
                            z75Var.e = new zbb(gebVar, r1, b3);
                            Context context = gebVar.getContext();
                            int i = gebVar.a;
                            b85 b85Var2 = new b85(context, i, false, hm0.a(i).b(), null, z75Var, gebVar.K0);
                            b85[] b85VarArr = {b85Var2};
                            gebVar.h2 = b85Var2;
                            b85Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 25:
                if (!gebVar.e2.U) {
                    gebVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 26:
                final TL_stars.TL_starGiftUnique A12 = gebVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (gebVar.A3 == null) {
                        gebVar.A3 = Boolean.valueOf(!z5);
                    }
                    gebVar.r2(A12, z5);
                    final int i2 = gebVar.z3 + 1;
                    gebVar.z3 = i2;
                    jdd jddVar = new jdd();
                    jddVar.peer = z5 ? kq7.w1(gebVar.a).n1(mfe.h(gebVar.a).e()) : null;
                    jddVar.slug = A12.slug;
                    ConnectionsManager.getInstance(gebVar.a).sendRequestTyped(jddVar, new oc(b3), new jhe() { // from class: qab
                        @Override // jhe
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            geb gebVar2 = geb.this;
                            if (z6) {
                                gebVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != gebVar2.z3) {
                                return;
                            }
                            gebVar2.r2(A12, gebVar2.A3.booleanValue());
                            gebVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 27:
                String u1 = gebVar.u1();
                TL_stars.TL_starGiftUnique A13 = gebVar.A1();
                qcb qcbVar = gebVar.S1;
                qcbVar.getLocationInWindow(new int[2]);
                y66 I = y66.I(qcbVar, gebVar.K0, view);
                boolean z6 = (gebVar.A1() == null || !geb.G1(gebVar.a, dm3.n(gebVar.A1().owner_id)) || !(gebVar.D2 instanceof jgb) || gebVar.C2 == null || gebVar.t1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = gebVar.C2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, qo6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131749955 : 2131749750, null), new mab(gebVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, qo6.M0(2131749667, null), new mab(gebVar, (byte) 24), gebVar.c1());
                I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 25), (gebVar.A1() == null || !geb.G1(gebVar.a, dm3.n(gebVar.A1().owner_id)) || gebVar.A1().resell_amount == null || u98.B(gebVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, qo6.M0(2131751685, null), new fbb(gebVar, u1, (byte) 5), u1 != null);
                I.l(R.drawable.msg_share, qo6.M0(2131745015, null), new mab(gebVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, qo6.M0(2131749535, null), new mab(gebVar, (byte) 27), gebVar.e1());
                if (gebVar.j3 == null) {
                    HashMap hashMap = b98.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, qo6.M0(2131749535, null), new mab(gebVar, (byte) 28), z);
                        A1 = gebVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = dm3.n(A1.owner_id);
                            j = 0;
                            long n2 = dm3.n(A1.host_id);
                            if ((n > 0 && geb.G1(gebVar.a, n)) || (n2 > 0 && geb.G1(gebVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, qo6.M0(2131749267, null), new mab(gebVar, b2), z2);
                                boolean z7 = gebVar.g3 != null && gebVar.B2 && gebVar.C2 != null && geb.F1(gebVar.a, gebVar.R1);
                                TL_stars.SavedStarGift savedStarGift2 = gebVar.C2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, qo6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749846 : 2131750066, null), new mab(gebVar, (byte) 12), z7);
                                if (gebVar.g3 == null) {
                                    if (gebVar.t1() != null) {
                                        vh7 vh7Var = gebVar.E2;
                                        if (vh7Var != null && (message = vh7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = geb.G1(gebVar.a, dm3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !u98.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new ybb(gebVar, b3), z3);
                                                            I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new mab(gebVar, (byte) 18), gebVar.g3 == null || (gebVar.j3 == null && (gebVar.B2(A13) || gebVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, qo6.M0(2131749386, null), new mab(gebVar, (byte) 19), (gebVar.f1() || u98.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 20), !gebVar.f1() && u98.p(A13));
                                                            I.l(R.drawable.msg_delete, qo6.M0(2131750312, null), new mab(gebVar, (byte) 21), !gebVar.f1() && u98.p(A13));
                                                            I.l(R.drawable.msg_view_file, qo6.M0(2131749712, null), new mab(gebVar, (byte) 22), (gebVar.C2 == null || gebVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new mab(gebVar, (byte) 23), qo6.M0(2131750096, null), gebVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r8[0] + gebVar.v0, -an.M(2.0f));
                                                            gebVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = gebVar.C2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = geb.G1(gebVar.a, dm3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new ybb(gebVar, b3), z3);
                                                    I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new mab(gebVar, (byte) 18), gebVar.g3 == null || (gebVar.j3 == null && (gebVar.B2(A13) || gebVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, qo6.M0(2131749386, null), new mab(gebVar, (byte) 19), (gebVar.f1() || u98.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 20), !gebVar.f1() && u98.p(A13));
                                                    I.l(R.drawable.msg_delete, qo6.M0(2131750312, null), new mab(gebVar, (byte) 21), !gebVar.f1() && u98.p(A13));
                                                    I.l(R.drawable.msg_view_file, qo6.M0(2131749712, null), new mab(gebVar, (byte) 22), (gebVar.C2 == null || gebVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new mab(gebVar, (byte) 23), qo6.M0(2131750096, null), gebVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r8[0] + gebVar.v0, -an.M(2.0f));
                                                    gebVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = gebVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new ybb(gebVar, b3), z3);
                                I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new mab(gebVar, (byte) 18), gebVar.g3 == null || (gebVar.j3 == null && (gebVar.B2(A13) || gebVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, qo6.M0(2131749386, null), new mab(gebVar, (byte) 19), (gebVar.f1() || u98.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 20), !gebVar.f1() && u98.p(A13));
                                I.l(R.drawable.msg_delete, qo6.M0(2131750312, null), new mab(gebVar, (byte) 21), !gebVar.f1() && u98.p(A13));
                                I.l(R.drawable.msg_view_file, qo6.M0(2131749712, null), new mab(gebVar, (byte) 22), (gebVar.C2 == null || gebVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new mab(gebVar, (byte) 23), qo6.M0(2131750096, null), gebVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + gebVar.v0, -an.M(2.0f));
                                gebVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, qo6.M0(2131749267, null), new mab(gebVar, b2), z2);
                        if (gebVar.g3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = gebVar.C2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, qo6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749846 : 2131750066, null), new mab(gebVar, (byte) 12), z7);
                        if (gebVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new ybb(gebVar, b3), z3);
                        I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new mab(gebVar, (byte) 18), gebVar.g3 == null || (gebVar.j3 == null && (gebVar.B2(A13) || gebVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, qo6.M0(2131749386, null), new mab(gebVar, (byte) 19), (gebVar.f1() || u98.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 20), !gebVar.f1() && u98.p(A13));
                        I.l(R.drawable.msg_delete, qo6.M0(2131750312, null), new mab(gebVar, (byte) 21), !gebVar.f1() && u98.p(A13));
                        I.l(R.drawable.msg_view_file, qo6.M0(2131749712, null), new mab(gebVar, (byte) 22), (gebVar.C2 == null || gebVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new mab(gebVar, (byte) 23), qo6.M0(2131750096, null), gebVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + gebVar.v0, -an.M(2.0f));
                        gebVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, qo6.M0(2131749535, null), new mab(gebVar, (byte) 28), z);
                A1 = gebVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, qo6.M0(2131749267, null), new mab(gebVar, b2), z2);
                if (gebVar.g3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = gebVar.C2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, qo6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749846 : 2131750066, null), new mab(gebVar, (byte) 12), z7);
                if (gebVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new ybb(gebVar, b3), z3);
                I.l(R.drawable.menu_transfer, qo6.M0(2131749784, null), new mab(gebVar, (byte) 18), gebVar.g3 == null || (gebVar.j3 == null && (gebVar.B2(A13) || gebVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, qo6.M0(2131749386, null), new mab(gebVar, (byte) 19), (gebVar.f1() || u98.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, qo6.M0(2131750142, null), new mab(gebVar, (byte) 20), !gebVar.f1() && u98.p(A13));
                I.l(R.drawable.msg_delete, qo6.M0(2131750312, null), new mab(gebVar, (byte) 21), !gebVar.f1() && u98.p(A13));
                I.l(R.drawable.msg_view_file, qo6.M0(2131749712, null), new mab(gebVar, (byte) 22), (gebVar.C2 == null || gebVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new mab(gebVar, (byte) 23), qo6.M0(2131750096, null), gebVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + gebVar.v0, -an.M(2.0f));
                gebVar.x0(view, I, false);
                break;
            case 28:
                gebVar.T1(true);
                break;
            default:
                if (!gebVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (gebVar.g3 != null || !gebVar.B2(gebVar.A1())) {
                            gebVar.a2();
                            break;
                        } else {
                            gebVar.f2();
                            break;
                        }
                    } else {
                        gebVar.h1();
                        break;
                    }
                }
                break;
        }
    }
}
