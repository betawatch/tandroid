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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h2b extends e35 implements kp7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ku4 T;
    public g2b U;
    public rna V;
    public fi9 W;
    public View X;
    public fn0 Y;
    public fn0 Z;
    public fn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fi9 h0;
    public xk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public c61 n0;
    public a46 o0;
    public c61 p0;
    public qrb q0;
    public c61 r0;
    public c61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final mma g0 = new mma((Object) this, (byte) 13);

    public h2b() {
        this.N = true;
    }

    public static void C0(hmb hmbVar, int i, TL_stars.StarGift starGift, wqb wqbVar) {
        TextView textView = (TextView) ((emb) hmbVar.g(nd6.M0(2131750229, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xc6 xc6Var = new xc6(textView, hm.L(90.0f), 0, wqbVar);
        xc6Var.a(brb.p1(0.21f, textView.getPaint().getColor()), brb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? nd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : nd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(nd6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? nd6.H(',', "Gift2Availability2ValueNone", i3) : nd6.K("Gift2Availability4Value", i2, ',', nd6.E(i3, ',')));
                return;
            }
        }
        final e0b v = e0b.v(i, false);
        final long j = starGift.id;
        final kk9 kk9Var = new kk9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final kp7[] kp7VarArr = new kp7[1];
        kp7VarArr[0] = new kp7() { // from class: qza
            @Override // kp7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                e0b e0bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = op7.G3) || (G = (e0bVar = e0b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                op7.f(e0bVar.a).n(kp7VarArr[0], i6);
                kk9Var.a(G);
            }
        };
        int i4 = v.a;
        op7 f = op7.f(i4);
        kp7 kp7Var = kp7VarArr[0];
        int i5 = op7.G3;
        f.a(kp7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            op7.f(i4).n(kp7VarArr[0], i5);
            kk9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new m1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount) {
        return H0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(nd6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(nd6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(nd6.E(Math.abs(j3), c)));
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

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(nd6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + hm.o0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(nd6.E(Math.abs(j2), c)));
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

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) nd6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(nd6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131744709, null));
        return spannableStringBuilder;
    }

    public static String K0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(nd6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return nd6.M0(2131744557, null);
        }
        if (starsTransaction.posts_search) {
            return nd6.M0(2131744561, null);
        }
        if (starsTransaction.premium_gift) {
            return nd6.M0(2131744560, null);
        }
        if (starsTransaction.phonegroup_message) {
            return nd6.M0(starsTransaction.reaction ? 2131744569 : 2131744570, null);
        }
        if (starsTransaction.paid_message) {
            return nd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return nd6.M0(2131744584, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return nd6.M0(2131744829, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return nd6.a0(null, null, 2131744786, cc.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return nd6.M0(2131749844, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return nd6.M0(z3 ? 2131749843 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749840 : 2131749841 : 2131749842, null);
            }
            return nd6.M0(z3 ? 2131749846 : starsAmount.amount > 0 ? 2131749845 : starsTransaction.stargift_upgrade ? 2131749837 : 2131749838, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return nd6.M0(2131744788, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return nd6.M0(2131744718, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return nd6.M0(nec.D(ye7.t1(i).Y1(Long.valueOf(fh3.n(starsTransaction.sent_by)))) ? 2131744726 : 2131744727, null);
            }
            return nd6.M0(2131744727, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = fh3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = aec.t0;
            if (n >= 0) {
                return nec.r(ye7.t1(i5).Y1(Long.valueOf(n)));
            }
            TLRPC.Chat N0 = ye7.t1(i5).N0(Long.valueOf(-n));
            return N0 == null ? "" : N0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? nd6.M0(2131744586, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? nd6.M0(2131744587, null) : nd6.M0(2131744548, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744576;
                return nd6.M0(i2, null);
            }
        }
        i2 = 2131744546;
        return nd6.M0(i2, null);
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f) {
        return S0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        do2 do2Var = new do2(R.drawable.diamond, 0);
        do2Var.d = false;
        do2Var.r = 0.0f;
        do2Var.s = f2;
        do2Var.H = f3;
        do2Var.I = f;
        do2Var.J = f;
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "💎", "💎️");
        hm.I2(spannableStringBuilder, "💎", "💎 ");
        hm.I2(spannableStringBuilder, spannableString, "💎");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, do2[] do2VarArr) {
        return Y0(false, charSequence, f, do2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, do2[] do2VarArr) {
        return Y0(z, charSequence, f, do2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, do2[] do2VarArr, float f2, float f3) {
        do2 do2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (do2VarArr == null || (do2Var = do2VarArr[0]) == null) {
            do2Var = new do2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (do2VarArr != null) {
                do2VarArr[0] = do2Var;
            }
        }
        do2Var.r = 0.0f;
        do2Var.s = f2;
        do2Var.H = f3;
        if (z) {
            do2Var.d = false;
            float f4 = f * 0.2f;
            do2Var.I = f4;
            do2Var.J = f4;
        } else {
            do2Var.I = f;
            do2Var.J = f;
        }
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "⭐", "⭐️");
        hm.I2(spannableStringBuilder, "⭐", "⭐ ");
        hm.I2(spannableStringBuilder, spannableString, "⭐");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, do2[] do2VarArr) {
        do2 do2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (do2VarArr == null || (do2Var = do2VarArr[0]) == null) {
            do2Var = new do2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            do2Var.I = f;
            do2Var.J = f;
        }
        if (z) {
            do2Var.d = false;
        }
        if (do2VarArr != null) {
            do2VarArr[0] = do2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "⭐", "⭐️");
        hm.I2(spannableStringBuilder, "⭐", "⭐ ");
        hm.I2(spannableStringBuilder, spannableString, "⭐");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, do2[] do2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, do2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, do2[] do2VarArr) {
        int i;
        String str;
        do2 do2Var;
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
        if (do2VarArr != null) {
            do2Var = do2VarArr[0];
            if (do2Var == null) {
                if (do2VarArr.length > 0) {
                    do2Var = new do2(i, 0);
                    do2VarArr[0] = do2Var;
                }
            }
            do2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            do2Var.I = f;
            do2Var.J = f;
            spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
            hm.I2(spannableStringBuilder, "⭐", "⭐️");
            hm.I2(spannableStringBuilder, "⭐", "⭐ ");
            hm.I2(spannableStringBuilder, spannableString, "⭐");
            hm.I2(spannableStringBuilder, "XTR", "XTR ");
            hm.I2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        do2Var = new do2(i, 0);
        do2Var.d = false;
        if (z) {
        }
        do2Var.I = f;
        do2Var.J = f;
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "⭐", "⭐️");
        hm.I2(spannableStringBuilder, "⭐", "⭐ ");
        hm.I2(spannableStringBuilder, spannableString, "⭐");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static a1b c1(df0 df0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final nl3 nl3Var = new nl3(z, i, str, imageReceiver, new boolean[1]);
        nl3Var.run();
        final byte b2 = 0;
        return new a1b(op7.f(i).h(df0Var, z ? op7.Y2 : op7.X2, new rfc() { // from class: z0b
            @Override // rfc
            public final void a(Object obj) {
                byte b3 = b2;
                nl3 nl3Var2 = nl3Var;
                switch (b3) {
                    case 0:
                        nl3Var2.run();
                        break;
                    default:
                        nl3Var2.run();
                        break;
                }
            }
        }), op7.f(i).h(df0Var, op7.y0, new rfc() { // from class: z0b
            @Override // rfc
            public final void a(Object obj) {
                byte b3 = b;
                nl3 nl3Var2 = nl3Var;
                switch (b3) {
                    case 0:
                        nl3Var2.run();
                        break;
                    default:
                        nl3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void d1(df0 df0Var, ImageReceiver imageReceiver, long j) {
        c1(df0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize w = ad4.w(document.thumbs, i, false, null, false);
        imageReceiver.Z(ep5.b(document), te4.m(i, i, "_"), ep5.c(w, document), te4.m(i, i, "_"), sq3.d(document.thumbs, brb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static a1b g1(df0 df0Var, ImageReceiver imageReceiver, int i) {
        return c1(df0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(df0 df0Var, ImageReceiver imageReceiver, long j) {
        c1(df0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, wqb wqbVar) {
        int i2;
        if (context == null) {
            return;
        }
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(0, hm.L(20.0f), 0, hm.L(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, dve.t(-1, op7.f2, 7, 0, 0, 0, 10));
        o1b o1bVar = new o1b(context, 70, 0);
        frameLayout.addView(o1bVar, dve.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o1bVar);
        frameLayout.addView(ku4Var, dve.d(op7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        TextView textView = new TextView(context);
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        my0[] my0VarArr = new my0[1];
        textView.setText(nd6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = um8.m(j2, textView, dve.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(brb.b0(hm.L(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(hm.L(4.0f), 0, hm.L(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(hm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(nd6.H(' ', "BoostingBoostsCount", i3)));
        do2 do2Var = new do2(R.drawable.mini_boost_badge, 2);
        float L = hm.L(0.66f);
        do2Var.r = 0.0f;
        do2Var.s = L;
        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, dve.t(-2, 20, 17, 20, 4, 20, 4));
        hmb hmbVar = new hmb(context, wqbVar);
        hmbVar.o(nd6.M0(2131753588, null), i, j, new m0b(my0VarArr, j, (byte) 6));
        hmbVar.g(nd6.M0(2131753587, null), nd6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = nd6.M0(2131753576, null);
            String M02 = nd6.M0(2131753575, null);
            i2 = 1;
            as6 as6Var = new as6((Object) my0VarArr, j, (Object) boost, (byte) 28);
            my0VarArr = my0VarArr;
            hmbVar.j(M0, M02, as6Var);
        } else {
            i2 = 1;
        }
        String M03 = nd6.M0(2131753623, null);
        String format = nd6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = nd6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        hmbVar.g(M03, nd6.a0(null, null, 2131742382, objArr), null, null);
        String M04 = nd6.M0(2131753568, null);
        String format3 = nd6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = nd6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        hmbVar.g(M04, nd6.a0(null, null, 2131742382, objArr2), null, null);
        j2.addView(hmbVar, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        n86 n86Var = new n86(context, wqbVar);
        asb.X(n86Var, brb.z6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setTextSize(i2, 14.0f);
        n86Var.setText(hm.N2(nd6.M0(2131744551, null), -1, 0, new xg1(context, b), null));
        n86Var.setGravity(17);
        j2.addView(n86Var, dve.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131747526, null), false, true);
        c61Var.setOnClickListener(new g5(my0VarArr, (byte) 5));
        j2.addView(c61Var, dve.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = j2;
        my0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!hm.O1() && !hm.s1(S)) {
            my0VarArr[0].Y(S);
        }
        ku4Var.setPaused(false);
        my0VarArr[0].show();
        my0VarArr[0].n(new mma((Object) ku4Var, (byte) 14));
    }

    public static z6a j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, kfc kfcVar, wqb wqbVar) {
        pk pkVar = pk.a;
        z6a z6aVar = new z6a(context, wqbVar, i, tL_starGiftUnique == null ? ok.h(ye7.t1(i).m4.o.f(), pkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(pk.b) : tL_starGiftUnique.getResellAmount(pkVar), new xt9(kfcVar, r8, (byte) 13));
        z6a[] z6aVarArr = {z6aVar};
        z6aVar.show();
        return z6aVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final kfc kfcVar, wqb wqbVar) {
        my0[] my0VarArr;
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        c61 c61Var = null;
        textView.setText(nd6.M0(2131747427, null));
        textView.setTextSize(1, 20.0f);
        int i = brb.G6;
        asb.X(textView, i, wqbVar);
        linearLayout.addView(textView, dve.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        qw7 qw7Var = new qw7(context, wqbVar);
        qw7Var.setForceForceUseCenter(true);
        qw7Var.setText(nd6.M0(2131747428, null));
        qw7Var.setLeftPadding(hm.L(36.0f));
        asb.X(editTextBoldCursor, i, wqbVar);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int L = hm.L(16.0f);
        editTextBoldCursor.setPadding(hm.L(6.0f), L, L, L);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        asb.C(editTextBoldCursor, brb.lg, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        editTextBoldCursor.setGravity(nd6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new ru0(qw7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, dve.p(-1, -2, 1.0f, op7.D1));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(linearLayout2, dve.e(-1, -2, 48));
        linearLayout.addView(qw7Var, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        asb.X(textView2, brb.A6, null);
        qw7Var.addView(textView2, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        n86 n86Var = new n86(context, null);
        n86Var.setText(hm.D2(hm.N2(nd6.M0(2131747430, null), -1, 0, new xg1(context, (byte) 18), null), true));
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.z6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        linearLayout.addView(n86Var, dve.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final c61 i2 = yqb.i(24, wqbVar, context, true);
        i2.i(nd6.M0(j > 0 ? 2131747426 : 2131747432, null), false, true);
        linearLayout.addView(i2, dve.o(-1, 48));
        if (j > 0 && z) {
            c61 i3 = yqb.i(24, wqbVar, context, false);
            i3.i(nd6.M0(2131747431, null), false, false);
            linearLayout.addView(i3, dve.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            c61Var = i3;
        }
        h.O = linearLayout;
        final my0[] my0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new n1b(editTextBoldCursor, qw7Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: s0b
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
                kfcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new v0b(editTextBoldCursor2, my0VarArr2, (byte) 1));
                return true;
            }
        });
        t0b t0bVar = new t0b(zArr, kfcVar, editTextBoldCursor, i2, my0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(t0bVar);
        if (c61Var != null) {
            c61 c61Var2 = c61Var;
            t0b t0bVar2 = new t0b(zArr, kfcVar, c61Var2, editTextBoldCursor2, my0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            my0VarArr = my0VarArr2;
            c61Var2.setOnClickListener(t0bVar2);
        } else {
            my0VarArr = my0VarArr2;
        }
        my0VarArr[0].J();
        my0VarArr[0].setOnDismissListener(new jf4(editTextBoldCursor2, (byte) 3));
        my0VarArr[0].show();
        e Q = LaunchActivity.Q();
        hm.d3(new v0b(my0VarArr, editTextBoldCursor2), Q instanceof zv1 ? ((zv1) Q).fa() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f4a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0fac  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fe2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x1027  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x107c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x10b4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10d8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x10bf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1088  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x106a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0db2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0dc0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0dd1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0f24 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f3a  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static my0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final wqb wqbVar) {
        my0 my0Var;
        my0[] my0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        wqb wqbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        ep5 ep5Var;
        ep5 c;
        int i3;
        my0[] my0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        wqb wqbVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        my0[] my0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        hmb hmbVar;
        hmb hmbVar2;
        hmb hmbVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        TLRPC.Chat N0;
        int i6;
        ep5 c2;
        hmb hmbVar4;
        my0[] my0VarArr4;
        final int i7;
        final my0[] my0VarArr5;
        int i8;
        long j4;
        hmb hmbVar5;
        final my0[] my0VarArr6;
        int i9;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction4;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z9 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i10 = starsTransaction.flags;
        boolean z10 = (i10 & TLObject.FLAG_13) != 0;
        boolean z11 = ((131072 & i10) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z12 = (z11 || (i10 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        my0 my0Var2 = new my0(wqbVar, context, false, false);
        my0Var2.J();
        my0[] my0VarArr7 = new my0[1];
        final LinearLayout j6 = mk9.j(context, 1);
        j6.setPadding(0, hm.L((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, hm.L(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                um umVar = new um(hm.L(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                my0VarArr = my0VarArr7;
                my0Var = my0Var2;
                f1b f1bVar = new f1b(context, matrix, radialGradient, paint, umVar);
                umVar.l(f1bVar);
                umVar.i(stargiftattributepattern.document, false);
                f1bVar.setOrientation(1);
                df0 df0Var = new df0(context);
                f1(df0Var.getImageReceiver(), starsTransaction.stargift, op7.p2);
                f1bVar.addView(df0Var, dve.t(op7.p2, op7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    s1f.a(df0Var);
                    df0Var.setOnClickListener(new af((Object) context, i, (Object) tL_starGiftUnique, (byte) 17));
                }
                TextView b = k3f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                f1bVar.addView(b, dve.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = k3f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(nd6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                f1bVar.addView(b2, dve.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = k3f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, nd6.L0(2131744655));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, nd6.L0(2131744735));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, nd6.L0(2131744678));
                }
                b3.setText(spannableStringBuilder);
                f1bVar.addView(b3, dve.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(f1bVar, dve.o(-1, -2));
                wqbVar2 = wqbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z9;
                z4 = z12;
                my0VarArr2 = my0VarArr;
                hmb hmbVar6 = new hmb(context2, wqbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    wqbVar3 = wqbVar2;
                    viewGroup = linearLayout;
                    final my0[] my0VarArr8 = my0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        my0VarArr3 = my0VarArr8;
                        hmb hmbVar7 = hmbVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                hmbVar7.e(nd6.L0(2131754192), nd6.L0(2131744556));
                                hmbVar3 = hmbVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                hmbVar7.e(nd6.L0(2131746914), nd6.L0(2131744556));
                                hmbVar3 = hmbVar7;
                            } else {
                                hmbVar3 = hmbVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    hmbVar7.e(nd6.L0(2131744586), nd6.L0(2131744556));
                                    hmbVar3 = hmbVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            n86 n86Var = new n86(context3, wqbVar3);
                            n86Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
                            n86Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = brb.Xc;
                            asb.X(n86Var, i11, wqbVar3);
                            asb.G(n86Var, i11, wqbVar3);
                            n86Var.setTextSize(1, 14.0f);
                            n86Var.setSingleLine(true);
                            n86Var.setDisablePaddingsOffsetY(true);
                            gd0 gd0Var = new gd0(24.0f, i5, n86Var);
                            String L02 = nd6.L0(z3 ? 2131744553 : 2131744550);
                            go2 a = c2b.a(24, "fragment");
                            int L = hm.L(16.0f);
                            int L2 = hm.L(16.0f);
                            a.e = L;
                            a.f = L2;
                            gd0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(gd0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new h1b(my0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            n86Var.setText(spannableStringBuilder2);
                            hmbVar7.m(n86Var, nd6.L0(2131744558));
                            hmbVar3 = hmbVar7;
                        } else {
                            z7 = z3;
                            hmbVar7.e(nd6.L0(2131750449), nd6.L0(2131744556));
                            hmbVar3 = hmbVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), nd6.L0(2131744585));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(hmbVar3, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        c61 c61Var = new c61(context4, wqbVar3);
                        c61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(c61Var, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        my0 my0Var3 = my0Var;
                        my0Var3.O = viewGroup3;
                        my0VarArr3[r3] = my0Var3;
                        my0Var3.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        my0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!hm.O1()) {
                        }
                        my0VarArr3[0].show();
                        return my0VarArr3[0];
                    }
                    final long n = fh3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        hmbVar6.o(nd6.L0(positive ? 2131750120 : 2131749850), i, n, new m0b(my0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            hmbVar6.e(b1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(nd6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), nd6.L0(2131744575));
                        }
                        charSequence = " ";
                        my0VarArr3 = my0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b4 = 2;
                            if (z4) {
                                wqbVar3 = wqbVar;
                                hmb hmbVar8 = hmbVar6;
                                charSequence = " ";
                                hmbVar8.j(nd6.L0(2131744855), nd6.L0(2131744854), new nd2(i, context, j, n, my0VarArr8, wqbVar3, (byte) 7));
                                hmbVar8.o(nd6.L0(2131744856), i, n, new m0b(my0VarArr8, n, (byte) 4));
                                context3 = context;
                                my0VarArr3 = my0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                hmbVar2 = hmbVar8;
                            } else {
                                wqbVar3 = wqbVar;
                                charSequence = " ";
                                if (z2) {
                                    hmbVar6.o(nd6.L0(2131744833), i, n, new l0b(my0VarArr8, starsTransaction, n, (byte) 1));
                                    hmbVar6.o(nd6.L0(2131744832), i, aec.h(i).e(), new Runnable() { // from class: k0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            int i12 = i;
                                            my0[] my0VarArr9 = my0VarArr8;
                                            switch (b5) {
                                                case 0:
                                                    my0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", aec.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    my0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", aec.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    my0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", aec.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    hmbVar6.j(nd6.L0(2131744831), nd6.L0(2131744830), new l0b(my0VarArr8, starsTransaction, n, (byte) 2));
                                    hmbVar6.e(J0(starsTransaction3.amount), nd6.L0(2131744834));
                                    i5 = i;
                                    my0VarArr3 = my0VarArr8;
                                    hmbVar2 = hmbVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        hmb hmbVar9 = hmbVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b5 = 1;
                                            hmbVar9.o(nd6.L0(2131749850), i, n, new Runnable() { // from class: o0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b6 = b5;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    my0[] my0VarArr9 = my0VarArr8;
                                                    switch (b6) {
                                                        case 0:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            hmbVar9.e(nd6.I(starsTransaction3.premium_gift_months, "Months"), nd6.L0(2131744559));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b6 = 2;
                                            my0VarArr3 = my0VarArr8;
                                            context3 = context;
                                            hmbVar9.o(nd6.L0(2131744558), i, n, new Runnable() { // from class: o0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    my0[] my0VarArr9 = my0VarArr8;
                                                    switch (b62) {
                                                        case 0:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            my0VarArr9[0].dismiss();
                                                            if (!nec.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(zv1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                m11.u(context5, nd6.M0(2131744549, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            hmbVar2 = hmbVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        my0VarArr3 = my0VarArr8;
                                        hmbVar2 = hmbVar9;
                                    } else {
                                        final byte b7 = 0;
                                        hmbVar6.o(nd6.L0(2131744787), i, n, new Runnable() { // from class: o0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b7;
                                                Context context5 = context;
                                                long j7 = n;
                                                my0[] my0VarArr9 = my0VarArr8;
                                                switch (b62) {
                                                    case 0:
                                                        my0VarArr9[0].dismiss();
                                                        if (!nec.C(j7)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(zv1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            m11.u(context5, nd6.M0(2131744549, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        my0VarArr9[0].dismiss();
                                                        if (!nec.C(j7)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(zv1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            m11.u(context5, nd6.M0(2131744549, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        my0VarArr9[0].dismiss();
                                                        if (!nec.C(j7)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(zv1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            m11.u(context5, nd6.M0(2131744549, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        hmbVar = hmbVar6;
                                        my0VarArr3 = my0VarArr8;
                                        i5 = i;
                                        hmbVar2 = hmbVar;
                                    }
                                }
                            }
                            z7 = z3;
                            hmbVar3 = hmbVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = fh3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                N0 = ye7.t1(i5).N0(Long.valueOf(-n2));
                                if (N0 != null) {
                                }
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), nd6.L0(2131744585));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(hmbVar3, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            c61 c61Var2 = new c61(context4, wqbVar3);
                            c61Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(c61Var2, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            my0 my0Var32 = my0Var;
                            my0Var32.O = viewGroup32;
                            my0VarArr3[r3] = my0Var32;
                            my0Var32.T0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            my0VarArr3[0].J();
                            S = LaunchActivity.S();
                            if (!hm.O1()) {
                            }
                            my0VarArr3[0].show();
                            return my0VarArr3[0];
                        }
                        long n3 = fh3.n(starsTransaction5.starref_peer);
                        hmbVar6.j(nd6.L0(2131744855), nd6.L0(2131744854), new m0b(my0VarArr8, j, (byte) 1));
                        hmbVar6.o(nd6.L0(2131744858), i, n3, new m0b(my0VarArr8, n3, (byte) 2));
                        hmbVar6.o(nd6.L0(2131744853), i, n, new m0b(my0VarArr8, n, (byte) 3));
                        hmbVar6.e(cc.J0(starsTransaction5.starref_commission_permille), nd6.L0(2131744857));
                        charSequence = " ";
                        my0VarArr3 = my0VarArr8;
                        wqbVar3 = wqbVar;
                    }
                    hmbVar = hmbVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    hmbVar2 = hmbVar;
                    z7 = z3;
                    hmbVar3 = hmbVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), nd6.L0(2131744585));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(hmbVar3, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    c61 c61Var22 = new c61(context4, wqbVar3);
                    c61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(c61Var22, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    my0 my0Var322 = my0Var;
                    my0Var322.O = viewGroup322;
                    my0VarArr3[r3] = my0Var322;
                    my0Var322.T0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    my0VarArr3[0].J();
                    S = LaunchActivity.S();
                    if (!hm.O1()) {
                    }
                    my0VarArr3[0].show();
                    return my0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        y51 y51Var = (y51) ((emb) hmbVar6.e(nd6.L0(2131744845), nd6.L0(2131744852)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        e0b.t(i).J(tL_inputSavedStarGiftUser, new fq2((Object) y51Var, i, (Object) context5, (Object) wqbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = fh3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        hmbVar6.o(nd6.L0(2131744835), i, n4, new m0b(my0VarArr2, n4, (byte) 5));
                        my0VarArr3 = my0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        wqbVar3 = wqbVar;
                        hmbVar2 = hmbVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        hmbVar3 = hmbVar2;
                    } else {
                        my0VarArr3 = my0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        wqbVar3 = wqbVar;
                        hmbVar3 = hmbVar6;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        context3 = context;
                    }
                } else {
                    final Context context6 = context2;
                    TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str = starGift.slug;
                        if (TextUtils.isEmpty(str)) {
                            i8 = 2131750120;
                        } else {
                            String L03 = nd6.L0(2131750119);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750120;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            hmbVar6.j(L03, sb.toString(), new p59((Object) context6, i, (Object) str, (byte) 15));
                        }
                        final long e = aec.h(i).e();
                        long n5 = fh3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    hmbVar6.e(nd6.L0(starsTransaction6.refund ? 2131744847 : 2131744849), nd6.L0(2131744852));
                                } else {
                                    hmbVar6.e(nd6.L0(starsTransaction6.refund ? 2131744849 : 2131744847), nd6.L0(2131744852));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                hmbVar6.e(nd6.L0(2131744848), nd6.L0(2131744852));
                                j4 = e;
                                n5 = j4;
                            } else {
                                hmbVar6.e(nd6.L0(2131744846), nd6.L0(2131744852));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            hmbVar6.e(nd6.L0(starsTransaction6.refund ? 2131744847 : 2131744851), nd6.L0(2131744852));
                            j4 = n5;
                            n5 = e;
                        } else {
                            hmbVar6.e(nd6.L0(starsTransaction6.refund ? 2131744850 : 2131744847), nd6.L0(2131744852));
                            j4 = e;
                        }
                        int i12 = (n5 > e ? 1 : (n5 == e ? 0 : -1));
                        if (i12 != 0) {
                            my0VarArr6 = my0VarArr2;
                            final byte b8 = 0;
                            wqbVar3 = wqbVar;
                            hmbVar5 = hmbVar6;
                            viewGroup = linearLayout;
                            i9 = i12;
                            final long j7 = n5;
                            j5 = e;
                            hmbVar5.o(nd6.L0(i8), i, j7, new Runnable() { // from class: r0b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b9 = b8;
                                    long j8 = e;
                                    long j9 = j7;
                                    my0[] my0VarArr9 = my0VarArr6;
                                    switch (b9) {
                                        case 0:
                                            my0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = ow6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            my0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = ow6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k2.putBoolean("my_profile", true);
                                                }
                                                k2.putBoolean("open_gifts", true);
                                                S3.presentFragment(new ProfileActivity(k2, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            wqbVar3 = wqbVar;
                            hmbVar5 = hmbVar6;
                            viewGroup = linearLayout;
                            my0VarArr6 = my0VarArr2;
                            i9 = i12;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b9 = 1;
                            final long j9 = j4;
                            final my0[] my0VarArr9 = my0VarArr6;
                            hmbVar5.o(nd6.L0(2131749850), i, j9, new Runnable() { // from class: r0b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    long j82 = j8;
                                    long j92 = j9;
                                    my0[] my0VarArr92 = my0VarArr9;
                                    switch (b92) {
                                        case 0:
                                            my0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = ow6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            my0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = ow6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k2.putBoolean("my_profile", true);
                                                }
                                                k2.putBoolean("open_gifts", true);
                                                S3.presentFragment(new ProfileActivity(k2, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        hmb hmbVar10 = hmbVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                do2[] do2VarArr = new do2[1];
                                hmbVar10.e(a1(starsTransaction6.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), do2VarArr), nd6.L0(2131744575));
                                do2 do2Var = do2VarArr[0];
                                if (do2Var != null) {
                                    do2Var.y = brb.v0(brb.Fi, wqbVar3);
                                }
                            } else {
                                hmbVar10.e(b1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(nd6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), nd6.L0(2131744575));
                            }
                        }
                        i5 = i;
                        hmbVar3 = hmbVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        my0VarArr3 = my0VarArr6;
                    } else {
                        wqbVar3 = wqbVar;
                        viewGroup = linearLayout;
                        final my0[] my0VarArr10 = my0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            hmbVar3 = hmbVar6;
                            charSequence = " ";
                            z7 = z3;
                            my0VarArr3 = my0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? aec.h(i).e() : j;
                            final long n6 = fh3.n(starsTransaction6.peer.peer);
                            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = nd6.L0(2131744833);
                                    Runnable l0bVar = new l0b(my0VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (Y1 == null || nec.z(Y1) || nec.b(n6)) ? null : nd6.L0(2131750211);
                                    final byte b10 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: j0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            my0[] my0VarArr11 = my0VarArr10;
                                            switch (b11) {
                                                case 0:
                                                    my0 my0Var4 = my0VarArr11[0];
                                                    Objects.requireNonNull(my0Var4);
                                                    new rz4(context6, i7, n6, null, new kk9(my0Var4, (byte) 11)).show();
                                                    break;
                                                default:
                                                    my0 my0Var5 = my0VarArr11[0];
                                                    Objects.requireNonNull(my0Var5);
                                                    new rz4(context6, i7, n6, null, new kk9(my0Var5, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    hmbVar4 = hmbVar6;
                                    my0VarArr5 = my0VarArr10;
                                    hmbVar4.n(L04, i7, n6, l0bVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    hmbVar4 = hmbVar6;
                                    my0VarArr5 = my0VarArr10;
                                }
                                final byte b11 = 0;
                                hmbVar4.o(nd6.L0(2131744832), i7, e2, new Runnable() { // from class: k0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b11;
                                        int i122 = i7;
                                        my0[] my0VarArr92 = my0VarArr5;
                                        switch (b52) {
                                            case 0:
                                                my0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", aec.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                my0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", aec.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                my0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", aec.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                my0VarArr4 = my0VarArr5;
                            } else {
                                long j10 = e2;
                                if (n6 != j10) {
                                    final byte b12 = 1;
                                    hmbVar6.o(nd6.L0(2131744833), i, j10, new Runnable() { // from class: k0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b12;
                                            int i122 = i;
                                            my0[] my0VarArr92 = my0VarArr10;
                                            switch (b52) {
                                                case 0:
                                                    my0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", aec.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    my0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", aec.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    my0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", aec.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = nd6.L0(2131744832);
                                Runnable l0bVar2 = new l0b(my0VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (Y1 == null || nec.z(Y1) || nec.b(n6)) ? null : nd6.L0(2131750211);
                                final byte b13 = 1;
                                Runnable runnable2 = new Runnable() { // from class: j0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b13;
                                        my0[] my0VarArr11 = my0VarArr10;
                                        switch (b112) {
                                            case 0:
                                                my0 my0Var4 = my0VarArr11[0];
                                                Objects.requireNonNull(my0Var4);
                                                new rz4(context, i, n6, null, new kk9(my0Var4, (byte) 11)).show();
                                                break;
                                            default:
                                                my0 my0Var5 = my0VarArr11[0];
                                                Objects.requireNonNull(my0Var5);
                                                new rz4(context, i, n6, null, new kk9(my0Var5, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                hmbVar4 = hmbVar6;
                                my0VarArr4 = my0VarArr10;
                                hmbVar4.n(L06, i, n6, l0bVar2, L07, runnable2);
                            }
                            my0[] my0VarArr11 = my0VarArr4;
                            charSequence = " ";
                            my0VarArr3 = my0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            hmbVar3 = hmbVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = fh3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    N0 = ye7.t1(i5).N0(Long.valueOf(-n22));
                    if (N0 != null) {
                        n86 n86Var2 = new n86(context3, wqbVar3);
                        z8 = z7;
                        n86Var2.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
                        n86Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = brb.Xc;
                        asb.X(n86Var2, i13, wqbVar3);
                        asb.G(n86Var2, i13, wqbVar3);
                        n86Var2.setTextSize(1, 14.0f);
                        n86Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i15);
                                int i16 = i15 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                int i17 = size;
                                int i18 = i14;
                                mp5 mp5Var = new mp5(24.0f, i5, n86Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i16;
                                    c2 = ep5.i(ad4.v(hm.L(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i16;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? ep5.c(ad4.v(hm.L(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    mp5Var.a(6.0f);
                                    mp5Var.b.d0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(mp5Var, 0, spannableString.length(), 33);
                                    spannableStringBuilder3.append((CharSequence) spannableString);
                                    spannableStringBuilder3.append(charSequence);
                                    i14 = i18 + 1;
                                } else {
                                    i14 = i18;
                                }
                                if (i14 >= 3) {
                                    break;
                                }
                                size = i17;
                                i15 = i6;
                                arrayList = arrayList2;
                            }
                        }
                        spannableStringBuilder3.append(charSequence);
                        int length = spannableStringBuilder3.length();
                        String K = de2.K(N0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) N0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            ow6.u(sb2, ye7.t1(i5).N2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        l0b l0bVar3 = new l0b(my0VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new i1b(l0bVar3), length, spannableStringBuilder3.length(), 33);
                        n86Var2.setSingleLine(true);
                        n86Var2.setEllipsize(TextUtils.TruncateAt.END);
                        n86Var2.setText(spannableStringBuilder3);
                        n86Var2.setOnClickListener(new ama(l0bVar3, (byte) 7));
                        hmbVar3.m(n86Var2, nd6.L0(starsTransaction3.reaction ? 2131744567 : 2131744568));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = nd6.L0(2131744573);
                            String str2 = starsTransaction3.id;
                            hmbVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new naa((Object) my0VarArr3, (Object) wqbVar3, (byte) 28));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            hmbVar3.e(nd6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), nd6.L0(2131744579));
                        }
                        hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), nd6.L0(2131744585));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                C0(hmbVar3, i5, starGift2, wqbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                hmbVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(hmbVar3, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), nd6.L0(2131744554));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            n86 n86Var3 = new n86(context4, wqbVar3);
                            asb.X(n86Var3, brb.z6, wqbVar3);
                            asb.G(n86Var3, brb.Xc, wqbVar3);
                            n86Var3.setTextSize(1, 14.0f);
                            n86Var3.setText(hm.P2(nd6.L0(2131744551), new xg1(context4, (byte) 16)));
                            n86Var3.setGravity(17);
                            viewGroup3222.addView(n86Var3, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        c61 c61Var222 = new c61(context4, wqbVar3);
                        c61Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            c61Var222.h(nd6.L0(2131744547), false);
                        } else {
                            r3 = 0;
                            c61Var222.h(nd6.L0(2131747526), false);
                        }
                        viewGroup3222.addView(c61Var222, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        my0 my0Var3222 = my0Var;
                        my0Var3222.O = viewGroup3222;
                        my0VarArr3[r3] = my0Var3222;
                        my0Var3222.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            c61Var222.setOnClickListener(new y09(context4, starsTransaction3));
                        } else {
                            c61Var222.setOnClickListener(new g5(my0VarArr3, (byte) 4));
                        }
                        my0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!hm.O1() && !hm.s1(S)) {
                            my0VarArr3[0].Y(S);
                        }
                        my0VarArr3[0].show();
                        return my0VarArr3[0];
                    }
                }
                z8 = z7;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = nd6.L0(2131744573);
                    String str22 = starsTransaction3.id;
                    hmbVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new naa((Object) my0VarArr3, (Object) wqbVar3, (byte) 28));
                }
                if (starsTransaction3.floodskip) {
                    hmbVar3.e(nd6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), nd6.L0(2131744579));
                }
                hmbVar3.e(nd6.Z(2131742382, nd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), nd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), nd6.L0(2131744585));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(hmbVar3, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                c61 c61Var2222 = new c61(context4, wqbVar3);
                c61Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(c61Var2222, dve.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                my0 my0Var32222 = my0Var;
                my0Var32222.O = viewGroup32222;
                my0VarArr3[r3] = my0Var32222;
                my0Var32222.T0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                my0VarArr3[0].J();
                S = LaunchActivity.S();
                if (!hm.O1()) {
                    my0VarArr3[0].Y(S);
                }
                my0VarArr3[0].show();
                return my0VarArr3[0];
            }
        }
        my0Var = my0Var2;
        my0VarArr = my0VarArr7;
        z2 = z10;
        final df0 df0Var2 = new df0(context);
        if (starsTransaction.premium_gift) {
            g1(df0Var2, df0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(df0Var2, dve.t(op7.p2, op7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            go2 a2 = zba.a(100, "search");
            int L3 = hm.L(40.0f);
            int L4 = hm.L(40.0f);
            a2.e = L3;
            a2.f = L4;
            df0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z3 = z9;
                    z4 = z12;
                    z5 = z;
                    j2 = j;
                    wqbVar2 = wqbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(df0Var2, df0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(df0Var2, df0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(df0Var2, dve.t(op7.p2, op7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    wqbVar2 = wqbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            df0Var2.setRoundRadius(hm.L(50.0f));
                            z4 = z12;
                            df0Var2.q(ep5.p(r0d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            df0Var2.setRoundRadius(hm.L(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                rc0 rc0Var = new rc0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User Y12 = ye7.t1(i2).Y1(Long.valueOf(j3));
                                    rc0Var.n(Y12);
                                    df0Var2.g(Y12, rc0Var);
                                } else {
                                    TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(-j3));
                                    rc0Var.l(N02);
                                    df0Var2.g(N02, rc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = fh3.n(peer);
                            rc0 rc0Var2 = new rc0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(df0Var2, dve.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        go2 a3 = zba.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int L5 = hm.L(40.0f);
                        int L6 = hm.L(40.0f);
                        a3.e = L5;
                        a3.f = L6;
                        df0Var2.setImageDrawable(a3);
                    }
                } else {
                    df0Var2.setRoundRadius(hm.L(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = ep5.i(ad4.v(hm.L(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = ep5.c(ad4.v(hm.L(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        ep5Var = null;
                        df0Var2.k(ep5Var, "100_100", null, null, null, 0);
                        j6.addView(df0Var2, dve.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: n0b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : fh3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction7.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction7.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new s67(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), wqbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new g1b(df0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        wqbVar2 = wqbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        df0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    ep5Var = c;
                    df0Var2.k(ep5Var, "100_100", null, null, null, 0);
                    j6.addView(df0Var2, dve.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: n0b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : fh3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction7.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction7.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new s67(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), wqbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new g1b(df0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    wqbVar2 = wqbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    df0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = brb.j5;
                te4.w(textView, i3, wqbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z5, starsTransaction2));
                TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(hm.o());
                m.setGravity(17);
                asb.X(m, !positive ? brb.lk : brb.nk, wqbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, nd6.L0(2131744655));
                } else if (starsTransaction2.failed) {
                    asb.X(m, brb.nk, wqbVar2);
                    D0(spannableStringBuilder4, m, nd6.L0(2131744735));
                } else if (starsTransaction2.pending) {
                    asb.X(m, brb.pk, wqbVar2);
                    D0(spannableStringBuilder4, m, nd6.L0(2131744678));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, dve.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User Y13 = starsTransaction2.sent_by == null ? null : ye7.t1(i2).Y1(Long.valueOf(fh3.n(starsTransaction2.sent_by)));
                        TLRPC.User Y14 = starsTransaction2.sent_by == null ? null : ye7.t1(i2).Y1(Long.valueOf(fh3.n(starsTransaction2.received_by)));
                        boolean D = nec.D(Y13);
                        if (D) {
                            asb.X(m, brb.G6, wqbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        n86 n86Var4 = new n86(context2);
                        asb.X(n86Var4, i3, wqbVar2);
                        n86Var4.setTextSize(i4, 16.0f);
                        n86Var4.setGravity(17);
                        asb.G(n86Var4, brb.Xc, wqbVar2);
                        n86Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = nec.l(Y14);
                            L0 = nd6.Z(2131754624, objArr);
                        } else {
                            L0 = nd6.L0(2131754623);
                        }
                        my0VarArr2 = my0VarArr;
                        n86Var4.setText(TextUtils.concat(hm.S2(L0), " ", hm.D2(hm.P2(nd6.L0(2131749347).replace(' ', (char) 160), new q0b(context2, my0VarArr2)), true)));
                        linearLayout.addView(n86Var4, dve.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        my0VarArr2 = my0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            asb.X(textView2, i3, wqbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, dve.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    hmb hmbVar62 = new hmb(context2, wqbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    n86 n86Var5 = new n86(context2);
                    asb.X(n86Var5, i3, wqbVar2);
                    n86Var5.setTextSize(1, 14.0f);
                    n86Var5.setGravity(17);
                    asb.G(n86Var5, brb.Xc, wqbVar2);
                    n86Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) hm.S2(nd6.Z(2131744565, cc.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == aec.h(i2).e() || de2.w(2, ye7.t1(i2).N0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) hm.D2(hm.P2(nd6.L0(2131744564).replace(' ', (char) 160), new an0(j2, i2, (byte) 3)), true));
                    }
                    n86Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(n86Var5, dve.t(-1, -2, 17, 36, 0, 36, 4));
                    my0VarArr2 = my0VarArr;
                    hmb hmbVar622 = new hmb(context2, wqbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                df0Var2.setImageDrawable(new gxa(df0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(df0Var2, dve.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(df0Var2.getImageReceiver(), starsTransaction.stargift, op7.p2);
                j6.addView(df0Var2, dve.t(op7.p2, op7.p2, 17, 0, -8, 0, 10));
            }
        }
        wqbVar2 = wqbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = brb.j5;
        te4.w(textView3, i3, wqbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z5, starsTransaction2));
        TextView m2 = um8.m(linearLayout, textView3, dve.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(hm.o());
        m2.setGravity(17);
        asb.X(m2, !positive ? brb.lk : brb.nk, wqbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, dve.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        my0VarArr2 = my0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            asb.X(textView22, i3, wqbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, dve.t(-1, -2, 17, 36, 0, 36, 4));
        }
        hmb hmbVar6222 = new hmb(context2, wqbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, wqb wqbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, wqbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, wqb wqbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ye7.t1(i).z1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, wqbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        tgc c;
        if (z && (charSequence instanceof Spanned)) {
            for (do2 do2Var : (do2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), do2.class)) {
                Drawable drawable = do2Var.c;
                if (drawable != null && !(drawable instanceof tgc) && (c = tgc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(do2Var.c.getBounds());
                    do2Var.c = c;
                    do2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        u99 u99Var = this.c;
        if (u99Var == null || this.V == null || u99Var.getLayoutParams() == null) {
            return;
        }
        int y = b10.y(48.0f, this.c0, -hm.L(8.0f));
        int y2 = b10.y(48.0f, this.d0, -hm.L(8.0f));
        hm.v3(this.c, 0, y, 0, y2);
        u99 u99Var2 = this.c;
        int i = -y;
        u99Var2.setPadding(u99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, ncc nccVar) {
        u99 u99Var;
        o1("FILL_BEFORE");
        rna rnaVar = this.V;
        boolean z = rnaVar != null && rnaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        e0b v = e0b.v(this.currentAccount, false);
        tb tbVar = (tb) super.o0(getParentActivity());
        ebc ebcVar = new ebc(-2);
        ebcVar.c = tbVar;
        arrayList.add(ebcVar);
        arrayList.add(ebc.k(this.j0));
        c61 c61Var = this.s0;
        if (c61Var != null) {
            c61Var.setVisibility(getMessagesController().m4.E2.f ? 0 : 8);
        }
        arrayList.add(ebc.C(null));
        if (getMessagesController().m4.K2.f) {
            arrayList.add(yb.i(-4, getThemedColor(brb.lk), ja2.b0(nd6.M0(2131743389, null)), nd6.M0(2131743390, null)));
            arrayList.add(ebc.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            bq1.o(2131744828, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = z1b.b;
                ebc K = ebc.K(z1b.class);
                K.H = starsSubscription;
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(ebc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ebc c = ebc.c(-3, R.drawable.arrow_more, nd6.M0(2131744827, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ebc.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(ebc.n(this.W, -2));
            if (z && (u99Var = this.c) != null) {
                u99Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ebc.m(this.h0));
        }
        o1("FILL_AFTER");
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
    public final void M0(int i) {
        ebc G;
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
        final j1b j1bVar;
        final my0[] my0VarArr;
        final int i5;
        ?? r5;
        e S;
        wb wbVar = this.v0;
        if (wbVar == null || (G = wbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            e0b.v(this.currentAccount, false).r();
            uy4.g1(true, pk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            e0b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new nh1(getUserConfig().e()));
                return;
            }
        }
        if (G.H(u1b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                e0b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new yb7(this, G, (byte) 14), null);
                return;
            }
            return;
        }
        if (G.H(z1b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            wqb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            my0 i8 = um8.i(parentActivity, false, 1, resourceProvider);
            my0[] my0VarArr2 = new my0[1];
            LinearLayout m = ht2.m(parentActivity, 1);
            m.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, dve.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            j1b j1bVar2 = new j1b(zArr3, my0VarArr2);
            op7.f(i7).a(j1bVar2, op7.B3);
            long n = fh3.n(starsSubscription.peer);
            df0 df0Var = new df0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User Y1 = ye7.t1(i7).Y1(Long.valueOf(n));
                String r = nec.r(Y1);
                boolean v = nec.v(Y1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = Y1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat N0 = ye7.t1(i7).N0(Long.valueOf(-n));
                str = N0 == null ? "" : N0.title;
                z = false;
                z2 = false;
                chat = N0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                df0Var.setRoundRadius(hm.L(21.0f));
                zArr2 = zArr;
                df0Var.q(ep5.p(r0d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                df0Var.setRoundRadius(hm.L(50.0f));
                rc0 rc0Var = new rc0((wqb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat N02 = ye7.t1(i7).N0(Long.valueOf(-n));
                    rc0Var.p(N02);
                    df0Var.g(N02, rc0Var);
                    frameLayout.addView(df0Var, dve.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    asb.x(frameLayout, drawable, brb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, dve.e(28, 28, 17));
                        imageView.setTranslationX(hm.L(34.0f));
                        imageView.setTranslationY(hm.L(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, dve.e(28, 28, 17));
                        imageView2.setTranslationX(hm.L(34.0f));
                        imageView2.setTranslationY(hm.L(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    te4.w(textView, brb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(nd6.M0(2131744596, null));
                    }
                    m.addView(textView, dve.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    asb.X(textView2, brb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, nd6.a0(null, null, 2131744608, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, nd6.a0(null, null, 2131744608, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, dve.t(-1, -2, 17, 20, 0, 20, 4));
                    hmb hmbVar = new hmb(parentActivity, resourceProvider);
                    n86 n86Var = new n86(parentActivity, resourceProvider);
                    n86Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
                    n86Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = brb.Xc;
                    asb.X(n86Var, i10, resourceProvider);
                    asb.G(n86Var, i10, resourceProvider);
                    n86Var.setTextSize(1, 14.0f);
                    n86Var.setSingleLine(true);
                    n86Var.setDisablePaddingsOffsetY(true);
                    gd0 gd0Var = new gd0(24.0f, i7, n86Var);
                    if (i2 < 0) {
                        TLRPC.User Y12 = ye7.t1(i7).Y1(Long.valueOf(n));
                        z3 = Y12 == null || nec.z(Y12);
                        str4 = nec.r(Y12);
                        gd0Var.e(Y12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat N03 = ye7.t1(i7).N0(Long.valueOf(-n));
                        if (N03 == null) {
                            z3 = true;
                        } else {
                            str4 = N03.title;
                            z3 = false;
                        }
                        gd0Var.b(N03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(gd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new k1b(my0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    n86Var.setText(spannableStringBuilder);
                    if (!z3) {
                        hmbVar.m(n86Var, nd6.M0(i2 < 0 ? 2131744620 : z ? 2131744630 : 2131744635, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        hmbVar.g(nd6.M0(z ? 2131744628 : 2131744633, null), starsSubscription.title, null, null);
                    }
                    hmbVar.g(nd6.M0(2131744601, str3), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), nd6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744594;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744595 : 2131744593;
                    }
                    hmbVar.g(nd6.M0(i4, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), nd6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(hmbVar, dve.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    n86 n86Var2 = new n86(activity2, resourceProvider);
                    int i11 = brb.z6;
                    asb.X(n86Var2, i11, resourceProvider);
                    asb.G(n86Var2, i10, resourceProvider);
                    n86Var2.setTextSize(1, 14.0f);
                    n86Var2.setText(hm.N2(nd6.M0(2131744551, null), -1, 0, new m9(activity2, (byte) 5), null));
                    n86Var2.setGravity(17);
                    m.addView(n86Var2, dve.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        j1bVar = j1bVar2;
                        my0VarArr = my0VarArr2;
                        i5 = i7;
                        n86 n86Var3 = new n86(activity2, resourceProvider);
                        asb.X(n86Var3, i11, resourceProvider);
                        asb.G(n86Var3, i10, resourceProvider);
                        n86Var3.setTextSize(1, 14.0f);
                        n86Var3.setText(nd6.a0(null, null, 2131744610, nd6.u(starsSubscription.until_date, false)));
                        n86Var3.setSingleLine(false);
                        n86Var3.setMaxLines(4);
                        n86Var3.setGravity(17);
                        m.addView(n86Var3, dve.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            c61 c61Var = new c61(resourceProvider, activity2, true);
                            c61Var.setRoundRadius(24);
                            r5 = 0;
                            c61Var.i(nd6.M0(2131744636, null), false, true);
                            m.addView(c61Var, dve.o(-1, 48));
                            c61Var.setOnClickListener(new t73(c61Var, starsSubscription, i5, my0VarArr, resourceProvider, zArr2, activity2));
                            i8.O = m;
                            my0VarArr[r5] = i8;
                            i8.T0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y0b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    op7.f(i5).n(j1bVar, op7.B3);
                                }
                            });
                            my0VarArr[r5].J();
                            S = LaunchActivity.S();
                            if (!hm.O1() && !hm.s1(S)) {
                                my0VarArr[r5].Y(S);
                            }
                            my0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        n86 n86Var4 = new n86(activity2, resourceProvider);
                        asb.X(n86Var4, i11, resourceProvider);
                        asb.G(n86Var4, i10, resourceProvider);
                        n86Var4.setTextSize(1, 14.0f);
                        n86Var4.setText(nd6.a0(null, null, z2 ? 2131744631 : 2131744606, nd6.u(starsSubscription.until_date, false)));
                        n86Var4.setSingleLine(false);
                        n86Var4.setMaxLines(4);
                        n86Var4.setGravity(17);
                        m.addView(n86Var4, dve.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        c61 c61Var2 = new c61(resourceProvider, activity2, true);
                        c61Var2.i(nd6.M0(z2 ? 2131744632 : 2131744607, null), false, true);
                        m.addView(c61Var2, dve.o(-1, 48));
                        j1bVar = j1bVar2;
                        my0VarArr = my0VarArr2;
                        w0b w0bVar = new w0b(c61Var2, i7, starsSubscription, my0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        c61Var2.setOnClickListener(w0bVar);
                    } else {
                        j1bVar = j1bVar2;
                        my0VarArr = my0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            n86 n86Var5 = new n86(activity2, resourceProvider);
                            asb.X(n86Var5, brb.nk, resourceProvider);
                            asb.G(n86Var5, i10, resourceProvider);
                            n86Var5.setTextSize(1, 14.0f);
                            n86Var5.setText(nd6.M0(z ? 2131744629 : 2131744634, null));
                            n86Var5.setSingleLine(false);
                            n86Var5.setMaxLines(4);
                            n86Var5.setGravity(17);
                            m.addView(n86Var5, dve.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            n86 n86Var6 = new n86(activity2, resourceProvider);
                            asb.X(n86Var6, brb.nk, resourceProvider);
                            asb.G(n86Var6, i10, resourceProvider);
                            n86Var6.setTextSize(1, 14.0f);
                            n86Var6.setText(nd6.M0(2131744623, null));
                            n86Var6.setSingleLine(false);
                            n86Var6.setMaxLines(4);
                            n86Var6.setGravity(17);
                            m.addView(n86Var6, dve.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                c61 c61Var3 = new c61(resourceProvider, activity2, true);
                                c61Var3.i(nd6.M0(2131744605, null), false, true);
                                m.addView(c61Var3, dve.o(-1, 48));
                                c61Var3.setOnClickListener(new bf(c61Var3, starsSubscription, i5, my0VarArr, chat4, str2));
                            }
                        } else {
                            n86 n86Var7 = new n86(activity2, resourceProvider);
                            asb.X(n86Var7, i11, resourceProvider);
                            asb.G(n86Var7, i10, resourceProvider);
                            n86Var7.setTextSize(1, 14.0f);
                            n86Var7.setText(nd6.a0(null, null, 2131744626, nd6.u(starsSubscription.until_date, false)));
                            n86Var7.setSingleLine(false);
                            n86Var7.setMaxLines(4);
                            n86Var7.setGravity(17);
                            m.addView(n86Var7, dve.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final c61 c61Var4 = new c61(resourceProvider, activity2, false);
                            c61Var4.i(nd6.M0(2131744627, null), false, true);
                            c61Var4.setTextColorKey(brb.nk);
                            m.addView(c61Var4, dve.o(-1, 48));
                            c61Var4.setOnClickListener(new View.OnClickListener() { // from class: x0b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final c61 c61Var5 = c61Var4;
                                    if (c61Var5.R) {
                                        return;
                                    }
                                    c61Var5.setLoading(true);
                                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                                    tL_changeStarsSubscription.canceled = Boolean.TRUE;
                                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                                    final TL_stars.StarsSubscription starsSubscription2 = starsSubscription;
                                    tL_changeStarsSubscription.subscription_id = starsSubscription2.id;
                                    final int i12 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i12);
                                    final TLObject tLObject = chat4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final my0[] my0VarArr3 = my0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: c1b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            hm.c3(new nr9(i12, c61Var5, tLObject, starsSubscription2, z4, z5, my0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.O = m;
                    my0VarArr[r5] = i8;
                    i8.T0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y0b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            op7.f(i5).n(j1bVar, op7.B3);
                        }
                    });
                    my0VarArr[r5].J();
                    S = LaunchActivity.S();
                    if (!hm.O1()) {
                        my0VarArr[r5].Y(S);
                    }
                    my0VarArr[r5].show();
                }
                TLRPC.User Y13 = ye7.t1(i7).Y1(Long.valueOf(n));
                rc0Var.q(Y13);
                df0Var.g(Y13, rc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(df0Var, dve.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            asb.x(frameLayout, drawable3, brb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            te4.w(textView3, brb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, dve.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            asb.X(textView22, brb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, dve.t(-1, -2, 17, 20, 0, 20, 4));
            hmb hmbVar2 = new hmb(parentActivity, resourceProvider);
            n86 n86Var8 = new n86(parentActivity, resourceProvider);
            n86Var8.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
            n86Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = brb.Xc;
            asb.X(n86Var8, i102, resourceProvider);
            asb.G(n86Var8, i102, resourceProvider);
            n86Var8.setTextSize(1, 14.0f);
            n86Var8.setSingleLine(true);
            n86Var8.setDisablePaddingsOffsetY(true);
            gd0 gd0Var2 = new gd0(24.0f, i7, n86Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(gd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new k1b(my0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            n86Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            hmbVar2.g(nd6.M0(2131744601, str3), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), nd6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744594;
            hmbVar2.g(nd6.M0(i4, null), nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), nd6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(hmbVar2, dve.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            n86 n86Var22 = new n86(activity22, resourceProvider);
            int i112 = brb.z6;
            asb.X(n86Var22, i112, resourceProvider);
            asb.G(n86Var22, i102, resourceProvider);
            n86Var22.setTextSize(1, 14.0f);
            n86Var22.setText(hm.N2(nd6.M0(2131744551, null), -1, 0, new m9(activity22, (byte) 5), null));
            n86Var22.setGravity(17);
            m.addView(n86Var22, dve.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.O = m;
            my0VarArr[r5] = i8;
            i8.T0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y0b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    op7.f(i5).n(j1bVar, op7.B3);
                }
            });
            my0VarArr[r5].J();
            S = LaunchActivity.S();
            if (!hm.O1()) {
            }
            my0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (ye7.t1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new y1b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new y1b(context, this.resourceProvider).show();
    }

    public final void P0() {
        e0b.v(this.currentAccount, false).r();
        uy4.g1(true, pk0.a(this.currentAccount).b());
    }

    public final void Q0(ebc ebcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d41.b0(this).I(R.raw.stars_topup, nd6.M0(2131744784, null), hm.S2(nd6.G((int) ebcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                e0b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d41.b0(this).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
            }
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = hm.L(238.0f);
        rna rnaVar = new rna(context);
        this.V = rnaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        rnaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qm5 qm5Var = this.parentLayout;
            this.c0 = (qm5Var == null || !((ActionBarLayout) qm5Var).T0) ? hm.m : 0;
            this.d0 = hm.n;
        }
        this.V.setGeometry(new dr8(this, (byte) 19));
        this.V.A(-b10.y(48.0f, this.c0, -hm.L(8.0f)), -b10.y(48.0f, this.d0, -hm.L(8.0f)));
        rna rnaVar2 = this.V;
        rnaVar2.getClass();
        this.W = new fi9((byte) 7, context, rnaVar2);
        this.U = new g2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        byte b2 = 9;
        this.h0 = new fi9(b2, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new eh0(this, new e1b(d35Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        rna rnaVar3 = this.V;
        rnaVar3.addView(this.X, rnaVar3.indexOfChild(view), dve.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        i0b i0bVar = new i0b(this, b);
        r53 r53Var = r53.h;
        fn0 fn0Var = new fn0(0, i0bVar, r53Var, 380L, false);
        this.Y = fn0Var;
        this.Z = new fn0(1, new i0b(this, c3 == true ? 1 : 0), r53Var, 380L, false);
        this.a0 = new fn0(2, new i0b(this, (byte) 2), r53Var, 380L, false);
        fn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.z(), false);
        this.Z.a(this.V.f0, false);
        byte b3 = 27;
        this.c.j(new ur7(this, b3));
        r1();
        jm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(swd.l(this.resourceProvider));
        c4.r(hm.L(9.66f));
        c4.s(hm.L(18.0f));
        view.setBackground(c4);
        qm5 qm5Var2 = this.parentLayout;
        if (qm5Var2 != null && ((ActionBarLayout) qm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 2);
        this.T = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, dve.d(op7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(nd6.M0(2131743836, null), hm.D2(hm.N2(nd6.M0(2131743833, null), -1, 0, new xg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53Var);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setOnItemClickListener(new u59(this, (byte) 12));
        xk4 xk4Var = new xk4(getParentActivity());
        this.i0 = xk4Var;
        this.s.addView(xk4Var, dve.c(-1.0f, -1));
        e0b v = e0b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hm.L(24.0f), 0, hm.L(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(hm.o());
        this.l0.setTextSize(hm.L(32.0f));
        this.l0.setGravity(17);
        asb.U(this.l0, brb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        mp5 mp5Var = new mp5(42.0f, this.currentAccount, this.l0);
        q49 q49Var = new q49(R.raw.star_reaction, hm.L(42.0f), hm.L(42.0f));
        ImageReceiver imageReceiver = mp5Var.b;
        imageReceiver.g0(q49Var);
        imageReceiver.M(2);
        mp5Var.f = false;
        mp5Var.h = -hm.L(3.0f);
        this.k0.setSpan(mp5Var, 0, 1, 33);
        this.j0.addView(this.l0, dve.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(nd6.M0(2131742389, null));
        asb.X(this.m0, brb.z6, this.resourceProvider);
        this.j0.addView(this.m0, dve.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        a46 a46Var = new a46(b3, getParentActivity(), this);
        this.o0 = a46Var;
        frameLayout2.addView(a46Var);
        c61 c61Var = new c61(this.resourceProvider, getParentActivity(), true);
        this.p0 = c61Var;
        c61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: p0b
            public final /* synthetic */ h2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                Context context2 = context;
                h2b h2bVar = this.b;
                switch (b4) {
                    case 0:
                        h2bVar.N0(context2);
                        break;
                    default:
                        h2bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, dve.e(-1, 48, op7.D1));
        qrb qrbVar = new qrb((byte) 19, getParentActivity(), this);
        this.q0 = qrbVar;
        frameLayout2.addView(qrbVar);
        c61 c61Var2 = new c61(this.resourceProvider, getParentActivity(), true);
        this.r0 = c61Var2;
        c61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new do2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131744590, null));
        this.r0.i(spannableStringBuilder, false, true);
        c61 c61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        c61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: p0b
            public final /* synthetic */ h2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c5;
                Context context2 = context;
                h2b h2bVar = this.b;
                switch (b4) {
                    case 0:
                        h2bVar.N0(context2);
                        break;
                    default:
                        h2bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, dve.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        c61 c61Var4 = new c61(this.resourceProvider, getParentActivity(), true);
        this.n0 = c61Var4;
        c61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new do2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131744647, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: u0b
            public final /* synthetic */ h2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                h2b h2bVar = this.b;
                switch (b4) {
                    case 0:
                        h2bVar.presentFragment(new au0(0, h2bVar.getUserConfig().e()));
                        break;
                    default:
                        h2bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, dve.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, dve.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        c61 c61Var5 = new c61(this.resourceProvider, getParentActivity(), false);
        this.s0 = c61Var5;
        c61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new do2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) nd6.M0(2131743834, null));
        this.s0.i(spannableStringBuilder3, false, true);
        c61 c61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        c61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: u0b
            public final /* synthetic */ h2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c6;
                h2b h2bVar = this.b;
                switch (b4) {
                    case 0:
                        h2bVar.presentFragment(new au0(0, h2bVar.getUserConfig().e()));
                        break;
                    default:
                        h2bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, dve.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        ku0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.w3;
        int i4 = op7.B3;
        int i5 = op7.A3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            wb wbVar = this.v0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
            return;
        }
        if (i == i5) {
            e0b v = e0b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                wb wbVar2 = this.v0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == i4) {
            wb wbVar3 = this.v0;
            if (wbVar3 != null) {
                wbVar3.O(true);
                return;
            }
            return;
        }
        if (i == op7.z3) {
            p1();
        } else if (i == op7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // e35
    public final void h0() {
        rna rnaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (rnaVar = this.V) != null && this.b0 != -1) {
            rnaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // e35
    public final void i0() {
        this.s.addView(this.V, dve.c(-1.0f, -1));
        this.V.v(this.c, new i0b(this, (byte) 3));
        rna rnaVar = this.V;
        g2b g2bVar = this.U;
        rnaVar.y(g2bVar, g2bVar.b, new vpa((byte) 6));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        rna rnaVar = this.V;
        return rnaVar == null || motionEvent == null || rnaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // e35
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new tl8(this, (byte) 24), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // e35
    public final v66 l0(Context context) {
        rna rnaVar = this.V;
        rnaVar.getClass();
        return new ug2((Object) rnaVar, (byte) 5);
    }

    @Override // e35
    public final zxa m0() {
        return new o1b(getParentActivity(), 75, 1);
    }

    @Override // e35
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = um8.p("Stars event=", str, " row=");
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
            fi9 fi9Var = this.W;
            p.append((fi9Var == null || fi9Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            fi9 fi9Var2 = this.W;
            p.append(fi9Var2 == null ? 0 : fi9Var2.getTop());
            p.append(" boundaryHeight=");
            fi9 fi9Var3 = this.W;
            p.append(fi9Var3 != null ? fi9Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            rna rnaVar = this.V;
            if (rnaVar.a) {
                rnaVar.b = Math.max(rnaVar.b, 30);
                rnaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.w3);
        op7.f(this.currentAccount).b(this, op7.z3);
        op7.f(this.currentAccount).b(this, op7.A3);
        op7.f(this.currentAccount).b(this, op7.B3);
        op7.f(this.currentAccount).b(this, op7.D3);
        e0b.v(this.currentAccount, false).Q(true);
        e0b.v(this.currentAccount, false).P();
        e0b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        u99 u99Var = this.c;
        if (u99Var != null) {
            u99Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.w3);
        op7.f(this.currentAccount).n(this, op7.z3);
        op7.f(this.currentAccount).n(this, op7.A3);
        op7.f(this.currentAccount).n(this, op7.B3);
        op7.f(this.currentAccount).n(this, op7.D3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        e0b v = e0b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(nd6.M0(v.m().amount > 0 ? 2131744775 : 2131744776, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // e35
    public final float q0() {
        u99 u99Var = this.c;
        if (u99Var == null) {
            return 0.0f;
        }
        return u99Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        a46 a46Var = this.o0;
        if (z2) {
            a46Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: b1b
                public final /* synthetic */ h2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    h2b h2bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                h2bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                h2bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: b1b
                public final /* synthetic */ h2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    h2b h2bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                h2bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                h2bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        a46Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // e35
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int L = hm.L(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != L) {
            layoutParams.height = L;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // e35
    public final void s0(boolean z) {
        fn0 fn0Var = this.a0;
        if (fn0Var == null || fn0Var.f == z) {
            return;
        }
        fn0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.Y;
        float f = fn0Var == null ? 0.0f : fn0Var.e;
        fn0 fn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fn0Var2 != null ? fn0Var2.e : 0.0f)) * hm.L(44.0f)));
    }

    @Override // e35
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        rna rnaVar = this.V;
        this.f0 = rnaVar != null && rnaVar.f0;
        u99 u99Var = this.c;
        if (u99Var != null && this.Q >= 0) {
            this.R -= u99Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
