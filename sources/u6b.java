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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u6b extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new u6b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // xfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        sr5 sr5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        v6b v6bVar = (v6b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) yfcVar.H;
        boolean z6 = yfcVar.r;
        int i4 = v6bVar.a;
        SpannableString spannableString2 = v6bVar.w;
        SpannableString spannableString3 = v6bVar.x;
        gf0 gf0Var = v6bVar.d;
        uc0 uc0Var = v6bVar.b;
        TextView textView = v6bVar.r;
        TextView textView2 = v6bVar.s;
        gf0 gf0Var2 = v6bVar.c;
        TextView textView3 = v6bVar.f;
        Integer num = 0;
        db6 db6Var = v6bVar.n;
        long n = ai3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        v6bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = v6bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = ul.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        db6Var.setVisibility(v6bVar.y ? 0 : 8);
        textView.setTextSize(1, v6bVar.y ? 13.0f : 14.0f);
        textView.setText(fg6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fg6.M0(2131744629, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fg6.M0(2131744709, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", fg6.M0(2131744652, null)));
        }
        gf0Var2.setTranslationX(0.0f);
        gf0Var2.setTranslationY(0.0f);
        gf0Var.setVisibility(8);
        gf0Var2.setRoundRadius(ul.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            gf0Var2.setImageDrawable(new a2b(gf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(fg6.M0(2131749862, null));
            db6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            gf0Var2.setImageDrawable(new a2b(gf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(fg6.M0(2131749864, null));
            db6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (ijc.C(n)) {
                        str = fg6.M0(2131744524, null);
                        gf0Var2.setImageDrawable(v6b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        uc0Var.q(X1);
                        gf0Var2.g(X1, uc0Var);
                        str = ijc.r(X1);
                    } else {
                        TLRPC.Chat M0 = qh7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        uc0Var.p(M0);
                        gf0Var2.g(M0, uc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        as5 as5Var = new as5(16.0f, i4, db6Var);
                        as5Var.a(4.0f);
                        as5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(as5Var, 0, 1, 33);
                        c7b.f1(as5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new um(starsTransaction.stargift.getDocument(), db6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) fg6.M0(z11 ? 2131744812 : 2131744817, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) fg6.M0(z11 ? 2131744816 : 2131744813, null));
                            }
                            db6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new um(starsTransaction.stargift.getDocument(), db6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) fg6.M0(z12 ? 2131744812 : 2131744815, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) fg6.M0(z12 ? 2131744814 : 2131744813, null));
                            }
                            db6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            db6Var.setText(TextUtils.concat(spannableString4, " ", fg6.M0(2131749869, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                db6Var.setText(fg6.M0(z14 ? 2131744810 : 2131744811, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    db6Var.setText(TextUtils.concat(spannableString4, " ", fg6.M0(z15 ? 2131749868 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749865 : 2131749866 : 2131749867, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749871;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749862;
                                        db6Var.setText(TextUtils.concat(spannableString4, " ", fg6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749863;
                                    }
                                    str2 = null;
                                    db6Var.setText(TextUtils.concat(spannableString4, " ", fg6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            db6Var.setVisibility(0);
                            db6Var.setText(fg6.M0(2131744529, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            db6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            db6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.M0(starsTransaction.reaction ? 2131744543 : 2131744544, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.M0(2131744534, null));
                    } else if (z8) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.a0(null, null, 2131744760, ec.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.M0(2131744701, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.M0(2131744692, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        db6Var.setVisibility(z3 ? 8 : 0);
                        db6Var.setText(fg6.M0(2131744630, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            as5 as5Var2 = new as5(14.0f, i4, db6Var);
                            as5Var2.a(4.0f);
                            as5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(as5Var2, 0, 1, 33);
                            as5Var2.b.d0(sr5.p(x5d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            db6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            db6Var.setText(yx3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), db6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            db6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            db6Var.setText(yx3.m(str5 != null ? str5 : "", db6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            db6Var.setVisibility(0);
                            db6Var.setText(fg6.M0(2131744803, null));
                        } else {
                            textView3.setText(fg6.M0(2131744803, null));
                            db6Var.setVisibility(z3 ? 8 : 0);
                            db6Var.setText(str);
                        }
                        v6bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            gf0 gf0Var3 = i7 == 0 ? gf0Var2 : gf0Var;
                            gf0Var3.setRoundRadius(ul.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                sr5 i9 = sr5.i(df4.x(messageMedia.photo.sizes, ul.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                sr5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    sr5Var = sr5.c(df4.x(messageMedia.document.thumbs, ul.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    sr5Var = null;
                                }
                            }
                            gf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            gf0Var3.k(sr5Var, "46_46", null, null, null, num2);
                            v6bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < v6bVar.e) {
                            gf0 gf0Var4 = i10 == 0 ? gf0Var2 : gf0Var;
                            float f = i10;
                            gf0Var4.setTranslationX(((f - (v6bVar.e / 2.0f)) * ul.M(4.33f)) + ul.M(2.0f));
                            gf0Var4.setTranslationY((f - (v6bVar.e / 2.0f)) * ul.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(fg6.M0(2131744558, null));
                        db6Var.setText(fg6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        gf0Var2.setImageDrawable(v6b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(fg6.M0(2131744545, null));
                            gf0Var2.setImageDrawable(v6b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(fg6.M0(2131744545, null));
                            gf0Var2.setImageDrawable(v6b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(fg6.M0(2131744701, null));
                                db6Var.setText(fg6.M0(z2 ? 2131744527 : 2131744524, null));
                                db6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744550;
                                        textView3.setText(fg6.M0(i, null));
                                    }
                                }
                                i = 2131744520;
                                textView3.setText(fg6.M0(i, null));
                            }
                            gf0Var2.setImageDrawable(v6b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(fg6.M0(2131744560, null));
                            gf0Var2.setImageDrawable(v6b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(fg6.M0(2131744522, null));
                            gf0Var2.setImageDrawable(v6b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(fg6.M0(2131744561, null));
                            gf0Var2.setImageDrawable(v6b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            gf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    qwb.X(textView2, svb.jk, null);
                    textView2.setText(TextUtils.concat("+", c7b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        qwb.X(textView2, svb.lk, null);
                        textView2.setText(TextUtils.concat(c7b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                v6bVar.E = z5;
                v6bVar.setWillNotDraw(!z5);
            }
            gf0Var2.setImageDrawable(v6b.a(44, "search"));
            textView3.setText(fg6.M0(2131744535, null));
            db6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        qwb.X(textView2, svb.jk, null);
        textView2.setText(TextUtils.concat("+", c7b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        v6bVar.E = z5;
        v6bVar.setWillNotDraw(!z5);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new v6b(i, nvbVar, context);
    }
}
