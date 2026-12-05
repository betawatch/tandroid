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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t6b extends f55 implements nt7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public jw4 T;
    public s6b U;
    public tra V;
    public fx8 W;
    public View X;
    public dn0 Y;
    public dn0 Z;
    public dn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fx8 h0;
    public vm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public vn l0;
    public TextView m0;
    public b61 n0;
    public k66 o0;
    public b61 p0;
    public zvb q0;
    public b61 r0;
    public b61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final yma g0 = new yma((Object) this, (byte) 20);

    public t6b() {
        this.N = true;
    }

    public static void C0(rqb rqbVar, int i, TL_stars.StarGift starGift, hvb hvbVar) {
        TextView textView = (TextView) ((oqb) rqbVar.g(ag6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        jf6 jf6Var = new jf6(textView, pl.M(90.0f), 0, hvbVar);
        jf6Var.a(lvb.p1(0.21f, textView.getPaint().getColor()), lvb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(jf6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? ag6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ag6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ag6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? ag6.H(',', "Gift2Availability2ValueNone", i3) : ag6.K("Gift2Availability4Value", i2, ',', ag6.E(i3, ',')));
                return;
            }
        }
        final o4b v = o4b.v(i, false);
        final long j = starGift.id;
        final pw9 pw9Var = new pw9(textView, (byte) 11);
        final boolean[] zArr = {false};
        final nt7[] nt7VarArr = new nt7[1];
        nt7VarArr[0] = new nt7() { // from class: a4b
            @Override // nt7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                o4b o4bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = rt7.I3) || (G = (o4bVar = o4b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                rt7.f(o4bVar.a).n(nt7VarArr[0], i6);
                pw9Var.a(G);
            }
        };
        int i4 = v.a;
        rt7 f = rt7.f(i4);
        nt7 nt7Var = nt7VarArr[0];
        int i5 = rt7.I3;
        f.a(nt7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            rt7.f(i4).n(nt7VarArr[0], i5);
            pw9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new w5b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(ag6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ag6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ag6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ag6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + pl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ag6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) ag6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ag6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131744682, null));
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
        return (j < 0 ? "-" : "").concat(ag6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return ag6.M0(2131744530, null);
        }
        if (starsTransaction.posts_search) {
            return ag6.M0(2131744534, null);
        }
        if (starsTransaction.premium_gift) {
            return ag6.M0(2131744533, null);
        }
        if (starsTransaction.phonegroup_message) {
            return ag6.M0(starsTransaction.reaction ? 2131744542 : 2131744543, null);
        }
        if (starsTransaction.paid_message) {
            return ag6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return ag6.M0(2131744557, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return ag6.M0(2131744802, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return ag6.a0(null, null, 2131744759, cc.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return ag6.M0(2131749868, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return ag6.M0(z3 ? 2131749867 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null);
            }
            return ag6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? 2131749869 : starsTransaction.stargift_upgrade ? 2131749861 : 2131749862, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return ag6.M0(2131744761, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return ag6.M0(2131744691, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return ag6.M0(bjc.D(kh7.s1(i).X1(Long.valueOf(uh3.n(starsTransaction.sent_by)))) ? 2131744699 : 2131744700, null);
            }
            return ag6.M0(2131744700, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = uh3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = nic.t0;
            if (n >= 0) {
                return bjc.r(kh7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = kh7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? ag6.M0(2131744559, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? ag6.M0(2131744560, null) : ag6.M0(2131744521, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744549;
                return ag6.M0(i2, null);
            }
        }
        i2 = 2131744519;
        return ag6.M0(i2, null);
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
        no2 no2Var = new no2(R.drawable.diamond, 0);
        no2Var.d = false;
        no2Var.r = 0.0f;
        no2Var.s = f2;
        no2Var.H = f3;
        no2Var.I = f;
        no2Var.J = f;
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "💎", "💎️");
        pl.K2(spannableStringBuilder, "💎", "💎 ");
        pl.K2(spannableStringBuilder, spannableString, "💎");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, no2[] no2VarArr) {
        return Y0(false, charSequence, f, no2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, no2[] no2VarArr) {
        return Y0(z, charSequence, f, no2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, no2[] no2VarArr, float f2, float f3) {
        no2 no2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (no2VarArr == null || (no2Var = no2VarArr[0]) == null) {
            no2Var = new no2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (no2VarArr != null) {
                no2VarArr[0] = no2Var;
            }
        }
        no2Var.r = 0.0f;
        no2Var.s = f2;
        no2Var.H = f3;
        if (z) {
            no2Var.d = false;
            float f4 = f * 0.2f;
            no2Var.I = f4;
            no2Var.J = f4;
        } else {
            no2Var.I = f;
            no2Var.J = f;
        }
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "⭐", "⭐️");
        pl.K2(spannableStringBuilder, "⭐", "⭐ ");
        pl.K2(spannableStringBuilder, spannableString, "⭐");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, no2[] no2VarArr) {
        no2 no2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (no2VarArr == null || (no2Var = no2VarArr[0]) == null) {
            no2Var = new no2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            no2Var.I = f;
            no2Var.J = f;
        }
        if (z) {
            no2Var.d = false;
        }
        if (no2VarArr != null) {
            no2VarArr[0] = no2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "⭐", "⭐️");
        pl.K2(spannableStringBuilder, "⭐", "⭐ ");
        pl.K2(spannableStringBuilder, spannableString, "⭐");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, no2[] no2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, no2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, no2[] no2VarArr) {
        int i;
        String str;
        no2 no2Var;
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
        if (no2VarArr != null) {
            no2Var = no2VarArr[0];
            if (no2Var == null) {
                if (no2VarArr.length > 0) {
                    no2Var = new no2(i, 0);
                    no2VarArr[0] = no2Var;
                }
            }
            no2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            no2Var.I = f;
            no2Var.J = f;
            spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
            pl.K2(spannableStringBuilder, "⭐", "⭐️");
            pl.K2(spannableStringBuilder, "⭐", "⭐ ");
            pl.K2(spannableStringBuilder, spannableString, "⭐");
            pl.K2(spannableStringBuilder, "XTR", "XTR ");
            pl.K2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        no2Var = new no2(i, 0);
        no2Var.d = false;
        if (z) {
        }
        no2Var.I = f;
        no2Var.J = f;
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "⭐", "⭐️");
        pl.K2(spannableStringBuilder, "⭐", "⭐ ");
        pl.K2(spannableStringBuilder, spannableString, "⭐");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static k5b c1(bf0 bf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final dm3 dm3Var = new dm3(z, i, str, imageReceiver, new boolean[1]);
        dm3Var.run();
        final byte b2 = 0;
        return new k5b(rt7.f(i).h(bf0Var, z ? rt7.a3 : rt7.Z2, new fkc() { // from class: j5b
            @Override // fkc
            public final void a(Object obj) {
                byte b3 = b2;
                dm3 dm3Var2 = dm3Var;
                switch (b3) {
                    case 0:
                        dm3Var2.run();
                        break;
                    default:
                        dm3Var2.run();
                        break;
                }
            }
        }), rt7.f(i).h(bf0Var, rt7.A0, new fkc() { // from class: j5b
            @Override // fkc
            public final void a(Object obj) {
                byte b3 = b;
                dm3 dm3Var2 = dm3Var;
                switch (b3) {
                    case 0:
                        dm3Var2.run();
                        break;
                    default:
                        dm3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void d1(bf0 bf0Var, ImageReceiver imageReceiver, long j) {
        c1(bf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = ze4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(lr5.b(document), tg4.n(i, i, "_"), lr5.c(x, document), tg4.n(i, i, "_"), nr3.d(document.thumbs, lvb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static k5b g1(bf0 bf0Var, ImageReceiver imageReceiver, int i) {
        return c1(bf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(bf0 bf0Var, ImageReceiver imageReceiver, long j) {
        c1(bf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, hvb hvbVar) {
        int i2;
        if (context == null) {
            return;
        }
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i3 = io9.i(context, 1);
        i3.setPadding(0, pl.M(20.0f), 0, pl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, j0f.t(-1, rt7.f2, 7, 0, 0, 0, 10));
        y5b y5bVar = new y5b(context, 70, 0);
        frameLayout.addView(y5bVar, j0f.c(-1.0f, -1));
        jw4 jw4Var = new jw4(context, 1, 2);
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        jw4Var.setStarParticlesView(y5bVar);
        frameLayout.addView(jw4Var, j0f.d(rt7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jw4Var.setPaused(false);
        TextView textView = new TextView(context);
        tg4.x(textView, lvb.j5, hvbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        ly0[] ly0VarArr = new ly0[1];
        textView.setText(ag6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = xq8.m(i3, textView, j0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(lvb.b0(pl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(pl.M(4.0f), 0, pl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(pl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ag6.H(' ', "BoostingBoostsCount", i4)));
        no2 no2Var = new no2(R.drawable.mini_boost_badge, 2);
        float M = pl.M(0.66f);
        no2Var.r = 0.0f;
        no2Var.s = M;
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, j0f.t(-2, 20, 17, 20, 4, 20, 4));
        rqb rqbVar = new rqb(context, hvbVar);
        rqbVar.o(ag6.M0(2131753612, null), i, j, new w4b(ly0VarArr, j, (byte) 6));
        rqbVar.g(ag6.M0(2131753611, null), ag6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ag6.M0(2131753600, null);
            String M02 = ag6.M0(2131753599, null);
            i2 = 1;
            ku6 ku6Var = new ku6((Object) ly0VarArr, j, (Object) boost, (byte) 28);
            ly0VarArr = ly0VarArr;
            rqbVar.j(M0, M02, ku6Var);
        } else {
            i2 = 1;
        }
        String M03 = ag6.M0(2131753647, null);
        String format = ag6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ag6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        rqbVar.g(M03, ag6.a0(null, null, 2131742282, objArr), null, null);
        String M04 = ag6.M0(2131753592, null);
        String format3 = ag6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ag6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        rqbVar.g(M04, ag6.a0(null, null, 2131742282, objArr2), null, null);
        i3.addView(rqbVar, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ya6 ya6Var = new ya6(context, hvbVar);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setTextSize(i2, 14.0f);
        ya6Var.setText(pl.P2(ag6.M0(2131744524, null), -1, 0, new yg1(context, b), null));
        ya6Var.setGravity(17);
        i3.addView(ya6Var, j0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.i(ag6.M0(2131747505, null), false, true);
        b61Var.setOnClickListener(new g5(ly0VarArr, (byte) 5));
        i3.addView(b61Var, j0f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = i3;
        ly0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!pl.Q1() && !pl.u1(S)) {
            ly0VarArr[0].U(S);
        }
        jw4Var.setPaused(false);
        ly0VarArr[0].show();
        ly0VarArr[0].n(new yma((Object) jw4Var, (byte) 21));
    }

    public static aba j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, yjc yjcVar, hvb hvbVar) {
        xj xjVar = xj.a;
        aba abaVar = new aba(context, hvbVar, i, tL_starGiftUnique == null ? wj.h(kh7.s1(i).n4.o.f(), xjVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(xj.b) : tL_starGiftUnique.getResellAmount(xjVar), new xx9(yjcVar, r8, (byte) 13));
        aba[] abaVarArr = {abaVar};
        abaVar.show();
        return abaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final yjc yjcVar, hvb hvbVar) {
        ly0[] ly0VarArr;
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        b61 b61Var = null;
        textView.setText(ag6.M0(2131747406, null));
        textView.setTextSize(1, 20.0f);
        int i = lvb.G6;
        jwb.X(textView, i, hvbVar);
        linearLayout.addView(textView, j0f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        q08 q08Var = new q08(context, hvbVar);
        q08Var.setForceForceUseCenter(true);
        q08Var.setText(ag6.M0(2131747407, null));
        q08Var.setLeftPadding(pl.M(36.0f));
        jwb.X(editTextBoldCursor, i, hvbVar);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pl.M(16.0f);
        editTextBoldCursor.setPadding(pl.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        jwb.C(editTextBoldCursor, lvb.lg, hvbVar);
        jwb.l(editTextBoldCursor, 36, lvb.mg, hvbVar);
        editTextBoldCursor.setGravity(ag6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(q08Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, j0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, j0f.p(-1, -2, 1.0f, rt7.D1));
        q08Var.e(editTextBoldCursor);
        q08Var.addView(linearLayout2, j0f.e(-1, -2, 48));
        linearLayout.addView(q08Var, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        jwb.X(textView2, lvb.A6, null);
        q08Var.addView(textView2, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ya6 ya6Var = new ya6(context, null);
        ya6Var.setText(pl.F2(pl.P2(ag6.M0(2131747409, null), -1, 0, new yg1(context, (byte) 18), null), true));
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        linearLayout.addView(ya6Var, j0f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final b61 i2 = wub.i(24, hvbVar, context, true);
        i2.i(ag6.M0(j > 0 ? 2131747405 : 2131747411, null), false, true);
        linearLayout.addView(i2, j0f.o(-1, 48));
        if (j > 0 && z) {
            b61 i3 = wub.i(24, hvbVar, context, false);
            i3.i(ag6.M0(2131747410, null), false, false);
            linearLayout.addView(i3, j0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            b61Var = i3;
        }
        h.N = linearLayout;
        final ly0[] ly0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new x5b(editTextBoldCursor, q08Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c5b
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
                yjcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f5b(editTextBoldCursor2, ly0VarArr2, (byte) 1));
                return true;
            }
        });
        d5b d5bVar = new d5b(zArr, yjcVar, editTextBoldCursor, i2, ly0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(d5bVar);
        if (b61Var != null) {
            b61 b61Var2 = b61Var;
            d5b d5bVar2 = new d5b(zArr, yjcVar, b61Var2, editTextBoldCursor2, ly0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ly0VarArr = ly0VarArr2;
            b61Var2.setOnClickListener(d5bVar2);
        } else {
            ly0VarArr = ly0VarArr2;
        }
        ly0VarArr[0].F();
        ly0VarArr[0].setOnDismissListener(new jh4(editTextBoldCursor2, (byte) 3));
        ly0VarArr[0].show();
        e Q = LaunchActivity.Q();
        pl.f3(new f5b(ly0VarArr, editTextBoldCursor2), Q instanceof bw1 ? ((bw1) Q).ea() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0ff8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x103d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x108f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x10c9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x10ef  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10d6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x109b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0eaa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0a9d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0dbc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e77  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0eb1 A[LOOP:0: B:66:0x0e20->B:75:0x0eb1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0ebd A[EDGE_INSN: B:76:0x0ebd->B:77:0x0ebd BREAK  A[LOOP:0: B:66:0x0e20->B:75:0x0eb1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0f3a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f4d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0f50  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f60  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0fc2  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ly0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final hvb hvbVar) {
        ly0 ly0Var;
        ly0[] ly0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        hvb hvbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        lr5 lr5Var;
        lr5 c;
        int i3;
        final ly0[] ly0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        TL_stars.StarsTransaction starsTransaction3;
        ViewGroup viewGroup;
        hvb hvbVar3;
        CharSequence charSequence;
        Context context3;
        int i5;
        boolean z7;
        rqb rqbVar;
        rqb rqbVar2;
        rqb rqbVar3;
        rqb rqbVar4;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        ly0[] ly0VarArr3;
        TL_stars.StarGift starGift2;
        ?? r3;
        e S;
        CharSequence charSequence2;
        int i6;
        int i7;
        lr5 lr5Var2;
        lr5 c2;
        hvb hvbVar4;
        final ly0[] ly0VarArr4;
        rqb rqbVar5;
        ly0[] ly0VarArr5;
        rqb rqbVar6;
        final int i8;
        final ly0[] ly0VarArr6;
        rqb rqbVar7;
        int i9;
        long j4;
        rqb rqbVar8;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction4;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z8 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i10 = starsTransaction.flags;
        boolean z9 = (i10 & TLObject.FLAG_13) != 0;
        boolean z10 = ((131072 & i10) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z11 = (z10 || (i10 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        ly0 ly0Var2 = new ly0(hvbVar, context, false, false);
        ly0Var2.F();
        ly0[] ly0VarArr7 = new ly0[1];
        final LinearLayout i11 = io9.i(context, 1);
        i11.setPadding(0, pl.M((z9 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, pl.M(8.0f));
        i11.setClipChildren(false);
        i11.setClipToPadding(false);
        boolean z12 = z10;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                cm cmVar = new cm(pl.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z9;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                ly0VarArr = ly0VarArr7;
                ly0Var = ly0Var2;
                p5b p5bVar = new p5b(context, matrix, radialGradient, paint, cmVar);
                cmVar.l(p5bVar);
                cmVar.i(stargiftattributepattern.document, false);
                p5bVar.setOrientation(1);
                bf0 bf0Var = new bf0(context);
                f1(bf0Var.getImageReceiver(), starsTransaction.stargift, rt7.p2);
                p5bVar.addView(bf0Var, j0f.t(rt7.p2, rt7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    x6f.a(bf0Var);
                    bf0Var.setOnClickListener(new ie((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = n8f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                p5bVar.addView(b, j0f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = n8f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(ag6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                p5bVar.addView(b2, j0f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = n8f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, ag6.L0(2131744628));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, ag6.L0(2131744708));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, ag6.L0(2131744651));
                }
                b3.setText(spannableStringBuilder);
                p5bVar.addView(b3, j0f.t(-2, -2, 17, 0, 11, 0, 17));
                i11.addView(p5bVar, j0f.o(-1, -2));
                hvbVar2 = hvbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i11;
                z3 = z8;
                z4 = z11;
                ly0VarArr2 = ly0VarArr;
                rqb rqbVar9 = new rqb(context2, hvbVar2);
                starGift = starsTransaction2.stargift;
                byte b4 = 16;
                byte b5 = 5;
                if (starGift != null) {
                    starsTransaction3 = starsTransaction2;
                    hvb hvbVar5 = hvbVar2;
                    ViewGroup viewGroup3 = linearLayout;
                    ly0[] ly0VarArr8 = ly0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction3.peer;
                    if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n = uh3.n(starsTransactionPeer2.peer);
                        if (starsTransaction3.paid_message) {
                            rqbVar9.o(ag6.L0(positive ? 2131750144 : 2131749874), i, n, new w4b(ly0VarArr8, n, (byte) 0));
                            if (starsTransaction3.starref_amount != null && starsTransaction3.starref_commission_permille > 0) {
                                rqbVar9.e(b1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ag6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsTransaction3.amount.toDouble())), ',')), 0.8f, null), ag6.L0(2131744548));
                            }
                            rqbVar3 = rqbVar9;
                            ly0VarArr2 = ly0VarArr8;
                            viewGroup = viewGroup3;
                            hvbVar3 = hvbVar5;
                            charSequence = " ";
                            context3 = context;
                        } else if (z12) {
                            long n2 = uh3.n(starsTransaction3.starref_peer);
                            rqbVar9.j(ag6.L0(2131744828), ag6.L0(2131744827), new w4b(ly0VarArr8, j, (byte) 1));
                            rqbVar9.o(ag6.L0(2131744831), i, n2, new w4b(ly0VarArr8, n2, (byte) 2));
                            rqbVar9.o(ag6.L0(2131744826), i, n, new w4b(ly0VarArr8, n, (byte) 3));
                            rqbVar9.e(cc.J0(starsTransaction3.starref_commission_permille), ag6.L0(2131744830));
                            context3 = context;
                            hvbVar3 = hvbVar;
                            rqbVar3 = rqbVar9;
                            ly0VarArr2 = ly0VarArr8;
                            viewGroup = viewGroup3;
                            charSequence = " ";
                        } else {
                            final byte b6 = 2;
                            if (z4) {
                                hvbVar3 = hvbVar;
                                viewGroup = viewGroup3;
                                charSequence = " ";
                                ly0VarArr2 = ly0VarArr8;
                                rqbVar9.j(ag6.L0(2131744828), ag6.L0(2131744827), new xd2(i, context, j, n, ly0VarArr2, hvbVar3, (byte) 7));
                                rqbVar9.o(ag6.L0(2131744829), i, n, new w4b(ly0VarArr2, n, (byte) 4));
                                context3 = context;
                                rqbVar3 = rqbVar9;
                            } else {
                                hvbVar3 = hvbVar;
                                ly0VarArr2 = ly0VarArr8;
                                viewGroup = viewGroup3;
                                charSequence = " ";
                                if (z2) {
                                    rqbVar9.o(ag6.L0(2131744806), i, n, new v4b(ly0VarArr2, starsTransaction3, n, (byte) 1));
                                    rqbVar9.o(ag6.L0(2131744805), i, nic.h(i).e(), new Runnable() { // from class: u4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            int i12 = i;
                                            ly0[] ly0VarArr9 = ly0VarArr2;
                                            switch (b7) {
                                                case 0:
                                                    ly0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", nic.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ly0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", nic.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ly0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", nic.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    rqbVar9.j(ag6.L0(2131744804), ag6.L0(2131744803), new v4b(ly0VarArr2, starsTransaction, n, (byte) 2));
                                    rqbVar9.e(J0(starsTransaction3.amount), ag6.L0(2131744807));
                                    context3 = context;
                                    i5 = i;
                                    rqbVar2 = rqbVar9;
                                } else if (!starsTransaction3.subscription || z) {
                                    if (starsTransaction3.premium_gift) {
                                        final byte b7 = 1;
                                        rqbVar9.o(ag6.L0(2131749874), i, n, new Runnable() { // from class: y4b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b8 = b7;
                                                Context context4 = context;
                                                long j6 = n;
                                                ly0[] ly0VarArr9 = ly0VarArr2;
                                                switch (b8) {
                                                    case 0:
                                                        ly0VarArr9[0].dismiss();
                                                        if (!bjc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(bw1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l11.u(context4, ag6.M0(2131744522, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ly0VarArr9[0].dismiss();
                                                        if (!bjc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(bw1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l11.u(context4, ag6.M0(2131744522, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ly0VarArr9[0].dismiss();
                                                        if (!bjc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(bw1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l11.u(context4, ag6.M0(2131744522, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        rqbVar = rqbVar9;
                                        rqbVar.e(ag6.I(starsTransaction3.premium_gift_months, "Months"), ag6.L0(2131744532));
                                    } else {
                                        rqbVar = rqbVar9;
                                        if (!starsTransaction3.posts_search) {
                                            String L02 = ag6.L0(2131744531);
                                            final byte b8 = 2;
                                            Runnable runnable = new Runnable() { // from class: y4b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b82 = b8;
                                                    Context context4 = context;
                                                    long j6 = n;
                                                    ly0[] ly0VarArr9 = ly0VarArr2;
                                                    switch (b82) {
                                                        case 0:
                                                            ly0VarArr9[0].dismiss();
                                                            if (!bjc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(bw1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l11.u(context4, ag6.M0(2131744522, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ly0VarArr9[0].dismiss();
                                                            if (!bjc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(bw1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l11.u(context4, ag6.M0(2131744522, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ly0VarArr9[0].dismiss();
                                                            if (!bjc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(bw1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l11.u(context4, ag6.M0(2131744522, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            ly0VarArr2 = ly0VarArr2;
                                            context3 = context;
                                            rqbVar.o(L02, i, n, runnable);
                                            rqbVar2 = rqbVar;
                                            i5 = i;
                                        }
                                    }
                                    context3 = context;
                                    i5 = i;
                                    rqbVar2 = rqbVar;
                                    ly0VarArr2 = ly0VarArr2;
                                } else {
                                    final byte b9 = 0;
                                    rqbVar9.o(ag6.L0(2131744760), i, n, new Runnable() { // from class: y4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b9;
                                            Context context4 = context;
                                            long j6 = n;
                                            ly0[] ly0VarArr9 = ly0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    ly0VarArr9[0].dismiss();
                                                    if (!bjc.C(j6)) {
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            S2.presentFragment(bw1.ga(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        l11.u(context4, ag6.M0(2131744522, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ly0VarArr9[0].dismiss();
                                                    if (!bjc.C(j6)) {
                                                        e S3 = LaunchActivity.S();
                                                        if (S3 != null) {
                                                            S3.presentFragment(bw1.ga(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        l11.u(context4, ag6.M0(2131744522, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ly0VarArr9[0].dismiss();
                                                    if (!bjc.C(j6)) {
                                                        e S4 = LaunchActivity.S();
                                                        if (S4 != null) {
                                                            S4.presentFragment(bw1.ga(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        l11.u(context4, ag6.M0(2131744522, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    context3 = context;
                                    rqbVar3 = rqbVar9;
                                    ly0VarArr2 = ly0VarArr2;
                                }
                                z7 = z3;
                                rqbVar4 = rqbVar2;
                            }
                        }
                        i5 = i;
                        rqbVar2 = rqbVar3;
                        z7 = z3;
                        rqbVar4 = rqbVar2;
                    } else {
                        rqb rqbVar10 = rqbVar9;
                        ly0VarArr2 = ly0VarArr8;
                        viewGroup = viewGroup3;
                        hvbVar3 = hvbVar5;
                        charSequence = " ";
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                rqbVar10.e(ag6.L0(2131754216), ag6.L0(2131744529));
                                rqbVar4 = rqbVar10;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                rqbVar10.e(ag6.L0(2131746893), ag6.L0(2131744529));
                                rqbVar4 = rqbVar10;
                            } else {
                                rqbVar4 = rqbVar10;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    rqbVar10.e(ag6.L0(2131744559), ag6.L0(2131744529));
                                    rqbVar4 = rqbVar10;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            ya6 ya6Var = new ya6(context3, hvbVar3);
                            ya6Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
                            ya6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i12 = lvb.Xc;
                            jwb.X(ya6Var, i12, hvbVar3);
                            jwb.G(ya6Var, i12, hvbVar3);
                            ya6Var.setTextSize(1, 14.0f);
                            ya6Var.setSingleLine(true);
                            ya6Var.setDisablePaddingsOffsetY(true);
                            ed0 ed0Var = new ed0(24.0f, i5, ya6Var);
                            String L03 = ag6.L0(z3 ? 2131744526 : 2131744523);
                            qo2 a = m6b.a(24, "fragment");
                            int M = pl.M(16.0f);
                            int M2 = pl.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            ed0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L03));
                            spannableStringBuilder2.setSpan(ed0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new r5b(ly0VarArr2, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            ya6Var.setText(spannableStringBuilder2);
                            rqbVar10.m(ya6Var, ag6.L0(2131744531));
                            rqbVar4 = rqbVar10;
                        } else {
                            z7 = z3;
                            rqbVar10.e(ag6.L0(2131750473), ag6.L0(2131744529));
                            rqbVar4 = rqbVar10;
                        }
                    }
                } else if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        x51 x51Var = (x51) ((oqb) rqbVar9.e(ag6.L0(2131744818), ag6.L0(2131744825)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        Context context4 = context2;
                        viewGroup2 = linearLayout;
                        starsTransaction4 = starsTransaction;
                        o4b.t(i).J(tL_inputSavedStarGiftUser, new qq2((Object) x51Var, i, (Object) context4, (Object) hvbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n3 = uh3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        rqbVar9.o(ag6.L0(2131744808), i, n3, new w4b(ly0VarArr2, n3, b5));
                        hvbVar3 = hvbVar;
                        rqbVar4 = rqbVar9;
                        i5 = i;
                        starsTransaction3 = starsTransaction4;
                        viewGroup = viewGroup2;
                        charSequence = " ";
                        z7 = z3;
                        context3 = context;
                    } else {
                        i5 = i;
                        hvbVar3 = hvbVar;
                        rqbVar7 = rqbVar9;
                        starsTransaction3 = starsTransaction4;
                        viewGroup = viewGroup2;
                        charSequence = " ";
                        z7 = z3;
                        context3 = context;
                        rqbVar4 = rqbVar7;
                    }
                } else {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    Context context5 = context2;
                    ViewGroup viewGroup4 = linearLayout;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str = starGift.slug;
                        if (TextUtils.isEmpty(str)) {
                            i9 = 2131750144;
                        } else {
                            String L04 = ag6.L0(2131750143);
                            StringBuilder sb = new StringBuilder();
                            i9 = 2131750144;
                            sb.append(starsTransaction5.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction5.stargift.num);
                            rqbVar9.j(L04, sb.toString(), new a69(context5, i, str, b4));
                        }
                        final long e = nic.h(i).e();
                        long n4 = uh3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction5.peer).peer);
                        if (!starsTransaction5.offer) {
                            if (starsTransaction5.stargift_resale) {
                                if (negative) {
                                    rqbVar9.e(ag6.L0(starsTransaction5.refund ? 2131744820 : 2131744822), ag6.L0(2131744825));
                                } else {
                                    rqbVar9.e(ag6.L0(starsTransaction5.refund ? 2131744822 : 2131744820), ag6.L0(2131744825));
                                    j4 = e;
                                }
                            } else if (starsTransaction5.stargift_drop_original_details) {
                                rqbVar9.e(ag6.L0(2131744821), ag6.L0(2131744825));
                                n4 = e;
                                j4 = n4;
                            } else {
                                rqbVar9.e(ag6.L0(2131744819), ag6.L0(2131744825));
                            }
                            j4 = n4;
                            n4 = e;
                        } else if (negative) {
                            rqbVar9.e(ag6.L0(starsTransaction5.refund ? 2131744820 : 2131744824), ag6.L0(2131744825));
                            j4 = n4;
                            n4 = e;
                        } else {
                            rqbVar9.e(ag6.L0(starsTransaction5.refund ? 2131744823 : 2131744820), ag6.L0(2131744825));
                            j4 = e;
                        }
                        if (n4 != e) {
                            ly0VarArr4 = ly0VarArr2;
                            final byte b10 = 0;
                            final long j6 = n4;
                            hvbVar4 = hvbVar;
                            j5 = e;
                            rqbVar8 = rqbVar9;
                            rqbVar8.o(ag6.L0(i9), i, j6, new Runnable() { // from class: b5b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    long j7 = e;
                                    long j8 = j6;
                                    ly0[] ly0VarArr9 = ly0VarArr4;
                                    switch (b11) {
                                        case 0:
                                            ly0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = wx6.k(j8, "user_id");
                                                if (j8 == j7) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            ly0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = wx6.k(j8, "user_id");
                                                if (j8 == j7) {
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
                            hvbVar4 = hvbVar;
                            rqbVar8 = rqbVar9;
                            ly0VarArr4 = ly0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j7 = j5;
                            final byte b11 = 1;
                            final long j8 = j4;
                            final ly0[] ly0VarArr9 = ly0VarArr4;
                            rqbVar8.o(ag6.L0(2131749874), i, j8, new Runnable() { // from class: b5b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    long j72 = j7;
                                    long j82 = j8;
                                    ly0[] ly0VarArr92 = ly0VarArr9;
                                    switch (b112) {
                                        case 0:
                                            ly0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = wx6.k(j82, "user_id");
                                                if (j82 == j72) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            ly0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = wx6.k(j82, "user_id");
                                                if (j82 == j72) {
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
                        rqbVar5 = rqbVar8;
                        if ((n4 == e || starsTransaction5.stargift_resale) && (starsAmount = starsTransaction5.starref_amount) != null && starsTransaction5.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction5.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction5.amount.amount + starsTransaction5.starref_amount.amount;
                                no2[] no2VarArr = new no2[1];
                                rqbVar5.e(a1(starsTransaction5.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), no2VarArr), ag6.L0(2131744548));
                                no2 no2Var = no2VarArr[0];
                                if (no2Var != null) {
                                    no2Var.y = lvb.v0(lvb.Fi, hvbVar4);
                                }
                            } else {
                                rqbVar5.e(b1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ag6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), ag6.L0(2131744548));
                            }
                        }
                    } else {
                        hvbVar4 = hvbVar;
                        ly0VarArr4 = ly0VarArr2;
                        rqbVar5 = rqbVar9;
                        if (!starsTransaction5.refund) {
                            long e2 = j == 0 ? nic.h(i).e() : j;
                            final long n5 = uh3.n(starsTransaction5.peer.peer);
                            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(n5));
                            if (positive) {
                                if (n5 != e2) {
                                    String L05 = ag6.L0(2131744806);
                                    Runnable v4bVar = new v4b(ly0VarArr4, starsTransaction5, n5, (byte) 4);
                                    String L06 = (X1 == null || bjc.z(X1) || bjc.b(n5)) ? null : ag6.L0(2131750235);
                                    final byte b12 = 0;
                                    i8 = i;
                                    Runnable runnable2 = new Runnable() { // from class: t4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b13 = b12;
                                            ly0[] ly0VarArr10 = ly0VarArr4;
                                            switch (b13) {
                                                case 0:
                                                    ly0 ly0Var3 = ly0VarArr10[0];
                                                    Objects.requireNonNull(ly0Var3);
                                                    new q15(context, i8, n5, null, new pw9(ly0Var3, (byte) 10)).show();
                                                    break;
                                                default:
                                                    ly0 ly0Var4 = ly0VarArr10[0];
                                                    Objects.requireNonNull(ly0Var4);
                                                    new q15(context, i8, n5, null, new pw9(ly0Var4, (byte) 10)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    rqbVar6 = rqbVar5;
                                    ly0VarArr6 = ly0VarArr4;
                                    rqbVar6.n(L05, i8, n5, v4bVar, L06, runnable2);
                                } else {
                                    i8 = i;
                                    rqbVar6 = rqbVar5;
                                    ly0VarArr6 = ly0VarArr4;
                                }
                                final byte b13 = 0;
                                rqbVar6.o(ag6.L0(2131744805), i8, e2, new Runnable() { // from class: u4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b13;
                                        int i122 = i8;
                                        ly0[] ly0VarArr92 = ly0VarArr6;
                                        switch (b72) {
                                            case 0:
                                                ly0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", nic.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                ly0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", nic.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ly0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", nic.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ly0VarArr5 = ly0VarArr6;
                                starsTransaction3 = starsTransaction;
                            } else {
                                long j9 = e2;
                                if (n5 != j9) {
                                    final byte b14 = 1;
                                    rqbVar5.o(ag6.L0(2131744806), i, j9, new Runnable() { // from class: u4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b14;
                                            int i122 = i;
                                            ly0[] ly0VarArr92 = ly0VarArr4;
                                            switch (b72) {
                                                case 0:
                                                    ly0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", nic.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ly0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", nic.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ly0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", nic.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L07 = ag6.L0(2131744805);
                                Runnable v4bVar2 = new v4b(ly0VarArr4, starsTransaction, n5, (byte) 0);
                                starsTransaction3 = starsTransaction;
                                String L08 = (X1 == null || bjc.z(X1) || bjc.b(n5)) ? null : ag6.L0(2131750235);
                                final byte b15 = 1;
                                Runnable runnable3 = new Runnable() { // from class: t4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b15;
                                        ly0[] ly0VarArr10 = ly0VarArr4;
                                        switch (b132) {
                                            case 0:
                                                ly0 ly0Var3 = ly0VarArr10[0];
                                                Objects.requireNonNull(ly0Var3);
                                                new q15(context, i, n5, null, new pw9(ly0Var3, (byte) 10)).show();
                                                break;
                                            default:
                                                ly0 ly0Var4 = ly0VarArr10[0];
                                                Objects.requireNonNull(ly0Var4);
                                                new q15(context, i, n5, null, new pw9(ly0Var4, (byte) 10)).show();
                                                break;
                                        }
                                    }
                                };
                                ly0VarArr5 = ly0VarArr4;
                                rqbVar6 = rqbVar5;
                                rqbVar6.n(L07, i, n5, v4bVar2, L08, runnable3);
                            }
                            rqbVar4 = rqbVar6;
                            ly0VarArr2 = ly0VarArr5;
                            viewGroup = viewGroup4;
                            hvbVar3 = hvbVar4;
                            charSequence = " ";
                            z7 = z3;
                            context3 = context;
                            i5 = i;
                        }
                    }
                    i5 = i;
                    rqbVar7 = rqbVar5;
                    starsTransaction3 = starsTransaction5;
                    viewGroup = viewGroup4;
                    hvbVar3 = hvbVar4;
                    charSequence = " ";
                    z7 = z3;
                    ly0VarArr2 = ly0VarArr4;
                    context3 = context;
                    rqbVar4 = rqbVar7;
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) || (starsTransaction3.flags & 256) == 0) {
                    ly0VarArr3 = ly0VarArr2;
                } else {
                    long n6 = uh3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    ly0[] ly0VarArr10 = ly0VarArr2;
                    TLRPC.Chat M0 = kh7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        ya6 ya6Var2 = new ya6(context3, hvbVar3);
                        ya6Var2.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
                        ya6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = lvb.Xc;
                        jwb.X(ya6Var2, i13, hvbVar3);
                        jwb.G(ya6Var2, i13, hvbVar3);
                        ya6Var2.setTextSize(1, 14.0f);
                        ya6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i15);
                                int i16 = i15 + 1;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                int i17 = size;
                                tr5 tr5Var = new tr5(24.0f, i5, ya6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i14;
                                    i7 = i16;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        lr5Var2 = null;
                                        if (lr5Var2 == null) {
                                            tr5Var.a(6.0f);
                                            tr5Var.b.d0(lr5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(tr5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i14 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i14 = i6;
                                        }
                                        if (i14 < 3) {
                                            break;
                                        }
                                        size = i17;
                                        i15 = i7;
                                        charSequence = charSequence2;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = lr5.c(ze4.w(pl.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i14;
                                    i7 = i16;
                                    c2 = lr5.i(ze4.w(pl.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                lr5Var2 = c2;
                                if (lr5Var2 == null) {
                                }
                                if (i14 < 3) {
                                }
                            }
                        }
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = ne2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            wx6.v(sb2, kh7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        ly0VarArr3 = ly0VarArr10;
                        v4b v4bVar3 = new v4b(ly0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new s5b(v4bVar3), length, spannableStringBuilder3.length(), 33);
                        ya6Var2.setSingleLine(true);
                        ya6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        ya6Var2.setText(spannableStringBuilder3);
                        ya6Var2.setOnClickListener(new dya(v4bVar3, (byte) 5));
                        rqbVar4.m(ya6Var2, ag6.L0(starsTransaction3.reaction ? 2131744540 : 2131744541));
                    } else {
                        ly0VarArr3 = ly0VarArr10;
                    }
                }
                if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                    String L09 = ag6.L0(2131744546);
                    String str2 = starsTransaction3.id;
                    rqbVar4.l(L09, str2, str2.length() <= 25 ? 9 : 10, new pza((Object) ly0VarArr3, (Object) hvbVar3, (byte) 13));
                }
                if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                    rqbVar4.e(ag6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ag6.L0(2131744552));
                }
                rqbVar4.e(ag6.Z(2131742282, ag6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ag6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ag6.L0(2131744558));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                    if (starGift2.limited) {
                        C0(rqbVar4, i5, starGift2, hvbVar3);
                    }
                    if (!TextUtils.isEmpty(starsTransaction3.description)) {
                        rqbVar4.b(new SpannableStringBuilder(starsTransaction3.description));
                    }
                }
                ViewGroup viewGroup5 = viewGroup;
                viewGroup5.addView(rqbVar4, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                    rqbVar4.e(ag6.Z(2131742282, ag6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), ag6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), ag6.L0(2131744527));
                }
                if (!z7) {
                    ya6 ya6Var3 = new ya6(context3, hvbVar3);
                    jwb.X(ya6Var3, lvb.z6, hvbVar3);
                    jwb.G(ya6Var3, lvb.Xc, hvbVar3);
                    ya6Var3.setTextSize(1, 14.0f);
                    ya6Var3.setText(pl.R2(ag6.L0(2131744524), new yg1(context3, (byte) 16)));
                    ya6Var3.setGravity(17);
                    viewGroup5.addView(ya6Var3, j0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                }
                b61 b61Var = new b61(context3, hvbVar3);
                b61Var.f();
                if ((starsTransaction3.flags & 32) == 0) {
                    r3 = 0;
                    b61Var.h(ag6.L0(2131744520), false);
                } else {
                    r3 = 0;
                    b61Var.h(ag6.L0(2131747505), false);
                }
                viewGroup5.addView(b61Var, j0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ly0 ly0Var3 = ly0Var;
                ly0Var3.N = viewGroup5;
                ly0VarArr3[r3] = ly0Var3;
                ly0Var3.R0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                    b61Var.setOnClickListener(new o39(context3, starsTransaction3, (byte) 23));
                } else {
                    b61Var.setOnClickListener(new g5(ly0VarArr3, (byte) 4));
                }
                ly0VarArr3[0].F();
                S = LaunchActivity.S();
                if (!pl.Q1() && !pl.u1(S)) {
                    ly0VarArr3[0].U(S);
                }
                ly0VarArr3[0].show();
                return ly0VarArr3[0];
            }
        }
        ly0Var = ly0Var2;
        ly0VarArr = ly0VarArr7;
        z2 = z9;
        final bf0 bf0Var2 = new bf0(context);
        if (starsTransaction.premium_gift) {
            g1(bf0Var2, bf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i11.addView(bf0Var2, j0f.t(rt7.p2, rt7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            qo2 a2 = aga.a(100, "search");
            int M3 = pl.M(40.0f);
            int M4 = pl.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            bf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i11;
                    z3 = z8;
                    z4 = z11;
                    z5 = z;
                    j2 = j;
                    hvbVar2 = hvbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(bf0Var2, bf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(bf0Var2, bf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(bf0Var2, j0f.t(rt7.p2, rt7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i11;
                    z5 = z;
                    j2 = j;
                    hvbVar2 = hvbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            bf0Var2.setRoundRadius(pl.M(50.0f));
                            z4 = z11;
                            bf0Var2.q(lr5.p(q5d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z8;
                        } else {
                            z4 = z11;
                            bf0Var2.setRoundRadius(pl.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z8;
                                j3 = j2;
                                pc0 pc0Var = new pc0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = kh7.s1(i2).X1(Long.valueOf(j3));
                                    pc0Var.n(X12);
                                    bf0Var2.g(X12, pc0Var);
                                } else {
                                    TLRPC.Chat M02 = kh7.s1(i2).M0(Long.valueOf(-j3));
                                    pc0Var.l(M02);
                                    bf0Var2.g(M02, pc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z8;
                            j3 = uh3.n(peer);
                            pc0 pc0Var2 = new pc0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(bf0Var2, j0f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z8;
                        z4 = z11;
                        qo2 a3 = aga.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = pl.M(40.0f);
                        int M6 = pl.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        bf0Var2.setImageDrawable(a3);
                    }
                } else {
                    bf0Var2.setRoundRadius(pl.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = lr5.i(ze4.w(pl.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = lr5.c(ze4.w(pl.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        lr5Var = null;
                        bf0Var2.k(lr5Var, "100_100", null, null, null, 0);
                        i11.addView(bf0Var2, j0f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: x4b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z13 = z;
                                TL_stars.StarsTransaction starsTransaction6 = starsTransaction;
                                long n7 = z13 ? j : uh3.n(starsTransaction6.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i18 = 0; i18 < starsTransaction6.extended_media.size(); i18++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction6.extended_media.get(i18);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction6.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j10 = -n7;
                                    tL_peerChannel.channel_id = j10;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j10;
                                    tL_message.date = starsTransaction6.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new e97(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), hvbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new q5b(bf0Var2, i11, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        hvbVar2 = hvbVar;
                        i2 = i;
                        linearLayout = i11;
                        j2 = j;
                        bf0Var2.setOnClickListener(onClickListener);
                        z3 = z8;
                        z4 = z11;
                    }
                    lr5Var = c;
                    bf0Var2.k(lr5Var, "100_100", null, null, null, 0);
                    i11.addView(bf0Var2, j0f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: x4b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z13 = z;
                            TL_stars.StarsTransaction starsTransaction6 = starsTransaction;
                            long n7 = z13 ? j : uh3.n(starsTransaction6.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < starsTransaction6.extended_media.size(); i18++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction6.extended_media.get(i18);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction6.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j10 = -n7;
                                tL_peerChannel.channel_id = j10;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j10;
                                tL_message.date = starsTransaction6.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new e97(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), hvbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new q5b(bf0Var2, i11, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    hvbVar2 = hvbVar;
                    i2 = i;
                    linearLayout = i11;
                    j2 = j;
                    bf0Var2.setOnClickListener(onClickListener2);
                    z3 = z8;
                    z4 = z11;
                }
                TextView textView = new TextView(context2);
                i3 = lvb.j5;
                tg4.x(textView, i3, hvbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z5, starsTransaction2));
                TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(pl.o());
                m.setGravity(17);
                jwb.X(m, !positive ? lvb.lk : lvb.nk, hvbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, ag6.L0(2131744628));
                } else if (starsTransaction2.failed) {
                    jwb.X(m, lvb.nk, hvbVar2);
                    D0(spannableStringBuilder4, m, ag6.L0(2131744708));
                } else if (starsTransaction2.pending) {
                    jwb.X(m, lvb.pk, hvbVar2);
                    D0(spannableStringBuilder4, m, ag6.L0(2131744651));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, j0f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    ya6 ya6Var4 = new ya6(context2);
                    jwb.X(ya6Var4, i3, hvbVar2);
                    ya6Var4.setTextSize(1, 14.0f);
                    ya6Var4.setGravity(17);
                    jwb.G(ya6Var4, lvb.Xc, hvbVar2);
                    ya6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) pl.U2(ag6.Z(2131744538, cc.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == nic.h(i2).e() || ne2.w(2, kh7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) pl.F2(pl.R2(ag6.L0(2131744537).replace(' ', (char) 160), new ym0(j2, i2, (byte) 3)), true));
                    }
                    ya6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(ya6Var4, j0f.t(-1, -2, 17, 36, 0, 36, 4));
                    ly0VarArr2 = ly0VarArr;
                    rqb rqbVar92 = new rqb(context2, hvbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b42 = 16;
                    byte b52 = 5;
                    if (starGift != null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    ly0VarArr3 = ly0VarArr2;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    rqbVar4.e(ag6.Z(2131742282, ag6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ag6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ag6.L0(2131744558));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup52 = viewGroup;
                    viewGroup52.addView(rqbVar4, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z7) {
                    }
                    b61 b61Var2 = new b61(context3, hvbVar3);
                    b61Var2.f();
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    viewGroup52.addView(b61Var2, j0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    ly0 ly0Var32 = ly0Var;
                    ly0Var32.N = viewGroup52;
                    ly0VarArr3[r3] = ly0Var32;
                    ly0Var32.R0 = r3;
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    ly0VarArr3[0].F();
                    S = LaunchActivity.S();
                    if (!pl.Q1()) {
                    }
                    ly0VarArr3[0].show();
                    return ly0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User X13 = starsTransaction2.sent_by == null ? null : kh7.s1(i2).X1(Long.valueOf(uh3.n(starsTransaction2.sent_by)));
                    TLRPC.User X14 = starsTransaction2.sent_by == null ? null : kh7.s1(i2).X1(Long.valueOf(uh3.n(starsTransaction2.received_by)));
                    boolean D = bjc.D(X13);
                    if (D) {
                        jwb.X(m, lvb.G6, hvbVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    ya6 ya6Var5 = new ya6(context2);
                    jwb.X(ya6Var5, i3, hvbVar2);
                    ya6Var5.setTextSize(i4, 16.0f);
                    ya6Var5.setGravity(17);
                    jwb.G(ya6Var5, lvb.Xc, hvbVar2);
                    ya6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = bjc.l(X14);
                        L0 = ag6.Z(2131754624, objArr);
                    } else {
                        L0 = ag6.L0(2131754623);
                    }
                    ly0VarArr2 = ly0VarArr;
                    ya6Var5.setText(TextUtils.concat(pl.U2(L0), " ", pl.F2(pl.R2(ag6.L0(2131749371).replace(' ', (char) 160), new a5b(context2, ly0VarArr2)), true)));
                    linearLayout.addView(ya6Var5, j0f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    ly0VarArr2 = ly0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        jwb.X(textView2, i3, hvbVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, j0f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                rqb rqbVar922 = new rqb(context2, hvbVar2);
                starGift = starsTransaction2.stargift;
                byte b422 = 16;
                byte b522 = 5;
                if (starGift != null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                }
                ly0VarArr3 = ly0VarArr2;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L092 = ag6.L0(2131744546);
                    String str22 = starsTransaction3.id;
                    rqbVar4.l(L092, str22, str22.length() <= 25 ? 9 : 10, new pza((Object) ly0VarArr3, (Object) hvbVar3, (byte) 13));
                }
                if (starsTransaction3.floodskip) {
                    rqbVar4.e(ag6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ag6.L0(2131744552));
                }
                rqbVar4.e(ag6.Z(2131742282, ag6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ag6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ag6.L0(2131744558));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup522 = viewGroup;
                viewGroup522.addView(rqbVar4, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z7) {
                }
                b61 b61Var22 = new b61(context3, hvbVar3);
                b61Var22.f();
                if ((starsTransaction3.flags & 32) == 0) {
                }
                viewGroup522.addView(b61Var22, j0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ly0 ly0Var322 = ly0Var;
                ly0Var322.N = viewGroup522;
                ly0VarArr3[r3] = ly0Var322;
                ly0Var322.R0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                }
                ly0VarArr3[0].F();
                S = LaunchActivity.S();
                if (!pl.Q1()) {
                    ly0VarArr3[0].U(S);
                }
                ly0VarArr3[0].show();
                return ly0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                bf0Var2.setImageDrawable(new r1b(bf0Var2, starsTransaction.stargift, 94, 0.44f));
                i11.addView(bf0Var2, j0f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(bf0Var2.getImageReceiver(), starsTransaction.stargift, rt7.p2);
                i11.addView(bf0Var2, j0f.t(rt7.p2, rt7.p2, 17, 0, -8, 0, 10));
            }
        }
        hvbVar2 = hvbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i11;
        z3 = z8;
        z4 = z11;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = lvb.j5;
        tg4.x(textView3, i3, hvbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z5, starsTransaction2));
        TextView m2 = xq8.m(linearLayout, textView3, j0f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(pl.o());
        m2.setGravity(17);
        jwb.X(m2, !positive ? lvb.lk : lvb.nk, hvbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, j0f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        ly0VarArr2 = ly0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            jwb.X(textView22, i3, hvbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, j0f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        rqb rqbVar9222 = new rqb(context2, hvbVar2);
        starGift = starsTransaction2.stargift;
        byte b4222 = 16;
        byte b5222 = 5;
        if (starGift != null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        ly0VarArr3 = ly0VarArr2;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        rqbVar4.e(ag6.Z(2131742282, ag6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ag6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ag6.L0(2131744558));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup5222 = viewGroup;
        viewGroup5222.addView(rqbVar4, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z7) {
        }
        b61 b61Var222 = new b61(context3, hvbVar3);
        b61Var222.f();
        if ((starsTransaction3.flags & 32) == 0) {
        }
        viewGroup5222.addView(b61Var222, j0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        ly0 ly0Var3222 = ly0Var;
        ly0Var3222.N = viewGroup5222;
        ly0VarArr3[r3] = ly0Var3222;
        ly0Var3222.R0 = r3;
        if ((starsTransaction3.flags & 32) == 0) {
        }
        ly0VarArr3[0].F();
        S = LaunchActivity.S();
        if (!pl.Q1()) {
        }
        ly0VarArr3[0].show();
        return ly0VarArr3[0];
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, hvb hvbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, hvbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, hvb hvbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = kh7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, hvbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        hlc c;
        if (z && (charSequence instanceof Spanned)) {
            for (no2 no2Var : (no2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), no2.class)) {
                Drawable drawable = no2Var.c;
                if (drawable != null && !(drawable instanceof hlc) && (c = hlc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(no2Var.c.getBounds());
                    no2Var.c = c;
                    no2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        td9 td9Var = this.c;
        if (td9Var == null || this.V == null || td9Var.getLayoutParams() == null) {
            return;
        }
        int y = a10.y(48.0f, this.c0, -pl.M(8.0f));
        int y2 = a10.y(48.0f, this.d0, -pl.M(8.0f));
        pl.x3(this.c, 0, y, 0, y2);
        td9 td9Var2 = this.c;
        int i = -y;
        td9Var2.setPadding(td9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, ahc ahcVar) {
        td9 td9Var;
        o1("FILL_BEFORE");
        tra traVar = this.V;
        boolean z = traVar != null && traVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o4b v = o4b.v(this.currentAccount, false);
        tb tbVar = (tb) super.o0(getParentActivity());
        rfc rfcVar = new rfc(-2);
        rfcVar.c = tbVar;
        arrayList.add(rfcVar);
        arrayList.add(rfc.k(this.j0));
        b61 b61Var = this.s0;
        if (b61Var != null) {
            b61Var.setVisibility(getMessagesController().n4.H2.f ? 0 : 8);
        }
        arrayList.add(rfc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(yb.i(-4, getThemedColor(lvb.lk), ua2.b0(ag6.M0(2131743362, null)), ag6.M0(2131743363, null)));
            arrayList.add(rfc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            cq1.p(2131744801, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = j6b.b;
                rfc L = rfc.L(j6b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(rfc.q(arrayList.size(), 33));
            } else if (!v.y) {
                rfc c = rfc.c(-3, R.drawable.arrow_more, ag6.M0(2131744800, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(rfc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(rfc.n(this.W, -2));
            if (z && (td9Var = this.c) != null) {
                td9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(rfc.m(this.h0));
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
        rfc G;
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
        final t5b t5bVar;
        final ly0[] ly0VarArr;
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
            o4b.v(this.currentAccount, false).r();
            t05.a1(true, ok0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            o4b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (kh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new oh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(e6b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                o4b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new xe7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(j6b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            hvb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            ly0 i8 = xq8.i(parentActivity, false, 1, resourceProvider);
            ly0[] ly0VarArr2 = new ly0[1];
            LinearLayout l = tg4.l(parentActivity, 1);
            l.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, j0f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            t5b t5bVar2 = new t5b(zArr3, ly0VarArr2);
            rt7.f(i7).a(t5bVar2, rt7.D3);
            long n = uh3.n(starsSubscription.peer);
            bf0 bf0Var = new bf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = kh7.s1(i7).X1(Long.valueOf(n));
                String r = bjc.r(X1);
                boolean v = bjc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = kh7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                bf0Var.setRoundRadius(pl.M(21.0f));
                zArr2 = zArr;
                bf0Var.q(lr5.p(q5d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                bf0Var.setRoundRadius(pl.M(50.0f));
                pc0 pc0Var = new pc0((hvb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = kh7.s1(i7).M0(Long.valueOf(-n));
                    pc0Var.p(M02);
                    bf0Var.g(M02, pc0Var);
                    frameLayout.addView(bf0Var, j0f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    jwb.x(frameLayout, drawable, lvb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, j0f.e(28, 28, 17));
                        imageView.setTranslationX(pl.M(34.0f));
                        imageView.setTranslationY(pl.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, j0f.e(28, 28, 17));
                        imageView2.setTranslationX(pl.M(34.0f));
                        imageView2.setTranslationY(pl.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    tg4.x(textView, lvb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(ag6.M0(2131744569, null));
                    }
                    l.addView(textView, j0f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    jwb.X(textView2, lvb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, ag6.a0(null, null, 2131744581, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, ag6.a0(null, null, 2131744581, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, j0f.t(-1, -2, 17, 20, 0, 20, 4));
                    rqb rqbVar = new rqb(parentActivity, resourceProvider);
                    ya6 ya6Var = new ya6(parentActivity, resourceProvider);
                    ya6Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
                    ya6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = lvb.Xc;
                    jwb.X(ya6Var, i10, resourceProvider);
                    jwb.G(ya6Var, i10, resourceProvider);
                    ya6Var.setTextSize(1, 14.0f);
                    ya6Var.setSingleLine(true);
                    ya6Var.setDisablePaddingsOffsetY(true);
                    ed0 ed0Var = new ed0(24.0f, i7, ya6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = kh7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || bjc.z(X12);
                        str4 = bjc.r(X12);
                        ed0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = kh7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        ed0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(ed0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new u5b(ly0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    ya6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        rqbVar.m(ya6Var, ag6.M0(i2 < 0 ? 2131744593 : z ? 2131744603 : 2131744608, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        rqbVar.g(ag6.M0(z ? 2131744601 : 2131744606, null), starsSubscription.title, null, null);
                    }
                    rqbVar.g(ag6.M0(2131744574, str3), ag6.a0(null, null, 2131742282, ag6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), ag6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744567;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744568 : 2131744566;
                    }
                    rqbVar.g(ag6.M0(i4, null), ag6.a0(null, null, 2131742282, ag6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), ag6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(rqbVar, j0f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    ya6 ya6Var2 = new ya6(activity2, resourceProvider);
                    int i11 = lvb.z6;
                    jwb.X(ya6Var2, i11, resourceProvider);
                    jwb.G(ya6Var2, i10, resourceProvider);
                    ya6Var2.setTextSize(1, 14.0f);
                    ya6Var2.setText(pl.P2(ag6.M0(2131744524, null), -1, 0, new n9(activity2, (byte) 5), null));
                    ya6Var2.setGravity(17);
                    l.addView(ya6Var2, j0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        t5bVar = t5bVar2;
                        ly0VarArr = ly0VarArr2;
                        i5 = i7;
                        ya6 ya6Var3 = new ya6(activity2, resourceProvider);
                        jwb.X(ya6Var3, i11, resourceProvider);
                        jwb.G(ya6Var3, i10, resourceProvider);
                        ya6Var3.setTextSize(1, 14.0f);
                        ya6Var3.setText(ag6.a0(null, null, 2131744583, ag6.u(starsSubscription.until_date, false)));
                        ya6Var3.setSingleLine(false);
                        ya6Var3.setMaxLines(4);
                        ya6Var3.setGravity(17);
                        l.addView(ya6Var3, j0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            b61 b61Var = new b61(resourceProvider, activity2, true);
                            b61Var.setRoundRadius(24);
                            r5 = 0;
                            b61Var.i(ag6.M0(2131744609, null), false, true);
                            l.addView(b61Var, j0f.o(-1, 48));
                            b61Var.setOnClickListener(new k83(b61Var, starsSubscription, i5, ly0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = l;
                            ly0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i5b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    rt7.f(i5).n(t5bVar, rt7.D3);
                                }
                            });
                            ly0VarArr[r5].F();
                            S = LaunchActivity.S();
                            if (!pl.Q1() && !pl.u1(S)) {
                                ly0VarArr[r5].U(S);
                            }
                            ly0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        ya6 ya6Var4 = new ya6(activity2, resourceProvider);
                        jwb.X(ya6Var4, i11, resourceProvider);
                        jwb.G(ya6Var4, i10, resourceProvider);
                        ya6Var4.setTextSize(1, 14.0f);
                        ya6Var4.setText(ag6.a0(null, null, z2 ? 2131744604 : 2131744579, ag6.u(starsSubscription.until_date, false)));
                        ya6Var4.setSingleLine(false);
                        ya6Var4.setMaxLines(4);
                        ya6Var4.setGravity(17);
                        l.addView(ya6Var4, j0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        b61 b61Var2 = new b61(resourceProvider, activity2, true);
                        b61Var2.i(ag6.M0(z2 ? 2131744605 : 2131744580, null), false, true);
                        l.addView(b61Var2, j0f.o(-1, 48));
                        t5bVar = t5bVar2;
                        ly0VarArr = ly0VarArr2;
                        g5b g5bVar = new g5b(b61Var2, i7, starsSubscription, ly0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        b61Var2.setOnClickListener(g5bVar);
                    } else {
                        t5bVar = t5bVar2;
                        ly0VarArr = ly0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            ya6 ya6Var5 = new ya6(activity2, resourceProvider);
                            jwb.X(ya6Var5, lvb.nk, resourceProvider);
                            jwb.G(ya6Var5, i10, resourceProvider);
                            ya6Var5.setTextSize(1, 14.0f);
                            ya6Var5.setText(ag6.M0(z ? 2131744602 : 2131744607, null));
                            ya6Var5.setSingleLine(false);
                            ya6Var5.setMaxLines(4);
                            ya6Var5.setGravity(17);
                            l.addView(ya6Var5, j0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            ya6 ya6Var6 = new ya6(activity2, resourceProvider);
                            jwb.X(ya6Var6, lvb.nk, resourceProvider);
                            jwb.G(ya6Var6, i10, resourceProvider);
                            ya6Var6.setTextSize(1, 14.0f);
                            ya6Var6.setText(ag6.M0(2131744596, null));
                            ya6Var6.setSingleLine(false);
                            ya6Var6.setMaxLines(4);
                            ya6Var6.setGravity(17);
                            l.addView(ya6Var6, j0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                b61 b61Var3 = new b61(resourceProvider, activity2, true);
                                b61Var3.i(ag6.M0(2131744578, null), false, true);
                                l.addView(b61Var3, j0f.o(-1, 48));
                                b61Var3.setOnClickListener(new je(b61Var3, starsSubscription, i5, ly0VarArr, chat4, str2));
                            }
                        } else {
                            ya6 ya6Var7 = new ya6(activity2, resourceProvider);
                            jwb.X(ya6Var7, i11, resourceProvider);
                            jwb.G(ya6Var7, i10, resourceProvider);
                            ya6Var7.setTextSize(1, 14.0f);
                            ya6Var7.setText(ag6.a0(null, null, 2131744599, ag6.u(starsSubscription.until_date, false)));
                            ya6Var7.setSingleLine(false);
                            ya6Var7.setMaxLines(4);
                            ya6Var7.setGravity(17);
                            l.addView(ya6Var7, j0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final b61 b61Var4 = new b61(resourceProvider, activity2, false);
                            b61Var4.i(ag6.M0(2131744600, null), false, true);
                            b61Var4.setTextColorKey(lvb.nk);
                            l.addView(b61Var4, j0f.o(-1, 48));
                            b61Var4.setOnClickListener(new View.OnClickListener() { // from class: h5b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final b61 b61Var5 = b61Var4;
                                    if (b61Var5.R) {
                                        return;
                                    }
                                    b61Var5.setLoading(true);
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
                                    final ly0[] ly0VarArr3 = ly0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: m5b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            pl.e3(new kv9(i12, b61Var5, tLObject, starsSubscription2, z4, z5, ly0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = l;
                    ly0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i5b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            rt7.f(i5).n(t5bVar, rt7.D3);
                        }
                    });
                    ly0VarArr[r5].F();
                    S = LaunchActivity.S();
                    if (!pl.Q1()) {
                        ly0VarArr[r5].U(S);
                    }
                    ly0VarArr[r5].show();
                }
                TLRPC.User X13 = kh7.s1(i7).X1(Long.valueOf(n));
                pc0Var.q(X13);
                bf0Var.g(X13, pc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(bf0Var, j0f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            jwb.x(frameLayout, drawable3, lvb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            tg4.x(textView3, lvb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, j0f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            jwb.X(textView22, lvb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, j0f.t(-1, -2, 17, 20, 0, 20, 4));
            rqb rqbVar2 = new rqb(parentActivity, resourceProvider);
            ya6 ya6Var8 = new ya6(parentActivity, resourceProvider);
            ya6Var8.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
            ya6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = lvb.Xc;
            jwb.X(ya6Var8, i102, resourceProvider);
            jwb.G(ya6Var8, i102, resourceProvider);
            ya6Var8.setTextSize(1, 14.0f);
            ya6Var8.setSingleLine(true);
            ya6Var8.setDisablePaddingsOffsetY(true);
            ed0 ed0Var2 = new ed0(24.0f, i7, ya6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(ed0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new u5b(ly0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            ya6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            rqbVar2.g(ag6.M0(2131744574, str3), ag6.a0(null, null, 2131742282, ag6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), ag6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744567;
            rqbVar2.g(ag6.M0(i4, null), ag6.a0(null, null, 2131742282, ag6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), ag6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(rqbVar2, j0f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            ya6 ya6Var22 = new ya6(activity22, resourceProvider);
            int i112 = lvb.z6;
            jwb.X(ya6Var22, i112, resourceProvider);
            jwb.G(ya6Var22, i102, resourceProvider);
            ya6Var22.setTextSize(1, 14.0f);
            ya6Var22.setText(pl.P2(ag6.M0(2131744524, null), -1, 0, new n9(activity22, (byte) 5), null));
            ya6Var22.setGravity(17);
            l.addView(ya6Var22, j0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = l;
            ly0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i5b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    rt7.f(i5).n(t5bVar, rt7.D3);
                }
            });
            ly0VarArr[r5].F();
            S = LaunchActivity.S();
            if (!pl.Q1()) {
            }
            ly0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (kh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new i6b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new i6b(context, this.resourceProvider).show();
    }

    public final void P0() {
        o4b.v(this.currentAccount, false).r();
        t05.a1(true, ok0.a(this.currentAccount).b());
    }

    public final void Q0(rfc rfcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                c41.b0(this).I(R.raw.stars_topup, ag6.M0(2131744757, null), pl.U2(ag6.G((int) rfcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                o4b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                c41.b0(this).Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, str)).j();
            }
        }
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = pl.M(238.0f);
        tra traVar = new tra(context);
        this.V = traVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        traVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zo5 zo5Var = this.parentLayout;
            this.c0 = (zo5Var == null || !((ActionBarLayout) zo5Var).T0) ? pl.m : 0;
            this.d0 = pl.n;
        }
        this.V.setGeometry(new vp8(this, (byte) 20));
        this.V.A(-a10.y(48.0f, this.c0, -pl.M(8.0f)), -a10.y(48.0f, this.d0, -pl.M(8.0f)));
        tra traVar2 = this.V;
        traVar2.getClass();
        this.W = new fx8((byte) 8, context, traVar2);
        this.U = new s6b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        byte b2 = 9;
        this.h0 = new fx8(b2, context, this);
        super.createView(context);
        e55 e55Var = this.s;
        getBaseSimpleGlass().j(e55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new ch0(this, new o5b(e55Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        tra traVar3 = this.V;
        traVar3.addView(this.X, traVar3.indexOfChild(view), j0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        s4b s4bVar = new s4b(this, b);
        j63 j63Var = j63.h;
        dn0 dn0Var = new dn0(0, s4bVar, j63Var, 380L, false);
        this.Y = dn0Var;
        this.Z = new dn0(1, new s4b(this, c3 == true ? 1 : 0), j63Var, 380L, false);
        this.a0 = new dn0(2, new s4b(this, (byte) 2), j63Var, 380L, false);
        dn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new qr7(this, (byte) 29));
        r1();
        hm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(x1e.l(this.resourceProvider));
        c4.r(pl.M(9.66f));
        c4.s(pl.M(18.0f));
        view.setBackground(c4);
        zo5 zo5Var2 = this.parentLayout;
        if (zo5Var2 != null && ((ActionBarLayout) zo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        jw4 jw4Var = new jw4(context, 1, 2);
        this.T = jw4Var;
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, j0f.d(rt7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(ag6.M0(2131743809, null), pl.F2(pl.P2(ag6.M0(2131743806, null), -1, 0, new yg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new la9(this, (byte) 11));
        vm4 vm4Var = new vm4(getParentActivity());
        this.i0 = vm4Var;
        this.s.addView(vm4Var, j0f.c(-1.0f, -1));
        o4b v = o4b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, pl.M(24.0f), 0, pl.M(10.0f));
        vn vnVar = new vn(getParentActivity(), false, true, false);
        this.l0 = vnVar;
        vnVar.setTypeface(pl.o());
        this.l0.setTextSize(pl.M(32.0f));
        this.l0.setGravity(17);
        jwb.U(this.l0, lvb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        tr5 tr5Var = new tr5(42.0f, this.currentAccount, this.l0);
        u89 u89Var = new u89(R.raw.star_reaction, pl.M(42.0f), pl.M(42.0f));
        ImageReceiver imageReceiver = tr5Var.b;
        imageReceiver.g0(u89Var);
        imageReceiver.M(2);
        tr5Var.f = false;
        tr5Var.h = -pl.M(3.0f);
        this.k0.setSpan(tr5Var, 0, 1, 33);
        this.j0.addView(this.l0, j0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(ag6.M0(2131742289, null));
        jwb.X(this.m0, lvb.z6, this.resourceProvider);
        this.j0.addView(this.m0, j0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        k66 k66Var = new k66((byte) 27, getParentActivity(), this);
        this.o0 = k66Var;
        frameLayout2.addView(k66Var);
        b61 b61Var = new b61(this.resourceProvider, getParentActivity(), true);
        this.p0 = b61Var;
        b61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: z4b
            public final /* synthetic */ t6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                t6b t6bVar = this.b;
                switch (b3) {
                    case 0:
                        t6bVar.N0(context2);
                        break;
                    default:
                        t6bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, j0f.e(-1, 48, rt7.D1));
        zvb zvbVar = new zvb((byte) 19, getParentActivity(), this);
        this.q0 = zvbVar;
        frameLayout2.addView(zvbVar);
        b61 b61Var2 = new b61(this.resourceProvider, getParentActivity(), true);
        this.r0 = b61Var2;
        b61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new no2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ag6.M0(2131744563, null));
        this.r0.i(spannableStringBuilder, false, true);
        b61 b61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        b61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: z4b
            public final /* synthetic */ t6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                t6b t6bVar = this.b;
                switch (b3) {
                    case 0:
                        t6bVar.N0(context2);
                        break;
                    default:
                        t6bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, j0f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        b61 b61Var4 = new b61(this.resourceProvider, getParentActivity(), true);
        this.n0 = b61Var4;
        b61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new no2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ag6.M0(2131744620, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: e5b
            public final /* synthetic */ t6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                t6b t6bVar = this.b;
                switch (b3) {
                    case 0:
                        t6bVar.presentFragment(new zt0(0, t6bVar.getUserConfig().e()));
                        break;
                    default:
                        t6bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, j0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, j0f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        b61 b61Var5 = new b61(this.resourceProvider, getParentActivity(), false);
        this.s0 = b61Var5;
        b61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new no2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ag6.M0(2131743807, null));
        this.s0.i(spannableStringBuilder3, false, true);
        b61 b61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        b61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: e5b
            public final /* synthetic */ t6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                t6b t6bVar = this.b;
                switch (b3) {
                    case 0:
                        t6bVar.presentFragment(new zt0(0, t6bVar.getUserConfig().e()));
                        break;
                    default:
                        t6bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, j0f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        ju0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.y3;
        int i4 = rt7.D3;
        int i5 = rt7.C3;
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
            o4b v = o4b.v(this.currentAccount, false);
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
        if (i == rt7.B3) {
            p1();
        } else if (i == rt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // f55
    public final void h0() {
        tra traVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (traVar = this.V) != null && this.b0 != -1) {
            traVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // f55
    public final void i0() {
        this.s.addView(this.V, j0f.c(-1.0f, -1));
        this.V.v(this.c, new s4b(this, (byte) 3));
        tra traVar = this.V;
        s6b s6bVar = this.U;
        traVar.y(s6bVar, s6bVar.b, new rla((byte) 15));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tra traVar = this.V;
        return traVar == null || motionEvent == null || traVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // f55
    public final yd9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new zo8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // f55
    public final g96 l0(Context context) {
        tra traVar = this.V;
        traVar.getClass();
        return new eh2((Object) traVar, (byte) 5);
    }

    @Override // f55
    public final k2b m0() {
        return new y5b(getParentActivity(), 75, 1);
    }

    @Override // f55
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = xq8.p("Stars event=", str, " row=");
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
            fx8 fx8Var = this.W;
            p.append((fx8Var == null || fx8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            fx8 fx8Var2 = this.W;
            p.append(fx8Var2 == null ? 0 : fx8Var2.getTop());
            p.append(" boundaryHeight=");
            fx8 fx8Var3 = this.W;
            p.append(fx8Var3 != null ? fx8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            tra traVar = this.V;
            if (traVar.a) {
                traVar.b = Math.max(traVar.b, 30);
                traVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.y3);
        rt7.f(this.currentAccount).b(this, rt7.B3);
        rt7.f(this.currentAccount).b(this, rt7.C3);
        rt7.f(this.currentAccount).b(this, rt7.D3);
        rt7.f(this.currentAccount).b(this, rt7.F3);
        o4b.v(this.currentAccount, false).Q(true);
        o4b.v(this.currentAccount, false).P();
        o4b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        td9 td9Var = this.c;
        if (td9Var != null) {
            td9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.y3);
        rt7.f(this.currentAccount).n(this, rt7.B3);
        rt7.f(this.currentAccount).n(this, rt7.C3);
        rt7.f(this.currentAccount).n(this, rt7.D3);
        rt7.f(this.currentAccount).n(this, rt7.F3);
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jw4 jw4Var = this.T;
        if (jw4Var != null) {
            jw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jw4 jw4Var = this.T;
        if (jw4Var != null) {
            jw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        o4b v = o4b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(ag6.M0(v.m().amount > 0 ? 2131744748 : 2131744749, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // f55
    public final float q0() {
        td9 td9Var = this.c;
        if (td9Var == null) {
            return 0.0f;
        }
        return td9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        k66 k66Var = this.o0;
        if (z2) {
            k66Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: l5b
                public final /* synthetic */ t6b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    t6b t6bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                t6bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                t6bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: l5b
                public final /* synthetic */ t6b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    t6b t6bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                t6bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                t6bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        k66Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // f55
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = pl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // f55
    public final void s0(boolean z) {
        dn0 dn0Var = this.a0;
        if (dn0Var == null || dn0Var.f == z) {
            return;
        }
        dn0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        dn0 dn0Var = this.Y;
        float f = dn0Var == null ? 0.0f : dn0Var.e;
        dn0 dn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (dn0Var2 != null ? dn0Var2.e : 0.0f)) * pl.M(44.0f)));
    }

    @Override // f55
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        tra traVar = this.V;
        this.f0 = traVar != null && traVar.f0;
        td9 td9Var = this.c;
        if (td9Var != null && this.Q >= 0) {
            this.R -= td9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
