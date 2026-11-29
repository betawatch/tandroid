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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b2b extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new b2b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // dbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        SpannableString spannableString;
        int L;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        ep5 ep5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        c2b c2bVar = (c2b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) ebcVar.H;
        boolean z6 = ebcVar.r;
        int i4 = c2bVar.a;
        SpannableString spannableString2 = c2bVar.w;
        SpannableString spannableString3 = c2bVar.x;
        df0 df0Var = c2bVar.d;
        rc0 rc0Var = c2bVar.b;
        TextView textView = c2bVar.r;
        TextView textView2 = c2bVar.s;
        df0 df0Var2 = c2bVar.c;
        TextView textView3 = c2bVar.f;
        Integer num = 0;
        n86 n86Var = c2bVar.n;
        long n = fh3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        c2bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = c2bVar.h;
        if (z10) {
            spannableString = spannableString2;
            L = 0;
        } else {
            spannableString = spannableString2;
            L = hm.L(4.33f);
        }
        layoutParams.bottomMargin = L;
        n86Var.setVisibility(c2bVar.y ? 0 : 8);
        textView.setTextSize(1, c2bVar.y ? 13.0f : 14.0f);
        textView.setText(nd6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", nd6.M0(2131744655, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", nd6.M0(2131744735, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", nd6.M0(2131744678, null)));
        }
        df0Var2.setTranslationX(0.0f);
        df0Var2.setTranslationY(0.0f);
        df0Var.setVisibility(8);
        df0Var2.setRoundRadius(hm.L(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            df0Var2.setImageDrawable(new gxa(df0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(nd6.M0(2131749837, null));
            n86Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            df0Var2.setImageDrawable(new gxa(df0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(nd6.M0(2131749839, null));
            n86Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (nec.C(n)) {
                        str = nd6.M0(2131744550, null);
                        df0Var2.setImageDrawable(c2b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(n));
                        z3 = Y1 == null;
                        rc0Var.q(Y1);
                        df0Var2.g(Y1, rc0Var);
                        str = nec.r(Y1);
                    } else {
                        TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-n));
                        z3 = N0 == null;
                        rc0Var.p(N0);
                        df0Var2.g(N0, rc0Var);
                        str = N0 == null ? "" : N0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        mp5 mp5Var = new mp5(16.0f, i4, n86Var);
                        mp5Var.a(4.0f);
                        mp5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(mp5Var, 0, 1, 33);
                        h2b.f1(mp5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new hn(starsTransaction.stargift.getDocument(), n86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) nd6.M0(z11 ? 2131744838 : 2131744843, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) nd6.M0(z11 ? 2131744842 : 2131744839, null));
                            }
                            n86Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new hn(starsTransaction.stargift.getDocument(), n86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) nd6.M0(z12 ? 2131744838 : 2131744841, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) nd6.M0(z12 ? 2131744840 : 2131744839, null));
                            }
                            n86Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            n86Var.setText(TextUtils.concat(spannableString4, " ", nd6.M0(2131749844, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                n86Var.setText(nd6.M0(z14 ? 2131744836 : 2131744837, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    n86Var.setText(TextUtils.concat(spannableString4, " ", nd6.M0(z15 ? 2131749843 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749840 : 2131749841 : 2131749842, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749846;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749845;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749837;
                                        n86Var.setText(TextUtils.concat(spannableString4, " ", nd6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749838;
                                    }
                                    str2 = null;
                                    n86Var.setText(TextUtils.concat(spannableString4, " ", nd6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            n86Var.setVisibility(0);
                            n86Var.setText(nd6.M0(2131744555, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            n86Var.setVisibility(0);
                            Locale locale = Locale.US;
                            n86Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.M0(starsTransaction.reaction ? 2131744569 : 2131744570, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.M0(2131744560, null));
                    } else if (z8) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.a0(null, null, 2131744786, cc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.M0(2131744727, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.M0(2131744718, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        n86Var.setVisibility(z3 ? 8 : 0);
                        n86Var.setText(nd6.M0(2131744656, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            mp5 mp5Var2 = new mp5(14.0f, i4, n86Var);
                            mp5Var2.a(4.0f);
                            mp5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(mp5Var2, 0, 1, 33);
                            mp5Var2.b.d0(ep5.p(r0d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            n86Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            n86Var.setText(uw3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), n86Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            n86Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            n86Var.setText(uw3.m(str5 != null ? str5 : "", n86Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            n86Var.setVisibility(0);
                            n86Var.setText(nd6.M0(2131744829, null));
                        } else {
                            textView3.setText(nd6.M0(2131744829, null));
                            n86Var.setVisibility(z3 ? 8 : 0);
                            n86Var.setText(str);
                        }
                        c2bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            df0 df0Var3 = i7 == 0 ? df0Var2 : df0Var;
                            df0Var3.setRoundRadius(hm.L(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                ep5 i9 = ep5.i(ad4.w(messageMedia.photo.sizes, hm.L(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                ep5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    ep5Var = ep5.c(ad4.w(messageMedia.document.thumbs, hm.L(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    ep5Var = null;
                                }
                            }
                            df0Var3.setVisibility(i2);
                            Integer num2 = num;
                            df0Var3.k(ep5Var, "46_46", null, null, null, num2);
                            c2bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < c2bVar.e) {
                            df0 df0Var4 = i10 == 0 ? df0Var2 : df0Var;
                            float f = i10;
                            df0Var4.setTranslationX(((f - (c2bVar.e / 2.0f)) * hm.L(4.33f)) + hm.L(2.0f));
                            df0Var4.setTranslationY((f - (c2bVar.e / 2.0f)) * hm.L(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(nd6.M0(2131744584, null));
                        n86Var.setText(nd6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        df0Var2.setImageDrawable(c2b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(nd6.M0(2131744571, null));
                            df0Var2.setImageDrawable(c2b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(nd6.M0(2131744571, null));
                            df0Var2.setImageDrawable(c2b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(nd6.M0(2131744727, null));
                                n86Var.setText(nd6.M0(z2 ? 2131744553 : 2131744550, null));
                                n86Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744576;
                                        textView3.setText(nd6.M0(i, null));
                                    }
                                }
                                i = 2131744546;
                                textView3.setText(nd6.M0(i, null));
                            }
                            df0Var2.setImageDrawable(c2b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(nd6.M0(2131744586, null));
                            df0Var2.setImageDrawable(c2b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(nd6.M0(2131744548, null));
                            df0Var2.setImageDrawable(c2b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(nd6.M0(2131744587, null));
                            df0Var2.setImageDrawable(c2b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            df0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    asb.X(textView2, brb.lk, null);
                    textView2.setText(TextUtils.concat("+", h2b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        asb.X(textView2, brb.nk, null);
                        textView2.setText(TextUtils.concat(h2b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                c2bVar.E = z5;
                c2bVar.setWillNotDraw(!z5);
            }
            df0Var2.setImageDrawable(c2b.a(44, "search"));
            textView3.setText(nd6.M0(2131744561, null));
            n86Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        asb.X(textView2, brb.lk, null);
        textView2.setText(TextUtils.concat("+", h2b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        c2bVar.E = z5;
        c2bVar.setWillNotDraw(!z5);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new c2b(i, wqbVar, context);
    }
}
