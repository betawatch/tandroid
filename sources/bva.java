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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ bva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x03f4, code lost:
    
        if (r2 != null) goto L222;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique B1;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        long n;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique B12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = 5;
        byte b2 = 27;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                this.b.N1();
                break;
            case 1:
                this.b.onBackPressed();
                break;
            case 2:
                eya eyaVar = this.b.K2;
                eyaVar.h.e();
                eyaVar.i.e();
                eyaVar.j.e();
                eyaVar.k.e();
                break;
            case 3:
                this.b.S1();
                break;
            case 4:
                sya syaVar = this.b;
                juc jucVar = syaVar.c3;
                if (jucVar != null) {
                    syaVar.dismiss();
                    hl.e3(new lqa(jucVar, b), 250L);
                    break;
                }
                break;
            case 5:
                this.b.g2();
                break;
            case 6:
                this.b.S1();
                break;
            case 7:
                sya syaVar2 = this.b;
                if (syaVar2.B1() != null && syaVar2.B1().host_id != null) {
                    syaVar2.T1();
                    break;
                } else {
                    ls2.u(null, 2131749770, syaVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                sya syaVar3 = this.b;
                syaVar3.T2 = true;
                syaVar3.B2(false);
                break;
            case 9:
                sya syaVar4 = this.b;
                syaVar4.T2 = true;
                syaVar4.B2(false);
                break;
            case 10:
                this.b.onBackPressed();
                break;
            case 11:
                this.b.m1();
                break;
            case 12:
                this.b.N1();
                break;
            case 13:
                this.b.onBackPressed();
                break;
            case 14:
                this.b.e2();
                break;
            case 15:
                this.b.onBackPressed();
                break;
            case 16:
                this.b.U1(true);
                break;
            case 17:
                this.b.dismiss();
                break;
            case 18:
                this.b.e2();
                break;
            case 19:
                sya syaVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    d51 d51Var = syaVar5.f2;
                    d51Var.i(xd6.M0(2131749725, null), true, true);
                    d51Var.g(null, true);
                    d51Var.setOnClickListener(new uwa(syaVar5, (byte) 2));
                    syaVar5.a2.i(3, xd6.M0(2131749717, null), xd6.M0(2131749718, null), null);
                    syaVar5.A2(3, true, null);
                    break;
                }
                break;
            case 20:
                sya syaVar6 = this.b;
                if (!syaVar6.f2.R) {
                    syaVar6.r2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final sya syaVar7 = this.b;
                final TL_stars.TL_starGiftUnique B13 = syaVar7.B1();
                if (B13 != null && !TextUtils.isEmpty(B13.slug)) {
                    final boolean z6 = B13.host_id == null;
                    if (syaVar7.u3 == null) {
                        syaVar7.u3 = Boolean.valueOf(!z6);
                    }
                    syaVar7.r2(B13, z6);
                    final int i3 = syaVar7.t3 + 1;
                    syaVar7.t3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? ef7.s1(syaVar7.a).j1(wec.h(syaVar7.a).e()) : null;
                    displaystargift.slug = B13.slug;
                    ConnectionsManager.getInstance(syaVar7.a).sendRequestTyped(displaystargift, new ic(objArr == true ? 1 : 0), new ggc() { // from class: hva
                        @Override // ggc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            sya syaVar8 = sya.this;
                            if (z7) {
                                syaVar8.u3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i3 != syaVar8.t3) {
                                return;
                            }
                            syaVar8.r2(B13, syaVar8.u3.booleanValue());
                            syaVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                sya syaVar8 = this.b;
                String w1 = syaVar8.w1();
                TL_stars.TL_starGiftUnique B14 = syaVar8.B1();
                syaVar8.T1.getLocationInWindow(new int[2]);
                jw5 I = jw5.I(syaVar8.T1, syaVar8.J0, view);
                boolean z7 = (syaVar8.B1() == null || !sya.H1(syaVar8.a, ig3.n(syaVar8.B1().owner_id)) || !(syaVar8.B2 instanceof v0b) || syaVar8.A2 == null || syaVar8.v1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = syaVar8.A2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, xd6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new dva(syaVar8, (byte) 17), z7);
                I.l(R.drawable.outline_craft, xd6.M0(2131749739, null), new dva(syaVar8, (byte) 24), syaVar8.g1());
                I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 25), (syaVar8.B1() == null || !sya.H1(syaVar8.a, ig3.n(syaVar8.B1().owner_id)) || syaVar8.B1().resell_amount == null || lw7.y(syaVar8.B1())) ? false : true);
                I.l(R.drawable.msg_link, xd6.M0(2131751719, null), new nva(syaVar8, w1, b), w1 != null);
                I.l(R.drawable.msg_share, xd6.M0(2131745179, null), new dva(syaVar8, (byte) 26), w1 != null);
                if (syaVar8.d3 == null) {
                    int i4 = syaVar8.a;
                    TL_stars.TL_starGiftUnique B15 = syaVar8.B1();
                    boolean z8 = (syaVar8.a3 == null && !syaVar8.F1(syaVar8.B1()) && ((B12 = syaVar8.B1()) == null || (peer = B12.host_id) == null || ig3.n(peer) != wec.h(syaVar8.a).e())) ? false : true;
                    HashMap hashMap = yv7.a;
                    if (B15 != null && !TextUtils.isEmpty(B15.gift_address) && !TextUtils.isEmpty(B15.owner_address) && !TextUtils.isEmpty(B15.slug) && !z8 && B15.offer_min_amount > 0 && (((arrayList = B15.resell_amount) == null || arrayList.isEmpty()) && ef7.s1(i4).l4.v0.f)) {
                        long n2 = ig3.n(B15.owner_id);
                        if ((n2 == 0 || n2 != wec.h(i4).e()) && (TextUtils.isEmpty(B15.owner_address) || (y = c.D(i4).y()) == null || !c.b(B15.owner_address, y))) {
                            z = true;
                            I.l(R.drawable.input_suggest_paid_24, xd6.M0(2131749624, null), new dva(syaVar8, b2), z);
                            if (syaVar8.d3 == null) {
                                HashMap hashMap2 = yv7.a;
                                if (B14 != null && TextUtils.isEmpty(B14.owner_address) && B14.offer_min_stars > 0 && B14.owner_id != null) {
                                    z2 = true;
                                    I.l(R.drawable.input_suggest_paid_24, xd6.M0(2131749624, null), new dva(syaVar8, (byte) 28), z2);
                                    B1 = syaVar8.B1();
                                    if (B1 != null && B1.theme_available) {
                                        n = ig3.n(B1.owner_id);
                                        long n3 = ig3.n(B1.host_id);
                                        if ((n > 0 && sya.H1(syaVar8.a, n)) || (n3 > 0 && sya.H1(syaVar8.a, n3))) {
                                            z3 = true;
                                            I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                                            boolean z9 = syaVar8.a3 != null && syaVar8.z2 && syaVar8.A2 != null && sya.G1(syaVar8.a, syaVar8.S1);
                                            TL_stars.SavedStarGift savedStarGift2 = syaVar8.A2;
                                            I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                                            if (syaVar8.a3 == null) {
                                                if (syaVar8.v1() != null) {
                                                    a77 a77Var = syaVar8.C2;
                                                    if (a77Var != null && (message = a77Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                            if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                    z5 = sya.H1(syaVar8.a, ig3.n(tL_starGiftUnique.owner_id));
                                                                    if (z5 && !lw7.n(B14)) {
                                                                        z4 = true;
                                                                        I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                                                        I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                                                        I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                                                        I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                                                        I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                                                        I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                                                        I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                                                        I.t = false;
                                                                        I.j0 = true;
                                                                        I.s = (short) 0;
                                                                        I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                                                        syaVar8.C0(view, I, false);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    TL_stars.SavedStarGift savedStarGift3 = syaVar8.A2;
                                                    if (savedStarGift3 != null) {
                                                        TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                            z5 = sya.H1(syaVar8.a, ig3.n(tL_starGiftUnique.owner_id));
                                                            if (z5) {
                                                                z4 = true;
                                                                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                                                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                                                I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                                                I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                                                I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                                                I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                                                I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                                                I.t = false;
                                                                I.j0 = true;
                                                                I.s = (short) 0;
                                                                I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                                                syaVar8.C0(view, I, false);
                                                            }
                                                        }
                                                    }
                                                    tL_starGiftUnique = syaVar8.E2;
                                                    break;
                                                }
                                                z5 = false;
                                                if (z5) {
                                                }
                                            }
                                            z4 = false;
                                            I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                            I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                            I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                            I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                            I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                            I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                            I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                            I.t = false;
                                            I.j0 = true;
                                            I.s = (short) 0;
                                            I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                            syaVar8.C0(view, I, false);
                                        }
                                    }
                                    z3 = false;
                                    I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                                    if (syaVar8.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift22 = syaVar8.A2;
                                    I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                                    if (syaVar8.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                    I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                    I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                    I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                    I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                    I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                    I.t = false;
                                    I.j0 = true;
                                    I.s = (short) 0;
                                    I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                    syaVar8.C0(view, I, false);
                                }
                            }
                            z2 = false;
                            I.l(R.drawable.input_suggest_paid_24, xd6.M0(2131749624, null), new dva(syaVar8, (byte) 28), z2);
                            B1 = syaVar8.B1();
                            if (B1 != null) {
                                n = ig3.n(B1.owner_id);
                                long n32 = ig3.n(B1.host_id);
                                if (n > 0) {
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                                    if (syaVar8.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift222 = syaVar8.A2;
                                    I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                                    if (syaVar8.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                    I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                    I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                    I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                    I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                    I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                    I.t = false;
                                    I.j0 = true;
                                    I.s = (short) 0;
                                    I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                    syaVar8.C0(view, I, false);
                                }
                                z3 = true;
                                I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                                if (syaVar8.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift2222 = syaVar8.A2;
                                I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                                if (syaVar8.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                                I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                                I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                                I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                                I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                                I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                                syaVar8.C0(view, I, false);
                            }
                            z3 = false;
                            I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                            if (syaVar8.a3 != null) {
                            }
                            TL_stars.SavedStarGift savedStarGift22222 = syaVar8.A2;
                            I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                            if (syaVar8.a3 == null) {
                            }
                            z4 = false;
                            I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                            I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                            I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                            I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                            I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                            I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                            I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                            I.t = false;
                            I.j0 = true;
                            I.s = (short) 0;
                            I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                            syaVar8.C0(view, I, false);
                        }
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, xd6.M0(2131749624, null), new dva(syaVar8, b2), z);
                if (syaVar8.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, xd6.M0(2131749624, null), new dva(syaVar8, (byte) 28), z2);
                B1 = syaVar8.B1();
                if (B1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, xd6.M0(2131749359, null), new dva(syaVar8, (byte) 29), z3);
                if (syaVar8.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222222 = syaVar8.A2;
                I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, xd6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749918 : 2131750139, null), new dva(syaVar8, (byte) 12), z9);
                if (syaVar8.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new owa(syaVar8, objArr2 == true ? 1 : 0), z4);
                I.l(R.drawable.menu_transfer, xd6.M0(2131749856, null), new dva(syaVar8, (byte) 18), syaVar8.a3 == null || (syaVar8.d3 == null && (syaVar8.y2(B14) || syaVar8.I1(B14))));
                I.l(R.drawable.menu_feature_paid, xd6.M0(2131749478, null), new dva(syaVar8, (byte) 19), (syaVar8.i1() || lw7.n(B14)) ? false : true);
                I.l(R.drawable.menu_edit_price, xd6.M0(2131750215, null), new dva(syaVar8, (byte) 20), !syaVar8.i1() && lw7.n(B14));
                I.l(R.drawable.msg_delete, xd6.M0(2131750385, null), new dva(syaVar8, (byte) 21), !syaVar8.i1() && lw7.n(B14));
                I.l(R.drawable.msg_view_file, xd6.M0(2131749784, null), new dva(syaVar8, (byte) 22), (syaVar8.A2 == null || syaVar8.r1() == 0) ? false : true);
                I.m(R.drawable.msg_delete, new dva(syaVar8, (byte) 23), xd6.M0(2131750169, null), syaVar8.h1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r4[0] + syaVar8.u0, -hl.M(2.0f));
                syaVar8.C0(view, I, false);
                break;
            case 23:
                this.b.U1(true);
                break;
            case 24:
                sya syaVar9 = this.b;
                if (!syaVar9.x2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (syaVar9.a3 != null || !syaVar9.y2(syaVar9.B1())) {
                            syaVar9.b2();
                            break;
                        } else {
                            syaVar9.g2();
                            break;
                        }
                    } else {
                        syaVar9.j1();
                        break;
                    }
                }
                break;
            case 25:
                this.b.T1();
                break;
            case 26:
                this.b.O1();
                break;
            case 27:
                sya syaVar10 = this.b;
                TL_stars.TL_starGiftUnique B16 = syaVar10.B1();
                if (lw7.y(B16)) {
                    if (!syaVar10.i1()) {
                        lw7.t(syaVar10.getContext(), syaVar10.a, syaVar10.J0, syaVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B16.fixed_sale));
                        break;
                    } else if (!lw7.n(B16)) {
                        syaVar10.X1();
                        break;
                    } else {
                        syaVar10.Y1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    syaVar10.j1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique B17 = syaVar10.B1();
                    if (B17 != null) {
                        if (B17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar10.J0, syaVar10.getContext());
                            alertDialog$Builder.a.S = xd6.a0(null, null, 2131749824, syaVar10.t1());
                            alertDialog$Builder.a.U = xd6.M0(2131749825, null);
                            alertDialog$Builder.j(xd6.M0(2131750385, null), new pwa(syaVar10, B17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), new bv9((byte) 27));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            a77 a77Var2 = syaVar10.C2;
                            if (a77Var2 != null && (message3 = a77Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(syaVar10.a).getCurrentTime()) {
                                        h3b.i1(syaVar10.getContext(), syaVar10.a, null, new qwa(syaVar10, B17, objArr3 == true ? 1 : 0), syaVar10.J0);
                                        break;
                                    } else {
                                        Context context = syaVar10.getContext();
                                        a77 a77Var3 = syaVar10.C2;
                                        if (a77Var3 != null && (message2 = a77Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                syaVar10.w2(i2 - ConnectionsManager.getInstance(syaVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = syaVar10.A2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        syaVar10.w2(i2 - ConnectionsManager.getInstance(syaVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = syaVar10.A2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(syaVar10.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 28:
                this.b.R1();
                break;
            default:
                this.b.e2();
                break;
        }
    }
}
