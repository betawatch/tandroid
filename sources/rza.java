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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ rza(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x03f6, code lost:
    
        if (r2 != null) goto L222;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique v1;
        int[] iArr;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique v12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = 19;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                this.b.H1();
                break;
            case 1:
                this.b.onBackPressed();
                break;
            case 2:
                t2b t2bVar = this.b.G2;
                t2bVar.h.e();
                t2bVar.i.e();
                t2bVar.j.e();
                t2bVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                h3b h3bVar = this.b;
                yyc yycVar = h3bVar.Z2;
                if (yycVar != null) {
                    h3bVar.dismiss();
                    bm.g3(new jea(yycVar, b), 250L);
                    break;
                }
                break;
            case 5:
                this.b.a2();
                break;
            case 6:
                this.b.M1();
                break;
            case 7:
                h3b h3bVar2 = this.b;
                if (h3bVar2.v1() != null && h3bVar2.v1().host_id != null) {
                    h3bVar2.N1();
                    break;
                } else {
                    lu2.u(null, 2131749772, h3bVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                h3b h3bVar3 = this.b;
                h3bVar3.Q2 = true;
                h3bVar3.w2(false);
                break;
            case 9:
                h3b h3bVar4 = this.b;
                h3bVar4.Q2 = true;
                h3bVar4.w2(false);
                break;
            case 10:
                this.b.g1();
                break;
            case 11:
                ia9 y2 = this.b.W1.d[0].getImageReceiver().y();
                if (y2 != null && !y2.l0) {
                    y2.J(0, false, false);
                    y2.D(false);
                    break;
                }
                break;
            case 12:
                this.b.H1();
                break;
            case 13:
                this.b.onBackPressed();
                break;
            case 14:
                this.b.onBackPressed();
                break;
            case 15:
                this.b.Y1();
                break;
            case 16:
                this.b.onBackPressed();
                break;
            case 17:
                this.b.O1(true);
                break;
            case 18:
                this.b.dismiss();
                break;
            case 19:
                this.b.Y1();
                break;
            case 20:
                h3b h3bVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    l61 l61Var = h3bVar5.b2;
                    l61Var.i(kh6.M0(2131749727, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new j1b(h3bVar5, (byte) 3));
                    h3bVar5.W1.i(3, kh6.M0(2131749719, null), kh6.M0(2131749720, null), null);
                    h3bVar5.v2(3, true, null);
                    break;
                }
                break;
            case 21:
                h3b h3bVar6 = this.b;
                if (!h3bVar6.b2.R) {
                    h3bVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 22:
                final h3b h3bVar7 = this.b;
                final TL_stars.TL_starGiftUnique v13 = h3bVar7.v1();
                if (v13 != null && !TextUtils.isEmpty(v13.slug)) {
                    final boolean z6 = v13.host_id == null;
                    if (h3bVar7.r3 == null) {
                        h3bVar7.r3 = Boolean.valueOf(!z6);
                    }
                    h3bVar7.m2(v13, z6);
                    final int i3 = h3bVar7.q3 + 1;
                    h3bVar7.q3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? xi7.s1(h3bVar7.a).j1(njc.h(h3bVar7.a).e()) : null;
                    displaystargift.slug = v13.slug;
                    ConnectionsManager.getInstance(h3bVar7.a).sendRequestTyped(displaystargift, new tc((byte) 0), new zkc() { // from class: xza
                        @Override // zkc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            h3b h3bVar8 = h3b.this;
                            if (z7) {
                                h3bVar8.r3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i3 != h3bVar8.q3) {
                                return;
                            }
                            h3bVar8.m2(v13, h3bVar8.r3.booleanValue());
                            h3bVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 23:
                h3b h3bVar8 = this.b;
                String q1 = h3bVar8.q1();
                TL_stars.TL_starGiftUnique v14 = h3bVar8.v1();
                int[] iArr2 = new int[2];
                h3bVar8.P1.getLocationInWindow(iArr2);
                wz5 I = wz5.I(h3bVar8.P1, h3bVar8.H0, view);
                boolean z7 = (h3bVar8.v1() == null || !h3b.B1(h3bVar8.a, gi3.n(h3bVar8.v1().owner_id)) || !(h3bVar8.x2 instanceof j5b) || h3bVar8.w2 == null || h3bVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = h3bVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, kh6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750029 : 2131749824, null), new tza(h3bVar8, (byte) 16), z7);
                I.l(R.drawable.outline_craft, kh6.M0(2131749741, null), new tza(h3bVar8, (byte) 23), h3bVar8.a1());
                I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, (byte) 24), (h3bVar8.v1() == null || !h3b.B1(h3bVar8.a, gi3.n(h3bVar8.v1().owner_id)) || h3bVar8.v1().resell_amount == null || b18.z(h3bVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, kh6.M0(2131751720, null), new c0b(h3bVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, kh6.M0(2131745123, null), new tza(h3bVar8, (byte) 25), q1 != null);
                if (h3bVar8.a3 == null) {
                    int i4 = h3bVar8.a;
                    TL_stars.TL_starGiftUnique v15 = h3bVar8.v1();
                    boolean z8 = (h3bVar8.X2 == null && !h3bVar8.z1(h3bVar8.v1()) && ((v12 = h3bVar8.v1()) == null || (peer = v12.host_id) == null || gi3.n(peer) != njc.h(h3bVar8.a).e())) ? false : true;
                    HashMap hashMap = o08.a;
                    if (v15 != null) {
                        j = 0;
                        if (!TextUtils.isEmpty(v15.gift_address) && !TextUtils.isEmpty(v15.owner_address) && !TextUtils.isEmpty(v15.slug) && !z8 && v15.offer_min_amount > 0 && (((arrayList = v15.resell_amount) == null || arrayList.isEmpty()) && xi7.s1(i4).n4.x0.f)) {
                            long n = gi3.n(v15.owner_id);
                            if ((n == 0 || n != njc.h(i4).e()) && (TextUtils.isEmpty(v15.owner_address) || (y = c.D(i4).y()) == null || !c.b(v15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 26), z);
                                if (h3bVar8.a3 == null) {
                                    HashMap hashMap2 = o08.a;
                                    if (v14 != null && TextUtils.isEmpty(v14.owner_address) && v14.offer_min_stars > 0 && v14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 27), z2);
                                        v1 = h3bVar8.v1();
                                        if (v1 == null && v1.theme_available) {
                                            long n2 = gi3.n(v1.owner_id);
                                            iArr = iArr2;
                                            long n3 = gi3.n(v1.host_id);
                                            if ((n2 > j && h3b.B1(h3bVar8.a, n2)) || (n3 > j && h3b.B1(h3bVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, kh6.M0(2131749351, null), new tza(h3bVar8, (byte) 28), z3);
                                                boolean z9 = h3bVar8.X2 != null && h3bVar8.v2 && h3bVar8.w2 != null && h3b.A1(h3bVar8.a, h3bVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = h3bVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, kh6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749920 : 2131750140, null), new tza(h3bVar8, (byte) 11), z9);
                                                if (h3bVar8.X2 == null) {
                                                    if (h3bVar8.p1() != null) {
                                                        pa7 pa7Var = h3bVar8.y2;
                                                        if (pa7Var != null && (message = pa7Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = h3b.B1(h3bVar8.a, gi3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !b18.o(v14)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                                                                            I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                                                                            I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                                                                            I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                                                                            I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                                                                            h3bVar8.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = h3bVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = h3b.B1(h3bVar8.a, gi3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                                                                    I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                                                                    I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                                                                    I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                                                                    I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                                                                    h3bVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = h3bVar8.A2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                                                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                                                I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                                                I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                                                I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                                                h3bVar8.w0(view, I, false);
                                            }
                                        } else {
                                            iArr = iArr2;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, kh6.M0(2131749351, null), new tza(h3bVar8, (byte) 28), z3);
                                        if (h3bVar8.X2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = h3bVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, kh6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749920 : 2131750140, null), new tza(h3bVar8, (byte) 11), z9);
                                        if (h3bVar8.X2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                                        I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                                        I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                                        I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                                        I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                                        h3bVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 27), z2);
                                v1 = h3bVar8.v1();
                                if (v1 == null) {
                                }
                                iArr = iArr2;
                                z3 = false;
                                I.l(R.drawable.msg_colors, kh6.M0(2131749351, null), new tza(h3bVar8, (byte) 28), z3);
                                if (h3bVar8.X2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = h3bVar8.w2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, kh6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749920 : 2131750140, null), new tza(h3bVar8, (byte) 11), z9);
                                if (h3bVar8.X2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                                I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                                I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                                I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                                I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                                h3bVar8.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 26), z);
                        if (h3bVar8.a3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 27), z2);
                        v1 = h3bVar8.v1();
                        if (v1 == null) {
                        }
                        iArr = iArr2;
                        z3 = false;
                        I.l(R.drawable.msg_colors, kh6.M0(2131749351, null), new tza(h3bVar8, (byte) 28), z3);
                        if (h3bVar8.X2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = h3bVar8.w2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, kh6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749920 : 2131750140, null), new tza(h3bVar8, (byte) 11), z9);
                        if (h3bVar8.X2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                        I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                        I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                        I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                        I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                        I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                        h3bVar8.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 26), z);
                if (h3bVar8.a3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, kh6.M0(2131749616, null), new tza(h3bVar8, (byte) 27), z2);
                v1 = h3bVar8.v1();
                if (v1 == null) {
                }
                iArr = iArr2;
                z3 = false;
                I.l(R.drawable.msg_colors, kh6.M0(2131749351, null), new tza(h3bVar8, (byte) 28), z3);
                if (h3bVar8.X2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = h3bVar8.w2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, kh6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749920 : 2131750140, null), new tza(h3bVar8, (byte) 11), z9);
                if (h3bVar8.X2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 29), z4);
                I.l(R.drawable.menu_transfer, kh6.M0(2131749858, null), new tza(h3bVar8, (byte) 17), h3bVar8.X2 == null || (h3bVar8.a3 == null && (h3bVar8.t2(v14) || h3bVar8.C1(v14))));
                I.l(R.drawable.menu_feature_paid, kh6.M0(2131749470, null), new tza(h3bVar8, (byte) 18), (h3bVar8.c1() || b18.o(v14)) ? false : true);
                I.l(R.drawable.menu_edit_price, kh6.M0(2131750216, null), new tza(h3bVar8, b), !h3bVar8.c1() && b18.o(v14));
                I.l(R.drawable.msg_delete, kh6.M0(2131750386, null), new tza(h3bVar8, (byte) 20), !h3bVar8.c1() && b18.o(v14));
                I.l(R.drawable.msg_view_file, kh6.M0(2131749786, null), new tza(h3bVar8, (byte) 21), (h3bVar8.w2 == null || h3bVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new tza(h3bVar8, (byte) 22), kh6.M0(2131750170, null), h3bVar8.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(iArr[0] + h3bVar8.s0, -bm.M(2.0f));
                h3bVar8.w0(view, I, false);
                break;
            case 24:
                this.b.O1(true);
                break;
            case 25:
                h3b h3bVar9 = this.b;
                if (!h3bVar9.s2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (h3bVar9.X2 != null || !h3bVar9.t2(h3bVar9.v1())) {
                            h3bVar9.V1();
                            break;
                        } else {
                            h3bVar9.a2();
                            break;
                        }
                    } else {
                        h3bVar9.d1();
                        break;
                    }
                }
                break;
            case 26:
                this.b.N1();
                break;
            case 27:
                this.b.I1();
                break;
            case 28:
                h3b h3bVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = h3bVar10.v1();
                if (b18.z(v16)) {
                    if (!h3bVar10.c1()) {
                        b18.u(h3bVar10.getContext(), h3bVar10.a, h3bVar10.H0, h3bVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!b18.o(v16)) {
                        h3bVar10.R1();
                        break;
                    } else {
                        h3bVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    h3bVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = h3bVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar10.H0, h3bVar10.getContext());
                            alertDialog$Builder.a.S = kh6.a0(null, null, 2131749826, h3bVar10.n1());
                            alertDialog$Builder.a.U = kh6.M0(2131749827, null);
                            alertDialog$Builder.j(kh6.M0(2131750386, null), new e1b(h3bVar10, v17, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 0));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            pa7 pa7Var2 = h3bVar10.y2;
                            if (pa7Var2 != null && (message3 = pa7Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(h3bVar10.a).getCurrentTime()) {
                                        y7b.j1(h3bVar10.getContext(), h3bVar10.a, null, new f1b(h3bVar10, v17, objArr == true ? 1 : 0), h3bVar10.H0);
                                        break;
                                    } else {
                                        Context context = h3bVar10.getContext();
                                        pa7 pa7Var3 = h3bVar10.y2;
                                        if (pa7Var3 != null && (message2 = pa7Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                h3bVar10.r2(i2 - ConnectionsManager.getInstance(h3bVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = h3bVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        h3bVar10.r2(i2 - ConnectionsManager.getInstance(h3bVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = h3bVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(h3bVar10.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            default:
                this.b.L1();
                break;
        }
    }
}
