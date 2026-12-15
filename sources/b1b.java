// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ b1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x02e2, code lost:
    
        if (r2 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016e, code lost:
    
        if (si3.n(r15) == ilc.h(r0.a).e()) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique x1;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        long n;
        boolean z6;
        ArrayList<TL_stars.StarsAmount> arrayList;
        long n2;
        String y;
        byte b = this.a;
        byte b2 = 21;
        byte b3 = 0;
        byte b4 = 1;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.onBackPressed();
                break;
            case 1:
                v4bVar.U1();
                break;
            case 2:
                v4bVar.J1(v4bVar.w1());
                break;
            case 3:
                v4bVar.onBackPressed();
                break;
            case 4:
                g4b g4bVar = v4bVar.J2;
                g4bVar.h.e();
                g4bVar.i.e();
                g4bVar.j.e();
                g4bVar.k.e();
                break;
            case 5:
                v4bVar.O1();
                break;
            case 6:
                w0d w0dVar = v4bVar.c3;
                if (w0dVar != null) {
                    v4bVar.dismiss();
                    bm.g3(new bfa(w0dVar, b2), 250L);
                    break;
                }
                break;
            case 7:
                v4bVar.c2();
                break;
            case 8:
                v4bVar.O1();
                break;
            case 9:
                if (v4bVar.x1() != null && v4bVar.x1().host_id != null) {
                    v4bVar.P1();
                    break;
                } else {
                    zu2.u(null, 2131749769, v4bVar.j(), R.raw.info, 36);
                    break;
                }
            case 10:
                v4bVar.T2 = true;
                v4bVar.x2(false);
                break;
            case 11:
                v4bVar.T2 = true;
                v4bVar.x2(false);
                break;
            case 12:
                v4bVar.h1();
                break;
            case 13:
                v4bVar.onBackPressed();
                break;
            case 14:
                gb9 y2 = v4bVar.W1.d[0].getImageReceiver().y();
                if (y2 != null && !y2.l0) {
                    y2.J(0, false, false);
                    y2.D(false);
                    break;
                }
                break;
            case 15:
                v4bVar.J1(v4bVar.w1());
                break;
            case 16:
                v4bVar.onBackPressed();
                break;
            case 17:
                v4bVar.a2();
                break;
            case 18:
                v4bVar.onBackPressed();
                break;
            case 19:
                v4bVar.Q1(true);
                break;
            case 20:
                v4bVar.dismiss();
                break;
            case 21:
                v4bVar.a2();
                break;
            case 22:
                if (view.getAlpha() >= 1.0f) {
                    o61 o61Var = v4bVar.b2;
                    o61Var.i(ki6.M0(2131749724, null), true, true);
                    o61Var.g(null, true);
                    o61Var.setOnClickListener(new m2b(v4bVar, (byte) 6));
                    v4bVar.W1.i(3, ki6.M0(2131749716, null), ki6.M0(2131749717, null), null);
                    v4bVar.w2(3, true, null);
                    break;
                }
                break;
            case 23:
                if (!v4bVar.b2.R && v4bVar.d1()) {
                    w25 w25Var = v4bVar.e2;
                    if (w25Var == null || !w25Var.isShowing()) {
                        if (y18.p(v4bVar.x1()) && !oj7.s1(v4bVar.a).n4.w0.f) {
                            v4bVar.J1(v4bVar.w1());
                            break;
                        } else {
                            u25 u25Var = new u25();
                            u25Var.a = ki6.M0(2131749684, null);
                            u25Var.e = new o2b(v4bVar, r1, b3);
                            Context context = v4bVar.getContext();
                            int i = v4bVar.a;
                            w25 w25Var2 = new w25(context, i, false, zk0.a(i).b(), null, u25Var, v4bVar.H0);
                            w25[] w25VarArr = {w25Var2};
                            v4bVar.e2 = w25Var2;
                            w25Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 24:
                if (!v4bVar.b2.R) {
                    v4bVar.q2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 25:
                final TL_stars.TL_starGiftUnique x12 = v4bVar.x1();
                if (x12 != null && !TextUtils.isEmpty(x12.slug)) {
                    final boolean z7 = x12.host_id == null;
                    if (v4bVar.u3 == null) {
                        v4bVar.u3 = Boolean.valueOf(!z7);
                    }
                    v4bVar.n2(x12, z7);
                    final int i2 = v4bVar.t3 + 1;
                    v4bVar.t3 = i2;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? oj7.s1(v4bVar.a).j1(ilc.h(v4bVar.a).e()) : null;
                    displaystargift.slug = x12.slug;
                    ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(displaystargift, new tc(b3), new vmc() { // from class: h1b
                        @Override // vmc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            v4b v4bVar2 = v4b.this;
                            if (z8) {
                                v4bVar2.u3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i2 != v4bVar2.t3) {
                                return;
                            }
                            v4bVar2.n2(x12, v4bVar2.u3.booleanValue());
                            v4bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 26:
                String r1 = v4bVar.r1();
                TL_stars.TL_starGiftUnique x13 = v4bVar.x1();
                v4bVar.P1.getLocationInWindow(new int[2]);
                v06 I = v06.I(v4bVar.P1, v4bVar.H0, view);
                boolean z8 = (v4bVar.x1() == null || !v4b.D1(v4bVar.a, si3.n(v4bVar.x1().owner_id)) || !(v4bVar.A2 instanceof x6b) || v4bVar.z2 == null || v4bVar.q1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = v4bVar.z2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, ki6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750026 : 2131749821, null), new d1b(v4bVar, (byte) 18), z8);
                I.l(R.drawable.outline_craft, ki6.M0(2131749738, null), new d1b(v4bVar, (byte) 25), v4bVar.a1());
                I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, (byte) 26), (v4bVar.x1() == null || !v4b.D1(v4bVar.a, si3.n(v4bVar.x1().owner_id)) || v4bVar.x1().resell_amount == null || y18.A(v4bVar.x1())) ? false : true);
                I.l(R.drawable.msg_link, ki6.M0(2131751721, null), new n1b(v4bVar, r1, (byte) 5), r1 != null);
                I.l(R.drawable.msg_share, ki6.M0(2131745093, null), new d1b(v4bVar, (byte) 27), r1 != null);
                if (v4bVar.d3 == null) {
                    int i3 = v4bVar.a;
                    TL_stars.TL_starGiftUnique x14 = v4bVar.x1();
                    if (v4bVar.a3 != null || v4bVar.B1(v4bVar.x1())) {
                        j = 0;
                    } else {
                        TL_stars.TL_starGiftUnique x15 = v4bVar.x1();
                        if (x15 != null && (r15 = x15.host_id) != null) {
                            j = 0;
                            break;
                        } else {
                            j = 0;
                        }
                        z6 = false;
                        HashMap hashMap = g18.a;
                        if (x14 != null && !TextUtils.isEmpty(x14.gift_address) && !TextUtils.isEmpty(x14.owner_address) && !TextUtils.isEmpty(x14.slug) && !z6 && x14.offer_min_amount > j && (((arrayList = x14.resell_amount) == null || arrayList.isEmpty()) && oj7.s1(i3).n4.w0.f)) {
                            n2 = si3.n(x14.owner_id);
                            if ((n2 != j || n2 != ilc.h(i3).e()) && (TextUtils.isEmpty(x14.owner_address) || (y = c.D(i3).y()) == null || !c.b(x14.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 28), z);
                                if (v4bVar.d3 == null) {
                                    HashMap hashMap2 = g18.a;
                                    if (x13 != null && TextUtils.isEmpty(x13.owner_address) && x13.offer_min_stars > 0 && x13.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 29), z2);
                                        x1 = v4bVar.x1();
                                        if (x1 != null && x1.theme_available) {
                                            n = si3.n(x1.owner_id);
                                            long n3 = si3.n(x1.host_id);
                                            if ((n > j && v4b.D1(v4bVar.a, n)) || (n3 > j && v4b.D1(v4bVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                                                boolean z9 = v4bVar.a3 != null && v4bVar.y2 && v4bVar.z2 != null && v4b.C1(v4bVar.a, v4bVar.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = v4bVar.z2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                                                if (v4bVar.a3 == null) {
                                                    if (v4bVar.q1() != null) {
                                                        db7 db7Var = v4bVar.B2;
                                                        if (db7Var != null && (message = db7Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = v4b.D1(v4bVar.a, si3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !y18.p(x13)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                                                            I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                                                            I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                                                            I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                                                            I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                                                            v4bVar.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = v4bVar.z2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = v4b.D1(v4bVar.a, si3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                                                    I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                                                    I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                                                    I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                                                    v4bVar.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = v4bVar.D2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                                I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                                I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                                I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                                v4bVar.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                                        if (v4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = v4bVar.z2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                                        if (v4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                        I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                        I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                        v4bVar.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 29), z2);
                                x1 = v4bVar.x1();
                                if (x1 != null) {
                                    n = si3.n(x1.owner_id);
                                    long n32 = si3.n(x1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                                        if (v4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = v4bVar.z2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                                        if (v4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                        I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                        I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                        v4bVar.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                                    if (v4bVar.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = v4bVar.z2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                                    if (v4bVar.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                    I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                    I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                    I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                    I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                    I.t = false;
                                    I.q0 = true;
                                    I.s = (short) 0;
                                    I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                    v4bVar.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                                if (v4bVar.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = v4bVar.z2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                                if (v4bVar.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                                I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                                I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                                I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                                v4bVar.w0(view, I, false);
                            }
                        }
                    }
                    z6 = true;
                    HashMap hashMap3 = g18.a;
                    if (x14 != null) {
                        n2 = si3.n(x14.owner_id);
                        if (n2 != j) {
                        }
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 28), z);
                        if (v4bVar.d3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 29), z2);
                        x1 = v4bVar.x1();
                        if (x1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                        if (v4bVar.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = v4bVar.z2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                        if (v4bVar.a3 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                        I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                        I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                        I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                        I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                        v4bVar.w0(view, I, false);
                    }
                } else {
                    j = 0;
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 28), z);
                if (v4bVar.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, ki6.M0(2131749602, null), new d1b(v4bVar, (byte) 29), z2);
                x1 = v4bVar.x1();
                if (x1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, ki6.M0(2131749334, null), new n2b(v4bVar, b3), z3);
                if (v4bVar.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = v4bVar.z2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ki6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749917 : 2131750137, null), new d1b(v4bVar, (byte) 12), z9);
                if (v4bVar.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new n2b(v4bVar, b4), z4);
                I.l(R.drawable.menu_transfer, ki6.M0(2131749855, null), new d1b(v4bVar, (byte) 19), v4bVar.a3 == null || (v4bVar.d3 == null && (v4bVar.u2(x13) || v4bVar.E1(x13))));
                I.l(R.drawable.menu_feature_paid, ki6.M0(2131749453, null), new d1b(v4bVar, (byte) 20), (v4bVar.c1() || y18.p(x13)) ? false : true);
                I.l(R.drawable.menu_edit_price, ki6.M0(2131750213, null), new d1b(v4bVar, b2), !v4bVar.c1() && y18.p(x13));
                I.l(R.drawable.msg_delete, ki6.M0(2131750383, null), new d1b(v4bVar, (byte) 22), !v4bVar.c1() && y18.p(x13));
                I.l(R.drawable.msg_view_file, ki6.M0(2131749783, null), new d1b(v4bVar, (byte) 23), (v4bVar.z2 == null || v4bVar.m1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new d1b(v4bVar, (byte) 24), ki6.M0(2131750167, null), v4bVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + v4bVar.s0, -bm.M(2.0f));
                v4bVar.w0(view, I, false);
                break;
            case 27:
                v4bVar.Q1(true);
                break;
            case 28:
                if (!v4bVar.t2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (v4bVar.a3 != null || !v4bVar.u2(v4bVar.x1())) {
                            v4bVar.X1();
                            break;
                        } else {
                            v4bVar.c2();
                            break;
                        }
                    } else {
                        v4bVar.e1();
                        break;
                    }
                }
                break;
            default:
                v4bVar.P1();
                break;
        }
    }
}
