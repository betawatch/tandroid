// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ k9b(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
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
        final hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.f2();
                break;
            case 1:
                hdbVar.onBackPressed();
                break;
            case 2:
                hdbVar.X1();
                break;
            case 3:
                hdbVar.M1(hdbVar.z1());
                break;
            case 4:
                if (!hdbVar.e1()) {
                    hdbVar.w2();
                    break;
                } else {
                    hdbVar.y2();
                    break;
                }
            case 5:
                hdbVar.onBackPressed();
                break;
            case 6:
                hdbVar.R1();
                break;
            case 7:
                tcb tcbVar = hdbVar.M2;
                tcbVar.h.e();
                tcbVar.i.e();
                tcbVar.j.e();
                tcbVar.k.e();
                break;
            case 8:
                kve kveVar = hdbVar.i3;
                if (kveVar != null) {
                    hdbVar.dismiss();
                    an.i3(new xia(kveVar, (byte) 29), 250L);
                    break;
                }
                break;
            case 9:
                hdbVar.f2();
                break;
            case 10:
                hdbVar.R1();
                break;
            case 11:
                if (hdbVar.A1() != null && hdbVar.A1().host_id != null) {
                    hdbVar.S1();
                    break;
                } else {
                    rw2.v(null, 2131749698, hdbVar.j(), R.raw.info, 36);
                    break;
                }
            case 12:
                hdbVar.Z2 = true;
                hdbVar.E2(false);
                break;
            case 13:
                hdbVar.Z2 = true;
                hdbVar.E2(false);
                break;
            case 14:
                hdbVar.k1();
                break;
            case 15:
                hdbVar.onBackPressed();
                break;
            case 16:
                hdbVar.onBackPressed();
                break;
            case 17:
                hdbVar.M1(hdbVar.z1());
                break;
            case 18:
                hdbVar.d2();
                break;
            case 19:
                hdbVar.onBackPressed();
                break;
            case 20:
                hdbVar.dismiss();
                break;
            case 21:
                hdbVar.T1(true);
                break;
            case 22:
                hdbVar.d2();
                break;
            case 23:
                if (view.getAlpha() >= 1.0f) {
                    y71 y71Var = hdbVar.e2;
                    y71Var.i(oo6.M0(2131749653, null), true, true);
                    y71Var.g(null, true);
                    y71Var.setOnClickListener(new yab(hdbVar, (byte) 8));
                    hdbVar.Z1.i(3, oo6.M0(2131749645, null), oo6.M0(2131749646, null), null);
                    hdbVar.D2(3, true, null);
                    break;
                }
                break;
            case 24:
                if (!hdbVar.e2.U && hdbVar.g1()) {
                    a85 a85Var = hdbVar.h2;
                    if (a85Var == null || !a85Var.isShowing()) {
                        if (w88.p(hdbVar.A1()) && !wp7.w1(hdbVar.a).r4.C0.f) {
                            hdbVar.M1(hdbVar.z1());
                            break;
                        } else {
                            y75 y75Var = new y75();
                            y75Var.a = oo6.M0(2131749613, null);
                            y75Var.e = new abb(hdbVar, r1, b3);
                            Context context = hdbVar.getContext();
                            int i = hdbVar.a;
                            a85 a85Var2 = new a85(context, i, false, hm0.a(i).b(), null, y75Var, hdbVar.K0);
                            a85[] a85VarArr = {a85Var2};
                            hdbVar.h2 = a85Var2;
                            a85Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 25:
                if (!hdbVar.e2.U) {
                    hdbVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 26:
                final TL_stars.TL_starGiftUnique A12 = hdbVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (hdbVar.A3 == null) {
                        hdbVar.A3 = Boolean.valueOf(!z5);
                    }
                    hdbVar.r2(A12, z5);
                    final int i2 = hdbVar.z3 + 1;
                    hdbVar.z3 = i2;
                    zbd zbdVar = new zbd();
                    zbdVar.peer = z5 ? wp7.w1(hdbVar.a).n1(aee.h(hdbVar.a).e()) : null;
                    zbdVar.slug = A12.slug;
                    ConnectionsManager.getInstance(hdbVar.a).sendRequestTyped(zbdVar, new oc(b3), new xfe() { // from class: r9b
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            hdb hdbVar2 = hdb.this;
                            if (z6) {
                                hdbVar2.A3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != hdbVar2.z3) {
                                return;
                            }
                            hdbVar2.r2(A12, hdbVar2.A3.booleanValue());
                            hdbVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 27:
                String u1 = hdbVar.u1();
                TL_stars.TL_starGiftUnique A13 = hdbVar.A1();
                rbb rbbVar = hdbVar.S1;
                rbbVar.getLocationInWindow(new int[2]);
                w66 I = w66.I(rbbVar, hdbVar.K0, view);
                boolean z6 = (hdbVar.A1() == null || !hdb.G1(hdbVar.a, cm3.n(hdbVar.A1().owner_id)) || !(hdbVar.D2 instanceof kfb) || hdbVar.C2 == null || hdbVar.t1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = hdbVar.C2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, oo6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131749955 : 2131749750, null), new n9b(hdbVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, oo6.M0(2131749667, null), new n9b(hdbVar, (byte) 24), hdbVar.c1());
                I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 25), (hdbVar.A1() == null || !hdb.G1(hdbVar.a, cm3.n(hdbVar.A1().owner_id)) || hdbVar.A1().resell_amount == null || w88.B(hdbVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, oo6.M0(2131751685, null), new gab(hdbVar, u1, (byte) 5), u1 != null);
                I.l(R.drawable.msg_share, oo6.M0(2131745015, null), new n9b(hdbVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, oo6.M0(2131749535, null), new n9b(hdbVar, (byte) 27), hdbVar.e1());
                if (hdbVar.j3 == null) {
                    HashMap hashMap = e88.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, oo6.M0(2131749535, null), new n9b(hdbVar, (byte) 28), z);
                        A1 = hdbVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = cm3.n(A1.owner_id);
                            j = 0;
                            long n2 = cm3.n(A1.host_id);
                            if ((n > 0 && hdb.G1(hdbVar.a, n)) || (n2 > 0 && hdb.G1(hdbVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, oo6.M0(2131749267, null), new n9b(hdbVar, b2), z2);
                                boolean z7 = hdbVar.g3 != null && hdbVar.B2 && hdbVar.C2 != null && hdb.F1(hdbVar.a, hdbVar.R1);
                                TL_stars.SavedStarGift savedStarGift2 = hdbVar.C2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, oo6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749846 : 2131750066, null), new n9b(hdbVar, (byte) 12), z7);
                                if (hdbVar.g3 == null) {
                                    if (hdbVar.t1() != null) {
                                        hh7 hh7Var = hdbVar.E2;
                                        if (hh7Var != null && (message = hh7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = hdb.G1(hdbVar.a, cm3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !w88.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new zab(hdbVar, b3), z3);
                                                            I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new n9b(hdbVar, (byte) 18), hdbVar.g3 == null || (hdbVar.j3 == null && (hdbVar.B2(A13) || hdbVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, oo6.M0(2131749386, null), new n9b(hdbVar, (byte) 19), (hdbVar.f1() || w88.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 20), !hdbVar.f1() && w88.p(A13));
                                                            I.l(R.drawable.msg_delete, oo6.M0(2131750312, null), new n9b(hdbVar, (byte) 21), !hdbVar.f1() && w88.p(A13));
                                                            I.l(R.drawable.msg_view_file, oo6.M0(2131749712, null), new n9b(hdbVar, (byte) 22), (hdbVar.C2 == null || hdbVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new n9b(hdbVar, (byte) 23), oo6.M0(2131750096, null), hdbVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r8[0] + hdbVar.v0, -an.M(2.0f));
                                                            hdbVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = hdbVar.C2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = hdb.G1(hdbVar.a, cm3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new zab(hdbVar, b3), z3);
                                                    I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new n9b(hdbVar, (byte) 18), hdbVar.g3 == null || (hdbVar.j3 == null && (hdbVar.B2(A13) || hdbVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, oo6.M0(2131749386, null), new n9b(hdbVar, (byte) 19), (hdbVar.f1() || w88.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 20), !hdbVar.f1() && w88.p(A13));
                                                    I.l(R.drawable.msg_delete, oo6.M0(2131750312, null), new n9b(hdbVar, (byte) 21), !hdbVar.f1() && w88.p(A13));
                                                    I.l(R.drawable.msg_view_file, oo6.M0(2131749712, null), new n9b(hdbVar, (byte) 22), (hdbVar.C2 == null || hdbVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new n9b(hdbVar, (byte) 23), oo6.M0(2131750096, null), hdbVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r8[0] + hdbVar.v0, -an.M(2.0f));
                                                    hdbVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = hdbVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new zab(hdbVar, b3), z3);
                                I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new n9b(hdbVar, (byte) 18), hdbVar.g3 == null || (hdbVar.j3 == null && (hdbVar.B2(A13) || hdbVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, oo6.M0(2131749386, null), new n9b(hdbVar, (byte) 19), (hdbVar.f1() || w88.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 20), !hdbVar.f1() && w88.p(A13));
                                I.l(R.drawable.msg_delete, oo6.M0(2131750312, null), new n9b(hdbVar, (byte) 21), !hdbVar.f1() && w88.p(A13));
                                I.l(R.drawable.msg_view_file, oo6.M0(2131749712, null), new n9b(hdbVar, (byte) 22), (hdbVar.C2 == null || hdbVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new n9b(hdbVar, (byte) 23), oo6.M0(2131750096, null), hdbVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + hdbVar.v0, -an.M(2.0f));
                                hdbVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, oo6.M0(2131749267, null), new n9b(hdbVar, b2), z2);
                        if (hdbVar.g3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = hdbVar.C2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, oo6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749846 : 2131750066, null), new n9b(hdbVar, (byte) 12), z7);
                        if (hdbVar.g3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new zab(hdbVar, b3), z3);
                        I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new n9b(hdbVar, (byte) 18), hdbVar.g3 == null || (hdbVar.j3 == null && (hdbVar.B2(A13) || hdbVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, oo6.M0(2131749386, null), new n9b(hdbVar, (byte) 19), (hdbVar.f1() || w88.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 20), !hdbVar.f1() && w88.p(A13));
                        I.l(R.drawable.msg_delete, oo6.M0(2131750312, null), new n9b(hdbVar, (byte) 21), !hdbVar.f1() && w88.p(A13));
                        I.l(R.drawable.msg_view_file, oo6.M0(2131749712, null), new n9b(hdbVar, (byte) 22), (hdbVar.C2 == null || hdbVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new n9b(hdbVar, (byte) 23), oo6.M0(2131750096, null), hdbVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + hdbVar.v0, -an.M(2.0f));
                        hdbVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, oo6.M0(2131749535, null), new n9b(hdbVar, (byte) 28), z);
                A1 = hdbVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, oo6.M0(2131749267, null), new n9b(hdbVar, b2), z2);
                if (hdbVar.g3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = hdbVar.C2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, oo6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749846 : 2131750066, null), new n9b(hdbVar, (byte) 12), z7);
                if (hdbVar.g3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new zab(hdbVar, b3), z3);
                I.l(R.drawable.menu_transfer, oo6.M0(2131749784, null), new n9b(hdbVar, (byte) 18), hdbVar.g3 == null || (hdbVar.j3 == null && (hdbVar.B2(A13) || hdbVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, oo6.M0(2131749386, null), new n9b(hdbVar, (byte) 19), (hdbVar.f1() || w88.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, oo6.M0(2131750142, null), new n9b(hdbVar, (byte) 20), !hdbVar.f1() && w88.p(A13));
                I.l(R.drawable.msg_delete, oo6.M0(2131750312, null), new n9b(hdbVar, (byte) 21), !hdbVar.f1() && w88.p(A13));
                I.l(R.drawable.msg_view_file, oo6.M0(2131749712, null), new n9b(hdbVar, (byte) 22), (hdbVar.C2 == null || hdbVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new n9b(hdbVar, (byte) 23), oo6.M0(2131750096, null), hdbVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + hdbVar.v0, -an.M(2.0f));
                hdbVar.x0(view, I, false);
                break;
            case 28:
                hdbVar.T1(true);
                break;
            default:
                if (!hdbVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (hdbVar.g3 != null || !hdbVar.B2(hdbVar.A1())) {
                            hdbVar.a2();
                            break;
                        } else {
                            hdbVar.f2();
                            break;
                        }
                    } else {
                        hdbVar.h1();
                        break;
                    }
                }
                break;
        }
    }
}
