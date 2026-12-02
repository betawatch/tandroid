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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ gwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x043b, code lost:
    
        if (r0.C1(r2) == false) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03fa, code lost:
    
        if (r2 != null) goto L224;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0442  */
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
        TL_stars.TL_starGiftUnique v1;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z5;
        boolean z6;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        TLRPC.Message message;
        ArrayList<TL_stars.StarsAmount> arrayList;
        String y;
        TL_stars.TL_starGiftUnique v12;
        TLRPC.Peer peer;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = 27;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.a) {
            case 0:
                this.b.H1();
                break;
            case 1:
                this.b.onBackPressed();
                break;
            case 2:
                jza jzaVar = this.b.G2;
                jzaVar.h.e();
                jzaVar.i.e();
                jzaVar.j.e();
                jzaVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                xza xzaVar = this.b;
                nvc nvcVar = xzaVar.Y2;
                if (nvcVar != null) {
                    xzaVar.dismiss();
                    gl.e3(new ona((Object) nvcVar, (byte) 9), 250L);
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
                xza xzaVar2 = this.b;
                if (xzaVar2.v1() != null && xzaVar2.v1().host_id != null) {
                    xzaVar2.N1();
                    break;
                } else {
                    et2.u(null, 2131749770, xzaVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                xza xzaVar3 = this.b;
                xzaVar3.P2 = true;
                xzaVar3.v2(false);
                break;
            case 9:
                xza xzaVar4 = this.b;
                xzaVar4.P2 = true;
                xzaVar4.v2(false);
                break;
            case 10:
                this.b.onBackPressed();
                break;
            case 11:
                this.b.g1();
                break;
            case 12:
                this.b.H1();
                break;
            case 13:
                this.b.onBackPressed();
                break;
            case 14:
                this.b.Y1();
                break;
            case 15:
                this.b.onBackPressed();
                break;
            case 16:
                this.b.O1(true);
                break;
            case 17:
                this.b.dismiss();
                break;
            case 18:
                this.b.Y1();
                break;
            case 19:
                xza xzaVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    o51 o51Var = xzaVar5.b2;
                    o51Var.i(ue6.M0(2131749725, null), true, true);
                    o51Var.g(null, true);
                    o51Var.setOnClickListener(new zxa(xzaVar5, (byte) 2));
                    xzaVar5.W1.i(3, ue6.M0(2131749717, null), ue6.M0(2131749718, null), null);
                    xzaVar5.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                xza xzaVar6 = this.b;
                if (!xzaVar6.b2.R) {
                    xzaVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final xza xzaVar7 = this.b;
                final TL_stars.TL_starGiftUnique v13 = xzaVar7.v1();
                if (v13 != null && !TextUtils.isEmpty(v13.slug)) {
                    final boolean z7 = v13.host_id == null;
                    if (xzaVar7.q3 == null) {
                        xzaVar7.q3 = Boolean.valueOf(!z7);
                    }
                    xzaVar7.l2(v13, z7);
                    final int i3 = xzaVar7.p3 + 1;
                    xzaVar7.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? fg7.s1(xzaVar7.a).j1(dgc.h(xzaVar7.a).e()) : null;
                    displaystargift.slug = v13.slug;
                    ConnectionsManager.getInstance(xzaVar7.a).sendRequestTyped(displaystargift, new hc(objArr == true ? 1 : 0), new ohc() { // from class: mwa
                        @Override // ohc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            xza xzaVar8 = xza.this;
                            if (z8) {
                                xzaVar8.q3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i3 != xzaVar8.p3) {
                                return;
                            }
                            xzaVar8.l2(v13, xzaVar8.q3.booleanValue());
                            xzaVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                xza xzaVar8 = this.b;
                String q1 = xzaVar8.q1();
                TL_stars.TL_starGiftUnique v14 = xzaVar8.v1();
                xzaVar8.P1.getLocationInWindow(new int[2]);
                hx5 I = hx5.I(xzaVar8.P1, xzaVar8.H0, view);
                boolean z8 = (xzaVar8.v1() == null || !xza.B1(xzaVar8.a, bh3.n(xzaVar8.v1().owner_id)) || !(xzaVar8.x2 instanceof a2b) || xzaVar8.w2 == null || xzaVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = xzaVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, ue6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new iwa(xzaVar8, (byte) 17), z8);
                I.l(R.drawable.outline_craft, ue6.M0(2131749739, null), new iwa(xzaVar8, (byte) 24), xzaVar8.a1());
                I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 25), (xzaVar8.v1() == null || !xza.B1(xzaVar8.a, bh3.n(xzaVar8.v1().owner_id)) || xzaVar8.v1().resell_amount == null || qx7.y(xzaVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, ue6.M0(2131751719, null), new swa(xzaVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, ue6.M0(2131745174, null), new iwa(xzaVar8, (byte) 26), q1 != null);
                if (xzaVar8.Z2 == null) {
                    int i4 = xzaVar8.a;
                    TL_stars.TL_starGiftUnique v15 = xzaVar8.v1();
                    boolean z9 = (xzaVar8.W2 == null && !xzaVar8.z1(xzaVar8.v1()) && ((v12 = xzaVar8.v1()) == null || (peer = v12.host_id) == null || bh3.n(peer) != dgc.h(xzaVar8.a).e())) ? false : true;
                    HashMap hashMap = dx7.a;
                    if (v15 != null) {
                        j = 0;
                        if (!TextUtils.isEmpty(v15.gift_address) && !TextUtils.isEmpty(v15.owner_address) && !TextUtils.isEmpty(v15.slug) && !z9 && v15.offer_min_amount > 0 && (((arrayList = v15.resell_amount) == null || arrayList.isEmpty()) && fg7.s1(i4).l4.v0.f)) {
                            long n = bh3.n(v15.owner_id);
                            if ((n == 0 || n != dgc.h(i4).e()) && (TextUtils.isEmpty(v15.owner_address) || (y = c.D(i4).y()) == null || !c.b(v15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, b), z);
                                if (xzaVar8.Z2 == null) {
                                    HashMap hashMap2 = dx7.a;
                                    if (v14 != null && TextUtils.isEmpty(v14.owner_address) && v14.offer_min_stars > 0 && v14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, (byte) 28), z2);
                                        v1 = xzaVar8.v1();
                                        if (v1 == null && v1.theme_available) {
                                            long n2 = bh3.n(v1.owner_id);
                                            tL_starGiftUnique = v14;
                                            long n3 = bh3.n(v1.host_id);
                                            if ((n2 > j && xza.B1(xzaVar8.a, n2)) || (n3 > j && xza.B1(xzaVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, ue6.M0(2131749359, null), new iwa(xzaVar8, (byte) 29), z3);
                                                boolean z10 = xzaVar8.W2 != null && xzaVar8.v2 && xzaVar8.w2 != null && xza.A1(xzaVar8.a, xzaVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = xzaVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ue6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new iwa(xzaVar8, (byte) 12), z10);
                                                if (xzaVar8.W2 == null) {
                                                    if (xzaVar8.p1() != null) {
                                                        z77 z77Var = xzaVar8.y2;
                                                        if (z77Var != null && (message = z77Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z6 = xza.B1(xzaVar8.a, bh3.n(tL_starGiftUnique3.owner_id));
                                                                        if (z6 && !qx7.n(tL_starGiftUnique)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                                                                            if (xzaVar8.W2 == null) {
                                                                                if (xzaVar8.Z2 == null) {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                    if (!xzaVar8.s2(tL_starGiftUnique2)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                }
                                                                                z5 = false;
                                                                                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                                                                I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                                                                I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                                                                I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                                                                I.t = false;
                                                                                I.j0 = true;
                                                                                I.s = (short) 0;
                                                                                I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                                                                xzaVar8.w0(view, I, false);
                                                                                break;
                                                                            } else {
                                                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                                            }
                                                                            z5 = true;
                                                                            I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                                                            I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.j0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                                                            xzaVar8.w0(view, I, false);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = xzaVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z6 = xza.B1(xzaVar8.a, bh3.n(tL_starGiftUnique3.owner_id));
                                                                if (z6) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                                                                    if (xzaVar8.W2 == null) {
                                                                    }
                                                                    z5 = true;
                                                                    I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                                                    I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.j0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                                                    xzaVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique3 = xzaVar8.A2;
                                                        break;
                                                    }
                                                    z6 = false;
                                                    if (z6) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                                                if (xzaVar8.W2 == null) {
                                                }
                                                z5 = true;
                                                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                                I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                                I.t = false;
                                                I.j0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                                xzaVar8.w0(view, I, false);
                                            }
                                        } else {
                                            tL_starGiftUnique = v14;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, ue6.M0(2131749359, null), new iwa(xzaVar8, (byte) 29), z3);
                                        if (xzaVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = xzaVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ue6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new iwa(xzaVar8, (byte) 12), z10);
                                        if (xzaVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                                        if (xzaVar8.W2 == null) {
                                        }
                                        z5 = true;
                                        I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                        I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                        I.t = false;
                                        I.j0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                        xzaVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, (byte) 28), z2);
                                v1 = xzaVar8.v1();
                                if (v1 == null) {
                                }
                                tL_starGiftUnique = v14;
                                z3 = false;
                                I.l(R.drawable.msg_colors, ue6.M0(2131749359, null), new iwa(xzaVar8, (byte) 29), z3);
                                if (xzaVar8.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = xzaVar8.w2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ue6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new iwa(xzaVar8, (byte) 12), z10);
                                if (xzaVar8.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                                if (xzaVar8.W2 == null) {
                                }
                                z5 = true;
                                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                                I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                                I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                                xzaVar8.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, b), z);
                        if (xzaVar8.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, (byte) 28), z2);
                        v1 = xzaVar8.v1();
                        if (v1 == null) {
                        }
                        tL_starGiftUnique = v14;
                        z3 = false;
                        I.l(R.drawable.msg_colors, ue6.M0(2131749359, null), new iwa(xzaVar8, (byte) 29), z3);
                        if (xzaVar8.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = xzaVar8.w2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ue6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new iwa(xzaVar8, (byte) 12), z10);
                        if (xzaVar8.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                        if (xzaVar8.W2 == null) {
                        }
                        z5 = true;
                        I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                        I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                        I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                        xzaVar8.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, b), z);
                if (xzaVar8.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, ue6.M0(2131749624, null), new iwa(xzaVar8, (byte) 28), z2);
                v1 = xzaVar8.v1();
                if (v1 == null) {
                }
                tL_starGiftUnique = v14;
                z3 = false;
                I.l(R.drawable.msg_colors, ue6.M0(2131749359, null), new iwa(xzaVar8, (byte) 29), z3);
                if (xzaVar8.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = xzaVar8.w2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ue6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new iwa(xzaVar8, (byte) 12), z10);
                if (xzaVar8.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new txa(xzaVar8, objArr2 == true ? 1 : 0), z4);
                if (xzaVar8.W2 == null) {
                }
                z5 = true;
                I.l(R.drawable.menu_transfer, ue6.M0(2131749856, null), new iwa(xzaVar8, (byte) 18), z5);
                I.l(R.drawable.menu_feature_paid, ue6.M0(2131749478, null), new iwa(xzaVar8, (byte) 19), (xzaVar8.c1() || qx7.n(tL_starGiftUnique2)) ? false : true);
                I.l(R.drawable.menu_edit_price, ue6.M0(2131750215, null), new iwa(xzaVar8, (byte) 20), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_delete, ue6.M0(2131750385, null), new iwa(xzaVar8, (byte) 21), !xzaVar8.c1() && qx7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_view_file, ue6.M0(2131749784, null), new iwa(xzaVar8, (byte) 22), (xzaVar8.w2 == null || xzaVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new iwa(xzaVar8, (byte) 23), ue6.M0(2131750169, null), xzaVar8.b1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + xzaVar8.s0, -gl.M(2.0f));
                xzaVar8.w0(view, I, false);
                break;
            case 23:
                this.b.O1(true);
                break;
            case 24:
                xza xzaVar9 = this.b;
                if (!xzaVar9.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (xzaVar9.W2 != null || !xzaVar9.s2(xzaVar9.v1())) {
                            xzaVar9.V1();
                            break;
                        } else {
                            xzaVar9.a2();
                            break;
                        }
                    } else {
                        xzaVar9.d1();
                        break;
                    }
                }
                break;
            case 25:
                this.b.N1();
                break;
            case 26:
                this.b.I1();
                break;
            case 27:
                xza xzaVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = xzaVar10.v1();
                if (qx7.y(v16)) {
                    if (!xzaVar10.c1()) {
                        qx7.t(xzaVar10.getContext(), xzaVar10.a, xzaVar10.H0, xzaVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!qx7.n(v16)) {
                        xzaVar10.R1();
                        break;
                    } else {
                        xzaVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    xzaVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = xzaVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xzaVar10.H0, xzaVar10.getContext());
                            alertDialog$Builder.a.S = ue6.a0(null, null, 2131749824, xzaVar10.n1());
                            alertDialog$Builder.a.U = ue6.M0(2131749825, null);
                            alertDialog$Builder.j(ue6.M0(2131750385, null), new uxa(xzaVar10, v17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), new ew9((byte) 27));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            z77 z77Var2 = xzaVar10.y2;
                            if (z77Var2 != null && (message3 = z77Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(xzaVar10.a).getCurrentTime()) {
                                        m4b.j1(xzaVar10.getContext(), xzaVar10.a, null, new vxa(xzaVar10, v17, objArr3 == true ? 1 : 0), xzaVar10.H0);
                                        break;
                                    } else {
                                        Context context = xzaVar10.getContext();
                                        z77 z77Var3 = xzaVar10.y2;
                                        if (z77Var3 != null && (message2 = z77Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                xzaVar10.q2(i2 - ConnectionsManager.getInstance(xzaVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = xzaVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        xzaVar10.q2(i2 - ConnectionsManager.getInstance(xzaVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = xzaVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(xzaVar10.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 28:
                this.b.L1();
                break;
            default:
                this.b.Y1();
                break;
        }
    }
}
