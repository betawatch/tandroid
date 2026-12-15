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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ v0b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x02e2, code lost:
    
        if (r2 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016e, code lost:
    
        if (ri3.n(r15) == wkc.h(r0.a).e()) goto L77;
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
    /* JADX WARN: Removed duplicated region for block: B:173:0x035b  */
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
        byte b2 = 20;
        byte b3 = 0;
        byte b4 = 1;
        final p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.onBackPressed();
                break;
            case 1:
                p4bVar.U1();
                break;
            case 2:
                p4bVar.J1(p4bVar.w1());
                break;
            case 3:
                p4bVar.onBackPressed();
                break;
            case 4:
                a4b a4bVar = p4bVar.J2;
                a4bVar.h.e();
                a4bVar.i.e();
                a4bVar.j.e();
                a4bVar.k.e();
                break;
            case 5:
                p4bVar.O1();
                break;
            case 6:
                j0d j0dVar = p4bVar.c3;
                if (j0dVar != null) {
                    p4bVar.dismiss();
                    bm.g3(new wea(j0dVar, b2), 250L);
                    break;
                }
                break;
            case 7:
                p4bVar.c2();
                break;
            case 8:
                p4bVar.O1();
                break;
            case 9:
                if (p4bVar.x1() != null && p4bVar.x1().host_id != null) {
                    p4bVar.P1();
                    break;
                } else {
                    zu2.u(null, 2131749769, p4bVar.j(), R.raw.info, 36);
                    break;
                }
            case 10:
                p4bVar.T2 = true;
                p4bVar.x2(false);
                break;
            case 11:
                p4bVar.T2 = true;
                p4bVar.x2(false);
                break;
            case 12:
                p4bVar.h1();
                break;
            case 13:
                p4bVar.onBackPressed();
                break;
            case 14:
                ab9 y2 = p4bVar.W1.d[0].getImageReceiver().y();
                if (y2 != null && !y2.l0) {
                    y2.J(0, false, false);
                    y2.D(false);
                    break;
                }
                break;
            case 15:
                p4bVar.J1(p4bVar.w1());
                break;
            case 16:
                p4bVar.onBackPressed();
                break;
            case 17:
                p4bVar.a2();
                break;
            case 18:
                p4bVar.onBackPressed();
                break;
            case 19:
                p4bVar.Q1(true);
                break;
            case 20:
                p4bVar.dismiss();
                break;
            case 21:
                p4bVar.a2();
                break;
            case 22:
                if (view.getAlpha() >= 1.0f) {
                    o61 o61Var = p4bVar.b2;
                    o61Var.i(fi6.M0(2131749724, null), true, true);
                    o61Var.g(null, true);
                    o61Var.setOnClickListener(new g2b(p4bVar, (byte) 6));
                    p4bVar.W1.i(3, fi6.M0(2131749716, null), fi6.M0(2131749717, null), null);
                    p4bVar.w2(3, true, null);
                    break;
                }
                break;
            case 23:
                if (!p4bVar.b2.R && p4bVar.d1()) {
                    r25 r25Var = p4bVar.e2;
                    if (r25Var == null || !r25Var.isShowing()) {
                        if (s18.p(p4bVar.x1()) && !ij7.s1(p4bVar.a).n4.w0.f) {
                            p4bVar.J1(p4bVar.w1());
                            break;
                        } else {
                            p25 p25Var = new p25();
                            p25Var.a = fi6.M0(2131749684, null);
                            p25Var.e = new i2b(p4bVar, r1, b3);
                            Context context = p4bVar.getContext();
                            int i = p4bVar.a;
                            r25 r25Var2 = new r25(context, i, false, zk0.a(i).b(), null, p25Var, p4bVar.H0);
                            r25[] r25VarArr = {r25Var2};
                            p4bVar.e2 = r25Var2;
                            r25Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 24:
                if (!p4bVar.b2.R) {
                    p4bVar.q2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 25:
                final TL_stars.TL_starGiftUnique x12 = p4bVar.x1();
                if (x12 != null && !TextUtils.isEmpty(x12.slug)) {
                    final boolean z7 = x12.host_id == null;
                    if (p4bVar.u3 == null) {
                        p4bVar.u3 = Boolean.valueOf(!z7);
                    }
                    p4bVar.n2(x12, z7);
                    final int i2 = p4bVar.t3 + 1;
                    p4bVar.t3 = i2;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? ij7.s1(p4bVar.a).j1(wkc.h(p4bVar.a).e()) : null;
                    displaystargift.slug = x12.slug;
                    ConnectionsManager.getInstance(p4bVar.a).sendRequestTyped(displaystargift, new tc(b3), new jmc() { // from class: b1b
                        @Override // jmc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            p4b p4bVar2 = p4b.this;
                            if (z8) {
                                p4bVar2.u3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i2 != p4bVar2.t3) {
                                return;
                            }
                            p4bVar2.n2(x12, p4bVar2.u3.booleanValue());
                            p4bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 26:
                String r1 = p4bVar.r1();
                TL_stars.TL_starGiftUnique x13 = p4bVar.x1();
                p4bVar.P1.getLocationInWindow(new int[2]);
                q06 I = q06.I(p4bVar.P1, p4bVar.H0, view);
                boolean z8 = (p4bVar.x1() == null || !p4b.D1(p4bVar.a, ri3.n(p4bVar.x1().owner_id)) || !(p4bVar.A2 instanceof r6b) || p4bVar.z2 == null || p4bVar.q1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = p4bVar.z2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, fi6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750026 : 2131749821, null), new x0b(p4bVar, (byte) 18), z8);
                I.l(R.drawable.outline_craft, fi6.M0(2131749738, null), new x0b(p4bVar, (byte) 25), p4bVar.a1());
                I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 26), (p4bVar.x1() == null || !p4b.D1(p4bVar.a, ri3.n(p4bVar.x1().owner_id)) || p4bVar.x1().resell_amount == null || s18.A(p4bVar.x1())) ? false : true);
                I.l(R.drawable.msg_link, fi6.M0(2131751721, null), new h1b(p4bVar, r1, (byte) 5), r1 != null);
                I.l(R.drawable.msg_share, fi6.M0(2131745093, null), new x0b(p4bVar, (byte) 27), r1 != null);
                if (p4bVar.d3 == null) {
                    int i3 = p4bVar.a;
                    TL_stars.TL_starGiftUnique x14 = p4bVar.x1();
                    if (p4bVar.a3 != null || p4bVar.B1(p4bVar.x1())) {
                        j = 0;
                    } else {
                        TL_stars.TL_starGiftUnique x15 = p4bVar.x1();
                        if (x15 != null && (r15 = x15.host_id) != null) {
                            j = 0;
                            break;
                        } else {
                            j = 0;
                        }
                        z6 = false;
                        HashMap hashMap = a18.a;
                        if (x14 != null && !TextUtils.isEmpty(x14.gift_address) && !TextUtils.isEmpty(x14.owner_address) && !TextUtils.isEmpty(x14.slug) && !z6 && x14.offer_min_amount > j && (((arrayList = x14.resell_amount) == null || arrayList.isEmpty()) && ij7.s1(i3).n4.w0.f)) {
                            n2 = ri3.n(x14.owner_id);
                            if ((n2 != j || n2 != wkc.h(i3).e()) && (TextUtils.isEmpty(x14.owner_address) || (y = c.D(i3).y()) == null || !c.b(x14.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 28), z);
                                if (p4bVar.d3 == null) {
                                    HashMap hashMap2 = a18.a;
                                    if (x13 != null && TextUtils.isEmpty(x13.owner_address) && x13.offer_min_stars > 0 && x13.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 29), z2);
                                        x1 = p4bVar.x1();
                                        if (x1 != null && x1.theme_available) {
                                            n = ri3.n(x1.owner_id);
                                            long n3 = ri3.n(x1.host_id);
                                            if ((n > j && p4b.D1(p4bVar.a, n)) || (n3 > j && p4b.D1(p4bVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                                                boolean z9 = p4bVar.a3 != null && p4bVar.y2 && p4bVar.z2 != null && p4b.C1(p4bVar.a, p4bVar.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = p4bVar.z2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                                                if (p4bVar.a3 == null) {
                                                    if (p4bVar.q1() != null) {
                                                        xa7 xa7Var = p4bVar.B2;
                                                        if (xa7Var != null && (message = xa7Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = p4b.D1(p4bVar.a, ri3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !s18.p(x13)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                                                            I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                                                            I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                                                            I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                                                            I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                                                            p4bVar.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = p4bVar.z2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = p4b.D1(p4bVar.a, ri3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                                                    I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                                                    I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                                                    I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                                                    I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                                                    p4bVar.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = p4bVar.D2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                                I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                                I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                                I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                                p4bVar.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                                        if (p4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = p4bVar.z2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                                        if (p4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                        I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                        I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                        p4bVar.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 29), z2);
                                x1 = p4bVar.x1();
                                if (x1 != null) {
                                    n = ri3.n(x1.owner_id);
                                    long n32 = ri3.n(x1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                                        if (p4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = p4bVar.z2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                                        if (p4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                        I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                        I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                        p4bVar.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                                    if (p4bVar.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = p4bVar.z2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                                    if (p4bVar.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                    I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                    I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                    I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                    I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                    I.t = false;
                                    I.q0 = true;
                                    I.s = (short) 0;
                                    I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                    p4bVar.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                                if (p4bVar.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = p4bVar.z2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                                if (p4bVar.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                                I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                                I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                                I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                                p4bVar.w0(view, I, false);
                            }
                        }
                    }
                    z6 = true;
                    HashMap hashMap3 = a18.a;
                    if (x14 != null) {
                        n2 = ri3.n(x14.owner_id);
                        if (n2 != j) {
                        }
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 28), z);
                        if (p4bVar.d3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 29), z2);
                        x1 = p4bVar.x1();
                        if (x1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                        if (p4bVar.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = p4bVar.z2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                        if (p4bVar.a3 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                        I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                        I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                        I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                        I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                        p4bVar.w0(view, I, false);
                    }
                } else {
                    j = 0;
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 28), z);
                if (p4bVar.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, fi6.M0(2131749602, null), new x0b(p4bVar, (byte) 29), z2);
                x1 = p4bVar.x1();
                if (x1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, fi6.M0(2131749334, null), new h2b(p4bVar, b3), z3);
                if (p4bVar.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = p4bVar.z2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fi6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749917 : 2131750137, null), new x0b(p4bVar, (byte) 12), z9);
                if (p4bVar.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new h2b(p4bVar, b4), z4);
                I.l(R.drawable.menu_transfer, fi6.M0(2131749855, null), new x0b(p4bVar, (byte) 19), p4bVar.a3 == null || (p4bVar.d3 == null && (p4bVar.u2(x13) || p4bVar.E1(x13))));
                I.l(R.drawable.menu_feature_paid, fi6.M0(2131749453, null), new x0b(p4bVar, b2), (p4bVar.c1() || s18.p(x13)) ? false : true);
                I.l(R.drawable.menu_edit_price, fi6.M0(2131750213, null), new x0b(p4bVar, (byte) 21), !p4bVar.c1() && s18.p(x13));
                I.l(R.drawable.msg_delete, fi6.M0(2131750383, null), new x0b(p4bVar, (byte) 22), !p4bVar.c1() && s18.p(x13));
                I.l(R.drawable.msg_view_file, fi6.M0(2131749783, null), new x0b(p4bVar, (byte) 23), (p4bVar.z2 == null || p4bVar.m1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new x0b(p4bVar, (byte) 24), fi6.M0(2131750167, null), p4bVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + p4bVar.s0, -bm.M(2.0f));
                p4bVar.w0(view, I, false);
                break;
            case 27:
                p4bVar.Q1(true);
                break;
            case 28:
                if (!p4bVar.t2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (p4bVar.a3 != null || !p4bVar.u2(p4bVar.x1())) {
                            p4bVar.X1();
                            break;
                        } else {
                            p4bVar.c2();
                            break;
                        }
                    } else {
                        p4bVar.e1();
                        break;
                    }
                }
                break;
            default:
                p4bVar.P1();
                break;
        }
    }
}
