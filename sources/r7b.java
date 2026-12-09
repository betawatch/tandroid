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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r7b extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new r7b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // rgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        ws5 ws5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        s7b s7bVar = (s7b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) sgcVar.H;
        boolean z6 = sgcVar.r;
        int i4 = s7bVar.a;
        SpannableString spannableString2 = s7bVar.w;
        SpannableString spannableString3 = s7bVar.x;
        lf0 lf0Var = s7bVar.d;
        zc0 zc0Var = s7bVar.b;
        TextView textView = s7bVar.r;
        TextView textView2 = s7bVar.s;
        lf0 lf0Var2 = s7bVar.c;
        TextView textView3 = s7bVar.f;
        Integer num = 0;
        ic6 ic6Var = s7bVar.n;
        long n = gi3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        s7bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = s7bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = bm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        ic6Var.setVisibility(s7bVar.y ? 0 : 8);
        textView.setTextSize(1, s7bVar.y ? 13.0f : 14.0f);
        textView.setText(kh6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", kh6.M0(2131744620, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", kh6.M0(2131744700, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", kh6.M0(2131744643, null)));
        }
        lf0Var2.setTranslationX(0.0f);
        lf0Var2.setTranslationY(0.0f);
        lf0Var.setVisibility(8);
        lf0Var2.setRoundRadius(bm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            lf0Var2.setImageDrawable(new v2b(lf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(kh6.M0(2131749863, null));
            ic6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            lf0Var2.setImageDrawable(new v2b(lf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(kh6.M0(2131749865, null));
            ic6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (bkc.C(n)) {
                        str = kh6.M0(2131744515, null);
                        lf0Var2.setImageDrawable(s7b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        zc0Var.q(X1);
                        lf0Var2.g(X1, zc0Var);
                        str = bkc.r(X1);
                    } else {
                        TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        zc0Var.p(M0);
                        lf0Var2.g(M0, zc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        et5 et5Var = new et5(16.0f, i4, ic6Var);
                        et5Var.a(4.0f);
                        et5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(et5Var, 0, 1, 33);
                        y7b.f1(et5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new bn(starsTransaction.stargift.getDocument(), ic6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) kh6.M0(z11 ? 2131744803 : 2131744808, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) kh6.M0(z11 ? 2131744807 : 2131744804, null));
                            }
                            ic6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new bn(starsTransaction.stargift.getDocument(), ic6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) kh6.M0(z12 ? 2131744803 : 2131744806, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) kh6.M0(z12 ? 2131744805 : 2131744804, null));
                            }
                            ic6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            ic6Var.setText(TextUtils.concat(spannableString4, " ", kh6.M0(2131749870, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                ic6Var.setText(kh6.M0(z14 ? 2131744801 : 2131744802, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    ic6Var.setText(TextUtils.concat(spannableString4, " ", kh6.M0(z15 ? 2131749869 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749866 : 2131749867 : 2131749868, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749872;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749871;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749863;
                                        ic6Var.setText(TextUtils.concat(spannableString4, " ", kh6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749864;
                                    }
                                    str2 = null;
                                    ic6Var.setText(TextUtils.concat(spannableString4, " ", kh6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            ic6Var.setVisibility(0);
                            ic6Var.setText(kh6.M0(2131744520, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            ic6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            ic6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.M0(starsTransaction.reaction ? 2131744534 : 2131744535, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.M0(2131744525, null));
                    } else if (z8) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.a0(null, null, 2131744751, fc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.M0(2131744692, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.M0(2131744683, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        ic6Var.setVisibility(z3 ? 8 : 0);
                        ic6Var.setText(kh6.M0(2131744621, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            et5 et5Var2 = new et5(14.0f, i4, ic6Var);
                            et5Var2.a(4.0f);
                            et5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(et5Var2, 0, 1, 33);
                            et5Var2.b.d0(ws5.p(q6d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            ic6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            ic6Var.setText(dy3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), ic6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            ic6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            ic6Var.setText(dy3.m(str5 != null ? str5 : "", ic6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            ic6Var.setVisibility(0);
                            ic6Var.setText(kh6.M0(2131744794, null));
                        } else {
                            textView3.setText(kh6.M0(2131744794, null));
                            ic6Var.setVisibility(z3 ? 8 : 0);
                            ic6Var.setText(str);
                        }
                        s7bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            lf0 lf0Var3 = i7 == 0 ? lf0Var2 : lf0Var;
                            lf0Var3.setRoundRadius(bm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                ws5 i9 = ws5.i(hf4.x(messageMedia.photo.sizes, bm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                ws5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    ws5Var = ws5.c(hf4.x(messageMedia.document.thumbs, bm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    ws5Var = null;
                                }
                            }
                            lf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            lf0Var3.k(ws5Var, "46_46", null, null, null, num2);
                            s7bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < s7bVar.e) {
                            lf0 lf0Var4 = i10 == 0 ? lf0Var2 : lf0Var;
                            float f = i10;
                            lf0Var4.setTranslationX(((f - (s7bVar.e / 2.0f)) * bm.M(4.33f)) + bm.M(2.0f));
                            lf0Var4.setTranslationY((f - (s7bVar.e / 2.0f)) * bm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(kh6.M0(2131744549, null));
                        ic6Var.setText(kh6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        lf0Var2.setImageDrawable(s7b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(kh6.M0(2131744536, null));
                            lf0Var2.setImageDrawable(s7b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(kh6.M0(2131744536, null));
                            lf0Var2.setImageDrawable(s7b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(kh6.M0(2131744692, null));
                                ic6Var.setText(kh6.M0(z2 ? 2131744518 : 2131744515, null));
                                ic6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744541;
                                        textView3.setText(kh6.M0(i, null));
                                    }
                                }
                                i = 2131744511;
                                textView3.setText(kh6.M0(i, null));
                            }
                            lf0Var2.setImageDrawable(s7b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(kh6.M0(2131744551, null));
                            lf0Var2.setImageDrawable(s7b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(kh6.M0(2131744513, null));
                            lf0Var2.setImageDrawable(s7b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(kh6.M0(2131744552, null));
                            lf0Var2.setImageDrawable(s7b.a(44, "ads"));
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
                    lxb.X(textView2, nwb.jk, null);
                    textView2.setText(TextUtils.concat("+", y7b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        lxb.X(textView2, nwb.lk, null);
                        textView2.setText(TextUtils.concat(y7b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                s7bVar.E = z5;
                s7bVar.setWillNotDraw(!z5);
            }
            lf0Var2.setImageDrawable(s7b.a(44, "search"));
            textView3.setText(kh6.M0(2131744526, null));
            ic6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        lxb.X(textView2, nwb.jk, null);
        textView2.setText(TextUtils.concat("+", y7b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        s7bVar.E = z5;
        s7bVar.setWillNotDraw(!z5);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new s7b(i, iwbVar, context);
    }
}
