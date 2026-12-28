// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i15 extends o61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final ix3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        h50.s(1, hashMap, "1⃣", 3, "2⃣");
        h50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public i15(ob2 ob2Var, int i, wie wieVar) {
        super(ob2Var, i, wieVar);
        this.j0 = new ix3(this, ob2Var, (byte) 6);
    }

    @Override // o61
    public final boolean C() {
        return this.j;
    }

    @Override // o61
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        if (lm1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(xa7Var, lm1Var);
    }

    @Override // o61
    public final void K(xa7 xa7Var, lm1 lm1Var) {
        TLRPC.Message message;
        int i = xa7Var.D;
        y92 y92Var = this.a;
        if (i == 25) {
            lm1 delegate = y92Var.getDelegate();
            if (delegate != null) {
                nm.h3(new rj4(this, delegate, (mcc) this.i.k.action, (byte) 9));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            ibc ibcVar = this.i.k.action;
            tL_premiumGiftOption.amount = ibcVar.amount;
            tL_premiumGiftOption.months = xa7.g1(ibcVar);
            tL_premiumGiftOption.currency = ibcVar.currency;
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (xa7Var2.k.action instanceof mcc) && !V()) {
                str = ((mcc) this.i.k.action).slug;
            }
            String str2 = str;
            lm1 delegate2 = y92Var.getDelegate();
            if (delegate2 != null) {
                nm.h3(new mp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        xa7 xa7Var3 = this.i;
        if (xa7Var3 == null || (message = xa7Var3.k) == null) {
            return;
        }
        wie wieVar = y92Var.L0.J;
        ibc ibcVar2 = message.action;
        if (ibcVar2 instanceof occ) {
            Context context = y92Var.getContext();
            TLRPC.Message message2 = xa7Var3.k;
            int i2 = message2.date;
            cic cicVar = message2.from_id;
            cic cicVar2 = message2.peer_id;
            occ occVar = (occ) message2.action;
            TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
            starsTransaction.title = null;
            starsTransaction.description = null;
            starsTransaction.photo = null;
            wqc wqcVar = new wqc();
            starsTransaction.peer = wqcVar;
            wqcVar.peer = cicVar;
            starsTransaction.date = i2;
            starsTransaction.amount = TL_stars.StarsAmount.ofStars(occVar.stars);
            starsTransaction.id = occVar.transaction_id;
            starsTransaction.gift = true;
            starsTransaction.sent_by = cicVar;
            starsTransaction.received_by = cicVar2;
            s7b.t1(context, false, 0L, this.c, starsTransaction, wieVar);
            return;
        }
        if (ibcVar2 instanceof sdc) {
            Context context2 = y92Var.getContext();
            TLRPC.Message message3 = xa7Var3.k;
            int i3 = message3.date;
            cic cicVar3 = message3.from_id;
            cic cicVar4 = message3.peer_id;
            sdc sdcVar = (sdc) message3.action;
            TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
            starsTransaction2.title = null;
            starsTransaction2.description = null;
            starsTransaction2.photo = null;
            wqc wqcVar2 = new wqc();
            starsTransaction2.peer = wqcVar2;
            wqcVar2.peer = sdcVar.boost_peer;
            starsTransaction2.date = i3;
            starsTransaction2.amount = TL_stars.StarsAmount.ofStars(sdcVar.stars);
            starsTransaction2.id = sdcVar.transaction_id;
            starsTransaction2.gift = true;
            starsTransaction2.flags |= TLObject.FLAG_13;
            starsTransaction2.giveaway_post_id = sdcVar.giveaway_msg_id;
            starsTransaction2.sent_by = cicVar3;
            starsTransaction2.received_by = cicVar4;
            s7b.t1(context2, false, 0L, this.c, starsTransaction2, wieVar);
            return;
        }
        if (ibcVar2 instanceof pcc) {
            Context context3 = y92Var.getContext();
            TLRPC.Message message4 = xa7Var3.k;
            int i4 = message4.date;
            cic cicVar5 = message4.from_id;
            cic cicVar6 = message4.peer_id;
            pcc pccVar = (pcc) message4.action;
            TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
            starsTransaction3.title = null;
            starsTransaction3.description = null;
            starsTransaction3.photo = null;
            wqc wqcVar3 = new wqc();
            starsTransaction3.peer = wqcVar3;
            wqcVar3.peer = cicVar5;
            starsTransaction3.date = i4;
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            starsTransaction3.amount = tL_starsTonAmount;
            tL_starsTonAmount.amount = pccVar.cryptoAmount;
            starsTransaction3.id = pccVar.transaction_id;
            starsTransaction3.gift = true;
            starsTransaction3.sent_by = cicVar5;
            starsTransaction3.received_by = cicVar6;
            s7b.t1(context3, false, 0L, this.c, starsTransaction3, wieVar);
            return;
        }
        if (ibcVar2 instanceof cec) {
            if (((cec) ibcVar2).forceIn) {
                return;
            }
            c3b c3bVar = new c3b(y92Var.getContext(), this.c, xa7.E0(xa7Var3.k), this.d, null);
            c3bVar.l2(xa7Var3, null);
            c3bVar.show();
            return;
        }
        if (ibcVar2 instanceof gec) {
            if (!((gec) ibcVar2).gift.burned) {
                c3b c3bVar2 = new c3b(y92Var.getContext(), this.c, xa7.E0(xa7Var3.k), this.d, null);
                c3bVar2.l2(xa7Var3, null);
                c3bVar2.show();
                return;
            } else {
                e T = LaunchActivity.T();
                if (T != null) {
                    du2.v(null, 2131743329, u41.b0(T), R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (ibcVar2 instanceof wdc) {
            uwb uwbVar = ((wdc) ibcVar2).theme;
            if (uwbVar instanceof wwb) {
                TL_stars.StarGift starGift = ((wwb) uwbVar).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    c3b c3bVar3 = new c3b(y92Var.getContext(), this.c, 0L, this.d, null);
                    c3bVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    c3bVar3.show();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f A[EDGE_INSN: B:105:0x011f->B:101:0x011f BREAK  A[LOOP:1: B:75:0x00d4->B:103:0x011c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v5, types: [org.telegram.tgnet.TLRPC$messages_StickerSet] */
    @Override // o61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(xa7 xa7Var, boolean z) {
        String str;
        int i;
        xa7 xa7Var2;
        xa7 xa7Var3;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str2;
        int i2;
        TLRPC.Document document3;
        ImageReceiver imageReceiver = this.e;
        int i3 = 0;
        imageReceiver.o0(0);
        ibc ibcVar = xa7Var.k.action;
        boolean z2 = ibcVar instanceof wdc;
        int i4 = this.c;
        if (z2) {
            TL_stars.StarGift starGift = ((wwb) ((wdc) ibcVar).theme).gift;
            if (starGift != null) {
                document = goe.e(starGift);
                N(starGift);
            } else {
                document = null;
            }
            i = i4;
            xa7Var3 = null;
        } else {
            if (!(ibcVar instanceof cec)) {
                if (ibcVar instanceof gec) {
                    gec gecVar = (gec) ibcVar;
                    if (gecVar.refunded) {
                        TL_stars.StarGift starGift2 = gecVar.gift;
                        if (starGift2 != null) {
                            document3 = starGift2.getDocument();
                            document = document3;
                        }
                        document = null;
                    }
                }
                if (ibcVar instanceof pcc) {
                    str = b6f.h(i4).g0;
                    if (str == null) {
                        sy6.e0(i4).F();
                        return;
                    }
                } else {
                    str = b6f.h(i4).f0;
                    if (str == null) {
                        sy6.e0(i4).C();
                        return;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = sy6.e0(i4).r0(str);
                ?? r5 = r0;
                if (r0 == null) {
                    r5 = sy6.e0(i4).p0(str);
                }
                if (r5 != 0) {
                    if (xa7Var.D != 30) {
                        String str3 = (String) k0.get(Integer.valueOf(xa7.g1(xa7Var.k.action)));
                        ArrayList<qrc> arrayList = r5.packs;
                        int size = arrayList.size();
                        int i5 = 0;
                        document2 = null;
                        while (i5 < size) {
                            qrc qrcVar = arrayList.get(i5);
                            i5++;
                            qrc qrcVar2 = qrcVar;
                            if (Objects.equals(qrcVar2.emoticon, str3)) {
                                ArrayList<Long> arrayList2 = qrcVar2.documents;
                                int size2 = arrayList2.size();
                                int i6 = i3;
                                while (i6 < size2) {
                                    Long l = arrayList2.get(i6);
                                    i6++;
                                    long longValue = l.longValue();
                                    ArrayList<TLRPC.Document> arrayList3 = r5.documents;
                                    int size3 = arrayList3.size();
                                    str2 = str;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= size3) {
                                            i = i4;
                                            break;
                                        }
                                        TLRPC.Document document4 = arrayList3.get(i7);
                                        i7++;
                                        int i8 = size3;
                                        TLRPC.Document document5 = document4;
                                        i = i4;
                                        ArrayList<TLRPC.Document> arrayList4 = arrayList3;
                                        if (document5.id == longValue) {
                                            document2 = document5;
                                            break;
                                        } else {
                                            i4 = i;
                                            size3 = i8;
                                            arrayList3 = arrayList4;
                                        }
                                    }
                                    if (document2 != null) {
                                        break;
                                    }
                                    str = str2;
                                    i4 = i;
                                }
                            }
                            str2 = str;
                            i = i4;
                            if (document2 != null) {
                                break;
                            }
                            str = str2;
                            i4 = i;
                            i3 = 0;
                        }
                    } else {
                        ibc ibcVar2 = xa7Var.k.action;
                        String str4 = "3⃣";
                        if (ibcVar2 instanceof pcc) {
                            long j = ibcVar2.cryptoAmount;
                            if (j > 10000000000L) {
                                if (j <= 50000000000L) {
                                    str4 = "1⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                        break;
                                    }
                                    qrc qrcVar3 = r5.packs.get(i2);
                                    if (TextUtils.equals(qrcVar3.emoticon, str4) && !qrcVar3.documents.isEmpty()) {
                                        long longValue2 = qrcVar3.documents.get(0).longValue();
                                        for (int i9 = 0; i9 < r5.documents.size(); i9++) {
                                            document2 = r5.documents.get(i9);
                                            if (document2 != null && document2.id == longValue2) {
                                                break;
                                            }
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                                document2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            document2 = null;
                        } else {
                            long j2 = ibcVar2 instanceof occ ? ((occ) ibcVar2).stars : ((sdc) ibcVar2).stars;
                            if (j2 > 1000) {
                                if (j2 >= 2500) {
                                    str4 = "4⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                    }
                                    i2++;
                                }
                                document2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            document2 = null;
                        }
                        xa7Var2 = r5;
                        str = str2;
                        document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                        xa7Var3 = xa7Var2;
                    }
                    str2 = str;
                    i = i4;
                    xa7Var2 = r5;
                    str = str2;
                    document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                    xa7Var3 = xa7Var2;
                } else {
                    i = i4;
                    xa7Var2 = r5;
                    xa7Var3 = null;
                    document = null;
                }
                this.i0 = xa7Var.n1;
                this.g0 = document;
                if (document != null) {
                    if (str != null) {
                        sy6.e0(i).f1(str, false, xa7Var2 == null);
                        return;
                    }
                    return;
                }
                imageReceiver.k1 = this.j ? null : this.j0;
                this.h0 = null;
                int i10 = 0;
                while (true) {
                    if (i10 >= document.video_thumbs.size()) {
                        break;
                    }
                    if ("f".equals(document.video_thumbs.get(i10).type)) {
                        this.h0 = document.video_thumbs.get(i10);
                        break;
                    }
                    i10++;
                }
                if (z || xa7Var.D != 18) {
                    O(xa7Var, document, xa7Var3);
                    return;
                } else {
                    imageReceiver.y0 = true;
                    return;
                }
            }
            TL_stars.StarGift starGift3 = ((cec) ibcVar).gift;
            if (starGift3 != null) {
                document3 = starGift3.sticker;
                document = document3;
            }
            document = null;
            xa7Var3 = xa7Var;
            i = i4;
        }
        str = null;
        xa7Var2 = null;
        this.i0 = xa7Var.n1;
        this.g0 = document;
        if (document != null) {
        }
    }

    public final boolean V() {
        xa7 xa7Var = this.i;
        if (xa7Var == null) {
            return false;
        }
        TLRPC.Message message = xa7Var.k;
        ibc ibcVar = message.action;
        if (((ibcVar instanceof mcc) || (ibcVar instanceof occ)) && (message.from_id instanceof tic)) {
            return n6f.D(gj7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
        }
        return false;
    }

    @Override // o61, o8
    public final boolean i() {
        int i;
        xa7 xa7Var = this.i;
        if (xa7Var == null || (i = xa7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        ibc ibcVar = xa7Var.k.action;
        return ((ibcVar instanceof occ) || (ibcVar instanceof cec) || (ibcVar instanceof gec)) ? false : true;
    }

    @Override // o61
    public final void l(CharSequence charSequence) {
        String str;
        CharSequence charSequence2;
        String str2;
        String a0;
        TL_stars.StarGift starGift;
        String str3;
        CharSequence X2;
        String str4;
        String str5;
        SpannableStringBuilder spannableStringBuilder;
        String q;
        int i;
        int i2;
        char c;
        Object valueOf;
        cic cicVar;
        SpannableStringBuilder spannableStringBuilder2;
        xa7 xa7Var = this.i;
        int i3 = xa7Var.D;
        y92 y92Var = this.a;
        int i4 = this.c;
        TextPaint textPaint = this.g;
        if (i3 == 25) {
            int M = this.n - nm.M(16.0f);
            float M2 = nm.M(14.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(M2);
            textPaint.setTextSize(nm.M(13.0f));
            mcc mccVar = (mcc) this.i.k.action;
            int g1 = xa7.g1(mccVar);
            tub O0 = gj7.w1(i4).O0(Long.valueOf(-fj3.n(mccVar.boost_peer)));
            String str6 = O0 == null ? null : O0.title;
            boolean z = mccVar.via_giveaway;
            String M0 = mccVar.unclaimed ? ki6.M0(2131753131, null) : ki6.M0(2131753497, null);
            String G = g1 == 12 ? ki6.G(1, "BoldYears", new Object[0]) : ki6.G(g1, "BoldMonths", new Object[0]);
            if (!z) {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(str6 == null ? ki6.M0(2131753265, null) : ki6.a0(null, null, 2131753266, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                ss6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            } else if (mccVar.unclaimed) {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(ki6.a0(null, null, 2131753121, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                ss6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(ki6.a0(null, null, 2131753262, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                ss6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
            }
            String M02 = ki6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M0);
            valueOf2.setSpan(new a3f(nm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            n61 n61Var = this.H;
            if (n61Var != null) {
                nn.release(n61Var.i.a, n61Var.h);
            }
            n61 n61Var2 = new n61(this);
            this.H = n61Var2;
            n61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M02);
            valueOf3.setSpan(new a3f(nm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) y92Var.S("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = o61.H(staticLayout);
            return;
        }
        if (i3 != 30) {
            if (i3 == 31) {
                TL_stars.StarGift starGift2 = ((wwb) ((wdc) xa7Var.k.action).theme).gift;
                StringBuilder sb = new StringBuilder();
                sb.append(starGift2.title);
                sb.append(" #");
                String m = ss6.m(starGift2.num, ',', sb);
                long d1 = xa7Var.d1();
                if (b6f.h(i4).e() == d1) {
                    str2 = null;
                    a0 = ki6.a0(null, null, 2131749268, m);
                } else {
                    str2 = null;
                    a0 = ki6.a0(null, null, 2131749269, fj3.r(i4, d1), m);
                }
                n(null, null, nm.X2(a0), false, ki6.M0(2131749270, str2), 11, null, this.n, true);
                return;
            }
            if (i3 == 18) {
                ibc ibcVar = xa7Var.k.action;
                TLRPC.TL_textWithEntities tL_textWithEntities = ibcVar instanceof ncc ? ((ncc) ibcVar).message : ibcVar instanceof mcc ? ((mcc) ibcVar).message : null;
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
                    str = null;
                    charSequence2 = null;
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(tL_textWithEntities.text);
                    textPaint.setTextSize(nm.M(13.0f));
                    xa7.b(spannableStringBuilder3, tL_textWithEntities.entities, false, false, true, true, 0);
                    str = null;
                    charSequence2 = xa7.P5(nz3.m(spannableStringBuilder3, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                }
                if (charSequence2 == null) {
                    charSequence2 = ki6.M0(2131754634, str);
                }
                CharSequence charSequence3 = charSequence2;
                xa7 xa7Var2 = this.i;
                CharSequence M03 = ki6.M0((xa7Var2 == null || !(xa7Var2.k.action instanceof mcc) || V()) ? 2131754627 : 2131749349, null);
                int g12 = xa7.g1(xa7Var.k.action);
                if (g12 >= 1) {
                    n(ki6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                } else {
                    n(ki6.H(',', "ActionGiftPremiumTitle2Days", xa7Var.k.action.days), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                }
            }
            return;
        }
        qzc b2 = gj7.w1(i4).b2(Long.valueOf(xa7.E0(xa7Var.k)));
        ibc ibcVar2 = xa7Var.k.action;
        if (ibcVar2 instanceof occ) {
            n(ki6.H(',', "ActionGiftStarsTitle", (int) ((occ) ibcVar2).stars), null, nm.X2(xa7Var.b4() ? ki6.a0(null, null, 2131754624, n6f.l(b2)) : ki6.M0(2131754623, null)), false, ki6.M0(2131754619, null), 11, null, this.n, true);
            return;
        }
        if ((ibcVar2 instanceof gec) && ((gec) ibcVar2).refunded) {
            long e = b6f.h(i4).e();
            gec gecVar = (gec) xa7Var.k.action;
            if (xa7Var.b4() != (!gecVar.upgrade)) {
                e = xa7.E0(xa7Var.k);
            }
            qzc b22 = gj7.w1(i4).b2(Long.valueOf(e));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) ki6.M0(gecVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (b22 != null && b22.photo != null) {
                spannableStringBuilder4.append((CharSequence) "a ");
                fe0 fe0Var = new fe0(18.0f, i4, y92Var);
                fe0Var.e(b22);
                spannableStringBuilder4.setSpan(fe0Var, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
            }
            spannableStringBuilder4.append((CharSequence) n6f.l(b22));
            n(spannableStringBuilder4, null, ki6.M0(2131750309, null), false, ki6.M0(2131754619, null), 12, ki6.M0(2131749760, null), this.n, true);
            return;
        }
        if (!(ibcVar2 instanceof cec)) {
            if (ibcVar2 instanceof pcc) {
                n(ki6.M0(2131754617, null), null, xa7Var.v, false, ki6.M0(2131754619, null), 11, null, this.n, true);
                return;
            } else {
                n(ki6.M0(2131754546, null), null, xa7Var.v, false, ki6.M0(2131754619, null), 11, null, this.n, true);
                return;
            }
        }
        cec cecVar = (cec) ibcVar2;
        long j = cecVar.convert_stars;
        long e2 = b6f.h(i4).e();
        cic cicVar2 = cecVar.peer;
        boolean z2 = cicVar2 != null && (!cecVar.prepaid_upgrade || (cicVar2 instanceof pic));
        boolean z3 = xa7.E0(xa7Var.k) == e2 && !z2;
        long d12 = xa7Var.d1();
        if (!cecVar.prepaid_upgrade && (cicVar = cecVar.from_id) != null) {
            d12 = fj3.n(cicVar);
        }
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
        boolean z4 = z2;
        TLObject f2 = gj7.w1(i4).f2(d12);
        long n = fj3.n(cecVar.to_id);
        boolean z5 = z3;
        TLObject f22 = gj7.w1(i4).f2(n);
        boolean z6 = cecVar.can_upgrade && !cecVar.converted && cecVar.upgrade_stars > 0 && !cecVar.upgraded;
        if (n != 0 && cecVar.auction_acquired && f22 != null) {
            spannableStringBuilder5.append((CharSequence) ki6.M0(2131750314, null)).append((CharSequence) " ");
            if (!(f22 instanceof qzc) ? !(!(f22 instanceof tub) || ((tub) f22).photo == null) : ((qzc) f22).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                fe0 fe0Var2 = new fe0(18.0f, i4, y92Var);
                sd0 sd0Var = fe0Var2.c;
                sd0Var.q(f22);
                fe0Var2.b.S(f22, sd0Var, null);
                spannableStringBuilder5.setSpan(fe0Var2, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) fj3.t(f22));
        } else if (!z5) {
            spannableStringBuilder5.append((CharSequence) ki6.M0(cecVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (!(f2 instanceof qzc) ? !(!(f2 instanceof tub) || ((tub) f2).photo == null) : ((qzc) f2).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                fe0 fe0Var3 = new fe0(18.0f, i4, y92Var);
                sd0 sd0Var2 = fe0Var3.c;
                sd0Var2.q(f2);
                fe0Var3.b.S(f2, sd0Var2, null);
                spannableStringBuilder5.setSpan(fe0Var3, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) fj3.t(f2));
        } else if (cecVar.gift_num <= 0 || (starGift = cecVar.gift) == null || (str3 = starGift.title) == null) {
            spannableStringBuilder5.append((CharSequence) ki6.M0(2131750319, null));
        } else {
            spannableStringBuilder5.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) ki6.E(cecVar.gift_num, ','));
        }
        boolean z7 = ((xa7Var.b4() && !z5) || !cecVar.converted) && cecVar.convert_stars > 0 && ((int) gj7.w1(i4).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i4).getCurrentTime() - xa7Var.k.date) > 0 && !cecVar.refunded;
        if (cecVar.refunded) {
            X2 = ki6.M0(2131750345, null);
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = cecVar.message;
            if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(cecVar.message.text);
                textPaint.setTextSize(nm.M(13.0f));
                xa7.b(spannableStringBuilder6, cecVar.message.entities, false, false, true, true, 0);
                X2 = xa7.P5(nz3.m(spannableStringBuilder6, textPaint.getFontMetricsInt(), false, null, 0), cecVar.message.entities, textPaint.getFontMetricsInt(), false);
            } else if (cecVar.auction_acquired) {
                X2 = ki6.a0(null, null, 2131750300, ki6.E(cecVar.gift.stars + cecVar.upgrade_stars, ','));
            } else if (z4) {
                X2 = cecVar.converted ? ki6.H(',', "Gift2ActionConvertedInfo", (int) j) : (!z7 || j <= 0) ? nm.X2(ki6.M0(2131750338, null)) : nm.X2(ki6.H(',', "Gift2ActionInfoChannel", (int) j));
            } else if (z5) {
                X2 = (!cecVar.converted || j <= 0) ? cecVar.can_upgrade ? nm.X2(ki6.M0(2131750322, null)) : nm.X2(ki6.M0(2131750323, null)) : ki6.H(',', "Gift2ActionConvertedInfo", (int) j);
            } else if (z6) {
                X2 = nm.X2(xa7Var.b4() ? ki6.a0(null, null, 2131750310, n6f.l(b2)) : ki6.M0(2131750311, null));
            } else {
                X2 = xa7Var.b4() ? (!z7 || j <= 0) ? cecVar.can_upgrade ? nm.X2(ki6.a0(null, null, 2131750331, n6f.l(b2))) : nm.X2(ki6.a0(null, null, 2131750332, n6f.l(b2))) : nm.X2(ki6.K("Gift2ActionOutInfo", (int) j, ',', n6f.l(b2))) : cecVar.converted ? ki6.H(',', "Gift2ActionConvertedInfo", (int) j) : cecVar.saved ? !z7 ? ki6.M0(2131750346, null) : ki6.M0(2131750325, null) : !z7 ? ki6.M0(2131750347, null) : nm.X2(ki6.H(',', "Gift2ActionInfo", (int) j));
            }
        }
        TL_stars.StarGift starGift3 = cecVar.gift;
        if (starGift3 == null || !starGift3.limited) {
            str4 = null;
            str5 = null;
        } else {
            int i5 = starGift3.availability_total;
            if (i5 > 1500) {
                c = 0;
                valueOf = nm.p0(i5, 0);
            } else {
                c = 0;
                valueOf = Integer.valueOf(i5);
            }
            Object[] objArr = new Object[1];
            objArr[c] = valueOf;
            str4 = null;
            str5 = ki6.a0(null, null, 2131750013, objArr);
        }
        CharSequence M04 = ki6.M0(2131754619, str4);
        CharSequence charSequence4 = M04;
        charSequence4 = M04;
        if (!xa7Var.b4() && z6) {
            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
            spannableStringBuilder7.append("^  ");
            so2 so2Var = new so2(R.drawable.gift_unpack, 0);
            so2Var.L = 0.8f;
            so2Var.M = 0.8f;
            spannableStringBuilder7.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder7.append(ki6.M0(2131749751, null));
            charSequence4 = spannableStringBuilder7;
        }
        TL_stars.StarGift starGift4 = cecVar.gift;
        if (starGift4 == null || starGift4.released_by == null || (q = fj3.q(gj7.w1(i4).f2(fj3.n(cecVar.gift.released_by)))) == null) {
            spannableStringBuilder = null;
        } else {
            String a02 = ki6.a0(null, null, 2131750327, "@".concat(q));
            int[] iArr = c3b.E3;
            int indexOf = a02.indexOf("**");
            int indexOf2 = a02.indexOf("**", indexOf + 1);
            String replace = a02.replace("**", "");
            if (indexOf < 0 || indexOf2 < 0 || (i2 = indexOf2 - indexOf) <= 2) {
                indexOf = -1;
                i = 0;
            } else {
                i = i2 - 2;
            }
            spannableStringBuilder = new SpannableStringBuilder(replace);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new za2((byte) 1), indexOf, i + indexOf, 0);
            }
        }
        n(spannableStringBuilder5, spannableStringBuilder, X2, false, charSequence4, 11, str5, this.n, true);
    }

    @Override // o61
    public final int x() {
        xa7 xa7Var = this.i;
        if (xa7Var == null || xa7Var.D != 30) {
            return 0;
        }
        return nm.M(16.0f);
    }

    @Override // o61
    public final int z() {
        xa7 xa7Var = this.i;
        return (xa7Var == null || xa7Var.D != 30) ? 16 : 14;
    }
}
