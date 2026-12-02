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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g4b extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new g4b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // gdc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        iq5 iq5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        h4b h4bVar = (h4b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) hdcVar.H;
        boolean z6 = hdcVar.r;
        int i4 = h4bVar.a;
        SpannableString spannableString2 = h4bVar.w;
        SpannableString spannableString3 = h4bVar.x;
        ne0 ne0Var = h4bVar.d;
        bc0 bc0Var = h4bVar.b;
        TextView textView = h4bVar.r;
        TextView textView2 = h4bVar.s;
        ne0 ne0Var2 = h4bVar.c;
        TextView textView3 = h4bVar.f;
        Integer num = 0;
        t96 t96Var = h4bVar.n;
        long n = bh3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        h4bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = h4bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = gl.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        t96Var.setVisibility(h4bVar.y ? 0 : 8);
        textView.setTextSize(1, h4bVar.y ? 13.0f : 14.0f);
        textView.setText(ue6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ue6.M0(2131744674, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ue6.M0(2131744754, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", ue6.M0(2131744697, null)));
        }
        ne0Var2.setTranslationX(0.0f);
        ne0Var2.setTranslationY(0.0f);
        ne0Var.setVisibility(8);
        ne0Var2.setRoundRadius(gl.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            ne0Var2.setImageDrawable(new lza(ne0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ue6.M0(2131749861, null));
            t96Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            ne0Var2.setImageDrawable(new lza(ne0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(ue6.M0(2131749863, null));
            t96Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (rgc.C(n)) {
                        str = ue6.M0(2131744569, null);
                        ne0Var2.setImageDrawable(h4b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        bc0Var.q(X1);
                        ne0Var2.g(X1, bc0Var);
                        str = rgc.r(X1);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        bc0Var.p(M0);
                        ne0Var2.g(M0, bc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        qq5 qq5Var = new qq5(16.0f, i4, t96Var);
                        qq5Var.a(4.0f);
                        qq5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(qq5Var, 0, 1, 33);
                        m4b.f1(qq5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new gm(starsTransaction.stargift.getDocument(), t96Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) ue6.M0(z11 ? 2131744857 : 2131744862, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) ue6.M0(z11 ? 2131744861 : 2131744858, null));
                            }
                            t96Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new gm(starsTransaction.stargift.getDocument(), t96Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) ue6.M0(z12 ? 2131744857 : 2131744860, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) ue6.M0(z12 ? 2131744859 : 2131744858, null));
                            }
                            t96Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            t96Var.setText(TextUtils.concat(spannableString4, " ", ue6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                t96Var.setText(ue6.M0(z14 ? 2131744855 : 2131744856, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    t96Var.setText(TextUtils.concat(spannableString4, " ", ue6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        t96Var.setText(TextUtils.concat(spannableString4, " ", ue6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    t96Var.setText(TextUtils.concat(spannableString4, " ", ue6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            t96Var.setVisibility(0);
                            t96Var.setText(ue6.M0(2131744574, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            t96Var.setVisibility(0);
                            Locale locale = Locale.US;
                            t96Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.M0(starsTransaction.reaction ? 2131744588 : 2131744589, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.M0(2131744579, null));
                    } else if (z8) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.a0(null, null, 2131744805, bc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.M0(2131744746, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.M0(2131744737, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        t96Var.setVisibility(z3 ? 8 : 0);
                        t96Var.setText(ue6.M0(2131744675, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            qq5 qq5Var2 = new qq5(14.0f, i4, t96Var);
                            qq5Var2.a(4.0f);
                            qq5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(qq5Var2, 0, 1, 33);
                            qq5Var2.b.d0(iq5.p(c3d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            t96Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            t96Var.setText(yw3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), t96Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            t96Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            t96Var.setText(yw3.m(str5 != null ? str5 : "", t96Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            t96Var.setVisibility(0);
                            t96Var.setText(ue6.M0(2131744848, null));
                        } else {
                            textView3.setText(ue6.M0(2131744848, null));
                            t96Var.setVisibility(z3 ? 8 : 0);
                            t96Var.setText(str);
                        }
                        h4bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            ne0 ne0Var3 = i7 == 0 ? ne0Var2 : ne0Var;
                            ne0Var3.setRoundRadius(gl.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                iq5 i9 = iq5.i(ud4.x(messageMedia.photo.sizes, gl.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                iq5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    iq5Var = iq5.c(ud4.x(messageMedia.document.thumbs, gl.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    iq5Var = null;
                                }
                            }
                            ne0Var3.setVisibility(i2);
                            Integer num2 = num;
                            ne0Var3.k(iq5Var, "46_46", null, null, null, num2);
                            h4bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < h4bVar.e) {
                            ne0 ne0Var4 = i10 == 0 ? ne0Var2 : ne0Var;
                            float f = i10;
                            ne0Var4.setTranslationX(((f - (h4bVar.e / 2.0f)) * gl.M(4.33f)) + gl.M(2.0f));
                            ne0Var4.setTranslationY((f - (h4bVar.e / 2.0f)) * gl.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(ue6.M0(2131744603, null));
                        t96Var.setText(ue6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        ne0Var2.setImageDrawable(h4b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(ue6.M0(2131744590, null));
                            ne0Var2.setImageDrawable(h4b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(ue6.M0(2131744590, null));
                            ne0Var2.setImageDrawable(h4b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(ue6.M0(2131744746, null));
                                t96Var.setText(ue6.M0(z2 ? 2131744572 : 2131744569, null));
                                t96Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744595;
                                        textView3.setText(ue6.M0(i, null));
                                    }
                                }
                                i = 2131744565;
                                textView3.setText(ue6.M0(i, null));
                            }
                            ne0Var2.setImageDrawable(h4b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(ue6.M0(2131744605, null));
                            ne0Var2.setImageDrawable(h4b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(ue6.M0(2131744567, null));
                            ne0Var2.setImageDrawable(h4b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(ue6.M0(2131744606, null));
                            ne0Var2.setImageDrawable(h4b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            ne0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    cub.X(textView2, etb.lk, null);
                    textView2.setText(TextUtils.concat("+", m4b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        cub.X(textView2, etb.nk, null);
                        textView2.setText(TextUtils.concat(m4b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                h4bVar.E = z5;
                h4bVar.setWillNotDraw(!z5);
            }
            ne0Var2.setImageDrawable(h4b.a(44, "search"));
            textView3.setText(ue6.M0(2131744580, null));
            t96Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        cub.X(textView2, etb.lk, null);
        textView2.setText(TextUtils.concat("+", m4b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        h4bVar.E = z5;
        h4bVar.setWillNotDraw(!z5);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new h4b(i, atbVar, context);
    }
}
