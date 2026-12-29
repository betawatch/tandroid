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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e9b extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new e9b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0798  */
    @Override // u6f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        au5 au5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        f9b f9bVar = (f9b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) v6fVar.H;
        boolean z6 = v6fVar.r;
        int i4 = f9bVar.a;
        SpannableString spannableString2 = f9bVar.w;
        SpannableString spannableString3 = f9bVar.x;
        cg0 cg0Var = f9bVar.d;
        sd0 sd0Var = f9bVar.b;
        TextView textView = f9bVar.r;
        TextView textView2 = f9bVar.s;
        cg0 cg0Var2 = f9bVar.c;
        TextView textView3 = f9bVar.f;
        Integer num = 0;
        od6 od6Var = f9bVar.n;
        long n = gj3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof stc));
        f9bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = f9bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = nm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        od6Var.setVisibility(f9bVar.y ? 0 : 8);
        textView.setTextSize(1, f9bVar.y ? 13.0f : 14.0f);
        textView.setText(fj6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fj6.M0(2131744450, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fj6.M0(2131744530, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fj6.M0(2131744473, null)));
        }
        cg0Var2.setTranslationX(0.0f);
        cg0Var2.setTranslationY(0.0f);
        cg0Var.setVisibility(8);
        cg0Var2.setRoundRadius(nm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            cg0Var2.setImageDrawable(new j4b(cg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(fj6.M0(2131749789, null));
            od6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            cg0Var2.setImageDrawable(new j4b(cg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(fj6.M0(2131749791, null));
            od6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (faf.C(n)) {
                        str = fj6.M0(2131744345, null);
                        cg0Var2.setImageDrawable(f9b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        k2d b2 = mk7.w1(i4).b2(Long.valueOf(n));
                        z3 = b2 == null;
                        sd0Var.p(b2);
                        cg0Var2.g(b2, sd0Var);
                        str = faf.r(b2);
                    } else {
                        bxb O0 = mk7.w1(i4).O0(Long.valueOf(-n));
                        z3 = O0 == null;
                        sd0Var.o(O0);
                        cg0Var2.g(O0, sd0Var);
                        str = O0 == null ? "" : O0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        iu5 iu5Var = new iu5(16.0f, i4, od6Var);
                        iu5Var.a(4.0f);
                        iu5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(iu5Var, 0, 1, 33);
                        l9b.n1(iu5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new nn(starsTransaction.stargift.getDocument(), od6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) fj6.M0(z11 ? 2131744633 : 2131744638, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) fj6.M0(z11 ? 2131744637 : 2131744634, null));
                            }
                            od6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new nn(starsTransaction.stargift.getDocument(), od6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) fj6.M0(z12 ? 2131744633 : 2131744636, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) fj6.M0(z12 ? 2131744635 : 2131744634, null));
                            }
                            od6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            od6Var.setText(TextUtils.concat(spannableString4, " ", fj6.M0(2131749796, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                od6Var.setText(fj6.M0(z14 ? 2131744631 : 2131744632, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    od6Var.setText(TextUtils.concat(spannableString4, " ", fj6.M0(z15 ? 2131749795 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749798;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749797;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749789;
                                        od6Var.setText(TextUtils.concat(spannableString4, " ", fj6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749790;
                                    }
                                    str2 = null;
                                    od6Var.setText(TextUtils.concat(spannableString4, " ", fj6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            od6Var.setVisibility(0);
                            od6Var.setText(fj6.M0(2131744350, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            od6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            od6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.M0(starsTransaction.reaction ? 2131744364 : 2131744365, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.M0(2131744355, null));
                    } else if (z8) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.a0(null, null, 2131744581, dc.R0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.M0(2131744522, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.M0(2131744513, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        od6Var.setVisibility(z3 ? 8 : 0);
                        od6Var.setText(fj6.M0(2131744451, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            iu5 iu5Var2 = new iu5(14.0f, i4, od6Var);
                            iu5Var2.a(4.0f);
                            iu5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(iu5Var2, 0, 1, 33);
                            iu5Var2.b.b0(au5.p(wyf.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            od6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            od6Var.setText(oz3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), od6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            od6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            od6Var.setText(oz3.m(str5 != null ? str5 : "", od6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            od6Var.setVisibility(0);
                            od6Var.setText(fj6.M0(2131744624, null));
                        } else {
                            textView3.setText(fj6.M0(2131744624, null));
                            od6Var.setVisibility(z3 ? 8 : 0);
                            od6Var.setText(str);
                        }
                        f9bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            whc whcVar = starsTransaction.extended_media.get(i7);
                            TLRPC.MessageMedia messageMedia = whcVar instanceof xhc ? ((xhc) whcVar).media : null;
                            cg0 cg0Var3 = i7 == 0 ? cg0Var2 : cg0Var;
                            cg0Var3.setRoundRadius(nm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                au5 i9 = au5.i(pg4.y(messageMedia.photo.sizes, nm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                au5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    au5Var = au5.c(pg4.y(messageMedia.document.thumbs, nm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    au5Var = null;
                                }
                            }
                            cg0Var3.setVisibility(i2);
                            Integer num2 = num;
                            cg0Var3.k(au5Var, "46_46", null, null, null, num2);
                            f9bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < f9bVar.e) {
                            cg0 cg0Var4 = i10 == 0 ? cg0Var2 : cg0Var;
                            float f = i10;
                            cg0Var4.setTranslationX(((f - (f9bVar.e / 2.0f)) * nm.M(4.33f)) + nm.M(2.0f));
                            cg0Var4.setTranslationY((f - (f9bVar.e / 2.0f)) * nm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(fj6.M0(2131744379, null));
                        od6Var.setText(fj6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        cg0Var2.setImageDrawable(f9b.a(44, "api"));
                    } else {
                        ntc ntcVar = starsTransaction.peer;
                        if (ntcVar instanceof rtc) {
                            textView3.setText(fj6.M0(2131744366, null));
                            cg0Var2.setImageDrawable(f9b.a(44, "ios"));
                        } else if (ntcVar instanceof ttc) {
                            textView3.setText(fj6.M0(2131744366, null));
                            cg0Var2.setImageDrawable(f9b.a(44, "android"));
                        } else if (ntcVar instanceof stc) {
                            if (starsTransaction.gift) {
                                textView3.setText(fj6.M0(2131744522, null));
                                od6Var.setText(fj6.M0(z2 ? 2131744348 : 2131744345, null));
                                od6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744371;
                                        textView3.setText(fj6.M0(i, null));
                                    }
                                }
                                i = 2131744341;
                                textView3.setText(fj6.M0(i, null));
                            }
                            cg0Var2.setImageDrawable(f9b.a(44, "fragment"));
                        } else if (ntcVar instanceof utc) {
                            textView3.setText(fj6.M0(2131744381, null));
                            cg0Var2.setImageDrawable(f9b.a(44, "premiumbot"));
                        } else if (ntcVar instanceof vtc) {
                            textView3.setText(fj6.M0(2131744343, null));
                            cg0Var2.setImageDrawable(f9b.a(44, "?"));
                        } else if (ntcVar instanceof qtc) {
                            textView3.setText(fj6.M0(2131744382, null));
                            cg0Var2.setImageDrawable(f9b.a(44, "ads"));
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
                    ane.X(textView2, yle.dk, null);
                    textView2.setText(TextUtils.concat("+", l9b.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        ane.X(textView2, yle.fk, null);
                        textView2.setText(TextUtils.concat(l9b.O0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                f9bVar.H = z5;
                f9bVar.setWillNotDraw(!z5);
            }
            cg0Var2.setImageDrawable(f9b.a(44, "search"));
            textView3.setText(fj6.M0(2131744356, null));
            od6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        ane.X(textView2, yle.dk, null);
        textView2.setText(TextUtils.concat("+", l9b.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        f9bVar.H = z5;
        f9bVar.setWillNotDraw(!z5);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new f9b(i, uleVar, context);
    }
}
