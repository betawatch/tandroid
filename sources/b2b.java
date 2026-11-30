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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b2b extends j25 implements ap7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public fu4 T;
    public a2b U;
    public ina V;
    public vs8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public vs8 h0;
    public pk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public TextView m0;
    public d51 n0;
    public f36 o0;
    public d51 p0;
    public drb q0;
    public d51 r0;
    public d51 s0;
    public boolean t0;
    public boolean u0;
    public vb v0;
    public int b0 = -1;
    public final epa g0 = new epa((Object) this, (byte) 11);

    public b2b() {
        this.N = true;
    }

    public static void B0(xlb xlbVar, int i, TL_stars.StarGift starGift, kqb kqbVar) {
        TextView textView = (TextView) ((ulb) xlbVar.g(sc6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        cc6 cc6Var = new cc6(textView, gl.M(90.0f), 0, kqbVar);
        cc6Var.a(pqb.p1(0.21f, textView.getPaint().getColor()), pqb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(cc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? sc6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : sc6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? sc6.H(',', "Gift2Availability2ValueNone", i3) : sc6.K("Gift2Availability4Value", i2, ',', sc6.E(i3, ',')));
                return;
            }
        }
        final wza v = wza.v(i, false);
        final long j = starGift.id;
        final ak9 ak9Var = new ak9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final ap7[] ap7VarArr = new ap7[1];
        ap7VarArr[0] = new ap7() { // from class: iza
            @Override // ap7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                wza wzaVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ep7.H3) || (G = (wzaVar = wza.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ep7.f(wzaVar.a).n(ap7VarArr[0], i6);
                ak9Var.a(G);
            }
        };
        int i4 = v.a;
        ep7 f = ep7.f(i4);
        ap7 ap7Var = ap7VarArr[0];
        int i5 = ep7.H3;
        f.a(ap7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ep7.f(i4).n(ap7VarArr[0], i5);
            ak9Var.a(G);
        }
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new g1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder F0(TL_stars.StarsAmount starsAmount) {
        return G0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(sc6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(sc6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(sc6.E(Math.abs(j3), c)));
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

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(sc6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + gl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(sc6.E(Math.abs(j2), c)));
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

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) sc6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(sc6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131744733, null));
        return spannableStringBuilder;
    }

    public static String J0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(sc6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return sc6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return sc6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return sc6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            return sc6.M0(starsTransaction.reaction ? 2131744593 : 2131744594, null);
        }
        if (starsTransaction.paid_message) {
            return sc6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return sc6.M0(2131744608, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return sc6.M0(2131744853, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return sc6.a0(null, null, 2131744810, bc.I0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return sc6.M0(2131749868, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return sc6.M0(z3 ? 2131749867 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null);
            }
            return sc6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? 2131749869 : starsTransaction.stargift_upgrade ? 2131749861 : 2131749862, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return sc6.M0(2131744812, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return sc6.M0(2131744742, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return sc6.M0(cec.D(ce7.s1(i).X1(Long.valueOf(fg3.n(starsTransaction.sent_by)))) ? 2131744750 : 2131744751, null);
            }
            return sc6.M0(2131744751, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = fg3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = pdc.t0;
            if (n >= 0) {
                return cec.r(ce7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = ce7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? sc6.M0(2131744610, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? sc6.M0(2131744611, null) : sc6.M0(2131744572, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744600;
                return sc6.M0(i2, null);
            }
        }
        i2 = 2131744570;
        return sc6.M0(i2, null);
    }

    public static SpannableStringBuilder Q0(CharSequence charSequence, float f) {
        return R0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        fn2 fn2Var = new fn2(R.drawable.diamond, 0);
        fn2Var.d = false;
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.H = f3;
        fn2Var.I = f;
        fn2Var.J = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "💎", "💎️");
        gl.J2(spannableStringBuilder, "💎", "💎 ");
        gl.J2(spannableStringBuilder, spannableString, "💎");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder S0(CharSequence charSequence) {
        return T0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return X0(false, charSequence, f, fn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, boolean z) {
        return W0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return W0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder W0(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return X0(z, charSequence, f, fn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr, float f2, float f3) {
        fn2 fn2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            fn2Var = new fn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (fn2VarArr != null) {
                fn2VarArr[0] = fn2Var;
            }
        }
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.H = f3;
        if (z) {
            fn2Var.d = false;
            float f4 = f * 0.2f;
            fn2Var.I = f4;
            fn2Var.J = f4;
        } else {
            fn2Var.I = f;
            fn2Var.J = f;
        }
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Y0(boolean z, String str, fn2[] fn2VarArr) {
        fn2 fn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            fn2Var = new fn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            fn2Var.I = f;
            fn2Var.J = f;
        }
        if (z) {
            fn2Var.d = false;
        }
        if (fn2VarArr != null) {
            fn2VarArr[0] = fn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(TL_stars.StarsAmount starsAmount, String str, fn2[] fn2VarArr) {
        return a1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, fn2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder a1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
        int i;
        String str;
        fn2 fn2Var;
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
        if (fn2VarArr != null) {
            fn2Var = fn2VarArr[0];
            if (fn2Var == null) {
                if (fn2VarArr.length > 0) {
                    fn2Var = new fn2(i, 0);
                    fn2VarArr[0] = fn2Var;
                }
            }
            fn2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            fn2Var.I = f;
            fn2Var.J = f;
            spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
            gl.J2(spannableStringBuilder, "⭐", "⭐️");
            gl.J2(spannableStringBuilder, "⭐", "⭐ ");
            gl.J2(spannableStringBuilder, spannableString, "⭐");
            gl.J2(spannableStringBuilder, "XTR", "XTR ");
            gl.J2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        fn2Var = new fn2(i, 0);
        fn2Var.d = false;
        if (z) {
        }
        fn2Var.I = f;
        fn2Var.J = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static u0b b1(de0 de0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final qk3 qk3Var = new qk3(z, i, str, imageReceiver, new boolean[1]);
        qk3Var.run();
        final byte b2 = 0;
        return new u0b(ep7.f(i).h(de0Var, z ? ep7.Z2 : ep7.Y2, new gfc() { // from class: t0b
            @Override // gfc
            public final void a(Object obj) {
                byte b3 = b2;
                qk3 qk3Var2 = qk3Var;
                switch (b3) {
                    case 0:
                        qk3Var2.run();
                        break;
                    default:
                        qk3Var2.run();
                        break;
                }
            }
        }), ep7.f(i).h(de0Var, ep7.y0, new gfc() { // from class: t0b
            @Override // gfc
            public final void a(Object obj) {
                byte b3 = b;
                qk3 qk3Var2 = qk3Var;
                switch (b3) {
                    case 0:
                        qk3Var2.run();
                        break;
                    default:
                        qk3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void c1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        b1(de0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void d1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = tc4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(io5.b(document), me4.m(i, i, "_"), io5.c(x, document), me4.m(i, i, "_"), vp3.d(document.thumbs, pqb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void e1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        d1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static u0b f1(de0 de0Var, ImageReceiver imageReceiver, int i) {
        return b1(de0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void g1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        b1(de0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, kqb kqbVar) {
        int i2;
        if (context == null) {
            return;
        }
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(0, gl.M(20.0f), 0, gl.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, que.t(-1, ep7.f2, 7, 0, 0, 0, 10));
        i1b i1bVar = new i1b(context, 70, 0);
        frameLayout.addView(i1bVar, que.c(-1.0f, -1));
        fu4 fu4Var = new fu4(context, 1, 2);
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        fu4Var.setStarParticlesView(i1bVar);
        frameLayout.addView(fu4Var, que.d(ep7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        fu4Var.setPaused(false);
        TextView textView = new TextView(context);
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        nx0[] nx0VarArr = new nx0[1];
        textView.setText(sc6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = km8.m(j2, textView, que.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(pqb.b0(gl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(gl.M(4.0f), 0, gl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(gl.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(sc6.H(' ', "BoostingBoostsCount", i3)));
        fn2 fn2Var = new fn2(R.drawable.mini_boost_badge, 2);
        float M = gl.M(0.66f);
        fn2Var.r = 0.0f;
        fn2Var.s = M;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, que.t(-2, 20, 17, 20, 4, 20, 4));
        xlb xlbVar = new xlb(context, kqbVar);
        xlbVar.o(sc6.M0(2131753612, null), i, j, new e0b(nx0VarArr, j, (byte) 6));
        xlbVar.g(sc6.M0(2131753611, null), sc6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = sc6.M0(2131753600, null);
            String M02 = sc6.M0(2131753599, null);
            i2 = 1;
            fr6 fr6Var = new fr6((Object) nx0VarArr, j, (Object) boost, (byte) 28);
            nx0VarArr = nx0VarArr;
            xlbVar.j(M0, M02, fr6Var);
        } else {
            i2 = 1;
        }
        String M03 = sc6.M0(2131753647, null);
        String format = sc6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = sc6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        xlbVar.g(M03, sc6.a0(null, null, 2131742406, objArr), null, null);
        String M04 = sc6.M0(2131753592, null);
        String format3 = sc6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = sc6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        xlbVar.g(M04, sc6.a0(null, null, 2131742406, objArr2), null, null);
        j2.addView(xlbVar, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        s76 s76Var = new s76(context, kqbVar);
        nrb.X(s76Var, pqb.z6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setTextSize(i2, 14.0f);
        s76Var.setText(gl.O2(sc6.M0(2131744575, null), -1, 0, new zf1(context, b), null));
        s76Var.setGravity(17);
        j2.addView(s76Var, que.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.i(sc6.M0(2131747550, null), false, true);
        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 5));
        j2.addView(d51Var, que.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = j2;
        nx0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!gl.P1() && !gl.t1(S)) {
            nx0VarArr[0].X(S);
        }
        fu4Var.setPaused(false);
        nx0VarArr[0].show();
        nx0VarArr[0].n(new epa((Object) fu4Var, (byte) 12));
    }

    public static s6a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, zec zecVar, kqb kqbVar) {
        oj ojVar = oj.a;
        s6a s6aVar = new s6a(context, kqbVar, i, tL_starGiftUnique == null ? nj.h(ce7.s1(i).l4.o.f(), ojVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(oj.b) : tL_starGiftUnique.getResellAmount(ojVar), new tw9(zecVar, r8, (byte) 12));
        s6a[] s6aVarArr = {s6aVar};
        s6aVar.show();
        return s6aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final zec zecVar, kqb kqbVar) {
        nx0[] nx0VarArr;
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        d51 d51Var = null;
        textView.setText(sc6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i = pqb.G6;
        nrb.X(textView, i, kqbVar);
        linearLayout.addView(textView, que.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        hw7 hw7Var = new hw7(context, kqbVar);
        hw7Var.setForceForceUseCenter(true);
        hw7Var.setText(sc6.M0(2131747452, null));
        hw7Var.setLeftPadding(gl.M(36.0f));
        nrb.X(editTextBoldCursor, i, kqbVar);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = gl.M(16.0f);
        editTextBoldCursor.setPadding(gl.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        nrb.C(editTextBoldCursor, pqb.lg, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        editTextBoldCursor.setGravity(sc6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(hw7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, que.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, que.p(-1, -2, 1.0f, ep7.D1));
        hw7Var.e(editTextBoldCursor);
        hw7Var.addView(linearLayout2, que.e(-1, -2, 48));
        linearLayout.addView(hw7Var, que.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        nrb.X(textView2, pqb.A6, null);
        hw7Var.addView(textView2, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        s76 s76Var = new s76(context, null);
        s76Var.setText(gl.E2(gl.O2(sc6.M0(2131747454, null), -1, 0, new zf1(context, (byte) 18), null), true));
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.z6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        linearLayout.addView(s76Var, que.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d51 i2 = mqb.i(24, kqbVar, context, true);
        i2.i(sc6.M0(j > 0 ? 2131747450 : 2131747456, null), false, true);
        linearLayout.addView(i2, que.o(-1, 48));
        if (j > 0 && z) {
            d51 i3 = mqb.i(24, kqbVar, context, false);
            i3.i(sc6.M0(2131747455, null), false, false);
            linearLayout.addView(i3, que.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            d51Var = i3;
        }
        h.O = linearLayout;
        final nx0[] nx0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new h1b(editTextBoldCursor, hw7Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: l0b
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
                zecVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new o0b(editTextBoldCursor2, nx0VarArr2, (byte) 1));
                return true;
            }
        });
        m0b m0bVar = new m0b(zArr, zecVar, editTextBoldCursor, i2, nx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(m0bVar);
        if (d51Var != null) {
            d51 d51Var2 = d51Var;
            m0b m0bVar2 = new m0b(zArr, zecVar, d51Var2, editTextBoldCursor2, nx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            nx0VarArr = nx0VarArr2;
            d51Var2.setOnClickListener(m0bVar2);
        } else {
            nx0VarArr = nx0VarArr2;
        }
        nx0VarArr[0].J();
        nx0VarArr[0].setOnDismissListener(new cf4(editTextBoldCursor2, (byte) 3));
        nx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        gl.e3(new o0b(nx0VarArr, editTextBoldCursor2), Q instanceof cv1 ? ((cv1) Q).ea() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f49  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0fab  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x107b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x10b3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10d7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x10be  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1087  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1069  */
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
    public static nx0 k1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final kqb kqbVar) {
        nx0 nx0Var;
        nx0[] nx0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        kqb kqbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        io5 io5Var;
        io5 c;
        int i3;
        nx0[] nx0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        kqb kqbVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        nx0[] nx0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        xlb xlbVar;
        xlb xlbVar2;
        xlb xlbVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        TLRPC.Chat M0;
        int i6;
        io5 c2;
        xlb xlbVar4;
        nx0[] nx0VarArr4;
        final int i7;
        final nx0[] nx0VarArr5;
        int i8;
        long j4;
        xlb xlbVar5;
        final nx0[] nx0VarArr6;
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
        nx0 nx0Var2 = new nx0(kqbVar, context, false, false);
        nx0Var2.J();
        nx0[] nx0VarArr7 = new nx0[1];
        final LinearLayout j6 = ck9.j(context, 1);
        j6.setPadding(0, gl.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, gl.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                tl tlVar = new tl(gl.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                nx0VarArr = nx0VarArr7;
                nx0Var = nx0Var2;
                z0b z0bVar = new z0b(context, matrix, radialGradient, paint, tlVar);
                tlVar.l(z0bVar);
                tlVar.i(stargiftattributepattern.document, false);
                z0bVar.setOrientation(1);
                de0 de0Var = new de0(context);
                e1(de0Var.getImageReceiver(), starsTransaction.stargift, ep7.p2);
                z0bVar.addView(de0Var, que.t(ep7.p2, ep7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    g1f.a(de0Var);
                    de0Var.setOnClickListener(new zd((Object) context, i, (Object) tL_starGiftUnique, (byte) 17));
                }
                TextView b = y2f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                z0bVar.addView(b, que.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = y2f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(sc6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                z0bVar.addView(b2, que.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = y2f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(V0(starsAmount3, TextUtils.concat(positive ? "+" : "", F0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    C0(spannableStringBuilder, b3, sc6.L0(2131744679));
                } else if (starsTransaction.failed) {
                    C0(spannableStringBuilder, b3, sc6.L0(2131744759));
                } else if (starsTransaction.pending) {
                    C0(spannableStringBuilder, b3, sc6.L0(2131744702));
                }
                b3.setText(spannableStringBuilder);
                z0bVar.addView(b3, que.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(z0bVar, que.o(-1, -2));
                kqbVar2 = kqbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z9;
                z4 = z12;
                nx0VarArr2 = nx0VarArr;
                xlb xlbVar6 = new xlb(context2, kqbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    kqbVar3 = kqbVar2;
                    viewGroup = linearLayout;
                    final nx0[] nx0VarArr8 = nx0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                        xlb xlbVar7 = xlbVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                xlbVar7.e(sc6.L0(2131754216), sc6.L0(2131744580));
                                xlbVar3 = xlbVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                xlbVar7.e(sc6.L0(2131746938), sc6.L0(2131744580));
                                xlbVar3 = xlbVar7;
                            } else {
                                xlbVar3 = xlbVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    xlbVar7.e(sc6.L0(2131744610), sc6.L0(2131744580));
                                    xlbVar3 = xlbVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            s76 s76Var = new s76(context3, kqbVar3);
                            s76Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                            s76Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = pqb.Xc;
                            nrb.X(s76Var, i11, kqbVar3);
                            nrb.G(s76Var, i11, kqbVar3);
                            s76Var.setTextSize(1, 14.0f);
                            s76Var.setSingleLine(true);
                            s76Var.setDisablePaddingsOffsetY(true);
                            gc0 gc0Var = new gc0(24.0f, i5, s76Var);
                            String L02 = sc6.L0(z3 ? 2131744577 : 2131744574);
                            in2 a = w1b.a(24, "fragment");
                            int M = gl.M(16.0f);
                            int M2 = gl.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            gc0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(gc0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new b1b(nx0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            s76Var.setText(spannableStringBuilder2);
                            xlbVar7.m(s76Var, sc6.L0(2131744582));
                            xlbVar3 = xlbVar7;
                        } else {
                            z7 = z3;
                            xlbVar7.e(sc6.L0(2131750473), sc6.L0(2131744580));
                            xlbVar3 = xlbVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.date * 1000))), sc6.L0(2131744609));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(xlbVar3, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        d51 d51Var = new d51(context4, kqbVar3);
                        d51Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(d51Var, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        nx0 nx0Var3 = nx0Var;
                        nx0Var3.O = viewGroup3;
                        nx0VarArr3[r3] = nx0Var3;
                        nx0Var3.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        nx0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!gl.P1()) {
                        }
                        nx0VarArr3[0].show();
                        return nx0VarArr3[0];
                    }
                    final long n = fg3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        xlbVar6.o(sc6.L0(positive ? 2131750144 : 2131749874), i, n, new e0b(nx0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            xlbVar6.e(a1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(sc6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), sc6.L0(2131744599));
                        }
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b4 = 2;
                            if (z4) {
                                kqbVar3 = kqbVar;
                                xlb xlbVar8 = xlbVar6;
                                charSequence = " ";
                                xlbVar8.j(sc6.L0(2131744879), sc6.L0(2131744878), new qc2(i, context, j, n, nx0VarArr8, kqbVar3, (byte) 7));
                                xlbVar8.o(sc6.L0(2131744880), i, n, new e0b(nx0VarArr8, n, (byte) 4));
                                context3 = context;
                                nx0VarArr3 = nx0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                xlbVar2 = xlbVar8;
                            } else {
                                kqbVar3 = kqbVar;
                                charSequence = " ";
                                if (z2) {
                                    xlbVar6.o(sc6.L0(2131744857), i, n, new d0b(nx0VarArr8, starsTransaction, n, (byte) 1));
                                    xlbVar6.o(sc6.L0(2131744856), i, pdc.h(i).e(), new Runnable() { // from class: c0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            int i12 = i;
                                            nx0[] nx0VarArr9 = nx0VarArr8;
                                            switch (b5) {
                                                case 0:
                                                    nx0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", pdc.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    nx0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", pdc.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    nx0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", pdc.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    xlbVar6.j(sc6.L0(2131744855), sc6.L0(2131744854), new d0b(nx0VarArr8, starsTransaction, n, (byte) 2));
                                    xlbVar6.e(I0(starsTransaction3.amount), sc6.L0(2131744858));
                                    i5 = i;
                                    nx0VarArr3 = nx0VarArr8;
                                    xlbVar2 = xlbVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        xlb xlbVar9 = xlbVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b5 = 1;
                                            xlbVar9.o(sc6.L0(2131749874), i, n, new Runnable() { // from class: g0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b6 = b5;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    nx0[] nx0VarArr9 = nx0VarArr8;
                                                    switch (b6) {
                                                        case 0:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            xlbVar9.e(sc6.I(starsTransaction3.premium_gift_months, "Months"), sc6.L0(2131744583));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b6 = 2;
                                            nx0VarArr3 = nx0VarArr8;
                                            context3 = context;
                                            xlbVar9.o(sc6.L0(2131744582), i, n, new Runnable() { // from class: g0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    nx0[] nx0VarArr9 = nx0VarArr8;
                                                    switch (b62) {
                                                        case 0:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!cec.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(cv1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, sc6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            xlbVar2 = xlbVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        nx0VarArr3 = nx0VarArr8;
                                        xlbVar2 = xlbVar9;
                                    } else {
                                        final byte b7 = 0;
                                        xlbVar6.o(sc6.L0(2131744811), i, n, new Runnable() { // from class: g0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b7;
                                                Context context5 = context;
                                                long j7 = n;
                                                nx0[] nx0VarArr9 = nx0VarArr8;
                                                switch (b62) {
                                                    case 0:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!cec.C(j7)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(cv1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, sc6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!cec.C(j7)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(cv1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, sc6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!cec.C(j7)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(cv1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, sc6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        xlbVar = xlbVar6;
                                        nx0VarArr3 = nx0VarArr8;
                                        i5 = i;
                                        xlbVar2 = xlbVar;
                                    }
                                }
                            }
                            z7 = z3;
                            xlbVar3 = xlbVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = fg3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                M0 = ce7.s1(i5).M0(Long.valueOf(-n2));
                                if (M0 != null) {
                                }
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.date * 1000))), sc6.L0(2131744609));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(xlbVar3, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            d51 d51Var2 = new d51(context4, kqbVar3);
                            d51Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(d51Var2, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            nx0 nx0Var32 = nx0Var;
                            nx0Var32.O = viewGroup32;
                            nx0VarArr3[r3] = nx0Var32;
                            nx0Var32.T0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            nx0VarArr3[0].J();
                            S = LaunchActivity.S();
                            if (!gl.P1()) {
                            }
                            nx0VarArr3[0].show();
                            return nx0VarArr3[0];
                        }
                        long n3 = fg3.n(starsTransaction5.starref_peer);
                        xlbVar6.j(sc6.L0(2131744879), sc6.L0(2131744878), new e0b(nx0VarArr8, j, (byte) 1));
                        xlbVar6.o(sc6.L0(2131744882), i, n3, new e0b(nx0VarArr8, n3, (byte) 2));
                        xlbVar6.o(sc6.L0(2131744877), i, n, new e0b(nx0VarArr8, n, (byte) 3));
                        xlbVar6.e(bc.I0(starsTransaction5.starref_commission_permille), sc6.L0(2131744881));
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                        kqbVar3 = kqbVar;
                    }
                    xlbVar = xlbVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    xlbVar2 = xlbVar;
                    z7 = z3;
                    xlbVar3 = xlbVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.date * 1000))), sc6.L0(2131744609));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(xlbVar3, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    d51 d51Var22 = new d51(context4, kqbVar3);
                    d51Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(d51Var22, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    nx0 nx0Var322 = nx0Var;
                    nx0Var322.O = viewGroup322;
                    nx0VarArr3[r3] = nx0Var322;
                    nx0Var322.T0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    nx0VarArr3[0].J();
                    S = LaunchActivity.S();
                    if (!gl.P1()) {
                    }
                    nx0VarArr3[0].show();
                    return nx0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        z41 z41Var = (z41) ((ulb) xlbVar6.e(sc6.L0(2131744869), sc6.L0(2131744876)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        wza.t(i).J(tL_inputSavedStarGiftUser, new ip2((Object) z41Var, i, (Object) context5, (Object) kqbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = fg3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        xlbVar6.o(sc6.L0(2131744859), i, n4, new e0b(nx0VarArr2, n4, (byte) 5));
                        nx0VarArr3 = nx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        kqbVar3 = kqbVar;
                        xlbVar2 = xlbVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        xlbVar3 = xlbVar2;
                    } else {
                        nx0VarArr3 = nx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        kqbVar3 = kqbVar;
                        xlbVar3 = xlbVar6;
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
                            String L03 = sc6.L0(2131750143);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750144;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            xlbVar6.j(L03, sb.toString(), new i59((Object) context6, i, (Object) str, (byte) 15));
                        }
                        final long e = pdc.h(i).e();
                        long n5 = fg3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    xlbVar6.e(sc6.L0(starsTransaction6.refund ? 2131744871 : 2131744873), sc6.L0(2131744876));
                                } else {
                                    xlbVar6.e(sc6.L0(starsTransaction6.refund ? 2131744873 : 2131744871), sc6.L0(2131744876));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                xlbVar6.e(sc6.L0(2131744872), sc6.L0(2131744876));
                                j4 = e;
                                n5 = j4;
                            } else {
                                xlbVar6.e(sc6.L0(2131744870), sc6.L0(2131744876));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            xlbVar6.e(sc6.L0(starsTransaction6.refund ? 2131744871 : 2131744875), sc6.L0(2131744876));
                            j4 = n5;
                            n5 = e;
                        } else {
                            xlbVar6.e(sc6.L0(starsTransaction6.refund ? 2131744874 : 2131744871), sc6.L0(2131744876));
                            j4 = e;
                        }
                        int i12 = (n5 > e ? 1 : (n5 == e ? 0 : -1));
                        if (i12 != 0) {
                            nx0VarArr6 = nx0VarArr2;
                            final byte b8 = 0;
                            kqbVar3 = kqbVar;
                            xlbVar5 = xlbVar6;
                            viewGroup = linearLayout;
                            i9 = i12;
                            final long j7 = n5;
                            j5 = e;
                            xlbVar5.o(sc6.L0(i8), i, j7, new Runnable() { // from class: k0b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b9 = b8;
                                    long j8 = e;
                                    long j9 = j7;
                                    nx0[] nx0VarArr9 = nx0VarArr6;
                                    switch (b9) {
                                        case 0:
                                            nx0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = uv6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            nx0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = uv6.k(j9, "user_id");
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
                            kqbVar3 = kqbVar;
                            xlbVar5 = xlbVar6;
                            viewGroup = linearLayout;
                            nx0VarArr6 = nx0VarArr2;
                            i9 = i12;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b9 = 1;
                            final long j9 = j4;
                            final nx0[] nx0VarArr9 = nx0VarArr6;
                            xlbVar5.o(sc6.L0(2131749874), i, j9, new Runnable() { // from class: k0b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    long j82 = j8;
                                    long j92 = j9;
                                    nx0[] nx0VarArr92 = nx0VarArr9;
                                    switch (b92) {
                                        case 0:
                                            nx0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = uv6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            nx0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = uv6.k(j92, "user_id");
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
                        xlb xlbVar10 = xlbVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                fn2[] fn2VarArr = new fn2[1];
                                xlbVar10.e(Z0(starsTransaction6.amount, "⭐️ " + ((Object) F0(tL_starsTonAmount)), fn2VarArr), sc6.L0(2131744599));
                                fn2 fn2Var = fn2VarArr[0];
                                if (fn2Var != null) {
                                    fn2Var.y = pqb.v0(pqb.Fi, kqbVar3);
                                }
                            } else {
                                xlbVar10.e(a1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(sc6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), sc6.L0(2131744599));
                            }
                        }
                        i5 = i;
                        xlbVar3 = xlbVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr6;
                    } else {
                        kqbVar3 = kqbVar;
                        viewGroup = linearLayout;
                        final nx0[] nx0VarArr10 = nx0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            xlbVar3 = xlbVar6;
                            charSequence = " ";
                            z7 = z3;
                            nx0VarArr3 = nx0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? pdc.h(i).e() : j;
                            final long n6 = fg3.n(starsTransaction6.peer.peer);
                            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = sc6.L0(2131744857);
                                    Runnable d0bVar = new d0b(nx0VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (X1 == null || cec.z(X1) || cec.b(n6)) ? null : sc6.L0(2131750235);
                                    final byte b10 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: b0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            nx0[] nx0VarArr11 = nx0VarArr10;
                                            switch (b11) {
                                                case 0:
                                                    nx0 nx0Var4 = nx0VarArr11[0];
                                                    Objects.requireNonNull(nx0Var4);
                                                    new vy4(context6, i7, n6, null, new ak9(nx0Var4, (byte) 11)).show();
                                                    break;
                                                default:
                                                    nx0 nx0Var5 = nx0VarArr11[0];
                                                    Objects.requireNonNull(nx0Var5);
                                                    new vy4(context6, i7, n6, null, new ak9(nx0Var5, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    xlbVar4 = xlbVar6;
                                    nx0VarArr5 = nx0VarArr10;
                                    xlbVar4.n(L04, i7, n6, d0bVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    xlbVar4 = xlbVar6;
                                    nx0VarArr5 = nx0VarArr10;
                                }
                                final byte b11 = 0;
                                xlbVar4.o(sc6.L0(2131744856), i7, e2, new Runnable() { // from class: c0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b11;
                                        int i122 = i7;
                                        nx0[] nx0VarArr92 = nx0VarArr5;
                                        switch (b52) {
                                            case 0:
                                                nx0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", pdc.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                nx0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", pdc.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                nx0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", pdc.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                nx0VarArr4 = nx0VarArr5;
                            } else {
                                long j10 = e2;
                                if (n6 != j10) {
                                    final byte b12 = 1;
                                    xlbVar6.o(sc6.L0(2131744857), i, j10, new Runnable() { // from class: c0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b12;
                                            int i122 = i;
                                            nx0[] nx0VarArr92 = nx0VarArr10;
                                            switch (b52) {
                                                case 0:
                                                    nx0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", pdc.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    nx0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", pdc.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    nx0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", pdc.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = sc6.L0(2131744856);
                                Runnable d0bVar2 = new d0b(nx0VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (X1 == null || cec.z(X1) || cec.b(n6)) ? null : sc6.L0(2131750235);
                                final byte b13 = 1;
                                Runnable runnable2 = new Runnable() { // from class: b0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b13;
                                        nx0[] nx0VarArr11 = nx0VarArr10;
                                        switch (b112) {
                                            case 0:
                                                nx0 nx0Var4 = nx0VarArr11[0];
                                                Objects.requireNonNull(nx0Var4);
                                                new vy4(context, i, n6, null, new ak9(nx0Var4, (byte) 11)).show();
                                                break;
                                            default:
                                                nx0 nx0Var5 = nx0VarArr11[0];
                                                Objects.requireNonNull(nx0Var5);
                                                new vy4(context, i, n6, null, new ak9(nx0Var5, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                xlbVar4 = xlbVar6;
                                nx0VarArr4 = nx0VarArr10;
                                xlbVar4.n(L06, i, n6, d0bVar2, L07, runnable2);
                            }
                            nx0[] nx0VarArr11 = nx0VarArr4;
                            charSequence = " ";
                            nx0VarArr3 = nx0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            xlbVar3 = xlbVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = fg3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    M0 = ce7.s1(i5).M0(Long.valueOf(-n22));
                    if (M0 != null) {
                        s76 s76Var2 = new s76(context3, kqbVar3);
                        z8 = z7;
                        s76Var2.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                        s76Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = pqb.Xc;
                        nrb.X(s76Var2, i13, kqbVar3);
                        nrb.G(s76Var2, i13, kqbVar3);
                        s76Var2.setTextSize(1, 14.0f);
                        s76Var2.setDisablePaddingsOffsetY(true);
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
                                qo5 qo5Var = new qo5(24.0f, i5, s76Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i16;
                                    c2 = io5.i(tc4.w(gl.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i16;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? io5.c(tc4.w(gl.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    qo5Var.a(6.0f);
                                    qo5Var.b.d0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(qo5Var, 0, spannableString.length(), 33);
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
                        String K = fd2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            uv6.u(sb2, ce7.s1(i5).N2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        d0b d0bVar3 = new d0b(nx0VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new c1b(d0bVar3), length, spannableStringBuilder3.length(), 33);
                        s76Var2.setSingleLine(true);
                        s76Var2.setEllipsize(TextUtils.TruncateAt.END);
                        s76Var2.setText(spannableStringBuilder3);
                        s76Var2.setOnClickListener(new ava(d0bVar3, (byte) 4));
                        xlbVar3.m(s76Var2, sc6.L0(starsTransaction3.reaction ? 2131744591 : 2131744592));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = sc6.L0(2131744597);
                            String str2 = starsTransaction3.id;
                            xlbVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new h0b(nx0VarArr3, kqbVar3, (byte) 0));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            xlbVar3.e(sc6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), sc6.L0(2131744603));
                        }
                        xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.date * 1000))), sc6.L0(2131744609));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                B0(xlbVar3, i5, starGift2, kqbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                xlbVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(xlbVar3, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), sc6.L0(2131744578));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            s76 s76Var3 = new s76(context4, kqbVar3);
                            nrb.X(s76Var3, pqb.z6, kqbVar3);
                            nrb.G(s76Var3, pqb.Xc, kqbVar3);
                            s76Var3.setTextSize(1, 14.0f);
                            s76Var3.setText(gl.Q2(sc6.L0(2131744575), new zf1(context4, (byte) 16)));
                            s76Var3.setGravity(17);
                            viewGroup3222.addView(s76Var3, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        d51 d51Var222 = new d51(context4, kqbVar3);
                        d51Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            d51Var222.h(sc6.L0(2131744571), false);
                        } else {
                            r3 = 0;
                            d51Var222.h(sc6.L0(2131747550), false);
                        }
                        viewGroup3222.addView(d51Var222, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        nx0 nx0Var3222 = nx0Var;
                        nx0Var3222.O = viewGroup3222;
                        nx0VarArr3[r3] = nx0Var3222;
                        nx0Var3222.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            d51Var222.setOnClickListener(new sz8(context4, starsTransaction3));
                        } else {
                            d51Var222.setOnClickListener(new g5(nx0VarArr3, (byte) 4));
                        }
                        nx0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!gl.P1() && !gl.t1(S)) {
                            nx0VarArr3[0].X(S);
                        }
                        nx0VarArr3[0].show();
                        return nx0VarArr3[0];
                    }
                }
                z8 = z7;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = sc6.L0(2131744597);
                    String str22 = starsTransaction3.id;
                    xlbVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new h0b(nx0VarArr3, kqbVar3, (byte) 0));
                }
                if (starsTransaction3.floodskip) {
                    xlbVar3.e(sc6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), sc6.L0(2131744603));
                }
                xlbVar3.e(sc6.Z(2131742406, sc6.D0().r0().format(new Date(starsTransaction3.date * 1000)), sc6.D0().o0().format(new Date(starsTransaction3.date * 1000))), sc6.L0(2131744609));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(xlbVar3, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                d51 d51Var2222 = new d51(context4, kqbVar3);
                d51Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(d51Var2222, que.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                nx0 nx0Var32222 = nx0Var;
                nx0Var32222.O = viewGroup32222;
                nx0VarArr3[r3] = nx0Var32222;
                nx0Var32222.T0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                nx0VarArr3[0].J();
                S = LaunchActivity.S();
                if (!gl.P1()) {
                    nx0VarArr3[0].X(S);
                }
                nx0VarArr3[0].show();
                return nx0VarArr3[0];
            }
        }
        nx0Var = nx0Var2;
        nx0VarArr = nx0VarArr7;
        z2 = z10;
        final de0 de0Var2 = new de0(context);
        if (starsTransaction.premium_gift) {
            f1(de0Var2, de0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(de0Var2, que.t(ep7.p2, ep7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            in2 a2 = tba.a(100, "search");
            int M3 = gl.M(40.0f);
            int M4 = gl.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            de0Var2.setImageDrawable(a2);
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
                    kqbVar2 = kqbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        g1(de0Var2, de0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        c1(de0Var2, de0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(de0Var2, que.t(ep7.p2, ep7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    kqbVar2 = kqbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            de0Var2.setRoundRadius(gl.M(50.0f));
                            z4 = z12;
                            de0Var2.q(io5.p(g0d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            de0Var2.setRoundRadius(gl.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                rb0 rb0Var = new rb0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = ce7.s1(i2).X1(Long.valueOf(j3));
                                    rb0Var.n(X12);
                                    de0Var2.g(X12, rb0Var);
                                } else {
                                    TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(-j3));
                                    rb0Var.l(M02);
                                    de0Var2.g(M02, rb0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = fg3.n(peer);
                            rb0 rb0Var2 = new rb0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(de0Var2, que.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        in2 a3 = tba.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = gl.M(40.0f);
                        int M6 = gl.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        de0Var2.setImageDrawable(a3);
                    }
                } else {
                    de0Var2.setRoundRadius(gl.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = io5.i(tc4.w(gl.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = io5.c(tc4.w(gl.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        io5Var = null;
                        de0Var2.k(io5Var, "100_100", null, null, null, 0);
                        j6.addView(de0Var2, que.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: f0b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : fg3.n(starsTransaction7.peer.peer);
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
                                    arrayList3.add(new y57(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.q0().T1(null, LaunchActivity.Q(), kqbVar);
                                PhotoViewer.q0().n1(arrayList3, 0, n7, 0L, 0L, new a1b(de0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        kqbVar2 = kqbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        de0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    io5Var = c;
                    de0Var2.k(io5Var, "100_100", null, null, null, 0);
                    j6.addView(de0Var2, que.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: f0b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : fg3.n(starsTransaction7.peer.peer);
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
                                arrayList3.add(new y57(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.q0().T1(null, LaunchActivity.Q(), kqbVar);
                            PhotoViewer.q0().n1(arrayList3, 0, n7, 0L, 0L, new a1b(de0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    kqbVar2 = kqbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    de0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = pqb.j5;
                me4.w(textView, i3, kqbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(K0(i2, z5, starsTransaction2));
                TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(gl.o());
                m.setGravity(17);
                nrb.X(m, !positive ? pqb.lk : pqb.nk, kqbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(a1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", F0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    C0(spannableStringBuilder4, m, sc6.L0(2131744679));
                } else if (starsTransaction2.failed) {
                    nrb.X(m, pqb.nk, kqbVar2);
                    C0(spannableStringBuilder4, m, sc6.L0(2131744759));
                } else if (starsTransaction2.pending) {
                    nrb.X(m, pqb.pk, kqbVar2);
                    C0(spannableStringBuilder4, m, sc6.L0(2131744702));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, que.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : ce7.s1(i2).X1(Long.valueOf(fg3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : ce7.s1(i2).X1(Long.valueOf(fg3.n(starsTransaction2.received_by)));
                        boolean D = cec.D(X13);
                        if (D) {
                            nrb.X(m, pqb.G6, kqbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(a1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(F0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        s76 s76Var4 = new s76(context2);
                        nrb.X(s76Var4, i3, kqbVar2);
                        s76Var4.setTextSize(i4, 16.0f);
                        s76Var4.setGravity(17);
                        nrb.G(s76Var4, pqb.Xc, kqbVar2);
                        s76Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = cec.l(X14);
                            L0 = sc6.Z(2131754624, objArr);
                        } else {
                            L0 = sc6.L0(2131754623);
                        }
                        nx0VarArr2 = nx0VarArr;
                        s76Var4.setText(TextUtils.concat(gl.T2(L0), " ", gl.E2(gl.Q2(sc6.L0(2131749371).replace(' ', (char) 160), new j0b(context2, nx0VarArr2)), true)));
                        linearLayout.addView(s76Var4, que.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        nx0VarArr2 = nx0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            nrb.X(textView2, i3, kqbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, que.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    xlb xlbVar62 = new xlb(context2, kqbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    s76 s76Var5 = new s76(context2);
                    nrb.X(s76Var5, i3, kqbVar2);
                    s76Var5.setTextSize(1, 14.0f);
                    s76Var5.setGravity(17);
                    nrb.G(s76Var5, pqb.Xc, kqbVar2);
                    s76Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) gl.T2(sc6.Z(2131744589, bc.I0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == pdc.h(i2).e() || fd2.w(2, ce7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) gl.E2(gl.Q2(sc6.L0(2131744588).replace(' ', (char) 160), new am0(j2, i2, (byte) 3)), true));
                    }
                    s76Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(s76Var5, que.t(-1, -2, 17, 36, 0, 36, 4));
                    nx0VarArr2 = nx0VarArr;
                    xlb xlbVar622 = new xlb(context2, kqbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                de0Var2.setImageDrawable(new ywa(de0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(de0Var2, que.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                e1(de0Var2.getImageReceiver(), starsTransaction.stargift, ep7.p2);
                j6.addView(de0Var2, que.t(ep7.p2, ep7.p2, 17, 0, -8, 0, 10));
            }
        }
        kqbVar2 = kqbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = pqb.j5;
        me4.w(textView3, i3, kqbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(K0(i2, z5, starsTransaction2));
        TextView m2 = km8.m(linearLayout, textView3, que.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(gl.o());
        m2.setGravity(17);
        nrb.X(m2, !positive ? pqb.lk : pqb.nk, kqbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(a1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", F0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, que.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        nx0VarArr2 = nx0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            nrb.X(textView22, i3, kqbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, que.t(-1, -2, 17, 36, 0, 36, 4));
        }
        xlb xlbVar6222 = new xlb(context2, kqbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, kqb kqbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, kqbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, kqb kqbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ce7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        k1(context, false, 0L, i, starsTransaction, kqbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        igc c;
        if (z && (charSequence instanceof Spanned)) {
            for (fn2 fn2Var : (fn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                Drawable drawable = fn2Var.c;
                if (drawable != null && !(drawable instanceof igc) && (c = igc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(fn2Var.c.getBounds());
                    fn2Var.c = c;
                    fn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void D0() {
        q1();
        l99 l99Var = this.c;
        if (l99Var == null || this.V == null || l99Var.getLayoutParams() == null) {
            return;
        }
        int y = b00.y(48.0f, this.c0, -gl.M(8.0f));
        int y2 = b00.y(48.0f, this.d0, -gl.M(8.0f));
        gl.w3(this.c, 0, y, 0, y2);
        l99 l99Var2 = this.c;
        int i = -y;
        l99Var2.setPadding(l99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void E0(ArrayList arrayList, ccc cccVar) {
        l99 l99Var;
        n1("FILL_BEFORE");
        ina inaVar = this.V;
        boolean z = inaVar != null && inaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        wza v = wza.v(this.currentAccount, false);
        sb sbVar = (sb) super.m0(getParentActivity());
        tac tacVar = new tac(-2);
        tacVar.c = sbVar;
        arrayList.add(tacVar);
        arrayList.add(tac.k(this.j0));
        d51 d51Var = this.s0;
        if (d51Var != null) {
            d51Var.setVisibility(getMessagesController().l4.E2.f ? 0 : 8);
        }
        arrayList.add(tac.C(null));
        if (getMessagesController().l4.K2.f) {
            arrayList.add(xb.i(-4, getThemedColor(pqb.lk), m92.Z(sc6.M0(2131743413, null)), sc6.M0(2131743414, null)));
            arrayList.add(tac.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            dp1.o(2131744852, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = t1b.b;
                tac K = tac.K(t1b.class);
                K.H = starsSubscription;
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(tac.q(arrayList.size(), 33));
            } else if (!v.y) {
                tac c = tac.c(-3, R.drawable.arrow_more, sc6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(tac.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(tac.n(this.W, -2));
            if (z && (l99Var = this.c) != null) {
                l99Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(tac.m(this.h0));
        }
        n1("FILL_AFTER");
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
    public final void L0(int i) {
        tac G;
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
        final d1b d1bVar;
        final nx0[] nx0VarArr;
        final int i5;
        ?? r5;
        e S;
        vb vbVar = this.v0;
        if (vbVar == null || (G = vbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            wza.v(this.currentAccount, false).r();
            yx4.g1(true, pj0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            wza.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (ce7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new pg1(getUserConfig().e()));
                return;
            }
        }
        if (G.H(o1b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                wza.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new qb7(this, G, (byte) 12), null);
                return;
            }
            return;
        }
        if (G.H(t1b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            kqb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            nx0 i8 = km8.i(parentActivity, false, 1, resourceProvider);
            nx0[] nx0VarArr2 = new nx0[1];
            LinearLayout m = ks2.m(parentActivity, 1);
            m.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, que.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            d1b d1bVar2 = new d1b(zArr3, nx0VarArr2);
            ep7.f(i7).a(d1bVar2, ep7.C3);
            long n = fg3.n(starsSubscription.peer);
            de0 de0Var = new de0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = ce7.s1(i7).X1(Long.valueOf(n));
                String r = cec.r(X1);
                boolean v = cec.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = ce7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                de0Var.setRoundRadius(gl.M(21.0f));
                zArr2 = zArr;
                de0Var.q(io5.p(g0d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                de0Var.setRoundRadius(gl.M(50.0f));
                rb0 rb0Var = new rb0((kqb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = ce7.s1(i7).M0(Long.valueOf(-n));
                    rb0Var.p(M02);
                    de0Var.g(M02, rb0Var);
                    frameLayout.addView(de0Var, que.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    nrb.x(frameLayout, drawable, pqb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, que.e(28, 28, 17));
                        imageView.setTranslationX(gl.M(34.0f));
                        imageView.setTranslationY(gl.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, que.e(28, 28, 17));
                        imageView2.setTranslationX(gl.M(34.0f));
                        imageView2.setTranslationY(gl.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    me4.w(textView, pqb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(sc6.M0(2131744620, null));
                    }
                    m.addView(textView, que.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    nrb.X(textView2, pqb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(a1(false, sc6.a0(null, null, 2131744632, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(a1(false, sc6.a0(null, null, 2131744632, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, que.t(-1, -2, 17, 20, 0, 20, 4));
                    xlb xlbVar = new xlb(parentActivity, resourceProvider);
                    s76 s76Var = new s76(parentActivity, resourceProvider);
                    s76Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                    s76Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = pqb.Xc;
                    nrb.X(s76Var, i10, resourceProvider);
                    nrb.G(s76Var, i10, resourceProvider);
                    s76Var.setTextSize(1, 14.0f);
                    s76Var.setSingleLine(true);
                    s76Var.setDisablePaddingsOffsetY(true);
                    gc0 gc0Var = new gc0(24.0f, i7, s76Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = ce7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || cec.z(X12);
                        str4 = cec.r(X12);
                        gc0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = ce7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        gc0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new e1b(nx0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    s76Var.setText(spannableStringBuilder);
                    if (!z3) {
                        xlbVar.m(s76Var, sc6.M0(i2 < 0 ? 2131744644 : z ? 2131744654 : 2131744659, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        xlbVar.g(sc6.M0(z ? 2131744652 : 2131744657, null), starsSubscription.title, null, null);
                    }
                    xlbVar.g(sc6.M0(2131744625, str3), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), sc6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744618;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744619 : 2131744617;
                    }
                    xlbVar.g(sc6.M0(i4, null), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), sc6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(xlbVar, que.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    s76 s76Var2 = new s76(activity2, resourceProvider);
                    int i11 = pqb.z6;
                    nrb.X(s76Var2, i11, resourceProvider);
                    nrb.G(s76Var2, i10, resourceProvider);
                    s76Var2.setTextSize(1, 14.0f);
                    s76Var2.setText(gl.O2(sc6.M0(2131744575, null), -1, 0, new m9(activity2, (byte) 5), null));
                    s76Var2.setGravity(17);
                    m.addView(s76Var2, que.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        d1bVar = d1bVar2;
                        nx0VarArr = nx0VarArr2;
                        i5 = i7;
                        s76 s76Var3 = new s76(activity2, resourceProvider);
                        nrb.X(s76Var3, i11, resourceProvider);
                        nrb.G(s76Var3, i10, resourceProvider);
                        s76Var3.setTextSize(1, 14.0f);
                        s76Var3.setText(sc6.a0(null, null, 2131744634, sc6.u(starsSubscription.until_date, false)));
                        s76Var3.setSingleLine(false);
                        s76Var3.setMaxLines(4);
                        s76Var3.setGravity(17);
                        m.addView(s76Var3, que.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            d51 d51Var = new d51(resourceProvider, activity2, true);
                            d51Var.setRoundRadius(24);
                            r5 = 0;
                            d51Var.i(sc6.M0(2131744660, null), false, true);
                            m.addView(d51Var, que.o(-1, 48));
                            d51Var.setOnClickListener(new u63(d51Var, starsSubscription, i5, nx0VarArr, resourceProvider, zArr2, activity2));
                            i8.O = m;
                            nx0VarArr[r5] = i8;
                            i8.T0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: s0b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ep7.f(i5).n(d1bVar, ep7.C3);
                                }
                            });
                            nx0VarArr[r5].J();
                            S = LaunchActivity.S();
                            if (!gl.P1() && !gl.t1(S)) {
                                nx0VarArr[r5].X(S);
                            }
                            nx0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        s76 s76Var4 = new s76(activity2, resourceProvider);
                        nrb.X(s76Var4, i11, resourceProvider);
                        nrb.G(s76Var4, i10, resourceProvider);
                        s76Var4.setTextSize(1, 14.0f);
                        s76Var4.setText(sc6.a0(null, null, z2 ? 2131744655 : 2131744630, sc6.u(starsSubscription.until_date, false)));
                        s76Var4.setSingleLine(false);
                        s76Var4.setMaxLines(4);
                        s76Var4.setGravity(17);
                        m.addView(s76Var4, que.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        d51 d51Var2 = new d51(resourceProvider, activity2, true);
                        d51Var2.i(sc6.M0(z2 ? 2131744656 : 2131744631, null), false, true);
                        m.addView(d51Var2, que.o(-1, 48));
                        d1bVar = d1bVar2;
                        nx0VarArr = nx0VarArr2;
                        q0b q0bVar = new q0b(d51Var2, i7, starsSubscription, nx0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        d51Var2.setOnClickListener(q0bVar);
                    } else {
                        d1bVar = d1bVar2;
                        nx0VarArr = nx0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            s76 s76Var5 = new s76(activity2, resourceProvider);
                            nrb.X(s76Var5, pqb.nk, resourceProvider);
                            nrb.G(s76Var5, i10, resourceProvider);
                            s76Var5.setTextSize(1, 14.0f);
                            s76Var5.setText(sc6.M0(z ? 2131744653 : 2131744658, null));
                            s76Var5.setSingleLine(false);
                            s76Var5.setMaxLines(4);
                            s76Var5.setGravity(17);
                            m.addView(s76Var5, que.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            s76 s76Var6 = new s76(activity2, resourceProvider);
                            nrb.X(s76Var6, pqb.nk, resourceProvider);
                            nrb.G(s76Var6, i10, resourceProvider);
                            s76Var6.setTextSize(1, 14.0f);
                            s76Var6.setText(sc6.M0(2131744647, null));
                            s76Var6.setSingleLine(false);
                            s76Var6.setMaxLines(4);
                            s76Var6.setGravity(17);
                            m.addView(s76Var6, que.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                d51 d51Var3 = new d51(resourceProvider, activity2, true);
                                d51Var3.i(sc6.M0(2131744629, null), false, true);
                                m.addView(d51Var3, que.o(-1, 48));
                                d51Var3.setOnClickListener(new ae(d51Var3, starsSubscription, i5, nx0VarArr, chat4, str2));
                            }
                        } else {
                            s76 s76Var7 = new s76(activity2, resourceProvider);
                            nrb.X(s76Var7, i11, resourceProvider);
                            nrb.G(s76Var7, i10, resourceProvider);
                            s76Var7.setTextSize(1, 14.0f);
                            s76Var7.setText(sc6.a0(null, null, 2131744650, sc6.u(starsSubscription.until_date, false)));
                            s76Var7.setSingleLine(false);
                            s76Var7.setMaxLines(4);
                            s76Var7.setGravity(17);
                            m.addView(s76Var7, que.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final d51 d51Var4 = new d51(resourceProvider, activity2, false);
                            d51Var4.i(sc6.M0(2131744651, null), false, true);
                            d51Var4.setTextColorKey(pqb.nk);
                            m.addView(d51Var4, que.o(-1, 48));
                            d51Var4.setOnClickListener(new View.OnClickListener() { // from class: r0b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final d51 d51Var5 = d51Var4;
                                    if (d51Var5.R) {
                                        return;
                                    }
                                    d51Var5.setLoading(true);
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
                                    final nx0[] nx0VarArr3 = nx0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: w0b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            gl.d3(new fr9(i12, d51Var5, tLObject, starsSubscription2, z4, z5, nx0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.O = m;
                    nx0VarArr[r5] = i8;
                    i8.T0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: s0b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ep7.f(i5).n(d1bVar, ep7.C3);
                        }
                    });
                    nx0VarArr[r5].J();
                    S = LaunchActivity.S();
                    if (!gl.P1()) {
                        nx0VarArr[r5].X(S);
                    }
                    nx0VarArr[r5].show();
                }
                TLRPC.User X13 = ce7.s1(i7).X1(Long.valueOf(n));
                rb0Var.q(X13);
                de0Var.g(X13, rb0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(de0Var, que.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            nrb.x(frameLayout, drawable3, pqb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            me4.w(textView3, pqb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, que.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            nrb.X(textView22, pqb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, que.t(-1, -2, 17, 20, 0, 20, 4));
            xlb xlbVar2 = new xlb(parentActivity, resourceProvider);
            s76 s76Var8 = new s76(parentActivity, resourceProvider);
            s76Var8.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
            s76Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = pqb.Xc;
            nrb.X(s76Var8, i102, resourceProvider);
            nrb.G(s76Var8, i102, resourceProvider);
            s76Var8.setTextSize(1, 14.0f);
            s76Var8.setSingleLine(true);
            s76Var8.setDisablePaddingsOffsetY(true);
            gc0 gc0Var2 = new gc0(24.0f, i7, s76Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(gc0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new e1b(nx0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            s76Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            xlbVar2.g(sc6.M0(2131744625, str3), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), sc6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744618;
            xlbVar2.g(sc6.M0(i4, null), sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), sc6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(xlbVar2, que.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            s76 s76Var22 = new s76(activity22, resourceProvider);
            int i112 = pqb.z6;
            nrb.X(s76Var22, i112, resourceProvider);
            nrb.G(s76Var22, i102, resourceProvider);
            s76Var22.setTextSize(1, 14.0f);
            s76Var22.setText(gl.O2(sc6.M0(2131744575, null), -1, 0, new m9(activity22, (byte) 5), null));
            s76Var22.setGravity(17);
            m.addView(s76Var22, que.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.O = m;
            nx0VarArr[r5] = i8;
            i8.T0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: s0b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ep7.f(i5).n(d1bVar, ep7.C3);
                }
            });
            nx0VarArr[r5].J();
            S = LaunchActivity.S();
            if (!gl.P1()) {
            }
            nx0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void M0(Context context) {
        if (ce7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new s1b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        new s1b(context, this.resourceProvider).show();
    }

    public final void O0() {
        wza.v(this.currentAccount, false).r();
        yx4.g1(true, pj0.a(this.currentAccount).b());
    }

    public final void P0(tac tacVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                e31.b0(this).I(R.raw.stars_topup, sc6.M0(2131744808, null), gl.T2(sc6.G((int) tacVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                wza.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                e31.b0(this).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
            }
        }
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = gl.M(238.0f);
        ina inaVar = new ina(context);
        this.V = inaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        inaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            vl5 vl5Var = this.parentLayout;
            this.c0 = (vl5Var == null || !((ActionBarLayout) vl5Var).T0) ? gl.m : 0;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new gh9((Object) this, (byte) 12));
        this.V.A(-b00.y(48.0f, this.c0, -gl.M(8.0f)), -b00.y(48.0f, this.d0, -gl.M(8.0f)));
        ina inaVar2 = this.V;
        inaVar2.getClass();
        this.W = new vs8((byte) 8, context, inaVar2);
        this.U = new a2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new vs8((byte) 10, context, this);
        super.createView(context);
        i25 i25Var = this.s;
        getBaseSimpleGlass().h(i25Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new y0b(i25Var, b), (byte) 9);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        ina inaVar3 = this.V;
        inaVar3.addView(this.X, inaVar3.indexOfChild(view), que.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        a0b a0bVar = new a0b(this, b);
        t43 t43Var = t43.h;
        fm0 fm0Var = new fm0(0, a0bVar, t43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new a0b(this, c3 == true ? 1 : 0), t43Var, 380L, false);
        this.a0 = new fm0(2, new a0b(this, (byte) 2), t43Var, 380L, false);
        fm0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.z(), false);
        this.Z.a(this.V.f0, false);
        byte b2 = 27;
        this.c.j(new cb8(this, b2));
        q1();
        jl0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(awd.l(this.resourceProvider));
        c4.r(gl.M(9.66f));
        c4.s(gl.M(18.0f));
        view.setBackground(c4);
        vl5 vl5Var2 = this.parentLayout;
        if (vl5Var2 != null && ((ActionBarLayout) vl5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        fu4 fu4Var = new fu4(context, 1, 2);
        this.T = fu4Var;
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, que.d(ep7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        h0(sc6.M0(2131743860, null), gl.E2(gl.O2(sc6.M0(2131743857, null), -1, 0, new zf1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43Var);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setOnItemClickListener(new b69(this, (byte) 11));
        pk4 pk4Var = new pk4(getParentActivity());
        this.i0 = pk4Var;
        this.s.addView(pk4Var, que.c(-1.0f, -1));
        wza v = wza.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(24.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        nrb.U(this.l0, pqb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        qo5 qo5Var = new qo5(42.0f, this.currentAccount, this.l0);
        j49 j49Var = new j49(R.raw.star_reaction, gl.M(42.0f), gl.M(42.0f));
        ImageReceiver imageReceiver = qo5Var.b;
        imageReceiver.g0(j49Var);
        imageReceiver.M(2);
        qo5Var.f = false;
        qo5Var.h = -gl.M(3.0f);
        this.k0.setSpan(qo5Var, 0, 1, 33);
        this.j0.addView(this.l0, que.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(sc6.M0(2131742413, null));
        nrb.X(this.m0, pqb.z6, this.resourceProvider);
        this.j0.addView(this.m0, que.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        f36 f36Var = new f36(b2, getParentActivity(), this);
        this.o0 = f36Var;
        frameLayout2.addView(f36Var);
        d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
        this.p0 = d51Var;
        d51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: i0b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                b2b b2bVar = this.b;
                switch (b3) {
                    case 0:
                        b2bVar.M0(context2);
                        break;
                    default:
                        b2bVar.N0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, que.e(-1, 48, ep7.D1));
        drb drbVar = new drb((byte) 19, getParentActivity(), this);
        this.q0 = drbVar;
        frameLayout2.addView(drbVar);
        d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
        this.r0 = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new fn2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        d51 d51Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        d51Var3.setOnClickListener(new View.OnClickListener(this) { // from class: i0b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                b2b b2bVar = this.b;
                switch (b3) {
                    case 0:
                        b2bVar.M0(context2);
                        break;
                    default:
                        b2bVar.N0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, que.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d51 d51Var4 = new d51(this.resourceProvider, getParentActivity(), true);
        this.n0 = d51Var4;
        d51Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new fn2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: n0b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                b2b b2bVar = this.b;
                switch (b3) {
                    case 0:
                        b2bVar.presentFragment(new at0(0, b2bVar.getUserConfig().e()));
                        break;
                    default:
                        b2bVar.O0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, que.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, que.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d51 d51Var5 = new d51(this.resourceProvider, getParentActivity(), false);
        this.s0 = d51Var5;
        d51Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new fn2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) sc6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        d51 d51Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        d51Var6.setOnClickListener(new View.OnClickListener(this) { // from class: n0b
            public final /* synthetic */ b2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                b2b b2bVar = this.b;
                switch (b3) {
                    case 0:
                        b2bVar.presentFragment(new at0(0, b2bVar.getUserConfig().e()));
                        break;
                    default:
                        b2bVar.O0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, que.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        o1();
        vb vbVar = this.v0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        kt0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        p1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.x3;
        int i4 = ep7.C3;
        int i5 = ep7.B3;
        if (i == i5 || i == i4 || i == i3) {
            n1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            s0();
            vb vbVar = this.v0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            f0();
            return;
        }
        if (i == i5) {
            wza v = wza.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                s0();
                vb vbVar2 = this.v0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                f0();
                return;
            }
            return;
        }
        if (i == i4) {
            vb vbVar3 = this.v0;
            if (vbVar3 != null) {
                vbVar3.O(true);
                return;
            }
            return;
        }
        if (i == ep7.A3) {
            o1();
        } else if (i == ep7.E3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override // j25
    public final void f0() {
        ina inaVar;
        n1("RESTORE_BEFORE");
        super.f0();
        if (this.f0 && (inaVar = this.V) != null && this.b0 != -1) {
            inaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override // j25
    public final void g0() {
        this.s.addView(this.V, que.c(-1.0f, -1));
        this.V.v(this.c, new a0b(this, (byte) 3));
        ina inaVar = this.V;
        a2b a2bVar = this.U;
        inaVar.y(a2bVar, a2bVar.b, new p0b((byte) 0));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override // j25
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new jl8(this, (byte) 24), getResourceProvider(), (byte) 4);
        this.v0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ina inaVar = this.V;
        return inaVar == null || motionEvent == null || inaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // j25
    public final a66 j0(Context context) {
        ina inaVar = this.V;
        inaVar.getClass();
        return new xf2((Object) inaVar, (byte) 5);
    }

    @Override // j25
    public final sxa k0() {
        return new i1b(getParentActivity(), 75, 1);
    }

    @Override // j25
    public final View m0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        if (this.V != null) {
            StringBuilder p = km8.p("Stars event=", str, " row=");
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
            vs8 vs8Var = this.W;
            p.append((vs8Var == null || vs8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            vs8 vs8Var2 = this.W;
            p.append(vs8Var2 == null ? 0 : vs8Var2.getTop());
            p.append(" boundaryHeight=");
            vs8 vs8Var3 = this.W;
            p.append(vs8Var3 != null ? vs8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            ina inaVar = this.V;
            if (inaVar.a) {
                inaVar.b = Math.max(inaVar.b, 30);
                inaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // j25
    public final float o0() {
        l99 l99Var = this.c;
        if (l99Var == null) {
            return 0.0f;
        }
        return l99Var.getY();
    }

    public final void o1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        wza v = wza.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) G0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(sc6.M0(v.m().amount > 0 ? 2131744799 : 2131744800, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.x3);
        ep7.f(this.currentAccount).b(this, ep7.A3);
        ep7.f(this.currentAccount).b(this, ep7.B3);
        ep7.f(this.currentAccount).b(this, ep7.C3);
        ep7.f(this.currentAccount).b(this, ep7.E3);
        wza.v(this.currentAccount, false).Q(true);
        wza.v(this.currentAccount, false).P();
        wza.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        l99 l99Var = this.c;
        if (l99Var != null) {
            l99Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.x3);
        ep7.f(this.currentAccount).n(this, ep7.A3);
        ep7.f(this.currentAccount).n(this, ep7.B3);
        ep7.f(this.currentAccount).n(this, ep7.C3);
        ep7.f(this.currentAccount).n(this, ep7.E3);
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        D0();
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fu4 fu4Var = this.T;
        if (fu4Var != null) {
            fu4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fu4 fu4Var = this.T;
        if (fu4Var != null) {
            fu4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // j25
    public final View p0() {
        return this.V;
    }

    public final void p1(final boolean z, boolean z2) {
        this.u0 = z;
        f36 f36Var = this.o0;
        if (z2) {
            f36Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: v0b
                public final /* synthetic */ b2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    b2b b2bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                b2bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                b2bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: v0b
                public final /* synthetic */ b2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    b2b b2bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                b2bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                b2bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        f36Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // j25
    public final void q0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var == null || fm0Var.f == z) {
            return;
        }
        fm0Var.a(z, true);
    }

    public final void q1() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        r1();
    }

    public final void r1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.Y;
        float f = fm0Var == null ? 0.0f : fm0Var.e;
        fm0 fm0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fm0Var2 != null ? fm0Var2.e : 0.0f)) * gl.M(44.0f)));
    }

    @Override // j25
    public final void s0() {
        n1("SAVE_BEFORE");
        super.s0();
        ina inaVar = this.V;
        this.f0 = inaVar != null && inaVar.f0;
        l99 l99Var = this.c;
        if (l99Var != null && this.Q >= 0) {
            this.R -= l99Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
