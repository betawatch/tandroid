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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l6b extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new l6b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // qfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        lr5 lr5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        m6b m6bVar = (m6b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) rfcVar.H;
        boolean z6 = rfcVar.r;
        int i4 = m6bVar.a;
        SpannableString spannableString2 = m6bVar.w;
        SpannableString spannableString3 = m6bVar.x;
        bf0 bf0Var = m6bVar.d;
        pc0 pc0Var = m6bVar.b;
        TextView textView = m6bVar.r;
        TextView textView2 = m6bVar.s;
        bf0 bf0Var2 = m6bVar.c;
        TextView textView3 = m6bVar.f;
        Integer num = 0;
        ya6 ya6Var = m6bVar.n;
        long n = uh3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        m6bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = m6bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = pl.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        ya6Var.setVisibility(m6bVar.y ? 0 : 8);
        textView.setTextSize(1, m6bVar.y ? 13.0f : 14.0f);
        textView.setText(ag6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ag6.M0(2131744628, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ag6.M0(2131744708, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ag6.M0(2131744651, null)));
        }
        bf0Var2.setTranslationX(0.0f);
        bf0Var2.setTranslationY(0.0f);
        bf0Var.setVisibility(8);
        bf0Var2.setRoundRadius(pl.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            bf0Var2.setImageDrawable(new r1b(bf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ag6.M0(2131749861, null));
            ya6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            bf0Var2.setImageDrawable(new r1b(bf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ag6.M0(2131749863, null));
            ya6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (bjc.C(n)) {
                        str = ag6.M0(2131744523, null);
                        bf0Var2.setImageDrawable(m6b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        pc0Var.q(X1);
                        bf0Var2.g(X1, pc0Var);
                        str = bjc.r(X1);
                    } else {
                        TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        pc0Var.p(M0);
                        bf0Var2.g(M0, pc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        tr5 tr5Var = new tr5(16.0f, i4, ya6Var);
                        tr5Var.a(4.0f);
                        tr5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(tr5Var, 0, 1, 33);
                        t6b.f1(tr5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new pm(starsTransaction.stargift.getDocument(), ya6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) ag6.M0(z11 ? 2131744811 : 2131744816, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) ag6.M0(z11 ? 2131744815 : 2131744812, null));
                            }
                            ya6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new pm(starsTransaction.stargift.getDocument(), ya6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) ag6.M0(z12 ? 2131744811 : 2131744814, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) ag6.M0(z12 ? 2131744813 : 2131744812, null));
                            }
                            ya6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            ya6Var.setText(TextUtils.concat(spannableString4, " ", ag6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                ya6Var.setText(ag6.M0(z14 ? 2131744809 : 2131744810, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    ya6Var.setText(TextUtils.concat(spannableString4, " ", ag6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        ya6Var.setText(TextUtils.concat(spannableString4, " ", ag6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    ya6Var.setText(TextUtils.concat(spannableString4, " ", ag6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            ya6Var.setVisibility(0);
                            ya6Var.setText(ag6.M0(2131744528, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            ya6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            ya6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.M0(starsTransaction.reaction ? 2131744542 : 2131744543, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.M0(2131744533, null));
                    } else if (z8) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.a0(null, null, 2131744759, cc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.M0(2131744700, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.M0(2131744691, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        ya6Var.setVisibility(z3 ? 8 : 0);
                        ya6Var.setText(ag6.M0(2131744629, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            tr5 tr5Var2 = new tr5(14.0f, i4, ya6Var);
                            tr5Var2.a(4.0f);
                            tr5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(tr5Var2, 0, 1, 33);
                            tr5Var2.b.d0(lr5.p(q5d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            ya6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            ya6Var.setText(ux3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), ya6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            ya6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            ya6Var.setText(ux3.m(str5 != null ? str5 : "", ya6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            ya6Var.setVisibility(0);
                            ya6Var.setText(ag6.M0(2131744802, null));
                        } else {
                            textView3.setText(ag6.M0(2131744802, null));
                            ya6Var.setVisibility(z3 ? 8 : 0);
                            ya6Var.setText(str);
                        }
                        m6bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            bf0 bf0Var3 = i7 == 0 ? bf0Var2 : bf0Var;
                            bf0Var3.setRoundRadius(pl.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                lr5 i9 = lr5.i(ze4.x(messageMedia.photo.sizes, pl.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                lr5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    lr5Var = lr5.c(ze4.x(messageMedia.document.thumbs, pl.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    lr5Var = null;
                                }
                            }
                            bf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            bf0Var3.k(lr5Var, "46_46", null, null, null, num2);
                            m6bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < m6bVar.e) {
                            bf0 bf0Var4 = i10 == 0 ? bf0Var2 : bf0Var;
                            float f = i10;
                            bf0Var4.setTranslationX(((f - (m6bVar.e / 2.0f)) * pl.M(4.33f)) + pl.M(2.0f));
                            bf0Var4.setTranslationY((f - (m6bVar.e / 2.0f)) * pl.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(ag6.M0(2131744557, null));
                        ya6Var.setText(ag6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        bf0Var2.setImageDrawable(m6b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(ag6.M0(2131744544, null));
                            bf0Var2.setImageDrawable(m6b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(ag6.M0(2131744544, null));
                            bf0Var2.setImageDrawable(m6b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(ag6.M0(2131744700, null));
                                ya6Var.setText(ag6.M0(z2 ? 2131744526 : 2131744523, null));
                                ya6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744549;
                                        textView3.setText(ag6.M0(i, null));
                                    }
                                }
                                i = 2131744519;
                                textView3.setText(ag6.M0(i, null));
                            }
                            bf0Var2.setImageDrawable(m6b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(ag6.M0(2131744559, null));
                            bf0Var2.setImageDrawable(m6b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(ag6.M0(2131744521, null));
                            bf0Var2.setImageDrawable(m6b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(ag6.M0(2131744560, null));
                            bf0Var2.setImageDrawable(m6b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            bf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    jwb.X(textView2, lvb.lk, null);
                    textView2.setText(TextUtils.concat("+", t6b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        jwb.X(textView2, lvb.nk, null);
                        textView2.setText(TextUtils.concat(t6b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                m6bVar.E = z5;
                m6bVar.setWillNotDraw(!z5);
            }
            bf0Var2.setImageDrawable(m6b.a(44, "search"));
            textView3.setText(ag6.M0(2131744534, null));
            ya6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        jwb.X(textView2, lvb.lk, null);
        textView2.setText(TextUtils.concat("+", t6b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        m6bVar.E = z5;
        m6bVar.setWillNotDraw(!z5);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new m6b(i, hvbVar, context);
    }
}
