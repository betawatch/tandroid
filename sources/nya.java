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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ nya(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0285, code lost:
    
        if (uh3.n(r15) == nic.h(r0.a).e()) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03fb, code lost:
    
        if (r2 != null) goto L226;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique v1;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        long n;
        Object[] objArr;
        ArrayList<TL_stars.StarsAmount> arrayList;
        long n2;
        String y;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        int i2 = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (this.a) {
            case 0:
                this.b.H1();
                break;
            case 1:
                this.b.onBackPressed();
                break;
            case 2:
                p1b p1bVar = this.b.G2;
                p1bVar.h.e();
                p1bVar.i.e();
                p1bVar.j.e();
                p1bVar.k.e();
                break;
            case 3:
                this.b.M1();
                break;
            case 4:
                d2b d2bVar = this.b;
                zxc zxcVar = d2bVar.Y2;
                if (zxcVar != null) {
                    d2bVar.dismiss();
                    pl.f3(new yma((Object) zxcVar, (byte) 13), 250L);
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
                d2b d2bVar2 = this.b;
                if (d2bVar2.v1() != null && d2bVar2.v1().host_id != null) {
                    d2bVar2.N1();
                    break;
                } else {
                    zt2.u(null, 2131749770, d2bVar2.j(), R.raw.info, 36);
                    break;
                }
            case 8:
                d2b d2bVar3 = this.b;
                d2bVar3.P2 = true;
                d2bVar3.v2(false);
                break;
            case 9:
                d2b d2bVar4 = this.b;
                d2bVar4.P2 = true;
                d2bVar4.v2(false);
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
                d2b d2bVar5 = this.b;
                if (view.getAlpha() >= 1.0f) {
                    b61 b61Var = d2bVar5.b2;
                    b61Var.i(ag6.M0(2131749725, null), true, true);
                    b61Var.g(null, true);
                    b61Var.setOnClickListener(new f0b(d2bVar5, (byte) 2));
                    d2bVar5.W1.i(3, ag6.M0(2131749717, null), ag6.M0(2131749718, null), null);
                    d2bVar5.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                d2b d2bVar6 = this.b;
                if (!d2bVar6.b2.R) {
                    d2bVar6.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final d2b d2bVar7 = this.b;
                final TL_stars.TL_starGiftUnique v12 = d2bVar7.v1();
                if (v12 != null && !TextUtils.isEmpty(v12.slug)) {
                    final boolean z6 = v12.host_id == null;
                    if (d2bVar7.q3 == null) {
                        d2bVar7.q3 = Boolean.valueOf(!z6);
                    }
                    d2bVar7.l2(v12, z6);
                    final int i3 = d2bVar7.p3 + 1;
                    d2bVar7.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? kh7.s1(d2bVar7.a).j1(nic.h(d2bVar7.a).e()) : null;
                    displaystargift.slug = v12.slug;
                    ConnectionsManager.getInstance(d2bVar7.a).sendRequestTyped(displaystargift, new qc(objArr2 == true ? 1 : 0), new yjc() { // from class: tya
                        @Override // yjc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            d2b d2bVar8 = d2b.this;
                            if (z7) {
                                d2bVar8.q3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i3 != d2bVar8.p3) {
                                return;
                            }
                            d2bVar8.l2(v12, d2bVar8.q3.booleanValue());
                            d2bVar8.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                d2b d2bVar8 = this.b;
                String q1 = d2bVar8.q1();
                TL_stars.TL_starGiftUnique v13 = d2bVar8.v1();
                d2bVar8.P1.getLocationInWindow(new int[2]);
                ny5 I = ny5.I(d2bVar8.P1, d2bVar8.H0, view);
                boolean z7 = (d2bVar8.v1() == null || !d2b.B1(d2bVar8.a, uh3.n(d2bVar8.v1().owner_id)) || !(d2bVar8.x2 instanceof f4b) || d2bVar8.w2 == null || d2bVar8.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = d2bVar8.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, ag6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750028 : 2131749822, null), new pya(d2bVar8, (byte) 17), z7);
                I.l(R.drawable.outline_craft, ag6.M0(2131749739, null), new pya(d2bVar8, (byte) 24), d2bVar8.a1());
                I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 25), (d2bVar8.v1() == null || !d2b.B1(d2bVar8.a, uh3.n(d2bVar8.v1().owner_id)) || d2bVar8.v1().resell_amount == null || pz7.z(d2bVar8.v1())) ? false : true);
                I.l(R.drawable.msg_link, ag6.M0(2131751719, null), new zya(d2bVar8, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, ag6.M0(2131745131, null), new pya(d2bVar8, (byte) 26), q1 != null);
                if (d2bVar8.Z2 == null) {
                    int i4 = d2bVar8.a;
                    TL_stars.TL_starGiftUnique v14 = d2bVar8.v1();
                    if (d2bVar8.W2 != null || d2bVar8.z1(d2bVar8.v1())) {
                        j = 0;
                    } else {
                        TL_stars.TL_starGiftUnique v15 = d2bVar8.v1();
                        if (v15 != null && (r15 = v15.host_id) != null) {
                            j = 0;
                            break;
                        } else {
                            j = 0;
                        }
                        objArr = false;
                        HashMap hashMap = cz7.a;
                        if (v14 != null && !TextUtils.isEmpty(v14.gift_address) && !TextUtils.isEmpty(v14.owner_address) && !TextUtils.isEmpty(v14.slug) && objArr == false && v14.offer_min_amount > j && (((arrayList = v14.resell_amount) == null || arrayList.isEmpty()) && kh7.s1(i4).n4.x0.f)) {
                            n2 = uh3.n(v14.owner_id);
                            if ((n2 != j || n2 != nic.h(i4).e()) && (TextUtils.isEmpty(v14.owner_address) || (y = c.D(i4).y()) == null || !c.b(v14.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 27), z);
                                if (d2bVar8.Z2 == null) {
                                    HashMap hashMap2 = cz7.a;
                                    if (v13 != null && TextUtils.isEmpty(v13.owner_address) && v13.offer_min_stars > 0 && v13.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 28), z2);
                                        v1 = d2bVar8.v1();
                                        if (v1 != null && v1.theme_available) {
                                            n = uh3.n(v1.owner_id);
                                            long n3 = uh3.n(v1.host_id);
                                            if ((n > j && d2b.B1(d2bVar8.a, n)) || (n3 > j && d2b.B1(d2bVar8.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                                                boolean z8 = d2bVar8.W2 != null && d2bVar8.v2 && d2bVar8.w2 != null && d2b.A1(d2bVar8.a, d2bVar8.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = d2bVar8.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                                                if (d2bVar8.W2 == null) {
                                                    if (d2bVar8.p1() != null) {
                                                        e97 e97Var = d2bVar8.y2;
                                                        if (e97Var != null && (message = e97Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = d2b.B1(d2bVar8.a, uh3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !pz7.o(v13)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                                                            I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                                                            I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                                                            I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                                                            I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                                                            I.t = false;
                                                                            I.p0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                                                            d2bVar8.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = d2bVar8.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = d2b.B1(d2bVar8.a, uh3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                                                    I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                                                    I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                                                    I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                                                    I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                                                    I.t = false;
                                                                    I.p0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                                                    d2bVar8.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = d2bVar8.A2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                                I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                                I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                                I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                                I.t = false;
                                                I.p0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                                d2bVar8.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                                        if (d2bVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = d2bVar8.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                                        if (d2bVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                        I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                        I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                        I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                        I.t = false;
                                        I.p0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                        d2bVar8.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 28), z2);
                                v1 = d2bVar8.v1();
                                if (v1 != null) {
                                    n = uh3.n(v1.owner_id);
                                    long n32 = uh3.n(v1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                                        if (d2bVar8.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = d2bVar8.w2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                                        if (d2bVar8.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                        I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                        I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                        I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                        I.t = false;
                                        I.p0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                        d2bVar8.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                                    if (d2bVar8.W2 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = d2bVar8.w2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                                    if (d2bVar8.W2 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                    I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                    I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                    I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                    I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                    I.t = false;
                                    I.p0 = true;
                                    I.s = (short) 0;
                                    I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                    d2bVar8.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                                if (d2bVar8.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = d2bVar8.w2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                                if (d2bVar8.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                                I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                                I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                                I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                                I.t = false;
                                I.p0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                                d2bVar8.w0(view, I, false);
                            }
                        }
                    }
                    objArr = true;
                    HashMap hashMap3 = cz7.a;
                    if (v14 != null) {
                        n2 = uh3.n(v14.owner_id);
                        if (n2 != j) {
                        }
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 27), z);
                        if (d2bVar8.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 28), z2);
                        v1 = d2bVar8.v1();
                        if (v1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                        if (d2bVar8.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = d2bVar8.w2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                        if (d2bVar8.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                        I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                        I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                        I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                        I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                        I.t = false;
                        I.p0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                        d2bVar8.w0(view, I, false);
                    }
                } else {
                    j = 0;
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 27), z);
                if (d2bVar8.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, ag6.M0(2131749624, null), new pya(d2bVar8, (byte) 28), z2);
                v1 = d2bVar8.v1();
                if (v1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, ag6.M0(2131749359, null), new pya(d2bVar8, (byte) 29), z3);
                if (d2bVar8.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = d2bVar8.w2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, ag6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749918 : 2131750139, null), new pya(d2bVar8, (byte) 12), z8);
                if (d2bVar8.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new zza(d2bVar8, objArr3 == true ? 1 : 0), z4);
                I.l(R.drawable.menu_transfer, ag6.M0(2131749856, null), new pya(d2bVar8, (byte) 18), d2bVar8.W2 == null || (d2bVar8.Z2 == null && (d2bVar8.s2(v13) || d2bVar8.C1(v13))));
                I.l(R.drawable.menu_feature_paid, ag6.M0(2131749478, null), new pya(d2bVar8, (byte) 19), (d2bVar8.c1() || pz7.o(v13)) ? false : true);
                I.l(R.drawable.menu_edit_price, ag6.M0(2131750215, null), new pya(d2bVar8, (byte) 20), !d2bVar8.c1() && pz7.o(v13));
                I.l(R.drawable.msg_delete, ag6.M0(2131750385, null), new pya(d2bVar8, (byte) 21), !d2bVar8.c1() && pz7.o(v13));
                I.l(R.drawable.msg_view_file, ag6.M0(2131749784, null), new pya(d2bVar8, (byte) 22), (d2bVar8.w2 == null || d2bVar8.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new pya(d2bVar8, (byte) 23), ag6.M0(2131750169, null), d2bVar8.b1(), true);
                I.t = false;
                I.p0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + d2bVar8.s0, -pl.M(2.0f));
                d2bVar8.w0(view, I, false);
                break;
            case 23:
                this.b.O1(true);
                break;
            case 24:
                d2b d2bVar9 = this.b;
                if (!d2bVar9.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (d2bVar9.W2 != null || !d2bVar9.s2(d2bVar9.v1())) {
                            d2bVar9.V1();
                            break;
                        } else {
                            d2bVar9.a2();
                            break;
                        }
                    } else {
                        d2bVar9.d1();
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
                d2b d2bVar10 = this.b;
                TL_stars.TL_starGiftUnique v16 = d2bVar10.v1();
                if (pz7.z(v16)) {
                    if (!d2bVar10.c1()) {
                        pz7.u(d2bVar10.getContext(), d2bVar10.a, d2bVar10.H0, d2bVar10.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!pz7.o(v16)) {
                        d2bVar10.R1();
                        break;
                    } else {
                        d2bVar10.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    d2bVar10.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = d2bVar10.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar10.H0, d2bVar10.getContext());
                            alertDialog$Builder.a.S = ag6.a0(null, null, 2131749824, d2bVar10.n1());
                            alertDialog$Builder.a.U = ag6.M0(2131749825, null);
                            alertDialog$Builder.j(ag6.M0(2131750385, null), new a0b(d2bVar10, v17, objArr5 == true ? 1 : 0));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 1));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            e97 e97Var2 = d2bVar10.y2;
                            if (e97Var2 != null && (message3 = e97Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(d2bVar10.a).getCurrentTime()) {
                                        t6b.j1(d2bVar10.getContext(), d2bVar10.a, null, new b0b(d2bVar10, v17, objArr4 == true ? 1 : 0), d2bVar10.H0);
                                        break;
                                    } else {
                                        Context context = d2bVar10.getContext();
                                        e97 e97Var3 = d2bVar10.y2;
                                        if (e97Var3 != null && (message2 = e97Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                d2bVar10.q2(i2 - ConnectionsManager.getInstance(d2bVar10.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = d2bVar10.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        d2bVar10.q2(i2 - ConnectionsManager.getInstance(d2bVar10.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = d2bVar10.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(d2bVar10.a).getCurrentTime()) {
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
