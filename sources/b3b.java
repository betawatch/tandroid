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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b3b extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new b3b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // zbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        mp5 mp5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        c3b c3bVar = (c3b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) accVar.H;
        boolean z6 = accVar.r;
        int i4 = c3bVar.a;
        SpannableString spannableString2 = c3bVar.w;
        SpannableString spannableString3 = c3bVar.x;
        de0 de0Var = c3bVar.d;
        rb0 rb0Var = c3bVar.b;
        TextView textView = c3bVar.r;
        TextView textView2 = c3bVar.s;
        de0 de0Var2 = c3bVar.c;
        TextView textView3 = c3bVar.f;
        Integer num = 0;
        v86 v86Var = c3bVar.n;
        long n = ig3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        c3bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = c3bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = hl.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        v86Var.setVisibility(c3bVar.y ? 0 : 8);
        textView.setTextSize(1, c3bVar.y ? 13.0f : 14.0f);
        textView.setText(xd6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xd6.M0(2131744679, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xd6.M0(2131744759, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xd6.M0(2131744702, null)));
        }
        de0Var2.setTranslationX(0.0f);
        de0Var2.setTranslationY(0.0f);
        de0Var.setVisibility(8);
        de0Var2.setRoundRadius(hl.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            de0Var2.setImageDrawable(new gya(de0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(xd6.M0(2131749861, null));
            v86Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            de0Var2.setImageDrawable(new gya(de0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(xd6.M0(2131749863, null));
            v86Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (jfc.C(n)) {
                        str = xd6.M0(2131744574, null);
                        de0Var2.setImageDrawable(c3b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        rb0Var.q(X1);
                        de0Var2.g(X1, rb0Var);
                        str = jfc.r(X1);
                    } else {
                        TLRPC.Chat M0 = ef7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        rb0Var.p(M0);
                        de0Var2.g(M0, rb0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        up5 up5Var = new up5(16.0f, i4, v86Var);
                        up5Var.a(4.0f);
                        up5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(up5Var, 0, 1, 33);
                        h3b.e1(up5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new hm(starsTransaction.stargift.getDocument(), v86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) xd6.M0(z11 ? 2131744862 : 2131744867, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) xd6.M0(z11 ? 2131744866 : 2131744863, null));
                            }
                            v86Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new hm(starsTransaction.stargift.getDocument(), v86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) xd6.M0(z12 ? 2131744862 : 2131744865, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) xd6.M0(z12 ? 2131744864 : 2131744863, null));
                            }
                            v86Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            v86Var.setText(TextUtils.concat(spannableString4, " ", xd6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                v86Var.setText(xd6.M0(z14 ? 2131744860 : 2131744861, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    v86Var.setText(TextUtils.concat(spannableString4, " ", xd6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        v86Var.setText(TextUtils.concat(spannableString4, " ", xd6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    v86Var.setText(TextUtils.concat(spannableString4, " ", xd6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            v86Var.setVisibility(0);
                            v86Var.setText(xd6.M0(2131744579, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            v86Var.setVisibility(0);
                            Locale locale = Locale.US;
                            v86Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.M0(starsTransaction.reaction ? 2131744593 : 2131744594, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.M0(2131744584, null));
                    } else if (z8) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.a0(null, null, 2131744810, cc.I0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.M0(2131744751, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.M0(2131744742, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        v86Var.setVisibility(z3 ? 8 : 0);
                        v86Var.setText(xd6.M0(2131744680, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            up5 up5Var2 = new up5(14.0f, i4, v86Var);
                            up5Var2.a(4.0f);
                            up5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(up5Var2, 0, 1, 33);
                            up5Var2.b.d0(mp5.p(y1d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            v86Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            v86Var.setText(bw3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), v86Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            v86Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            v86Var.setText(bw3.m(str5 != null ? str5 : "", v86Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            v86Var.setVisibility(0);
                            v86Var.setText(xd6.M0(2131744853, null));
                        } else {
                            textView3.setText(xd6.M0(2131744853, null));
                            v86Var.setVisibility(z3 ? 8 : 0);
                            v86Var.setText(str);
                        }
                        c3bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            de0 de0Var3 = i7 == 0 ? de0Var2 : de0Var;
                            de0Var3.setRoundRadius(hl.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                mp5 i9 = mp5.i(zc4.x(messageMedia.photo.sizes, hl.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                mp5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    mp5Var = mp5.c(zc4.x(messageMedia.document.thumbs, hl.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    mp5Var = null;
                                }
                            }
                            de0Var3.setVisibility(i2);
                            Integer num2 = num;
                            de0Var3.k(mp5Var, "46_46", null, null, null, num2);
                            c3bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < c3bVar.e) {
                            de0 de0Var4 = i10 == 0 ? de0Var2 : de0Var;
                            float f = i10;
                            de0Var4.setTranslationX(((f - (c3bVar.e / 2.0f)) * hl.M(4.33f)) + hl.M(2.0f));
                            de0Var4.setTranslationY((f - (c3bVar.e / 2.0f)) * hl.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(xd6.M0(2131744608, null));
                        v86Var.setText(xd6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        de0Var2.setImageDrawable(c3b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(xd6.M0(2131744595, null));
                            de0Var2.setImageDrawable(c3b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(xd6.M0(2131744595, null));
                            de0Var2.setImageDrawable(c3b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(xd6.M0(2131744751, null));
                                v86Var.setText(xd6.M0(z2 ? 2131744577 : 2131744574, null));
                                v86Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744600;
                                        textView3.setText(xd6.M0(i, null));
                                    }
                                }
                                i = 2131744570;
                                textView3.setText(xd6.M0(i, null));
                            }
                            de0Var2.setImageDrawable(c3b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(xd6.M0(2131744610, null));
                            de0Var2.setImageDrawable(c3b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(xd6.M0(2131744572, null));
                            de0Var2.setImageDrawable(c3b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(xd6.M0(2131744611, null));
                            de0Var2.setImageDrawable(c3b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            de0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    vsb.X(textView2, xrb.lk, null);
                    textView2.setText(TextUtils.concat("+", h3b.F0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        vsb.X(textView2, xrb.nk, null);
                        textView2.setText(TextUtils.concat(h3b.F0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                c3bVar.E = z5;
                c3bVar.setWillNotDraw(!z5);
            }
            de0Var2.setImageDrawable(c3b.a(44, "search"));
            textView3.setText(xd6.M0(2131744585, null));
            v86Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        vsb.X(textView2, xrb.lk, null);
        textView2.setText(TextUtils.concat("+", h3b.F0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        c3bVar.E = z5;
        c3bVar.setWillNotDraw(!z5);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new c3b(i, trbVar, context);
    }
}
