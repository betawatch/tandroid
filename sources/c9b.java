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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c9b extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new c9b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // fic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        st5 st5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        d9b d9bVar = (d9b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) gicVar.H;
        boolean z6 = gicVar.r;
        int i4 = d9bVar.a;
        SpannableString spannableString2 = d9bVar.w;
        SpannableString spannableString3 = d9bVar.x;
        mf0 mf0Var = d9bVar.d;
        ad0 ad0Var = d9bVar.b;
        TextView textView = d9bVar.r;
        TextView textView2 = d9bVar.s;
        mf0 mf0Var2 = d9bVar.c;
        TextView textView3 = d9bVar.f;
        Integer num = 0;
        fd6 fd6Var = d9bVar.n;
        long n = si3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        d9bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = d9bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = bm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        fd6Var.setVisibility(d9bVar.y ? 0 : 8);
        textView.setTextSize(1, d9bVar.y ? 13.0f : 14.0f);
        textView.setText(hi6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", hi6.M0(2131744590, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", hi6.M0(2131744670, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", hi6.M0(2131744613, null)));
        }
        mf0Var2.setTranslationX(0.0f);
        mf0Var2.setTranslationY(0.0f);
        mf0Var.setVisibility(8);
        mf0Var2.setRoundRadius(bm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            mf0Var2.setImageDrawable(new f4b(mf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(hi6.M0(2131749860, null));
            fd6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            mf0Var2.setImageDrawable(new f4b(mf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(hi6.M0(2131749862, null));
            fd6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (rlc.C(n)) {
                        str = hi6.M0(2131744485, null);
                        mf0Var2.setImageDrawable(d9b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = lj7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        ad0Var.q(X1);
                        mf0Var2.g(X1, ad0Var);
                        str = rlc.r(X1);
                    } else {
                        TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        ad0Var.p(M0);
                        mf0Var2.g(M0, ad0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        au5 au5Var = new au5(16.0f, i4, fd6Var);
                        au5Var.a(4.0f);
                        au5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(au5Var, 0, 1, 33);
                        j9b.g1(au5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new bn(starsTransaction.stargift.getDocument(), fd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) hi6.M0(z11 ? 2131744773 : 2131744778, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) hi6.M0(z11 ? 2131744777 : 2131744774, null));
                            }
                            fd6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new bn(starsTransaction.stargift.getDocument(), fd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) hi6.M0(z12 ? 2131744773 : 2131744776, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) hi6.M0(z12 ? 2131744775 : 2131744774, null));
                            }
                            fd6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            fd6Var.setText(TextUtils.concat(spannableString4, " ", hi6.M0(2131749867, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                fd6Var.setText(hi6.M0(z14 ? 2131744771 : 2131744772, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    fd6Var.setText(TextUtils.concat(spannableString4, " ", hi6.M0(z15 ? 2131749866 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749863 : 2131749864 : 2131749865, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749868;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749860;
                                        fd6Var.setText(TextUtils.concat(spannableString4, " ", hi6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749861;
                                    }
                                    str2 = null;
                                    fd6Var.setText(TextUtils.concat(spannableString4, " ", hi6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            fd6Var.setVisibility(0);
                            fd6Var.setText(hi6.M0(2131744490, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            fd6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            fd6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.M0(starsTransaction.reaction ? 2131744504 : 2131744505, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.M0(2131744495, null));
                    } else if (z8) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.a0(null, null, 2131744721, fc.K0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.M0(2131744662, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.M0(2131744653, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        fd6Var.setVisibility(z3 ? 8 : 0);
                        fd6Var.setText(hi6.M0(2131744591, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            au5 au5Var2 = new au5(14.0f, i4, fd6Var);
                            au5Var2.a(4.0f);
                            au5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(au5Var2, 0, 1, 33);
                            au5Var2.b.d0(st5.p(k8d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            fd6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            fd6Var.setText(qy3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), fd6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            fd6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            fd6Var.setText(qy3.m(str5 != null ? str5 : "", fd6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            fd6Var.setVisibility(0);
                            fd6Var.setText(hi6.M0(2131744764, null));
                        } else {
                            textView3.setText(hi6.M0(2131744764, null));
                            fd6Var.setVisibility(z3 ? 8 : 0);
                            fd6Var.setText(str);
                        }
                        d9bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            mf0 mf0Var3 = i7 == 0 ? mf0Var2 : mf0Var;
                            mf0Var3.setRoundRadius(bm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                st5 i9 = st5.i(wf4.x(messageMedia.photo.sizes, bm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                st5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    st5Var = st5.c(wf4.x(messageMedia.document.thumbs, bm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    st5Var = null;
                                }
                            }
                            mf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            mf0Var3.k(st5Var, "46_46", null, null, null, num2);
                            d9bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < d9bVar.e) {
                            mf0 mf0Var4 = i10 == 0 ? mf0Var2 : mf0Var;
                            float f = i10;
                            mf0Var4.setTranslationX(((f - (d9bVar.e / 2.0f)) * bm.M(4.33f)) + bm.M(2.0f));
                            mf0Var4.setTranslationY((f - (d9bVar.e / 2.0f)) * bm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(hi6.M0(2131744519, null));
                        fd6Var.setText(hi6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        mf0Var2.setImageDrawable(d9b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(hi6.M0(2131744506, null));
                            mf0Var2.setImageDrawable(d9b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(hi6.M0(2131744506, null));
                            mf0Var2.setImageDrawable(d9b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(hi6.M0(2131744662, null));
                                fd6Var.setText(hi6.M0(z2 ? 2131744488 : 2131744485, null));
                                fd6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744511;
                                        textView3.setText(hi6.M0(i, null));
                                    }
                                }
                                i = 2131744481;
                                textView3.setText(hi6.M0(i, null));
                            }
                            mf0Var2.setImageDrawable(d9b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(hi6.M0(2131744521, null));
                            mf0Var2.setImageDrawable(d9b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(hi6.M0(2131744483, null));
                            mf0Var2.setImageDrawable(d9b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(hi6.M0(2131744522, null));
                            mf0Var2.setImageDrawable(d9b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            mf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    ezb.X(textView2, cyb.dk, null);
                    textView2.setText(TextUtils.concat("+", j9b.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        ezb.X(textView2, cyb.fk, null);
                        textView2.setText(TextUtils.concat(j9b.H0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                d9bVar.E = z5;
                d9bVar.setWillNotDraw(!z5);
            }
            mf0Var2.setImageDrawable(d9b.a(44, "search"));
            textView3.setText(hi6.M0(2131744496, null));
            fd6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        ezb.X(textView2, cyb.dk, null);
        textView2.setText(TextUtils.concat("+", j9b.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        d9bVar.E = z5;
        d9bVar.setWillNotDraw(!z5);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new d9b(i, yxbVar, context);
    }
}
