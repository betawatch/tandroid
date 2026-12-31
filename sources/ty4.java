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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ty4 extends d61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public dbd h0;
    public boolean i0;
    public final sv3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        c50.s(1, hashMap, "1⃣", 3, "2⃣");
        c50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public ty4(ha2 ha2Var, int i, wue wueVar) {
        super(ha2Var, i, wueVar);
        this.j0 = new sv3(this, ha2Var, (byte) 6);
    }

    @Override // d61
    public final boolean C() {
        return this.j;
    }

    @Override // d61
    public final void I(z77 z77Var, tl1 tl1Var) {
        if (tl1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(z77Var, tl1Var);
    }

    @Override // d61
    public final void K(z77 z77Var, tl1 tl1Var) {
        fac facVar;
        int i = z77Var.D;
        s82 s82Var = this.a;
        if (i == 25) {
            tl1 delegate = s82Var.getDelegate();
            if (delegate != null) {
                pm.h3(new ih4(this, delegate, (mbc) this.i.k.action, (byte) 10));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            gac gacVar = this.i.k.action;
            tL_premiumGiftOption.amount = gacVar.amount;
            tL_premiumGiftOption.months = z77.g1(gacVar);
            tL_premiumGiftOption.currency = gacVar.currency;
            z77 z77Var2 = this.i;
            if (z77Var2 != null && (z77Var2.k.action instanceof mbc) && !V()) {
                str = ((mbc) this.i.k.action).slug;
            }
            String str2 = str;
            tl1 delegate2 = s82Var.getDelegate();
            if (delegate2 != null) {
                pm.h3(new wo1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        z77 z77Var3 = this.i;
        if (z77Var3 == null || (facVar = z77Var3.k) == null) {
            return;
        }
        wue wueVar = s82Var.L0.J;
        gac gacVar2 = facVar.action;
        if (gacVar2 instanceof rbc) {
            Context context = s82Var.getContext();
            fac facVar2 = z77Var3.k;
            int i2 = facVar2.date;
            bnc bncVar = facVar2.from_id;
            bnc bncVar2 = facVar2.peer_id;
            rbc rbcVar = (rbc) facVar2.action;
            uyc uycVar = new uyc();
            uycVar.title = null;
            uycVar.description = null;
            uycVar.photo = null;
            myc mycVar = new myc();
            uycVar.peer = mycVar;
            mycVar.peer = bncVar;
            uycVar.date = i2;
            uycVar.amount = zbi.b(rbcVar.stars);
            uycVar.id = rbcVar.transaction_id;
            uycVar.gift = true;
            uycVar.sent_by = bncVar;
            uycVar.received_by = bncVar2;
            n2b.t1(context, false, 0L, this.c, uycVar, wueVar);
            return;
        }
        if (gacVar2 instanceof vcc) {
            Context context2 = s82Var.getContext();
            fac facVar3 = z77Var3.k;
            int i3 = facVar3.date;
            bnc bncVar3 = facVar3.from_id;
            bnc bncVar4 = facVar3.peer_id;
            vcc vccVar = (vcc) facVar3.action;
            uyc uycVar2 = new uyc();
            uycVar2.title = null;
            uycVar2.description = null;
            uycVar2.photo = null;
            myc mycVar2 = new myc();
            uycVar2.peer = mycVar2;
            mycVar2.peer = vccVar.boost_peer;
            uycVar2.date = i3;
            uycVar2.amount = zbi.b(vccVar.stars);
            uycVar2.id = vccVar.transaction_id;
            uycVar2.gift = true;
            uycVar2.flags |= TLObject.FLAG_13;
            uycVar2.giveaway_post_id = vccVar.giveaway_msg_id;
            uycVar2.sent_by = bncVar3;
            uycVar2.received_by = bncVar4;
            n2b.t1(context2, false, 0L, this.c, uycVar2, wueVar);
            return;
        }
        if (gacVar2 instanceof sbc) {
            Context context3 = s82Var.getContext();
            fac facVar4 = z77Var3.k;
            int i4 = facVar4.date;
            bnc bncVar5 = facVar4.from_id;
            bnc bncVar6 = facVar4.peer_id;
            sbc sbcVar = (sbc) facVar4.action;
            uyc uycVar3 = new uyc();
            uycVar3.title = null;
            uycVar3.description = null;
            uycVar3.photo = null;
            myc mycVar3 = new myc();
            uycVar3.peer = mycVar3;
            mycVar3.peer = bncVar5;
            uycVar3.date = i4;
            zxc zxcVar = new zxc();
            uycVar3.amount = zxcVar;
            zxcVar.amount = sbcVar.cryptoAmount;
            uycVar3.id = sbcVar.transaction_id;
            uycVar3.gift = true;
            uycVar3.sent_by = bncVar5;
            uycVar3.received_by = bncVar6;
            n2b.t1(context3, false, 0L, this.c, uycVar3, wueVar);
            return;
        }
        if (gacVar2 instanceof hdc) {
            if (((hdc) gacVar2).forceIn) {
                return;
            }
            zxa zxaVar = new zxa(s82Var.getContext(), this.c, z77.E0(z77Var3.k), this.d, null);
            zxaVar.m2(z77Var3, null);
            zxaVar.show();
            return;
        }
        if (gacVar2 instanceof ldc) {
            if (!((ldc) gacVar2).gift.burned) {
                zxa zxaVar2 = new zxa(s82Var.getContext(), this.c, z77.E0(z77Var3.k), this.d, null);
                zxaVar2.m2(z77Var3, null);
                zxaVar2.show();
                return;
            } else {
                e T = LaunchActivity.T();
                if (T != null) {
                    os2.v(null, 2131743293, j41.b0(T), R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (gacVar2 instanceof adc) {
            dtb dtbVar = ((adc) gacVar2).theme;
            if (dtbVar instanceof ftb) {
                fwc fwcVar = ((ftb) dtbVar).gift;
                if (fwcVar instanceof nxc) {
                    zxa zxaVar3 = new zxa(s82Var.getContext(), this.c, 0L, this.d, null);
                    zxaVar3.p2(fwcVar.slug, (nxc) fwcVar, null);
                    zxaVar3.show();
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
    /* JADX WARN: Type inference failed for: r5v5, types: [dpd] */
    @Override // d61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(z77 z77Var, boolean z) {
        String str;
        int i;
        z77 z77Var2;
        z77 z77Var3;
        TLRPC.Document document;
        TLRPC.Document document2;
        String str2;
        int i2;
        TLRPC.Document b;
        ImageReceiver imageReceiver = this.e;
        int i3 = 0;
        imageReceiver.o0(0);
        gac gacVar = z77Var.k.action;
        boolean z2 = gacVar instanceof adc;
        int i4 = this.c;
        if (z2) {
            fwc fwcVar = ((ftb) ((adc) gacVar).theme).gift;
            if (fwcVar != null) {
                document = d0f.e(fwcVar);
                N(fwcVar);
            } else {
                document = null;
            }
            i = i4;
            z77Var3 = null;
        } else {
            if (!(gacVar instanceof hdc)) {
                if (gacVar instanceof ldc) {
                    ldc ldcVar = (ldc) gacVar;
                    if (ldcVar.refunded) {
                        fwc fwcVar2 = ldcVar.gift;
                        if (fwcVar2 != null) {
                            b = roe.b(fwcVar2);
                            document = b;
                        }
                        document = null;
                    }
                }
                if (gacVar instanceof sbc) {
                    str = zhf.h(i4).g0;
                    if (str == null) {
                        cw6.e0(i4).F();
                        return;
                    }
                } else {
                    str = zhf.h(i4).f0;
                    if (str == null) {
                        cw6.e0(i4).C();
                        return;
                    }
                }
                dpd r0 = cw6.e0(i4).r0(str);
                ?? r5 = r0;
                if (r0 == null) {
                    r5 = cw6.e0(i4).p0(str);
                }
                if (r5 != 0) {
                    if (z77Var.D != 30) {
                        String str3 = (String) k0.get(Integer.valueOf(z77.g1(z77Var.k.action)));
                        ArrayList<qzc> arrayList = r5.packs;
                        int size = arrayList.size();
                        int i5 = 0;
                        document2 = null;
                        while (i5 < size) {
                            qzc qzcVar = arrayList.get(i5);
                            i5++;
                            qzc qzcVar2 = qzcVar;
                            if (Objects.equals(qzcVar2.emoticon, str3)) {
                                ArrayList<Long> arrayList2 = qzcVar2.documents;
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
                                        TLRPC.Document document3 = arrayList3.get(i7);
                                        i7++;
                                        int i8 = size3;
                                        TLRPC.Document document4 = document3;
                                        i = i4;
                                        ArrayList<TLRPC.Document> arrayList4 = arrayList3;
                                        if (document4.id == longValue) {
                                            document2 = document4;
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
                        gac gacVar2 = z77Var.k.action;
                        String str4 = "3⃣";
                        if (gacVar2 instanceof sbc) {
                            long j = gacVar2.cryptoAmount;
                            if (j > 10000000000L) {
                                if (j <= 50000000000L) {
                                    str4 = "1⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                        break;
                                    }
                                    qzc qzcVar3 = r5.packs.get(i2);
                                    if (TextUtils.equals(qzcVar3.emoticon, str4) && !qzcVar3.documents.isEmpty()) {
                                        long longValue2 = qzcVar3.documents.get(0).longValue();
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
                            long j2 = gacVar2 instanceof rbc ? ((rbc) gacVar2).stars : ((vcc) gacVar2).stars;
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
                        z77Var2 = r5;
                        str = str2;
                        document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                        z77Var3 = z77Var2;
                    }
                    str2 = str;
                    i = i4;
                    z77Var2 = r5;
                    str = str2;
                    document = (document2 == null || r5.documents.isEmpty()) ? document2 : r5.documents.get(0);
                    z77Var3 = z77Var2;
                } else {
                    i = i4;
                    z77Var2 = r5;
                    z77Var3 = null;
                    document = null;
                }
                this.i0 = z77Var.n1;
                this.g0 = document;
                if (document != null) {
                    if (str != null) {
                        cw6.e0(i).f1(str, false, z77Var2 == null);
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
                if (z || z77Var.D != 18) {
                    O(z77Var, document, z77Var3);
                    return;
                } else {
                    imageReceiver.y0 = true;
                    return;
                }
            }
            fwc fwcVar3 = ((hdc) gacVar).gift;
            if (fwcVar3 != null) {
                b = fwcVar3.sticker;
                document = b;
            }
            document = null;
            z77Var3 = z77Var;
            i = i4;
        }
        str = null;
        z77Var2 = null;
        this.i0 = z77Var.n1;
        this.g0 = document;
        if (document != null) {
        }
    }

    public final boolean V() {
        z77 z77Var = this.i;
        if (z77Var == null) {
            return false;
        }
        fac facVar = z77Var.k;
        gac gacVar = facVar.action;
        if (((gacVar instanceof mbc) || (gacVar instanceof rbc)) && (facVar.from_id instanceof wnc)) {
            return iif.D(gg7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
        }
        return false;
    }

    @Override // d61, q8
    public final boolean i() {
        int i;
        z77 z77Var = this.i;
        if (z77Var == null || (i = z77Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        gac gacVar = z77Var.k.action;
        return ((gacVar instanceof rbc) || (gacVar instanceof hdc) || (gacVar instanceof ldc)) ? false : true;
    }

    @Override // d61
    public final void l(CharSequence charSequence) {
        String str;
        CharSequence charSequence2;
        String str2;
        String a0;
        fwc fwcVar;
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
        bnc bncVar;
        SpannableStringBuilder spannableStringBuilder2;
        z77 z77Var = this.i;
        int i3 = z77Var.D;
        s82 s82Var = this.a;
        int i4 = this.c;
        TextPaint textPaint = this.g;
        if (i3 == 25) {
            int M = this.n - pm.M(16.0f);
            float M2 = pm.M(14.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(M2);
            textPaint.setTextSize(pm.M(13.0f));
            mbc mbcVar = (mbc) this.i.k.action;
            int g1 = z77.g1(mbcVar);
            iqb O0 = gg7.w1(i4).O0(Long.valueOf(-nth.n(mbcVar.boost_peer)));
            String str6 = O0 == null ? null : O0.title;
            boolean z = mbcVar.via_giveaway;
            String M0 = mbcVar.unclaimed ? rf6.M0(2131753131, null) : rf6.M0(2131753497, null);
            String G = g1 == 12 ? rf6.G(1, "BoldYears", new Object[0]) : rf6.G(g1, "BoldMonths", new Object[0]);
            if (!z) {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(str6 == null ? rf6.M0(2131753265, null) : rf6.a0(null, null, 2131753266, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zo6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            } else if (mbcVar.unclaimed) {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(rf6.a0(null, null, 2131753121, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zo6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(rf6.a0(null, null, 2131753262, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zo6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
            }
            String M02 = rf6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M0);
            valueOf2.setSpan(new xef(pm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            c61 c61Var = this.H;
            if (c61Var != null) {
                pn.release(c61Var.i.a, c61Var.h);
            }
            c61 c61Var2 = new c61(this);
            this.H = c61Var2;
            c61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M02);
            valueOf3.setSpan(new xef(pm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) s82Var.P("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = d61.H(staticLayout);
            return;
        }
        if (i3 != 30) {
            if (i3 == 31) {
                fwc fwcVar2 = ((ftb) ((adc) z77Var.k.action).theme).gift;
                StringBuilder sb = new StringBuilder();
                sb.append(fwcVar2.title);
                sb.append(" #");
                String m = zo6.m(fwcVar2.num, ',', sb);
                long d1 = z77Var.d1();
                if (zhf.h(i4).e() == d1) {
                    str2 = null;
                    a0 = rf6.a0(null, null, 2131749268, m);
                } else {
                    str2 = null;
                    a0 = rf6.a0(null, null, 2131749269, nth.r(i4, d1), m);
                }
                n(null, null, pm.X2(a0), false, rf6.M0(2131749270, str2), 11, null, this.n, true);
                return;
            }
            if (i3 == 18) {
                gac gacVar = z77Var.k.action;
                TLRPC.TL_textWithEntities tL_textWithEntities = gacVar instanceof obc ? ((obc) gacVar).message : gacVar instanceof mbc ? ((mbc) gacVar).message : null;
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
                    str = null;
                    charSequence2 = null;
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(tL_textWithEntities.text);
                    textPaint.setTextSize(pm.M(13.0f));
                    z77.b(spannableStringBuilder3, tL_textWithEntities.entities, false, false, true, true, 0);
                    str = null;
                    charSequence2 = z77.Q5(wx3.m(spannableStringBuilder3, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                }
                if (charSequence2 == null) {
                    charSequence2 = rf6.M0(2131754634, str);
                }
                CharSequence charSequence3 = charSequence2;
                z77 z77Var2 = this.i;
                CharSequence M03 = rf6.M0((z77Var2 == null || !(z77Var2.k.action instanceof mbc) || V()) ? 2131754627 : 2131749349, null);
                int g12 = z77.g1(z77Var.k.action);
                if (g12 >= 1) {
                    n(rf6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                } else {
                    n(rf6.H(',', "ActionGiftPremiumTitle2Days", z77Var.k.action.days), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                }
            }
            return;
        }
        s8d b2 = gg7.w1(i4).b2(Long.valueOf(z77.E0(z77Var.k)));
        gac gacVar2 = z77Var.k.action;
        if (gacVar2 instanceof rbc) {
            n(rf6.H(',', "ActionGiftStarsTitle", (int) ((rbc) gacVar2).stars), null, pm.X2(z77Var.c4() ? rf6.a0(null, null, 2131754624, iif.l(b2)) : rf6.M0(2131754623, null)), false, rf6.M0(2131754619, null), 11, null, this.n, true);
            return;
        }
        if ((gacVar2 instanceof ldc) && ((ldc) gacVar2).refunded) {
            long e = zhf.h(i4).e();
            ldc ldcVar = (ldc) z77Var.k.action;
            if (z77Var.c4() != (!ldcVar.upgrade)) {
                e = z77.E0(z77Var.k);
            }
            s8d b22 = gg7.w1(i4).b2(Long.valueOf(e));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) rf6.M0(ldcVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (b22 != null && b22.photo != null) {
                spannableStringBuilder4.append((CharSequence) "a ");
                ae0 ae0Var = new ae0(18.0f, i4, s82Var);
                ae0Var.e(b22);
                spannableStringBuilder4.setSpan(ae0Var, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
            }
            spannableStringBuilder4.append((CharSequence) iif.l(b22));
            n(spannableStringBuilder4, null, rf6.M0(2131750309, null), false, rf6.M0(2131754619, null), 12, rf6.M0(2131749760, null), this.n, true);
            return;
        }
        if (!(gacVar2 instanceof hdc)) {
            if (gacVar2 instanceof sbc) {
                n(rf6.M0(2131754617, null), null, z77Var.v, false, rf6.M0(2131754619, null), 11, null, this.n, true);
                return;
            } else {
                n(rf6.M0(2131754546, null), null, z77Var.v, false, rf6.M0(2131754619, null), 11, null, this.n, true);
                return;
            }
        }
        hdc hdcVar = (hdc) gacVar2;
        long j = hdcVar.convert_stars;
        long e2 = zhf.h(i4).e();
        bnc bncVar2 = hdcVar.peer;
        boolean z2 = bncVar2 != null && (!hdcVar.prepaid_upgrade || (bncVar2 instanceof snc));
        boolean z3 = z77.E0(z77Var.k) == e2 && !z2;
        long d12 = z77Var.d1();
        if (!hdcVar.prepaid_upgrade && (bncVar = hdcVar.from_id) != null) {
            d12 = nth.n(bncVar);
        }
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
        boolean z4 = z2;
        TLObject f2 = gg7.w1(i4).f2(d12);
        long n = nth.n(hdcVar.to_id);
        boolean z5 = z3;
        TLObject f22 = gg7.w1(i4).f2(n);
        boolean z6 = hdcVar.can_upgrade && !hdcVar.converted && hdcVar.upgrade_stars > 0 && !hdcVar.upgraded;
        if (n != 0 && hdcVar.auction_acquired && f22 != null) {
            spannableStringBuilder5.append((CharSequence) rf6.M0(2131750314, null)).append((CharSequence) " ");
            if (!(f22 instanceof s8d) ? !(!(f22 instanceof iqb) || ((iqb) f22).photo == null) : ((s8d) f22).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                ae0 ae0Var2 = new ae0(18.0f, i4, s82Var);
                nd0 nd0Var = ae0Var2.c;
                nd0Var.q(f22);
                ae0Var2.b.S(f22, nd0Var, null);
                spannableStringBuilder5.setSpan(ae0Var2, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) nth.t(f22));
        } else if (!z5) {
            spannableStringBuilder5.append((CharSequence) rf6.M0(hdcVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (!(f2 instanceof s8d) ? !(!(f2 instanceof iqb) || ((iqb) f2).photo == null) : ((s8d) f2).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                ae0 ae0Var3 = new ae0(18.0f, i4, s82Var);
                nd0 nd0Var2 = ae0Var3.c;
                nd0Var2.q(f2);
                ae0Var3.b.S(f2, nd0Var2, null);
                spannableStringBuilder5.setSpan(ae0Var3, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) nth.t(f2));
        } else if (hdcVar.gift_num <= 0 || (fwcVar = hdcVar.gift) == null || (str3 = fwcVar.title) == null) {
            spannableStringBuilder5.append((CharSequence) rf6.M0(2131750319, null));
        } else {
            spannableStringBuilder5.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) rf6.E(hdcVar.gift_num, ','));
        }
        boolean z7 = ((z77Var.c4() && !z5) || !hdcVar.converted) && hdcVar.convert_stars > 0 && ((int) gg7.w1(i4).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i4).getCurrentTime() - z77Var.k.date) > 0 && !hdcVar.refunded;
        if (hdcVar.refunded) {
            X2 = rf6.M0(2131750345, null);
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = hdcVar.message;
            if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(hdcVar.message.text);
                textPaint.setTextSize(pm.M(13.0f));
                z77.b(spannableStringBuilder6, hdcVar.message.entities, false, false, true, true, 0);
                X2 = z77.Q5(wx3.m(spannableStringBuilder6, textPaint.getFontMetricsInt(), false, null, 0), hdcVar.message.entities, textPaint.getFontMetricsInt(), false);
            } else if (hdcVar.auction_acquired) {
                X2 = rf6.a0(null, null, 2131750300, rf6.E(hdcVar.gift.stars + hdcVar.upgrade_stars, ','));
            } else if (z4) {
                X2 = hdcVar.converted ? rf6.H(',', "Gift2ActionConvertedInfo", (int) j) : (!z7 || j <= 0) ? pm.X2(rf6.M0(2131750338, null)) : pm.X2(rf6.H(',', "Gift2ActionInfoChannel", (int) j));
            } else if (z5) {
                X2 = (!hdcVar.converted || j <= 0) ? hdcVar.can_upgrade ? pm.X2(rf6.M0(2131750322, null)) : pm.X2(rf6.M0(2131750323, null)) : rf6.H(',', "Gift2ActionConvertedInfo", (int) j);
            } else if (z6) {
                X2 = pm.X2(z77Var.c4() ? rf6.a0(null, null, 2131750310, iif.l(b2)) : rf6.M0(2131750311, null));
            } else {
                X2 = z77Var.c4() ? (!z7 || j <= 0) ? hdcVar.can_upgrade ? pm.X2(rf6.a0(null, null, 2131750331, iif.l(b2))) : pm.X2(rf6.a0(null, null, 2131750332, iif.l(b2))) : pm.X2(rf6.K("Gift2ActionOutInfo", (int) j, ',', iif.l(b2))) : hdcVar.converted ? rf6.H(',', "Gift2ActionConvertedInfo", (int) j) : hdcVar.saved ? !z7 ? rf6.M0(2131750346, null) : rf6.M0(2131750325, null) : !z7 ? rf6.M0(2131750347, null) : pm.X2(rf6.H(',', "Gift2ActionInfo", (int) j));
            }
        }
        fwc fwcVar3 = hdcVar.gift;
        if (fwcVar3 == null || !fwcVar3.limited) {
            str4 = null;
            str5 = null;
        } else {
            int i5 = fwcVar3.availability_total;
            if (i5 > 1500) {
                c = 0;
                valueOf = pm.p0(i5, 0);
            } else {
                c = 0;
                valueOf = Integer.valueOf(i5);
            }
            Object[] objArr = new Object[1];
            objArr[c] = valueOf;
            str4 = null;
            str5 = rf6.a0(null, null, 2131750013, objArr);
        }
        CharSequence M04 = rf6.M0(2131754619, str4);
        CharSequence charSequence4 = M04;
        charSequence4 = M04;
        if (!z77Var.c4() && z6) {
            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
            spannableStringBuilder7.append("^  ");
            fn2 fn2Var = new fn2(R.drawable.gift_unpack, 0);
            fn2Var.L = 0.8f;
            fn2Var.M = 0.8f;
            spannableStringBuilder7.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder7.append(rf6.M0(2131749751, null));
            charSequence4 = spannableStringBuilder7;
        }
        fwc fwcVar4 = hdcVar.gift;
        if (fwcVar4 == null || fwcVar4.released_by == null || (q = nth.q(gg7.w1(i4).f2(nth.n(hdcVar.gift.released_by)))) == null) {
            spannableStringBuilder = null;
        } else {
            String a02 = rf6.a0(null, null, 2131750327, "@".concat(q));
            int[] iArr = zxa.E3;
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
                spannableStringBuilder.setSpan(new t92((byte) 1), indexOf, i + indexOf, 0);
            }
        }
        n(spannableStringBuilder5, spannableStringBuilder, X2, false, charSequence4, 11, str5, this.n, true);
    }

    @Override // d61
    public final int x() {
        z77 z77Var = this.i;
        if (z77Var == null || z77Var.D != 30) {
            return 0;
        }
        return pm.M(16.0f);
    }

    @Override // d61
    public final int z() {
        z77 z77Var = this.i;
        return (z77Var == null || z77Var.D != 30) ? 16 : 14;
    }
}
