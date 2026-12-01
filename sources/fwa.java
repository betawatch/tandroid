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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ fwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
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
                iza izaVar = this.b.G2;
                izaVar.h.e();
                izaVar.i.e();
                izaVar.j.e();
                izaVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                wza wzaVar = this.b;
                mvc mvcVar = wzaVar.Y2;
                if (mvcVar != null) {
                    wzaVar.dismiss();
                    gl.e3(new hoa((Object) mvcVar, (byte) 7), 250L);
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
                wza wzaVar2 = this.b;
                if (wzaVar2.v1() != null && wzaVar2.v1().host_id != null) {
                    wzaVar2.N1();
                    break;
                } else {
                    et2.u(null, 2131749770, wzaVar2.j(), R.raw.info, 36);
                    break;
                }
                break;
            case 8:
                wza wzaVar3 = this.b;
                wzaVar3.P2 = true;
                wzaVar3.v2(false);
                break;
            case 9:
                wza wzaVar4 = this.b;
                wzaVar4.P2 = true;
                wzaVar4.v2(false);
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
                wza wzaVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    o51 o51Var = wzaVar5.b2;
                    o51Var.i(ve6.M0(2131749725, null), true, true);
                    o51Var.g(null, true);
                    o51Var.setOnClickListener(new yxa(wzaVar5, (byte) 2));
                    wzaVar5.W1.i(3, ve6.M0(2131749717, null), ve6.M0(2131749718, null), null);
                    wzaVar5.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                wza wzaVar6 = this.b;
                if (!wzaVar6.b2.R) {
                    wzaVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final wza wzaVar7 = this.b;
                final TL_stars.TL_starGiftUnique v13 = wzaVar7.v1();
                if (v13 != null && !TextUtils.isEmpty(v13.slug)) {
                    final boolean z7 = v13.host_id == null;
                    if (wzaVar7.q3 == null) {
                        wzaVar7.q3 = Boolean.valueOf(!z7);
                    }
                    wzaVar7.l2(v13, z7);
                    final int i3 = wzaVar7.p3 + 1;
                    wzaVar7.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? fg7.s1(wzaVar7.a).j1(bgc.h(wzaVar7.a).e()) : null;
                    displaystargift.slug = v13.slug;
                    ConnectionsManager.getInstance(wzaVar7.a).sendRequestTyped(displaystargift, new hc(objArr == true ? 1 : 0), new lhc() { // from class: lwa
                        @Override // lhc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            wza wzaVar8 = wza.this;
                            if (z8) {
                                wzaVar8.q3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i3 != wzaVar8.p3) {
                                return;
                            }
                            wzaVar8.l2(v13, wzaVar8.q3.booleanValue());
                            wzaVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                wza wzaVar8 = this.b;
                String q1 = wzaVar8.q1();
                TL_stars.TL_starGiftUnique v14 = wzaVar8.v1();
                wzaVar8.P1.getLocationInWindow(new int[2]);
                ix5 I = ix5.I(wzaVar8.P1, wzaVar8.H0, view);
                boolean z8 = (wzaVar8.v1() == null || !wza.B1(wzaVar8.a, bh3.n(wzaVar8.v1().owner_id)) || !(wzaVar8.x2 instanceof z1b) || wzaVar8.w2 == null || wzaVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = wzaVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, ve6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new hwa(wzaVar8, (byte) 17), z8);
                I.l(R.drawable.outline_craft, ve6.M0(2131749739, null), new hwa(wzaVar8, (byte) 24), wzaVar8.a1());
                I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 25), (wzaVar8.v1() == null || !wza.B1(wzaVar8.a, bh3.n(wzaVar8.v1().owner_id)) || wzaVar8.v1().resell_amount == null || px7.y(wzaVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, ve6.M0(2131751719, null), new rwa(wzaVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, ve6.M0(2131745179, null), new hwa(wzaVar8, (byte) 26), q1 != null);
                if (wzaVar8.Z2 == null) {
                    int i4 = wzaVar8.a;
                    TL_stars.TL_starGiftUnique v15 = wzaVar8.v1();
                    boolean z9 = (wzaVar8.W2 == null && !wzaVar8.z1(wzaVar8.v1()) && ((v12 = wzaVar8.v1()) == null || (peer = v12.host_id) == null || bh3.n(peer) != bgc.h(wzaVar8.a).e())) ? false : true;
                    HashMap hashMap = cx7.a;
                    if (v15 != null) {
                        j = 0;
                        if (!TextUtils.isEmpty(v15.gift_address) && !TextUtils.isEmpty(v15.owner_address) && !TextUtils.isEmpty(v15.slug) && !z9 && v15.offer_min_amount > 0 && (((arrayList = v15.resell_amount) == null || arrayList.isEmpty()) && fg7.s1(i4).l4.v0.f)) {
                            long n = bh3.n(v15.owner_id);
                            if ((n == 0 || n != bgc.h(i4).e()) && (TextUtils.isEmpty(v15.owner_address) || (y = c.D(i4).y()) == null || !c.b(v15.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, b), z);
                                if (wzaVar8.Z2 == null) {
                                    HashMap hashMap2 = cx7.a;
                                    if (v14 != null && TextUtils.isEmpty(v14.owner_address) && v14.offer_min_stars > 0 && v14.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, (byte) 28), z2);
                                        v1 = wzaVar8.v1();
                                        if (v1 == null && v1.theme_available) {
                                            long n2 = bh3.n(v1.owner_id);
                                            tL_starGiftUnique = v14;
                                            long n3 = bh3.n(v1.host_id);
                                            if ((n2 > j && wza.B1(wzaVar8.a, n2)) || (n3 > j && wza.B1(wzaVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, ve6.M0(2131749359, null), new hwa(wzaVar8, (byte) 29), z3);
                                                boolean z10 = wzaVar8.W2 != null && wzaVar8.v2 && wzaVar8.w2 != null && wza.A1(wzaVar8.a, wzaVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = wzaVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ve6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new hwa(wzaVar8, (byte) 12), z10);
                                                if (wzaVar8.W2 == null) {
                                                    if (wzaVar8.p1() != null) {
                                                        a87 a87Var = wzaVar8.y2;
                                                        if (a87Var != null && (message = a87Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z6 = wza.B1(wzaVar8.a, bh3.n(tL_starGiftUnique3.owner_id));
                                                                        if (z6 && !px7.n(tL_starGiftUnique)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                                                                            if (wzaVar8.W2 == null) {
                                                                                if (wzaVar8.Z2 == null) {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                    if (!wzaVar8.s2(tL_starGiftUnique2)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                                                                }
                                                                                z5 = false;
                                                                                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                                                                I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                                                                I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                                I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                                                                I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                                                                I.t = false;
                                                                                I.j0 = true;
                                                                                I.s = (short) 0;
                                                                                I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                                                                wzaVar8.w0(view, I, false);
                                                                                break;
                                                                            } else {
                                                                                tL_starGiftUnique2 = tL_starGiftUnique;
                                                                            }
                                                                            z5 = true;
                                                                            I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                                                            I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                            I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.j0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                                                            wzaVar8.w0(view, I, false);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = wzaVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z6 = wza.B1(wzaVar8.a, bh3.n(tL_starGiftUnique3.owner_id));
                                                                if (z6) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                                                                    if (wzaVar8.W2 == null) {
                                                                    }
                                                                    z5 = true;
                                                                    I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                                                    I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                                    I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.j0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                                                    wzaVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique3 = wzaVar8.A2;
                                                        break;
                                                    }
                                                    z6 = false;
                                                    if (z6) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                                                if (wzaVar8.W2 == null) {
                                                }
                                                z5 = true;
                                                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                                I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                                I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                                I.t = false;
                                                I.j0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                                wzaVar8.w0(view, I, false);
                                            }
                                        } else {
                                            tL_starGiftUnique = v14;
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, ve6.M0(2131749359, null), new hwa(wzaVar8, (byte) 29), z3);
                                        if (wzaVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = wzaVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ve6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new hwa(wzaVar8, (byte) 12), z10);
                                        if (wzaVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                                        if (wzaVar8.W2 == null) {
                                        }
                                        z5 = true;
                                        I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                        I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                        I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                        I.t = false;
                                        I.j0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                        wzaVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, (byte) 28), z2);
                                v1 = wzaVar8.v1();
                                if (v1 == null) {
                                }
                                tL_starGiftUnique = v14;
                                z3 = false;
                                I.l(R.drawable.msg_colors, ve6.M0(2131749359, null), new hwa(wzaVar8, (byte) 29), z3);
                                if (wzaVar8.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift222 = wzaVar8.w2;
                                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ve6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new hwa(wzaVar8, (byte) 12), z10);
                                if (wzaVar8.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                                if (wzaVar8.W2 == null) {
                                }
                                z5 = true;
                                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                                I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                                I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                                I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                                I.t = false;
                                I.j0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                                wzaVar8.w0(view, I, false);
                            }
                        }
                        z = false;
                        I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, b), z);
                        if (wzaVar8.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, (byte) 28), z2);
                        v1 = wzaVar8.v1();
                        if (v1 == null) {
                        }
                        tL_starGiftUnique = v14;
                        z3 = false;
                        I.l(R.drawable.msg_colors, ve6.M0(2131749359, null), new hwa(wzaVar8, (byte) 29), z3);
                        if (wzaVar8.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift2222 = wzaVar8.w2;
                        I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ve6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new hwa(wzaVar8, (byte) 12), z10);
                        if (wzaVar8.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                        if (wzaVar8.W2 == null) {
                        }
                        z5 = true;
                        I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                        I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                        I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                        I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                        wzaVar8.w0(view, I, false);
                    }
                }
                j = 0;
                z = false;
                I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, b), z);
                if (wzaVar8.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, ve6.M0(2131749624, null), new hwa(wzaVar8, (byte) 28), z2);
                v1 = wzaVar8.v1();
                if (v1 == null) {
                }
                tL_starGiftUnique = v14;
                z3 = false;
                I.l(R.drawable.msg_colors, ve6.M0(2131749359, null), new hwa(wzaVar8, (byte) 29), z3);
                if (wzaVar8.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift22222 = wzaVar8.w2;
                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ve6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new hwa(wzaVar8, (byte) 12), z10);
                if (wzaVar8.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new sxa(wzaVar8, objArr2 == true ? 1 : 0), z4);
                if (wzaVar8.W2 == null) {
                }
                z5 = true;
                I.l(R.drawable.menu_transfer, ve6.M0(2131749856, null), new hwa(wzaVar8, (byte) 18), z5);
                I.l(R.drawable.menu_feature_paid, ve6.M0(2131749478, null), new hwa(wzaVar8, (byte) 19), (wzaVar8.c1() || px7.n(tL_starGiftUnique2)) ? false : true);
                I.l(R.drawable.menu_edit_price, ve6.M0(2131750215, null), new hwa(wzaVar8, (byte) 20), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_delete, ve6.M0(2131750385, null), new hwa(wzaVar8, (byte) 21), !wzaVar8.c1() && px7.n(tL_starGiftUnique2));
                I.l(R.drawable.msg_view_file, ve6.M0(2131749784, null), new hwa(wzaVar8, (byte) 22), (wzaVar8.w2 == null || wzaVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new hwa(wzaVar8, (byte) 23), ve6.M0(2131750169, null), wzaVar8.b1(), true);
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + wzaVar8.s0, -gl.M(2.0f));
                wzaVar8.w0(view, I, false);
                break;
            case 23:
                this.b.O1(true);
                break;
            case 24:
                wza wzaVar9 = this.b;
                if (!wzaVar9.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (wzaVar9.W2 != null || !wzaVar9.s2(wzaVar9.v1())) {
                            wzaVar9.V1();
                            break;
                        } else {
                            wzaVar9.a2();
                            break;
                        }
                    } else {
                        wzaVar9.d1();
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
                wza wzaVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = wzaVar10.v1();
                if (px7.y(v16)) {
                    if (!wzaVar10.c1()) {
                        px7.t(wzaVar10.getContext(), wzaVar10.a, wzaVar10.H0, wzaVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!px7.n(v16)) {
                        wzaVar10.R1();
                        break;
                    } else {
                        wzaVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    wzaVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = wzaVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar10.H0, wzaVar10.getContext());
                            alertDialog$Builder.a.S = ve6.a0(null, null, 2131749824, wzaVar10.n1());
                            alertDialog$Builder.a.U = ve6.M0(2131749825, null);
                            alertDialog$Builder.j(ve6.M0(2131750385, null), new txa(wzaVar10, v17, objArr4 == true ? 1 : 0));
                            alertDialog$Builder.g(ve6.M0(2131752562, null), new dw9((byte) 27));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            a87 a87Var2 = wzaVar10.y2;
                            if (a87Var2 != null && (message3 = a87Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(wzaVar10.a).getCurrentTime()) {
                                        l4b.i1(wzaVar10.getContext(), wzaVar10.a, null, new uxa(wzaVar10, v17, objArr3 == true ? 1 : 0), wzaVar10.H0);
                                        break;
                                    } else {
                                        Context context = wzaVar10.getContext();
                                        a87 a87Var3 = wzaVar10.y2;
                                        if (a87Var3 != null && (message2 = a87Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                wzaVar10.q2(i2 - ConnectionsManager.getInstance(wzaVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = wzaVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        wzaVar10.q2(i2 - ConnectionsManager.getInstance(wzaVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = wzaVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(wzaVar10.a).getCurrentTime()) {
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
