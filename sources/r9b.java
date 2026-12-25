// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_displayStarGift;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class r9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ r9b(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0237, code lost:
    
        if (r2 != null) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0203  */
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
        byte b2 = 0;
        byte b3 = 1;
        final ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.f2();
                break;
            case 1:
                ndbVar.onBackPressed();
                break;
            case 2:
                ndbVar.X1();
                break;
            case 3:
                ndbVar.M1(ndbVar.z1());
                break;
            case 4:
                if (!ndbVar.e1()) {
                    ndbVar.w2();
                    break;
                } else {
                    ndbVar.y2();
                    break;
                }
            case 5:
                ndbVar.onBackPressed();
                break;
            case 6:
                ndbVar.R1();
                break;
            case 7:
                zcb zcbVar = ndbVar.M2;
                zcbVar.h.e();
                zcbVar.i.e();
                zcbVar.j.e();
                zcbVar.k.e();
                break;
            case 8:
                hcd hcdVar = ndbVar.i3;
                if (hcdVar != null) {
                    ndbVar.dismiss();
                    cn.h3(new gab(hcdVar, b3), 250L);
                    break;
                }
                break;
            case 9:
                ndbVar.f2();
                break;
            case 10:
                ndbVar.R1();
                break;
            case 11:
                if (ndbVar.A1() != null && ndbVar.A1().host_id != null) {
                    ndbVar.S1();
                    break;
                } else {
                    yw2.v(null, 2131749698, ndbVar.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 12:
                ndbVar.Z2 = true;
                ndbVar.E2(false);
                break;
            case 13:
                ndbVar.Z2 = true;
                ndbVar.E2(false);
                break;
            case 14:
                ndbVar.k1();
                break;
            case 15:
                ndbVar.onBackPressed();
                break;
            case 16:
                ndbVar.onBackPressed();
                break;
            case 17:
                ndbVar.M1(ndbVar.z1());
                break;
            case 18:
                ndbVar.d2();
                break;
            case 19:
                ndbVar.onBackPressed();
                break;
            case 20:
                ndbVar.dismiss();
                break;
            case 21:
                ndbVar.T1(true);
                break;
            case 22:
                ndbVar.d2();
                break;
            case 23:
                if (view.getAlpha() >= 1.0f) {
                    d81 d81Var = ndbVar.e2;
                    d81Var.i(uo6.M0(2131749653, null), true, true);
                    d81Var.g(null, true);
                    d81Var.setOnClickListener(new gbb(ndbVar, (byte) 8));
                    ndbVar.Z1.i(3, uo6.M0(2131749645, null), uo6.M0(2131749646, null), null);
                    ndbVar.D2(3, true, null);
                    break;
                }
                break;
            case 24:
                if (!ndbVar.e2.U && ndbVar.g1()) {
                    e85 e85Var = ndbVar.h2;
                    if (e85Var == null || !e85Var.isShowing()) {
                        if (b98.p(ndbVar.A1()) && !cq7.w1(ndbVar.a).r4.B0.f) {
                            ndbVar.M1(ndbVar.z1());
                            break;
                        } else {
                            c85 c85Var = new c85();
                            c85Var.a = uo6.M0(2131749613, null);
                            c85Var.e = new ibb(ndbVar, r1, b2);
                            Context context = ndbVar.getContext();
                            int i = ndbVar.a;
                            e85 e85Var2 = new e85(context, i, false, km0.a(i).b(), null, c85Var, ndbVar.K0);
                            e85[] e85VarArr = {e85Var2};
                            ndbVar.h2 = e85Var2;
                            e85Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 25:
                if (!ndbVar.e2.U) {
                    ndbVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 26:
                final TL_stars.TL_starGiftUnique A12 = ndbVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (ndbVar.A3 == null) {
                        ndbVar.A3 = Boolean.valueOf(!z5);
                    }
                    ndbVar.r2(A12, z5);
                    final int i2 = ndbVar.z3 + 1;
                    ndbVar.z3 = i2;
                    TLMethod_payments_displayStarGift tLMethod_payments_displayStarGift = new TLMethod_payments_displayStarGift();
                    tLMethod_payments_displayStarGift.peer = z5 ? cq7.w1(ndbVar.a).n1(yuc.h(ndbVar.a).e()) : null;
                    tLMethod_payments_displayStarGift.slug = A12.slug;
                    ConnectionsManager.getInstance(ndbVar.a).sendRequestTyped(tLMethod_payments_displayStarGift, new oc((byte) 0), new vwc() { // from class: y9b
                        @Override // vwc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            ndb ndbVar2 = ndb.this;
                            if (z6) {
                                ndbVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != ndbVar2.z3) {
                                return;
                            }
                            ndbVar2.r2(A12, ndbVar2.A3.booleanValue());
                            ndbVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 27:
                String u1 = ndbVar.u1();
                TL_stars.TL_starGiftUnique A13 = ndbVar.A1();
                zbb zbbVar = ndbVar.S1;
                zbbVar.getLocationInWindow(new int[2]);
                d76 I = d76.I(zbbVar, ndbVar.K0, view);
                boolean z6 = (ndbVar.A1() == null || !ndb.G1(ndbVar.a, im3.n(ndbVar.A1().owner_id)) || !(ndbVar.D2 instanceof qfb) || ndbVar.C2 == null || ndbVar.t1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = ndbVar.C2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, uo6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131749955 : 2131749750, null), new u9b(ndbVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, uo6.M0(2131749667, null), new u9b(ndbVar, (byte) 24), ndbVar.c1());
                I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 25), (ndbVar.A1() == null || !ndb.G1(ndbVar.a, im3.n(ndbVar.A1().owner_id)) || ndbVar.A1().resell_amount == null || b98.B(ndbVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, uo6.M0(2131751685, null), new pab(ndbVar, u1, (byte) 5), u1 != null);
                I.l(R.drawable.msg_share, uo6.M0(2131745015, null), new u9b(ndbVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, uo6.M0(2131749535, null), new u9b(ndbVar, (byte) 27), ndbVar.e1());
                if (ndbVar.j3 == null) {
                    HashMap hashMap = j88.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, uo6.M0(2131749535, null), new u9b(ndbVar, (byte) 28), z);
                        A1 = ndbVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = im3.n(A1.owner_id);
                            j = 0;
                            long n2 = im3.n(A1.host_id);
                            if ((n > 0 && ndb.G1(ndbVar.a, n)) || (n2 > 0 && ndb.G1(ndbVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, uo6.M0(2131749267, null), new u9b(ndbVar, (byte) 29), z2);
                                boolean z7 = ndbVar.g3 != null && ndbVar.B2 && ndbVar.C2 != null && ndb.F1(ndbVar.a, ndbVar.R1);
                                TL_stars.SavedStarGift savedStarGift2 = ndbVar.C2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, uo6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749846 : 2131750066, null), new u9b(ndbVar, (byte) 13), z7);
                                if (ndbVar.g3 == null) {
                                    if (ndbVar.t1() != null) {
                                        qh7 qh7Var = ndbVar.E2;
                                        if (qh7Var != null && (message = qh7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = ndb.G1(ndbVar.a, im3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !b98.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new hbb(ndbVar, b2), z3);
                                                            I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new u9b(ndbVar, (byte) 18), ndbVar.g3 == null || (ndbVar.j3 == null && (ndbVar.B2(A13) || ndbVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, uo6.M0(2131749386, null), new u9b(ndbVar, (byte) 19), (ndbVar.f1() || b98.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 20), !ndbVar.f1() && b98.p(A13));
                                                            I.l(R.drawable.msg_delete, uo6.M0(2131750312, null), new u9b(ndbVar, (byte) 21), !ndbVar.f1() && b98.p(A13));
                                                            I.l(R.drawable.msg_view_file, uo6.M0(2131749712, null), new u9b(ndbVar, (byte) 22), (ndbVar.C2 == null || ndbVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new u9b(ndbVar, (byte) 23), uo6.M0(2131750096, null), ndbVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r7[0] + ndbVar.v0, -cn.M(2.0f));
                                                            ndbVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = ndbVar.C2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = ndb.G1(ndbVar.a, im3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new hbb(ndbVar, b2), z3);
                                                    I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new u9b(ndbVar, (byte) 18), ndbVar.g3 == null || (ndbVar.j3 == null && (ndbVar.B2(A13) || ndbVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, uo6.M0(2131749386, null), new u9b(ndbVar, (byte) 19), (ndbVar.f1() || b98.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 20), !ndbVar.f1() && b98.p(A13));
                                                    I.l(R.drawable.msg_delete, uo6.M0(2131750312, null), new u9b(ndbVar, (byte) 21), !ndbVar.f1() && b98.p(A13));
                                                    I.l(R.drawable.msg_view_file, uo6.M0(2131749712, null), new u9b(ndbVar, (byte) 22), (ndbVar.C2 == null || ndbVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new u9b(ndbVar, (byte) 23), uo6.M0(2131750096, null), ndbVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r7[0] + ndbVar.v0, -cn.M(2.0f));
                                                    ndbVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = ndbVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new hbb(ndbVar, b2), z3);
                                I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new u9b(ndbVar, (byte) 18), ndbVar.g3 == null || (ndbVar.j3 == null && (ndbVar.B2(A13) || ndbVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, uo6.M0(2131749386, null), new u9b(ndbVar, (byte) 19), (ndbVar.f1() || b98.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 20), !ndbVar.f1() && b98.p(A13));
                                I.l(R.drawable.msg_delete, uo6.M0(2131750312, null), new u9b(ndbVar, (byte) 21), !ndbVar.f1() && b98.p(A13));
                                I.l(R.drawable.msg_view_file, uo6.M0(2131749712, null), new u9b(ndbVar, (byte) 22), (ndbVar.C2 == null || ndbVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new u9b(ndbVar, (byte) 23), uo6.M0(2131750096, null), ndbVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r7[0] + ndbVar.v0, -cn.M(2.0f));
                                ndbVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, uo6.M0(2131749267, null), new u9b(ndbVar, (byte) 29), z2);
                        if (ndbVar.g3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = ndbVar.C2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, uo6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749846 : 2131750066, null), new u9b(ndbVar, (byte) 13), z7);
                        if (ndbVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new hbb(ndbVar, b2), z3);
                        I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new u9b(ndbVar, (byte) 18), ndbVar.g3 == null || (ndbVar.j3 == null && (ndbVar.B2(A13) || ndbVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, uo6.M0(2131749386, null), new u9b(ndbVar, (byte) 19), (ndbVar.f1() || b98.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 20), !ndbVar.f1() && b98.p(A13));
                        I.l(R.drawable.msg_delete, uo6.M0(2131750312, null), new u9b(ndbVar, (byte) 21), !ndbVar.f1() && b98.p(A13));
                        I.l(R.drawable.msg_view_file, uo6.M0(2131749712, null), new u9b(ndbVar, (byte) 22), (ndbVar.C2 == null || ndbVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new u9b(ndbVar, (byte) 23), uo6.M0(2131750096, null), ndbVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r7[0] + ndbVar.v0, -cn.M(2.0f));
                        ndbVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, uo6.M0(2131749535, null), new u9b(ndbVar, (byte) 28), z);
                A1 = ndbVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, uo6.M0(2131749267, null), new u9b(ndbVar, (byte) 29), z2);
                if (ndbVar.g3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = ndbVar.C2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, uo6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749846 : 2131750066, null), new u9b(ndbVar, (byte) 13), z7);
                if (ndbVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new hbb(ndbVar, b2), z3);
                I.l(R.drawable.menu_transfer, uo6.M0(2131749784, null), new u9b(ndbVar, (byte) 18), ndbVar.g3 == null || (ndbVar.j3 == null && (ndbVar.B2(A13) || ndbVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, uo6.M0(2131749386, null), new u9b(ndbVar, (byte) 19), (ndbVar.f1() || b98.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, uo6.M0(2131750142, null), new u9b(ndbVar, (byte) 20), !ndbVar.f1() && b98.p(A13));
                I.l(R.drawable.msg_delete, uo6.M0(2131750312, null), new u9b(ndbVar, (byte) 21), !ndbVar.f1() && b98.p(A13));
                I.l(R.drawable.msg_view_file, uo6.M0(2131749712, null), new u9b(ndbVar, (byte) 22), (ndbVar.C2 == null || ndbVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new u9b(ndbVar, (byte) 23), uo6.M0(2131750096, null), ndbVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r7[0] + ndbVar.v0, -cn.M(2.0f));
                ndbVar.x0(view, I, false);
                break;
            case 28:
                ndbVar.T1(true);
                break;
            default:
                if (!ndbVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (ndbVar.g3 != null || !ndbVar.B2(ndbVar.A1())) {
                            ndbVar.a2();
                            break;
                        } else {
                            ndbVar.f2();
                            break;
                        }
                    } else {
                        ndbVar.h1();
                        break;
                    }
                }
                break;
        }
    }
}
