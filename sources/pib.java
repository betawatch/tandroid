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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pib extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new pib());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // kce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        oz5 oz5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        qib qibVar = (qib) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) lceVar.H;
        boolean z6 = lceVar.r;
        int i4 = qibVar.a;
        SpannableString spannableString2 = qibVar.w;
        SpannableString spannableString3 = qibVar.x;
        vg0 vg0Var = qibVar.d;
        je0 je0Var = qibVar.b;
        TextView textView = qibVar.r;
        TextView textView2 = qibVar.s;
        vg0 vg0Var2 = qibVar.c;
        TextView textView3 = qibVar.f;
        Integer num = 0;
        pj6 pj6Var = qibVar.n;
        long n = dm3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        qibVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = qibVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = an.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        pj6Var.setVisibility(qibVar.y ? 0 : 8);
        textView.setTextSize(1, qibVar.y ? 13.0f : 14.0f);
        textView.setText(qo6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qo6.M0(2131744483, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qo6.M0(2131744563, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qo6.M0(2131744506, null)));
        }
        vg0Var2.setTranslationX(0.0f);
        vg0Var2.setTranslationY(0.0f);
        vg0Var.setVisibility(8);
        vg0Var2.setRoundRadius(an.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            vg0Var2.setImageDrawable(new udb(vg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(qo6.M0(2131749789, null));
            pj6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            vg0Var2.setImageDrawable(new udb(vg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(qo6.M0(2131749791, null));
            pj6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (zfe.C(n)) {
                        str = qo6.M0(2131744378, null);
                        vg0Var2.setImageDrawable(qib.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(n));
                        z3 = b2 == null;
                        je0Var.q(b2);
                        vg0Var2.g(b2, je0Var);
                        str = zfe.r(b2);
                    } else {
                        TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-n));
                        z3 = O0 == null;
                        je0Var.p(O0);
                        vg0Var2.g(O0, je0Var);
                        str = O0 == null ? "" : O0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        wz5 wz5Var = new wz5(16.0f, i4, pj6Var);
                        wz5Var.a(4.0f);
                        wz5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(wz5Var, 0, 1, 33);
                        wib.n1(wz5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new ao(starsTransaction.stargift.getDocument(), pj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) qo6.M0(z11 ? 2131744666 : 2131744671, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) qo6.M0(z11 ? 2131744670 : 2131744667, null));
                            }
                            pj6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new ao(starsTransaction.stargift.getDocument(), pj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) qo6.M0(z12 ? 2131744666 : 2131744669, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) qo6.M0(z12 ? 2131744668 : 2131744667, null));
                            }
                            pj6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            pj6Var.setText(TextUtils.concat(spannableString4, " ", qo6.M0(2131749796, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                pj6Var.setText(qo6.M0(z14 ? 2131744664 : 2131744665, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    pj6Var.setText(TextUtils.concat(spannableString4, " ", qo6.M0(z15 ? 2131749795 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749798;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749797;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749789;
                                        pj6Var.setText(TextUtils.concat(spannableString4, " ", qo6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749790;
                                    }
                                    str2 = null;
                                    pj6Var.setText(TextUtils.concat(spannableString4, " ", qo6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            pj6Var.setVisibility(0);
                            pj6Var.setText(qo6.M0(2131744383, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            pj6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            pj6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.M0(starsTransaction.reaction ? 2131744397 : 2131744398, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.M0(2131744388, null));
                    } else if (z8) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.a0(null, null, 2131744614, fc.R0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.M0(2131744555, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.M0(2131744546, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        pj6Var.setVisibility(z3 ? 8 : 0);
                        pj6Var.setText(qo6.M0(2131744484, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            wz5 wz5Var2 = new wz5(14.0f, i4, pj6Var);
                            wz5Var2.a(4.0f);
                            wz5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(wz5Var2, 0, 1, 33);
                            wz5Var2.b.c0(oz5.p(r4f.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            pj6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            pj6Var.setText(p24.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), pj6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            pj6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            pj6Var.setText(p24.m(str5 != null ? str5 : "", pj6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            pj6Var.setVisibility(0);
                            pj6Var.setText(qo6.M0(2131744657, null));
                        } else {
                            textView3.setText(qo6.M0(2131744657, null));
                            pj6Var.setVisibility(z3 ? 8 : 0);
                            pj6Var.setText(str);
                        }
                        qibVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            vg0 vg0Var3 = i7 == 0 ? vg0Var2 : vg0Var;
                            vg0Var3.setRoundRadius(an.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                oz5 i9 = oz5.i(hk4.y(messageMedia.photo.sizes, an.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                oz5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    oz5Var = oz5.c(hk4.y(messageMedia.document.thumbs, an.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    oz5Var = null;
                                }
                            }
                            vg0Var3.setVisibility(i2);
                            Integer num2 = num;
                            vg0Var3.k(oz5Var, "46_46", null, null, null, num2);
                            qibVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < qibVar.e) {
                            vg0 vg0Var4 = i10 == 0 ? vg0Var2 : vg0Var;
                            float f = i10;
                            vg0Var4.setTranslationX(((f - (qibVar.e / 2.0f)) * an.M(4.33f)) + an.M(2.0f));
                            vg0Var4.setTranslationY((f - (qibVar.e / 2.0f)) * an.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(qo6.M0(2131744412, null));
                        pj6Var.setText(qo6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        vg0Var2.setImageDrawable(qib.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(qo6.M0(2131744399, null));
                            vg0Var2.setImageDrawable(qib.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(qo6.M0(2131744399, null));
                            vg0Var2.setImageDrawable(qib.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(qo6.M0(2131744555, null));
                                pj6Var.setText(qo6.M0(z2 ? 2131744381 : 2131744378, null));
                                pj6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744404;
                                        textView3.setText(qo6.M0(i, null));
                                    }
                                }
                                i = 2131744374;
                                textView3.setText(qo6.M0(i, null));
                            }
                            vg0Var2.setImageDrawable(qib.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(qo6.M0(2131744414, null));
                            vg0Var2.setImageDrawable(qib.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(qo6.M0(2131744376, null));
                            vg0Var2.setImageDrawable(qib.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(qo6.M0(2131744415, null));
                            vg0Var2.setImageDrawable(qib.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            vg0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    qsd.X(textView2, ord.dk, null);
                    textView2.setText(TextUtils.concat("+", wib.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        qsd.X(textView2, ord.fk, null);
                        textView2.setText(TextUtils.concat(wib.O0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                qibVar.H = z5;
                qibVar.setWillNotDraw(!z5);
            }
            vg0Var2.setImageDrawable(qib.a(44, "search"));
            textView3.setText(qo6.M0(2131744389, null));
            pj6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        qsd.X(textView2, ord.dk, null);
        textView2.setText(TextUtils.concat("+", wib.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        qibVar.H = z5;
        qibVar.setWillNotDraw(!z5);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new qib(i, krdVar, context);
    }
}
