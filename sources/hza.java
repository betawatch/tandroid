// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class hza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ hza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x020d, code lost:
    
        if (r2 != null) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021f  */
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
        byte b2 = 2;
        byte b3 = 0;
        final c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.onBackPressed();
                break;
            case 1:
                c3bVar.f2();
                break;
            case 2:
                c3bVar.onBackPressed();
                break;
            case 3:
                c3bVar.X1();
                break;
            case 4:
                c3bVar.M1(c3bVar.z1());
                break;
            case 5:
                if (!c3bVar.e1()) {
                    c3bVar.w2();
                    break;
                } else {
                    c3bVar.y2();
                    break;
                }
            case 6:
                c3bVar.onBackPressed();
                break;
            case 7:
                c3bVar.R1();
                break;
            case 8:
                o2b o2bVar = c3bVar.M2;
                o2bVar.h.e();
                o2bVar.i.e();
                o2bVar.j.e();
                o2bVar.k.e();
                break;
            case 9:
                lnf lnfVar = c3bVar.i3;
                if (lnfVar != null) {
                    c3bVar.dismiss();
                    nm.i3(new zya(lnfVar, b2), 250L);
                    break;
                }
                break;
            case 10:
                c3bVar.f2();
                break;
            case 11:
                c3bVar.R1();
                break;
            case 12:
                if (c3bVar.A1() != null && c3bVar.A1().host_id != null) {
                    c3bVar.S1();
                    break;
                } else {
                    du2.v(null, 2131749698, c3bVar.i(), R.raw.info, 36);
                    break;
                }
            case 13:
                c3bVar.Z2 = true;
                c3bVar.E2(false);
                break;
            case 14:
                c3bVar.Z2 = true;
                c3bVar.E2(false);
                break;
            case 15:
                c3bVar.k1();
                break;
            case 16:
                c3bVar.onBackPressed();
                break;
            case 17:
                c3bVar.onBackPressed();
                break;
            case 18:
                c3bVar.M1(c3bVar.z1());
                break;
            case 19:
                c3bVar.d2();
                break;
            case 20:
                c3bVar.onBackPressed();
                break;
            case 21:
                c3bVar.T1(true);
                break;
            case 22:
                c3bVar.dismiss();
                break;
            case 23:
                c3bVar.d2();
                break;
            case 24:
                if (view.getAlpha() >= 1.0f) {
                    v61 v61Var = c3bVar.e2;
                    v61Var.i(ki6.M0(2131749653, null), true, true);
                    v61Var.g(null, true);
                    v61Var.setOnClickListener(new v0b(c3bVar, (byte) 6));
                    c3bVar.Z1.i(3, ki6.M0(2131749645, null), ki6.M0(2131749646, null), null);
                    c3bVar.D2(3, true, null);
                    break;
                }
                break;
            case 25:
                if (!c3bVar.e2.U && c3bVar.g1()) {
                    z35 z35Var = c3bVar.h2;
                    if (z35Var == null || !z35Var.isShowing()) {
                        if (d28.p(c3bVar.A1()) && !gj7.w1(c3bVar.a).r4.C0.f) {
                            c3bVar.M1(c3bVar.z1());
                            break;
                        } else {
                            x35 x35Var = new x35();
                            x35Var.a = ki6.M0(2131749613, null);
                            x35Var.e = new x0b(c3bVar, r1, b3);
                            Context context = c3bVar.getContext();
                            int i = c3bVar.a;
                            z35 z35Var2 = new z35(context, i, false, ml0.a(i).b(), null, x35Var, c3bVar.K0);
                            z35[] z35VarArr = {z35Var2};
                            c3bVar.h2 = z35Var2;
                            z35Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (!c3bVar.e2.U) {
                    c3bVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 27:
                final TL_stars.TL_starGiftUnique A12 = c3bVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (c3bVar.A3 == null) {
                        c3bVar.A3 = Boolean.valueOf(!z5);
                    }
                    c3bVar.r2(A12, z5);
                    final int i2 = c3bVar.z3 + 1;
                    c3bVar.z3 = i2;
                    h5e h5eVar = new h5e();
                    h5eVar.peer = z5 ? gj7.w1(c3bVar.a).n1(b6f.h(c3bVar.a).e()) : null;
                    h5eVar.slug = A12.slug;
                    ConnectionsManager.getInstance(c3bVar.a).sendRequestTyped(h5eVar, new lc((byte) 0), new w7f() { // from class: pza
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean d = emb.d(hqb.b, (TLEnumObject) obj);
                            c3b c3bVar2 = c3b.this;
                            if (d) {
                                c3bVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != c3bVar2.z3) {
                                return;
                            }
                            c3bVar2.r2(A12, c3bVar2.A3.booleanValue());
                            c3bVar2.i().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 28:
                String u1 = c3bVar.u1();
                TL_stars.TL_starGiftUnique A13 = c3bVar.A1();
                o1b o1bVar = c3bVar.S1;
                o1bVar.getLocationInWindow(new int[2]);
                g16 I = g16.I(o1bVar, c3bVar.K0, view);
                boolean z6 = (c3bVar.A1() == null || !c3b.G1(c3bVar.a, fj3.n(c3bVar.A1().owner_id)) || !(c3bVar.D2 instanceof f5b) || c3bVar.C2 == null || c3bVar.t1() == null) ? false : true;
                dmc dmcVar = c3bVar.C2;
                I.l((dmcVar == null || !dmcVar.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, ki6.M0((dmcVar == null || !dmcVar.pinned_to_top) ? 2131749955 : 2131749750, null), new lza(c3bVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, ki6.M0(2131749667, null), new lza(c3bVar, (byte) 24), c3bVar.c1());
                I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 25), (c3bVar.A1() == null || !c3b.G1(c3bVar.a, fj3.n(c3bVar.A1().owner_id)) || c3bVar.A1().resell_amount == null || d28.B(c3bVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, ki6.M0(2131751685, null), new iza(c3bVar, u1, (byte) 8), u1 != null);
                I.l(R.drawable.msg_share, ki6.M0(2131745015, null), new lza(c3bVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749535, null), new lza(c3bVar, (byte) 27), c3bVar.e1());
                if (c3bVar.j3 == null) {
                    HashMap hashMap = l18.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749535, null), new lza(c3bVar, (byte) 28), z);
                        A1 = c3bVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = fj3.n(A1.owner_id);
                            j = 0;
                            long n2 = fj3.n(A1.host_id);
                            if ((n > 0 && c3b.G1(c3bVar.a, n)) || (n2 > 0 && c3b.G1(c3bVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, ki6.M0(2131749267, null), new lza(c3bVar, (byte) 29), z2);
                                boolean z7 = c3bVar.g3 != null && c3bVar.B2 && c3bVar.C2 != null && c3b.F1(c3bVar.a, c3bVar.R1);
                                dmc dmcVar2 = c3bVar.C2;
                                I.l((dmcVar2 != null || dmcVar2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((dmcVar2 != null || dmcVar2.unsaved) ? 2131749846 : 2131750066, null), new lza(c3bVar, (byte) 12), z7);
                                if (c3bVar.g3 == null) {
                                    if (c3bVar.t1() != null) {
                                        xa7 xa7Var = c3bVar.E2;
                                        if (xa7Var != null && (message = xa7Var.k) != null) {
                                            ibc ibcVar = message.action;
                                            if (ibcVar instanceof gec) {
                                                gec gecVar = (gec) ibcVar;
                                                if ((gecVar.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = gecVar.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = c3b.G1(c3bVar.a, fj3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !d28.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new w0b(c3bVar, b3), z3);
                                                            I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new lza(c3bVar, (byte) 18), c3bVar.g3 == null || (c3bVar.j3 == null && (c3bVar.B2(A13) || c3bVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, ki6.M0(2131749386, null), new lza(c3bVar, (byte) 19), (c3bVar.f1() || d28.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 20), !c3bVar.f1() && d28.p(A13));
                                                            I.l(R.drawable.msg_delete, ki6.M0(2131750312, null), new lza(c3bVar, (byte) 21), !c3bVar.f1() && d28.p(A13));
                                                            I.l(R.drawable.msg_view_file, ki6.M0(2131749712, null), new lza(c3bVar, (byte) 22), (c3bVar.C2 == null || c3bVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new lza(c3bVar, (byte) 23), ki6.M0(2131750096, null), c3bVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r3[0] + c3bVar.v0, -nm.M(2.0f));
                                                            c3bVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        dmc dmcVar3 = c3bVar.C2;
                                        if (dmcVar3 != null) {
                                            TL_stars.StarGift starGift2 = dmcVar3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = c3b.G1(c3bVar.a, fj3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new w0b(c3bVar, b3), z3);
                                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new lza(c3bVar, (byte) 18), c3bVar.g3 == null || (c3bVar.j3 == null && (c3bVar.B2(A13) || c3bVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, ki6.M0(2131749386, null), new lza(c3bVar, (byte) 19), (c3bVar.f1() || d28.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 20), !c3bVar.f1() && d28.p(A13));
                                                    I.l(R.drawable.msg_delete, ki6.M0(2131750312, null), new lza(c3bVar, (byte) 21), !c3bVar.f1() && d28.p(A13));
                                                    I.l(R.drawable.msg_view_file, ki6.M0(2131749712, null), new lza(c3bVar, (byte) 22), (c3bVar.C2 == null || c3bVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new lza(c3bVar, (byte) 23), ki6.M0(2131750096, null), c3bVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r3[0] + c3bVar.v0, -nm.M(2.0f));
                                                    c3bVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = c3bVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new w0b(c3bVar, b3), z3);
                                I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new lza(c3bVar, (byte) 18), c3bVar.g3 == null || (c3bVar.j3 == null && (c3bVar.B2(A13) || c3bVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, ki6.M0(2131749386, null), new lza(c3bVar, (byte) 19), (c3bVar.f1() || d28.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 20), !c3bVar.f1() && d28.p(A13));
                                I.l(R.drawable.msg_delete, ki6.M0(2131750312, null), new lza(c3bVar, (byte) 21), !c3bVar.f1() && d28.p(A13));
                                I.l(R.drawable.msg_view_file, ki6.M0(2131749712, null), new lza(c3bVar, (byte) 22), (c3bVar.C2 == null || c3bVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new lza(c3bVar, (byte) 23), ki6.M0(2131750096, null), c3bVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + c3bVar.v0, -nm.M(2.0f));
                                c3bVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, ki6.M0(2131749267, null), new lza(c3bVar, (byte) 29), z2);
                        if (c3bVar.g3 != null) {
                        }
                        dmc dmcVar22 = c3bVar.C2;
                        I.l((dmcVar22 != null || dmcVar22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((dmcVar22 != null || dmcVar22.unsaved) ? 2131749846 : 2131750066, null), new lza(c3bVar, (byte) 12), z7);
                        if (c3bVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new w0b(c3bVar, b3), z3);
                        I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new lza(c3bVar, (byte) 18), c3bVar.g3 == null || (c3bVar.j3 == null && (c3bVar.B2(A13) || c3bVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, ki6.M0(2131749386, null), new lza(c3bVar, (byte) 19), (c3bVar.f1() || d28.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 20), !c3bVar.f1() && d28.p(A13));
                        I.l(R.drawable.msg_delete, ki6.M0(2131750312, null), new lza(c3bVar, (byte) 21), !c3bVar.f1() && d28.p(A13));
                        I.l(R.drawable.msg_view_file, ki6.M0(2131749712, null), new lza(c3bVar, (byte) 22), (c3bVar.C2 == null || c3bVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new lza(c3bVar, (byte) 23), ki6.M0(2131750096, null), c3bVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + c3bVar.v0, -nm.M(2.0f));
                        c3bVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749535, null), new lza(c3bVar, (byte) 28), z);
                A1 = c3bVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, ki6.M0(2131749267, null), new lza(c3bVar, (byte) 29), z2);
                if (c3bVar.g3 != null) {
                }
                dmc dmcVar222 = c3bVar.C2;
                I.l((dmcVar222 != null || dmcVar222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((dmcVar222 != null || dmcVar222.unsaved) ? 2131749846 : 2131750066, null), new lza(c3bVar, (byte) 12), z7);
                if (c3bVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new w0b(c3bVar, b3), z3);
                I.l(R.drawable.menu_transfer, ki6.M0(2131749784, null), new lza(c3bVar, (byte) 18), c3bVar.g3 == null || (c3bVar.j3 == null && (c3bVar.B2(A13) || c3bVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, ki6.M0(2131749386, null), new lza(c3bVar, (byte) 19), (c3bVar.f1() || d28.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, ki6.M0(2131750142, null), new lza(c3bVar, (byte) 20), !c3bVar.f1() && d28.p(A13));
                I.l(R.drawable.msg_delete, ki6.M0(2131750312, null), new lza(c3bVar, (byte) 21), !c3bVar.f1() && d28.p(A13));
                I.l(R.drawable.msg_view_file, ki6.M0(2131749712, null), new lza(c3bVar, (byte) 22), (c3bVar.C2 == null || c3bVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new lza(c3bVar, (byte) 23), ki6.M0(2131750096, null), c3bVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + c3bVar.v0, -nm.M(2.0f));
                c3bVar.x0(view, I, false);
                break;
            default:
                c3bVar.T1(true);
                break;
        }
    }
}
