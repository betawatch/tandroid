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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v1b extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new v1b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // sac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        io5 io5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        w1b w1bVar = (w1b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) tacVar.H;
        boolean z6 = tacVar.r;
        int i4 = w1bVar.a;
        SpannableString spannableString2 = w1bVar.w;
        SpannableString spannableString3 = w1bVar.x;
        de0 de0Var = w1bVar.d;
        rb0 rb0Var = w1bVar.b;
        TextView textView = w1bVar.r;
        TextView textView2 = w1bVar.s;
        de0 de0Var2 = w1bVar.c;
        TextView textView3 = w1bVar.f;
        Integer num = 0;
        s76 s76Var = w1bVar.n;
        long n = fg3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        w1bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = w1bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = gl.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        s76Var.setVisibility(w1bVar.y ? 0 : 8);
        textView.setTextSize(1, w1bVar.y ? 13.0f : 14.0f);
        textView.setText(sc6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", sc6.M0(2131744679, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", sc6.M0(2131744759, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", sc6.M0(2131744702, null)));
        }
        de0Var2.setTranslationX(0.0f);
        de0Var2.setTranslationY(0.0f);
        de0Var.setVisibility(8);
        de0Var2.setRoundRadius(gl.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            de0Var2.setImageDrawable(new ywa(de0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(sc6.M0(2131749861, null));
            s76Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            de0Var2.setImageDrawable(new ywa(de0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(sc6.M0(2131749863, null));
            s76Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (cec.C(n)) {
                        str = sc6.M0(2131744574, null);
                        de0Var2.setImageDrawable(w1b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        rb0Var.q(X1);
                        de0Var2.g(X1, rb0Var);
                        str = cec.r(X1);
                    } else {
                        TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        rb0Var.p(M0);
                        de0Var2.g(M0, rb0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        qo5 qo5Var = new qo5(16.0f, i4, s76Var);
                        qo5Var.a(4.0f);
                        qo5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(qo5Var, 0, 1, 33);
                        b2b.e1(qo5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new gm(starsTransaction.stargift.getDocument(), s76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) sc6.M0(z11 ? 2131744862 : 2131744867, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) sc6.M0(z11 ? 2131744866 : 2131744863, null));
                            }
                            s76Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new gm(starsTransaction.stargift.getDocument(), s76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) sc6.M0(z12 ? 2131744862 : 2131744865, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) sc6.M0(z12 ? 2131744864 : 2131744863, null));
                            }
                            s76Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            s76Var.setText(TextUtils.concat(spannableString4, " ", sc6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                s76Var.setText(sc6.M0(z14 ? 2131744860 : 2131744861, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    s76Var.setText(TextUtils.concat(spannableString4, " ", sc6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        s76Var.setText(TextUtils.concat(spannableString4, " ", sc6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    s76Var.setText(TextUtils.concat(spannableString4, " ", sc6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            s76Var.setVisibility(0);
                            s76Var.setText(sc6.M0(2131744579, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            s76Var.setVisibility(0);
                            Locale locale = Locale.US;
                            s76Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.M0(starsTransaction.reaction ? 2131744593 : 2131744594, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.M0(2131744584, null));
                    } else if (z8) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.a0(null, null, 2131744810, bc.I0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.M0(2131744751, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.M0(2131744742, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        s76Var.setVisibility(z3 ? 8 : 0);
                        s76Var.setText(sc6.M0(2131744680, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            qo5 qo5Var2 = new qo5(14.0f, i4, s76Var);
                            qo5Var2.a(4.0f);
                            qo5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(qo5Var2, 0, 1, 33);
                            qo5Var2.b.d0(io5.p(g0d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            s76Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            s76Var.setText(yv3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), s76Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            s76Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            s76Var.setText(yv3.m(str5 != null ? str5 : "", s76Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            s76Var.setVisibility(0);
                            s76Var.setText(sc6.M0(2131744853, null));
                        } else {
                            textView3.setText(sc6.M0(2131744853, null));
                            s76Var.setVisibility(z3 ? 8 : 0);
                            s76Var.setText(str);
                        }
                        w1bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            de0 de0Var3 = i7 == 0 ? de0Var2 : de0Var;
                            de0Var3.setRoundRadius(gl.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                io5 i9 = io5.i(tc4.x(messageMedia.photo.sizes, gl.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                io5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    io5Var = io5.c(tc4.x(messageMedia.document.thumbs, gl.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    io5Var = null;
                                }
                            }
                            de0Var3.setVisibility(i2);
                            Integer num2 = num;
                            de0Var3.k(io5Var, "46_46", null, null, null, num2);
                            w1bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < w1bVar.e) {
                            de0 de0Var4 = i10 == 0 ? de0Var2 : de0Var;
                            float f = i10;
                            de0Var4.setTranslationX(((f - (w1bVar.e / 2.0f)) * gl.M(4.33f)) + gl.M(2.0f));
                            de0Var4.setTranslationY((f - (w1bVar.e / 2.0f)) * gl.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(sc6.M0(2131744608, null));
                        s76Var.setText(sc6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        de0Var2.setImageDrawable(w1b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(sc6.M0(2131744595, null));
                            de0Var2.setImageDrawable(w1b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(sc6.M0(2131744595, null));
                            de0Var2.setImageDrawable(w1b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(sc6.M0(2131744751, null));
                                s76Var.setText(sc6.M0(z2 ? 2131744577 : 2131744574, null));
                                s76Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744600;
                                        textView3.setText(sc6.M0(i, null));
                                    }
                                }
                                i = 2131744570;
                                textView3.setText(sc6.M0(i, null));
                            }
                            de0Var2.setImageDrawable(w1b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(sc6.M0(2131744610, null));
                            de0Var2.setImageDrawable(w1b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(sc6.M0(2131744572, null));
                            de0Var2.setImageDrawable(w1b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(sc6.M0(2131744611, null));
                            de0Var2.setImageDrawable(w1b.a(44, "ads"));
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
                    nrb.X(textView2, pqb.lk, null);
                    textView2.setText(TextUtils.concat("+", b2b.F0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        nrb.X(textView2, pqb.nk, null);
                        textView2.setText(TextUtils.concat(b2b.F0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                w1bVar.E = z5;
                w1bVar.setWillNotDraw(!z5);
            }
            de0Var2.setImageDrawable(w1b.a(44, "search"));
            textView3.setText(sc6.M0(2131744585, null));
            s76Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        nrb.X(textView2, pqb.lk, null);
        textView2.setText(TextUtils.concat("+", b2b.F0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        w1bVar.E = z5;
        w1bVar.setWillNotDraw(!z5);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new w1b(i, kqbVar, context);
    }
}
