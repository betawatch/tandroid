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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ tta(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x0431, code lost:
    
        if (r0.I1(r2) == false) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03f0, code lost:
    
        if (r2 != null) goto L224;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique B1;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z5;
        boolean z6;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        TLRPC.Message message;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String x;
        TL_stars.TL_starGiftUnique B12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        final kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.N1();
                break;
            case 1:
                kxaVar.onBackPressed();
                break;
            case 2:
                wwa wwaVar = kxaVar.K2;
                wwaVar.h.e();
                wwaVar.i.e();
                wwaVar.j.e();
                wwaVar.k.e();
                break;
            case 3:
                kxaVar.S1();
                break;
            case 4:
                ysc yscVar = kxaVar.c3;
                if (yscVar != null) {
                    kxaVar.dismiss();
                    gl.e3(new epa((Object) yscVar, (byte) 4), 250L);
                    break;
                }
                break;
            case 5:
                kxaVar.g2();
                break;
            case 6:
                kxaVar.S1();
                break;
            case 7:
                if (kxaVar.B1() != null && kxaVar.B1().host_id != null) {
                    kxaVar.T1();
                    break;
                } else {
                    ks2.v(null, 2131749770, kxaVar.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                kxaVar.T2 = true;
                kxaVar.B2(false);
                break;
            case 9:
                kxaVar.T2 = true;
                kxaVar.B2(false);
                break;
            case 10:
                kxaVar.onBackPressed();
                break;
            case 11:
                kxaVar.m1();
                break;
            case 12:
                kxaVar.N1();
                break;
            case 13:
                kxaVar.onBackPressed();
                break;
            case 14:
                kxaVar.e2();
                break;
            case 15:
                kxaVar.onBackPressed();
                break;
            case 16:
                kxaVar.U1(true);
                break;
            case 17:
                kxaVar.dismiss();
                break;
            case 18:
                kxaVar.e2();
                break;
            case 19:
                if (view.getAlpha() >= 1.0f) {
                    d51 d51Var = kxaVar.f2;
                    d51Var.i(sc6.M0(2131749725, null), true, true);
                    d51Var.g(null, true);
                    d51Var.setOnClickListener(new mva(kxaVar, (byte) 2));
                    kxaVar.a2.i(3, sc6.M0(2131749717, null), sc6.M0(2131749718, null), null);
                    kxaVar.A2(3, true, null);
                    break;
                }
                break;
            case 20:
                if (!kxaVar.f2.R) {
                    kxaVar.r2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final TL_stars.TL_starGiftUnique B13 = kxaVar.B1();
                if (B13 != null && !TextUtils.isEmpty(B13.slug)) {
                    final boolean z7 = B13.host_id == null;
                    if (kxaVar.u3 == null) {
                        kxaVar.u3 = Boolean.valueOf(!z7);
                    }
                    kxaVar.r2(B13, z7);
                    final int i3 = kxaVar.t3 + 1;
                    kxaVar.t3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? ce7.s1(kxaVar.a).j1(pdc.h(kxaVar.a).e()) : null;
                    displaystargift.slug = B13.slug;
                    ConnectionsManager.getInstance(kxaVar.a).sendRequestTyped(displaystargift, new hc(objArr == true ? 1 : 0), new zec() { // from class: zta
                        @Override // zec
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            kxa kxaVar2 = kxa.this;
                            if (z8) {
                                kxaVar2.u3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i3 != kxaVar2.t3) {
                                return;
                            }
                            kxaVar2.r2(B13, kxaVar2.u3.booleanValue());
                            kxaVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                String w1 = kxaVar.w1();
                TL_stars.TL_starGiftUnique B14 = kxaVar.B1();
                kxaVar.T1.getLocationInWindow(new int[2]);
                gv5 I = gv5.I(kxaVar.T1, kxaVar.J0, view);
                boolean z8 = (kxaVar.B1() == null || !kxa.H1(kxaVar.a, fg3.n(kxaVar.B1().owner_id)) || !(kxaVar.B2 instanceof nza) || kxaVar.A2 == null || kxaVar.v1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = kxaVar.A2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, sc6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new vta(kxaVar, (byte) 17), z8);
                I.l(R.drawable.outline_craft, sc6.M0(2131749739, null), new vta(kxaVar, (byte) 24), kxaVar.g1());
                I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 25), (kxaVar.B1() == null || !kxa.H1(kxaVar.a, fg3.n(kxaVar.B1().owner_id)) || kxaVar.B1().resell_amount == null || ev7.y(kxaVar.B1())) ? false : true);
                I.l(R.drawable.msg_link, sc6.M0(2131751719, null), new fua(kxaVar, w1, (byte) 5), w1 != null);
                I.l(R.drawable.msg_share, sc6.M0(2131745179, null), new vta(kxaVar, (byte) 26), w1 != null);
                if (kxaVar.d3 == null) {
                    int i4 = kxaVar.a;
                    TL_stars.TL_starGiftUnique B15 = kxaVar.B1();
                    Object[] objArr5 = (kxaVar.a3 == null && !kxaVar.F1(kxaVar.B1()) && ((B12 = kxaVar.B1()) == null || (peer = B12.host_id) == null || fg3.n(peer) != pdc.h(kxaVar.a).e())) ? false : true;
                    HashMap hashMap = qu7.a;
                    if (B15 != null) {
                        j = 0;
                        if (!TextUtils.isEmpty(B15.gift_address) && !TextUtils.isEmpty(B15.owner_address) && !TextUtils.isEmpty(B15.slug) && objArr5 == false && B15.offer_min_amount > 0 && (((arrayList = B15.resell_amount) == null || arrayList.isEmpty()) && ce7.s1(i4).l4.v0.f)) {
                            long n = fg3.n(B15.owner_id);
                            if ((n == 0 || n != pdc.h(i4).e()) && (TextUtils.isEmpty(B15.owner_address) || (x = c.C(i4).x()) == null || !c.b(B15.owner_address, x))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 27), z);
                                if (kxaVar.d3 == null) {
                                    HashMap hashMap2 = qu7.a;
                                    if (B14 != null && TextUtils.isEmpty(B14.owner_address) && B14.offer_min_stars > 0 && B14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 28), z2);
                                        B1 = kxaVar.B1();
                                        if (B1 == null && B1.theme_available) {
                                            long n2 = fg3.n(B1.owner_id);
                                            tL_starGiftUnique = B14;
                                            long n3 = fg3.n(B1.host_id);
                                            if ((n2 > j && kxa.H1(kxaVar.a, n2)) || (n3 > j && kxa.H1(kxaVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, sc6.M0(2131749359, null), new vta(kxaVar, (byte) 29), z3);
                                                boolean z9 = kxaVar.a3 != null && kxaVar.z2 && kxaVar.A2 != null && kxa.G1(kxaVar.a, kxaVar.S1);
                                                TL_stars.SavedStarGift savedStarGift2 = kxaVar.A2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, sc6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new vta(kxaVar, (byte) 12), z9);
                                                if (kxaVar.a3 == null) {
                                                    if (kxaVar.v1() != null) {
                                                        y57 y57Var = kxaVar.C2;
                                                        if (y57Var != null && (message = y57Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z6 = kxa.H1(kxaVar.a, fg3.n(tL_starGiftUnique3.owner_id));
                                                                        if (z6 && !ev7.n(tL_starGiftUnique)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                                                                            if (kxaVar.a3 == null) {
                                                                                if (kxaVar.d3 == null) {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                    if (!kxaVar.y2(tL_starGiftUnique2)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                }
                                                                                z5 = false;
                                                                                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                                                                I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                                                                I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                                                                I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                                                                I.t = false;
                                                                                I.j0 = true;
                                                                                I.s = (short) 0;
                                                                                I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                                                                kxaVar.C0(view, I, false);
                                                                                break;
                                                                            } else {
                                                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                                            }
                                                                            z5 = true;
                                                                            I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                                                            I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                                                            I.t = false;
                                                                            I.j0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                                                            kxaVar.C0(view, I, false);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = kxaVar.A2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z6 = kxa.H1(kxaVar.a, fg3.n(tL_starGiftUnique3.owner_id));
                                                                if (z6) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                                                                    if (kxaVar.a3 == null) {
                                                                    }
                                                                    z5 = true;
                                                                    I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                                                    I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                                                    I.t = false;
                                                                    I.j0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                                                    kxaVar.C0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique3 = kxaVar.E2;
                                                        break;
                                                    }
                                                    z6 = false;
                                                    if (z6) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                                                if (kxaVar.a3 == null) {
                                                }
                                                z5 = true;
                                                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                                I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                                I.t = false;
                                                I.j0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                                kxaVar.C0(view, I, false);
                                            }
                                        } else {
                                            tL_starGiftUnique = B14;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, sc6.M0(2131749359, null), new vta(kxaVar, (byte) 29), z3);
                                        if (kxaVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = kxaVar.A2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, sc6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new vta(kxaVar, (byte) 12), z9);
                                        if (kxaVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                                        if (kxaVar.a3 == null) {
                                        }
                                        z5 = true;
                                        I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                        I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                        I.t = false;
                                        I.j0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                        kxaVar.C0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 28), z2);
                                B1 = kxaVar.B1();
                                if (B1 == null) {
                                }
                                tL_starGiftUnique = B14;
                                z3 = false;
                                I.l(R.drawable.msg_colors, sc6.M0(2131749359, null), new vta(kxaVar, (byte) 29), z3);
                                if (kxaVar.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = kxaVar.A2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, sc6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new vta(kxaVar, (byte) 12), z9);
                                if (kxaVar.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                                if (kxaVar.a3 == null) {
                                }
                                z5 = true;
                                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                                I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                                I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                                kxaVar.C0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 27), z);
                        if (kxaVar.d3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 28), z2);
                        B1 = kxaVar.B1();
                        if (B1 == null) {
                        }
                        tL_starGiftUnique = B14;
                        z3 = false;
                        I.l(R.drawable.msg_colors, sc6.M0(2131749359, null), new vta(kxaVar, (byte) 29), z3);
                        if (kxaVar.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = kxaVar.A2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, sc6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new vta(kxaVar, (byte) 12), z9);
                        if (kxaVar.a3 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                        if (kxaVar.a3 == null) {
                        }
                        z5 = true;
                        I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                        I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                        I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                        kxaVar.C0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 27), z);
                if (kxaVar.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, sc6.M0(2131749624, null), new vta(kxaVar, (byte) 28), z2);
                B1 = kxaVar.B1();
                if (B1 == null) {
                }
                tL_starGiftUnique = B14;
                z3 = false;
                I.l(R.drawable.msg_colors, sc6.M0(2131749359, null), new vta(kxaVar, (byte) 29), z3);
                if (kxaVar.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = kxaVar.A2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, sc6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new vta(kxaVar, (byte) 12), z9);
                if (kxaVar.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new gva(kxaVar, objArr2 == true ? 1 : 0), z4);
                if (kxaVar.a3 == null) {
                }
                z5 = true;
                I.l(R.drawable.menu_transfer, sc6.M0(2131749856, null), new vta(kxaVar, (byte) 18), z5);
                I.l(R.drawable.menu_feature_paid, sc6.M0(2131749478, null), new vta(kxaVar, (byte) 19), (kxaVar.i1() || ev7.n(tL_starGiftUnique2)) ? false : true);
                I.l(R.drawable.menu_edit_price, sc6.M0(2131750215, null), new vta(kxaVar, (byte) 20), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_delete, sc6.M0(2131750385, null), new vta(kxaVar, (byte) 21), !kxaVar.i1() && ev7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_view_file, sc6.M0(2131749784, null), new vta(kxaVar, (byte) 22), (kxaVar.A2 == null || kxaVar.r1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new vta(kxaVar, (byte) 23), sc6.M0(2131750169, null), kxaVar.h1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + kxaVar.u0, -gl.M(2.0f));
                kxaVar.C0(view, I, false);
                break;
            case 23:
                kxaVar.U1(true);
                break;
            case 24:
                if (!kxaVar.x2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (kxaVar.a3 != null || !kxaVar.y2(kxaVar.B1())) {
                            kxaVar.b2();
                            break;
                        } else {
                            kxaVar.g2();
                            break;
                        }
                    } else {
                        kxaVar.j1();
                        break;
                    }
                }
                break;
            case 25:
                kxaVar.T1();
                break;
            case 26:
                kxaVar.O1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique B16 = kxaVar.B1();
                if (ev7.y(B16)) {
                    if (!kxaVar.i1()) {
                        ev7.t(kxaVar.getContext(), kxaVar.a, kxaVar.J0, kxaVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B16.fixed_sale));
                        break;
                    } else if (!ev7.n(B16)) {
                        kxaVar.X1();
                        break;
                    } else {
                        kxaVar.Y1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    kxaVar.j1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique B17 = kxaVar.B1();
                    if (B17 != null) {
                        if (B17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                            alertDialog$Builder.a.S = sc6.a0(null, null, 2131749824, kxaVar.t1());
                            alertDialog$Builder.a.U = sc6.M0(2131749825, null);
                            alertDialog$Builder.j(sc6.M0(2131750385, null), new hva(kxaVar, B17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 16));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            y57 y57Var2 = kxaVar.C2;
                            if (y57Var2 != null && (message3 = y57Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(kxaVar.a).getCurrentTime()) {
                                        b2b.i1(kxaVar.getContext(), kxaVar.a, null, new iva(kxaVar, B17, objArr3 == true ? 1 : 0), kxaVar.J0);
                                        break;
                                    } else {
                                        Context context = kxaVar.getContext();
                                        y57 y57Var3 = kxaVar.C2;
                                        if (y57Var3 != null && (message2 = y57Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                kxaVar.w2(i2 - ConnectionsManager.getInstance(kxaVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = kxaVar.A2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        kxaVar.w2(i2 - ConnectionsManager.getInstance(kxaVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = kxaVar.A2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(kxaVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 28:
                kxaVar.R1();
                break;
            default:
                kxaVar.e2();
                break;
        }
    }
}
