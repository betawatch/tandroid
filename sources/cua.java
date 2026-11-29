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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ cua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x03f8, code lost:
    
        if (r2 != null) goto L223;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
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
        String x;
        TL_stars.TL_starGiftUnique B12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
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
                exa exaVar = this.b.K2;
                exaVar.h.e();
                exaVar.i.e();
                exaVar.j.e();
                exaVar.k.e();
                break;
            case 3:
                this.b.S1();
                break;
            case 4:
                sxa sxaVar = this.b;
                itc itcVar = sxaVar.c3;
                if (itcVar != null) {
                    sxaVar.dismiss();
                    hm.d3(new mma((Object) itcVar, (byte) 6), 250L);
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
                sxa sxaVar2 = this.b;
                if (sxaVar2.B1() != null && sxaVar2.B1().host_id != null) {
                    sxaVar2.T1();
                    break;
                } else {
                    ht2.v(null, 2131749746, sxaVar2.j(), R.raw.info, 36);
                    break;
                }
            case 8:
                sxa sxaVar3 = this.b;
                sxaVar3.T2 = true;
                sxaVar3.B2(false);
                break;
            case 9:
                sxa sxaVar4 = this.b;
                sxaVar4.T2 = true;
                sxaVar4.B2(false);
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
                sxa sxaVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    c61 c61Var = sxaVar5.f2;
                    c61Var.i(nd6.M0(2131749701, null), true, true);
                    c61Var.g(null, true);
                    c61Var.setOnClickListener(new tva(sxaVar5, (byte) 2));
                    sxaVar5.a2.i(3, nd6.M0(2131749693, null), nd6.M0(2131749694, null), null);
                    sxaVar5.A2(3, true, null);
                    break;
                }
                break;
            case 20:
                sxa sxaVar6 = this.b;
                if (!sxaVar6.f2.R) {
                    sxaVar6.r2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final sxa sxaVar7 = this.b;
                final TL_stars.TL_starGiftUnique B13 = sxaVar7.B1();
                if (B13 != null && !TextUtils.isEmpty(B13.slug)) {
                    final boolean z6 = B13.host_id == null;
                    if (sxaVar7.u3 == null) {
                        sxaVar7.u3 = Boolean.valueOf(!z6);
                    }
                    sxaVar7.r2(B13, z6);
                    final int i3 = sxaVar7.t3 + 1;
                    sxaVar7.t3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? ye7.t1(sxaVar7.a).k1(aec.h(sxaVar7.a).e()) : null;
                    displaystargift.slug = B13.slug;
                    ConnectionsManager.getInstance(sxaVar7.a).sendRequestTyped(displaystargift, new lc(objArr == true ? 1 : 0), new kfc() { // from class: iua
                        @Override // kfc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            sxa sxaVar8 = sxa.this;
                            if (z7) {
                                sxaVar8.u3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i3 != sxaVar8.t3) {
                                return;
                            }
                            sxaVar8.r2(B13, sxaVar8.u3.booleanValue());
                            sxaVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                sxa sxaVar8 = this.b;
                String w1 = sxaVar8.w1();
                TL_stars.TL_starGiftUnique B14 = sxaVar8.B1();
                sxaVar8.T1.getLocationInWindow(new int[2]);
                bw5 G = bw5.G(sxaVar8.T1, sxaVar8.J0, view);
                boolean z7 = (sxaVar8.B1() == null || !sxa.H1(sxaVar8.a, fh3.n(sxaVar8.B1().owner_id)) || !(sxaVar8.B2 instanceof vza) || sxaVar8.A2 == null || sxaVar8.v1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = sxaVar8.A2;
                G.k((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, nd6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750004 : 2131749798, null), new eua(sxaVar8, (byte) 17), z7);
                G.k(R.drawable.outline_craft, nd6.M0(2131749715, null), new eua(sxaVar8, (byte) 24), sxaVar8.g1());
                G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 25), (sxaVar8.B1() == null || !sxa.H1(sxaVar8.a, fh3.n(sxaVar8.B1().owner_id)) || sxaVar8.B1().resell_amount == null || nv7.y(sxaVar8.B1())) ? false : true);
                G.k(R.drawable.msg_link, nd6.M0(2131751695, null), new oua(sxaVar8, w1, (byte) 5), w1 != null);
                G.k(R.drawable.msg_share, nd6.M0(2131745155, null), new eua(sxaVar8, (byte) 26), w1 != null);
                if (sxaVar8.d3 == null) {
                    int i4 = sxaVar8.a;
                    TL_stars.TL_starGiftUnique B15 = sxaVar8.B1();
                    boolean z8 = (sxaVar8.a3 == null && !sxaVar8.F1(sxaVar8.B1()) && ((B12 = sxaVar8.B1()) == null || (peer = B12.host_id) == null || fh3.n(peer) != aec.h(sxaVar8.a).e())) ? false : true;
                    HashMap hashMap = av7.a;
                    if (B15 != null) {
                        j = 0;
                        if (!TextUtils.isEmpty(B15.gift_address) && !TextUtils.isEmpty(B15.owner_address) && !TextUtils.isEmpty(B15.slug) && !z8 && B15.offer_min_amount > 0 && (((arrayList = B15.resell_amount) == null || arrayList.isEmpty()) && ye7.t1(i4).m4.v0.f)) {
                            long n2 = fh3.n(B15.owner_id);
                            if ((n2 == 0 || n2 != aec.h(i4).e()) && (TextUtils.isEmpty(B15.owner_address) || (x = c.C(i4).x()) == null || !c.b(B15.owner_address, x))) {
                                z = true;
                                G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 27), z);
                                if (sxaVar8.d3 == null) {
                                    HashMap hashMap2 = av7.a;
                                    if (B14 != null && TextUtils.isEmpty(B14.owner_address) && B14.offer_min_stars > 0 && B14.owner_id != null) {
                                        z2 = true;
                                        G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 28), z2);
                                        B1 = sxaVar8.B1();
                                        if (B1 != null && B1.theme_available) {
                                            n = fh3.n(B1.owner_id);
                                            long n3 = fh3.n(B1.host_id);
                                            if ((n > j && sxa.H1(sxaVar8.a, n)) || (n3 > j && sxa.H1(sxaVar8.a, n3))) {
                                                z3 = true;
                                                G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                                                boolean z9 = sxaVar8.a3 != null && sxaVar8.z2 && sxaVar8.A2 != null && sxa.G1(sxaVar8.a, sxaVar8.S1);
                                                TL_stars.SavedStarGift savedStarGift2 = sxaVar8.A2;
                                                G.k((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                                                if (sxaVar8.a3 == null) {
                                                    if (sxaVar8.v1() != null) {
                                                        s67 s67Var = sxaVar8.C2;
                                                        if (s67Var != null && (message = s67Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = sxa.H1(sxaVar8.a, fh3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !nv7.n(B14)) {
                                                                            z4 = true;
                                                                            G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                                                            G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                                                            G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                                                            G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                                                            G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                                                            G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                                                            G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                                                            G.t = false;
                                                                            G.e0 = true;
                                                                            G.s = (short) 0;
                                                                            G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                                                            sxaVar8.C0(view, G, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = sxaVar8.A2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = sxa.H1(sxaVar8.a, fh3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                                                    G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                                                    G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                                                    G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                                                    G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                                                    G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                                                    G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                                                    G.t = false;
                                                                    G.e0 = true;
                                                                    G.s = (short) 0;
                                                                    G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                                                    sxaVar8.C0(view, G, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = sxaVar8.E2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                                G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                                G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                                G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                                G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                                G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                                G.t = false;
                                                G.e0 = true;
                                                G.s = (short) 0;
                                                G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                                sxaVar8.C0(view, G, false);
                                            }
                                        }
                                        z3 = false;
                                        G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                                        if (sxaVar8.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = sxaVar8.A2;
                                        G.k((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                                        if (sxaVar8.a3 == null) {
                                        }
                                        z4 = false;
                                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                        G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                        G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                        G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                        G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                        G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                        G.t = false;
                                        G.e0 = true;
                                        G.s = (short) 0;
                                        G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                        sxaVar8.C0(view, G, false);
                                    }
                                }
                                z2 = false;
                                G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 28), z2);
                                B1 = sxaVar8.B1();
                                if (B1 != null) {
                                    n = fh3.n(B1.owner_id);
                                    long n32 = fh3.n(B1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                                        if (sxaVar8.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = sxaVar8.A2;
                                        G.k((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                                        if (sxaVar8.a3 == null) {
                                        }
                                        z4 = false;
                                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                        G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                        G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                        G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                        G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                        G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                        G.t = false;
                                        G.e0 = true;
                                        G.s = (short) 0;
                                        G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                        sxaVar8.C0(view, G, false);
                                    }
                                    z3 = true;
                                    G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                                    if (sxaVar8.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = sxaVar8.A2;
                                    G.k((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                                    if (sxaVar8.a3 == null) {
                                    }
                                    z4 = false;
                                    G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                    G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                    G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                    G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                    G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                    G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                    G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                    G.t = false;
                                    G.e0 = true;
                                    G.s = (short) 0;
                                    G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                    sxaVar8.C0(view, G, false);
                                }
                                z3 = false;
                                G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                                if (sxaVar8.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = sxaVar8.A2;
                                G.k((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                                if (sxaVar8.a3 == null) {
                                }
                                z4 = false;
                                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                                G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                                G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                                G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                                G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                                G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                                G.t = false;
                                G.e0 = true;
                                G.s = (short) 0;
                                G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                                sxaVar8.C0(view, G, false);
                            }
                        }
                        z = false;
                        G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 27), z);
                        if (sxaVar8.d3 == null) {
                        }
                        z2 = false;
                        G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 28), z2);
                        B1 = sxaVar8.B1();
                        if (B1 != null) {
                        }
                        z3 = false;
                        G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                        if (sxaVar8.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = sxaVar8.A2;
                        G.k((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                        if (sxaVar8.a3 == null) {
                        }
                        z4 = false;
                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                        G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                        G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                        G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                        G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                        G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                        G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                        G.t = false;
                        G.e0 = true;
                        G.s = (short) 0;
                        G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                        sxaVar8.C0(view, G, false);
                    }
                }
                j = 0;
                z = false;
                G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 27), z);
                if (sxaVar8.d3 == null) {
                }
                z2 = false;
                G.k(R.drawable.input_suggest_paid_24, nd6.M0(2131749600, null), new eua(sxaVar8, (byte) 28), z2);
                B1 = sxaVar8.B1();
                if (B1 != null) {
                }
                z3 = false;
                G.k(R.drawable.msg_colors, nd6.M0(2131749335, null), new eua(sxaVar8, (byte) 29), z3);
                if (sxaVar8.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = sxaVar8.A2;
                G.k((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, nd6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749894 : 2131750115, null), new eua(sxaVar8, (byte) 12), z9);
                if (sxaVar8.a3 == null) {
                }
                z4 = false;
                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new nva(sxaVar8, objArr2 == true ? 1 : 0), z4);
                G.k(R.drawable.menu_transfer, nd6.M0(2131749832, null), new eua(sxaVar8, (byte) 18), sxaVar8.a3 == null || (sxaVar8.d3 == null && (sxaVar8.y2(B14) || sxaVar8.I1(B14))));
                G.k(R.drawable.menu_feature_paid, nd6.M0(2131749454, null), new eua(sxaVar8, (byte) 19), (sxaVar8.i1() || nv7.n(B14)) ? false : true);
                G.k(R.drawable.menu_edit_price, nd6.M0(2131750191, null), new eua(sxaVar8, (byte) 20), !sxaVar8.i1() && nv7.n(B14));
                G.k(R.drawable.msg_delete, nd6.M0(2131750361, null), new eua(sxaVar8, (byte) 21), !sxaVar8.i1() && nv7.n(B14));
                G.k(R.drawable.msg_view_file, nd6.M0(2131749760, null), new eua(sxaVar8, (byte) 22), (sxaVar8.A2 == null || sxaVar8.r1() == j) ? false : true);
                G.l(R.drawable.msg_delete, new eua(sxaVar8, (byte) 23), nd6.M0(2131750145, null), sxaVar8.h1(), true);
                G.t = false;
                G.e0 = true;
                G.s = (short) 0;
                G.b0(r3[0] + sxaVar8.u0, -hm.L(2.0f));
                sxaVar8.C0(view, G, false);
                break;
            case 23:
                this.b.U1(true);
                break;
            case 24:
                sxa sxaVar9 = this.b;
                if (!sxaVar9.x2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (sxaVar9.a3 != null || !sxaVar9.y2(sxaVar9.B1())) {
                            sxaVar9.b2();
                            break;
                        } else {
                            sxaVar9.g2();
                            break;
                        }
                    } else {
                        sxaVar9.j1();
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
                sxa sxaVar10 = this.b;
                TL_stars.TL_starGiftUnique B16 = sxaVar10.B1();
                if (nv7.y(B16)) {
                    if (!sxaVar10.i1()) {
                        nv7.t(sxaVar10.getContext(), sxaVar10.a, sxaVar10.J0, sxaVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B16.fixed_sale));
                        break;
                    } else if (!nv7.n(B16)) {
                        sxaVar10.X1();
                        break;
                    } else {
                        sxaVar10.Y1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    sxaVar10.j1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique B17 = sxaVar10.B1();
                    if (B17 != null) {
                        if (B17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar10.J0, sxaVar10.getContext());
                            alertDialog$Builder.a.S = nd6.a0(null, null, 2131749800, sxaVar10.t1());
                            alertDialog$Builder.a.U = nd6.M0(2131749801, null);
                            alertDialog$Builder.j(nd6.M0(2131750361, null), new ova(sxaVar10, B17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), new ou9((byte) 22));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            s67 s67Var2 = sxaVar10.C2;
                            if (s67Var2 != null && (message3 = s67Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(sxaVar10.a).getCurrentTime()) {
                                        h2b.j1(sxaVar10.getContext(), sxaVar10.a, null, new pva(sxaVar10, B17, objArr3 == true ? 1 : 0), sxaVar10.J0);
                                        break;
                                    } else {
                                        Context context = sxaVar10.getContext();
                                        s67 s67Var3 = sxaVar10.C2;
                                        if (s67Var3 != null && (message2 = s67Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                sxaVar10.w2(i2 - ConnectionsManager.getInstance(sxaVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = sxaVar10.A2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        sxaVar10.w2(i2 - ConnectionsManager.getInstance(sxaVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = sxaVar10.A2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(sxaVar10.a).getCurrentTime()) {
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
