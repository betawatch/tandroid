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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n2b extends e65 implements ss7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public vv4 W;
    public m2b X;
    public ona Y;
    public ti8 Z;
    public View a0;
    public zn0 b0;
    public zn0 c0;
    public zn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public ti8 k0;
    public zl4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public TextView p0;
    public k61 q0;
    public kna r0;
    public k61 s0;
    public nve t0;
    public k61 u0;
    public k61 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final jva j0 = new jva((Object) this, (byte) 8);

    public n2b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        zkf c;
        if (z && (charSequence instanceof Spanned)) {
            for (fn2 fn2Var : (fn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                Drawable drawable = fn2Var.c;
                if (drawable != null && !(drawable instanceof zkf) && (c = zkf.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(fn2Var.c.getBounds());
                    fn2Var.c = c;
                    fn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(mqe mqeVar, int i, fwc fwcVar, wue wueVar) {
        TextView textView = (TextView) ((jqe) mqeVar.g(rf6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        je6 je6Var = new je6(textView, pm.M(90.0f), 0, wueVar);
        je6Var.a(ave.q1(0.21f, textView.getPaint().getColor()), ave.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(je6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (fwcVar.sold_out) {
            boolean z = fwcVar instanceof nxc;
            int i2 = fwcVar.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? rf6.H(',', "Gift2QuantityIssuedNone", fwcVar.availability_total) : rf6.H(',', "Gift2QuantityIssued1", fwcVar.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", fwcVar.availability_total)));
                return;
            } else {
                int i3 = fwcVar.availability_total;
                textView.setText(i2 <= 0 ? rf6.H(',', "Gift2Availability2ValueNone", i3) : rf6.K("Gift2Availability4Value", i2, ',', rf6.E(i3, ',')));
                return;
            }
        }
        final l0b v = l0b.v(i, false);
        final long j = fwcVar.id;
        final pk9 pk9Var = new pk9(textView, (byte) 15);
        final boolean[] zArr = {false};
        final ss7[] ss7VarArr = new ss7[1];
        ss7VarArr[0] = new ss7() { // from class: vza
            @Override // ss7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                l0b l0bVar;
                fwc G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ws7.L3) || (G = (l0bVar = l0b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ws7.f(l0bVar.a).n(ss7VarArr[0], i6);
                pk9Var.a(G);
            }
        };
        int i4 = v.a;
        ws7 f = ws7.f(i4);
        ss7 ss7Var = ss7VarArr[0];
        int i5 = ws7.L3;
        f.a(ss7Var, i5);
        fwc G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ws7.f(i4).n(ss7VarArr[0], i5);
            pk9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new r1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(xxc xxcVar) {
        return P0(xxcVar, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(xxc xxcVar, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xxcVar instanceof zxc) {
            long j = xxcVar.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (zbi.a(xxcVar) ? "-" : "").concat(rf6.E(Math.abs(xxcVar.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
            String format = A0.format(j / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j2 = xxcVar.amount;
            int i2 = xxcVar.nanos;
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(rf6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(rf6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = xxcVar.nanos;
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

    public static SpannableStringBuilder Q0(xxc xxcVar, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xxcVar instanceof zxc) {
            String format = A0.format(xxcVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = xxcVar.amount;
            int i2 = xxcVar.nanos;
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
            if (Math.abs(j2) > 1000 || xxcVar.nanos == 0) {
                if (xxcVar.amount <= 1000) {
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(rf6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + pm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(rf6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = xxcVar.nanos;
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

    public static SpannableStringBuilder R0(xxc xxcVar) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xxcVar instanceof zxc) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
            }
            String format = decimalFormat.format(xxcVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = xxcVar.amount;
        int i2 = xxcVar.nanos;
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
            spannableStringBuilder.append((CharSequence) rf6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(rf6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = A0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            A0 = decimalFormat2;
        }
        int i3 = xxcVar.nanos;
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131744502, null));
        return spannableStringBuilder;
    }

    public static String S0(long j) {
        DecimalFormat decimalFormat = z0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            z0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(rf6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, kyc kycVar) {
        int i2;
        if (kycVar.stargift_drop_original_details) {
            return rf6.M0(2131744350, null);
        }
        if (kycVar.posts_search) {
            return rf6.M0(2131744354, null);
        }
        if (kycVar.premium_gift) {
            return rf6.M0(2131744353, null);
        }
        if (kycVar.phonegroup_message) {
            return rf6.M0(kycVar.reaction ? 2131744362 : 2131744363, null);
        }
        if (kycVar.paid_message) {
            return rf6.H(',', "StarsTransactionMessageFee", kycVar.paid_messages);
        }
        if (kycVar.floodskip) {
            return rf6.M0(2131744377, null);
        }
        if (!kycVar.extended_media.isEmpty()) {
            return rf6.M0(2131744622, null);
        }
        xxc xxcVar = kycVar.amount;
        int i3 = kycVar.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return rf6.a0(null, null, 2131744579, fc.R0(kycVar.starref_commission_permille));
        }
        if (kycVar.stargift != null) {
            if (kycVar.stargift_prepaid_upgrade) {
                return rf6.M0(2131749796, null);
            }
            boolean z2 = kycVar.refund;
            boolean z3 = kycVar.stargift_auction_bid;
            if (z2) {
                return rf6.M0(z3 ? 2131749795 : xxcVar.amount > 0 ? kycVar.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return rf6.M0(z3 ? 2131749798 : xxcVar.amount > 0 ? 2131749797 : kycVar.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (kycVar.subscription) {
            int i4 = kycVar.subscription_period;
            if (i4 == 2592000) {
                return rf6.M0(2131744581, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return rf6.M0(2131744511, null);
        }
        if (kycVar.gift) {
            if (kycVar.sent_by != null) {
                return rf6.M0(iif.D(gg7.w1(i).b2(Long.valueOf(nth.n(kycVar.sent_by)))) ? 2131744519 : 2131744520, null);
            }
            return rf6.M0(2131744520, null);
        }
        String str = kycVar.title;
        if (str != null) {
            return str;
        }
        long n = nth.n(kycVar.peer.peer);
        if (n != 0) {
            int i5 = zhf.w0;
            if (n >= 0) {
                return iif.r(gg7.w1(i5).b2(Long.valueOf(n)));
            }
            iqb O0 = gg7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        lyc lycVar = kycVar.peer;
        if (!(lycVar instanceof qyc)) {
            return lycVar instanceof syc ? rf6.M0(2131744379, null) : lycVar instanceof oyc ? rf6.M0(2131744380, null) : rf6.M0(2131744341, null);
        }
        if (!z) {
            boolean z4 = kycVar.refund;
            xxc xxcVar2 = kycVar.amount;
            if (!z4 ? !zbi.a(xxcVar2) : !zbi.c(xxcVar2)) {
                i2 = 2131744369;
                return rf6.M0(i2, null);
            }
        }
        i2 = 2131744339;
        return rf6.M0(i2, null);
    }

    public static SpannableStringBuilder Z0(CharSequence charSequence, float f) {
        return a1(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder a1(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        fn2 fn2Var = new fn2(R.drawable.diamond, 0);
        fn2Var.d = false;
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.K = f3;
        fn2Var.L = f;
        fn2Var.M = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "💎", "💎️");
        pm.N2(spannableStringBuilder, "💎", "💎 ");
        pm.N2(spannableStringBuilder, spannableString, "💎");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(xxc xxcVar, CharSequence charSequence) {
        return f1(xxcVar instanceof zxc, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence) {
        return d1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return g1(false, charSequence, f, fn2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder e1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return g1(z, charSequence, f, fn2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr, float f2, float f3, float f4) {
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
        fn2Var.r = f2;
        fn2Var.s = f3;
        fn2Var.K = f4;
        if (z) {
            fn2Var.d = false;
            float f5 = f * 0.2f;
            fn2Var.L = f5;
            fn2Var.M = f5;
        } else {
            fn2Var.L = f;
            fn2Var.M = f;
        }
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, fn2[] fn2VarArr) {
        fn2 fn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            fn2Var = new fn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            fn2Var.L = f;
            fn2Var.M = f;
        }
        if (z) {
            fn2Var.d = false;
        }
        if (fn2VarArr != null) {
            fn2VarArr[0] = fn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(xxc xxcVar, String str, fn2[] fn2VarArr) {
        return j1(xxcVar instanceof zxc, str, 0.8f, fn2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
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
            fn2Var.L = f;
            fn2Var.M = f;
            spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
            pm.N2(spannableStringBuilder, "⭐", "⭐️");
            pm.N2(spannableStringBuilder, "⭐", "⭐ ");
            pm.N2(spannableStringBuilder, spannableString, "⭐");
            pm.N2(spannableStringBuilder, "XTR", "XTR ");
            pm.N2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        fn2Var = new fn2(i, 0);
        fn2Var.d = false;
        if (z) {
        }
        fn2Var.L = f;
        fn2Var.M = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static h1b k1(wf0 wf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final wl3 wl3Var = new wl3(z, i, str, imageReceiver, new boolean[1]);
        wl3Var.run();
        final byte b2 = 0;
        return new h1b(ws7.f(i).h(wf0Var, z ? ws7.a3 : ws7.Z2, new yjf() { // from class: g1b
            @Override // yjf
            public final void a(Object obj) {
                byte b3 = b2;
                wl3 wl3Var2 = wl3Var;
                switch (b3) {
                    case 0:
                        wl3Var2.run();
                        break;
                    default:
                        wl3Var2.run();
                        break;
                }
            }
        }), ws7.f(i).h(wf0Var, ws7.A0, new yjf() { // from class: g1b
            @Override // yjf
            public final void a(Object obj) {
                byte b3 = b;
                wl3 wl3Var2 = wl3Var;
                switch (b3) {
                    case 0:
                        wl3Var2.run();
                        break;
                    default:
                        wl3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void l1(wf0 wf0Var, ImageReceiver imageReceiver, long j) {
        k1(wf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, fwc fwcVar, int i) {
        n1(imageReceiver, fwcVar == null ? null : roe.b(fwcVar), i);
    }

    public static void n1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = le4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(tq5.c(document), of4.p(i, i, "_"), tq5.d(y, document), of4.p(i, i, "_"), lr3.d(document.thumbs, ave.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static h1b o1(wf0 wf0Var, ImageReceiver imageReceiver, int i) {
        return k1(wf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(wf0 wf0Var, ImageReceiver imageReceiver, long j) {
        k1(wf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, glb glbVar, wue wueVar) {
        int i2;
        sy0[] sy0VarArr;
        mqe mqeVar;
        if (context == null) {
            return;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        sy0[] sy0VarArr2 = new sy0[1];
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(0, pm.M(20.0f), 0, pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, g2i.t(-1, ws7.f2, 7, 0, 0, 0, 10));
        t1b t1bVar = new t1b(context, 70, 0);
        frameLayout.addView(t1bVar, g2i.c(-1.0f, -1));
        vv4 vv4Var = new vv4(context, 1, 2);
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        vv4Var.setStarParticlesView(t1bVar);
        frameLayout.addView(vv4Var, g2i.d(ws7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        vv4Var.setPaused(false);
        TextView textView = new TextView(context);
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(rf6.H(' ', "BoostStars", (int) glbVar.stars));
        TextView l = dd8.l(j2, textView, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(ave.Z(pm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(pm.M(4.0f), 0, pm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(pm.o());
        int i3 = glbVar.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(rf6.H(' ', "BoostingBoostsCount", i3)));
        fn2 fn2Var = new fn2(R.drawable.mini_boost_badge, 2);
        float M = pm.M(0.66f);
        fn2Var.r = 0.0f;
        fn2Var.s = M;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, g2i.t(-2, 20, 17, 20, 4, 20, 4));
        mqe mqeVar2 = new mqe(context, wueVar);
        mqeVar2.o(rf6.M0(2131753582, null), i, j, new t0b(sy0VarArr2, j, (byte) 6));
        mqeVar2.g(rf6.M0(2131753581, null), rf6.G((int) glbVar.stars, "BoostStars", new Object[0]), null, null);
        if (glbVar.giveaway_msg_id != 0) {
            i2 = 0;
            sy0VarArr = sy0VarArr2;
            mqeVar = mqeVar2;
            mqeVar.j(rf6.M0(2131753570, null), rf6.M0(2131753569, null), new nx9((Object) sy0VarArr, j, (Object) glbVar, (byte) 4));
        } else {
            i2 = 0;
            sy0VarArr = sy0VarArr2;
            mqeVar = mqeVar2;
        }
        String M0 = rf6.M0(2131753617, null);
        String format = rf6.D0().r0().format(new Date(glbVar.date * 1000));
        String format2 = rf6.D0().o0().format(new Date(glbVar.date * 1000));
        Object[] objArr = new Object[2];
        objArr[i2] = format;
        objArr[1] = format2;
        mqeVar.g(M0, rf6.a0(null, null, 2131742092, objArr), null, null);
        String M02 = rf6.M0(2131753562, null);
        String format3 = rf6.D0().r0().format(new Date(glbVar.expires * 1000));
        String format4 = rf6.D0().o0().format(new Date(glbVar.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[i2] = format3;
        objArr2[1] = format4;
        mqeVar.g(M02, rf6.a0(null, null, 2131742092, objArr2), null, null);
        j2.addView(mqeVar, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        aa6 aa6Var = new aa6(context, wueVar);
        bwe.X(aa6Var, ave.t6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setText(pm.S2(rf6.M0(2131744344, null), -1, i2, new ch1(context, (byte) 18), null));
        aa6Var.setGravity(17);
        j2.addView(aa6Var, g2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131747363, null), false, true);
        k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 6));
        j2.addView(k61Var, g2i.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.Q = j2;
        sy0VarArr[0] = g;
        g.U0 = false;
        g.D();
        e T = LaunchActivity.T();
        if (!pm.S1() && !pm.w1(T)) {
            sy0VarArr[0].U(T);
        }
        vv4Var.setPaused(false);
        sy0VarArr[0].show();
        sy0VarArr[0].n(new jva((Object) vv4Var, (byte) 9));
    }

    public static c8a r1(Context context, int i, nxc nxcVar, rjf rjfVar, wue wueVar) {
        xk xkVar = xk.a;
        c8a c8aVar = new c8a(context, wueVar, i, nxcVar == null ? wk.h(gg7.w1(i).r4.o.f(), xkVar) : nxcVar.resale_ton_only ? roe.c(nxcVar, xk.b) : roe.c(nxcVar, xkVar), new li9(rjfVar, r8, (byte) 20));
        c8a[] c8aVarArr = {c8aVar};
        c8aVar.show();
        return c8aVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final rjf rjfVar, wue wueVar) {
        sy0[] sy0VarArr;
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        k61 k61Var = null;
        textView.setText(rf6.M0(2131747264, null));
        textView.setTextSize(1, 20.0f);
        int i = ave.A6;
        bwe.X(textView, i, wueVar);
        linearLayout.addView(textView, g2i.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        m08 m08Var = new m08(context, wueVar);
        m08Var.setForceForceUseCenter(true);
        m08Var.setText(rf6.M0(2131747265, null));
        m08Var.setLeftPadding(pm.M(36.0f));
        bwe.X(editTextBoldCursor, i, wueVar);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pm.M(16.0f);
        editTextBoldCursor.setPadding(pm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        bwe.C(editTextBoldCursor, ave.fg, wueVar);
        bwe.l(editTextBoldCursor, 36, ave.gg, wueVar);
        editTextBoldCursor.setGravity(rf6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new xu0(m08Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, g2i.p(-1, -2, 1.0f, ws7.D1));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(linearLayout2, g2i.e(-1, -2, 48));
        linearLayout.addView(m08Var, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        bwe.X(textView2, ave.u6, null);
        m08Var.addView(textView2, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        aa6 aa6Var = new aa6(context, null);
        aa6Var.setText(pm.I2(pm.S2(rf6.M0(2131747267, null), -1, 0, new ch1(context, (byte) 17), null), true));
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.t6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        linearLayout.addView(aa6Var, g2i.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final k61 i2 = loa.i(24, wueVar, context, true);
        i2.i(rf6.M0(j > 0 ? 2131747263 : 2131747269, null), false, true);
        linearLayout.addView(i2, g2i.o(-1, 48));
        if (j > 0 && z) {
            k61 i3 = loa.i(24, wueVar, context, false);
            i3.i(rf6.M0(2131747268, null), false, false);
            linearLayout.addView(i3, g2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            k61Var = i3;
        }
        g.Q = linearLayout;
        final sy0[] sy0VarArr2 = {g};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new s1b(editTextBoldCursor, m08Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: z0b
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
                rjfVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new b1b(editTextBoldCursor2, sy0VarArr2, (byte) 1));
                return true;
            }
        });
        a1b a1bVar = new a1b(zArr, rjfVar, editTextBoldCursor, i2, sy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(a1bVar);
        if (k61Var != null) {
            k61 k61Var2 = k61Var;
            a1b a1bVar2 = new a1b(zArr, rjfVar, k61Var2, editTextBoldCursor2, sy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            sy0VarArr = sy0VarArr2;
            k61Var2.setOnClickListener(a1bVar2);
        } else {
            sy0VarArr = sy0VarArr2;
        }
        sy0VarArr[0].D();
        sy0VarArr[0].setOnDismissListener(new wg4(editTextBoldCursor2, (byte) 3));
        sy0VarArr[0].show();
        e R = LaunchActivity.R();
        pm.i3(new b1b(sy0VarArr, editTextBoldCursor2), R instanceof wu1 ? ((wu1) R).pa() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fde  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x1023  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1075  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x10ad  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x10d3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0e8f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0d9b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0da9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0dba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0e96 A[LOOP:0: B:66:0x0e03->B:75:0x0e96, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0ea6 A[EDGE_INSN: B:76:0x0ea6->B:77:0x0ea6 BREAK  A[LOOP:0: B:66:0x0e03->B:75:0x0e96], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0f20 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f33  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0f36  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f46  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0fa8  */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sy0 t1(final Context context, final boolean z, final long j, final int i, final kyc kycVar, final wue wueVar) {
        boolean z2;
        sy0 sy0Var;
        sy0[] sy0VarArr;
        Context context2;
        int i2;
        kyc kycVar2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        wue wueVar2;
        bnc bncVar;
        long j3;
        tq5 tq5Var;
        tq5 d;
        int i3;
        final sy0[] sy0VarArr2;
        int i4;
        String L0;
        fwc fwcVar;
        wue wueVar3;
        ViewGroup viewGroup;
        sy0[] sy0VarArr3;
        CharSequence charSequence;
        kyc kycVar3;
        Context context3;
        int i5;
        final sy0[] sy0VarArr4;
        mqe mqeVar;
        mqe mqeVar2;
        mqe mqeVar3;
        mqe mqeVar4;
        mqe mqeVar5;
        mqe mqeVar6;
        lyc lycVar;
        boolean z5;
        fwc fwcVar2;
        ?? r3;
        e T;
        iqb O0;
        CharSequence charSequence2;
        int i6;
        int i7;
        tq5 tq5Var2;
        tq5 d2;
        kyc kycVar4;
        mqe mqeVar7;
        sy0[] sy0VarArr5;
        final int i8;
        final sy0[] sy0VarArr6;
        int i9;
        long j4;
        mqe mqeVar8;
        int i10;
        long j5;
        xxc xxcVar;
        kyc kycVar5;
        ViewGroup viewGroup2;
        if (kycVar == null || context == null) {
            return null;
        }
        xxc xxcVar2 = kycVar.amount;
        boolean z6 = xxcVar2 instanceof zxc;
        int i11 = kycVar.flags;
        boolean z7 = (i11 & TLObject.FLAG_13) != 0;
        boolean z8 = ((131072 & i11) == 0 || kycVar.paid_message) ? false : true;
        boolean z9 = (z8 || (i11 & 65536) == 0 || kycVar.paid_message) ? false : true;
        boolean c = zbi.c(xxcVar2);
        boolean a = zbi.a(kycVar.amount);
        sy0 sy0Var2 = new sy0(wueVar, context, false, false);
        sy0Var2.D();
        sy0[] sy0VarArr7 = new sy0[1];
        final LinearLayout j6 = dd8.j(context, 1);
        j6.setPadding(0, pm.M((z7 || kycVar.gift || (kycVar.stargift_resale && (kycVar.stargift instanceof nxc))) ? 0.0f : 20.0f), 0, pm.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (kycVar.stargift_resale) {
            fwc fwcVar3 = kycVar.stargift;
            if (fwcVar3 instanceof nxc) {
                nxc nxcVar = (nxc) fwcVar3;
                twc twcVar = (twc) l0b.i(nxcVar.attributes, twc.class);
                zwc zwcVar = (zwc) l0b.i(nxcVar.attributes, zwc.class);
                cn cnVar = new cn(pm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                sy0VarArr = sy0VarArr7;
                sy0Var = sy0Var2;
                m1b m1bVar = new m1b(context, matrix, radialGradient, paint, cnVar);
                cnVar.l(m1bVar);
                cnVar.i(zwcVar.document, false);
                m1bVar.setOrientation(1);
                wf0 wf0Var = new wf0(context);
                m1(wf0Var.getImageReceiver(), kycVar.stargift, ws7.p2);
                m1bVar.addView(wf0Var, g2i.t(ws7.p2, ws7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(nxcVar.slug)) {
                    u8i.a(wf0Var);
                    wf0Var.setOnClickListener(new ag((Object) context, i, (Object) nxcVar, (byte) 18));
                }
                TextView b = nci.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(nxcVar.title);
                m1bVar.addView(b, g2i.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = nci.b(context, 13.0f, 0, false, null);
                b2.setTextColor(twcVar.text_color | (-16777216));
                b2.setText(rf6.I(nxcVar.num, "Gift2CollectionNumber"));
                m1bVar.addView(b2, g2i.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = nci.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                xxc xxcVar3 = kycVar.amount;
                b3.setText(b1(xxcVar3, TextUtils.concat(c ? "+" : "", O0(xxcVar3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (kycVar.refund) {
                    L0(spannableStringBuilder, b3, rf6.L0(2131744448));
                } else if (kycVar.failed) {
                    L0(spannableStringBuilder, b3, rf6.L0(2131744528));
                } else if (kycVar.pending) {
                    L0(spannableStringBuilder, b3, rf6.L0(2131744471));
                }
                b3.setText(spannableStringBuilder);
                m1bVar.addView(b3, g2i.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(m1bVar, g2i.o(-1, -2));
                wueVar2 = wueVar;
                context2 = context;
                kycVar2 = kycVar;
                linearLayout = j6;
                str = "";
                z3 = z9;
                sy0VarArr2 = sy0VarArr;
                mqe mqeVar9 = new mqe(context2, wueVar2);
                fwcVar = kycVar2.stargift;
                if (fwcVar == null) {
                    if (kycVar2.stargift_upgrade) {
                        if ((kycVar2.flags & 256) == 0 || kycVar2.msg_id <= 0) {
                            kycVar5 = kycVar2;
                            viewGroup2 = linearLayout;
                        } else {
                            g61 g61Var = (g61) ((jqe) mqeVar9.e(rf6.L0(2131744638), rf6.L0(2131744645)).getChildAt(1)).getChildAt(0);
                            b6c b6cVar = new b6c();
                            b6cVar.msg_id = kycVar2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            kycVar5 = kycVar;
                            l0b.t(i).J(b6cVar, new hp2((Object) g61Var, i, (Object) context4, (Object) wueVar2, (byte) 9));
                        }
                        lyc lycVar2 = kycVar5.peer;
                        if (lycVar2 instanceof myc) {
                            long n = nth.n(((myc) lycVar2).peer);
                            mqeVar9.o(rf6.L0(2131744628), i, n, new t0b(sy0VarArr2, n, (byte) 5));
                            wueVar3 = wueVar;
                            mqeVar2 = mqeVar9;
                            i5 = i;
                            sy0VarArr3 = sy0VarArr2;
                            charSequence = " ";
                            kycVar3 = kycVar5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            wueVar3 = wueVar;
                            mqeVar6 = mqeVar9;
                            sy0VarArr3 = sy0VarArr2;
                            charSequence = " ";
                            kycVar3 = kycVar5;
                            viewGroup = viewGroup2;
                        }
                    } else {
                        final Context context5 = context2;
                        kyc kycVar6 = kycVar2;
                        if (fwcVar instanceof nxc) {
                            String str2 = fwcVar.slug;
                            if (TextUtils.isEmpty(str2)) {
                                i9 = 2131750071;
                            } else {
                                String L02 = rf6.L0(2131750070);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750071;
                                sb.append(kycVar6.stargift.title);
                                sb.append(" #");
                                sb.append(kycVar6.stargift.num);
                                mqeVar9.j(L02, sb.toString(), new lw8((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = zhf.h(i).e();
                            long n2 = nth.n(((myc) kycVar6.peer).peer);
                            if (!kycVar6.offer) {
                                if (kycVar6.stargift_resale) {
                                    if (a) {
                                        mqeVar9.e(rf6.L0(kycVar6.refund ? 2131744640 : 2131744642), rf6.L0(2131744645));
                                    } else {
                                        mqeVar9.e(rf6.L0(kycVar6.refund ? 2131744642 : 2131744640), rf6.L0(2131744645));
                                        j4 = e;
                                    }
                                } else if (kycVar6.stargift_drop_original_details) {
                                    mqeVar9.e(rf6.L0(2131744641), rf6.L0(2131744645));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    mqeVar9.e(rf6.L0(2131744639), rf6.L0(2131744645));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (a) {
                                mqeVar9.e(rf6.L0(kycVar6.refund ? 2131744640 : 2131744644), rf6.L0(2131744645));
                                j4 = n2;
                                n2 = e;
                            } else {
                                mqeVar9.e(rf6.L0(kycVar6.refund ? 2131744643 : 2131744640), rf6.L0(2131744645));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                sy0VarArr4 = sy0VarArr2;
                                final byte b4 = 0;
                                wueVar3 = wueVar;
                                mqeVar8 = mqeVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                mqeVar8.o(rf6.L0(i9), i, j7, new Runnable() { // from class: y0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        sy0[] sy0VarArr8 = sy0VarArr4;
                                        switch (b5) {
                                            case 0:
                                                sy0VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = dd8.i(j9, "user_id");
                                                    if (j9 == j8) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                sy0VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = dd8.i(j9, "user_id");
                                                    if (j9 == j8) {
                                                        i14.putBoolean("my_profile", true);
                                                    }
                                                    i14.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(i14, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                wueVar3 = wueVar;
                                mqeVar8 = mqeVar9;
                                viewGroup = linearLayout;
                                sy0VarArr4 = sy0VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final sy0[] sy0VarArr8 = sy0VarArr4;
                                mqeVar8.o(rf6.L0(2131749802), i, j9, new Runnable() { // from class: y0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        sy0[] sy0VarArr82 = sy0VarArr8;
                                        switch (b52) {
                                            case 0:
                                                sy0VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = dd8.i(j92, "user_id");
                                                    if (j92 == j82) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                sy0VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = dd8.i(j92, "user_id");
                                                    if (j92 == j82) {
                                                        i14.putBoolean("my_profile", true);
                                                    }
                                                    i14.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(i14, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                            mqe mqeVar10 = mqeVar8;
                            if ((i10 == 0 || kycVar6.stargift_resale) && (xxcVar = kycVar6.starref_amount) != null && kycVar6.starref_commission_permille > 0) {
                                xxc xxcVar4 = kycVar6.amount;
                                if ((xxcVar4 instanceof zxc) && (xxcVar instanceof zxc)) {
                                    zxc zxcVar = new zxc();
                                    zxcVar.amount = kycVar6.amount.amount + kycVar6.starref_amount.amount;
                                    fn2[] fn2VarArr = new fn2[1];
                                    mqeVar10.e(i1(kycVar6.amount, "⭐️ " + ((Object) O0(zxcVar)), fn2VarArr), rf6.L0(2131744368));
                                    fn2 fn2Var = fn2VarArr[0];
                                    if (fn2Var != null) {
                                        fn2Var.y = ave.u0(ave.xi, wueVar3);
                                    }
                                } else {
                                    mqeVar10.e(j1(kycVar6.amount instanceof zxc, "⭐️ ".concat(rf6.E(Math.abs(Math.round(zbi.d(kycVar6.starref_amount) + zbi.d(xxcVar4))), ',')), 0.8f, null), rf6.L0(2131744368));
                                }
                            }
                            i5 = i;
                            mqeVar5 = mqeVar10;
                            charSequence = " ";
                            kycVar3 = kycVar6;
                            context3 = context5;
                            sy0VarArr3 = sy0VarArr4;
                            mqeVar2 = mqeVar5;
                        } else {
                            wueVar3 = wueVar;
                            viewGroup = linearLayout;
                            final sy0[] sy0VarArr9 = sy0VarArr2;
                            if (kycVar6.refund) {
                                i5 = i;
                                mqeVar6 = mqeVar9;
                                charSequence = " ";
                                kycVar3 = kycVar6;
                                sy0VarArr3 = sy0VarArr9;
                            } else {
                                long e2 = j == 0 ? zhf.h(i).e() : j;
                                final long n3 = nth.n(kycVar6.peer.peer);
                                s8d b22 = gg7.w1(i).b2(Long.valueOf(n3));
                                if (c) {
                                    if (n3 != e2) {
                                        String L03 = rf6.L0(2131744626);
                                        Runnable s0bVar = new s0b(sy0VarArr9, kycVar6, n3, (byte) 4);
                                        String L04 = (b22 == null || iif.z(b22) || iif.b(n3)) ? null : rf6.L0(2131750162);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: q0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                sy0[] sy0VarArr10 = sy0VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        sy0 sy0Var3 = sy0VarArr10[0];
                                                        Objects.requireNonNull(sy0Var3);
                                                        new d25(context5, i8, n3, null, new pk9(sy0Var3, (byte) 16)).show();
                                                        break;
                                                    default:
                                                        sy0 sy0Var4 = sy0VarArr10[0];
                                                        Objects.requireNonNull(sy0Var4);
                                                        new d25(context5, i8, n3, null, new pk9(sy0Var4, (byte) 16)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        mqeVar7 = mqeVar9;
                                        sy0VarArr6 = sy0VarArr9;
                                        mqeVar7.n(L03, i8, n3, s0bVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        mqeVar7 = mqeVar9;
                                        sy0VarArr6 = sy0VarArr9;
                                    }
                                    final byte b7 = 0;
                                    mqeVar7.o(rf6.L0(2131744625), i8, e2, new Runnable() { // from class: r0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            sy0[] sy0VarArr10 = sy0VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    sy0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", zhf.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    sy0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", zhf.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    sy0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", zhf.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    sy0VarArr5 = sy0VarArr6;
                                    kycVar4 = kycVar;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        mqeVar9.o(rf6.L0(2131744626), i, j10, new Runnable() { // from class: r0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                sy0[] sy0VarArr10 = sy0VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        sy0VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", zhf.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        sy0VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", zhf.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        sy0VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", zhf.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = rf6.L0(2131744625);
                                    Runnable s0bVar2 = new s0b(sy0VarArr9, kycVar, n3, (byte) 0);
                                    kycVar4 = kycVar;
                                    String L06 = (b22 == null || iif.z(b22) || iif.b(n3)) ? null : rf6.L0(2131750162);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: q0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            sy0[] sy0VarArr10 = sy0VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    sy0 sy0Var3 = sy0VarArr10[0];
                                                    Objects.requireNonNull(sy0Var3);
                                                    new d25(context, i, n3, null, new pk9(sy0Var3, (byte) 16)).show();
                                                    break;
                                                default:
                                                    sy0 sy0Var4 = sy0VarArr10[0];
                                                    Objects.requireNonNull(sy0Var4);
                                                    new d25(context, i, n3, null, new pk9(sy0Var4, (byte) 16)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    mqeVar7 = mqeVar9;
                                    sy0VarArr5 = sy0VarArr9;
                                    mqeVar7.n(L05, i, n3, s0bVar2, L06, runnable2);
                                }
                                mqeVar4 = mqeVar7;
                                charSequence = " ";
                                kycVar3 = kycVar4;
                                sy0VarArr3 = sy0VarArr5;
                                context3 = context;
                                mqeVar = mqeVar4;
                                i5 = i;
                                mqeVar2 = mqeVar;
                            }
                        }
                    }
                    context3 = context;
                    mqeVar2 = mqeVar6;
                } else {
                    kyc kycVar7 = kycVar2;
                    wueVar3 = wueVar2;
                    viewGroup = linearLayout;
                    lyc lycVar3 = kycVar7.peer;
                    if (lycVar3 instanceof myc) {
                        final long n4 = nth.n(lycVar3.peer);
                        if (kycVar7.paid_message) {
                            mqeVar9.o(rf6.L0(c ? 2131750071 : 2131749802), i, n4, new t0b(sy0VarArr2, n4, (byte) 0));
                            if (kycVar7.starref_amount != null && kycVar7.starref_commission_permille > 0) {
                                mqeVar9.e(j1(kycVar7.amount instanceof zxc, "⭐️ ".concat(rf6.E(Math.abs(Math.round(zbi.d(kycVar7.starref_amount) + zbi.d(kycVar7.amount))), ',')), 0.8f, null), rf6.L0(2131744368));
                            }
                            mqeVar3 = mqeVar9;
                            sy0VarArr3 = sy0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = nth.n(kycVar7.starref_peer);
                            mqeVar9.j(rf6.L0(2131744648), rf6.L0(2131744647), new t0b(sy0VarArr2, j, (byte) 1));
                            mqeVar9.o(rf6.L0(2131744651), i, n5, new t0b(sy0VarArr2, n5, (byte) 2));
                            mqeVar9.o(rf6.L0(2131744646), i, n4, new t0b(sy0VarArr2, n4, (byte) 3));
                            mqe mqeVar11 = mqeVar9;
                            mqeVar11.e(fc.R0(kycVar7.starref_commission_permille), rf6.L0(2131744650));
                            i5 = i;
                            sy0VarArr3 = sy0VarArr2;
                            charSequence = " ";
                            kycVar3 = kycVar7;
                            mqeVar6 = mqeVar11;
                            context3 = context;
                            mqeVar2 = mqeVar6;
                        } else {
                            mqe mqeVar12 = mqeVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                mqeVar12.j(rf6.L0(2131744648), rf6.L0(2131744647), new sc2(i, context, j, n4, sy0VarArr2, wueVar3, (byte) 7));
                                mqeVar12.o(rf6.L0(2131744649), i, n4, new t0b(sy0VarArr2, n4, (byte) 4));
                                sy0VarArr3 = sy0VarArr2;
                                mqeVar3 = mqeVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    mqeVar12.o(rf6.L0(2131744626), i, n4, new s0b(sy0VarArr2, kycVar7, n4, (byte) 1));
                                    mqeVar12.o(rf6.L0(2131744625), i, zhf.h(i).e(), new Runnable() { // from class: r0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            sy0[] sy0VarArr10 = sy0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    sy0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", zhf.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    sy0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", zhf.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    sy0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", zhf.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    sy0[] sy0VarArr10 = sy0VarArr2;
                                    kycVar3 = kycVar;
                                    mqeVar12.j(rf6.L0(2131744624), rf6.L0(2131744623), new s0b(sy0VarArr10, kycVar, n4, (byte) 2));
                                    mqeVar12.e(R0(kycVar3.amount), rf6.L0(2131744627));
                                    context3 = context;
                                    i5 = i;
                                    mqeVar2 = mqeVar12;
                                    sy0VarArr3 = sy0VarArr10;
                                } else {
                                    final sy0[] sy0VarArr11 = sy0VarArr2;
                                    kycVar3 = kycVar7;
                                    if (!kycVar3.subscription || z) {
                                        sy0VarArr4 = sy0VarArr11;
                                        mqe mqeVar13 = mqeVar12;
                                        if (kycVar3.premium_gift) {
                                            final byte b11 = 1;
                                            mqeVar13.o(rf6.L0(2131749802), i, n4, new Runnable() { // from class: v0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    sy0[] sy0VarArr12 = sy0VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            mqeVar13.e(rf6.I(kycVar3.premium_gift_months, "Months"), rf6.L0(2131744352));
                                        } else if (!kycVar3.posts_search) {
                                            final byte b12 = 2;
                                            sy0VarArr3 = sy0VarArr4;
                                            context3 = context;
                                            mqeVar13.o(rf6.L0(2131744351), i, n4, new Runnable() { // from class: v0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    sy0[] sy0VarArr12 = sy0VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            sy0VarArr12[0].dismiss();
                                                            if (!iif.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(wu1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                j4h.u(context6, rf6.M0(2131744342, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            mqeVar2 = mqeVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        mqeVar5 = mqeVar13;
                                        sy0VarArr3 = sy0VarArr4;
                                        mqeVar2 = mqeVar5;
                                    } else {
                                        final byte b13 = 0;
                                        mqeVar12.o(rf6.L0(2131744580), i, n4, new Runnable() { // from class: v0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                sy0[] sy0VarArr12 = sy0VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        sy0VarArr12[0].dismiss();
                                                        if (!iif.C(j11)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(wu1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            j4h.u(context6, rf6.M0(2131744342, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        sy0VarArr12[0].dismiss();
                                                        if (!iif.C(j11)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(wu1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            j4h.u(context6, rf6.M0(2131744342, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        sy0VarArr12[0].dismiss();
                                                        if (!iif.C(j11)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(wu1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            j4h.u(context6, rf6.M0(2131744342, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        mqeVar = mqeVar12;
                                        sy0VarArr3 = sy0VarArr11;
                                        i5 = i;
                                        mqeVar2 = mqeVar;
                                    }
                                }
                            }
                        }
                        kycVar3 = kycVar7;
                        mqeVar4 = mqeVar3;
                        context3 = context;
                        mqeVar = mqeVar4;
                        i5 = i;
                        mqeVar2 = mqeVar;
                    } else {
                        mqe mqeVar14 = mqeVar9;
                        sy0VarArr3 = sy0VarArr2;
                        charSequence = " ";
                        kycVar3 = kycVar7;
                        context3 = context;
                        i5 = i;
                        if (lycVar3 instanceof qyc) {
                            if (kycVar3.gift) {
                                aa6 aa6Var = new aa6(context3, wueVar3);
                                aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                                aa6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = ave.Rc;
                                bwe.X(aa6Var, i13, wueVar3);
                                bwe.G(aa6Var, i13, wueVar3);
                                aa6Var.setTextSize(1, 14.0f);
                                aa6Var.setSingleLine(true);
                                aa6Var.setDisablePaddingsOffsetY(true);
                                ae0 ae0Var = new ae0(24.0f, i5, aa6Var);
                                String L07 = rf6.L0(z6 ? 2131744346 : 2131744343);
                                in2 a2 = h2b.a(24, "fragment");
                                int M = pm.M(16.0f);
                                int M2 = pm.M(16.0f);
                                a2.e = M;
                                a2.f = M2;
                                ae0Var.b.e0(a2);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(ae0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new o1b(sy0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                aa6Var.setText(spannableStringBuilder2);
                                mqeVar14.m(aa6Var, rf6.L0(2131744351));
                                mqeVar2 = mqeVar14;
                            } else {
                                mqeVar14.e(rf6.L0(2131750439), rf6.L0(2131744349));
                                mqeVar2 = mqeVar14;
                            }
                        } else if (lycVar3 instanceof pyc) {
                            mqeVar14.e(rf6.L0(2131754184), rf6.L0(2131744349));
                            mqeVar2 = mqeVar14;
                        } else if (lycVar3 instanceof ryc) {
                            mqeVar14.e(rf6.L0(2131746750), rf6.L0(2131744349));
                            mqeVar2 = mqeVar14;
                        } else {
                            mqeVar2 = mqeVar14;
                            if (lycVar3 instanceof syc) {
                                mqeVar14.e(rf6.L0(2131744379), rf6.L0(2131744349));
                                mqeVar2 = mqeVar14;
                            }
                        }
                    }
                }
                lycVar = kycVar3.peer;
                if ((lycVar instanceof myc) && (kycVar3.flags & 256) != 0) {
                    long n6 = nth.n(lycVar.peer);
                    if (z) {
                        n6 = j;
                    }
                    O0 = gg7.w1(i5).O0(Long.valueOf(-n6));
                    if (O0 != null) {
                        aa6 aa6Var2 = new aa6(context3, wueVar3);
                        aa6Var2.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                        aa6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = ave.Rc;
                        bwe.X(aa6Var2, i14, wueVar3);
                        bwe.G(aa6Var2, i14, wueVar3);
                        aa6Var2.setTextSize(1, 14.0f);
                        aa6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!kycVar3.extended_media.isEmpty()) {
                            ArrayList a3 = nbi.a(kycVar3.extended_media);
                            int size = a3.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj = a3.get(i16);
                                int i17 = i16 + 1;
                                ArrayList arrayList = a3;
                                mfc mfcVar = (mfc) obj;
                                z5 = z6;
                                int i18 = size;
                                ar5 ar5Var = new ar5(24.0f, i5, aa6Var2);
                                if (!(mfcVar instanceof fgc)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(mfcVar instanceof rfc)) {
                                        tq5Var2 = null;
                                        if (tq5Var2 == null) {
                                            ar5Var.a(6.0f);
                                            ar5Var.b.b0(tq5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(ar5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i15 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i15 = i6;
                                        }
                                        if (i15 < 3) {
                                            break;
                                        }
                                        size = i18;
                                        charSequence = charSequence2;
                                        z6 = z5;
                                        i16 = i7;
                                        a3 = arrayList;
                                    } else {
                                        d2 = tq5.d(le4.x(pm.M(24.0f), mfcVar.document.thumbs, true), mfcVar.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    d2 = tq5.j(le4.x(pm.M(24.0f), mfcVar.photo.sizes, true), mfcVar.photo);
                                }
                                tq5Var2 = d2;
                                if (tq5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = gd2.K(false, O0);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            dd8.r(sb2, gg7.w1(i5).S2, "/", K, "/");
                            sb2.append(kycVar3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        s0b s0bVar3 = new s0b(sy0VarArr3, n6, kycVar3);
                        byte b14 = 13;
                        spannableStringBuilder3.setSpan(new g41(s0bVar3, b14), length, spannableStringBuilder3.length(), 33);
                        aa6Var2.setSingleLine(true);
                        aa6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        aa6Var2.setText(spannableStringBuilder3);
                        aa6Var2.setOnClickListener(new nea(s0bVar3, b14));
                        mqeVar2.m(aa6Var2, rf6.L0(kycVar3.reaction ? 2131744360 : 2131744361));
                        if (!TextUtils.isEmpty(kycVar3.id) && !z2) {
                            String L08 = rf6.L0(2131744366);
                            String str3 = kycVar3.id;
                            mqeVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new jua((Object) sy0VarArr3, (Object) wueVar3, (byte) 18));
                        }
                        if (kycVar3.floodskip && kycVar3.floodskip_number > 0) {
                            mqeVar2.e(rf6.I(kycVar3.floodskip_number, "StarsTransactionFloodskipNumber"), rf6.L0(2131744372));
                        }
                        mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.date * 1000)), rf6.D0().o0().format(new Date(kycVar3.date * 1000))), rf6.L0(2131744378));
                        fwcVar2 = kycVar3.stargift;
                        if (fwcVar2 != null) {
                            if (fwcVar2.limited) {
                                K0(mqeVar2, i5, fwcVar2, wueVar3);
                            }
                            if (!TextUtils.isEmpty(kycVar3.description)) {
                                mqeVar2.b(new SpannableStringBuilder(kycVar3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(mqeVar2, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((kycVar3.flags & 32) != 0) {
                            mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.transaction_date * 1000)), rf6.D0().o0().format(new Date(kycVar3.transaction_date * 1000))), rf6.L0(2131744347));
                        }
                        if (!z5) {
                            aa6 aa6Var3 = new aa6(context3, wueVar3);
                            bwe.X(aa6Var3, ave.t6, wueVar3);
                            bwe.G(aa6Var3, ave.Rc, wueVar3);
                            aa6Var3.setTextSize(1, 14.0f);
                            aa6Var3.setText(pm.U2(rf6.L0(2131744344), new ch1(context3, (byte) 16)));
                            aa6Var3.setGravity(17);
                            viewGroup3.addView(aa6Var3, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        k61 k61Var = new k61(context3, wueVar3);
                        k61Var.f();
                        if ((kycVar3.flags & 32) != 0) {
                            r3 = 0;
                            k61Var.h(rf6.L0(2131744340), false);
                        } else {
                            r3 = 0;
                            k61Var.h(rf6.L0(2131747363), false);
                        }
                        viewGroup3.addView(k61Var, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        sy0 sy0Var3 = sy0Var;
                        sy0Var3.Q = viewGroup3;
                        sy0VarArr3[r3] = sy0Var3;
                        sy0Var3.U0 = r3;
                        if ((kycVar3.flags & 32) != 0) {
                            k61Var.setOnClickListener(new su8(context3, kycVar3, (byte) 22));
                        } else {
                            k61Var.setOnClickListener(new i5(sy0VarArr3, (byte) 4));
                        }
                        sy0VarArr3[0].D();
                        T = LaunchActivity.T();
                        if (!pm.S1() && !pm.w1(T)) {
                            sy0VarArr3[0].U(T);
                        }
                        sy0VarArr3[0].show();
                        return sy0VarArr3[0];
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(kycVar3.id)) {
                    String L082 = rf6.L0(2131744366);
                    String str32 = kycVar3.id;
                    mqeVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new jua((Object) sy0VarArr3, (Object) wueVar3, (byte) 18));
                }
                if (kycVar3.floodskip) {
                    mqeVar2.e(rf6.I(kycVar3.floodskip_number, "StarsTransactionFloodskipNumber"), rf6.L0(2131744372));
                }
                mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.date * 1000)), rf6.D0().o0().format(new Date(kycVar3.date * 1000))), rf6.L0(2131744378));
                fwcVar2 = kycVar3.stargift;
                if (fwcVar2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(mqeVar2, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((kycVar3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                k61 k61Var2 = new k61(context3, wueVar3);
                k61Var2.f();
                if ((kycVar3.flags & 32) != 0) {
                }
                viewGroup32.addView(k61Var2, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                sy0 sy0Var32 = sy0Var;
                sy0Var32.Q = viewGroup32;
                sy0VarArr3[r3] = sy0Var32;
                sy0Var32.U0 = r3;
                if ((kycVar3.flags & 32) != 0) {
                }
                sy0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!pm.S1()) {
                    sy0VarArr3[0].U(T);
                }
                sy0VarArr3[0].show();
                return sy0VarArr3[0];
            }
        }
        z2 = z7;
        sy0Var = sy0Var2;
        sy0VarArr = sy0VarArr7;
        final wf0 wf0Var2 = new wf0(context);
        if (kycVar.premium_gift) {
            o1(wf0Var2, wf0Var2.getImageReceiver(), kycVar.premium_gift_months);
            j6.addView(wf0Var2, g2i.t(ws7.p2, ws7.p2, 17, 0, -8, 0, 10));
        } else if (kycVar.posts_search) {
            in2 b15 = yca.b(100, "search");
            int M3 = pm.M(40.0f);
            int M4 = pm.M(40.0f);
            b15.e = M3;
            b15.f = M4;
            wf0Var2.setImageDrawable(b15);
        } else {
            fwc fwcVar4 = kycVar.stargift;
            if (fwcVar4 == null) {
                if (z2 || kycVar.gift) {
                    context2 = context;
                    i2 = i;
                    kycVar2 = kycVar;
                    linearLayout = j6;
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    wueVar2 = wueVar;
                    if (kycVar2.amount instanceof zxc) {
                        p1(wf0Var2, wf0Var2.getImageReceiver(), kycVar2.amount.amount);
                    } else {
                        l1(wf0Var2, wf0Var2.getImageReceiver(), kycVar2.amount.amount);
                    }
                    linearLayout.addView(wf0Var2, g2i.t(ws7.p2, ws7.p2, 17, 0, -8, 0, 10));
                } else if (kycVar.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    kycVar2 = kycVar;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    wueVar2 = wueVar;
                    lyc lycVar4 = kycVar2.peer;
                    if (lycVar4 instanceof myc) {
                        if (kycVar2.photo != null) {
                            wf0Var2.setRoundRadius(pm.M(50.0f));
                            z3 = z9;
                            wf0Var2.q(tq5.p(o6g.c(kycVar2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            wf0Var2.setRoundRadius(pm.M(50.0f));
                            if (z3) {
                                bncVar = kycVar2.starref_peer;
                            } else if (kycVar2.subscription && z4) {
                                j3 = j2;
                                nd0 nd0Var = new nd0();
                                str = "";
                                if (j3 < 0) {
                                    s8d b23 = gg7.w1(i2).b2(Long.valueOf(j3));
                                    nd0Var.m(b23);
                                    wf0Var2.g(b23, nd0Var);
                                } else {
                                    iqb O02 = gg7.w1(i2).O0(Long.valueOf(-j3));
                                    nd0Var.k(O02);
                                    wf0Var2.g(O02, nd0Var);
                                }
                            } else {
                                bncVar = kycVar2.peer.peer;
                            }
                            j3 = nth.n(bncVar);
                            nd0 nd0Var2 = new nd0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(wf0Var2, g2i.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        in2 b16 = yca.b(100, lycVar4 instanceof pyc ? "ios" : lycVar4 instanceof ryc ? "android" : lycVar4 instanceof syc ? "premiumbot" : lycVar4 instanceof qyc ? "fragment" : lycVar4 instanceof oyc ? "ads" : lycVar4 instanceof nyc ? "api" : "?");
                        int M5 = pm.M(40.0f);
                        int M6 = pm.M(40.0f);
                        b16.e = M5;
                        b16.f = M6;
                        wf0Var2.setImageDrawable(b16);
                    }
                } else {
                    wf0Var2.setRoundRadius(pm.M(30.0f));
                    gfc gfcVar = kycVar.extended_media.get(0);
                    mfc mfcVar2 = gfcVar instanceof hfc ? ((hfc) gfcVar).media : null;
                    if (mfcVar2 instanceof fgc) {
                        d = tq5.j(le4.x(pm.M(100.0f), mfcVar2.photo.sizes, true), mfcVar2.photo);
                    } else if (mfcVar2 instanceof rfc) {
                        d = tq5.d(le4.x(pm.M(100.0f), mfcVar2.document.thumbs, true), mfcVar2.document);
                    } else {
                        tq5Var = null;
                        wf0Var2.k(tq5Var, "100_100", null, null, null, 0);
                        j6.addView(wf0Var2, g2i.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: u0b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                kyc kycVar8 = kycVar;
                                long n7 = z11 ? j : nth.n(kycVar8.peer.peer);
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList a4 = nbi.a(kycVar8.extended_media);
                                int size2 = a4.size();
                                int i19 = 0;
                                while (i19 < size2) {
                                    Object obj2 = a4.get(i19);
                                    i19++;
                                    thc thcVar = new thc();
                                    thcVar.id = kycVar8.msg_id;
                                    thcVar.dialog_id = n7;
                                    snc sncVar = new snc();
                                    thcVar.from_id = sncVar;
                                    long j11 = -n7;
                                    sncVar.channel_id = j11;
                                    snc sncVar2 = new snc();
                                    thcVar.peer_id = sncVar2;
                                    sncVar2.channel_id = j11;
                                    thcVar.date = kycVar8.date;
                                    thcVar.flags |= 512;
                                    thcVar.media = (mfc) obj2;
                                    thcVar.noforwards = true;
                                    arrayList2.add(new z77(i, thcVar, false, false));
                                }
                                if (arrayList2.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.q0().U1(null, LaunchActivity.R(), wueVar);
                                PhotoViewer.q0().o1(arrayList2, 0, n7, 0L, 0L, new n1b(wf0Var2, j6, n7));
                            }
                        };
                        kycVar2 = kycVar;
                        z4 = z;
                        wueVar2 = wueVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        wf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    tq5Var = d;
                    wf0Var2.k(tq5Var, "100_100", null, null, null, 0);
                    j6.addView(wf0Var2, g2i.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: u0b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            kyc kycVar8 = kycVar;
                            long n7 = z11 ? j : nth.n(kycVar8.peer.peer);
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList a4 = nbi.a(kycVar8.extended_media);
                            int size2 = a4.size();
                            int i19 = 0;
                            while (i19 < size2) {
                                Object obj2 = a4.get(i19);
                                i19++;
                                thc thcVar = new thc();
                                thcVar.id = kycVar8.msg_id;
                                thcVar.dialog_id = n7;
                                snc sncVar = new snc();
                                thcVar.from_id = sncVar;
                                long j11 = -n7;
                                sncVar.channel_id = j11;
                                snc sncVar2 = new snc();
                                thcVar.peer_id = sncVar2;
                                sncVar2.channel_id = j11;
                                thcVar.date = kycVar8.date;
                                thcVar.flags |= 512;
                                thcVar.media = (mfc) obj2;
                                thcVar.noforwards = true;
                                arrayList2.add(new z77(i, thcVar, false, false));
                            }
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            PhotoViewer.q0().U1(null, LaunchActivity.R(), wueVar);
                            PhotoViewer.q0().o1(arrayList2, 0, n7, 0L, 0L, new n1b(wf0Var2, j6, n7));
                        }
                    };
                    kycVar2 = kycVar;
                    z4 = z;
                    wueVar2 = wueVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    wf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = ave.d5;
                of4.x(textView, i3, wueVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z4, kycVar2));
                TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(pm.o());
                l.setGravity(17);
                bwe.X(l, !c ? ave.dk : ave.fk, wueVar2);
                xxc xxcVar5 = kycVar2.amount;
                l.setText(j1(xxcVar5 instanceof zxc, TextUtils.concat(c ? "+" : str, O0(xxcVar5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!kycVar2.refund) {
                    L0(spannableStringBuilder4, l, rf6.L0(2131744448));
                } else if (kycVar2.failed) {
                    bwe.X(l, ave.fk, wueVar2);
                    L0(spannableStringBuilder4, l, rf6.L0(2131744528));
                } else if (kycVar2.pending) {
                    bwe.X(l, ave.hk, wueVar2);
                    L0(spannableStringBuilder4, l, rf6.L0(2131744471));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, g2i.t(-1, -2, 17, 36, 0, 36, 4));
                if (!kycVar2.paid_message && kycVar2.starref_commission_permille > 0 && c) {
                    aa6 aa6Var4 = new aa6(context2);
                    bwe.X(aa6Var4, i3, wueVar2);
                    aa6Var4.setTextSize(1, 14.0f);
                    aa6Var4.setGravity(17);
                    bwe.G(aa6Var4, ave.Rc, wueVar2);
                    aa6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) pm.X2(rf6.Z(2131744358, fc.R0(1000 - kycVar2.starref_commission_permille))));
                    if (j2 == zhf.h(i2).e() || gd2.w(2, gg7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) pm.I2(pm.U2(rf6.L0(2131744357).replace(' ', (char) 160), new vn0(j2, i2, (byte) 3)), true));
                    }
                    aa6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(aa6Var4, g2i.t(-1, -2, 17, 36, 0, 36, 4));
                    sy0VarArr2 = sy0VarArr;
                    mqe mqeVar92 = new mqe(context2, wueVar2);
                    fwcVar = kycVar2.stargift;
                    if (fwcVar == null) {
                    }
                    lycVar = kycVar3.peer;
                    if (lycVar instanceof myc) {
                    }
                    z5 = z6;
                    if (!TextUtils.isEmpty(kycVar3.id)) {
                    }
                    if (kycVar3.floodskip) {
                    }
                    mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.date * 1000)), rf6.D0().o0().format(new Date(kycVar3.date * 1000))), rf6.L0(2131744378));
                    fwcVar2 = kycVar3.stargift;
                    if (fwcVar2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(mqeVar2, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((kycVar3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    k61 k61Var22 = new k61(context3, wueVar3);
                    k61Var22.f();
                    if ((kycVar3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(k61Var22, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    sy0 sy0Var322 = sy0Var;
                    sy0Var322.Q = viewGroup322;
                    sy0VarArr3[r3] = sy0Var322;
                    sy0Var322.U0 = r3;
                    if ((kycVar3.flags & 32) != 0) {
                    }
                    sy0VarArr3[0].D();
                    T = LaunchActivity.T();
                    if (!pm.S1()) {
                    }
                    sy0VarArr3[0].show();
                    return sy0VarArr3[0];
                }
                if ((kycVar2.amount instanceof zxc) && (z2 || kycVar2.gift)) {
                    s8d b24 = kycVar2.sent_by == null ? null : gg7.w1(i2).b2(Long.valueOf(nth.n(kycVar2.sent_by)));
                    s8d b25 = kycVar2.sent_by == null ? null : gg7.w1(i2).b2(Long.valueOf(nth.n(kycVar2.received_by)));
                    boolean D = iif.D(b24);
                    if (D) {
                        bwe.X(l, ave.A6, wueVar2);
                        xxc xxcVar6 = kycVar2.amount;
                        i4 = 1;
                        l.setText(j1(xxcVar6 instanceof zxc, TextUtils.concat(O0(xxcVar6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    aa6 aa6Var5 = new aa6(context2);
                    bwe.X(aa6Var5, i3, wueVar2);
                    aa6Var5.setTextSize(i4, 16.0f);
                    aa6Var5.setGravity(17);
                    bwe.G(aa6Var5, ave.Rc, wueVar2);
                    aa6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = iif.l(b25);
                        L0 = rf6.Z(2131754624, objArr);
                    } else {
                        L0 = rf6.L0(2131754623);
                    }
                    sy0VarArr2 = sy0VarArr;
                    aa6Var5.setText(TextUtils.concat(pm.X2(L0), " ", pm.I2(pm.U2(rf6.L0(2131749279).replace(' ', (char) 160), new x0b(context2, sy0VarArr2)), true)));
                    linearLayout.addView(aa6Var5, g2i.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    sy0VarArr2 = sy0VarArr;
                    if (kycVar2.description != null && kycVar2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        bwe.X(textView2, i3, wueVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(kycVar2.description);
                        linearLayout.addView(textView2, g2i.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                mqe mqeVar922 = new mqe(context2, wueVar2);
                fwcVar = kycVar2.stargift;
                if (fwcVar == null) {
                }
                lycVar = kycVar3.peer;
                if (lycVar instanceof myc) {
                    long n62 = nth.n(lycVar.peer);
                    if (z) {
                    }
                    O0 = gg7.w1(i5).O0(Long.valueOf(-n62));
                    if (O0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(kycVar3.id)) {
                }
                if (kycVar3.floodskip) {
                }
                mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.date * 1000)), rf6.D0().o0().format(new Date(kycVar3.date * 1000))), rf6.L0(2131744378));
                fwcVar2 = kycVar3.stargift;
                if (fwcVar2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(mqeVar2, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((kycVar3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                k61 k61Var222 = new k61(context3, wueVar3);
                k61Var222.f();
                if ((kycVar3.flags & 32) != 0) {
                }
                viewGroup3222.addView(k61Var222, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                sy0 sy0Var3222 = sy0Var;
                sy0Var3222.Q = viewGroup3222;
                sy0VarArr3[r3] = sy0Var3222;
                sy0Var3222.U0 = r3;
                if ((kycVar3.flags & 32) != 0) {
                }
                sy0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!pm.S1()) {
                }
                sy0VarArr3[0].show();
                return sy0VarArr3[0];
            }
            if (fwcVar4 instanceof nxc) {
                wf0Var2.setImageDrawable(new nxa(wf0Var2, kycVar.stargift, 94, 0.44f));
                j6.addView(wf0Var2, g2i.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                m1(wf0Var2.getImageReceiver(), kycVar.stargift, ws7.p2);
                j6.addView(wf0Var2, g2i.t(ws7.p2, ws7.p2, 17, 0, -8, 0, 10));
            }
        }
        wueVar2 = wueVar;
        context2 = context;
        i2 = i;
        kycVar2 = kycVar;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = ave.d5;
        of4.x(textView3, i3, wueVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z4, kycVar2));
        TextView l2 = dd8.l(linearLayout, textView3, g2i.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(pm.o());
        l2.setGravity(17);
        bwe.X(l2, !c ? ave.dk : ave.fk, wueVar2);
        xxc xxcVar52 = kycVar2.amount;
        l2.setText(j1(xxcVar52 instanceof zxc, TextUtils.concat(c ? "+" : str, O0(xxcVar52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!kycVar2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, g2i.t(-1, -2, 17, 36, 0, 36, 4));
        if (!kycVar2.paid_message) {
        }
        if (kycVar2.amount instanceof zxc) {
        }
        sy0VarArr2 = sy0VarArr;
        if (kycVar2.description != null) {
            TextView textView22 = new TextView(context2);
            bwe.X(textView22, i3, wueVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(kycVar2.description);
            linearLayout.addView(textView22, g2i.t(-1, -2, 17, 36, 0, 36, 4));
        }
        mqe mqeVar9222 = new mqe(context2, wueVar2);
        fwcVar = kycVar2.stargift;
        if (fwcVar == null) {
        }
        lycVar = kycVar3.peer;
        if (lycVar instanceof myc) {
        }
        z5 = z6;
        if (!TextUtils.isEmpty(kycVar3.id)) {
        }
        if (kycVar3.floodskip) {
        }
        mqeVar2.e(rf6.Z(2131742092, rf6.D0().r0().format(new Date(kycVar3.date * 1000)), rf6.D0().o0().format(new Date(kycVar3.date * 1000))), rf6.L0(2131744378));
        fwcVar2 = kycVar3.stargift;
        if (fwcVar2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(mqeVar2, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((kycVar3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        k61 k61Var2222 = new k61(context3, wueVar3);
        k61Var2222.f();
        if ((kycVar3.flags & 32) != 0) {
        }
        viewGroup32222.addView(k61Var2222, g2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        sy0 sy0Var32222 = sy0Var;
        sy0Var32222.Q = viewGroup32222;
        sy0VarArr3[r3] = sy0Var32222;
        sy0Var32222.U0 = r3;
        if ((kycVar3.flags & 32) != 0) {
        }
        sy0VarArr3[0].D();
        T = LaunchActivity.T();
        if (!pm.S1()) {
        }
        sy0VarArr3[0].show();
        return sy0VarArr3[0];
    }

    public static void u1(Activity activity, int i, int i2, mcc mccVar, wue wueVar) {
        uyc uycVar = new uyc();
        uycVar.title = null;
        uycVar.description = null;
        uycVar.photo = null;
        myc mycVar = new myc();
        uycVar.peer = mycVar;
        mycVar.peer = mccVar.peer;
        uycVar.date = i2;
        uycVar.amount = zbi.b(mccVar.total_amount);
        uycVar.id = mccVar.charge.id;
        uycVar.refund = true;
        t1(activity, false, 0L, i, uycVar, wueVar);
    }

    public static void v1(Context context, int i, nqd nqdVar, wue wueVar) {
        uyc uycVar = new uyc();
        uycVar.title = nqdVar.title;
        uycVar.description = nqdVar.description;
        uycVar.photo = nqdVar.photo;
        myc mycVar = new myc();
        uycVar.peer = mycVar;
        mycVar.peer = gg7.w1(i).C1(nqdVar.bot_id);
        uycVar.date = nqdVar.date;
        uycVar.amount = zbi.b(-nqdVar.total_amount);
        uycVar.id = nqdVar.transaction_id;
        t1(context, false, 0L, i, uycVar, wueVar);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.b0;
        float f = zn0Var == null ? 0.0f : zn0Var.e;
        zn0 zn0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (zn0Var2 != null ? zn0Var2.e : 0.0f)) * pm.M(44.0f)));
    }

    @Override // e65
    public final void B0() {
        w1("SAVE_BEFORE");
        super.B0();
        ona onaVar = this.Y;
        this.i0 = onaVar != null && onaVar.i0;
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.T >= 0) {
            this.U -= rb9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        rb9 rb9Var = this.c;
        if (rb9Var == null || this.Y == null || rb9Var.getLayoutParams() == null) {
            return;
        }
        int z = c50.z(48.0f, this.f0, -pm.M(8.0f));
        int z2 = c50.z(48.0f, this.g0, -pm.M(8.0f));
        pm.A3(this.c, 0, z, 0, z2);
        rb9 rb9Var2 = this.c;
        int i = -z;
        rb9Var2.setPadding(rb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, kgf kgfVar) {
        rb9 rb9Var;
        w1("FILL_BEFORE");
        ona onaVar = this.Y;
        boolean z = onaVar != null && onaVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        l0b v = l0b.v(this.currentAccount, false);
        wb wbVar = (wb) super.v0(getParentActivity());
        aff affVar = new aff(-2);
        affVar.c = wbVar;
        arrayList.add(affVar);
        arrayList.add(aff.k(this.m0));
        k61 k61Var = this.v0;
        if (k61Var != null) {
            k61Var.setVisibility(getMessagesController().r4.O2.f ? 0 : 8);
        }
        arrayList.add(aff.E(null));
        if (getMessagesController().r4.U2.f) {
            arrayList.add(bc.i(-4, getThemedColor(ave.dk), u92.i0(rf6.M0(2131743179, null)), rf6.M0(2131743180, null)));
            arrayList.add(aff.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(aff.v(rf6.M0(2131744621, null)));
            for (int i = 0; i < v.v.size(); i++) {
                fyc fycVar = (fyc) v.v.get(i);
                int i2 = e2b.b;
                aff M = aff.M(e2b.class);
                M.H = fycVar;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(aff.q(arrayList.size(), 33));
            } else if (!v.y) {
                aff c = aff.c(-3, R.drawable.arrow_more, rf6.M0(2131744620, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(aff.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(aff.n(this.Z, -2));
            if (z && (rb9Var = this.c) != null) {
                rb9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(aff.m(this.k0));
        }
        w1("FILL_AFTER");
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
    public final void U0(int i) {
        aff G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        iqb iqbVar;
        boolean[] zArr2;
        iqb iqbVar2;
        String str2;
        int i3;
        Activity activity;
        boolean z3;
        String str3;
        long currentTime;
        long j;
        int i4;
        final uv0 uv0Var;
        final sy0[] sy0VarArr;
        final int i5;
        ?? r5;
        e T;
        zb zbVar = this.y0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.y0.O(true);
            return;
        }
        if (i6 == -2) {
            l0b.v(this.currentAccount, false).r();
            i15.c1(true, gl0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            l0b.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new mh1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(z1b.class)) {
            if (G.H instanceof jyc) {
                l0b.v(this.currentAccount, false).d(getParentActivity(), (jyc) G.H, new cd7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(e2b.class) && (G.H instanceof fyc)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final fyc fycVar = (fyc) G.H;
            wue resourceProvider = getResourceProvider();
            if (fycVar == null || parentActivity == null) {
                return;
            }
            sy0 j2 = qp8.j(parentActivity, false, 1, resourceProvider);
            sy0[] sy0VarArr2 = new sy0[1];
            LinearLayout n = of4.n(parentActivity, 1);
            n.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
            n.setClipChildren(false);
            n.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            n.addView(frameLayout, g2i.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            uv0 uv0Var2 = new uv0(zArr3, sy0VarArr2);
            ws7.f(i7).a(uv0Var2, ws7.G3);
            long n2 = nth.n(fycVar.peer);
            wf0 wf0Var = new wf0(parentActivity);
            int i8 = (n2 > 0L ? 1 : (n2 == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                s8d b2 = gg7.w1(i7).b2(Long.valueOf(n2));
                String r = iif.r(b2);
                boolean v = iif.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                iqbVar = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                iqb O0 = gg7.w1(i7).O0(Long.valueOf(-n2));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                iqbVar = O0;
            }
            iqb iqbVar3 = iqbVar;
            if (fycVar.photo != null) {
                wf0Var.setRoundRadius(pm.M(21.0f));
                zArr2 = zArr;
                wf0Var.q(tq5.p(o6g.c(fycVar.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                wf0Var.setRoundRadius(pm.M(50.0f));
                nd0 nd0Var = new nd0((wue) null);
                if (i2 < 0) {
                    iqbVar2 = iqbVar3;
                    str2 = str;
                    iqb O02 = gg7.w1(i7).O0(Long.valueOf(-n2));
                    nd0Var.o(O02);
                    wf0Var.g(O02, nd0Var);
                    frameLayout.addView(wf0Var, g2i.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    bwe.x(frameLayout, drawable, ave.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (fycVar.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, g2i.e(28, 28, 17));
                        imageView.setTranslationX(pm.M(34.0f));
                        imageView.setTranslationY(pm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, g2i.e(28, 28, 17));
                        imageView2.setTranslationX(pm.M(34.0f));
                        imageView2.setTranslationY(pm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    of4.x(textView, ave.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(fycVar.title)) {
                        textView.setText(fycVar.title);
                    } else {
                        textView.setText(rf6.M0(2131744389, null));
                    }
                    n.addView(textView, g2i.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    bwe.X(textView2, ave.v6, resourceProvider);
                    gyc gycVar = fycVar.pricing;
                    i3 = gycVar.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, rf6.a0(null, null, 2131744401, Long.valueOf(gycVar.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, rf6.a0(null, null, 2131744401, Long.valueOf(gycVar.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    n.addView(textView2, g2i.t(-1, -2, 17, 20, 0, 20, 4));
                    mqe mqeVar = new mqe(parentActivity, resourceProvider);
                    aa6 aa6Var = new aa6(parentActivity, resourceProvider);
                    aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                    aa6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = ave.Rc;
                    bwe.X(aa6Var, i9, resourceProvider);
                    bwe.G(aa6Var, i9, resourceProvider);
                    aa6Var.setTextSize(1, 14.0f);
                    aa6Var.setSingleLine(true);
                    aa6Var.setDisablePaddingsOffsetY(true);
                    ae0 ae0Var = new ae0(24.0f, i7, aa6Var);
                    if (i2 < 0) {
                        s8d b22 = gg7.w1(i7).b2(Long.valueOf(n2));
                        z3 = b22 == null || iif.z(b22);
                        str4 = iif.r(b22);
                        ae0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        iqb O03 = gg7.w1(i7).O0(Long.valueOf(-n2));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        ae0Var.b(O03);
                    }
                    String str5 = str4;
                    final iqb iqbVar4 = iqbVar2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new p1b(sy0VarArr2, n2), 3, spannableStringBuilder.length(), 33);
                    aa6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        mqeVar.m(aa6Var, rf6.M0(i2 < 0 ? 2131744413 : z ? 2131744423 : 2131744428, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(fycVar.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        mqeVar.g(rf6.M0(z ? 2131744421 : 2131744426, null), fycVar.title, null, null);
                    }
                    mqeVar.g(rf6.M0(2131744394, str3), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date((fycVar.until_date - fycVar.pricing.period) * 1000)), rf6.D0().o0().format(new Date((fycVar.until_date - fycVar.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!fycVar.canceled || fycVar.bot_canceled) {
                        j = n2;
                        i4 = 2131744387;
                    } else {
                        j = n2;
                        i4 = currentTime > ((long) fycVar.until_date) ? 2131744388 : 2131744386;
                    }
                    mqeVar.g(rf6.M0(i4, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(fycVar.until_date * 1000)), rf6.D0().o0().format(new Date(fycVar.until_date * 1000))), null, null);
                    n.addView(mqeVar, g2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    aa6 aa6Var2 = new aa6(activity2, resourceProvider);
                    int i10 = ave.t6;
                    bwe.X(aa6Var2, i10, resourceProvider);
                    bwe.G(aa6Var2, i9, resourceProvider);
                    aa6Var2.setTextSize(1, 14.0f);
                    aa6Var2.setText(pm.S2(rf6.M0(2131744344, null), -1, 0, new p9(activity2, (byte) 5), null));
                    aa6Var2.setGravity(17);
                    n.addView(aa6Var2, g2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < fycVar.until_date) {
                        uv0Var = uv0Var2;
                        sy0VarArr = sy0VarArr2;
                        i5 = i7;
                        aa6 aa6Var3 = new aa6(activity2, resourceProvider);
                        bwe.X(aa6Var3, i10, resourceProvider);
                        bwe.G(aa6Var3, i9, resourceProvider);
                        aa6Var3.setTextSize(1, 14.0f);
                        aa6Var3.setText(rf6.a0(null, null, 2131744403, rf6.u(fycVar.until_date, false)));
                        aa6Var3.setSingleLine(false);
                        aa6Var3.setMaxLines(4);
                        aa6Var3.setGravity(17);
                        n.addView(aa6Var3, g2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (fycVar.chat_invite_hash != null || fycVar.invoice_slug != null) {
                            k61 k61Var = new k61(resourceProvider, activity2, true);
                            k61Var.setRoundRadius(24);
                            r5 = 0;
                            k61Var.i(rf6.M0(2131744429, null), false, true);
                            n.addView(k61Var, g2i.o(-1, 48));
                            k61Var.setOnClickListener(new x63(k61Var, fycVar, i5, sy0VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = n;
                            sy0VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: f1b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ws7.f(i5).n(uv0Var, ws7.G3);
                                }
                            });
                            sy0VarArr[r5].D();
                            T = LaunchActivity.T();
                            if (!pm.S1() && !pm.w1(T)) {
                                sy0VarArr[r5].U(T);
                            }
                            sy0VarArr[r5].show();
                        }
                    } else if (fycVar.can_refulfill) {
                        aa6 aa6Var4 = new aa6(activity2, resourceProvider);
                        bwe.X(aa6Var4, i10, resourceProvider);
                        bwe.G(aa6Var4, i9, resourceProvider);
                        aa6Var4.setTextSize(1, 14.0f);
                        aa6Var4.setText(rf6.a0(null, null, z2 ? 2131744424 : 2131744399, rf6.u(fycVar.until_date, false)));
                        aa6Var4.setSingleLine(false);
                        aa6Var4.setMaxLines(4);
                        aa6Var4.setGravity(17);
                        n.addView(aa6Var4, g2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        k61 k61Var2 = new k61(resourceProvider, activity2, true);
                        k61Var2.i(rf6.M0(z2 ? 2131744425 : 2131744400, null), false, true);
                        n.addView(k61Var2, g2i.o(-1, 48));
                        uv0Var = uv0Var2;
                        sy0VarArr = sy0VarArr2;
                        d1b d1bVar = new d1b(k61Var2, i7, fycVar, sy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        k61Var2.setOnClickListener(d1bVar);
                    } else {
                        uv0Var = uv0Var2;
                        sy0VarArr = sy0VarArr2;
                        i5 = i7;
                        if (fycVar.bot_canceled) {
                            aa6 aa6Var5 = new aa6(activity2, resourceProvider);
                            bwe.X(aa6Var5, ave.fk, resourceProvider);
                            bwe.G(aa6Var5, i9, resourceProvider);
                            aa6Var5.setTextSize(1, 14.0f);
                            aa6Var5.setText(rf6.M0(z ? 2131744422 : 2131744427, null));
                            aa6Var5.setSingleLine(false);
                            aa6Var5.setMaxLines(4);
                            aa6Var5.setGravity(17);
                            n.addView(aa6Var5, g2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (fycVar.canceled) {
                            aa6 aa6Var6 = new aa6(activity2, resourceProvider);
                            bwe.X(aa6Var6, ave.fk, resourceProvider);
                            bwe.G(aa6Var6, i9, resourceProvider);
                            aa6Var6.setTextSize(1, 14.0f);
                            aa6Var6.setText(rf6.M0(2131744416, null));
                            aa6Var6.setSingleLine(false);
                            aa6Var6.setMaxLines(4);
                            aa6Var6.setGravity(17);
                            n.addView(aa6Var6, g2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (fycVar.chat_invite_hash != null || fycVar.invoice_slug != null) {
                                k61 k61Var3 = new k61(resourceProvider, activity2, true);
                                k61Var3.i(rf6.M0(2131744398, null), false, true);
                                n.addView(k61Var3, g2i.o(-1, 48));
                                k61Var3.setOnClickListener(new bg(k61Var3, fycVar, i5, sy0VarArr, iqbVar4, str2));
                            }
                        } else {
                            aa6 aa6Var7 = new aa6(activity2, resourceProvider);
                            bwe.X(aa6Var7, i10, resourceProvider);
                            bwe.G(aa6Var7, i9, resourceProvider);
                            aa6Var7.setTextSize(1, 14.0f);
                            aa6Var7.setText(rf6.a0(null, null, 2131744419, rf6.u(fycVar.until_date, false)));
                            aa6Var7.setSingleLine(false);
                            aa6Var7.setMaxLines(4);
                            aa6Var7.setGravity(17);
                            n.addView(aa6Var7, g2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final k61 k61Var4 = new k61(resourceProvider, activity2, false);
                            k61Var4.i(rf6.M0(2131744420, null), false, true);
                            k61Var4.setTextColorKey(ave.fk);
                            n.addView(k61Var4, g2i.o(-1, 48));
                            k61Var4.setOnClickListener(new View.OnClickListener() { // from class: e1b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final k61 k61Var5 = k61Var4;
                                    if (k61Var5.U) {
                                        return;
                                    }
                                    k61Var5.setLoading(true);
                                    sge sgeVar = new sge();
                                    sgeVar.canceled = Boolean.TRUE;
                                    sgeVar.peer = new q4c();
                                    final fyc fycVar2 = fycVar;
                                    sgeVar.subscription_id = fycVar2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = iqbVar4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final sy0[] sy0VarArr3 = sy0VarArr;
                                    connectionsManager.sendRequest(sgeVar, new RequestDelegate() { // from class: j1b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, jxb jxbVar) {
                                            pm.h3(new vp7(i11, k61Var5, fycVar2, tLObject, z4, z5, sy0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = n;
                    sy0VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: f1b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ws7.f(i5).n(uv0Var, ws7.G3);
                        }
                    });
                    sy0VarArr[r5].D();
                    T = LaunchActivity.T();
                    if (!pm.S1()) {
                        sy0VarArr[r5].U(T);
                    }
                    sy0VarArr[r5].show();
                }
                s8d b23 = gg7.w1(i7).b2(Long.valueOf(n2));
                nd0Var.p(b23);
                wf0Var.g(b23, nd0Var);
            }
            iqbVar2 = iqbVar3;
            str2 = str;
            frameLayout.addView(wf0Var, g2i.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            bwe.x(frameLayout, drawable3, ave.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (fycVar.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            of4.x(textView3, ave.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(fycVar.title)) {
            }
            n.addView(textView3, g2i.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            bwe.X(textView22, ave.v6, resourceProvider);
            gyc gycVar2 = fycVar.pricing;
            i3 = gycVar2.period;
            if (i3 != 2592000) {
            }
            n.addView(textView22, g2i.t(-1, -2, 17, 20, 0, 20, 4));
            mqe mqeVar2 = new mqe(parentActivity, resourceProvider);
            aa6 aa6Var8 = new aa6(parentActivity, resourceProvider);
            aa6Var8.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
            aa6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = ave.Rc;
            bwe.X(aa6Var8, i92, resourceProvider);
            bwe.G(aa6Var8, i92, resourceProvider);
            aa6Var8.setTextSize(1, 14.0f);
            aa6Var8.setSingleLine(true);
            aa6Var8.setDisablePaddingsOffsetY(true);
            ae0 ae0Var2 = new ae0(24.0f, i7, aa6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject iqbVar42 = iqbVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(ae0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new p1b(sy0VarArr2, n2), 3, spannableStringBuilder2.length(), 33);
            aa6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            mqeVar2.g(rf6.M0(2131744394, str3), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date((fycVar.until_date - fycVar.pricing.period) * 1000)), rf6.D0().o0().format(new Date((fycVar.until_date - fycVar.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (fycVar.canceled) {
            }
            j = n2;
            i4 = 2131744387;
            mqeVar2.g(rf6.M0(i4, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(fycVar.until_date * 1000)), rf6.D0().o0().format(new Date(fycVar.until_date * 1000))), null, null);
            n.addView(mqeVar2, g2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            aa6 aa6Var22 = new aa6(activity22, resourceProvider);
            int i102 = ave.t6;
            bwe.X(aa6Var22, i102, resourceProvider);
            bwe.G(aa6Var22, i92, resourceProvider);
            aa6Var22.setTextSize(1, 14.0f);
            aa6Var22.setText(pm.S2(rf6.M0(2131744344, null), -1, 0, new p9(activity22, (byte) 5), null));
            aa6Var22.setGravity(17);
            n.addView(aa6Var22, g2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < fycVar.until_date) {
            }
            r5 = 0;
            j2.Q = n;
            sy0VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: f1b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ws7.f(i5).n(uv0Var, ws7.G3);
                }
            });
            sy0VarArr[r5].D();
            T = LaunchActivity.T();
            if (!pm.S1()) {
            }
            sy0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (gg7.w1(this.currentAccount).B2()) {
            rzg.b(this.currentAccount);
        } else {
            new d2b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new d2b(context, this.resourceProvider).show();
    }

    public final void X0() {
        l0b.v(this.currentAccount, false).r();
        i15.c1(true, gl0.a(this.currentAccount).b());
    }

    public final void Y0(aff affVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                j41.b0(this).I(R.raw.stars_topup, rf6.M0(2131744577, null), pm.X2(rf6.G((int) affVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                l0b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                j41.b0(this).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, str)).j();
            }
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        eyc eycVar;
        final byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        ona onaVar = new ona(context);
        this.Y = onaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        onaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            fo5 fo5Var = this.parentLayout;
            this.f0 = (fo5Var == null || !((ActionBarLayout) fo5Var).W0) ? pm.m : 0;
            this.g0 = pm.n;
        }
        this.Y.setGeometry(new g88(this, (byte) 29));
        this.Y.A(-c50.z(48.0f, this.f0, -pm.M(8.0f)), -c50.z(48.0f, this.g0, -pm.M(8.0f)));
        ona onaVar2 = this.Y;
        onaVar2.getClass();
        this.Z = new ti8((byte) 12, context, onaVar2);
        this.X = new m2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        byte b2 = 13;
        this.k0 = new ti8(b2, context, this);
        super.createView(context);
        d65 d65Var = this.s;
        getBaseSimpleGlass().j(d65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new wh0(this, new l1b(d65Var, b), (byte) 9);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        ona onaVar3 = this.Y;
        onaVar3.addView(this.a0, onaVar3.indexOfChild(view), g2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        p0b p0bVar = new p0b(this, b);
        t43 t43Var = t43.h;
        zn0 zn0Var = new zn0(0, p0bVar, t43Var, 380L, false);
        this.b0 = zn0Var;
        this.c0 = new zn0(1, new p0b(this, c3 == true ? 1 : 0), t43Var, 380L, false);
        this.d0 = new zn0(2, new p0b(this, (byte) 2), t43Var, 380L, false);
        zn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new pma(this, (byte) 5));
        z1();
        cn0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(u3h.m(this.resourceProvider));
        c4.r(pm.M(9.66f));
        c4.s(pm.M(18.0f));
        view.setBackground(c4);
        fo5 fo5Var2 = this.parentLayout;
        if (fo5Var2 != null && ((ActionBarLayout) fo5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        vv4 vv4Var = new vv4(context, 1, 2);
        this.W = vv4Var;
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, g2i.d(ws7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(rf6.M0(2131743628, null), pm.I2(pm.S2(rf6.M0(2131743625, null), -1, 0, new ch1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnItemClickListener(new t39(this, b2));
        zl4 zl4Var = new zl4(getParentActivity());
        this.l0 = zl4Var;
        this.s.addView(zl4Var, g2i.c(-1.0f, -1));
        l0b v = l0b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(24.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        bwe.U(this.o0, ave.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        ar5 ar5Var = new ar5(42.0f, this.currentAccount, this.o0);
        a79 a79Var = new a79(R.raw.star_reaction, pm.M(42.0f), pm.M(42.0f));
        ImageReceiver imageReceiver = ar5Var.b;
        imageReceiver.e0(a79Var);
        imageReceiver.L(2);
        ar5Var.f = false;
        ar5Var.h = -pm.M(3.0f);
        this.n0.setSpan(ar5Var, 0, 1, 33);
        this.m0.addView(this.o0, g2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(rf6.M0(2131742099, null));
        bwe.X(this.p0, ave.t6, this.resourceProvider);
        this.m0.addView(this.p0, g2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        kna knaVar = new kna((byte) 3, getParentActivity(), this);
        this.r0 = knaVar;
        frameLayout2.addView(knaVar);
        k61 k61Var = new k61(this.resourceProvider, getParentActivity(), true);
        this.s0 = k61Var;
        k61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: w0b
            public final /* synthetic */ n2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                n2b n2bVar = this.b;
                switch (b3) {
                    case 0:
                        n2bVar.V0(context2);
                        break;
                    default:
                        n2bVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, g2i.e(-1, 48, ws7.D1));
        nve nveVar = new nve((byte) 20, getParentActivity(), this);
        this.t0 = nveVar;
        frameLayout2.addView(nveVar);
        k61 k61Var2 = new k61(this.resourceProvider, getParentActivity(), true);
        this.u0 = k61Var2;
        k61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new fn2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131744383, null));
        this.u0.i(spannableStringBuilder, false, true);
        k61 k61Var3 = this.u0;
        final char c5 = c2 == true ? 1 : 0;
        k61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: w0b
            public final /* synthetic */ n2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                n2b n2bVar = this.b;
                switch (b3) {
                    case 0:
                        n2bVar.V0(context2);
                        break;
                    default:
                        n2bVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        k61 k61Var4 = new k61(this.resourceProvider, getParentActivity(), true);
        this.q0 = k61Var4;
        k61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new fn2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131744440, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: c1b
            public final /* synthetic */ n2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                n2b n2bVar = this.b;
                switch (b3) {
                    case 0:
                        n2bVar.presentFragment(new gu0(0, n2bVar.getUserConfig().e()));
                        break;
                    default:
                        n2bVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, g2i.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        k61 k61Var5 = new k61(this.resourceProvider, getParentActivity(), false);
        this.v0 = k61Var5;
        k61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new fn2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) rf6.M0(2131743626, null));
        this.v0.i(spannableStringBuilder3, false, true);
        k61 k61Var6 = this.v0;
        final char c6 = c == true ? 1 : 0;
        k61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: c1b
            public final /* synthetic */ n2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                n2b n2bVar = this.b;
                switch (b3) {
                    case 0:
                        n2bVar.presentFragment(new gu0(0, n2bVar.getUserConfig().e()));
                        break;
                    default:
                        n2bVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, g2i.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        qu0.g(this.currentAccount).r(getUserConfig().e());
        rrd h = qu0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (eycVar = h.status) != null && zbi.c(eycVar.overall_revenue), false);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.B3;
        int i4 = ws7.G3;
        int i5 = ws7.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            B0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
            return;
        }
        if (i == i5) {
            l0b v = l0b.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                B0();
                zb zbVar2 = this.y0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
                return;
            }
            return;
        }
        if (i == i4) {
            zb zbVar3 = this.y0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == ws7.E3) {
            x1();
        } else if (i == ws7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ona onaVar = this.Y;
        return onaVar == null || motionEvent == null || onaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // e65
    public final void o0() {
        ona onaVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (onaVar = this.Y) != null && this.e0 != -1) {
            onaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.B3);
        ws7.f(this.currentAccount).b(this, ws7.E3);
        ws7.f(this.currentAccount).b(this, ws7.F3);
        ws7.f(this.currentAccount).b(this, ws7.G3);
        ws7.f(this.currentAccount).b(this, ws7.I3);
        l0b.v(this.currentAccount, false).Q(true);
        l0b.v(this.currentAccount, false).P();
        l0b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        rb9 rb9Var = this.c;
        if (rb9Var != null) {
            rb9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.B3);
        ws7.f(this.currentAccount).n(this, ws7.E3);
        ws7.f(this.currentAccount).n(this, ws7.F3);
        ws7.f(this.currentAccount).n(this, ws7.G3);
        ws7.f(this.currentAccount).n(this, ws7.I3);
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vv4 vv4Var = this.W;
        if (vv4Var != null) {
            vv4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vv4 vv4Var = this.W;
        if (vv4Var != null) {
            vv4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // e65
    public final void p0() {
        this.s.addView(this.Y, g2i.c(-1.0f, -1));
        this.Y.v(this.c, new p0b(this, (byte) 3));
        ona onaVar = this.Y;
        m2b m2bVar = this.X;
        onaVar.y(m2bVar, m2bVar.b, new qba((byte) 21));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // e65
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new un8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // e65
    public final l86 s0(Context context) {
        ona onaVar = this.Y;
        onaVar.getClass();
        return new wf2((Object) onaVar, (byte) 5);
    }

    @Override // e65
    public final gya t0() {
        return new t1b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // e65
    public final View v0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = qp8.p("Stars event=", str, " row=");
            p.append(this.e0);
            p.append(" hasTransactions=");
            p.append(this.w0);
            p.append(" savedPosition=");
            p.append(this.T);
            p.append(" savedOffset=");
            p.append(this.U);
            p.append(" savedPinned=");
            p.append(this.i0);
            p.append(" boundaryAttached=");
            ti8 ti8Var = this.Z;
            p.append((ti8Var == null || ti8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            ti8 ti8Var2 = this.Z;
            p.append(ti8Var2 == null ? 0 : ti8Var2.getTop());
            p.append(" boundaryHeight=");
            ti8 ti8Var3 = this.Z;
            p.append(ti8Var3 != null ? ti8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            ona onaVar = this.Y;
            if (onaVar.a) {
                onaVar.b = Math.max(onaVar.b, 30);
                onaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // e65
    public final float x0() {
        rb9 rb9Var = this.c;
        if (rb9Var == null) {
            return 0.0f;
        }
        return rb9Var.getY();
    }

    public final void x1() {
        eyc eycVar;
        boolean z = false;
        l0b v = l0b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(rf6.M0(v.m().amount > 0 ? 2131744568 : 2131744569, null), true, true);
        rrd h = qu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (eycVar = h.status) != null && zbi.c(eycVar.overall_revenue)) {
            z = true;
        }
        y1(z, true);
    }

    @Override // e65
    public final View y0() {
        return this.Y;
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        kna knaVar = this.r0;
        if (z2) {
            knaVar.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: i1b
                public final /* synthetic */ n2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    n2b n2bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                n2bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                n2bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: i1b
                public final /* synthetic */ n2b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    n2b n2bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                n2bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                n2bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        knaVar.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // e65
    public final void z0(boolean z) {
        zn0 zn0Var = this.d0;
        if (zn0Var == null || zn0Var.f == z) {
            return;
        }
        zn0Var.a(z, true);
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = pm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
