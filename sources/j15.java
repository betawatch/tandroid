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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j15 extends p61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final jx3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        h50.s(1, hashMap, "1⃣", 3, "2⃣");
        h50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public j15(pb2 pb2Var, int i, ule uleVar) {
        super(pb2Var, i, uleVar);
        this.j0 = new jx3(this, pb2Var, (byte) 6);
    }

    @Override // p61
    public final boolean C() {
        return this.j;
    }

    @Override // p61
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        if (mm1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(dc7Var, mm1Var);
    }

    @Override // p61
    public final void K(dc7 dc7Var, mm1 mm1Var) {
        TLRPC.Message message;
        int i = dc7Var.D;
        z92 z92Var = this.a;
        if (i == 25) {
            mm1 delegate = z92Var.getDelegate();
            if (delegate != null) {
                nm.h3(new oj4(this, delegate, (efc) this.i.k.action, (byte) 10));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            aec aecVar = this.i.k.action;
            tL_premiumGiftOption.amount = aecVar.amount;
            tL_premiumGiftOption.months = dc7.g1(aecVar);
            tL_premiumGiftOption.currency = aecVar.currency;
            dc7 dc7Var2 = this.i;
            if (dc7Var2 != null && (dc7Var2.k.action instanceof efc) && !V()) {
                str = ((efc) this.i.k.action).slug;
            }
            String str2 = str;
            mm1 delegate2 = z92Var.getDelegate();
            if (delegate2 != null) {
                nm.h3(new qp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        dc7 dc7Var3 = this.i;
        if (dc7Var3 == null || (message = dc7Var3.k) == null) {
            return;
        }
        ule uleVar = z92Var.L0.J;
        aec aecVar2 = message.action;
        if (aecVar2 instanceof gfc) {
            Context context = z92Var.getContext();
            TLRPC.Message message2 = dc7Var3.k;
            int i2 = message2.date;
            ukc ukcVar = message2.from_id;
            ukc ukcVar2 = message2.peer_id;
            gfc gfcVar = (gfc) message2.action;
            TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
            starsTransaction.title = null;
            starsTransaction.description = null;
            starsTransaction.photo = null;
            otc otcVar = new otc();
            starsTransaction.peer = otcVar;
            otcVar.peer = ukcVar;
            starsTransaction.date = i2;
            starsTransaction.amount = TL_stars.StarsAmount.ofStars(gfcVar.stars);
            starsTransaction.id = gfcVar.transaction_id;
            starsTransaction.gift = true;
            starsTransaction.sent_by = ukcVar;
            starsTransaction.received_by = ukcVar2;
            l9b.t1(context, false, 0L, this.c, starsTransaction, uleVar);
            return;
        }
        if (aecVar2 instanceof kgc) {
            Context context2 = z92Var.getContext();
            TLRPC.Message message3 = dc7Var3.k;
            int i3 = message3.date;
            ukc ukcVar3 = message3.from_id;
            ukc ukcVar4 = message3.peer_id;
            kgc kgcVar = (kgc) message3.action;
            TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
            starsTransaction2.title = null;
            starsTransaction2.description = null;
            starsTransaction2.photo = null;
            otc otcVar2 = new otc();
            starsTransaction2.peer = otcVar2;
            otcVar2.peer = kgcVar.boost_peer;
            starsTransaction2.date = i3;
            starsTransaction2.amount = TL_stars.StarsAmount.ofStars(kgcVar.stars);
            starsTransaction2.id = kgcVar.transaction_id;
            starsTransaction2.gift = true;
            starsTransaction2.flags |= TLObject.FLAG_13;
            starsTransaction2.giveaway_post_id = kgcVar.giveaway_msg_id;
            starsTransaction2.sent_by = ukcVar3;
            starsTransaction2.received_by = ukcVar4;
            l9b.t1(context2, false, 0L, this.c, starsTransaction2, uleVar);
            return;
        }
        if (aecVar2 instanceof hfc) {
            Context context3 = z92Var.getContext();
            TLRPC.Message message4 = dc7Var3.k;
            int i4 = message4.date;
            ukc ukcVar5 = message4.from_id;
            ukc ukcVar6 = message4.peer_id;
            hfc hfcVar = (hfc) message4.action;
            TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
            starsTransaction3.title = null;
            starsTransaction3.description = null;
            starsTransaction3.photo = null;
            otc otcVar3 = new otc();
            starsTransaction3.peer = otcVar3;
            otcVar3.peer = ukcVar5;
            starsTransaction3.date = i4;
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            starsTransaction3.amount = tL_starsTonAmount;
            tL_starsTonAmount.amount = hfcVar.cryptoAmount;
            starsTransaction3.id = hfcVar.transaction_id;
            starsTransaction3.gift = true;
            starsTransaction3.sent_by = ukcVar5;
            starsTransaction3.received_by = ukcVar6;
            l9b.t1(context3, false, 0L, this.c, starsTransaction3, uleVar);
            return;
        }
        if (aecVar2 instanceof ugc) {
            if (((ugc) aecVar2).forceIn) {
                return;
            }
            v4b v4bVar = new v4b(z92Var.getContext(), this.c, dc7.E0(dc7Var3.k), this.d, null);
            v4bVar.l2(dc7Var3, null);
            v4bVar.show();
            return;
        }
        if (aecVar2 instanceof ygc) {
            if (!((ygc) aecVar2).gift.burned) {
                v4b v4bVar2 = new v4b(z92Var.getContext(), this.c, dc7.E0(dc7Var3.k), this.d, null);
                v4bVar2.l2(dc7Var3, null);
                v4bVar2.show();
                return;
            } else {
                e T = LaunchActivity.T();
                if (T != null) {
                    eu2.v(null, 2131743295, v41.b0(T), R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (aecVar2 instanceof ogc) {
            czb czbVar = ((ogc) aecVar2).theme;
            if (czbVar instanceof ezb) {
                TL_stars.StarGift starGift = ((ezb) czbVar).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    v4b v4bVar3 = new v4b(z92Var.getContext(), this.c, 0L, this.d, null);
                    v4bVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    v4bVar3.show();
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
    @Override // p61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(dc7 dc7Var, boolean z) {
        String str;
        int i;
        dc7 dc7Var2;
        dc7 dc7Var3;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str2;
        int i2;
        TLRPC.Document document3;
        ImageReceiver imageReceiver = this.e;
        int i3 = 0;
        imageReceiver.o0(0);
        aec aecVar = dc7Var.k.action;
        boolean z2 = aecVar instanceof ogc;
        int i4 = this.c;
        if (z2) {
            TL_stars.StarGift starGift = ((ezb) ((ogc) aecVar).theme).gift;
            if (starGift != null) {
                document = hre.e(starGift);
                N(starGift);
            } else {
                document = null;
            }
            i = i4;
            dc7Var3 = null;
        } else {
            if (!(aecVar instanceof ugc)) {
                if (aecVar instanceof ygc) {
                    ygc ygcVar = (ygc) aecVar;
                    if (ygcVar.refunded) {
                        TL_stars.StarGift starGift2 = ygcVar.gift;
                        if (starGift2 != null) {
                            document3 = starGift2.getDocument();
                            document = document3;
                        }
                        document = null;
                    }
                }
                if (aecVar instanceof hfc) {
                    str = t9f.h(i4).g0;
                    if (str == null) {
                        zz6.e0(i4).F();
                        return;
                    }
                } else {
                    str = t9f.h(i4).f0;
                    if (str == null) {
                        zz6.e0(i4).C();
                        return;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = zz6.e0(i4).r0(str);
                ?? r5 = r0;
                if (r0 == null) {
                    r5 = zz6.e0(i4).p0(str);
                }
                if (r5 != 0) {
                    if (dc7Var.D != 30) {
                        String str3 = (String) k0.get(Integer.valueOf(dc7.g1(dc7Var.k.action)));
                        ArrayList<iuc> arrayList = r5.packs;
                        int size = arrayList.size();
                        int i5 = 0;
                        document2 = null;
                        while (i5 < size) {
                            iuc iucVar = arrayList.get(i5);
                            i5++;
                            iuc iucVar2 = iucVar;
                            if (Objects.equals(iucVar2.emoticon, str3)) {
                                ArrayList<Long> arrayList2 = iucVar2.documents;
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
                        aec aecVar2 = dc7Var.k.action;
                        String str4 = "3⃣";
                        if (aecVar2 instanceof hfc) {
                            long j = aecVar2.cryptoAmount;
                            if (j > 10000000000L) {
                                if (j <= 50000000000L) {
                                    str4 = "1⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                        break;
                                    }
                                    iuc iucVar3 = r5.packs.get(i2);
                                    if (TextUtils.equals(iucVar3.emoticon, str4) && !iucVar3.documents.isEmpty()) {
                                        long longValue2 = iucVar3.documents.get(0).longValue();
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
                            long j2 = aecVar2 instanceof gfc ? ((gfc) aecVar2).stars : ((kgc) aecVar2).stars;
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
                        dc7Var2 = r5;
                        str = str2;
                        document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                        dc7Var3 = dc7Var2;
                    }
                    str2 = str;
                    i = i4;
                    dc7Var2 = r5;
                    str = str2;
                    document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                    dc7Var3 = dc7Var2;
                } else {
                    i = i4;
                    dc7Var2 = r5;
                    dc7Var3 = null;
                    document = null;
                }
                this.i0 = dc7Var.n1;
                this.g0 = document;
                if (document != null) {
                    if (str != null) {
                        zz6.e0(i).f1(str, false, dc7Var2 == null);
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
                if (z || dc7Var.D != 18) {
                    O(dc7Var, document, dc7Var3);
                    return;
                } else {
                    imageReceiver.y0 = true;
                    return;
                }
            }
            TL_stars.StarGift starGift3 = ((ugc) aecVar).gift;
            if (starGift3 != null) {
                document3 = starGift3.sticker;
                document = document3;
            }
            document = null;
            dc7Var3 = dc7Var;
            i = i4;
        }
        str = null;
        dc7Var2 = null;
        this.i0 = dc7Var.n1;
        this.g0 = document;
        if (document != null) {
        }
    }

    public final boolean V() {
        dc7 dc7Var = this.i;
        if (dc7Var == null) {
            return false;
        }
        TLRPC.Message message = dc7Var.k;
        aec aecVar = message.action;
        if (((aecVar instanceof efc) || (aecVar instanceof gfc)) && (message.from_id instanceof llc)) {
            return faf.D(mk7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
        }
        return false;
    }

    @Override // p61, o8
    public final boolean i() {
        int i;
        dc7 dc7Var = this.i;
        if (dc7Var == null || (i = dc7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        aec aecVar = dc7Var.k.action;
        return ((aecVar instanceof gfc) || (aecVar instanceof ugc) || (aecVar instanceof ygc)) ? false : true;
    }

    @Override // p61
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
        ukc ukcVar;
        SpannableStringBuilder spannableStringBuilder2;
        dc7 dc7Var = this.i;
        int i3 = dc7Var.D;
        z92 z92Var = this.a;
        int i4 = this.c;
        TextPaint textPaint = this.g;
        if (i3 == 25) {
            int M = this.n - nm.M(16.0f);
            float M2 = nm.M(14.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(M2);
            textPaint.setTextSize(nm.M(13.0f));
            efc efcVar = (efc) this.i.k.action;
            int g1 = dc7.g1(efcVar);
            bxb O0 = mk7.w1(i4).O0(Long.valueOf(-gj3.n(efcVar.boost_peer)));
            String str6 = O0 == null ? null : O0.title;
            boolean z = efcVar.via_giveaway;
            String M0 = efcVar.unclaimed ? fj6.M0(2131753131, null) : fj6.M0(2131753497, null);
            String G = g1 == 12 ? fj6.G(1, "BoldYears", new Object[0]) : fj6.G(g1, "BoldMonths", new Object[0]);
            if (!z) {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(str6 == null ? fj6.M0(2131753265, null) : fj6.a0(null, null, 2131753266, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zt6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            } else if (efcVar.unclaimed) {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(fj6.a0(null, null, 2131753121, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zt6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(fj6.a0(null, null, 2131753262, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zt6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
            }
            String M02 = fj6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M0);
            valueOf2.setSpan(new s6f(nm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            o61 o61Var = this.H;
            if (o61Var != null) {
                nn.release(o61Var.i.a, o61Var.h);
            }
            o61 o61Var2 = new o61(this);
            this.H = o61Var2;
            o61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M02);
            valueOf3.setSpan(new s6f(nm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) z92Var.S("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = p61.H(staticLayout);
            return;
        }
        if (i3 != 30) {
            if (i3 == 31) {
                TL_stars.StarGift starGift2 = ((ezb) ((ogc) dc7Var.k.action).theme).gift;
                StringBuilder sb = new StringBuilder();
                sb.append(starGift2.title);
                sb.append(" #");
                String m = zt6.m(starGift2.num, ',', sb);
                long d1 = dc7Var.d1();
                if (t9f.h(i4).e() == d1) {
                    str2 = null;
                    a0 = fj6.a0(null, null, 2131749268, m);
                } else {
                    str2 = null;
                    a0 = fj6.a0(null, null, 2131749269, gj3.r(i4, d1), m);
                }
                n(null, null, nm.X2(a0), false, fj6.M0(2131749270, str2), 11, null, this.n, true);
                return;
            }
            if (i3 == 18) {
                aec aecVar = dc7Var.k.action;
                TLRPC.TL_textWithEntities tL_textWithEntities = aecVar instanceof ffc ? ((ffc) aecVar).message : aecVar instanceof efc ? ((efc) aecVar).message : null;
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
                    str = null;
                    charSequence2 = null;
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(tL_textWithEntities.text);
                    textPaint.setTextSize(nm.M(13.0f));
                    dc7.b(spannableStringBuilder3, tL_textWithEntities.entities, false, false, true, true, 0);
                    str = null;
                    charSequence2 = dc7.Q5(oz3.m(spannableStringBuilder3, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                }
                if (charSequence2 == null) {
                    charSequence2 = fj6.M0(2131754634, str);
                }
                CharSequence charSequence3 = charSequence2;
                dc7 dc7Var2 = this.i;
                CharSequence M03 = fj6.M0((dc7Var2 == null || !(dc7Var2.k.action instanceof efc) || V()) ? 2131754627 : 2131749349, null);
                int g12 = dc7.g1(dc7Var.k.action);
                if (g12 >= 1) {
                    n(fj6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                } else {
                    n(fj6.H(',', "ActionGiftPremiumTitle2Days", dc7Var.k.action.days), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                }
            }
            return;
        }
        k2d b2 = mk7.w1(i4).b2(Long.valueOf(dc7.E0(dc7Var.k)));
        aec aecVar2 = dc7Var.k.action;
        if (aecVar2 instanceof gfc) {
            n(fj6.H(',', "ActionGiftStarsTitle", (int) ((gfc) aecVar2).stars), null, nm.X2(dc7Var.c4() ? fj6.a0(null, null, 2131754624, faf.l(b2)) : fj6.M0(2131754623, null)), false, fj6.M0(2131754619, null), 11, null, this.n, true);
            return;
        }
        if ((aecVar2 instanceof ygc) && ((ygc) aecVar2).refunded) {
            long e = t9f.h(i4).e();
            ygc ygcVar = (ygc) dc7Var.k.action;
            if (dc7Var.c4() != (!ygcVar.upgrade)) {
                e = dc7.E0(dc7Var.k);
            }
            k2d b22 = mk7.w1(i4).b2(Long.valueOf(e));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) fj6.M0(ygcVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (b22 != null && b22.photo != null) {
                spannableStringBuilder4.append((CharSequence) "a ");
                fe0 fe0Var = new fe0(18.0f, i4, z92Var);
                fe0Var.e(b22);
                spannableStringBuilder4.setSpan(fe0Var, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
            }
            spannableStringBuilder4.append((CharSequence) faf.l(b22));
            n(spannableStringBuilder4, null, fj6.M0(2131750309, null), false, fj6.M0(2131754619, null), 12, fj6.M0(2131749760, null), this.n, true);
            return;
        }
        if (!(aecVar2 instanceof ugc)) {
            if (aecVar2 instanceof hfc) {
                n(fj6.M0(2131754617, null), null, dc7Var.v, false, fj6.M0(2131754619, null), 11, null, this.n, true);
                return;
            } else {
                n(fj6.M0(2131754546, null), null, dc7Var.v, false, fj6.M0(2131754619, null), 11, null, this.n, true);
                return;
            }
        }
        ugc ugcVar = (ugc) aecVar2;
        long j = ugcVar.convert_stars;
        long e2 = t9f.h(i4).e();
        ukc ukcVar2 = ugcVar.peer;
        boolean z2 = ukcVar2 != null && (!ugcVar.prepaid_upgrade || (ukcVar2 instanceof hlc));
        boolean z3 = dc7.E0(dc7Var.k) == e2 && !z2;
        long d12 = dc7Var.d1();
        if (!ugcVar.prepaid_upgrade && (ukcVar = ugcVar.from_id) != null) {
            d12 = gj3.n(ukcVar);
        }
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
        boolean z4 = z2;
        TLObject f2 = mk7.w1(i4).f2(d12);
        long n = gj3.n(ugcVar.to_id);
        boolean z5 = z3;
        TLObject f22 = mk7.w1(i4).f2(n);
        boolean z6 = ugcVar.can_upgrade && !ugcVar.converted && ugcVar.upgrade_stars > 0 && !ugcVar.upgraded;
        if (n != 0 && ugcVar.auction_acquired && f22 != null) {
            spannableStringBuilder5.append((CharSequence) fj6.M0(2131750314, null)).append((CharSequence) " ");
            if (!(f22 instanceof k2d) ? !(!(f22 instanceof bxb) || ((bxb) f22).photo == null) : ((k2d) f22).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                fe0 fe0Var2 = new fe0(18.0f, i4, z92Var);
                sd0 sd0Var = fe0Var2.c;
                sd0Var.q(f22);
                fe0Var2.b.S(f22, sd0Var, null);
                spannableStringBuilder5.setSpan(fe0Var2, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) gj3.t(f22));
        } else if (!z5) {
            spannableStringBuilder5.append((CharSequence) fj6.M0(ugcVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (!(f2 instanceof k2d) ? !(!(f2 instanceof bxb) || ((bxb) f2).photo == null) : ((k2d) f2).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                fe0 fe0Var3 = new fe0(18.0f, i4, z92Var);
                sd0 sd0Var2 = fe0Var3.c;
                sd0Var2.q(f2);
                fe0Var3.b.S(f2, sd0Var2, null);
                spannableStringBuilder5.setSpan(fe0Var3, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) gj3.t(f2));
        } else if (ugcVar.gift_num <= 0 || (starGift = ugcVar.gift) == null || (str3 = starGift.title) == null) {
            spannableStringBuilder5.append((CharSequence) fj6.M0(2131750319, null));
        } else {
            spannableStringBuilder5.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) fj6.E(ugcVar.gift_num, ','));
        }
        boolean z7 = ((dc7Var.c4() && !z5) || !ugcVar.converted) && ugcVar.convert_stars > 0 && ((int) mk7.w1(i4).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i4).getCurrentTime() - dc7Var.k.date) > 0 && !ugcVar.refunded;
        if (ugcVar.refunded) {
            X2 = fj6.M0(2131750345, null);
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = ugcVar.message;
            if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(ugcVar.message.text);
                textPaint.setTextSize(nm.M(13.0f));
                dc7.b(spannableStringBuilder6, ugcVar.message.entities, false, false, true, true, 0);
                X2 = dc7.Q5(oz3.m(spannableStringBuilder6, textPaint.getFontMetricsInt(), false, null, 0), ugcVar.message.entities, textPaint.getFontMetricsInt(), false);
            } else if (ugcVar.auction_acquired) {
                X2 = fj6.a0(null, null, 2131750300, fj6.E(ugcVar.gift.stars + ugcVar.upgrade_stars, ','));
            } else if (z4) {
                X2 = ugcVar.converted ? fj6.H(',', "Gift2ActionConvertedInfo", (int) j) : (!z7 || j <= 0) ? nm.X2(fj6.M0(2131750338, null)) : nm.X2(fj6.H(',', "Gift2ActionInfoChannel", (int) j));
            } else if (z5) {
                X2 = (!ugcVar.converted || j <= 0) ? ugcVar.can_upgrade ? nm.X2(fj6.M0(2131750322, null)) : nm.X2(fj6.M0(2131750323, null)) : fj6.H(',', "Gift2ActionConvertedInfo", (int) j);
            } else if (z6) {
                X2 = nm.X2(dc7Var.c4() ? fj6.a0(null, null, 2131750310, faf.l(b2)) : fj6.M0(2131750311, null));
            } else {
                X2 = dc7Var.c4() ? (!z7 || j <= 0) ? ugcVar.can_upgrade ? nm.X2(fj6.a0(null, null, 2131750331, faf.l(b2))) : nm.X2(fj6.a0(null, null, 2131750332, faf.l(b2))) : nm.X2(fj6.K("Gift2ActionOutInfo", (int) j, ',', faf.l(b2))) : ugcVar.converted ? fj6.H(',', "Gift2ActionConvertedInfo", (int) j) : ugcVar.saved ? !z7 ? fj6.M0(2131750346, null) : fj6.M0(2131750325, null) : !z7 ? fj6.M0(2131750347, null) : nm.X2(fj6.H(',', "Gift2ActionInfo", (int) j));
            }
        }
        TL_stars.StarGift starGift3 = ugcVar.gift;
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
            str5 = fj6.a0(null, null, 2131750013, objArr);
        }
        CharSequence M04 = fj6.M0(2131754619, str4);
        CharSequence charSequence4 = M04;
        charSequence4 = M04;
        if (!dc7Var.c4() && z6) {
            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
            spannableStringBuilder7.append("^  ");
            to2 to2Var = new to2(R.drawable.gift_unpack, 0);
            to2Var.L = 0.8f;
            to2Var.M = 0.8f;
            spannableStringBuilder7.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder7.append(fj6.M0(2131749751, null));
            charSequence4 = spannableStringBuilder7;
        }
        TL_stars.StarGift starGift4 = ugcVar.gift;
        if (starGift4 == null || starGift4.released_by == null || (q = gj3.q(mk7.w1(i4).f2(gj3.n(ugcVar.gift.released_by)))) == null) {
            spannableStringBuilder = null;
        } else {
            String a02 = fj6.a0(null, null, 2131750327, "@".concat(q));
            int[] iArr = v4b.E3;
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
                spannableStringBuilder.setSpan(new ab2((byte) 1), indexOf, i + indexOf, 0);
            }
        }
        n(spannableStringBuilder5, spannableStringBuilder, X2, false, charSequence4, 11, str5, this.n, true);
    }

    @Override // p61
    public final int x() {
        dc7 dc7Var = this.i;
        if (dc7Var == null || dc7Var.D != 30) {
            return 0;
        }
        return nm.M(16.0f);
    }

    @Override // p61
    public final int z() {
        dc7 dc7Var = this.i;
        return (dc7Var == null || dc7Var.D != 30) ? 16 : 14;
    }
}
