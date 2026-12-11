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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m7b extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new m7b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // fgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        vs5 vs5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        n7b n7bVar = (n7b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) ggcVar.H;
        boolean z6 = ggcVar.r;
        int i4 = n7bVar.a;
        SpannableString spannableString2 = n7bVar.w;
        SpannableString spannableString3 = n7bVar.x;
        lf0 lf0Var = n7bVar.d;
        zc0 zc0Var = n7bVar.b;
        TextView textView = n7bVar.r;
        TextView textView2 = n7bVar.s;
        lf0 lf0Var2 = n7bVar.c;
        TextView textView3 = n7bVar.f;
        Integer num = 0;
        hc6 hc6Var = n7bVar.n;
        long n = fi3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        n7bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = n7bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = am.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        hc6Var.setVisibility(n7bVar.y ? 0 : 8);
        textView.setTextSize(1, n7bVar.y ? 13.0f : 14.0f);
        textView.setText(jh6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", jh6.M0(2131744606, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", jh6.M0(2131744686, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", jh6.M0(2131744629, null)));
        }
        lf0Var2.setTranslationX(0.0f);
        lf0Var2.setTranslationY(0.0f);
        lf0Var.setVisibility(8);
        lf0Var2.setRoundRadius(am.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            lf0Var2.setImageDrawable(new q2b(lf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(jh6.M0(2131749864, null));
            hc6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            lf0Var2.setImageDrawable(new q2b(lf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(jh6.M0(2131749866, null));
            hc6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (rjc.C(n)) {
                        str = jh6.M0(2131744501, null);
                        lf0Var2.setImageDrawable(n7b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        zc0Var.q(X1);
                        lf0Var2.g(X1, zc0Var);
                        str = rjc.r(X1);
                    } else {
                        TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        zc0Var.p(M0);
                        lf0Var2.g(M0, zc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        dt5 dt5Var = new dt5(16.0f, i4, hc6Var);
                        dt5Var.a(4.0f);
                        dt5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(dt5Var, 0, 1, 33);
                        t7b.g1(dt5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new an(starsTransaction.stargift.getDocument(), hc6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) jh6.M0(z11 ? 2131744789 : 2131744794, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) jh6.M0(z11 ? 2131744793 : 2131744790, null));
                            }
                            hc6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new an(starsTransaction.stargift.getDocument(), hc6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) jh6.M0(z12 ? 2131744789 : 2131744792, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) jh6.M0(z12 ? 2131744791 : 2131744790, null));
                            }
                            hc6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            hc6Var.setText(TextUtils.concat(spannableString4, " ", jh6.M0(2131749871, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                hc6Var.setText(jh6.M0(z14 ? 2131744787 : 2131744788, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    hc6Var.setText(TextUtils.concat(spannableString4, " ", jh6.M0(z15 ? 2131749870 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749867 : 2131749868 : 2131749869, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749873;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749872;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749864;
                                        hc6Var.setText(TextUtils.concat(spannableString4, " ", jh6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749865;
                                    }
                                    str2 = null;
                                    hc6Var.setText(TextUtils.concat(spannableString4, " ", jh6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            hc6Var.setVisibility(0);
                            hc6Var.setText(jh6.M0(2131744506, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            hc6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            hc6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.M0(starsTransaction.reaction ? 2131744520 : 2131744521, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.M0(2131744511, null));
                    } else if (z8) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.a0(null, null, 2131744737, ec.K0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.M0(2131744678, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.M0(2131744669, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        hc6Var.setVisibility(z3 ? 8 : 0);
                        hc6Var.setText(jh6.M0(2131744607, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            dt5 dt5Var2 = new dt5(14.0f, i4, hc6Var);
                            dt5Var2.a(4.0f);
                            dt5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(dt5Var2, 0, 1, 33);
                            dt5Var2.b.d0(vs5.p(g6d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            hc6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            hc6Var.setText(ay3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), hc6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            hc6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            hc6Var.setText(ay3.m(str5 != null ? str5 : "", hc6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            hc6Var.setVisibility(0);
                            hc6Var.setText(jh6.M0(2131744780, null));
                        } else {
                            textView3.setText(jh6.M0(2131744780, null));
                            hc6Var.setVisibility(z3 ? 8 : 0);
                            hc6Var.setText(str);
                        }
                        n7bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            lf0 lf0Var3 = i7 == 0 ? lf0Var2 : lf0Var;
                            lf0Var3.setRoundRadius(am.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                vs5 i9 = vs5.i(gf4.x(messageMedia.photo.sizes, am.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                vs5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    vs5Var = vs5.c(gf4.x(messageMedia.document.thumbs, am.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    vs5Var = null;
                                }
                            }
                            lf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            lf0Var3.k(vs5Var, "46_46", null, null, null, num2);
                            n7bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < n7bVar.e) {
                            lf0 lf0Var4 = i10 == 0 ? lf0Var2 : lf0Var;
                            float f = i10;
                            lf0Var4.setTranslationX(((f - (n7bVar.e / 2.0f)) * am.M(4.33f)) + am.M(2.0f));
                            lf0Var4.setTranslationY((f - (n7bVar.e / 2.0f)) * am.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(jh6.M0(2131744535, null));
                        hc6Var.setText(jh6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        lf0Var2.setImageDrawable(n7b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(jh6.M0(2131744522, null));
                            lf0Var2.setImageDrawable(n7b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(jh6.M0(2131744522, null));
                            lf0Var2.setImageDrawable(n7b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(jh6.M0(2131744678, null));
                                hc6Var.setText(jh6.M0(z2 ? 2131744504 : 2131744501, null));
                                hc6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744527;
                                        textView3.setText(jh6.M0(i, null));
                                    }
                                }
                                i = 2131744497;
                                textView3.setText(jh6.M0(i, null));
                            }
                            lf0Var2.setImageDrawable(n7b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(jh6.M0(2131744537, null));
                            lf0Var2.setImageDrawable(n7b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(jh6.M0(2131744499, null));
                            lf0Var2.setImageDrawable(n7b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(jh6.M0(2131744538, null));
                            lf0Var2.setImageDrawable(n7b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            lf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    hxb.X(textView2, jwb.jk, null);
                    textView2.setText(TextUtils.concat("+", t7b.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        hxb.X(textView2, jwb.lk, null);
                        textView2.setText(TextUtils.concat(t7b.H0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                n7bVar.E = z5;
                n7bVar.setWillNotDraw(!z5);
            }
            lf0Var2.setImageDrawable(n7b.a(44, "search"));
            textView3.setText(jh6.M0(2131744512, null));
            hc6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        hxb.X(textView2, jwb.jk, null);
        textView2.setText(TextUtils.concat("+", t7b.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        n7bVar.E = z5;
        n7bVar.setWillNotDraw(!z5);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new n7b(i, ewbVar, context);
    }
}
