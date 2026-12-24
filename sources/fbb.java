// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class fbb extends s75 implements tw7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ox4 T;
    public ebb U;
    public bwa V;
    public g19 W;
    public View X;
    public mn0 Y;
    public mn0 Z;
    public mn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public g19 h0;
    public on4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public l61 n0;
    public bm6 o0;
    public l61 p0;
    public d1c q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final jha g0 = new jha(this, 25);

    public fbb() {
        this.N = true;
    }

    public static void D0(vvb vvbVar, int i, TL_stars.StarGift starGift, k0c k0cVar) {
        TextView textView = (TextView) ((svb) vvbVar.g(wi6.M0(2131750214, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        fi6 fi6Var = new fi6(textView, bm.M(90.0f), 0, k0cVar);
        fi6Var.a(p0c.p1(0.21f, textView.getPaint().getColor()), p0c.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(fi6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? wi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : wi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? wi6.H(',', "Gift2Availability2ValueNone", i3) : wi6.K("Gift2Availability4Value", i2, ',', wi6.E(i3, ',')));
                return;
            }
        }
        final a9b v = a9b.v(i, false);
        final long j = starGift.id;
        final gr9 gr9Var = new gr9(textView, (byte) 17);
        final boolean[] zArr = {false};
        final tw7[] tw7VarArr = new tw7[1];
        tw7VarArr[0] = new tw7() { // from class: m8b
            @Override // tw7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                a9b a9bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = xw7.L3) || (G = (a9bVar = a9b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                xw7.f(a9bVar.a).n(tw7VarArr[0], i6);
                gr9Var.a(G);
            }
        };
        int i4 = v.a;
        xw7 f = xw7.f(i4);
        tw7 tw7Var = tw7VarArr[0];
        int i5 = xw7.L3;
        f.a(tw7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            xw7.f(i4).n(tw7VarArr[0], i5);
            gr9Var.a(G);
        }
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new iab(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount) {
        return I0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(wi6.E(Math.abs(starsAmount.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
            String format = x0.format(j / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j2 = starsAmount.amount;
            int i2 = starsAmount.nanos;
            boolean z = false;
            if (i2 < 0 && j2 > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 <= 0 || j2 >= 0) {
                d = 1.0E9d;
                i = 0;
            } else {
                d = 1.0E9d;
                i = 1;
            }
            long j3 = i + j2;
            if (j2 != 0 ? j2 < 0 : i2 < 0) {
                z = true;
            }
            if (i2 == 0) {
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(wi6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(wi6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = x0;
            int i3 = starsAmount.nanos;
            double d2 = i3;
            if (i3 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = x0.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = starsAmount.amount;
            int i2 = starsAmount.nanos;
            if (i2 < 0 && j > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 <= 0 || j >= 0) {
                d = 1.0E9d;
                i = 0;
            } else {
                d = 1.0E9d;
                i = 1;
            }
            long j2 = i + j;
            boolean z = j != 0 ? j < 0 : i2 < 0;
            if (Math.abs(j2) > 1000 || starsAmount.nanos == 0) {
                if (starsAmount.amount <= 1000) {
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(wi6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + bm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(wi6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = x0;
            int i3 = starsAmount.nanos;
            double d2 = i3;
            if (i3 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                String substring = format2.substring(indexOf2);
                if (substring.length() > 1) {
                    spannableStringBuilder.append((CharSequence) substring.substring(0, Math.min(substring.length(), 3)));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder K0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = x0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat;
            }
            String format = decimalFormat.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = starsAmount.amount;
        int i2 = starsAmount.nanos;
        boolean z = false;
        if (i2 < 0 && j > 0) {
            i = -1;
            d = 1.0E9d;
        } else if (i2 <= 0 || j >= 0) {
            d = 1.0E9d;
            i = 0;
        } else {
            d = 1.0E9d;
            i = 1;
        }
        long j2 = i + j;
        if (j != 0 ? j < 0 : i2 < 0) {
            z = true;
        }
        if (i2 == 0) {
            spannableStringBuilder.append((CharSequence) wi6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(wi6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = x0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            x0 = decimalFormat2;
        }
        int i3 = starsAmount.nanos;
        double d2 = i3;
        if (i3 < 0) {
            d2 += d;
        }
        String format2 = decimalFormat2.format(d2 / d);
        int indexOf2 = format2.indexOf(".");
        if (indexOf2 >= 0) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), length + 1, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131744565, null));
        return spannableStringBuilder;
    }

    public static String L0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(wi6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return wi6.M0(2131744413, null);
        }
        if (starsTransaction.posts_search) {
            return wi6.M0(2131744417, null);
        }
        if (starsTransaction.premium_gift) {
            return wi6.M0(2131744416, null);
        }
        if (starsTransaction.phonegroup_message) {
            return wi6.M0(starsTransaction.reaction ? 2131744425 : 2131744426, null);
        }
        if (starsTransaction.paid_message) {
            return wi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return wi6.M0(2131744440, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return wi6.M0(2131744685, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return wi6.a0(null, null, 2131744642, fc.K0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return wi6.M0(2131749830, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return wi6.M0(z3 ? 2131749829 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749826 : 2131749827 : 2131749828, null);
            }
            return wi6.M0(z3 ? 2131749832 : starsAmount.amount > 0 ? 2131749831 : starsTransaction.stargift_upgrade ? 2131749823 : 2131749824, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return wi6.M0(2131744644, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return wi6.M0(2131744574, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return wi6.M0(moc.D(pk7.u1(i).Z1(Long.valueOf(qi3.n(starsTransaction.sent_by)))) ? 2131744582 : 2131744583, null);
            }
            return wi6.M0(2131744583, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = qi3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = znc.t0;
            if (n >= 0) {
                return moc.r(pk7.u1(i5).Z1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = pk7.u1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? wi6.M0(2131744442, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? wi6.M0(2131744443, null) : wi6.M0(2131744404, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744432;
                return wi6.M0(i2, null);
            }
        }
        i2 = 2131744402;
        return wi6.M0(i2, null);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f) {
        return T0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        gp2 gp2Var = new gp2(R.drawable.diamond, 0);
        gp2Var.d = false;
        gp2Var.r = 0.0f;
        gp2Var.s = f2;
        gp2Var.H = f3;
        gp2Var.I = f;
        gp2Var.J = f;
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "💎", "💎️");
        bm.M2(spannableStringBuilder, "💎", "💎 ");
        bm.M2(spannableStringBuilder, spannableString, "💎");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, gp2[] gp2VarArr) {
        return Z0(false, charSequence, f, gp2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, gp2[] gp2VarArr) {
        return Z0(z, charSequence, f, gp2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, gp2[] gp2VarArr, float f2, float f3, float f4) {
        gp2 gp2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (gp2VarArr == null || (gp2Var = gp2VarArr[0]) == null) {
            gp2Var = new gp2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (gp2VarArr != null) {
                gp2VarArr[0] = gp2Var;
            }
        }
        gp2Var.r = f2;
        gp2Var.s = f3;
        gp2Var.H = f4;
        if (z) {
            gp2Var.d = false;
            float f5 = f * 0.2f;
            gp2Var.I = f5;
            gp2Var.J = f5;
        } else {
            gp2Var.I = f;
            gp2Var.J = f;
        }
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "⭐", "⭐️");
        bm.M2(spannableStringBuilder, "⭐", "⭐ ");
        bm.M2(spannableStringBuilder, spannableString, "⭐");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, gp2[] gp2VarArr) {
        gp2 gp2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (gp2VarArr == null || (gp2Var = gp2VarArr[0]) == null) {
            gp2Var = new gp2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            gp2Var.I = f;
            gp2Var.J = f;
        }
        if (z) {
            gp2Var.d = false;
        }
        if (gp2VarArr != null) {
            gp2VarArr[0] = gp2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "⭐", "⭐️");
        bm.M2(spannableStringBuilder, "⭐", "⭐ ");
        bm.M2(spannableStringBuilder, spannableString, "⭐");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, gp2[] gp2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, gp2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder c1(boolean z, CharSequence charSequence, float f, gp2[] gp2VarArr) {
        int i;
        String str;
        gp2 gp2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        if (z) {
            str = "TON";
            i = R.drawable.mini_gram_72;
        } else {
            i = R.drawable.star_small_inner;
            str = "⭐";
        }
        SpannableString spannableString = new SpannableString(str.concat(" "));
        if (gp2VarArr != null) {
            gp2Var = gp2VarArr[0];
            if (gp2Var == null) {
                if (gp2VarArr.length > 0) {
                    gp2Var = new gp2(i, 0);
                    gp2VarArr[0] = gp2Var;
                }
            }
            gp2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            gp2Var.I = f;
            gp2Var.J = f;
            spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
            bm.M2(spannableStringBuilder, "⭐", "⭐️");
            bm.M2(spannableStringBuilder, "⭐", "⭐ ");
            bm.M2(spannableStringBuilder, spannableString, "⭐");
            bm.M2(spannableStringBuilder, "XTR", "XTR ");
            bm.M2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        gp2Var = new gp2(i, 0);
        gp2Var.d = false;
        if (z) {
        }
        gp2Var.I = f;
        gp2Var.J = f;
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "⭐", "⭐️");
        bm.M2(spannableStringBuilder, "⭐", "⭐ ");
        bm.M2(spannableStringBuilder, spannableString, "⭐");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static w9b d1(mf0 mf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final an3 an3Var = new an3(z, i, str, imageReceiver, new boolean[1]);
        an3Var.run();
        final byte b2 = 0;
        return new w9b(xw7.f(i).h(mf0Var, z ? xw7.a3 : xw7.Z2, new cqc() { // from class: v9b
            @Override // cqc
            public final void a(Object obj) {
                byte b3 = b2;
                an3 an3Var2 = an3Var;
                switch (b3) {
                    case 0:
                        an3Var2.run();
                        break;
                    default:
                        an3Var2.run();
                        break;
                }
            }
        }), xw7.f(i).h(mf0Var, xw7.A0, new cqc() { // from class: v9b
            @Override // cqc
            public final void a(Object obj) {
                byte b3 = b;
                an3 an3Var2 = an3Var;
                switch (b3) {
                    case 0:
                        an3Var2.run();
                        break;
                    default:
                        an3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void e1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        d1(mf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void f1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = uf4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(gu5.b(document), ho4.m(i, i, "_"), gu5.c(y, document), ho4.m(i, i, "_"), os3.d(document.thumbs, p0c.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void g1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        f1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static w9b h1(mf0 mf0Var, ImageReceiver imageReceiver, int i) {
        return d1(mf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void i1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        d1(mf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, k0c k0cVar) {
        int i2;
        if (context == null) {
            return;
        }
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i3 = nu9.i(context, 1);
        i3.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, o6f.t(-1, xw7.f2, 7, 0, 0, 0, 10));
        lab labVar = new lab(context, 70, 0);
        frameLayout.addView(labVar, o6f.c(-1.0f, -1));
        ox4 ox4Var = new ox4(context, 1, 2);
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        ox4Var.setStarParticlesView(labVar);
        frameLayout.addView(ox4Var, o6f.d(xw7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ox4Var.setPaused(false);
        TextView textView = new TextView(context);
        xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        ry0[] ry0VarArr = new ry0[1];
        textView.setText(wi6.H(' ', "BoostStars", (int) boost.stars));
        TextView j2 = nu9.j(i3, textView, o6f.t(-1, -2, 17, 20, 0, 20, 4), context);
        j2.setBackground(p0c.Z(bm.M(20.0f), -6915073));
        j2.setTextColor(-1);
        j2.setTextSize(1, 11.33f);
        j2.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        j2.setGravity(17);
        j2.setTypeface(bm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(wi6.H(' ', "BoostingBoostsCount", i4)));
        gp2 gp2Var = new gp2(R.drawable.mini_boost_badge, 2);
        float M = bm.M(0.66f);
        gp2Var.r = 0.0f;
        gp2Var.s = M;
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        j2.setText(spannableStringBuilder);
        i3.addView(j2, o6f.t(-2, 20, 17, 20, 4, 20, 4));
        vvb vvbVar = new vvb(context, k0cVar);
        vvbVar.o(wi6.M0(2131753614, null), i, j, new i9b(ry0VarArr, j, (byte) 6));
        vvbVar.g(wi6.M0(2131753613, null), wi6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = wi6.M0(2131753602, null);
            String M02 = wi6.M0(2131753601, null);
            i2 = 1;
            kx6 kx6Var = new kx6((Object) ry0VarArr, j, (Object) boost, (byte) 28);
            ry0VarArr = ry0VarArr;
            vvbVar.j(M0, M02, kx6Var);
        } else {
            i2 = 1;
        }
        String M03 = wi6.M0(2131753649, null);
        String format = wi6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = wi6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        vvbVar.g(M03, wi6.a0(null, null, 2131742157, objArr), null, null);
        String M04 = wi6.M0(2131753594, null);
        String format3 = wi6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = wi6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        vvbVar.g(M04, wi6.a0(null, null, 2131742157, objArr2), null, null);
        i3.addView(vvbVar, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ud6 ud6Var = new ud6(context, k0cVar);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setTextSize(i2, 14.0f);
        ud6Var.setText(bm.R2(wi6.M0(2131744407, null), -1, 0, new gh1(context, b), null));
        ud6Var.setGravity(17);
        i3.addView(ud6Var, o6f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.i(wi6.M0(2131747424, null), false, true);
        l61Var.setOnClickListener(new g5(ry0VarArr, (byte) 5));
        i3.addView(l61Var, o6f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.N = i3;
        ry0VarArr[0] = g;
        g.R0 = false;
        g.F();
        e T = LaunchActivity.T();
        if (!bm.S1() && !bm.w1(T)) {
            ry0VarArr[0].U(T);
        }
        ox4Var.setPaused(false);
        ry0VarArr[0].show();
        ry0VarArr[0].n(new jha(ox4Var, (byte) 26));
    }

    public static efa k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, vpc vpcVar, k0c k0cVar) {
        jk jkVar = jk.a;
        efa efaVar = new efa(context, k0cVar, i, tL_starGiftUnique == null ? ik.h(pk7.u1(i).n4.o.f(), jkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(jk.b) : tL_starGiftUnique.getResellAmount(jkVar), new co9(vpcVar, r8, (byte) 21));
        efa[] efaVarArr = {efaVar};
        efaVar.show();
        return efaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final vpc vpcVar, k0c k0cVar) {
        ry0[] ry0VarArr;
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        l61 l61Var = null;
        textView.setText(wi6.M0(2131747325, null));
        textView.setTextSize(1, 20.0f);
        int i = p0c.A6;
        r1c.X(textView, i, k0cVar);
        linearLayout.addView(textView, o6f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        n48 n48Var = new n48(context, k0cVar);
        n48Var.setForceForceUseCenter(true);
        n48Var.setText(wi6.M0(2131747326, null));
        n48Var.setLeftPadding(bm.M(36.0f));
        r1c.X(editTextBoldCursor, i, k0cVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        r1c.C(editTextBoldCursor, p0c.fg, k0cVar);
        r1c.l(editTextBoldCursor, 36, p0c.gg, k0cVar);
        editTextBoldCursor.setGravity(wi6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new wu0(n48Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, o6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, o6f.p(-1, -2, 1.0f, xw7.D1));
        n48Var.e(editTextBoldCursor);
        n48Var.addView(linearLayout2, o6f.e(-1, -2, 48));
        linearLayout.addView(n48Var, o6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        r1c.X(textView2, p0c.u6, null);
        n48Var.addView(textView2, o6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ud6 ud6Var = new ud6(context, null);
        ud6Var.setText(bm.H2(bm.R2(wi6.M0(2131747328, null), -1, 0, new gh1(context, (byte) 18), null), true));
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        linearLayout.addView(ud6Var, o6f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i2 = m0c.i(24, k0cVar, context, true);
        i2.i(wi6.M0(j > 0 ? 2131747324 : 2131747330, null), false, true);
        linearLayout.addView(i2, o6f.o(-1, 48));
        if (j > 0 && z) {
            l61 i3 = m0c.i(24, k0cVar, context, false);
            i3.i(wi6.M0(2131747329, null), false, false);
            linearLayout.addView(i3, o6f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i3;
        }
        g.N = linearLayout;
        final ry0[] ry0VarArr2 = {g};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new jab(editTextBoldCursor, n48Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: o9b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                if (i4 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                i2.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                vpcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new r9b(editTextBoldCursor2, ry0VarArr2, (byte) 1));
                return true;
            }
        });
        p9b p9bVar = new p9b(zArr, vpcVar, editTextBoldCursor, i2, ry0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(p9bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            p9b p9bVar2 = new p9b(zArr, vpcVar, l61Var2, editTextBoldCursor2, ry0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ry0VarArr = ry0VarArr2;
            l61Var2.setOnClickListener(p9bVar2);
        } else {
            ry0VarArr = ry0VarArr2;
        }
        ry0VarArr[0].F();
        ry0VarArr[0].setOnDismissListener(new di4(editTextBoldCursor2, (byte) 3));
        ry0VarArr[0].show();
        e R = LaunchActivity.R();
        bm.h3(new r9b(ry0VarArr, editTextBoldCursor2), R instanceof zv1 ? ((zv1) R).da() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fcf  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x1014  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1066  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x109e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x10c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10ab  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0e81  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0d91  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0d9f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0db0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0e88 A[LOOP:0: B:66:0x0df5->B:75:0x0e88, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e98 A[EDGE_INSN: B:76:0x0e98->B:77:0x0e98 BREAK  A[LOOP:0: B:66:0x0df5->B:75:0x0e88], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0f12 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f25  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0f28  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0f99  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ry0 m1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final k0c k0cVar) {
        boolean z2;
        ry0 ry0Var;
        ry0[] ry0VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        k0c k0cVar2;
        TLRPC.Peer peer;
        long j3;
        gu5 gu5Var;
        gu5 c;
        int i3;
        final ry0[] ry0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        k0c k0cVar3;
        ViewGroup viewGroup;
        ry0[] ry0VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final ry0[] ry0VarArr4;
        vvb vvbVar;
        vvb vvbVar2;
        vvb vvbVar3;
        vvb vvbVar4;
        vvb vvbVar5;
        vvb vvbVar6;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        TL_stars.StarGift starGift2;
        ?? r3;
        e T;
        TLRPC.Chat M0;
        CharSequence charSequence2;
        int i6;
        int i7;
        gu5 gu5Var2;
        gu5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        vvb vvbVar7;
        ry0[] ry0VarArr5;
        final int i8;
        final ry0[] ry0VarArr6;
        int i9;
        long j4;
        vvb vvbVar8;
        int i10;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction5;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z6 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i11 = starsTransaction.flags;
        boolean z7 = (i11 & TLObject.FLAG_13) != 0;
        boolean z8 = ((131072 & i11) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z9 = (z8 || (i11 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        ry0 ry0Var2 = new ry0(k0cVar, context, false, false);
        ry0Var2.F();
        ry0[] ry0VarArr7 = new ry0[1];
        final LinearLayout i12 = nu9.i(context, 1);
        i12.setPadding(0, bm.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, bm.M(8.0f));
        i12.setClipChildren(false);
        i12.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                om omVar = new om(bm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                ry0VarArr = ry0VarArr7;
                ry0Var = ry0Var2;
                bab babVar = new bab(context, matrix, radialGradient, paint, omVar);
                omVar.l(babVar);
                omVar.i(stargiftattributepattern.document, false);
                babVar.setOrientation(1);
                mf0 mf0Var = new mf0(context);
                g1(mf0Var.getImageReceiver(), starsTransaction.stargift, xw7.p2);
                babVar.addView(mf0Var, o6f.t(xw7.p2, xw7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    cdf.a(mf0Var);
                    mf0Var.setOnClickListener(new ue((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = tef.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                babVar.addView(b, o6f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = tef.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(wi6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                babVar.addView(b2, o6f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = tef.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(X0(starsAmount3, TextUtils.concat(positive ? "+" : "", H0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    E0(spannableStringBuilder, b3, wi6.L0(2131744511));
                } else if (starsTransaction.failed) {
                    E0(spannableStringBuilder, b3, wi6.L0(2131744591));
                } else if (starsTransaction.pending) {
                    E0(spannableStringBuilder, b3, wi6.L0(2131744534));
                }
                b3.setText(spannableStringBuilder);
                babVar.addView(b3, o6f.t(-2, -2, 17, 0, 11, 0, 17));
                i12.addView(babVar, o6f.o(-1, -2));
                k0cVar2 = k0cVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i12;
                str = "";
                z3 = z9;
                ry0VarArr2 = ry0VarArr;
                vvb vvbVar9 = new vvb(context2, k0cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            h61 h61Var = (h61) ((svb) vvbVar9.e(wi6.L0(2131744701), wi6.L0(2131744708)).getChildAt(1)).getChildAt(0);
                            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                            tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            a9b.t(i).J(tL_inputSavedStarGiftUser, new ir2((Object) h61Var, i, (Object) context4, (Object) k0cVar2, (byte) 9));
                        }
                        TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                            long n = qi3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer2).peer);
                            vvbVar9.o(wi6.L0(2131744691), i, n, new i9b(ry0VarArr2, n, (byte) 5));
                            k0cVar3 = k0cVar;
                            vvbVar2 = vvbVar9;
                            i5 = i;
                            ry0VarArr3 = ry0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            k0cVar3 = k0cVar;
                            vvbVar6 = vvbVar9;
                            ry0VarArr3 = ry0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            viewGroup = viewGroup2;
                        }
                    } else {
                        final Context context5 = context2;
                        TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            String str2 = starGift.slug;
                            if (TextUtils.isEmpty(str2)) {
                                i9 = 2131750105;
                            } else {
                                String L02 = wi6.L0(2131750104);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750105;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                vvbVar9.j(L02, sb.toString(), new b29((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = znc.h(i).e();
                            long n2 = qi3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        vvbVar9.e(wi6.L0(starsTransaction6.refund ? 2131744703 : 2131744705), wi6.L0(2131744708));
                                    } else {
                                        vvbVar9.e(wi6.L0(starsTransaction6.refund ? 2131744705 : 2131744703), wi6.L0(2131744708));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    vvbVar9.e(wi6.L0(2131744704), wi6.L0(2131744708));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    vvbVar9.e(wi6.L0(2131744702), wi6.L0(2131744708));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                vvbVar9.e(wi6.L0(starsTransaction6.refund ? 2131744703 : 2131744707), wi6.L0(2131744708));
                                j4 = n2;
                                n2 = e;
                            } else {
                                vvbVar9.e(wi6.L0(starsTransaction6.refund ? 2131744706 : 2131744703), wi6.L0(2131744708));
                                j4 = e;
                            }
                            int i13 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i13 != 0) {
                                ry0VarArr4 = ry0VarArr2;
                                final byte b4 = 0;
                                k0cVar3 = k0cVar;
                                vvbVar8 = vvbVar9;
                                viewGroup = linearLayout;
                                i10 = i13;
                                final long j6 = n2;
                                j5 = e;
                                vvbVar8.o(wi6.L0(i9), i, j6, new Runnable() { // from class: n9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j7 = e;
                                        long j8 = j6;
                                        ry0[] ry0VarArr8 = ry0VarArr4;
                                        switch (b5) {
                                            case 0:
                                                ry0VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle k = j47.k(j8, "user_id");
                                                    if (j8 == j7) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ry0VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle k2 = j47.k(j8, "user_id");
                                                    if (j8 == j7) {
                                                        k2.putBoolean("my_profile", true);
                                                    }
                                                    k2.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(k2, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                k0cVar3 = k0cVar;
                                vvbVar8 = vvbVar9;
                                viewGroup = linearLayout;
                                ry0VarArr4 = ry0VarArr2;
                                i10 = i13;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j7 = j5;
                                final byte b5 = 1;
                                final long j8 = j4;
                                final ry0[] ry0VarArr8 = ry0VarArr4;
                                vvbVar8.o(wi6.L0(2131749836), i, j8, new Runnable() { // from class: n9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j72 = j7;
                                        long j82 = j8;
                                        ry0[] ry0VarArr82 = ry0VarArr8;
                                        switch (b52) {
                                            case 0:
                                                ry0VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle k = j47.k(j82, "user_id");
                                                    if (j82 == j72) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ry0VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle k2 = j47.k(j82, "user_id");
                                                    if (j82 == j72) {
                                                        k2.putBoolean("my_profile", true);
                                                    }
                                                    k2.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(k2, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                            vvb vvbVar10 = vvbVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    gp2[] gp2VarArr = new gp2[1];
                                    vvbVar10.e(b1(starsTransaction6.amount, "⭐️ " + ((Object) H0(tL_starsTonAmount)), gp2VarArr), wi6.L0(2131744431));
                                    gp2 gp2Var = gp2VarArr[0];
                                    if (gp2Var != null) {
                                        gp2Var.y = p0c.u0(p0c.xi, k0cVar3);
                                    }
                                } else {
                                    vvbVar10.e(c1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(wi6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), wi6.L0(2131744431));
                                }
                            }
                            i5 = i;
                            vvbVar5 = vvbVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            ry0VarArr3 = ry0VarArr4;
                            vvbVar2 = vvbVar5;
                        } else {
                            k0cVar3 = k0cVar;
                            viewGroup = linearLayout;
                            final ry0[] ry0VarArr9 = ry0VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                vvbVar6 = vvbVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                ry0VarArr3 = ry0VarArr9;
                            } else {
                                long e2 = j == 0 ? znc.h(i).e() : j;
                                final long n3 = qi3.n(starsTransaction6.peer.peer);
                                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = wi6.L0(2131744689);
                                        Runnable h9bVar = new h9b(ry0VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (Z1 == null || moc.z(Z1) || moc.b(n3)) ? null : wi6.L0(2131750196);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: f9b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                ry0[] ry0VarArr10 = ry0VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        ry0 ry0Var3 = ry0VarArr10[0];
                                                        Objects.requireNonNull(ry0Var3);
                                                        new a45(context5, i8, n3, null, new gr9(ry0Var3, (byte) 16)).show();
                                                        break;
                                                    default:
                                                        ry0 ry0Var4 = ry0VarArr10[0];
                                                        Objects.requireNonNull(ry0Var4);
                                                        new a45(context5, i8, n3, null, new gr9(ry0Var4, (byte) 16)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        vvbVar7 = vvbVar9;
                                        ry0VarArr6 = ry0VarArr9;
                                        vvbVar7.n(L03, i8, n3, h9bVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        vvbVar7 = vvbVar9;
                                        ry0VarArr6 = ry0VarArr9;
                                    }
                                    final byte b7 = 0;
                                    vvbVar7.o(wi6.L0(2131744688), i8, e2, new Runnable() { // from class: g9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i14 = i8;
                                            ry0[] ry0VarArr10 = ry0VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    ry0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", znc.h(i14).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ry0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", znc.h(i14).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ry0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", znc.h(i14).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ry0VarArr5 = ry0VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j9 = e2;
                                    if (n3 != j9) {
                                        final byte b8 = 1;
                                        vvbVar9.o(wi6.L0(2131744689), i, j9, new Runnable() { // from class: g9b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i14 = i;
                                                ry0[] ry0VarArr10 = ry0VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        ry0VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", znc.h(i14).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ry0VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", znc.h(i14).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ry0VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", znc.h(i14).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = wi6.L0(2131744688);
                                    Runnable h9bVar2 = new h9b(ry0VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (Z1 == null || moc.z(Z1) || moc.b(n3)) ? null : wi6.L0(2131750196);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: f9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            ry0[] ry0VarArr10 = ry0VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    ry0 ry0Var3 = ry0VarArr10[0];
                                                    Objects.requireNonNull(ry0Var3);
                                                    new a45(context, i, n3, null, new gr9(ry0Var3, (byte) 16)).show();
                                                    break;
                                                default:
                                                    ry0 ry0Var4 = ry0VarArr10[0];
                                                    Objects.requireNonNull(ry0Var4);
                                                    new a45(context, i, n3, null, new gr9(ry0Var4, (byte) 16)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    vvbVar7 = vvbVar9;
                                    ry0VarArr5 = ry0VarArr9;
                                    vvbVar7.n(L05, i, n3, h9bVar2, L06, runnable2);
                                }
                                vvbVar4 = vvbVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                ry0VarArr3 = ry0VarArr5;
                                context3 = context;
                                vvbVar = vvbVar4;
                                i5 = i;
                                vvbVar2 = vvbVar;
                            }
                        }
                    }
                    context3 = context;
                    vvbVar2 = vvbVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    k0cVar3 = k0cVar2;
                    viewGroup = linearLayout;
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction7.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n4 = qi3.n(starsTransactionPeer3.peer);
                        if (starsTransaction7.paid_message) {
                            vvbVar9.o(wi6.L0(positive ? 2131750105 : 2131749836), i, n4, new i9b(ry0VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                vvbVar9.e(c1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(wi6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), wi6.L0(2131744431));
                            }
                            vvbVar3 = vvbVar9;
                            ry0VarArr3 = ry0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = qi3.n(starsTransaction7.starref_peer);
                            vvbVar9.j(wi6.L0(2131744711), wi6.L0(2131744710), new i9b(ry0VarArr2, j, (byte) 1));
                            vvbVar9.o(wi6.L0(2131744714), i, n5, new i9b(ry0VarArr2, n5, (byte) 2));
                            vvbVar9.o(wi6.L0(2131744709), i, n4, new i9b(ry0VarArr2, n4, (byte) 3));
                            vvb vvbVar11 = vvbVar9;
                            vvbVar11.e(fc.K0(starsTransaction7.starref_commission_permille), wi6.L0(2131744713));
                            i5 = i;
                            ry0VarArr3 = ry0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            vvbVar6 = vvbVar11;
                            context3 = context;
                            vvbVar2 = vvbVar6;
                        } else {
                            vvb vvbVar12 = vvbVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                vvbVar12.j(wi6.L0(2131744711), wi6.L0(2131744710), new le2(i, context, j, n4, ry0VarArr2, k0cVar3, (byte) 7));
                                vvbVar12.o(wi6.L0(2131744712), i, n4, new i9b(ry0VarArr2, n4, (byte) 4));
                                ry0VarArr3 = ry0VarArr2;
                                vvbVar3 = vvbVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    vvbVar12.o(wi6.L0(2131744689), i, n4, new h9b(ry0VarArr2, starsTransaction7, n4, (byte) 1));
                                    vvbVar12.o(wi6.L0(2131744688), i, znc.h(i).e(), new Runnable() { // from class: g9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i14 = i;
                                            ry0[] ry0VarArr10 = ry0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    ry0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", znc.h(i14).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ry0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", znc.h(i14).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ry0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", znc.h(i14).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ry0[] ry0VarArr10 = ry0VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    vvbVar12.j(wi6.L0(2131744687), wi6.L0(2131744686), new h9b(ry0VarArr10, starsTransaction, n4, (byte) 2));
                                    vvbVar12.e(K0(starsTransaction3.amount), wi6.L0(2131744690));
                                    context3 = context;
                                    i5 = i;
                                    vvbVar2 = vvbVar12;
                                    ry0VarArr3 = ry0VarArr10;
                                } else {
                                    final ry0[] ry0VarArr11 = ry0VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        ry0VarArr4 = ry0VarArr11;
                                        vvb vvbVar13 = vvbVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b11 = 1;
                                            vvbVar13.o(wi6.L0(2131749836), i, n4, new Runnable() { // from class: k9b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j10 = n4;
                                                    ry0[] ry0VarArr12 = ry0VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            vvbVar13.e(wi6.I(starsTransaction3.premium_gift_months, "Months"), wi6.L0(2131744415));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b12 = 2;
                                            ry0VarArr3 = ry0VarArr4;
                                            context3 = context;
                                            vvbVar13.o(wi6.L0(2131744414), i, n4, new Runnable() { // from class: k9b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j10 = n4;
                                                    ry0[] ry0VarArr12 = ry0VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ry0VarArr12[0].dismiss();
                                                            if (!moc.C(j10)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(zv1.fa(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                s11.u(context6, wi6.M0(2131744405, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            vvbVar2 = vvbVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        vvbVar5 = vvbVar13;
                                        ry0VarArr3 = ry0VarArr4;
                                        vvbVar2 = vvbVar5;
                                    } else {
                                        final byte b13 = 0;
                                        vvbVar12.o(wi6.L0(2131744643), i, n4, new Runnable() { // from class: k9b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j10 = n4;
                                                ry0[] ry0VarArr12 = ry0VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        ry0VarArr12[0].dismiss();
                                                        if (!moc.C(j10)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(zv1.fa(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            s11.u(context6, wi6.M0(2131744405, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ry0VarArr12[0].dismiss();
                                                        if (!moc.C(j10)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(zv1.fa(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            s11.u(context6, wi6.M0(2131744405, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ry0VarArr12[0].dismiss();
                                                        if (!moc.C(j10)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(zv1.fa(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            s11.u(context6, wi6.M0(2131744405, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        vvbVar = vvbVar12;
                                        ry0VarArr3 = ry0VarArr11;
                                        i5 = i;
                                        vvbVar2 = vvbVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        vvbVar4 = vvbVar3;
                        context3 = context;
                        vvbVar = vvbVar4;
                        i5 = i;
                        vvbVar2 = vvbVar;
                    } else {
                        vvb vvbVar14 = vvbVar9;
                        ry0VarArr3 = ry0VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                ud6 ud6Var = new ud6(context3, k0cVar3);
                                ud6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                ud6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i14 = p0c.Rc;
                                r1c.X(ud6Var, i14, k0cVar3);
                                r1c.G(ud6Var, i14, k0cVar3);
                                ud6Var.setTextSize(1, 14.0f);
                                ud6Var.setSingleLine(true);
                                ud6Var.setDisablePaddingsOffsetY(true);
                                pd0 pd0Var = new pd0(24.0f, i5, ud6Var);
                                String L07 = wi6.L0(z6 ? 2131744409 : 2131744406);
                                jp2 a = zab.a(24, "fragment");
                                int M = bm.M(16.0f);
                                int M2 = bm.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                pd0Var.b.e0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(pd0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new dab(ry0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                ud6Var.setText(spannableStringBuilder2);
                                vvbVar14.m(ud6Var, wi6.L0(2131744414));
                                vvbVar2 = vvbVar14;
                            } else {
                                vvbVar14.e(wi6.L0(2131750472), wi6.L0(2131744412));
                                vvbVar2 = vvbVar14;
                            }
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            vvbVar14.e(wi6.L0(2131754216), wi6.L0(2131744412));
                            vvbVar2 = vvbVar14;
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            vvbVar14.e(wi6.L0(2131746811), wi6.L0(2131744412));
                            vvbVar2 = vvbVar14;
                        } else {
                            vvbVar2 = vvbVar14;
                            if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                vvbVar14.e(wi6.L0(2131744442), wi6.L0(2131744412));
                                vvbVar2 = vvbVar14;
                            }
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = qi3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    M0 = pk7.u1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        ud6 ud6Var2 = new ud6(context3, k0cVar3);
                        ud6Var2.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                        ud6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i15 = p0c.Rc;
                        r1c.X(ud6Var2, i15, k0cVar3);
                        r1c.G(ud6Var2, i15, k0cVar3);
                        ud6Var2.setTextSize(1, 14.0f);
                        ud6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i16 = 0;
                            int i17 = 0;
                            while (i17 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i17);
                                int i18 = i17 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                z5 = z6;
                                int i19 = size;
                                nu5 nu5Var = new nu5(24.0f, i5, ud6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i16;
                                    i7 = i18;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        gu5Var2 = null;
                                        if (gu5Var2 == null) {
                                            nu5Var.a(6.0f);
                                            nu5Var.b.b0(gu5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(nu5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i16 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i16 = i6;
                                        }
                                        if (i16 < 3) {
                                            break;
                                        }
                                        size = i19;
                                        i17 = i7;
                                        charSequence = charSequence2;
                                        z6 = z5;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = gu5.c(uf4.x(bm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i16;
                                    i7 = i18;
                                    c2 = gu5.i(uf4.x(bm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                gu5Var2 = c2;
                                if (gu5Var2 == null) {
                                }
                                if (i16 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = bf2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            j47.u(sb2, pk7.u1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        h9b h9bVar3 = new h9b(ry0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new eab(h9bVar3), length, spannableStringBuilder3.length(), 33);
                        ud6Var2.setSingleLine(true);
                        ud6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        ud6Var2.setText(spannableStringBuilder3);
                        ud6Var2.setOnClickListener(new wsa(h9bVar3, (byte) 11));
                        vvbVar2.m(ud6Var2, wi6.L0(starsTransaction3.reaction ? 2131744423 : 2131744424));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = wi6.L0(2131744429);
                            String str3 = starsTransaction3.id;
                            vvbVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new c7b((Object) ry0VarArr3, (Object) k0cVar3, (byte) 4));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            vvbVar2.e(wi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), wi6.L0(2131744435));
                        }
                        vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), wi6.L0(2131744441));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                D0(vvbVar2, i5, starGift2, k0cVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                vvbVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(vvbVar2, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), wi6.L0(2131744410));
                        }
                        if (!z5) {
                            ud6 ud6Var3 = new ud6(context3, k0cVar3);
                            r1c.X(ud6Var3, p0c.t6, k0cVar3);
                            r1c.G(ud6Var3, p0c.Rc, k0cVar3);
                            ud6Var3.setTextSize(1, 14.0f);
                            ud6Var3.setText(bm.T2(wi6.L0(2131744407), new gh1(context3, (byte) 16)));
                            ud6Var3.setGravity(17);
                            viewGroup3.addView(ud6Var3, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        l61 l61Var = new l61(context3, k0cVar3);
                        l61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            l61Var.h(wi6.L0(2131744403), false);
                        } else {
                            r3 = 0;
                            l61Var.h(wi6.L0(2131747424), false);
                        }
                        viewGroup3.addView(l61Var, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        ry0 ry0Var3 = ry0Var;
                        ry0Var3.N = viewGroup3;
                        ry0VarArr3[r3] = ry0Var3;
                        ry0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            l61Var.setOnClickListener(new b09(context3, starsTransaction3, (byte) 23));
                        } else {
                            l61Var.setOnClickListener(new g5(ry0VarArr3, (byte) 4));
                        }
                        ry0VarArr3[0].F();
                        T = LaunchActivity.T();
                        if (!bm.S1() && !bm.w1(T)) {
                            ry0VarArr3[0].U(T);
                        }
                        ry0VarArr3[0].show();
                        return ry0VarArr3[0];
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = wi6.L0(2131744429);
                    String str32 = starsTransaction3.id;
                    vvbVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new c7b((Object) ry0VarArr3, (Object) k0cVar3, (byte) 4));
                }
                if (starsTransaction3.floodskip) {
                    vvbVar2.e(wi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), wi6.L0(2131744435));
                }
                vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), wi6.L0(2131744441));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(vvbVar2, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var2 = new l61(context3, k0cVar3);
                l61Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(l61Var2, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ry0 ry0Var32 = ry0Var;
                ry0Var32.N = viewGroup32;
                ry0VarArr3[r3] = ry0Var32;
                ry0Var32.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                ry0VarArr3[0].F();
                T = LaunchActivity.T();
                if (!bm.S1()) {
                    ry0VarArr3[0].U(T);
                }
                ry0VarArr3[0].show();
                return ry0VarArr3[0];
            }
        }
        z2 = z7;
        ry0Var = ry0Var2;
        ry0VarArr = ry0VarArr7;
        final mf0 mf0Var2 = new mf0(context);
        if (starsTransaction.premium_gift) {
            h1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i12.addView(mf0Var2, o6f.t(xw7.p2, xw7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            jp2 a2 = kka.a(100, "search");
            int M3 = bm.M(40.0f);
            int M4 = bm.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            mf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i12;
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    k0cVar2 = k0cVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        i1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        e1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(mf0Var2, o6f.t(xw7.p2, xw7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i12;
                    z4 = z;
                    j2 = j;
                    k0cVar2 = k0cVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            z3 = z9;
                            mf0Var2.q(gu5.p(vbd.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            if (z3) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                ad0 ad0Var = new ad0();
                                str = "";
                                if (j3 < 0) {
                                    TLRPC.User Z12 = pk7.u1(i2).Z1(Long.valueOf(j3));
                                    ad0Var.n(Z12);
                                    mf0Var2.g(Z12, ad0Var);
                                } else {
                                    TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(-j3));
                                    ad0Var.l(M02);
                                    mf0Var2.g(M02, ad0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = qi3.n(peer);
                            ad0 ad0Var2 = new ad0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(mf0Var2, o6f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        jp2 a3 = kka.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = bm.M(40.0f);
                        int M6 = bm.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        mf0Var2.setImageDrawable(a3);
                    }
                } else {
                    mf0Var2.setRoundRadius(bm.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = gu5.i(uf4.x(bm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = gu5.c(uf4.x(bm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        gu5Var = null;
                        mf0Var2.k(gu5Var, "100_100", null, null, null, 0);
                        i12.addView(mf0Var2, o6f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: j9b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z11 ? j : qi3.n(starsTransaction8.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i20 = 0; i20 < starsTransaction8.extended_media.size(); i20++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i20);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction8.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j10 = -n7;
                                    tL_peerChannel.channel_id = j10;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j10;
                                    tL_message.date = starsTransaction8.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new fc7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.s0().U1(null, LaunchActivity.R(), k0cVar);
                                PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new cab(mf0Var2, i12, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        k0cVar2 = k0cVar;
                        i2 = i;
                        linearLayout = i12;
                        j2 = j;
                        mf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    gu5Var = c;
                    mf0Var2.k(gu5Var, "100_100", null, null, null, 0);
                    i12.addView(mf0Var2, o6f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: j9b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z11 ? j : qi3.n(starsTransaction8.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i20 = 0; i20 < starsTransaction8.extended_media.size(); i20++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i20);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction8.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j10 = -n7;
                                tL_peerChannel.channel_id = j10;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j10;
                                tL_message.date = starsTransaction8.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new fc7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.s0().U1(null, LaunchActivity.R(), k0cVar);
                            PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new cab(mf0Var2, i12, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    k0cVar2 = k0cVar;
                    i2 = i;
                    linearLayout = i12;
                    j2 = j;
                    mf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = p0c.d5;
                xu2.s(textView, i3, k0cVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(M0(i2, z4, starsTransaction2));
                TextView j10 = nu9.j(linearLayout, textView, o6f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                j10.setTextSize(1, 18.0f);
                j10.setTypeface(bm.o());
                j10.setGravity(17);
                r1c.X(j10, !positive ? p0c.dk : p0c.fk, k0cVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                j10.setText(c1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(j10.getText());
                if (!starsTransaction2.refund) {
                    E0(spannableStringBuilder4, j10, wi6.L0(2131744511));
                } else if (starsTransaction2.failed) {
                    r1c.X(j10, p0c.fk, k0cVar2);
                    E0(spannableStringBuilder4, j10, wi6.L0(2131744591));
                } else if (starsTransaction2.pending) {
                    r1c.X(j10, p0c.hk, k0cVar2);
                    E0(spannableStringBuilder4, j10, wi6.L0(2131744534));
                }
                j10.setText(spannableStringBuilder4);
                linearLayout.addView(j10, o6f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    ud6 ud6Var4 = new ud6(context2);
                    r1c.X(ud6Var4, i3, k0cVar2);
                    ud6Var4.setTextSize(1, 14.0f);
                    ud6Var4.setGravity(17);
                    r1c.G(ud6Var4, p0c.Rc, k0cVar2);
                    ud6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) bm.W2(wi6.Z(2131744421, fc.K0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == znc.h(i2).e() || bf2.w(2, pk7.u1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) bm.H2(bm.T2(wi6.L0(2131744420).replace(' ', (char) 160), new in0(j2, i2, (byte) 3)), true));
                    }
                    ud6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(ud6Var4, o6f.t(-1, -2, 17, 36, 0, 36, 4));
                    ry0VarArr2 = ry0VarArr;
                    vvb vvbVar92 = new vvb(context2, k0cVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift == null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z5 = z6;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), wi6.L0(2131744441));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(vvbVar2, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    l61 l61Var22 = new l61(context3, k0cVar3);
                    l61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(l61Var22, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    ry0 ry0Var322 = ry0Var;
                    ry0Var322.N = viewGroup322;
                    ry0VarArr3[r3] = ry0Var322;
                    ry0Var322.R0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    ry0VarArr3[0].F();
                    T = LaunchActivity.T();
                    if (!bm.S1()) {
                    }
                    ry0VarArr3[0].show();
                    return ry0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User Z13 = starsTransaction2.sent_by == null ? null : pk7.u1(i2).Z1(Long.valueOf(qi3.n(starsTransaction2.sent_by)));
                    TLRPC.User Z14 = starsTransaction2.sent_by == null ? null : pk7.u1(i2).Z1(Long.valueOf(qi3.n(starsTransaction2.received_by)));
                    boolean D = moc.D(Z13);
                    if (D) {
                        r1c.X(j10, p0c.A6, k0cVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        j10.setText(c1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(H0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    ud6 ud6Var5 = new ud6(context2);
                    r1c.X(ud6Var5, i3, k0cVar2);
                    ud6Var5.setTextSize(i4, 16.0f);
                    ud6Var5.setGravity(17);
                    r1c.G(ud6Var5, p0c.Rc, k0cVar2);
                    ud6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = moc.l(Z14);
                        L0 = wi6.Z(2131754624, objArr);
                    } else {
                        L0 = wi6.L0(2131754623);
                    }
                    ry0VarArr2 = ry0VarArr;
                    ud6Var5.setText(TextUtils.concat(bm.W2(L0), " ", bm.H2(bm.T2(wi6.L0(2131749309).replace(' ', (char) 160), new m9b(context2, ry0VarArr2)), true)));
                    linearLayout.addView(ud6Var5, o6f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    ry0VarArr2 = ry0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        r1c.X(textView2, i3, k0cVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, o6f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                vvb vvbVar922 = new vvb(context2, k0cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    long n62 = qi3.n(starsTransactionPeer.peer);
                    if (z) {
                    }
                    M0 = pk7.u1(i5).M0(Long.valueOf(-n62));
                    if (M0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), wi6.L0(2131744441));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(vvbVar2, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var222 = new l61(context3, k0cVar3);
                l61Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(l61Var222, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ry0 ry0Var3222 = ry0Var;
                ry0Var3222.N = viewGroup3222;
                ry0VarArr3[r3] = ry0Var3222;
                ry0Var3222.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                ry0VarArr3[0].F();
                T = LaunchActivity.T();
                if (!bm.S1()) {
                }
                ry0VarArr3[0].show();
                return ry0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                mf0Var2.setImageDrawable(new c6b(mf0Var2, starsTransaction.stargift, 94, 0.44f));
                i12.addView(mf0Var2, o6f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                g1(mf0Var2.getImageReceiver(), starsTransaction.stargift, xw7.p2);
                i12.addView(mf0Var2, o6f.t(xw7.p2, xw7.p2, 17, 0, -8, 0, 10));
            }
        }
        k0cVar2 = k0cVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i12;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = p0c.d5;
        xu2.s(textView3, i3, k0cVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(M0(i2, z4, starsTransaction2));
        TextView j102 = nu9.j(linearLayout, textView3, o6f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        j102.setTextSize(1, 18.0f);
        j102.setTypeface(bm.o());
        j102.setGravity(17);
        r1c.X(j102, !positive ? p0c.dk : p0c.fk, k0cVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        j102.setText(c1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(j102.getText());
        if (!starsTransaction2.refund) {
        }
        j102.setText(spannableStringBuilder42);
        linearLayout.addView(j102, o6f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        ry0VarArr2 = ry0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            r1c.X(textView22, i3, k0cVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, o6f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        vvb vvbVar9222 = new vvb(context2, k0cVar2);
        starGift = starsTransaction2.stargift;
        if (starGift == null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        z5 = z6;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        vvbVar2.e(wi6.Z(2131742157, wi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), wi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), wi6.L0(2131744441));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(vvbVar2, o6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        l61 l61Var2222 = new l61(context3, k0cVar3);
        l61Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(l61Var2222, o6f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        ry0 ry0Var32222 = ry0Var;
        ry0Var32222.N = viewGroup32222;
        ry0VarArr3[r3] = ry0Var32222;
        ry0Var32222.R0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        ry0VarArr3[0].F();
        T = LaunchActivity.T();
        if (!bm.S1()) {
        }
        ry0VarArr3[0].show();
        return ry0VarArr3[0];
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, k0c k0cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = tL_messageActionPaymentRefunded.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPaymentRefunded.total_amount);
        starsTransaction.id = tL_messageActionPaymentRefunded.charge.id;
        starsTransaction.refund = true;
        m1(activity, false, 0L, i, starsTransaction, k0cVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, k0c k0cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = pk7.u1(i).A1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, k0cVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        erc c;
        if (z && (charSequence instanceof Spanned)) {
            for (gp2 gp2Var : (gp2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gp2.class)) {
                Drawable drawable = gp2Var.c;
                if (drawable != null && !(drawable instanceof erc) && (c = erc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(gp2Var.c.getBounds());
                    gp2Var.c = c;
                    gp2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        bi9 bi9Var = this.c;
        if (bi9Var == null || this.V == null || bi9Var.getLayoutParams() == null) {
            return;
        }
        int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
        int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
        bm.z3(this.c, 0, z, 0, z2);
        bi9 bi9Var2 = this.c;
        int i = -z;
        bi9Var2.setPadding(bi9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
        this.V.A(i, -z2);
    }

    public final void G0(ArrayList arrayList, jmc jmcVar) {
        bi9 bi9Var;
        p1("FILL_BEFORE");
        bwa bwaVar = this.V;
        boolean z = bwaVar != null && bwaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        a9b v = a9b.v(this.currentAccount, false);
        wb wbVar = (wb) super.p0(getParentActivity());
        ykc ykcVar = new ykc(-2);
        ykcVar.c = wbVar;
        arrayList.add(ykcVar);
        arrayList.add(ykc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            l61Var.setVisibility(getMessagesController().n4.L2.f ? 0 : 8);
        }
        arrayList.add(ykc.E(null));
        if (getMessagesController().n4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(p0c.dk), eb2.b0(wi6.M0(2131743243, null)), wi6.M0(2131743244, null)));
            arrayList.add(ykc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(ykc.v(wi6.M0(2131744684, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = wab.b;
                ykc M = ykc.M(wab.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(ykc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ykc c = ykc.c(-3, R.drawable.arrow_more, wi6.M0(2131744683, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ykc.E(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(ykc.n(this.W, -2));
            if (z && (bi9Var = this.c) != null) {
                bi9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ykc.m(this.h0));
        }
        p1("FILL_AFTER");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04f9  */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(int i) {
        ykc G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        TLRPC.Chat chat;
        boolean[] zArr2;
        TLRPC.Chat chat2;
        String str2;
        int i3;
        Activity activity;
        boolean z3;
        String str3;
        long currentTime;
        long j;
        int i4;
        final fab fabVar;
        final ry0[] ry0VarArr;
        final int i5;
        ?? r5;
        e T;
        zb zbVar = this.v0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            a9b.v(this.currentAccount, false).r();
            e35.c1(true, yk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            a9b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (pk7.u1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new wh1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(rab.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                a9b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new ji7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.J(wab.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            k0c resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            ry0 j2 = vu8.j(parentActivity, false, 1, resourceProvider);
            ry0[] ry0VarArr2 = new ry0[1];
            LinearLayout k = xu2.k(parentActivity, 1);
            k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
            k.setClipChildren(false);
            k.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            k.addView(frameLayout, o6f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            fab fabVar2 = new fab(zArr3, ry0VarArr2);
            xw7.f(i7).a(fabVar2, xw7.G3);
            long n = qi3.n(starsSubscription.peer);
            mf0 mf0Var = new mf0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(n));
                String r = moc.r(Z1);
                boolean v = moc.v(Z1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                chat = Z1;
            } else {
                i2 = i8;
                zArr = zArr3;
                TLRPC.Chat M0 = pk7.u1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                mf0Var.setRoundRadius(bm.M(21.0f));
                zArr2 = zArr;
                mf0Var.q(gu5.p(vbd.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                mf0Var.setRoundRadius(bm.M(50.0f));
                ad0 ad0Var = new ad0((k0c) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = pk7.u1(i7).M0(Long.valueOf(-n));
                    ad0Var.p(M02);
                    mf0Var.g(M02, ad0Var);
                    frameLayout.addView(mf0Var, o6f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    r1c.x(frameLayout, drawable, p0c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, o6f.e(28, 28, 17));
                        imageView.setTranslationX(bm.M(34.0f));
                        imageView.setTranslationY(bm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, o6f.e(28, 28, 17));
                        imageView2.setTranslationX(bm.M(34.0f));
                        imageView2.setTranslationY(bm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    xu2.s(textView, p0c.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(wi6.M0(2131744452, null));
                    }
                    k.addView(textView, o6f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    r1c.X(textView2, p0c.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(c1(false, wi6.a0(null, null, 2131744464, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(c1(false, wi6.a0(null, null, 2131744464, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    k.addView(textView2, o6f.t(-1, -2, 17, 20, 0, 20, 4));
                    vvb vvbVar = new vvb(parentActivity, resourceProvider);
                    ud6 ud6Var = new ud6(parentActivity, resourceProvider);
                    ud6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                    ud6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = p0c.Rc;
                    r1c.X(ud6Var, i9, resourceProvider);
                    r1c.G(ud6Var, i9, resourceProvider);
                    ud6Var.setTextSize(1, 14.0f);
                    ud6Var.setSingleLine(true);
                    ud6Var.setDisablePaddingsOffsetY(true);
                    pd0 pd0Var = new pd0(24.0f, i7, ud6Var);
                    if (i2 < 0) {
                        TLRPC.User Z12 = pk7.u1(i7).Z1(Long.valueOf(n));
                        z3 = Z12 == null || moc.z(Z12);
                        str4 = moc.r(Z12);
                        pd0Var.e(Z12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = pk7.u1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        pd0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new gab(ry0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    ud6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        vvbVar.m(ud6Var, wi6.M0(i2 < 0 ? 2131744476 : z ? 2131744486 : 2131744491, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        vvbVar.g(wi6.M0(z ? 2131744484 : 2131744489, null), starsSubscription.title, null, null);
                    }
                    vvbVar.g(wi6.M0(2131744457, str3), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), wi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744450;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744451 : 2131744449;
                    }
                    vvbVar.g(wi6.M0(i4, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), wi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    k.addView(vvbVar, o6f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    ud6 ud6Var2 = new ud6(activity2, resourceProvider);
                    int i10 = p0c.t6;
                    r1c.X(ud6Var2, i10, resourceProvider);
                    r1c.G(ud6Var2, i9, resourceProvider);
                    ud6Var2.setTextSize(1, 14.0f);
                    ud6Var2.setText(bm.R2(wi6.M0(2131744407, null), -1, 0, new p9(activity2, (byte) 5), null));
                    ud6Var2.setGravity(17);
                    k.addView(ud6Var2, o6f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        fabVar = fabVar2;
                        ry0VarArr = ry0VarArr2;
                        i5 = i7;
                        ud6 ud6Var3 = new ud6(activity2, resourceProvider);
                        r1c.X(ud6Var3, i10, resourceProvider);
                        r1c.G(ud6Var3, i9, resourceProvider);
                        ud6Var3.setTextSize(1, 14.0f);
                        ud6Var3.setText(wi6.a0(null, null, 2131744466, wi6.u(starsSubscription.until_date, false)));
                        ud6Var3.setSingleLine(false);
                        ud6Var3.setMaxLines(4);
                        ud6Var3.setGravity(17);
                        k.addView(ud6Var3, o6f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            l61 l61Var = new l61(resourceProvider, activity2, true);
                            l61Var.setRoundRadius(24);
                            r5 = 0;
                            l61Var.i(wi6.M0(2131744492, null), false, true);
                            k.addView(l61Var, o6f.o(-1, 48));
                            l61Var.setOnClickListener(new b93(l61Var, starsSubscription, i5, ry0VarArr, resourceProvider, zArr2, activity2));
                            j2.N = k;
                            ry0VarArr[r5] = j2;
                            j2.R0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u9b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    xw7.f(i5).n(fabVar, xw7.G3);
                                }
                            });
                            ry0VarArr[r5].F();
                            T = LaunchActivity.T();
                            if (!bm.S1() && !bm.w1(T)) {
                                ry0VarArr[r5].U(T);
                            }
                            ry0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        ud6 ud6Var4 = new ud6(activity2, resourceProvider);
                        r1c.X(ud6Var4, i10, resourceProvider);
                        r1c.G(ud6Var4, i9, resourceProvider);
                        ud6Var4.setTextSize(1, 14.0f);
                        ud6Var4.setText(wi6.a0(null, null, z2 ? 2131744487 : 2131744462, wi6.u(starsSubscription.until_date, false)));
                        ud6Var4.setSingleLine(false);
                        ud6Var4.setMaxLines(4);
                        ud6Var4.setGravity(17);
                        k.addView(ud6Var4, o6f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        l61 l61Var2 = new l61(resourceProvider, activity2, true);
                        l61Var2.i(wi6.M0(z2 ? 2131744488 : 2131744463, null), false, true);
                        k.addView(l61Var2, o6f.o(-1, 48));
                        fabVar = fabVar2;
                        ry0VarArr = ry0VarArr2;
                        s9b s9bVar = new s9b(l61Var2, i7, starsSubscription, ry0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        l61Var2.setOnClickListener(s9bVar);
                    } else {
                        fabVar = fabVar2;
                        ry0VarArr = ry0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            ud6 ud6Var5 = new ud6(activity2, resourceProvider);
                            r1c.X(ud6Var5, p0c.fk, resourceProvider);
                            r1c.G(ud6Var5, i9, resourceProvider);
                            ud6Var5.setTextSize(1, 14.0f);
                            ud6Var5.setText(wi6.M0(z ? 2131744485 : 2131744490, null));
                            ud6Var5.setSingleLine(false);
                            ud6Var5.setMaxLines(4);
                            ud6Var5.setGravity(17);
                            k.addView(ud6Var5, o6f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            ud6 ud6Var6 = new ud6(activity2, resourceProvider);
                            r1c.X(ud6Var6, p0c.fk, resourceProvider);
                            r1c.G(ud6Var6, i9, resourceProvider);
                            ud6Var6.setTextSize(1, 14.0f);
                            ud6Var6.setText(wi6.M0(2131744479, null));
                            ud6Var6.setSingleLine(false);
                            ud6Var6.setMaxLines(4);
                            ud6Var6.setGravity(17);
                            k.addView(ud6Var6, o6f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                l61 l61Var3 = new l61(resourceProvider, activity2, true);
                                l61Var3.i(wi6.M0(2131744461, null), false, true);
                                k.addView(l61Var3, o6f.o(-1, 48));
                                l61Var3.setOnClickListener(new ve(l61Var3, starsSubscription, i5, ry0VarArr, chat4, str2));
                            }
                        } else {
                            ud6 ud6Var7 = new ud6(activity2, resourceProvider);
                            r1c.X(ud6Var7, i10, resourceProvider);
                            r1c.G(ud6Var7, i9, resourceProvider);
                            ud6Var7.setTextSize(1, 14.0f);
                            ud6Var7.setText(wi6.a0(null, null, 2131744482, wi6.u(starsSubscription.until_date, false)));
                            ud6Var7.setSingleLine(false);
                            ud6Var7.setMaxLines(4);
                            ud6Var7.setGravity(17);
                            k.addView(ud6Var7, o6f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final l61 l61Var4 = new l61(resourceProvider, activity2, false);
                            l61Var4.i(wi6.M0(2131744483, null), false, true);
                            l61Var4.setTextColorKey(p0c.fk);
                            k.addView(l61Var4, o6f.o(-1, 48));
                            l61Var4.setOnClickListener(new View.OnClickListener() { // from class: t9b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final l61 l61Var5 = l61Var4;
                                    if (l61Var5.R) {
                                        return;
                                    }
                                    l61Var5.setLoading(true);
                                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                                    tL_changeStarsSubscription.canceled = Boolean.TRUE;
                                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                                    final TL_stars.StarsSubscription starsSubscription2 = starsSubscription;
                                    tL_changeStarsSubscription.subscription_id = starsSubscription2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = chat4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final ry0[] ry0VarArr3 = ry0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: y9b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            bm.g3(new st7(i11, l61Var5, tLObject, starsSubscription2, z4, z5, ry0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.N = k;
                    ry0VarArr[r5] = j2;
                    j2.R0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u9b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            xw7.f(i5).n(fabVar, xw7.G3);
                        }
                    });
                    ry0VarArr[r5].F();
                    T = LaunchActivity.T();
                    if (!bm.S1()) {
                        ry0VarArr[r5].U(T);
                    }
                    ry0VarArr[r5].show();
                }
                TLRPC.User Z13 = pk7.u1(i7).Z1(Long.valueOf(n));
                ad0Var.q(Z13);
                mf0Var.g(Z13, ad0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(mf0Var, o6f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            r1c.x(frameLayout, drawable3, p0c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            xu2.s(textView3, p0c.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            k.addView(textView3, o6f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            r1c.X(textView22, p0c.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            k.addView(textView22, o6f.t(-1, -2, 17, 20, 0, 20, 4));
            vvb vvbVar2 = new vvb(parentActivity, resourceProvider);
            ud6 ud6Var8 = new ud6(parentActivity, resourceProvider);
            ud6Var8.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
            ud6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = p0c.Rc;
            r1c.X(ud6Var8, i92, resourceProvider);
            r1c.G(ud6Var8, i92, resourceProvider);
            ud6Var8.setTextSize(1, 14.0f);
            ud6Var8.setSingleLine(true);
            ud6Var8.setDisablePaddingsOffsetY(true);
            pd0 pd0Var2 = new pd0(24.0f, i7, ud6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(pd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new gab(ry0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            ud6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            vvbVar2.g(wi6.M0(2131744457, str3), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), wi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744450;
            vvbVar2.g(wi6.M0(i4, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), wi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            k.addView(vvbVar2, o6f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            ud6 ud6Var22 = new ud6(activity22, resourceProvider);
            int i102 = p0c.t6;
            r1c.X(ud6Var22, i102, resourceProvider);
            r1c.G(ud6Var22, i92, resourceProvider);
            ud6Var22.setTextSize(1, 14.0f);
            ud6Var22.setText(bm.R2(wi6.M0(2131744407, null), -1, 0, new p9(activity22, (byte) 5), null));
            ud6Var22.setGravity(17);
            k.addView(ud6Var22, o6f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            j2.N = k;
            ry0VarArr[r5] = j2;
            j2.R0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u9b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    xw7.f(i5).n(fabVar, xw7.G3);
                }
            });
            ry0VarArr[r5].F();
            T = LaunchActivity.T();
            if (!bm.S1()) {
            }
            ry0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        if (pk7.u1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new vab(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void P0(Context context) {
        new vab(context, this.resourceProvider).show();
    }

    public final void Q0() {
        a9b.v(this.currentAccount, false).r();
        e35.c1(true, yk0.a(this.currentAccount).b());
    }

    public final void R0(ykc ykcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                j41.b0(this).I(R.raw.stars_topup, wi6.M0(2131744640, null), bm.W2(wi6.G((int) ykcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                a9b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                j41.b0(this).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
            }
        }
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        bwa bwaVar = new bwa(context);
        this.V = bwaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        bwaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            tr5 tr5Var = this.parentLayout;
            this.c0 = (tr5Var == null || !((ActionBarLayout) tr5Var).T0) ? bm.m : 0;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new wh8((Object) this, (byte) 21));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        bwa bwaVar2 = this.V;
        bwaVar2.getClass();
        byte b2 = 9;
        this.W = new g19(b2, context, bwaVar2);
        this.U = new ebb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new g19((byte) 10, context, this);
        super.createView(context);
        r75 r75Var = this.s;
        getBaseSimpleGlass().j(r75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new aab(r75Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        bwa bwaVar3 = this.V;
        bwaVar3.addView(this.X, bwaVar3.indexOfChild(view), o6f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        e9b e9bVar = new e9b(this, b);
        a73 a73Var = a73.h;
        mn0 mn0Var = new mn0(0, e9bVar, a73Var, 380L, false);
        this.Y = mn0Var;
        this.Z = new mn0(1, new e9b(this, c3 == true ? 1 : 0), a73Var, 380L, false);
        this.a0 = new mn0(2, new e9b(this, (byte) 2), a73Var, 380L, false);
        mn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.L(), false);
        this.Z.a(this.V.f0, false);
        this.c.l(new kab(this, b));
        s1();
        qm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(v7e.m(this.resourceProvider));
        c4.r(bm.M(9.66f));
        c4.s(bm.M(18.0f));
        view.setBackground(c4);
        tr5 tr5Var2 = this.parentLayout;
        if (tr5Var2 != null && ((ActionBarLayout) tr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ox4 ox4Var = new ox4(context, 1, 2);
        this.T = ox4Var;
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, o6f.d(xw7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(wi6.M0(2131743692, null), bm.H2(bm.R2(wi6.M0(2131743689, null), -1, 0, new gh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new fe9(this, (byte) 12));
        on4 on4Var = new on4(getParentActivity());
        this.i0 = on4Var;
        this.s.addView(on4Var, o6f.c(-1.0f, -1));
        a9b v = a9b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        r1c.U(this.l0, p0c.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        nu5 nu5Var = new nu5(42.0f, this.currentAccount, this.l0);
        cd9 cd9Var = new cd9(R.raw.star_reaction, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = nu5Var.b;
        imageReceiver.e0(cd9Var);
        imageReceiver.L(2);
        nu5Var.f = false;
        nu5Var.h = -bm.M(3.0f);
        this.k0.setSpan(nu5Var, 0, 1, 33);
        this.j0.addView(this.l0, o6f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(wi6.M0(2131742164, null));
        r1c.X(this.m0, p0c.t6, this.resourceProvider);
        this.j0.addView(this.m0, o6f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        bm6 bm6Var = new bm6((byte) 26, getParentActivity(), this);
        this.o0 = bm6Var;
        frameLayout2.addView(bm6Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: l9b
            public final /* synthetic */ fbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                fbb fbbVar = this.b;
                switch (b3) {
                    case 0:
                        fbbVar.O0(context2);
                        break;
                    default:
                        fbbVar.P0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, o6f.e(-1, 48, xw7.D1));
        d1c d1cVar = new d1c((byte) 18, getParentActivity(), this);
        this.q0 = d1cVar;
        frameLayout2.addView(d1cVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new gp2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131744446, null));
        this.r0.i(spannableStringBuilder, false, true);
        l61 l61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        l61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: l9b
            public final /* synthetic */ fbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                fbb fbbVar = this.b;
                switch (b3) {
                    case 0:
                        fbbVar.O0(context2);
                        break;
                    default:
                        fbbVar.P0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, o6f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new gp2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131744503, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: q9b
            public final /* synthetic */ fbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                fbb fbbVar = this.b;
                switch (b3) {
                    case 0:
                        fbbVar.presentFragment(new fu0(0, fbbVar.getUserConfig().e()));
                        break;
                    default:
                        fbbVar.Q0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, o6f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, o6f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var5 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var5;
        l61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new gp2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) wi6.M0(2131743690, null));
        this.s0.i(spannableStringBuilder3, false, true);
        l61 l61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        l61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: q9b
            public final /* synthetic */ fbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                fbb fbbVar = this.b;
                switch (b3) {
                    case 0:
                        fbbVar.presentFragment(new fu0(0, fbbVar.getUserConfig().e()));
                        break;
                    default:
                        fbbVar.Q0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, o6f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        pu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(getUserConfig().e(), false);
        r1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.B3;
        int i4 = xw7.G3;
        int i5 = xw7.F3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
            return;
        }
        if (i == i5) {
            a9b v = a9b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == xw7.E3) {
            q1();
        } else if (i == xw7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override // s75
    public final void h0() {
        bwa bwaVar;
        p1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (bwaVar = this.V) != null && this.b0 != -1) {
            bwaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override // s75
    public final void i0() {
        this.s.addView(this.V, o6f.c(-1.0f, -1));
        this.V.v(this.c, new e9b(this, (byte) 3));
        bwa bwaVar = this.V;
        ebb ebbVar = this.U;
        bwaVar.y(ebbVar, ebbVar.b, new ila((byte) 17));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(o6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        bwa bwaVar = this.V;
        return bwaVar == null || motionEvent == null || bwaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // s75
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new ys8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // s75
    public final cc6 l0(Context context) {
        bwa bwaVar = this.V;
        bwaVar.getClass();
        return new wh2((Object) bwaVar, (byte) 5);
    }

    @Override // s75
    public final v6b m0() {
        return new lab(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.B3);
        xw7.f(this.currentAccount).b(this, xw7.E3);
        xw7.f(this.currentAccount).b(this, xw7.F3);
        xw7.f(this.currentAccount).b(this, xw7.G3);
        xw7.f(this.currentAccount).b(this, xw7.I3);
        a9b.v(this.currentAccount, false).Q(true);
        a9b.v(this.currentAccount, false).P();
        a9b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        bi9 bi9Var = this.c;
        if (bi9Var != null) {
            bi9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.B3);
        xw7.f(this.currentAccount).n(this, xw7.E3);
        xw7.f(this.currentAccount).n(this, xw7.F3);
        xw7.f(this.currentAccount).n(this, xw7.G3);
        xw7.f(this.currentAccount).n(this, xw7.I3);
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        F0();
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ox4 ox4Var = this.T;
        if (ox4Var != null) {
            ox4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ox4 ox4Var = this.T;
        if (ox4Var != null) {
            ox4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // s75
    public final View p0(Context context) {
        throw null;
    }

    public final void p1(String str) {
        if (this.V != null) {
            StringBuilder p = vu8.p("Stars event=", str, " row=");
            p.append(this.b0);
            p.append(" hasTransactions=");
            p.append(this.t0);
            p.append(" savedPosition=");
            p.append(this.Q);
            p.append(" savedOffset=");
            p.append(this.R);
            p.append(" savedPinned=");
            p.append(this.f0);
            p.append(" boundaryAttached=");
            g19 g19Var = this.W;
            p.append((g19Var == null || g19Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            g19 g19Var2 = this.W;
            p.append(g19Var2 == null ? 0 : g19Var2.getTop());
            p.append(" boundaryHeight=");
            g19 g19Var3 = this.W;
            p.append(g19Var3 != null ? g19Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            bwa bwaVar = this.V;
            if (bwaVar.a) {
                bwaVar.b = Math.max(bwaVar.b, 30);
                bwaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void q1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        a9b v = a9b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(wi6.M0(v.m().amount > 0 ? 2131744631 : 2131744632, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override // s75
    public final float r0() {
        bi9 bi9Var = this.c;
        if (bi9Var == null) {
            return 0.0f;
        }
        return bi9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        this.u0 = z;
        bm6 bm6Var = this.o0;
        if (z2) {
            bm6Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: x9b
                public final /* synthetic */ fbb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    fbb fbbVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                fbbVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                fbbVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: x9b
                public final /* synthetic */ fbb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    fbb fbbVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                fbbVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                fbbVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        bm6Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // s75
    public final View s0() {
        return this.V;
    }

    public final void s1() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        t1();
    }

    @Override // s75
    public final void t0(boolean z) {
        mn0 mn0Var = this.a0;
        if (mn0Var == null || mn0Var.f == z) {
            return;
        }
        mn0Var.a(z, true);
    }

    public final void t1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        mn0 mn0Var = this.Y;
        float f = mn0Var == null ? 0.0f : mn0Var.e;
        mn0 mn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (mn0Var2 != null ? mn0Var2.e : 0.0f)) * bm.M(44.0f)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // s75
    public final void v0() {
        p1("SAVE_BEFORE");
        super.v0();
        bwa bwaVar = this.V;
        this.f0 = bwaVar != null && bwaVar.f0;
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.Q >= 0) {
            this.R -= bi9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
