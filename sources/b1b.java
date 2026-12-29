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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class b1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ b1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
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
        byte b2 = 0;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.onBackPressed();
                break;
            case 1:
                v4bVar.f2();
                break;
            case 2:
                v4bVar.onBackPressed();
                break;
            case 3:
                v4bVar.X1();
                break;
            case 4:
                v4bVar.M1(v4bVar.z1());
                break;
            case 5:
                if (!v4bVar.e1()) {
                    v4bVar.w2();
                    break;
                } else {
                    v4bVar.y2();
                    break;
                }
            case 6:
                v4bVar.onBackPressed();
                break;
            case 7:
                v4bVar.R1();
                break;
            case 8:
                h4b h4bVar = v4bVar.M2;
                h4bVar.h.e();
                h4bVar.i.e();
                h4bVar.j.e();
                h4bVar.k.e();
                break;
            case 9:
                frf frfVar = v4bVar.i3;
                if (frfVar != null) {
                    v4bVar.dismiss();
                    nm.i3(new qwa((Object) frfVar, (byte) 4), 250L);
                    break;
                }
                break;
            case 10:
                v4bVar.f2();
                break;
            case 11:
                v4bVar.R1();
                break;
            case 12:
                if (v4bVar.A1() != null && v4bVar.A1().host_id != null) {
                    v4bVar.S1();
                    break;
                } else {
                    eu2.v(null, 2131749698, v4bVar.i(), R.raw.info, 36);
                    break;
                }
            case 13:
                v4bVar.Z2 = true;
                v4bVar.E2(false);
                break;
            case 14:
                v4bVar.Z2 = true;
                v4bVar.E2(false);
                break;
            case 15:
                v4bVar.k1();
                break;
            case 16:
                v4bVar.onBackPressed();
                break;
            case 17:
                v4bVar.onBackPressed();
                break;
            case 18:
                v4bVar.M1(v4bVar.z1());
                break;
            case 19:
                v4bVar.d2();
                break;
            case 20:
                v4bVar.onBackPressed();
                break;
            case 21:
                v4bVar.T1(true);
                break;
            case 22:
                v4bVar.dismiss();
                break;
            case 23:
                v4bVar.d2();
                break;
            case 24:
                if (view.getAlpha() >= 1.0f) {
                    w61 w61Var = v4bVar.e2;
                    w61Var.i(fj6.M0(2131749653, null), true, true);
                    w61Var.g(null, true);
                    w61Var.setOnClickListener(new o2b(v4bVar, (byte) 6));
                    v4bVar.Z1.i(3, fj6.M0(2131749645, null), fj6.M0(2131749646, null), null);
                    v4bVar.D2(3, true, null);
                    break;
                }
                break;
            case 25:
                if (!v4bVar.e2.U && v4bVar.g1()) {
                    a45 a45Var = v4bVar.h2;
                    if (a45Var == null || !a45Var.isShowing()) {
                        if (v38.p(v4bVar.A1()) && !mk7.w1(v4bVar.a).r4.D0.f) {
                            v4bVar.M1(v4bVar.z1());
                            break;
                        } else {
                            y35 y35Var = new y35();
                            y35Var.a = fj6.M0(2131749613, null);
                            y35Var.e = new q2b(v4bVar, r1, b2);
                            Context context = v4bVar.getContext();
                            int i = v4bVar.a;
                            a45 a45Var2 = new a45(context, i, false, ml0.a(i).b(), null, y35Var, v4bVar.K0);
                            a45[] a45VarArr = {a45Var2};
                            v4bVar.h2 = a45Var2;
                            a45Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (!v4bVar.e2.U) {
                    v4bVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 27:
                final TL_stars.TL_starGiftUnique A12 = v4bVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (v4bVar.A3 == null) {
                        v4bVar.A3 = Boolean.valueOf(!z5);
                    }
                    v4bVar.r2(A12, z5);
                    final int i2 = v4bVar.z3 + 1;
                    v4bVar.z3 = i2;
                    e8e e8eVar = new e8e();
                    e8eVar.peer = z5 ? mk7.w1(v4bVar.a).n1(t9f.h(v4bVar.a).e()) : null;
                    e8eVar.slug = A12.slug;
                    ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(e8eVar, new lc((byte) 0), new nbf() { // from class: j1b
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean d = mob.d(psb.b, (TLEnumObject) obj);
                            v4b v4bVar2 = v4b.this;
                            if (d) {
                                v4bVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != v4bVar2.z3) {
                                return;
                            }
                            v4bVar2.r2(A12, v4bVar2.A3.booleanValue());
                            v4bVar2.i().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 28:
                String u1 = v4bVar.u1();
                TL_stars.TL_starGiftUnique A13 = v4bVar.A1();
                h3b h3bVar = v4bVar.S1;
                h3bVar.getLocationInWindow(new int[2]);
                h16 I = h16.I(h3bVar, v4bVar.K0, view);
                boolean z6 = (v4bVar.A1() == null || !v4b.G1(v4bVar.a, gj3.n(v4bVar.A1().owner_id)) || !(v4bVar.D2 instanceof y6b) || v4bVar.C2 == null || v4bVar.t1() == null) ? false : true;
                voc vocVar = v4bVar.C2;
                I.l((vocVar == null || !vocVar.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, fj6.M0((vocVar == null || !vocVar.pinned_to_top) ? 2131749955 : 2131749750, null), new f1b(v4bVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, fj6.M0(2131749667, null), new f1b(v4bVar, (byte) 24), v4bVar.c1());
                I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 25), (v4bVar.A1() == null || !v4b.G1(v4bVar.a, gj3.n(v4bVar.A1().owner_id)) || v4bVar.A1().resell_amount == null || v38.B(v4bVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, fj6.M0(2131751685, null), new c1b(v4bVar, u1, (byte) 8), u1 != null);
                I.l(R.drawable.msg_share, fj6.M0(2131744982, null), new f1b(v4bVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, fj6.M0(2131749535, null), new f1b(v4bVar, (byte) 27), v4bVar.e1());
                if (v4bVar.j3 == null) {
                    HashMap hashMap = d38.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, fj6.M0(2131749535, null), new f1b(v4bVar, (byte) 28), z);
                        A1 = v4bVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = gj3.n(A1.owner_id);
                            j = 0;
                            long n2 = gj3.n(A1.host_id);
                            if ((n > 0 && v4b.G1(v4bVar.a, n)) || (n2 > 0 && v4b.G1(v4bVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, fj6.M0(2131749267, null), new f1b(v4bVar, (byte) 29), z2);
                                boolean z7 = v4bVar.g3 != null && v4bVar.B2 && v4bVar.C2 != null && v4b.F1(v4bVar.a, v4bVar.R1);
                                voc vocVar2 = v4bVar.C2;
                                I.l((vocVar2 != null || vocVar2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fj6.M0((vocVar2 != null || vocVar2.unsaved) ? 2131749846 : 2131750066, null), new f1b(v4bVar, (byte) 12), z7);
                                if (v4bVar.g3 == null) {
                                    if (v4bVar.t1() != null) {
                                        dc7 dc7Var = v4bVar.E2;
                                        if (dc7Var != null && (message = dc7Var.k) != null) {
                                            aec aecVar = message.action;
                                            if (aecVar instanceof ygc) {
                                                ygc ygcVar = (ygc) aecVar;
                                                if ((ygcVar.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = ygcVar.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = v4b.G1(v4bVar.a, gj3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !v38.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new p2b(v4bVar, b2), z3);
                                                            I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new f1b(v4bVar, (byte) 18), v4bVar.g3 == null || (v4bVar.j3 == null && (v4bVar.B2(A13) || v4bVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, fj6.M0(2131749386, null), new f1b(v4bVar, (byte) 19), (v4bVar.f1() || v38.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 20), !v4bVar.f1() && v38.p(A13));
                                                            I.l(R.drawable.msg_delete, fj6.M0(2131750312, null), new f1b(v4bVar, (byte) 21), !v4bVar.f1() && v38.p(A13));
                                                            I.l(R.drawable.msg_view_file, fj6.M0(2131749712, null), new f1b(v4bVar, (byte) 22), (v4bVar.C2 == null || v4bVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new f1b(v4bVar, (byte) 23), fj6.M0(2131750096, null), v4bVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r7[0] + v4bVar.v0, -nm.M(2.0f));
                                                            v4bVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        voc vocVar3 = v4bVar.C2;
                                        if (vocVar3 != null) {
                                            TL_stars.StarGift starGift2 = vocVar3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = v4b.G1(v4bVar.a, gj3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new p2b(v4bVar, b2), z3);
                                                    I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new f1b(v4bVar, (byte) 18), v4bVar.g3 == null || (v4bVar.j3 == null && (v4bVar.B2(A13) || v4bVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, fj6.M0(2131749386, null), new f1b(v4bVar, (byte) 19), (v4bVar.f1() || v38.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 20), !v4bVar.f1() && v38.p(A13));
                                                    I.l(R.drawable.msg_delete, fj6.M0(2131750312, null), new f1b(v4bVar, (byte) 21), !v4bVar.f1() && v38.p(A13));
                                                    I.l(R.drawable.msg_view_file, fj6.M0(2131749712, null), new f1b(v4bVar, (byte) 22), (v4bVar.C2 == null || v4bVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new f1b(v4bVar, (byte) 23), fj6.M0(2131750096, null), v4bVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r7[0] + v4bVar.v0, -nm.M(2.0f));
                                                    v4bVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = v4bVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new p2b(v4bVar, b2), z3);
                                I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new f1b(v4bVar, (byte) 18), v4bVar.g3 == null || (v4bVar.j3 == null && (v4bVar.B2(A13) || v4bVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, fj6.M0(2131749386, null), new f1b(v4bVar, (byte) 19), (v4bVar.f1() || v38.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 20), !v4bVar.f1() && v38.p(A13));
                                I.l(R.drawable.msg_delete, fj6.M0(2131750312, null), new f1b(v4bVar, (byte) 21), !v4bVar.f1() && v38.p(A13));
                                I.l(R.drawable.msg_view_file, fj6.M0(2131749712, null), new f1b(v4bVar, (byte) 22), (v4bVar.C2 == null || v4bVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new f1b(v4bVar, (byte) 23), fj6.M0(2131750096, null), v4bVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r7[0] + v4bVar.v0, -nm.M(2.0f));
                                v4bVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, fj6.M0(2131749267, null), new f1b(v4bVar, (byte) 29), z2);
                        if (v4bVar.g3 != null) {
                        }
                        voc vocVar22 = v4bVar.C2;
                        I.l((vocVar22 != null || vocVar22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fj6.M0((vocVar22 != null || vocVar22.unsaved) ? 2131749846 : 2131750066, null), new f1b(v4bVar, (byte) 12), z7);
                        if (v4bVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new p2b(v4bVar, b2), z3);
                        I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new f1b(v4bVar, (byte) 18), v4bVar.g3 == null || (v4bVar.j3 == null && (v4bVar.B2(A13) || v4bVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, fj6.M0(2131749386, null), new f1b(v4bVar, (byte) 19), (v4bVar.f1() || v38.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 20), !v4bVar.f1() && v38.p(A13));
                        I.l(R.drawable.msg_delete, fj6.M0(2131750312, null), new f1b(v4bVar, (byte) 21), !v4bVar.f1() && v38.p(A13));
                        I.l(R.drawable.msg_view_file, fj6.M0(2131749712, null), new f1b(v4bVar, (byte) 22), (v4bVar.C2 == null || v4bVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new f1b(v4bVar, (byte) 23), fj6.M0(2131750096, null), v4bVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r7[0] + v4bVar.v0, -nm.M(2.0f));
                        v4bVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, fj6.M0(2131749535, null), new f1b(v4bVar, (byte) 28), z);
                A1 = v4bVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, fj6.M0(2131749267, null), new f1b(v4bVar, (byte) 29), z2);
                if (v4bVar.g3 != null) {
                }
                voc vocVar222 = v4bVar.C2;
                I.l((vocVar222 != null || vocVar222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fj6.M0((vocVar222 != null || vocVar222.unsaved) ? 2131749846 : 2131750066, null), new f1b(v4bVar, (byte) 12), z7);
                if (v4bVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new p2b(v4bVar, b2), z3);
                I.l(R.drawable.menu_transfer, fj6.M0(2131749784, null), new f1b(v4bVar, (byte) 18), v4bVar.g3 == null || (v4bVar.j3 == null && (v4bVar.B2(A13) || v4bVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, fj6.M0(2131749386, null), new f1b(v4bVar, (byte) 19), (v4bVar.f1() || v38.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, fj6.M0(2131750142, null), new f1b(v4bVar, (byte) 20), !v4bVar.f1() && v38.p(A13));
                I.l(R.drawable.msg_delete, fj6.M0(2131750312, null), new f1b(v4bVar, (byte) 21), !v4bVar.f1() && v38.p(A13));
                I.l(R.drawable.msg_view_file, fj6.M0(2131749712, null), new f1b(v4bVar, (byte) 22), (v4bVar.C2 == null || v4bVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new f1b(v4bVar, (byte) 23), fj6.M0(2131750096, null), v4bVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r7[0] + v4bVar.v0, -nm.M(2.0f));
                v4bVar.x0(view, I, false);
                break;
            default:
                v4bVar.T1(true);
                break;
        }
    }
}
