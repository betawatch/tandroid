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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e5b extends v45 implements zr7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public zv4 T;
    public d5b U;
    public mqa V;
    public xv8 W;
    public View X;
    public cn0 Y;
    public cn0 Z;
    public cn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public xv8 h0;
    public lm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public un l0;
    public TextView m0;
    public a61 n0;
    public z56 o0;
    public a61 p0;
    public kub q0;
    public a61 r0;
    public a61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final eoa g0 = new eoa((Object) this, (byte) 14);

    public e5b() {
        this.N = true;
    }

    public static void C0(dpb dpbVar, int i, TL_stars.StarGift starGift, rtb rtbVar) {
        TextView textView = (TextView) ((apb) dpbVar.g(of6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xe6 xe6Var = new xe6(textView, ol.M(90.0f), 0, rtbVar);
        xe6Var.a(wtb.p1(0.21f, textView.getPaint().getColor()), wtb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xe6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? of6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : of6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(of6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? of6.H(',', "Gift2Availability2ValueNone", i3) : of6.K("Gift2Availability4Value", i2, ',', of6.E(i3, ',')));
                return;
            }
        }
        final b3b v = b3b.v(i, false);
        final long j = starGift.id;
        final an9 an9Var = new an9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final zr7[] zr7VarArr = new zr7[1];
        zr7VarArr[0] = new zr7() { // from class: m2b
            @Override // zr7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                b3b b3bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ds7.G3) || (G = (b3bVar = b3b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ds7.f(b3bVar.a).n(zr7VarArr[0], i6);
                an9Var.a(G);
            }
        };
        int i4 = v.a;
        ds7 f = ds7.f(i4);
        zr7 zr7Var = zr7VarArr[0];
        int i5 = ds7.G3;
        f.a(zr7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ds7.f(i4).n(zr7VarArr[0], i5);
            an9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new j4b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(of6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(of6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(of6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(of6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + ol.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(of6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) of6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(of6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131744727, null));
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
        return (j < 0 ? "-" : "").concat(of6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return of6.M0(2131744575, null);
        }
        if (starsTransaction.posts_search) {
            return of6.M0(2131744579, null);
        }
        if (starsTransaction.premium_gift) {
            return of6.M0(2131744578, null);
        }
        if (starsTransaction.phonegroup_message) {
            return of6.M0(starsTransaction.reaction ? 2131744587 : 2131744588, null);
        }
        if (starsTransaction.paid_message) {
            return of6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return of6.M0(2131744602, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return of6.M0(2131744847, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return of6.a0(null, null, 2131744804, cc.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return of6.M0(2131749868, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return of6.M0(z3 ? 2131749867 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null);
            }
            return of6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? 2131749869 : starsTransaction.stargift_upgrade ? 2131749861 : 2131749862, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return of6.M0(2131744806, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return of6.M0(2131744736, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return of6.M0(lhc.D(yg7.s1(i).X1(Long.valueOf(uh3.n(starsTransaction.sent_by)))) ? 2131744744 : 2131744745, null);
            }
            return of6.M0(2131744745, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = uh3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = xgc.t0;
            if (n >= 0) {
                return lhc.r(yg7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = yg7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? of6.M0(2131744604, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? of6.M0(2131744605, null) : of6.M0(2131744566, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744594;
                return of6.M0(i2, null);
            }
        }
        i2 = 2131744564;
        return of6.M0(i2, null);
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
        mo2 mo2Var = new mo2(R.drawable.diamond, 0);
        mo2Var.d = false;
        mo2Var.r = 0.0f;
        mo2Var.s = f2;
        mo2Var.H = f3;
        mo2Var.I = f;
        mo2Var.J = f;
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "💎", "💎️");
        ol.J2(spannableStringBuilder, "💎", "💎 ");
        ol.J2(spannableStringBuilder, spannableString, "💎");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, mo2[] mo2VarArr) {
        return Y0(false, charSequence, f, mo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, mo2[] mo2VarArr) {
        return Y0(z, charSequence, f, mo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, mo2[] mo2VarArr, float f2, float f3) {
        mo2 mo2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (mo2VarArr == null || (mo2Var = mo2VarArr[0]) == null) {
            mo2Var = new mo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (mo2VarArr != null) {
                mo2VarArr[0] = mo2Var;
            }
        }
        mo2Var.r = 0.0f;
        mo2Var.s = f2;
        mo2Var.H = f3;
        if (z) {
            mo2Var.d = false;
            float f4 = f * 0.2f;
            mo2Var.I = f4;
            mo2Var.J = f4;
        } else {
            mo2Var.I = f;
            mo2Var.J = f;
        }
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "⭐", "⭐️");
        ol.J2(spannableStringBuilder, "⭐", "⭐ ");
        ol.J2(spannableStringBuilder, spannableString, "⭐");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, mo2[] mo2VarArr) {
        mo2 mo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (mo2VarArr == null || (mo2Var = mo2VarArr[0]) == null) {
            mo2Var = new mo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            mo2Var.I = f;
            mo2Var.J = f;
        }
        if (z) {
            mo2Var.d = false;
        }
        if (mo2VarArr != null) {
            mo2VarArr[0] = mo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "⭐", "⭐️");
        ol.J2(spannableStringBuilder, "⭐", "⭐ ");
        ol.J2(spannableStringBuilder, spannableString, "⭐");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, mo2[] mo2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, mo2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, mo2[] mo2VarArr) {
        int i;
        String str;
        mo2 mo2Var;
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
        if (mo2VarArr != null) {
            mo2Var = mo2VarArr[0];
            if (mo2Var == null) {
                if (mo2VarArr.length > 0) {
                    mo2Var = new mo2(i, 0);
                    mo2VarArr[0] = mo2Var;
                }
            }
            mo2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            mo2Var.I = f;
            mo2Var.J = f;
            spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
            ol.J2(spannableStringBuilder, "⭐", "⭐️");
            ol.J2(spannableStringBuilder, "⭐", "⭐ ");
            ol.J2(spannableStringBuilder, spannableString, "⭐");
            ol.J2(spannableStringBuilder, "XTR", "XTR ");
            ol.J2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        mo2Var = new mo2(i, 0);
        mo2Var.d = false;
        if (z) {
        }
        mo2Var.I = f;
        mo2Var.J = f;
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "⭐", "⭐️");
        ol.J2(spannableStringBuilder, "⭐", "⭐ ");
        ol.J2(spannableStringBuilder, spannableString, "⭐");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static x3b c1(af0 af0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final dm3 dm3Var = new dm3(z, i, str, imageReceiver, new boolean[1]);
        dm3Var.run();
        final byte b2 = 0;
        return new x3b(ds7.f(i).h(af0Var, z ? ds7.Y2 : ds7.X2, new pic() { // from class: w3b
            @Override // pic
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
        }), ds7.f(i).h(af0Var, ds7.y0, new pic() { // from class: w3b
            @Override // pic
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

    public static void d1(af0 af0Var, ImageReceiver imageReceiver, long j) {
        c1(af0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = pe4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(cr5.b(document), ig4.m(i, i, "_"), cr5.c(x, document), ig4.m(i, i, "_"), mr3.d(document.thumbs, wtb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static x3b g1(af0 af0Var, ImageReceiver imageReceiver, int i) {
        return c1(af0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(af0 af0Var, ImageReceiver imageReceiver, long j) {
        c1(af0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, rtb rtbVar) {
        int i2;
        if (context == null) {
            return;
        }
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(0, ol.M(20.0f), 0, ol.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, sye.t(-1, ds7.f2, 7, 0, 0, 0, 10));
        l4b l4bVar = new l4b(context, 70, 0);
        frameLayout.addView(l4bVar, sye.c(-1.0f, -1));
        zv4 zv4Var = new zv4(context, 1, 2);
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        zv4Var.setStarParticlesView(l4bVar);
        frameLayout.addView(zv4Var, sye.d(ds7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        zv4Var.setPaused(false);
        TextView textView = new TextView(context);
        ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        ky0[] ky0VarArr = new ky0[1];
        textView.setText(of6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = np8.m(j2, textView, sye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(wtb.b0(ol.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(ol.M(4.0f), 0, ol.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(ol.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(of6.H(' ', "BoostingBoostsCount", i3)));
        mo2 mo2Var = new mo2(R.drawable.mini_boost_badge, 2);
        float M = ol.M(0.66f);
        mo2Var.r = 0.0f;
        mo2Var.s = M;
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, sye.t(-2, 20, 17, 20, 4, 20, 4));
        dpb dpbVar = new dpb(context, rtbVar);
        dpbVar.o(of6.M0(2131753612, null), i, j, new j3b(ky0VarArr, j, (byte) 6));
        dpbVar.g(of6.M0(2131753611, null), of6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = of6.M0(2131753600, null);
            String M02 = of6.M0(2131753599, null);
            i2 = 1;
            yt6 yt6Var = new yt6((Object) ky0VarArr, j, (Object) boost, (byte) 28);
            ky0VarArr = ky0VarArr;
            dpbVar.j(M0, M02, yt6Var);
        } else {
            i2 = 1;
        }
        String M03 = of6.M0(2131753647, null);
        String format = of6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = of6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        dpbVar.g(M03, of6.a0(null, null, 2131742327, objArr), null, null);
        String M04 = of6.M0(2131753592, null);
        String format3 = of6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = of6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        dpbVar.g(M04, of6.a0(null, null, 2131742327, objArr2), null, null);
        j2.addView(dpbVar, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ma6 ma6Var = new ma6(context, rtbVar);
        uub.X(ma6Var, wtb.z6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setTextSize(i2, 14.0f);
        ma6Var.setText(ol.O2(of6.M0(2131744569, null), -1, 0, new yg1(context, b), null));
        ma6Var.setGravity(17);
        j2.addView(ma6Var, sye.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.i(of6.M0(2131747545, null), false, true);
        a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 5));
        j2.addView(a61Var, sye.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        ky0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!ol.P1() && !ol.t1(S)) {
            ky0VarArr[0].U(S);
        }
        zv4Var.setPaused(false);
        ky0VarArr[0].show();
        ky0VarArr[0].n(new eoa((Object) zv4Var, (byte) 15));
    }

    public static r9a j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, iic iicVar, rtb rtbVar) {
        wj wjVar = wj.a;
        r9a r9aVar = new r9a(context, rtbVar, i, tL_starGiftUnique == null ? vj.h(yg7.s1(i).l4.o.f(), wjVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(wj.b) : tL_starGiftUnique.getResellAmount(wjVar), new ow9(iicVar, r8, (byte) 13));
        r9a[] r9aVarArr = {r9aVar};
        r9aVar.show();
        return r9aVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final iic iicVar, rtb rtbVar) {
        ky0[] ky0VarArr;
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        a61 a61Var = null;
        textView.setText(of6.M0(2131747446, null));
        textView.setTextSize(1, 20.0f);
        int i = wtb.G6;
        uub.X(textView, i, rtbVar);
        linearLayout.addView(textView, sye.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        hz7 hz7Var = new hz7(context, rtbVar);
        hz7Var.setForceForceUseCenter(true);
        hz7Var.setText(of6.M0(2131747447, null));
        hz7Var.setLeftPadding(ol.M(36.0f));
        uub.X(editTextBoldCursor, i, rtbVar);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ol.M(16.0f);
        editTextBoldCursor.setPadding(ol.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        editTextBoldCursor.setGravity(of6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new pu0(hz7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, sye.p(-1, -2, 1.0f, ds7.D1));
        hz7Var.e(editTextBoldCursor);
        hz7Var.addView(linearLayout2, sye.e(-1, -2, 48));
        linearLayout.addView(hz7Var, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        uub.X(textView2, wtb.A6, null);
        hz7Var.addView(textView2, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ma6 ma6Var = new ma6(context, null);
        ma6Var.setText(ol.E2(ol.O2(of6.M0(2131747449, null), -1, 0, new yg1(context, (byte) 18), null), true));
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.z6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        linearLayout.addView(ma6Var, sye.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final a61 i2 = ttb.i(24, rtbVar, context, true);
        i2.i(of6.M0(j > 0 ? 2131747445 : 2131747451, null), false, true);
        linearLayout.addView(i2, sye.o(-1, 48));
        if (j > 0 && z) {
            a61 i3 = ttb.i(24, rtbVar, context, false);
            i3.i(of6.M0(2131747450, null), false, false);
            linearLayout.addView(i3, sye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            a61Var = i3;
        }
        h.N = linearLayout;
        final ky0[] ky0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new k4b(editTextBoldCursor, hz7Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p3b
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
                iicVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new s3b(editTextBoldCursor2, ky0VarArr2, (byte) 1));
                return true;
            }
        });
        q3b q3bVar = new q3b(zArr, iicVar, editTextBoldCursor, i2, ky0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(q3bVar);
        if (a61Var != null) {
            a61 a61Var2 = a61Var;
            q3b q3bVar2 = new q3b(zArr, iicVar, a61Var2, editTextBoldCursor2, ky0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ky0VarArr = ky0VarArr2;
            a61Var2.setOnClickListener(q3bVar2);
        } else {
            ky0VarArr = ky0VarArr2;
        }
        ky0VarArr[0].F();
        ky0VarArr[0].setOnDismissListener(new yg4(editTextBoldCursor2, (byte) 3));
        ky0VarArr[0].show();
        e Q = LaunchActivity.Q();
        ol.e3(new s3b(ky0VarArr, editTextBoldCursor2), Q instanceof bw1 ? ((bw1) Q).ea() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f52  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0fb4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x102f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x1084  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x10bc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x10c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1090  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0dbb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0dc9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0dda  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0f2d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f43  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ky0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final rtb rtbVar) {
        ky0 ky0Var;
        ky0[] ky0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        rtb rtbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        cr5 cr5Var;
        cr5 c;
        int i3;
        ky0[] ky0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        rtb rtbVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        ky0[] ky0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        dpb dpbVar;
        dpb dpbVar2;
        dpb dpbVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        TLRPC.Chat M0;
        int i6;
        cr5 c2;
        dpb dpbVar4;
        ky0[] ky0VarArr4;
        final int i7;
        final ky0[] ky0VarArr5;
        int i8;
        long j4;
        dpb dpbVar5;
        final ky0[] ky0VarArr6;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction4;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z9 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i9 = starsTransaction.flags;
        boolean z10 = (i9 & TLObject.FLAG_13) != 0;
        boolean z11 = ((131072 & i9) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z12 = (z11 || (i9 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        ky0 ky0Var2 = new ky0(rtbVar, context, false, false);
        ky0Var2.F();
        ky0[] ky0VarArr7 = new ky0[1];
        final LinearLayout j6 = cn9.j(context, 1);
        j6.setPadding(0, ol.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, ol.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                bm bmVar = new bm(ol.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ol.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                ky0VarArr = ky0VarArr7;
                ky0Var = ky0Var2;
                c4b c4bVar = new c4b(context, matrix, radialGradient, paint, bmVar);
                bmVar.l(c4bVar);
                bmVar.i(stargiftattributepattern.document, false);
                c4bVar.setOrientation(1);
                af0 af0Var = new af0(context);
                f1(af0Var.getImageReceiver(), starsTransaction.stargift, ds7.p2);
                c4bVar.addView(af0Var, sye.t(ds7.p2, ds7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    d5f.a(af0Var);
                    af0Var.setOnClickListener(new he((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = t6f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                c4bVar.addView(b, sye.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = t6f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(of6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                c4bVar.addView(b2, sye.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = t6f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, of6.L0(2131744673));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, of6.L0(2131744753));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, of6.L0(2131744696));
                }
                b3.setText(spannableStringBuilder);
                c4bVar.addView(b3, sye.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(c4bVar, sye.o(-1, -2));
                rtbVar2 = rtbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z9;
                z4 = z12;
                ky0VarArr2 = ky0VarArr;
                dpb dpbVar6 = new dpb(context2, rtbVar2);
                starGift = starsTransaction2.stargift;
                byte b4 = 16;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    rtbVar3 = rtbVar2;
                    viewGroup = linearLayout;
                    final ky0[] ky0VarArr8 = ky0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        ky0VarArr3 = ky0VarArr8;
                        dpb dpbVar7 = dpbVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                dpbVar7.e(of6.L0(2131754216), of6.L0(2131744574));
                                dpbVar3 = dpbVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                dpbVar7.e(of6.L0(2131746933), of6.L0(2131744574));
                                dpbVar3 = dpbVar7;
                            } else {
                                dpbVar3 = dpbVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    dpbVar7.e(of6.L0(2131744604), of6.L0(2131744574));
                                    dpbVar3 = dpbVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            ma6 ma6Var = new ma6(context3, rtbVar3);
                            ma6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
                            ma6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i10 = wtb.Xc;
                            uub.X(ma6Var, i10, rtbVar3);
                            uub.G(ma6Var, i10, rtbVar3);
                            ma6Var.setTextSize(1, 14.0f);
                            ma6Var.setSingleLine(true);
                            ma6Var.setDisablePaddingsOffsetY(true);
                            dd0 dd0Var = new dd0(24.0f, i5, ma6Var);
                            String L02 = of6.L0(z3 ? 2131744571 : 2131744568);
                            po2 a = z4b.a(24, "fragment");
                            int M = ol.M(16.0f);
                            int M2 = ol.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            dd0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(dd0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new e4b(ky0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            ma6Var.setText(spannableStringBuilder2);
                            dpbVar7.m(ma6Var, of6.L0(2131744576));
                            dpbVar3 = dpbVar7;
                        } else {
                            z7 = z3;
                            dpbVar7.e(of6.L0(2131750473), of6.L0(2131744574));
                            dpbVar3 = dpbVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.date * 1000))), of6.L0(2131744603));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(dpbVar3, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        a61 a61Var = new a61(context4, rtbVar3);
                        a61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(a61Var, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        ky0 ky0Var3 = ky0Var;
                        ky0Var3.N = viewGroup3;
                        ky0VarArr3[r3] = ky0Var3;
                        ky0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        ky0VarArr3[0].F();
                        S = LaunchActivity.S();
                        if (!ol.P1()) {
                        }
                        ky0VarArr3[0].show();
                        return ky0VarArr3[0];
                    }
                    final long n = uh3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        dpbVar6.o(of6.L0(positive ? 2131750144 : 2131749874), i, n, new j3b(ky0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            dpbVar6.e(b1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(of6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), of6.L0(2131744593));
                        }
                        charSequence = " ";
                        ky0VarArr3 = ky0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b5 = 2;
                            if (z4) {
                                rtbVar3 = rtbVar;
                                dpb dpbVar8 = dpbVar6;
                                charSequence = " ";
                                dpbVar8.j(of6.L0(2131744873), of6.L0(2131744872), new xd2(i, context, j, n, ky0VarArr8, rtbVar3, (byte) 7));
                                dpbVar8.o(of6.L0(2131744874), i, n, new j3b(ky0VarArr8, n, (byte) 4));
                                context3 = context;
                                ky0VarArr3 = ky0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                dpbVar2 = dpbVar8;
                            } else {
                                rtbVar3 = rtbVar;
                                charSequence = " ";
                                if (z2) {
                                    dpbVar6.o(of6.L0(2131744851), i, n, new i3b(ky0VarArr8, starsTransaction, n, (byte) 1));
                                    dpbVar6.o(of6.L0(2131744850), i, xgc.h(i).e(), new Runnable() { // from class: h3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            int i11 = i;
                                            ky0[] ky0VarArr9 = ky0VarArr8;
                                            switch (b6) {
                                                case 0:
                                                    ky0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", xgc.h(i11).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ky0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", xgc.h(i11).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ky0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", xgc.h(i11).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    dpbVar6.j(of6.L0(2131744849), of6.L0(2131744848), new i3b(ky0VarArr8, starsTransaction, n, (byte) 2));
                                    dpbVar6.e(J0(starsTransaction3.amount), of6.L0(2131744852));
                                    i5 = i;
                                    ky0VarArr3 = ky0VarArr8;
                                    dpbVar2 = dpbVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        dpb dpbVar9 = dpbVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b6 = 1;
                                            dpbVar9.o(of6.L0(2131749874), i, n, new Runnable() { // from class: l3b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b7 = b6;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    ky0[] ky0VarArr9 = ky0VarArr8;
                                                    switch (b7) {
                                                        case 0:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            dpbVar9.e(of6.I(starsTransaction3.premium_gift_months, "Months"), of6.L0(2131744577));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b7 = 2;
                                            ky0VarArr3 = ky0VarArr8;
                                            context3 = context;
                                            dpbVar9.o(of6.L0(2131744576), i, n, new Runnable() { // from class: l3b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b72 = b7;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    ky0[] ky0VarArr9 = ky0VarArr8;
                                                    switch (b72) {
                                                        case 0:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ky0VarArr9[0].dismiss();
                                                            if (!lhc.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(bw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                k11.u(context5, of6.M0(2131744567, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            dpbVar2 = dpbVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        ky0VarArr3 = ky0VarArr8;
                                        dpbVar2 = dpbVar9;
                                    } else {
                                        final byte b8 = 0;
                                        dpbVar6.o(of6.L0(2131744805), i, n, new Runnable() { // from class: l3b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b8;
                                                Context context5 = context;
                                                long j7 = n;
                                                ky0[] ky0VarArr9 = ky0VarArr8;
                                                switch (b72) {
                                                    case 0:
                                                        ky0VarArr9[0].dismiss();
                                                        if (!lhc.C(j7)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(bw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            k11.u(context5, of6.M0(2131744567, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ky0VarArr9[0].dismiss();
                                                        if (!lhc.C(j7)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(bw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            k11.u(context5, of6.M0(2131744567, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ky0VarArr9[0].dismiss();
                                                        if (!lhc.C(j7)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(bw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            k11.u(context5, of6.M0(2131744567, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        dpbVar = dpbVar6;
                                        ky0VarArr3 = ky0VarArr8;
                                        i5 = i;
                                        dpbVar2 = dpbVar;
                                    }
                                }
                            }
                            z7 = z3;
                            dpbVar3 = dpbVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = uh3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                M0 = yg7.s1(i5).M0(Long.valueOf(-n2));
                                if (M0 != null) {
                                }
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.date * 1000))), of6.L0(2131744603));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(dpbVar3, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            a61 a61Var2 = new a61(context4, rtbVar3);
                            a61Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(a61Var2, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            ky0 ky0Var32 = ky0Var;
                            ky0Var32.N = viewGroup32;
                            ky0VarArr3[r3] = ky0Var32;
                            ky0Var32.R0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            ky0VarArr3[0].F();
                            S = LaunchActivity.S();
                            if (!ol.P1()) {
                            }
                            ky0VarArr3[0].show();
                            return ky0VarArr3[0];
                        }
                        long n3 = uh3.n(starsTransaction5.starref_peer);
                        dpbVar6.j(of6.L0(2131744873), of6.L0(2131744872), new j3b(ky0VarArr8, j, (byte) 1));
                        dpbVar6.o(of6.L0(2131744876), i, n3, new j3b(ky0VarArr8, n3, (byte) 2));
                        dpbVar6.o(of6.L0(2131744871), i, n, new j3b(ky0VarArr8, n, (byte) 3));
                        dpbVar6.e(cc.J0(starsTransaction5.starref_commission_permille), of6.L0(2131744875));
                        charSequence = " ";
                        ky0VarArr3 = ky0VarArr8;
                        rtbVar3 = rtbVar;
                    }
                    dpbVar = dpbVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    dpbVar2 = dpbVar;
                    z7 = z3;
                    dpbVar3 = dpbVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.date * 1000))), of6.L0(2131744603));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(dpbVar3, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    a61 a61Var22 = new a61(context4, rtbVar3);
                    a61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(a61Var22, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    ky0 ky0Var322 = ky0Var;
                    ky0Var322.N = viewGroup322;
                    ky0VarArr3[r3] = ky0Var322;
                    ky0Var322.R0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    ky0VarArr3[0].F();
                    S = LaunchActivity.S();
                    if (!ol.P1()) {
                    }
                    ky0VarArr3[0].show();
                    return ky0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        w51 w51Var = (w51) ((apb) dpbVar6.e(of6.L0(2131744863), of6.L0(2131744870)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        b3b.t(i).J(tL_inputSavedStarGiftUser, new pq2((Object) w51Var, i, (Object) context5, (Object) rtbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = uh3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        dpbVar6.o(of6.L0(2131744853), i, n4, new j3b(ky0VarArr2, n4, (byte) 5));
                        ky0VarArr3 = ky0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        rtbVar3 = rtbVar;
                        dpbVar2 = dpbVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        dpbVar3 = dpbVar2;
                    } else {
                        ky0VarArr3 = ky0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        rtbVar3 = rtbVar;
                        dpbVar3 = dpbVar6;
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
                            i8 = 2131750144;
                        } else {
                            String L03 = of6.L0(2131750143);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750144;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            dpbVar6.j(L03, sb.toString(), new p49(context6, i, str, b4));
                        }
                        final long e = xgc.h(i).e();
                        long n5 = uh3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    dpbVar6.e(of6.L0(starsTransaction6.refund ? 2131744865 : 2131744867), of6.L0(2131744870));
                                } else {
                                    dpbVar6.e(of6.L0(starsTransaction6.refund ? 2131744867 : 2131744865), of6.L0(2131744870));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                dpbVar6.e(of6.L0(2131744866), of6.L0(2131744870));
                                j4 = e;
                                n5 = j4;
                            } else {
                                dpbVar6.e(of6.L0(2131744864), of6.L0(2131744870));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            dpbVar6.e(of6.L0(starsTransaction6.refund ? 2131744865 : 2131744869), of6.L0(2131744870));
                            j4 = n5;
                            n5 = e;
                        } else {
                            dpbVar6.e(of6.L0(starsTransaction6.refund ? 2131744868 : 2131744865), of6.L0(2131744870));
                            j4 = e;
                        }
                        if (n5 != e) {
                            ky0VarArr6 = ky0VarArr2;
                            final byte b9 = 0;
                            rtbVar3 = rtbVar;
                            dpbVar5 = dpbVar6;
                            viewGroup = linearLayout;
                            final long j7 = n5;
                            j5 = e;
                            dpbVar5.o(of6.L0(i8), i, j7, new Runnable() { // from class: o3b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j8 = e;
                                    long j9 = j7;
                                    ky0[] ky0VarArr9 = ky0VarArr6;
                                    switch (b10) {
                                        case 0:
                                            ky0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = my6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            ky0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = my6.k(j9, "user_id");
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
                            rtbVar3 = rtbVar;
                            dpbVar5 = dpbVar6;
                            viewGroup = linearLayout;
                            ky0VarArr6 = ky0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b10 = 1;
                            final long j9 = j4;
                            final ky0[] ky0VarArr9 = ky0VarArr6;
                            dpbVar5.o(of6.L0(2131749874), i, j9, new Runnable() { // from class: o3b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j82 = j8;
                                    long j92 = j9;
                                    ky0[] ky0VarArr92 = ky0VarArr9;
                                    switch (b102) {
                                        case 0:
                                            ky0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = my6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            ky0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = my6.k(j92, "user_id");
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
                        dpb dpbVar10 = dpbVar5;
                        if ((n5 == e || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                mo2[] mo2VarArr = new mo2[1];
                                dpbVar10.e(a1(starsTransaction6.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), mo2VarArr), of6.L0(2131744593));
                                mo2 mo2Var = mo2VarArr[0];
                                if (mo2Var != null) {
                                    mo2Var.y = wtb.v0(wtb.Fi, rtbVar3);
                                }
                            } else {
                                dpbVar10.e(b1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(of6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), of6.L0(2131744593));
                            }
                        }
                        i5 = i;
                        dpbVar3 = dpbVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        ky0VarArr3 = ky0VarArr6;
                    } else {
                        rtbVar3 = rtbVar;
                        viewGroup = linearLayout;
                        final ky0[] ky0VarArr10 = ky0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            dpbVar3 = dpbVar6;
                            charSequence = " ";
                            z7 = z3;
                            ky0VarArr3 = ky0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? xgc.h(i).e() : j;
                            final long n6 = uh3.n(starsTransaction6.peer.peer);
                            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = of6.L0(2131744851);
                                    Runnable i3bVar = new i3b(ky0VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (X1 == null || lhc.z(X1) || lhc.b(n6)) ? null : of6.L0(2131750235);
                                    final byte b11 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: g3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            ky0[] ky0VarArr11 = ky0VarArr10;
                                            switch (b12) {
                                                case 0:
                                                    ky0 ky0Var4 = ky0VarArr11[0];
                                                    Objects.requireNonNull(ky0Var4);
                                                    new g15(context6, i7, n6, null, new an9(ky0Var4, (byte) 11)).show();
                                                    break;
                                                default:
                                                    ky0 ky0Var5 = ky0VarArr11[0];
                                                    Objects.requireNonNull(ky0Var5);
                                                    new g15(context6, i7, n6, null, new an9(ky0Var5, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    dpbVar4 = dpbVar6;
                                    ky0VarArr5 = ky0VarArr10;
                                    dpbVar4.n(L04, i7, n6, i3bVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    dpbVar4 = dpbVar6;
                                    ky0VarArr5 = ky0VarArr10;
                                }
                                final byte b12 = 0;
                                dpbVar4.o(of6.L0(2131744850), i7, e2, new Runnable() { // from class: h3b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i11 = i7;
                                        ky0[] ky0VarArr92 = ky0VarArr5;
                                        switch (b62) {
                                            case 0:
                                                ky0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", xgc.h(i11).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                ky0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", xgc.h(i11).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ky0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", xgc.h(i11).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ky0VarArr4 = ky0VarArr5;
                            } else {
                                long j10 = e2;
                                if (n6 != j10) {
                                    final byte b13 = 1;
                                    dpbVar6.o(of6.L0(2131744851), i, j10, new Runnable() { // from class: h3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i11 = i;
                                            ky0[] ky0VarArr92 = ky0VarArr10;
                                            switch (b62) {
                                                case 0:
                                                    ky0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", xgc.h(i11).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ky0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", xgc.h(i11).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ky0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", xgc.h(i11).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = of6.L0(2131744850);
                                Runnable i3bVar2 = new i3b(ky0VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (X1 == null || lhc.z(X1) || lhc.b(n6)) ? null : of6.L0(2131750235);
                                final byte b14 = 1;
                                Runnable runnable2 = new Runnable() { // from class: g3b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        ky0[] ky0VarArr11 = ky0VarArr10;
                                        switch (b122) {
                                            case 0:
                                                ky0 ky0Var4 = ky0VarArr11[0];
                                                Objects.requireNonNull(ky0Var4);
                                                new g15(context, i, n6, null, new an9(ky0Var4, (byte) 11)).show();
                                                break;
                                            default:
                                                ky0 ky0Var5 = ky0VarArr11[0];
                                                Objects.requireNonNull(ky0Var5);
                                                new g15(context, i, n6, null, new an9(ky0Var5, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                dpbVar4 = dpbVar6;
                                ky0VarArr4 = ky0VarArr10;
                                dpbVar4.n(L06, i, n6, i3bVar2, L07, runnable2);
                            }
                            ky0[] ky0VarArr11 = ky0VarArr4;
                            charSequence = " ";
                            ky0VarArr3 = ky0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            dpbVar3 = dpbVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = uh3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    M0 = yg7.s1(i5).M0(Long.valueOf(-n22));
                    if (M0 != null) {
                        ma6 ma6Var2 = new ma6(context3, rtbVar3);
                        z8 = z7;
                        ma6Var2.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
                        ma6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i11 = wtb.Xc;
                        uub.X(ma6Var2, i11, rtbVar3);
                        uub.G(ma6Var2, i11, rtbVar3);
                        ma6Var2.setTextSize(1, 14.0f);
                        ma6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i12 = 0;
                            int i13 = 0;
                            while (i13 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i13);
                                int i14 = i13 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                int i15 = size;
                                int i16 = i12;
                                kr5 kr5Var = new kr5(24.0f, i5, ma6Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i14;
                                    c2 = cr5.i(pe4.w(ol.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i14;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? cr5.c(pe4.w(ol.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    kr5Var.a(6.0f);
                                    kr5Var.b.d0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(kr5Var, 0, spannableString.length(), 33);
                                    spannableStringBuilder3.append((CharSequence) spannableString);
                                    spannableStringBuilder3.append(charSequence);
                                    i12 = i16 + 1;
                                } else {
                                    i12 = i16;
                                }
                                if (i12 >= 3) {
                                    break;
                                }
                                size = i15;
                                i13 = i6;
                                arrayList = arrayList2;
                            }
                        }
                        spannableStringBuilder3.append(charSequence);
                        int length = spannableStringBuilder3.length();
                        String K = ne2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            my6.u(sb2, yg7.s1(i5).N2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        i3b i3bVar3 = new i3b(ky0VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new f4b(i3bVar3), length, spannableStringBuilder3.length(), 33);
                        ma6Var2.setSingleLine(true);
                        ma6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        ma6Var2.setText(spannableStringBuilder3);
                        ma6Var2.setOnClickListener(new fya(i3bVar3, (byte) 4));
                        dpbVar3.m(ma6Var2, of6.L0(starsTransaction3.reaction ? 2131744585 : 2131744586));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = of6.L0(2131744591);
                            String str2 = starsTransaction3.id;
                            dpbVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new o2b((Object) ky0VarArr3, (Object) rtbVar3, (byte) 2));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            dpbVar3.e(of6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), of6.L0(2131744597));
                        }
                        dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.date * 1000))), of6.L0(2131744603));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                C0(dpbVar3, i5, starGift2, rtbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                dpbVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(dpbVar3, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), of6.L0(2131744572));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            ma6 ma6Var3 = new ma6(context4, rtbVar3);
                            uub.X(ma6Var3, wtb.z6, rtbVar3);
                            uub.G(ma6Var3, wtb.Xc, rtbVar3);
                            ma6Var3.setTextSize(1, 14.0f);
                            ma6Var3.setText(ol.Q2(of6.L0(2131744569), new yg1(context4, (byte) 16)));
                            ma6Var3.setGravity(17);
                            viewGroup3222.addView(ma6Var3, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        a61 a61Var222 = new a61(context4, rtbVar3);
                        a61Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            a61Var222.h(of6.L0(2131744565), false);
                        } else {
                            r3 = 0;
                            a61Var222.h(of6.L0(2131747545), false);
                        }
                        viewGroup3222.addView(a61Var222, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        ky0 ky0Var3222 = ky0Var;
                        ky0Var3222.N = viewGroup3222;
                        ky0VarArr3[r3] = ky0Var3222;
                        ky0Var3222.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            a61Var222.setOnClickListener(new v29(context4, starsTransaction3));
                        } else {
                            a61Var222.setOnClickListener(new g5(ky0VarArr3, (byte) 4));
                        }
                        ky0VarArr3[0].F();
                        S = LaunchActivity.S();
                        if (!ol.P1() && !ol.t1(S)) {
                            ky0VarArr3[0].U(S);
                        }
                        ky0VarArr3[0].show();
                        return ky0VarArr3[0];
                    }
                }
                z8 = z7;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = of6.L0(2131744591);
                    String str22 = starsTransaction3.id;
                    dpbVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new o2b((Object) ky0VarArr3, (Object) rtbVar3, (byte) 2));
                }
                if (starsTransaction3.floodskip) {
                    dpbVar3.e(of6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), of6.L0(2131744597));
                }
                dpbVar3.e(of6.Z(2131742327, of6.D0().r0().format(new Date(starsTransaction3.date * 1000)), of6.D0().o0().format(new Date(starsTransaction3.date * 1000))), of6.L0(2131744603));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(dpbVar3, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                a61 a61Var2222 = new a61(context4, rtbVar3);
                a61Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(a61Var2222, sye.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ky0 ky0Var32222 = ky0Var;
                ky0Var32222.N = viewGroup32222;
                ky0VarArr3[r3] = ky0Var32222;
                ky0Var32222.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                ky0VarArr3[0].F();
                S = LaunchActivity.S();
                if (!ol.P1()) {
                    ky0VarArr3[0].U(S);
                }
                ky0VarArr3[0].show();
                return ky0VarArr3[0];
            }
        }
        ky0Var = ky0Var2;
        ky0VarArr = ky0VarArr7;
        z2 = z10;
        final af0 af0Var2 = new af0(context);
        if (starsTransaction.premium_gift) {
            g1(af0Var2, af0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(af0Var2, sye.t(ds7.p2, ds7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            po2 a2 = sea.a(100, "search");
            int M3 = ol.M(40.0f);
            int M4 = ol.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            af0Var2.setImageDrawable(a2);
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
                    rtbVar2 = rtbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(af0Var2, af0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(af0Var2, af0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(af0Var2, sye.t(ds7.p2, ds7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    rtbVar2 = rtbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            af0Var2.setRoundRadius(ol.M(50.0f));
                            z4 = z12;
                            af0Var2.q(cr5.p(a4d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            af0Var2.setRoundRadius(ol.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                oc0 oc0Var = new oc0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = yg7.s1(i2).X1(Long.valueOf(j3));
                                    oc0Var.n(X12);
                                    af0Var2.g(X12, oc0Var);
                                } else {
                                    TLRPC.Chat M02 = yg7.s1(i2).M0(Long.valueOf(-j3));
                                    oc0Var.l(M02);
                                    af0Var2.g(M02, oc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = uh3.n(peer);
                            oc0 oc0Var2 = new oc0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(af0Var2, sye.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        po2 a3 = sea.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = ol.M(40.0f);
                        int M6 = ol.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        af0Var2.setImageDrawable(a3);
                    }
                } else {
                    af0Var2.setRoundRadius(ol.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = cr5.i(pe4.w(ol.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = cr5.c(pe4.w(ol.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        cr5Var = null;
                        af0Var2.k(cr5Var, "100_100", null, null, null, 0);
                        j6.addView(af0Var2, sye.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: k3b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : uh3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i17 = 0; i17 < starsTransaction7.extended_media.size(); i17++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i17);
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
                                    arrayList3.add(new s87(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), rtbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new d4b(af0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        rtbVar2 = rtbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        af0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    cr5Var = c;
                    af0Var2.k(cr5Var, "100_100", null, null, null, 0);
                    j6.addView(af0Var2, sye.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: k3b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : uh3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i17 = 0; i17 < starsTransaction7.extended_media.size(); i17++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i17);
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
                                arrayList3.add(new s87(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), rtbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new d4b(af0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    rtbVar2 = rtbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    af0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = wtb.j5;
                ig4.w(textView, i3, rtbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z5, starsTransaction2));
                TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(ol.o());
                m.setGravity(17);
                uub.X(m, !positive ? wtb.lk : wtb.nk, rtbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, of6.L0(2131744673));
                } else if (starsTransaction2.failed) {
                    uub.X(m, wtb.nk, rtbVar2);
                    D0(spannableStringBuilder4, m, of6.L0(2131744753));
                } else if (starsTransaction2.pending) {
                    uub.X(m, wtb.pk, rtbVar2);
                    D0(spannableStringBuilder4, m, of6.L0(2131744696));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, sye.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : yg7.s1(i2).X1(Long.valueOf(uh3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : yg7.s1(i2).X1(Long.valueOf(uh3.n(starsTransaction2.received_by)));
                        boolean D = lhc.D(X13);
                        if (D) {
                            uub.X(m, wtb.G6, rtbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        ma6 ma6Var4 = new ma6(context2);
                        uub.X(ma6Var4, i3, rtbVar2);
                        ma6Var4.setTextSize(i4, 16.0f);
                        ma6Var4.setGravity(17);
                        uub.G(ma6Var4, wtb.Xc, rtbVar2);
                        ma6Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = lhc.l(X14);
                            L0 = of6.Z(2131754624, objArr);
                        } else {
                            L0 = of6.L0(2131754623);
                        }
                        ky0VarArr2 = ky0VarArr;
                        ma6Var4.setText(TextUtils.concat(ol.T2(L0), " ", ol.E2(ol.Q2(of6.L0(2131749371).replace(' ', (char) 160), new n3b(context2, ky0VarArr2)), true)));
                        linearLayout.addView(ma6Var4, sye.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        ky0VarArr2 = ky0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            uub.X(textView2, i3, rtbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, sye.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    dpb dpbVar62 = new dpb(context2, rtbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b42 = 16;
                    if (starGift != null) {
                    }
                } else {
                    ma6 ma6Var5 = new ma6(context2);
                    uub.X(ma6Var5, i3, rtbVar2);
                    ma6Var5.setTextSize(1, 14.0f);
                    ma6Var5.setGravity(17);
                    uub.G(ma6Var5, wtb.Xc, rtbVar2);
                    ma6Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) ol.T2(of6.Z(2131744583, cc.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == xgc.h(i2).e() || ne2.w(2, yg7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) ol.E2(ol.Q2(of6.L0(2131744582).replace(' ', (char) 160), new xm0(j2, i2, (byte) 3)), true));
                    }
                    ma6Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(ma6Var5, sye.t(-1, -2, 17, 36, 0, 36, 4));
                    ky0VarArr2 = ky0VarArr;
                    dpb dpbVar622 = new dpb(context2, rtbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b422 = 16;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                af0Var2.setImageDrawable(new d0b(af0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(af0Var2, sye.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(af0Var2.getImageReceiver(), starsTransaction.stargift, ds7.p2);
                j6.addView(af0Var2, sye.t(ds7.p2, ds7.p2, 17, 0, -8, 0, 10));
            }
        }
        rtbVar2 = rtbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = wtb.j5;
        ig4.w(textView3, i3, rtbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z5, starsTransaction2));
        TextView m2 = np8.m(linearLayout, textView3, sye.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(ol.o());
        m2.setGravity(17);
        uub.X(m2, !positive ? wtb.lk : wtb.nk, rtbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, sye.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        ky0VarArr2 = ky0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            uub.X(textView22, i3, rtbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, sye.t(-1, -2, 17, 36, 0, 36, 4));
        }
        dpb dpbVar6222 = new dpb(context2, rtbVar2);
        starGift = starsTransaction2.stargift;
        byte b4222 = 16;
        if (starGift != null) {
        }
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, rtb rtbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, rtbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, rtb rtbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = yg7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, rtbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        rjc c;
        if (z && (charSequence instanceof Spanned)) {
            for (mo2 mo2Var : (mo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), mo2.class)) {
                Drawable drawable = mo2Var.c;
                if (drawable != null && !(drawable instanceof rjc) && (c = rjc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(mo2Var.c.getBounds());
                    mo2Var.c = c;
                    mo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        lc9 lc9Var = this.c;
        if (lc9Var == null || this.V == null || lc9Var.getLayoutParams() == null) {
            return;
        }
        int y = z00.y(48.0f, this.c0, -ol.M(8.0f));
        int y2 = z00.y(48.0f, this.d0, -ol.M(8.0f));
        ol.w3(this.c, 0, y, 0, y2);
        lc9 lc9Var2 = this.c;
        int i = -y;
        lc9Var2.setPadding(lc9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, kfc kfcVar) {
        lc9 lc9Var;
        o1("FILL_BEFORE");
        mqa mqaVar = this.V;
        boolean z = mqaVar != null && mqaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        b3b v = b3b.v(this.currentAccount, false);
        tb tbVar = (tb) super.o0(getParentActivity());
        bec becVar = new bec(-2);
        becVar.c = tbVar;
        arrayList.add(becVar);
        arrayList.add(bec.k(this.j0));
        a61 a61Var = this.s0;
        if (a61Var != null) {
            a61Var.setVisibility(getMessagesController().l4.G2.f ? 0 : 8);
        }
        arrayList.add(bec.D(null));
        if (getMessagesController().l4.M2.f) {
            arrayList.add(yb.i(-4, getThemedColor(wtb.lk), ua2.b0(of6.M0(2131743407, null)), of6.M0(2131743408, null)));
            arrayList.add(bec.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            cq1.o(2131744846, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = w4b.b;
                bec L = bec.L(w4b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(bec.q(arrayList.size(), 33));
            } else if (!v.y) {
                bec c = bec.c(-3, R.drawable.arrow_more, of6.M0(2131744845, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(bec.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(bec.n(this.W, -2));
            if (z && (lc9Var = this.c) != null) {
                lc9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(bec.m(this.h0));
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
        bec G;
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
        final g4b g4bVar;
        final ky0[] ky0VarArr;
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
            b3b.v(this.currentAccount, false).r();
            j05.a1(true, nk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            b3b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (yg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new oh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(r4b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                b3b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new le7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(w4b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            rtb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            ky0 i8 = np8.i(parentActivity, false, 1, resourceProvider);
            ky0[] ky0VarArr2 = new ky0[1];
            LinearLayout m = wt2.m(parentActivity, 1);
            m.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, sye.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            g4b g4bVar2 = new g4b(zArr3, ky0VarArr2);
            ds7.f(i7).a(g4bVar2, ds7.B3);
            long n = uh3.n(starsSubscription.peer);
            af0 af0Var = new af0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = yg7.s1(i7).X1(Long.valueOf(n));
                String r = lhc.r(X1);
                boolean v = lhc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = yg7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                af0Var.setRoundRadius(ol.M(21.0f));
                zArr2 = zArr;
                af0Var.q(cr5.p(a4d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                af0Var.setRoundRadius(ol.M(50.0f));
                oc0 oc0Var = new oc0((rtb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = yg7.s1(i7).M0(Long.valueOf(-n));
                    oc0Var.p(M02);
                    af0Var.g(M02, oc0Var);
                    frameLayout.addView(af0Var, sye.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    uub.x(frameLayout, drawable, wtb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, sye.e(28, 28, 17));
                        imageView.setTranslationX(ol.M(34.0f));
                        imageView.setTranslationY(ol.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, sye.e(28, 28, 17));
                        imageView2.setTranslationX(ol.M(34.0f));
                        imageView2.setTranslationY(ol.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    ig4.w(textView, wtb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(of6.M0(2131744614, null));
                    }
                    m.addView(textView, sye.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    uub.X(textView2, wtb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, of6.a0(null, null, 2131744626, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, of6.a0(null, null, 2131744626, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, sye.t(-1, -2, 17, 20, 0, 20, 4));
                    dpb dpbVar = new dpb(parentActivity, resourceProvider);
                    ma6 ma6Var = new ma6(parentActivity, resourceProvider);
                    ma6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
                    ma6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = wtb.Xc;
                    uub.X(ma6Var, i10, resourceProvider);
                    uub.G(ma6Var, i10, resourceProvider);
                    ma6Var.setTextSize(1, 14.0f);
                    ma6Var.setSingleLine(true);
                    ma6Var.setDisablePaddingsOffsetY(true);
                    dd0 dd0Var = new dd0(24.0f, i7, ma6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = yg7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || lhc.z(X12);
                        str4 = lhc.r(X12);
                        dd0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = yg7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        dd0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new h4b(ky0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    ma6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        dpbVar.m(ma6Var, of6.M0(i2 < 0 ? 2131744638 : z ? 2131744648 : 2131744653, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        dpbVar.g(of6.M0(z ? 2131744646 : 2131744651, null), starsSubscription.title, null, null);
                    }
                    dpbVar.g(of6.M0(2131744619, str3), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), of6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744612;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744613 : 2131744611;
                    }
                    dpbVar.g(of6.M0(i4, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), of6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(dpbVar, sye.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    ma6 ma6Var2 = new ma6(activity2, resourceProvider);
                    int i11 = wtb.z6;
                    uub.X(ma6Var2, i11, resourceProvider);
                    uub.G(ma6Var2, i10, resourceProvider);
                    ma6Var2.setTextSize(1, 14.0f);
                    ma6Var2.setText(ol.O2(of6.M0(2131744569, null), -1, 0, new m9(activity2, (byte) 5), null));
                    ma6Var2.setGravity(17);
                    m.addView(ma6Var2, sye.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        g4bVar = g4bVar2;
                        ky0VarArr = ky0VarArr2;
                        i5 = i7;
                        ma6 ma6Var3 = new ma6(activity2, resourceProvider);
                        uub.X(ma6Var3, i11, resourceProvider);
                        uub.G(ma6Var3, i10, resourceProvider);
                        ma6Var3.setTextSize(1, 14.0f);
                        ma6Var3.setText(of6.a0(null, null, 2131744628, of6.u(starsSubscription.until_date, false)));
                        ma6Var3.setSingleLine(false);
                        ma6Var3.setMaxLines(4);
                        ma6Var3.setGravity(17);
                        m.addView(ma6Var3, sye.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            a61 a61Var = new a61(resourceProvider, activity2, true);
                            a61Var.setRoundRadius(24);
                            r5 = 0;
                            a61Var.i(of6.M0(2131744654, null), false, true);
                            m.addView(a61Var, sye.o(-1, 48));
                            a61Var.setOnClickListener(new k83(a61Var, starsSubscription, i5, ky0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = m;
                            ky0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v3b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ds7.f(i5).n(g4bVar, ds7.B3);
                                }
                            });
                            ky0VarArr[r5].F();
                            S = LaunchActivity.S();
                            if (!ol.P1() && !ol.t1(S)) {
                                ky0VarArr[r5].U(S);
                            }
                            ky0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        ma6 ma6Var4 = new ma6(activity2, resourceProvider);
                        uub.X(ma6Var4, i11, resourceProvider);
                        uub.G(ma6Var4, i10, resourceProvider);
                        ma6Var4.setTextSize(1, 14.0f);
                        ma6Var4.setText(of6.a0(null, null, z2 ? 2131744649 : 2131744624, of6.u(starsSubscription.until_date, false)));
                        ma6Var4.setSingleLine(false);
                        ma6Var4.setMaxLines(4);
                        ma6Var4.setGravity(17);
                        m.addView(ma6Var4, sye.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        a61 a61Var2 = new a61(resourceProvider, activity2, true);
                        a61Var2.i(of6.M0(z2 ? 2131744650 : 2131744625, null), false, true);
                        m.addView(a61Var2, sye.o(-1, 48));
                        g4bVar = g4bVar2;
                        ky0VarArr = ky0VarArr2;
                        t3b t3bVar = new t3b(a61Var2, i7, starsSubscription, ky0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        a61Var2.setOnClickListener(t3bVar);
                    } else {
                        g4bVar = g4bVar2;
                        ky0VarArr = ky0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            ma6 ma6Var5 = new ma6(activity2, resourceProvider);
                            uub.X(ma6Var5, wtb.nk, resourceProvider);
                            uub.G(ma6Var5, i10, resourceProvider);
                            ma6Var5.setTextSize(1, 14.0f);
                            ma6Var5.setText(of6.M0(z ? 2131744647 : 2131744652, null));
                            ma6Var5.setSingleLine(false);
                            ma6Var5.setMaxLines(4);
                            ma6Var5.setGravity(17);
                            m.addView(ma6Var5, sye.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            ma6 ma6Var6 = new ma6(activity2, resourceProvider);
                            uub.X(ma6Var6, wtb.nk, resourceProvider);
                            uub.G(ma6Var6, i10, resourceProvider);
                            ma6Var6.setTextSize(1, 14.0f);
                            ma6Var6.setText(of6.M0(2131744641, null));
                            ma6Var6.setSingleLine(false);
                            ma6Var6.setMaxLines(4);
                            ma6Var6.setGravity(17);
                            m.addView(ma6Var6, sye.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                a61 a61Var3 = new a61(resourceProvider, activity2, true);
                                a61Var3.i(of6.M0(2131744623, null), false, true);
                                m.addView(a61Var3, sye.o(-1, 48));
                                a61Var3.setOnClickListener(new ie(a61Var3, starsSubscription, i5, ky0VarArr, chat4, str2));
                            }
                        } else {
                            ma6 ma6Var7 = new ma6(activity2, resourceProvider);
                            uub.X(ma6Var7, i11, resourceProvider);
                            uub.G(ma6Var7, i10, resourceProvider);
                            ma6Var7.setTextSize(1, 14.0f);
                            ma6Var7.setText(of6.a0(null, null, 2131744644, of6.u(starsSubscription.until_date, false)));
                            ma6Var7.setSingleLine(false);
                            ma6Var7.setMaxLines(4);
                            ma6Var7.setGravity(17);
                            m.addView(ma6Var7, sye.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final a61 a61Var4 = new a61(resourceProvider, activity2, false);
                            a61Var4.i(of6.M0(2131744645, null), false, true);
                            a61Var4.setTextColorKey(wtb.nk);
                            m.addView(a61Var4, sye.o(-1, 48));
                            a61Var4.setOnClickListener(new View.OnClickListener() { // from class: u3b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final a61 a61Var5 = a61Var4;
                                    if (a61Var5.R) {
                                        return;
                                    }
                                    a61Var5.setLoading(true);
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
                                    final ky0[] ky0VarArr3 = ky0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: z3b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            ol.d3(new eu9(i12, a61Var5, tLObject, starsSubscription2, z4, z5, ky0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = m;
                    ky0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v3b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ds7.f(i5).n(g4bVar, ds7.B3);
                        }
                    });
                    ky0VarArr[r5].F();
                    S = LaunchActivity.S();
                    if (!ol.P1()) {
                        ky0VarArr[r5].U(S);
                    }
                    ky0VarArr[r5].show();
                }
                TLRPC.User X13 = yg7.s1(i7).X1(Long.valueOf(n));
                oc0Var.q(X13);
                af0Var.g(X13, oc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(af0Var, sye.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            uub.x(frameLayout, drawable3, wtb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            ig4.w(textView3, wtb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, sye.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            uub.X(textView22, wtb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, sye.t(-1, -2, 17, 20, 0, 20, 4));
            dpb dpbVar2 = new dpb(parentActivity, resourceProvider);
            ma6 ma6Var8 = new ma6(parentActivity, resourceProvider);
            ma6Var8.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
            ma6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = wtb.Xc;
            uub.X(ma6Var8, i102, resourceProvider);
            uub.G(ma6Var8, i102, resourceProvider);
            ma6Var8.setTextSize(1, 14.0f);
            ma6Var8.setSingleLine(true);
            ma6Var8.setDisablePaddingsOffsetY(true);
            dd0 dd0Var2 = new dd0(24.0f, i7, ma6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(dd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new h4b(ky0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            ma6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            dpbVar2.g(of6.M0(2131744619, str3), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), of6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744612;
            dpbVar2.g(of6.M0(i4, null), of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), of6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(dpbVar2, sye.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            ma6 ma6Var22 = new ma6(activity22, resourceProvider);
            int i112 = wtb.z6;
            uub.X(ma6Var22, i112, resourceProvider);
            uub.G(ma6Var22, i102, resourceProvider);
            ma6Var22.setTextSize(1, 14.0f);
            ma6Var22.setText(ol.O2(of6.M0(2131744569, null), -1, 0, new m9(activity22, (byte) 5), null));
            ma6Var22.setGravity(17);
            m.addView(ma6Var22, sye.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = m;
            ky0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v3b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ds7.f(i5).n(g4bVar, ds7.B3);
                }
            });
            ky0VarArr[r5].F();
            S = LaunchActivity.S();
            if (!ol.P1()) {
            }
            ky0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (yg7.s1(this.currentAccount).w2()) {
            i5.b(this.currentAccount);
        } else {
            new v4b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new v4b(context, this.resourceProvider).show();
    }

    public final void P0() {
        b3b.v(this.currentAccount, false).r();
        j05.a1(true, nk0.a(this.currentAccount).b());
    }

    public final void Q0(bec becVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                b41.b0(this).I(R.raw.stars_topup, of6.M0(2131744802, null), ol.T2(of6.G((int) becVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                b3b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                b41.b0(this).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
            }
        }
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = ol.M(238.0f);
        mqa mqaVar = new mqa(context);
        this.V = mqaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        mqaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qo5 qo5Var = this.parentLayout;
            this.c0 = (qo5Var == null || !((ActionBarLayout) qo5Var).T0) ? ol.m : 0;
            this.d0 = ol.n;
        }
        byte b2 = 19;
        this.V.setGeometry(new xt8(this, b2));
        this.V.A(-z00.y(48.0f, this.c0, -ol.M(8.0f)), -z00.y(48.0f, this.d0, -ol.M(8.0f)));
        mqa mqaVar2 = this.V;
        mqaVar2.getClass();
        this.W = new xv8((byte) 8, context, mqaVar2);
        this.U = new d5b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        byte b3 = 9;
        this.h0 = new xv8(b3, context, this);
        super.createView(context);
        u45 u45Var = this.s;
        getBaseSimpleGlass().j(u45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new bh0(this, new b4b(u45Var, b), b3);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        mqa mqaVar3 = this.V;
        mqaVar3.addView(this.X, mqaVar3.indexOfChild(view), sye.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        f3b f3bVar = new f3b(this, b);
        j63 j63Var = j63.h;
        cn0 cn0Var = new cn0(0, f3bVar, j63Var, 380L, false);
        this.Y = cn0Var;
        this.Z = new cn0(1, new f3b(this, c3 == true ? 1 : 0), j63Var, 380L, false);
        this.a0 = new cn0(2, new f3b(this, (byte) 2), j63Var, 380L, false);
        cn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new lu7(this, (byte) 28));
        r1();
        gm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(h0e.l(this.resourceProvider));
        c4.r(ol.M(9.66f));
        c4.s(ol.M(18.0f));
        view.setBackground(c4);
        qo5 qo5Var2 = this.parentLayout;
        if (qo5Var2 != null && ((ActionBarLayout) qo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        zv4 zv4Var = new zv4(context, 1, 2);
        this.T = zv4Var;
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, sye.d(ds7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(of6.M0(2131743854, null), ol.E2(ol.O2(of6.M0(2131743851, null), -1, 0, new yg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 11));
        lm4 lm4Var = new lm4(getParentActivity());
        this.i0 = lm4Var;
        this.s.addView(lm4Var, sye.c(-1.0f, -1));
        b3b v = b3b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ol.M(24.0f), 0, ol.M(10.0f));
        un unVar = new un(getParentActivity(), false, true, false);
        this.l0 = unVar;
        unVar.setTypeface(ol.o());
        this.l0.setTextSize(ol.M(32.0f));
        this.l0.setGravity(17);
        uub.U(this.l0, wtb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        kr5 kr5Var = new kr5(42.0f, this.currentAccount, this.l0);
        k79 k79Var = new k79(R.raw.star_reaction, ol.M(42.0f), ol.M(42.0f));
        ImageReceiver imageReceiver = kr5Var.b;
        imageReceiver.g0(k79Var);
        imageReceiver.M(2);
        kr5Var.f = false;
        kr5Var.h = -ol.M(3.0f);
        this.k0.setSpan(kr5Var, 0, 1, 33);
        this.j0.addView(this.l0, sye.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(of6.M0(2131742334, null));
        uub.X(this.m0, wtb.z6, this.resourceProvider);
        this.j0.addView(this.m0, sye.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        z56 z56Var = new z56((byte) 27, getParentActivity(), this);
        this.o0 = z56Var;
        frameLayout2.addView(z56Var);
        a61 a61Var = new a61(this.resourceProvider, getParentActivity(), true);
        this.p0 = a61Var;
        a61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: m3b
            public final /* synthetic */ e5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                Context context2 = context;
                e5b e5bVar = this.b;
                switch (b4) {
                    case 0:
                        e5bVar.N0(context2);
                        break;
                    default:
                        e5bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, sye.e(-1, 48, ds7.D1));
        kub kubVar = new kub(b2, getParentActivity(), this);
        this.q0 = kubVar;
        frameLayout2.addView(kubVar);
        a61 a61Var2 = new a61(this.resourceProvider, getParentActivity(), true);
        this.r0 = a61Var2;
        a61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new mo2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131744608, null));
        this.r0.i(spannableStringBuilder, false, true);
        a61 a61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        a61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: m3b
            public final /* synthetic */ e5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c5;
                Context context2 = context;
                e5b e5bVar = this.b;
                switch (b4) {
                    case 0:
                        e5bVar.N0(context2);
                        break;
                    default:
                        e5bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, sye.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        a61 a61Var4 = new a61(this.resourceProvider, getParentActivity(), true);
        this.n0 = a61Var4;
        a61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new mo2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) of6.M0(2131744665, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: r3b
            public final /* synthetic */ e5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                e5b e5bVar = this.b;
                switch (b4) {
                    case 0:
                        e5bVar.presentFragment(new yt0(0, e5bVar.getUserConfig().e()));
                        break;
                    default:
                        e5bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, sye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, sye.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        a61 a61Var5 = new a61(this.resourceProvider, getParentActivity(), false);
        this.s0 = a61Var5;
        a61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new mo2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) of6.M0(2131743852, null));
        this.s0.i(spannableStringBuilder3, false, true);
        a61 a61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        a61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: r3b
            public final /* synthetic */ e5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c6;
                e5b e5bVar = this.b;
                switch (b4) {
                    case 0:
                        e5bVar.presentFragment(new yt0(0, e5bVar.getUserConfig().e()));
                        break;
                    default:
                        e5bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, sye.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        iu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.w3;
        int i4 = ds7.B3;
        int i5 = ds7.A3;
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
            b3b v = b3b.v(this.currentAccount, false);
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
        if (i == ds7.z3) {
            p1();
        } else if (i == ds7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // v45
    public final void h0() {
        mqa mqaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (mqaVar = this.V) != null && this.b0 != -1) {
            mqaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // v45
    public final void i0() {
        this.s.addView(this.V, sye.c(-1.0f, -1));
        this.V.v(this.c, new f3b(this, (byte) 3));
        mqa mqaVar = this.V;
        d5b d5bVar = this.U;
        mqaVar.y(d5bVar, d5bVar.b, new bqa((byte) 10));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mqa mqaVar = this.V;
        return mqaVar == null || motionEvent == null || mqaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // v45
    public final rc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new qn8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // v45
    public final u86 l0(Context context) {
        mqa mqaVar = this.V;
        mqaVar.getClass();
        return new eh2((Object) mqaVar, (byte) 5);
    }

    @Override // v45
    public final w0b m0() {
        return new l4b(getParentActivity(), 75, 1);
    }

    @Override // v45
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = np8.p("Stars event=", str, " row=");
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
            xv8 xv8Var = this.W;
            p.append((xv8Var == null || xv8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            xv8 xv8Var2 = this.W;
            p.append(xv8Var2 == null ? 0 : xv8Var2.getTop());
            p.append(" boundaryHeight=");
            xv8 xv8Var3 = this.W;
            p.append(xv8Var3 != null ? xv8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            mqa mqaVar = this.V;
            if (mqaVar.a) {
                mqaVar.b = Math.max(mqaVar.b, 30);
                mqaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.w3);
        ds7.f(this.currentAccount).b(this, ds7.z3);
        ds7.f(this.currentAccount).b(this, ds7.A3);
        ds7.f(this.currentAccount).b(this, ds7.B3);
        ds7.f(this.currentAccount).b(this, ds7.D3);
        b3b.v(this.currentAccount, false).Q(true);
        b3b.v(this.currentAccount, false).P();
        b3b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.w3);
        ds7.f(this.currentAccount).n(this, ds7.z3);
        ds7.f(this.currentAccount).n(this, ds7.A3);
        ds7.f(this.currentAccount).n(this, ds7.B3);
        ds7.f(this.currentAccount).n(this, ds7.D3);
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zv4 zv4Var = this.T;
        if (zv4Var != null) {
            zv4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        zv4 zv4Var = this.T;
        if (zv4Var != null) {
            zv4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        b3b v = b3b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(of6.M0(v.m().amount > 0 ? 2131744793 : 2131744794, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // v45
    public final float q0() {
        lc9 lc9Var = this.c;
        if (lc9Var == null) {
            return 0.0f;
        }
        return lc9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        z56 z56Var = this.o0;
        if (z2) {
            z56Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: y3b
                public final /* synthetic */ e5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    e5b e5bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                e5bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                e5bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: y3b
                public final /* synthetic */ e5b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    e5b e5bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                e5bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                e5bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        z56Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // v45
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = ol.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // v45
    public final void s0(boolean z) {
        cn0 cn0Var = this.a0;
        if (cn0Var == null || cn0Var.f == z) {
            return;
        }
        cn0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.Y;
        float f = cn0Var == null ? 0.0f : cn0Var.e;
        cn0 cn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (cn0Var2 != null ? cn0Var2.e : 0.0f)) * ol.M(44.0f)));
    }

    @Override // v45
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        mqa mqaVar = this.V;
        this.f0 = mqaVar != null && mqaVar.f0;
        lc9 lc9Var = this.c;
        if (lc9Var != null && this.Q >= 0) {
            this.R -= lc9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
