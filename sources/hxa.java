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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hxa extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new hxa());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0798  */
    @Override // yef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        vo5 vo5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        ixa ixaVar = (ixa) view;
        nyc nycVar = (nyc) zefVar.H;
        boolean z6 = zefVar.r;
        int i4 = ixaVar.a;
        SpannableString spannableString2 = ixaVar.w;
        SpannableString spannableString3 = ixaVar.x;
        vf0 vf0Var = ixaVar.d;
        md0 md0Var = ixaVar.b;
        TextView textView = ixaVar.r;
        TextView textView2 = ixaVar.s;
        vf0 vf0Var2 = ixaVar.c;
        TextView textView3 = ixaVar.f;
        Integer num = 0;
        x76 x76Var = ixaVar.n;
        long n = pth.n(nycVar.peer.peer);
        boolean z7 = nycVar.amount instanceof cyc;
        int i5 = nycVar.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || nycVar.stargift_upgrade || nycVar.stargift_drop_original_details || nycVar.posts_search) || nycVar.subscription || nycVar.floodskip || !(nycVar.stargift == null || nycVar.stargift_upgrade || nycVar.stargift_drop_original_details) || (nycVar.gift && (nycVar.peer instanceof tyc));
        ixaVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = ixaVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = pm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        x76Var.setVisibility(ixaVar.y ? 0 : 8);
        textView.setTextSize(1, ixaVar.y ? 13.0f : 14.0f);
        textView.setText(md6.Q(nycVar.date));
        if (nycVar.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", md6.M0(2131744444, null)));
        } else if (nycVar.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", md6.M0(2131744527, null)));
        } else if (nycVar.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", md6.M0(2131744467, null)));
        }
        vf0Var2.setTranslationX(0.0f);
        vf0Var2.setTranslationY(0.0f);
        vf0Var.setVisibility(8);
        vf0Var2.setRoundRadius(pm.M(46.0f));
        if (nycVar.stargift_upgrade && nycVar.stargift != null) {
            vf0Var2.setImageDrawable(new qsa(vf0Var2, nycVar.stargift, 46, 0.25f));
            textView3.setText(md6.M0(2131749789, null));
            x76Var.setVisibility(8);
        } else if (nycVar.stargift_drop_original_details && nycVar.stargift != null) {
            vf0Var2.setImageDrawable(new qsa(vf0Var2, nycVar.stargift, 46, 0.25f));
            textView3.setText(md6.M0(2131749791, null));
            x76Var.setVisibility(8);
        } else {
            if (!nycVar.posts_search) {
                if (n != 0) {
                    if (hif.C(n)) {
                        str = md6.M0(2131744334, null);
                        vf0Var2.setImageDrawable(ixa.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        w8d b2 = rd7.w1(i4).b2(Long.valueOf(n));
                        z3 = b2 == null;
                        md0Var.p(b2);
                        vf0Var2.h(b2, md0Var);
                        str = hif.r(b2);
                    } else {
                        jlb O0 = rd7.w1(i4).O0(Long.valueOf(-n));
                        z3 = O0 == null;
                        md0Var.o(O0);
                        vf0Var2.h(O0, md0Var);
                        str = O0 == null ? "" : O0.title;
                    }
                    if (nycVar.stargift != null) {
                        cp5 cp5Var = new cp5(16.0f, i4, x76Var);
                        cp5Var.a(4.0f);
                        cp5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(cp5Var, 0, 1, 33);
                        oxa.n1(cp5Var.b, nycVar.stargift, 16);
                        textView3.setText(str);
                        if (nycVar.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new pn(vci.b(nycVar.stargift), x76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean a = xci.a(nycVar.amount);
                            boolean z11 = nycVar.refund;
                            if (a) {
                                spannableStringBuilder.append((CharSequence) md6.M0(z11 ? 2131744630 : 2131744635, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) md6.M0(z11 ? 2131744634 : 2131744631, null));
                            }
                            x76Var.setText(spannableStringBuilder);
                        } else if (nycVar.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new pn(vci.b(nycVar.stargift), x76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean a2 = xci.a(nycVar.amount);
                            boolean z12 = nycVar.refund;
                            if (a2) {
                                spannableStringBuilder2.append((CharSequence) md6.M0(z12 ? 2131744630 : 2131744633, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) md6.M0(z12 ? 2131744632 : 2131744631, null));
                            }
                            x76Var.setText(spannableStringBuilder2);
                        } else if (nycVar.stargift_prepaid_upgrade) {
                            x76Var.setText(TextUtils.concat(spannableString4, " ", md6.M0(2131749796, null)));
                        } else {
                            boolean z13 = nycVar.stargift instanceof kxc;
                            boolean z14 = nycVar.refund;
                            if (z13) {
                                x76Var.setText(md6.M0(z14 ? 2131744628 : 2131744629, null));
                            } else {
                                boolean z15 = nycVar.stargift_auction_bid;
                                if (z14) {
                                    x76Var.setText(TextUtils.concat(spannableString4, " ", md6.M0(z15 ? 2131749795 : nycVar.amount.amount > 0 ? nycVar.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749798;
                                    } else if (nycVar.amount.amount > 0) {
                                        i3 = 2131749797;
                                    } else if (nycVar.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749789;
                                        x76Var.setText(TextUtils.concat(spannableString4, " ", md6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749790;
                                    }
                                    str2 = null;
                                    x76Var.setText(TextUtils.concat(spannableString4, " ", md6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (nycVar.subscription) {
                        textView3.setText(str);
                        int i6 = nycVar.subscription_period;
                        if (i6 == 2592000) {
                            x76Var.setVisibility(0);
                            x76Var.setText(md6.M0(2131744339, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            x76Var.setVisibility(0);
                            Locale locale = Locale.US;
                            x76Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (nycVar.phonegroup_message) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.M0(nycVar.reaction ? 2131744358 : 2131744359, null));
                    } else if (nycVar.paid_message) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.H(',', "StarsTransactionMessageFee", nycVar.paid_messages));
                    } else if (nycVar.premium_gift) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.M0(2131744348, null));
                    } else if (z8) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.a0(null, null, 2131744578, fc.R0(nycVar.starref_commission_permille)));
                    } else if (nycVar.gift) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.M0(2131744519, null));
                    } else if ((nycVar.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.M0(2131744510, null));
                    } else if (nycVar.reaction) {
                        textView3.setText(str);
                        x76Var.setVisibility(z3 ? 8 : 0);
                        x76Var.setText(md6.M0(2131744445, null));
                    } else if (nycVar.extended_media.isEmpty()) {
                        z2 = z7;
                        if (nycVar.photo != null) {
                            cp5 cp5Var2 = new cp5(14.0f, i4, x76Var);
                            cp5Var2.a(4.0f);
                            cp5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(cp5Var2, 0, 1, 33);
                            cp5Var2.b.b0(vo5.p(k6g.c(nycVar.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            x76Var.setVisibility(z3 ? 8 : 0);
                            String str4 = nycVar.title;
                            x76Var.setText(lw3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), x76Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            x76Var.setVisibility(z3 ? 8 : 0);
                            String str5 = nycVar.title;
                            x76Var.setText(lw3.m(str5 != null ? str5 : "", x76Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            x76Var.setVisibility(0);
                            x76Var.setText(md6.M0(2131744621, null));
                        } else {
                            textView3.setText(md6.M0(2131744621, null));
                            x76Var.setVisibility(z3 ? 8 : 0);
                            x76Var.setText(str);
                        }
                        ixaVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, nycVar.extended_media.size()); i8 = 2) {
                            zdc zdcVar = nycVar.extended_media.get(i7);
                            fec fecVar = zdcVar instanceof aec ? ((aec) zdcVar).media : null;
                            vf0 vf0Var3 = i7 == 0 ? vf0Var2 : vf0Var;
                            vf0Var3.setRoundRadius(pm.M(12.0f));
                            if (fecVar instanceof zec) {
                                i2 = 0;
                                vo5 h = vo5.h(sc4.y(fecVar.photo.sizes, pm.M(46.0f), true, null, false), fecVar.photo);
                                z4 = z7;
                                vo5Var = h;
                            } else {
                                i2 = 0;
                                if (fecVar instanceof kec) {
                                    boolean z16 = z7;
                                    vo5Var = vo5.c(sc4.y(fecVar.document.thumbs, pm.M(46.0f), true, null, false), fecVar.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    vo5Var = null;
                                }
                            }
                            vf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            vf0Var3.k(vo5Var, "46_46", null, null, null, num2);
                            ixaVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i9 = 0;
                        while (i9 < ixaVar.e) {
                            vf0 vf0Var4 = i9 == 0 ? vf0Var2 : vf0Var;
                            float f = i9;
                            vf0Var4.setTranslationX(((f - (ixaVar.e / 2.0f)) * pm.M(4.33f)) + pm.M(2.0f));
                            vf0Var4.setTranslationY((f - (ixaVar.e / 2.0f)) * pm.M(4.33f));
                            i9++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (nycVar.floodskip) {
                        textView3.setText(md6.M0(2131744373, null));
                        x76Var.setText(md6.H(',', "StarsTransactionFloodskipMessages", nycVar.floodskip_number));
                        vf0Var2.setImageDrawable(ixa.a(44, "api"));
                    } else {
                        oyc oycVar = nycVar.peer;
                        if (oycVar instanceof syc) {
                            textView3.setText(md6.M0(2131744360, null));
                            vf0Var2.setImageDrawable(ixa.a(44, "ios"));
                        } else if (oycVar instanceof uyc) {
                            textView3.setText(md6.M0(2131744360, null));
                            vf0Var2.setImageDrawable(ixa.a(44, "android"));
                        } else if (oycVar instanceof tyc) {
                            if (nycVar.gift) {
                                textView3.setText(md6.M0(2131744519, null));
                                x76Var.setText(md6.M0(z2 ? 2131744337 : 2131744334, null));
                                x76Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = nycVar.refund;
                                    ayc aycVar = nycVar.amount;
                                    if (!z17 ? !xci.a(aycVar) : !xci.c(aycVar)) {
                                        i = 2131744365;
                                        textView3.setText(md6.M0(i, null));
                                    }
                                }
                                i = 2131744330;
                                textView3.setText(md6.M0(i, null));
                            }
                            vf0Var2.setImageDrawable(ixa.a(44, "fragment"));
                        } else if (oycVar instanceof vyc) {
                            textView3.setText(md6.M0(2131744375, null));
                            vf0Var2.setImageDrawable(ixa.a(44, "premiumbot"));
                        } else if (oycVar instanceof wyc) {
                            textView3.setText(md6.M0(2131744332, null));
                            vf0Var2.setImageDrawable(ixa.a(44, "?"));
                        } else if (oycVar instanceof ryc) {
                            textView3.setText(md6.M0(2131744376, null));
                            vf0Var2.setImageDrawable(ixa.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            vf0Var2.setImageDrawable(null);
                        }
                    }
                }
                ayc aycVar2 = nycVar.amount;
                j = aycVar2.amount;
                if (j <= 0 || (j == 0 && aycVar2.nanos > 0)) {
                    textView2.setVisibility(0);
                    fwe.X(textView2, eve.dk, null);
                    textView2.setText(TextUtils.concat("+", oxa.O0(nycVar.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && aycVar2.nanos < 0)) {
                        textView2.setVisibility(0);
                        fwe.X(textView2, eve.fk, null);
                        textView2.setText(TextUtils.concat(oxa.O0(nycVar.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                ixaVar.H = z5;
                ixaVar.setWillNotDraw(!z5);
            }
            vf0Var2.setImageDrawable(ixa.a(44, "search"));
            textView3.setText(md6.M0(2131744349, null));
            x76Var.setVisibility(8);
        }
        z2 = z7;
        ayc aycVar22 = nycVar.amount;
        j = aycVar22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        fwe.X(textView2, eve.dk, null);
        textView2.setText(TextUtils.concat("+", oxa.O0(nycVar.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        ixaVar.H = z5;
        ixaVar.setWillNotDraw(!z5);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ixa(i, aveVar, context);
    }
}
