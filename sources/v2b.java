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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ v2b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0210, code lost:
    
        if (r2 != null) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0222  */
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
        byte b2 = 18;
        byte b3 = 0;
        final o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.f2();
                break;
            case 1:
                o6bVar.onBackPressed();
                break;
            case 2:
                o6bVar.X1();
                break;
            case 3:
                o6bVar.M1(o6bVar.z1());
                break;
            case 4:
                if (!o6bVar.e1()) {
                    o6bVar.w2();
                    break;
                } else {
                    o6bVar.y2();
                    break;
                }
            case 5:
                o6bVar.onBackPressed();
                break;
            case 6:
                o6bVar.R1();
                break;
            case 7:
                a6b a6bVar = o6bVar.J2;
                a6bVar.h.e();
                a6bVar.i.e();
                a6bVar.j.e();
                a6bVar.k.e();
                break;
            case 8:
                c4d c4dVar = o6bVar.f3;
                if (c4dVar != null) {
                    o6bVar.dismiss();
                    bm.h3(new jha(c4dVar, b2), 250L);
                    break;
                }
                break;
            case 9:
                o6bVar.f2();
                break;
            case 10:
                o6bVar.R1();
                break;
            case 11:
                if (o6bVar.A1() != null && o6bVar.A1().host_id != null) {
                    o6bVar.S1();
                    break;
                } else {
                    xu2.u(null, 2131749732, o6bVar.j(), R.raw.info, 36);
                    break;
                }
            case 12:
                o6bVar.W2 = true;
                o6bVar.E2(false);
                break;
            case 13:
                o6bVar.W2 = true;
                o6bVar.E2(false);
                break;
            case 14:
                o6bVar.k1();
                break;
            case 15:
                cd9 x = o6bVar.W1.d[0].getImageReceiver().x();
                if (x != null && !x.j0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 16:
                o6bVar.onBackPressed();
                break;
            case 17:
                o6bVar.onBackPressed();
                break;
            case 18:
                o6bVar.M1(o6bVar.z1());
                break;
            case 19:
                o6bVar.d2();
                break;
            case 20:
                o6bVar.onBackPressed();
                break;
            case 21:
                o6bVar.dismiss();
                break;
            case 22:
                o6bVar.T1(true);
                break;
            case 23:
                o6bVar.d2();
                break;
            case 24:
                if (view.getAlpha() >= 1.0f) {
                    l61 l61Var = o6bVar.b2;
                    l61Var.i(wi6.M0(2131749687, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new i4b(o6bVar, (byte) 8));
                    o6bVar.W1.i(3, wi6.M0(2131749679, null), wi6.M0(2131749680, null), null);
                    o6bVar.D2(3, true, null);
                    break;
                }
                break;
            case 25:
                if (!o6bVar.b2.R && o6bVar.g1()) {
                    e35 e35Var = o6bVar.e2;
                    if (e35Var == null || !e35Var.isShowing()) {
                        if (l38.p(o6bVar.A1()) && !pk7.u1(o6bVar.a).n4.B0.f) {
                            o6bVar.M1(o6bVar.z1());
                            break;
                        } else {
                            c35 c35Var = new c35();
                            c35Var.a = wi6.M0(2131749647, null);
                            c35Var.e = new k4b(o6bVar, r1, b3);
                            Context context = o6bVar.getContext();
                            int i = o6bVar.a;
                            e35 e35Var2 = new e35(context, i, false, yk0.a(i).b(), null, c35Var, o6bVar.H0);
                            e35[] e35VarArr = {e35Var2};
                            o6bVar.e2 = e35Var2;
                            e35Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (!o6bVar.b2.R) {
                    o6bVar.q2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 27:
                final TL_stars.TL_starGiftUnique A12 = o6bVar.A1();
                if (A12 != null && !TextUtils.isEmpty(A12.slug)) {
                    final boolean z5 = A12.host_id == null;
                    if (o6bVar.x3 == null) {
                        o6bVar.x3 = Boolean.valueOf(!z5);
                    }
                    o6bVar.r2(A12, z5);
                    final int i2 = o6bVar.w3 + 1;
                    o6bVar.w3 = i2;
                    TLMethod_payments_displayStarGift tLMethod_payments_displayStarGift = new TLMethod_payments_displayStarGift();
                    tLMethod_payments_displayStarGift.peer = z5 ? pk7.u1(o6bVar.a).l1(znc.h(o6bVar.a).e()) : null;
                    tLMethod_payments_displayStarGift.slug = A12.slug;
                    ConnectionsManager.getInstance(o6bVar.a).sendRequestTyped(tLMethod_payments_displayStarGift, new tc((byte) 0), new vpc() { // from class: c3b
                        @Override // vpc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            o6b o6bVar2 = o6b.this;
                            if (z6) {
                                o6bVar2.x3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != o6bVar2.w3) {
                                return;
                            }
                            o6bVar2.r2(A12, o6bVar2.x3.booleanValue());
                            o6bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 28:
                String u1 = o6bVar.u1();
                TL_stars.TL_starGiftUnique A13 = o6bVar.A1();
                a5b a5bVar = o6bVar.P1;
                a5bVar.getLocationInWindow(new int[2]);
                g16 I = g16.I(a5bVar, o6bVar.H0, view);
                boolean z6 = (o6bVar.A1() == null || !o6b.G1(o6bVar.a, qi3.n(o6bVar.A1().owner_id)) || !(o6bVar.A2 instanceof r8b) || o6bVar.z2 == null || o6bVar.t1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = o6bVar.z2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, wi6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131749989 : 2131749784, null), new y2b(o6bVar, (byte) 17), z6);
                I.l(R.drawable.outline_craft, wi6.M0(2131749701, null), new y2b(o6bVar, (byte) 24), o6bVar.c1());
                I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 25), (o6bVar.A1() == null || !o6b.G1(o6bVar.a, qi3.n(o6bVar.A1().owner_id)) || o6bVar.A1().resell_amount == null || l38.B(o6bVar.A1())) ? false : true);
                I.l(R.drawable.msg_link, wi6.M0(2131751718, null), new r3b(o6bVar, u1, (byte) 5), u1 != null);
                I.l(R.drawable.msg_share, wi6.M0(2131745043, null), new y2b(o6bVar, (byte) 26), u1 != null);
                I.l(R.drawable.input_suggest_paid_24, wi6.M0(2131749565, null), new y2b(o6bVar, (byte) 27), o6bVar.e1());
                if (o6bVar.g3 == null) {
                    HashMap hashMap = t28.a;
                    if (A13 != null && TextUtils.isEmpty(A13.owner_address) && A13.offer_min_stars > 0 && A13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, wi6.M0(2131749565, null), new y2b(o6bVar, (byte) 28), z);
                        A1 = o6bVar.A1();
                        if (A1 == null && A1.theme_available) {
                            long n = qi3.n(A1.owner_id);
                            j = 0;
                            long n2 = qi3.n(A1.host_id);
                            if ((n > 0 && o6b.G1(o6bVar.a, n)) || (n2 > 0 && o6b.G1(o6bVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, wi6.M0(2131749297, null), new y2b(o6bVar, (byte) 29), z2);
                                boolean z7 = o6bVar.d3 != null && o6bVar.y2 && o6bVar.z2 != null && o6b.F1(o6bVar.a, o6bVar.O1);
                                TL_stars.SavedStarGift savedStarGift2 = o6bVar.z2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, wi6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749880 : 2131750100, null), new y2b(o6bVar, (byte) 13), z7);
                                if (o6bVar.d3 == null) {
                                    if (o6bVar.t1() != null) {
                                        fc7 fc7Var = o6bVar.B2;
                                        if (fc7Var != null && (message = fc7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = o6b.G1(o6bVar.a, qi3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !l38.p(A13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new j4b(o6bVar, b3), z3);
                                                            I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new y2b(o6bVar, b2), o6bVar.d3 == null || (o6bVar.g3 == null && (o6bVar.B2(A13) || o6bVar.H1(A13))));
                                                            I.l(R.drawable.menu_feature_paid, wi6.M0(2131749416, null), new y2b(o6bVar, (byte) 19), (o6bVar.f1() || l38.p(A13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 20), !o6bVar.f1() && l38.p(A13));
                                                            I.l(R.drawable.msg_delete, wi6.M0(2131750346, null), new y2b(o6bVar, (byte) 21), !o6bVar.f1() && l38.p(A13));
                                                            I.l(R.drawable.msg_view_file, wi6.M0(2131749746, null), new y2b(o6bVar, (byte) 22), (o6bVar.z2 == null || o6bVar.p1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new y2b(o6bVar, (byte) 23), wi6.M0(2131750130, null), o6bVar.d1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r8[0] + o6bVar.s0, -bm.M(2.0f));
                                                            o6bVar.x0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = o6bVar.z2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = o6b.G1(o6bVar.a, qi3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new j4b(o6bVar, b3), z3);
                                                    I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new y2b(o6bVar, b2), o6bVar.d3 == null || (o6bVar.g3 == null && (o6bVar.B2(A13) || o6bVar.H1(A13))));
                                                    I.l(R.drawable.menu_feature_paid, wi6.M0(2131749416, null), new y2b(o6bVar, (byte) 19), (o6bVar.f1() || l38.p(A13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 20), !o6bVar.f1() && l38.p(A13));
                                                    I.l(R.drawable.msg_delete, wi6.M0(2131750346, null), new y2b(o6bVar, (byte) 21), !o6bVar.f1() && l38.p(A13));
                                                    I.l(R.drawable.msg_view_file, wi6.M0(2131749746, null), new y2b(o6bVar, (byte) 22), (o6bVar.z2 == null || o6bVar.p1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new y2b(o6bVar, (byte) 23), wi6.M0(2131750130, null), o6bVar.d1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r8[0] + o6bVar.s0, -bm.M(2.0f));
                                                    o6bVar.x0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = o6bVar.D2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new j4b(o6bVar, b3), z3);
                                I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new y2b(o6bVar, b2), o6bVar.d3 == null || (o6bVar.g3 == null && (o6bVar.B2(A13) || o6bVar.H1(A13))));
                                I.l(R.drawable.menu_feature_paid, wi6.M0(2131749416, null), new y2b(o6bVar, (byte) 19), (o6bVar.f1() || l38.p(A13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 20), !o6bVar.f1() && l38.p(A13));
                                I.l(R.drawable.msg_delete, wi6.M0(2131750346, null), new y2b(o6bVar, (byte) 21), !o6bVar.f1() && l38.p(A13));
                                I.l(R.drawable.msg_view_file, wi6.M0(2131749746, null), new y2b(o6bVar, (byte) 22), (o6bVar.z2 == null || o6bVar.p1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new y2b(o6bVar, (byte) 23), wi6.M0(2131750130, null), o6bVar.d1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + o6bVar.s0, -bm.M(2.0f));
                                o6bVar.x0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, wi6.M0(2131749297, null), new y2b(o6bVar, (byte) 29), z2);
                        if (o6bVar.d3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = o6bVar.z2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, wi6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749880 : 2131750100, null), new y2b(o6bVar, (byte) 13), z7);
                        if (o6bVar.d3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new j4b(o6bVar, b3), z3);
                        I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new y2b(o6bVar, b2), o6bVar.d3 == null || (o6bVar.g3 == null && (o6bVar.B2(A13) || o6bVar.H1(A13))));
                        I.l(R.drawable.menu_feature_paid, wi6.M0(2131749416, null), new y2b(o6bVar, (byte) 19), (o6bVar.f1() || l38.p(A13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 20), !o6bVar.f1() && l38.p(A13));
                        I.l(R.drawable.msg_delete, wi6.M0(2131750346, null), new y2b(o6bVar, (byte) 21), !o6bVar.f1() && l38.p(A13));
                        I.l(R.drawable.msg_view_file, wi6.M0(2131749746, null), new y2b(o6bVar, (byte) 22), (o6bVar.z2 == null || o6bVar.p1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new y2b(o6bVar, (byte) 23), wi6.M0(2131750130, null), o6bVar.d1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + o6bVar.s0, -bm.M(2.0f));
                        o6bVar.x0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, wi6.M0(2131749565, null), new y2b(o6bVar, (byte) 28), z);
                A1 = o6bVar.A1();
                if (A1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, wi6.M0(2131749297, null), new y2b(o6bVar, (byte) 29), z2);
                if (o6bVar.d3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = o6bVar.z2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, wi6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749880 : 2131750100, null), new y2b(o6bVar, (byte) 13), z7);
                if (o6bVar.d3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new j4b(o6bVar, b3), z3);
                I.l(R.drawable.menu_transfer, wi6.M0(2131749818, null), new y2b(o6bVar, b2), o6bVar.d3 == null || (o6bVar.g3 == null && (o6bVar.B2(A13) || o6bVar.H1(A13))));
                I.l(R.drawable.menu_feature_paid, wi6.M0(2131749416, null), new y2b(o6bVar, (byte) 19), (o6bVar.f1() || l38.p(A13)) ? false : true);
                I.l(R.drawable.menu_edit_price, wi6.M0(2131750176, null), new y2b(o6bVar, (byte) 20), !o6bVar.f1() && l38.p(A13));
                I.l(R.drawable.msg_delete, wi6.M0(2131750346, null), new y2b(o6bVar, (byte) 21), !o6bVar.f1() && l38.p(A13));
                I.l(R.drawable.msg_view_file, wi6.M0(2131749746, null), new y2b(o6bVar, (byte) 22), (o6bVar.z2 == null || o6bVar.p1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new y2b(o6bVar, (byte) 23), wi6.M0(2131750130, null), o6bVar.d1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + o6bVar.s0, -bm.M(2.0f));
                o6bVar.x0(view, I, false);
                break;
            default:
                o6bVar.T1(true);
                break;
        }
    }
}
