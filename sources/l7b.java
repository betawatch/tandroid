// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l7b extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new l7b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // c3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        yt5 yt5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        m7b m7bVar = (m7b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) d3fVar.H;
        boolean z6 = d3fVar.r;
        int i4 = m7bVar.a;
        SpannableString spannableString2 = m7bVar.w;
        SpannableString spannableString3 = m7bVar.x;
        cg0 cg0Var = m7bVar.d;
        sd0 sd0Var = m7bVar.b;
        TextView textView = m7bVar.r;
        TextView textView2 = m7bVar.s;
        cg0 cg0Var2 = m7bVar.c;
        TextView textView3 = m7bVar.f;
        Integer num = 0;
        kd6 kd6Var = m7bVar.n;
        long n = fj3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof arc));
        m7bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = m7bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = nm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        kd6Var.setVisibility(m7bVar.y ? 0 : 8);
        textView.setTextSize(1, m7bVar.y ? 13.0f : 14.0f);
        textView.setText(ki6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ki6.M0(2131744483, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ki6.M0(2131744563, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ki6.M0(2131744506, null)));
        }
        cg0Var2.setTranslationX(0.0f);
        cg0Var2.setTranslationY(0.0f);
        cg0Var.setVisibility(8);
        cg0Var2.setRoundRadius(nm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            cg0Var2.setImageDrawable(new q2b(cg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ki6.M0(2131749789, null));
            kd6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            cg0Var2.setImageDrawable(new q2b(cg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ki6.M0(2131749791, null));
            kd6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (n6f.C(n)) {
                        str = ki6.M0(2131744378, null);
                        cg0Var2.setImageDrawable(m7b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        qzc b2 = gj7.w1(i4).b2(Long.valueOf(n));
                        z3 = b2 == null;
                        sd0Var.p(b2);
                        cg0Var2.g(b2, sd0Var);
                        str = n6f.r(b2);
                    } else {
                        tub O0 = gj7.w1(i4).O0(Long.valueOf(-n));
                        z3 = O0 == null;
                        sd0Var.o(O0);
                        cg0Var2.g(O0, sd0Var);
                        str = O0 == null ? "" : O0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        gu5 gu5Var = new gu5(16.0f, i4, kd6Var);
                        gu5Var.a(4.0f);
                        gu5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(gu5Var, 0, 1, 33);
                        s7b.n1(gu5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new nn(starsTransaction.stargift.getDocument(), kd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) ki6.M0(z11 ? 2131744666 : 2131744671, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) ki6.M0(z11 ? 2131744670 : 2131744667, null));
                            }
                            kd6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new nn(starsTransaction.stargift.getDocument(), kd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) ki6.M0(z12 ? 2131744666 : 2131744669, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) ki6.M0(z12 ? 2131744668 : 2131744667, null));
                            }
                            kd6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            kd6Var.setText(TextUtils.concat(spannableString4, " ", ki6.M0(2131749796, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                kd6Var.setText(ki6.M0(z14 ? 2131744664 : 2131744665, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    kd6Var.setText(TextUtils.concat(spannableString4, " ", ki6.M0(z15 ? 2131749795 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749798;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749797;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749789;
                                        kd6Var.setText(TextUtils.concat(spannableString4, " ", ki6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749790;
                                    }
                                    str2 = null;
                                    kd6Var.setText(TextUtils.concat(spannableString4, " ", ki6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            kd6Var.setVisibility(0);
                            kd6Var.setText(ki6.M0(2131744383, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            kd6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            kd6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.M0(starsTransaction.reaction ? 2131744397 : 2131744398, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.M0(2131744388, null));
                    } else if (z8) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.a0(null, null, 2131744614, dc.R0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.M0(2131744555, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.M0(2131744546, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        kd6Var.setVisibility(z3 ? 8 : 0);
                        kd6Var.setText(ki6.M0(2131744484, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            gu5 gu5Var2 = new gu5(14.0f, i4, kd6Var);
                            gu5Var2.a(4.0f);
                            gu5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(gu5Var2, 0, 1, 33);
                            gu5Var2.b.b0(yt5.p(zuf.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            kd6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            kd6Var.setText(nz3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), kd6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            kd6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            kd6Var.setText(nz3.m(str5 != null ? str5 : "", kd6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            kd6Var.setVisibility(0);
                            kd6Var.setText(ki6.M0(2131744657, null));
                        } else {
                            textView3.setText(ki6.M0(2131744657, null));
                            kd6Var.setVisibility(z3 ? 8 : 0);
                            kd6Var.setText(str);
                        }
                        m7bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            cg0 cg0Var3 = i7 == 0 ? cg0Var2 : cg0Var;
                            cg0Var3.setRoundRadius(nm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                yt5 i9 = yt5.i(og4.y(messageMedia.photo.sizes, nm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                yt5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    yt5Var = yt5.c(og4.y(messageMedia.document.thumbs, nm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    yt5Var = null;
                                }
                            }
                            cg0Var3.setVisibility(i2);
                            Integer num2 = num;
                            cg0Var3.k(yt5Var, "46_46", null, null, null, num2);
                            m7bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < m7bVar.e) {
                            cg0 cg0Var4 = i10 == 0 ? cg0Var2 : cg0Var;
                            float f = i10;
                            cg0Var4.setTranslationX(((f - (m7bVar.e / 2.0f)) * nm.M(4.33f)) + nm.M(2.0f));
                            cg0Var4.setTranslationY((f - (m7bVar.e / 2.0f)) * nm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(ki6.M0(2131744412, null));
                        kd6Var.setText(ki6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        cg0Var2.setImageDrawable(m7b.a(44, "api"));
                    } else {
                        vqc vqcVar = starsTransaction.peer;
                        if (vqcVar instanceof zqc) {
                            textView3.setText(ki6.M0(2131744399, null));
                            cg0Var2.setImageDrawable(m7b.a(44, "ios"));
                        } else if (vqcVar instanceof brc) {
                            textView3.setText(ki6.M0(2131744399, null));
                            cg0Var2.setImageDrawable(m7b.a(44, "android"));
                        } else if (vqcVar instanceof arc) {
                            if (starsTransaction.gift) {
                                textView3.setText(ki6.M0(2131744555, null));
                                kd6Var.setText(ki6.M0(z2 ? 2131744381 : 2131744378, null));
                                kd6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744404;
                                        textView3.setText(ki6.M0(i, null));
                                    }
                                }
                                i = 2131744374;
                                textView3.setText(ki6.M0(i, null));
                            }
                            cg0Var2.setImageDrawable(m7b.a(44, "fragment"));
                        } else if (vqcVar instanceof crc) {
                            textView3.setText(ki6.M0(2131744414, null));
                            cg0Var2.setImageDrawable(m7b.a(44, "premiumbot"));
                        } else if (vqcVar instanceof drc) {
                            textView3.setText(ki6.M0(2131744376, null));
                            cg0Var2.setImageDrawable(m7b.a(44, "?"));
                        } else if (vqcVar instanceof yqc) {
                            textView3.setText(ki6.M0(2131744415, null));
                            cg0Var2.setImageDrawable(m7b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            cg0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    cke.X(textView2, aje.dk, null);
                    textView2.setText(TextUtils.concat("+", s7b.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        cke.X(textView2, aje.fk, null);
                        textView2.setText(TextUtils.concat(s7b.O0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                m7bVar.H = z5;
                m7bVar.setWillNotDraw(!z5);
            }
            cg0Var2.setImageDrawable(m7b.a(44, "search"));
            textView3.setText(ki6.M0(2131744389, null));
            kd6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        cke.X(textView2, aje.dk, null);
        textView2.setText(TextUtils.concat("+", s7b.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        m7bVar.H = z5;
        m7bVar.setWillNotDraw(!z5);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new m7b(i, wieVar, context);
    }
}
