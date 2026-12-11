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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ lza(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x02dd, code lost:
    
        if (r2 != null) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0396  */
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
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique x12;
        TLRPC.Peer peer;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 0;
        final d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.onBackPressed();
                break;
            case 1:
                d3bVar.U1();
                break;
            case 2:
                d3bVar.J1(d3bVar.w1());
                break;
            case 3:
                d3bVar.onBackPressed();
                break;
            case 4:
                o2b o2bVar = d3bVar.J2;
                o2bVar.h.e();
                o2bVar.i.e();
                o2bVar.j.e();
                o2bVar.k.e();
                break;
            case 5:
                d3bVar.O1();
                break;
            case 6:
                ryc rycVar = d3bVar.c3;
                if (rycVar != null) {
                    d3bVar.dismiss();
                    am.g3(new jia(rycVar, b2), 250L);
                    break;
                }
                break;
            case 7:
                d3bVar.c2();
                break;
            case 8:
                d3bVar.O1();
                break;
            case 9:
                if (d3bVar.x1() != null && d3bVar.x1().host_id != null) {
                    d3bVar.P1();
                    break;
                } else {
                    ku2.u(null, 2131749773, d3bVar.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 10:
                d3bVar.T2 = true;
                d3bVar.y2(false);
                break;
            case 11:
                d3bVar.T2 = true;
                d3bVar.y2(false);
                break;
            case 12:
                d3bVar.onBackPressed();
                break;
            case 13:
                d3bVar.h1();
                break;
            case 14:
                z99 y2 = d3bVar.W1.d[0].getImageReceiver().y();
                if (y2 != null && !y2.l0) {
                    y2.J(0, false, false);
                    y2.D(false);
                    break;
                }
                break;
            case 15:
                d3bVar.J1(d3bVar.w1());
                break;
            case 16:
                d3bVar.onBackPressed();
                break;
            case 17:
                d3bVar.a2();
                break;
            case 18:
                d3bVar.onBackPressed();
                break;
            case 19:
                d3bVar.Q1(true);
                break;
            case 20:
                d3bVar.dismiss();
                break;
            case 21:
                d3bVar.a2();
                break;
            case 22:
                if (view.getAlpha() >= 1.0f) {
                    l61 l61Var = d3bVar.b2;
                    l61Var.i(jh6.M0(2131749728, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new w0b(d3bVar, (byte) 6));
                    d3bVar.W1.i(3, jh6.M0(2131749720, null), jh6.M0(2131749721, null), null);
                    d3bVar.x2(3, true, null);
                    break;
                }
                break;
            case 23:
                if (!d3bVar.b2.R && d3bVar.d1()) {
                    d25 d25Var = d3bVar.e2;
                    if (d25Var == null || !d25Var.isShowing()) {
                        if (q08.p(d3bVar.x1()) && !li7.s1(d3bVar.a).n4.w0.f) {
                            d3bVar.J1(d3bVar.w1());
                            break;
                        } else {
                            b25 b25Var = new b25();
                            b25Var.a = jh6.M0(2131749691, null);
                            b25Var.e = new y0b(d3bVar, r1, b3);
                            Context context = d3bVar.getContext();
                            int i = d3bVar.a;
                            d25 d25Var2 = new d25(context, i, false, zk0.a(i).b(), null, b25Var, d3bVar.H0);
                            d25[] d25VarArr = {d25Var2};
                            d3bVar.e2 = d25Var2;
                            d25Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 24:
                if (!d3bVar.b2.R) {
                    d3bVar.q2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 25:
                final TL_stars.TL_starGiftUnique x13 = d3bVar.x1();
                if (x13 != null && !TextUtils.isEmpty(x13.slug)) {
                    final boolean z6 = x13.host_id == null;
                    if (d3bVar.u3 == null) {
                        d3bVar.u3 = Boolean.valueOf(!z6);
                    }
                    d3bVar.o2(x13, z6);
                    final int i2 = d3bVar.t3 + 1;
                    d3bVar.t3 = i2;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? li7.s1(d3bVar.a).j1(djc.h(d3bVar.a).e()) : null;
                    displaystargift.slug = x13.slug;
                    ConnectionsManager.getInstance(d3bVar.a).sendRequestTyped(displaystargift, new sc(b3), new qkc() { // from class: rza
                        @Override // qkc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            d3b d3bVar2 = d3b.this;
                            if (z7) {
                                d3bVar2.u3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i2 != d3bVar2.t3) {
                                return;
                            }
                            d3bVar2.o2(x13, d3bVar2.u3.booleanValue());
                            d3bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 26:
                String r1 = d3bVar.r1();
                TL_stars.TL_starGiftUnique x14 = d3bVar.x1();
                d3bVar.P1.getLocationInWindow(new int[2]);
                uz5 I = uz5.I(d3bVar.P1, d3bVar.H0, view);
                boolean z7 = (d3bVar.x1() == null || !d3b.D1(d3bVar.a, fi3.n(d3bVar.x1().owner_id)) || !(d3bVar.A2 instanceof f5b) || d3bVar.z2 == null || d3bVar.q1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = d3bVar.z2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, jh6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750030 : 2131749825, null), new nza(d3bVar, b2), z7);
                I.l(R.drawable.outline_craft, jh6.M0(2131749742, null), new nza(d3bVar, (byte) 24), d3bVar.a1());
                I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 25), (d3bVar.x1() == null || !d3b.D1(d3bVar.a, fi3.n(d3bVar.x1().owner_id)) || d3bVar.x1().resell_amount == null || q08.A(d3bVar.x1())) ? false : true);
                I.l(R.drawable.msg_link, jh6.M0(2131751721, null), new xza(d3bVar, r1, (byte) 5), r1 != null);
                I.l(R.drawable.msg_share, jh6.M0(2131745109, null), new nza(d3bVar, (byte) 26), r1 != null);
                if (d3bVar.d3 == null) {
                    int i3 = d3bVar.a;
                    TL_stars.TL_starGiftUnique x15 = d3bVar.x1();
                    boolean z8 = (d3bVar.a3 == null && !d3bVar.B1(d3bVar.x1()) && ((x12 = d3bVar.x1()) == null || (peer = x12.host_id) == null || fi3.n(peer) != djc.h(d3bVar.a).e())) ? false : true;
                    HashMap hashMap = b08.a;
                    if (x15 != null && !TextUtils.isEmpty(x15.gift_address) && !TextUtils.isEmpty(x15.owner_address) && !TextUtils.isEmpty(x15.slug) && !z8) {
                        j = 0;
                        if (x15.offer_min_amount > 0 && (((arrayList = x15.resell_amount) == null || arrayList.isEmpty()) && li7.s1(i3).n4.w0.f)) {
                            long n2 = fi3.n(x15.owner_id);
                            if ((n2 == 0 || n2 != djc.h(i3).e()) && (TextUtils.isEmpty(x15.owner_address) || (y = c.D(i3).y()) == null || !c.b(x15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 27), z);
                                if (d3bVar.d3 == null) {
                                    HashMap hashMap2 = b08.a;
                                    if (x14 != null && TextUtils.isEmpty(x14.owner_address) && x14.offer_min_stars > 0 && x14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 28), z2);
                                        x1 = d3bVar.x1();
                                        if (x1 != null && x1.theme_available) {
                                            n = fi3.n(x1.owner_id);
                                            long n3 = fi3.n(x1.host_id);
                                            if ((n > j && d3b.D1(d3bVar.a, n)) || (n3 > j && d3b.D1(d3bVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                                                boolean z9 = d3bVar.a3 != null && d3bVar.y2 && d3bVar.z2 != null && d3b.C1(d3bVar.a, d3bVar.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = d3bVar.z2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                                                if (d3bVar.a3 == null) {
                                                    if (d3bVar.q1() != null) {
                                                        ca7 ca7Var = d3bVar.B2;
                                                        if (ca7Var != null && (message = ca7Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = d3b.D1(d3bVar.a, fi3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !q08.p(x14)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                                                            I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                                                            I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                                                            I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                                                            I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                                                            d3bVar.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = d3bVar.z2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = d3b.D1(d3bVar.a, fi3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                                                    I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                                                    I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                                                    I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                                                    I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                                                    d3bVar.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = d3bVar.D2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                                I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                                I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                                I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                                d3bVar.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                                        if (d3bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = d3bVar.z2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                                        if (d3bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                        I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                        I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                        I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                        d3bVar.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 28), z2);
                                x1 = d3bVar.x1();
                                if (x1 != null) {
                                    n = fi3.n(x1.owner_id);
                                    long n32 = fi3.n(x1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                                        if (d3bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = d3bVar.z2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                                        if (d3bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                        I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                        I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                        I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                        d3bVar.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                                    if (d3bVar.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = d3bVar.z2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                                    if (d3bVar.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                    I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                    I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                    I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                    I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                    I.t = false;
                                    I.q0 = true;
                                    I.s = (short) 0;
                                    I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                    d3bVar.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                                if (d3bVar.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = d3bVar.z2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                                if (d3bVar.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                                I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                                I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                                I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                                I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                                d3bVar.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 27), z);
                        if (d3bVar.d3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 28), z2);
                        x1 = d3bVar.x1();
                        if (x1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                        if (d3bVar.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = d3bVar.z2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                        if (d3bVar.a3 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                        I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                        I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                        I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                        I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                        I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                        d3bVar.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 27), z);
                if (d3bVar.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, jh6.M0(2131749611, null), new nza(d3bVar, (byte) 28), z2);
                x1 = d3bVar.x1();
                if (x1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, jh6.M0(2131749343, null), new nza(d3bVar, (byte) 29), z3);
                if (d3bVar.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = d3bVar.z2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, jh6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749921 : 2131750141, null), new nza(d3bVar, (byte) 11), z9);
                if (d3bVar.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new x0b(d3bVar, b3), z4);
                I.l(R.drawable.menu_transfer, jh6.M0(2131749859, null), new nza(d3bVar, (byte) 18), d3bVar.a3 == null || (d3bVar.d3 == null && (d3bVar.v2(x14) || d3bVar.E1(x14))));
                I.l(R.drawable.menu_feature_paid, jh6.M0(2131749462, null), new nza(d3bVar, (byte) 19), (d3bVar.c1() || q08.p(x14)) ? false : true);
                I.l(R.drawable.menu_edit_price, jh6.M0(2131750217, null), new nza(d3bVar, (byte) 20), !d3bVar.c1() && q08.p(x14));
                I.l(R.drawable.msg_delete, jh6.M0(2131750387, null), new nza(d3bVar, (byte) 21), !d3bVar.c1() && q08.p(x14));
                I.l(R.drawable.msg_view_file, jh6.M0(2131749787, null), new nza(d3bVar, (byte) 22), (d3bVar.z2 == null || d3bVar.m1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new nza(d3bVar, (byte) 23), jh6.M0(2131750171, null), d3bVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + d3bVar.s0, -am.M(2.0f));
                d3bVar.w0(view, I, false);
                break;
            case 27:
                d3bVar.Q1(true);
                break;
            case 28:
                if (!d3bVar.u2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (d3bVar.a3 != null || !d3bVar.v2(d3bVar.x1())) {
                            d3bVar.X1();
                            break;
                        } else {
                            d3bVar.c2();
                            break;
                        }
                    } else {
                        d3bVar.e1();
                        break;
                    }
                }
                break;
            default:
                d3bVar.P1();
                break;
        }
    }
}
