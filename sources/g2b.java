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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g2b extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new g2b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0798  */
    @Override // zef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        tq5 tq5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        h2b h2bVar = (h2b) view;
        kyc kycVar = (kyc) affVar.H;
        boolean z6 = affVar.r;
        int i4 = h2bVar.a;
        SpannableString spannableString2 = h2bVar.w;
        SpannableString spannableString3 = h2bVar.x;
        wf0 wf0Var = h2bVar.d;
        nd0 nd0Var = h2bVar.b;
        TextView textView = h2bVar.r;
        TextView textView2 = h2bVar.s;
        wf0 wf0Var2 = h2bVar.c;
        TextView textView3 = h2bVar.f;
        Integer num = 0;
        aa6 aa6Var = h2bVar.n;
        long n = nth.n(kycVar.peer.peer);
        boolean z7 = kycVar.amount instanceof zxc;
        int i5 = kycVar.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || kycVar.stargift_upgrade || kycVar.stargift_drop_original_details || kycVar.posts_search) || kycVar.subscription || kycVar.floodskip || !(kycVar.stargift == null || kycVar.stargift_upgrade || kycVar.stargift_drop_original_details) || (kycVar.gift && (kycVar.peer instanceof qyc));
        h2bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = h2bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = pm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        aa6Var.setVisibility(h2bVar.y ? 0 : 8);
        textView.setTextSize(1, h2bVar.y ? 13.0f : 14.0f);
        textView.setText(rf6.Q(kycVar.date));
        if (kycVar.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", rf6.M0(2131744448, null)));
        } else if (kycVar.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", rf6.M0(2131744528, null)));
        } else if (kycVar.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", rf6.M0(2131744471, null)));
        }
        wf0Var2.setTranslationX(0.0f);
        wf0Var2.setTranslationY(0.0f);
        wf0Var.setVisibility(8);
        wf0Var2.setRoundRadius(pm.M(46.0f));
        if (kycVar.stargift_upgrade && kycVar.stargift != null) {
            wf0Var2.setImageDrawable(new nxa(wf0Var2, kycVar.stargift, 46, 0.25f));
            textView3.setText(rf6.M0(2131749789, null));
            aa6Var.setVisibility(8);
        } else if (kycVar.stargift_drop_original_details && kycVar.stargift != null) {
            wf0Var2.setImageDrawable(new nxa(wf0Var2, kycVar.stargift, 46, 0.25f));
            textView3.setText(rf6.M0(2131749791, null));
            aa6Var.setVisibility(8);
        } else {
            if (!kycVar.posts_search) {
                if (n != 0) {
                    if (iif.C(n)) {
                        str = rf6.M0(2131744343, null);
                        wf0Var2.setImageDrawable(h2b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        s8d b2 = gg7.w1(i4).b2(Long.valueOf(n));
                        z3 = b2 == null;
                        nd0Var.p(b2);
                        wf0Var2.g(b2, nd0Var);
                        str = iif.r(b2);
                    } else {
                        iqb O0 = gg7.w1(i4).O0(Long.valueOf(-n));
                        z3 = O0 == null;
                        nd0Var.o(O0);
                        wf0Var2.g(O0, nd0Var);
                        str = O0 == null ? "" : O0.title;
                    }
                    if (kycVar.stargift != null) {
                        ar5 ar5Var = new ar5(16.0f, i4, aa6Var);
                        ar5Var.a(4.0f);
                        ar5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(ar5Var, 0, 1, 33);
                        n2b.m1(ar5Var.b, kycVar.stargift, 16);
                        textView3.setText(str);
                        if (kycVar.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new pn(roe.b(kycVar.stargift), aa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean a = zbi.a(kycVar.amount);
                            boolean z11 = kycVar.refund;
                            if (a) {
                                spannableStringBuilder.append((CharSequence) rf6.M0(z11 ? 2131744631 : 2131744636, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) rf6.M0(z11 ? 2131744635 : 2131744632, null));
                            }
                            aa6Var.setText(spannableStringBuilder);
                        } else if (kycVar.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new pn(roe.b(kycVar.stargift), aa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean a2 = zbi.a(kycVar.amount);
                            boolean z12 = kycVar.refund;
                            if (a2) {
                                spannableStringBuilder2.append((CharSequence) rf6.M0(z12 ? 2131744631 : 2131744634, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) rf6.M0(z12 ? 2131744633 : 2131744632, null));
                            }
                            aa6Var.setText(spannableStringBuilder2);
                        } else if (kycVar.stargift_prepaid_upgrade) {
                            aa6Var.setText(TextUtils.concat(spannableString4, " ", rf6.M0(2131749796, null)));
                        } else {
                            boolean z13 = kycVar.stargift instanceof nxc;
                            boolean z14 = kycVar.refund;
                            if (z13) {
                                aa6Var.setText(rf6.M0(z14 ? 2131744629 : 2131744630, null));
                            } else {
                                boolean z15 = kycVar.stargift_auction_bid;
                                if (z14) {
                                    aa6Var.setText(TextUtils.concat(spannableString4, " ", rf6.M0(z15 ? 2131749795 : kycVar.amount.amount > 0 ? kycVar.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749798;
                                    } else if (kycVar.amount.amount > 0) {
                                        i3 = 2131749797;
                                    } else if (kycVar.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749789;
                                        aa6Var.setText(TextUtils.concat(spannableString4, " ", rf6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749790;
                                    }
                                    str2 = null;
                                    aa6Var.setText(TextUtils.concat(spannableString4, " ", rf6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (kycVar.subscription) {
                        textView3.setText(str);
                        int i6 = kycVar.subscription_period;
                        if (i6 == 2592000) {
                            aa6Var.setVisibility(0);
                            aa6Var.setText(rf6.M0(2131744348, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            aa6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            aa6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (kycVar.phonegroup_message) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.M0(kycVar.reaction ? 2131744362 : 2131744363, null));
                    } else if (kycVar.paid_message) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.H(',', "StarsTransactionMessageFee", kycVar.paid_messages));
                    } else if (kycVar.premium_gift) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.M0(2131744353, null));
                    } else if (z8) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.a0(null, null, 2131744579, fc.R0(kycVar.starref_commission_permille)));
                    } else if (kycVar.gift) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.M0(2131744520, null));
                    } else if ((kycVar.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.M0(2131744511, null));
                    } else if (kycVar.reaction) {
                        textView3.setText(str);
                        aa6Var.setVisibility(z3 ? 8 : 0);
                        aa6Var.setText(rf6.M0(2131744449, null));
                    } else if (kycVar.extended_media.isEmpty()) {
                        z2 = z7;
                        if (kycVar.photo != null) {
                            ar5 ar5Var2 = new ar5(14.0f, i4, aa6Var);
                            ar5Var2.a(4.0f);
                            ar5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(ar5Var2, 0, 1, 33);
                            ar5Var2.b.b0(tq5.p(o6g.c(kycVar.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            aa6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = kycVar.title;
                            aa6Var.setText(wx3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), aa6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            aa6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = kycVar.title;
                            aa6Var.setText(wx3.m(str5 != null ? str5 : "", aa6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            aa6Var.setVisibility(0);
                            aa6Var.setText(rf6.M0(2131744622, null));
                        } else {
                            textView3.setText(rf6.M0(2131744622, null));
                            aa6Var.setVisibility(z3 ? 8 : 0);
                            aa6Var.setText(str);
                        }
                        h2bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, kycVar.extended_media.size()); i8 = 2) {
                            gfc gfcVar = kycVar.extended_media.get(i7);
                            mfc mfcVar = gfcVar instanceof hfc ? ((hfc) gfcVar).media : null;
                            wf0 wf0Var3 = i7 == 0 ? wf0Var2 : wf0Var;
                            wf0Var3.setRoundRadius(pm.M(12.0f));
                            if (mfcVar instanceof fgc) {
                                i2 = 0;
                                tq5 j2 = tq5.j(le4.y(mfcVar.photo.sizes, pm.M(46.0f), true, null, false), mfcVar.photo);
                                z4 = z7;
                                tq5Var = j2;
                            } else {
                                i2 = 0;
                                if (mfcVar instanceof rfc) {
                                    boolean z16 = z7;
                                    tq5Var = tq5.d(le4.y(mfcVar.document.thumbs, pm.M(46.0f), true, null, false), mfcVar.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    tq5Var = null;
                                }
                            }
                            wf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            wf0Var3.k(tq5Var, "46_46", null, null, null, num2);
                            h2bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i9 = 0;
                        while (i9 < h2bVar.e) {
                            wf0 wf0Var4 = i9 == 0 ? wf0Var2 : wf0Var;
                            float f = i9;
                            wf0Var4.setTranslationX(((f - (h2bVar.e / 2.0f)) * pm.M(4.33f)) + pm.M(2.0f));
                            wf0Var4.setTranslationY((f - (h2bVar.e / 2.0f)) * pm.M(4.33f));
                            i9++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (kycVar.floodskip) {
                        textView3.setText(rf6.M0(2131744377, null));
                        aa6Var.setText(rf6.H(',', "StarsTransactionFloodskipMessages", kycVar.floodskip_number));
                        wf0Var2.setImageDrawable(h2b.a(44, "api"));
                    } else {
                        lyc lycVar = kycVar.peer;
                        if (lycVar instanceof pyc) {
                            textView3.setText(rf6.M0(2131744364, null));
                            wf0Var2.setImageDrawable(h2b.a(44, "ios"));
                        } else if (lycVar instanceof ryc) {
                            textView3.setText(rf6.M0(2131744364, null));
                            wf0Var2.setImageDrawable(h2b.a(44, "android"));
                        } else if (lycVar instanceof qyc) {
                            if (kycVar.gift) {
                                textView3.setText(rf6.M0(2131744520, null));
                                aa6Var.setText(rf6.M0(z2 ? 2131744346 : 2131744343, null));
                                aa6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = kycVar.refund;
                                    xxc xxcVar = kycVar.amount;
                                    if (!z17 ? !zbi.a(xxcVar) : !zbi.c(xxcVar)) {
                                        i = 2131744369;
                                        textView3.setText(rf6.M0(i, null));
                                    }
                                }
                                i = 2131744339;
                                textView3.setText(rf6.M0(i, null));
                            }
                            wf0Var2.setImageDrawable(h2b.a(44, "fragment"));
                        } else if (lycVar instanceof syc) {
                            textView3.setText(rf6.M0(2131744379, null));
                            wf0Var2.setImageDrawable(h2b.a(44, "premiumbot"));
                        } else if (lycVar instanceof tyc) {
                            textView3.setText(rf6.M0(2131744341, null));
                            wf0Var2.setImageDrawable(h2b.a(44, "?"));
                        } else if (lycVar instanceof oyc) {
                            textView3.setText(rf6.M0(2131744380, null));
                            wf0Var2.setImageDrawable(h2b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            wf0Var2.setImageDrawable(null);
                        }
                    }
                }
                xxc xxcVar2 = kycVar.amount;
                j = xxcVar2.amount;
                if (j <= 0 || (j == 0 && xxcVar2.nanos > 0)) {
                    textView2.setVisibility(0);
                    bwe.X(textView2, ave.dk, null);
                    textView2.setText(TextUtils.concat("+", n2b.O0(kycVar.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && xxcVar2.nanos < 0)) {
                        textView2.setVisibility(0);
                        bwe.X(textView2, ave.fk, null);
                        textView2.setText(TextUtils.concat(n2b.O0(kycVar.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                h2bVar.H = z5;
                h2bVar.setWillNotDraw(!z5);
            }
            wf0Var2.setImageDrawable(h2b.a(44, "search"));
            textView3.setText(rf6.M0(2131744354, null));
            aa6Var.setVisibility(8);
        }
        z2 = z7;
        xxc xxcVar22 = kycVar.amount;
        j = xxcVar22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        bwe.X(textView2, ave.dk, null);
        textView2.setText(TextUtils.concat("+", n2b.O0(kycVar.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        h2bVar.H = z5;
        h2bVar.setWillNotDraw(!z5);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new h2b(i, wueVar, context);
    }
}
