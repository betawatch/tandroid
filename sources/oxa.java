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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oxa extends i45 implements fq7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public bu4 W;
    public nxa X;
    public ria Y;
    public zf8 Z;
    public View a0;
    public wn0 b0;
    public wn0 c0;
    public wn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public zf8 k0;
    public gk4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public TextView p0;
    public e61 q0;
    public nia r0;
    public e61 s0;
    public rve t0;
    public e61 u0;
    public e61 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final kqa j0 = new kqa((Object) this, (byte) 7);

    public oxa() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        ykf c;
        if (z && (charSequence instanceof Spanned)) {
            for (jm2 jm2Var : (jm2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), jm2.class)) {
                Drawable drawable = jm2Var.c;
                if (drawable != null && !(drawable instanceof ykf) && (c = ykf.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(jm2Var.c.getBounds());
                    jm2Var.c = c;
                    jm2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(rqe rqeVar, int i, cwc cwcVar, ave aveVar) {
        TextView textView = (TextView) ((oqe) rqeVar.g(md6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        hc6 hc6Var = new hc6(textView, pm.M(90.0f), 0, aveVar);
        hc6Var.a(eve.q1(0.21f, textView.getPaint().getColor()), eve.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(hc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (cwcVar.sold_out) {
            boolean z = cwcVar instanceof kxc;
            int i2 = cwcVar.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? md6.H(',', "Gift2QuantityIssuedNone", cwcVar.availability_total) : md6.H(',', "Gift2QuantityIssued1", cwcVar.availability_issued).concat(md6.H(',', "Gift2QuantityIssued2", cwcVar.availability_total)));
                return;
            } else {
                int i3 = cwcVar.availability_total;
                textView.setText(i2 <= 0 ? md6.H(',', "Gift2Availability2ValueNone", i3) : md6.K("Gift2Availability4Value", i2, ',', md6.E(i3, ',')));
                return;
            }
        }
        final nva v = nva.v(i, false);
        final long j = cwcVar.id;
        final tg9 tg9Var = new tg9(textView, (byte) 15);
        final boolean[] zArr = {false};
        final fq7[] fq7VarArr = new fq7[1];
        fq7VarArr[0] = new fq7() { // from class: wua
            @Override // fq7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                nva nvaVar;
                cwc G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = jq7.L3) || (G = (nvaVar = nva.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                jq7.f(nvaVar.a).n(fq7VarArr[0], i6);
                tg9Var.a(G);
            }
        };
        int i4 = v.a;
        jq7 f = jq7.f(i4);
        fq7 fq7Var = fq7VarArr[0];
        int i5 = jq7.L3;
        f.a(fq7Var, i5);
        cwc G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            jq7.f(i4).n(fq7VarArr[0], i5);
            tg9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new swa(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(ayc aycVar) {
        return P0(aycVar, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(ayc aycVar, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aycVar instanceof cyc) {
            long j = aycVar.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (xci.a(aycVar) ? "-" : "").concat(md6.E(Math.abs(aycVar.amount / 1000000000), c)));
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
            long j2 = aycVar.amount;
            int i2 = aycVar.nanos;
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(md6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(md6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = aycVar.nanos;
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

    public static SpannableStringBuilder Q0(ayc aycVar, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aycVar instanceof cyc) {
            String format = A0.format(aycVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = aycVar.amount;
            int i2 = aycVar.nanos;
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
            if (Math.abs(j2) > 1000 || aycVar.nanos == 0) {
                if (aycVar.amount <= 1000) {
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(md6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + pm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(md6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = aycVar.nanos;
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

    public static SpannableStringBuilder R0(ayc aycVar) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aycVar instanceof cyc) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
            }
            String format = decimalFormat.format(aycVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = aycVar.amount;
        int i2 = aycVar.nanos;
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
            spannableStringBuilder.append((CharSequence) md6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(md6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = A0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            A0 = decimalFormat2;
        }
        int i3 = aycVar.nanos;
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131744501, null));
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
        return (j < 0 ? "-" : "").concat(md6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, nyc nycVar) {
        int i2;
        if (nycVar.stargift_drop_original_details) {
            return md6.M0(2131744345, null);
        }
        if (nycVar.posts_search) {
            return md6.M0(2131744349, null);
        }
        if (nycVar.premium_gift) {
            return md6.M0(2131744348, null);
        }
        if (nycVar.phonegroup_message) {
            return md6.M0(nycVar.reaction ? 2131744358 : 2131744359, null);
        }
        if (nycVar.paid_message) {
            return md6.H(',', "StarsTransactionMessageFee", nycVar.paid_messages);
        }
        if (nycVar.floodskip) {
            return md6.M0(2131744373, null);
        }
        if (!nycVar.extended_media.isEmpty()) {
            return md6.M0(2131744621, null);
        }
        ayc aycVar = nycVar.amount;
        int i3 = nycVar.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return md6.a0(null, null, 2131744578, fc.R0(nycVar.starref_commission_permille));
        }
        if (nycVar.stargift != null) {
            if (nycVar.stargift_prepaid_upgrade) {
                return md6.M0(2131749796, null);
            }
            boolean z2 = nycVar.refund;
            boolean z3 = nycVar.stargift_auction_bid;
            if (z2) {
                return md6.M0(z3 ? 2131749795 : aycVar.amount > 0 ? nycVar.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return md6.M0(z3 ? 2131749798 : aycVar.amount > 0 ? 2131749797 : nycVar.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (nycVar.subscription) {
            int i4 = nycVar.subscription_period;
            if (i4 == 2592000) {
                return md6.M0(2131744580, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return md6.M0(2131744510, null);
        }
        if (nycVar.gift) {
            if (nycVar.sent_by != null) {
                return md6.M0(hif.D(rd7.w1(i).b2(Long.valueOf(pth.n(nycVar.sent_by)))) ? 2131744518 : 2131744519, null);
            }
            return md6.M0(2131744519, null);
        }
        String str = nycVar.title;
        if (str != null) {
            return str;
        }
        long n = pth.n(nycVar.peer.peer);
        if (n != 0) {
            int i5 = yhf.w0;
            if (n >= 0) {
                return hif.r(rd7.w1(i5).b2(Long.valueOf(n)));
            }
            jlb O0 = rd7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        oyc oycVar = nycVar.peer;
        if (!(oycVar instanceof tyc)) {
            return oycVar instanceof vyc ? md6.M0(2131744375, null) : oycVar instanceof ryc ? md6.M0(2131744376, null) : md6.M0(2131744332, null);
        }
        if (!z) {
            boolean z4 = nycVar.refund;
            ayc aycVar2 = nycVar.amount;
            if (!z4 ? !xci.a(aycVar2) : !xci.c(aycVar2)) {
                i2 = 2131744365;
                return md6.M0(i2, null);
            }
        }
        i2 = 2131744330;
        return md6.M0(i2, null);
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
        jm2 jm2Var = new jm2(R.drawable.diamond, 0);
        jm2Var.d = false;
        jm2Var.r = 0.0f;
        jm2Var.s = f2;
        jm2Var.K = f3;
        jm2Var.L = f;
        jm2Var.M = f;
        spannableString.setSpan(jm2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "💎", "💎️");
        pm.N2(spannableStringBuilder, "💎", "💎 ");
        pm.N2(spannableStringBuilder, spannableString, "💎");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(ayc aycVar, CharSequence charSequence) {
        return f1(aycVar instanceof cyc, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence) {
        return d1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, float f, jm2[] jm2VarArr) {
        return g1(false, charSequence, f, jm2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder e1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, jm2[] jm2VarArr) {
        return g1(z, charSequence, f, jm2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, jm2[] jm2VarArr, float f2, float f3, float f4) {
        jm2 jm2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (jm2VarArr == null || (jm2Var = jm2VarArr[0]) == null) {
            jm2Var = new jm2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (jm2VarArr != null) {
                jm2VarArr[0] = jm2Var;
            }
        }
        jm2Var.r = f2;
        jm2Var.s = f3;
        jm2Var.K = f4;
        if (z) {
            jm2Var.d = false;
            float f5 = f * 0.2f;
            jm2Var.L = f5;
            jm2Var.M = f5;
        } else {
            jm2Var.L = f;
            jm2Var.M = f;
        }
        spannableString.setSpan(jm2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, jm2[] jm2VarArr) {
        jm2 jm2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (jm2VarArr == null || (jm2Var = jm2VarArr[0]) == null) {
            jm2Var = new jm2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            jm2Var.L = f;
            jm2Var.M = f;
        }
        if (z) {
            jm2Var.d = false;
        }
        if (jm2VarArr != null) {
            jm2VarArr[0] = jm2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(jm2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(ayc aycVar, String str, jm2[] jm2VarArr) {
        return j1(aycVar instanceof cyc, str, 0.8f, jm2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, jm2[] jm2VarArr) {
        int i;
        String str;
        jm2 jm2Var;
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
        if (jm2VarArr != null) {
            jm2Var = jm2VarArr[0];
            if (jm2Var == null) {
                if (jm2VarArr.length > 0) {
                    jm2Var = new jm2(i, 0);
                    jm2VarArr[0] = jm2Var;
                }
            }
            jm2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            jm2Var.L = f;
            jm2Var.M = f;
            spannableString.setSpan(jm2Var, 0, spannableString.length() - 1, 33);
            pm.N2(spannableStringBuilder, "⭐", "⭐️");
            pm.N2(spannableStringBuilder, "⭐", "⭐ ");
            pm.N2(spannableStringBuilder, spannableString, "⭐");
            pm.N2(spannableStringBuilder, "XTR", "XTR ");
            pm.N2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        jm2Var = new jm2(i, 0);
        jm2Var.d = false;
        if (z) {
        }
        jm2Var.L = f;
        jm2Var.M = f;
        spannableString.setSpan(jm2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static jwa k1(vf0 vf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final qk3 qk3Var = new qk3(z, i, str, imageReceiver, new boolean[1]);
        qk3Var.run();
        final byte b2 = 0;
        return new jwa(jq7.f(i).h(vf0Var, z ? jq7.a3 : jq7.Z2, new xjf() { // from class: iwa
            @Override // xjf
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
        }), jq7.f(i).h(vf0Var, jq7.A0, new xjf() { // from class: iwa
            @Override // xjf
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

    public static void l1(vf0 vf0Var, ImageReceiver imageReceiver, long j) {
        k1(vf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, dsb dsbVar, int i) {
        if (dsbVar == null) {
            imageReceiver.f();
            return;
        }
        qnc y = sc4.y(dsbVar.thumbs, i, false, null, false);
        imageReceiver.X(vo5.b(dsbVar), vd4.p(i, i, "_"), vo5.c(y, dsbVar), vd4.p(i, i, "_"), iuh.f(dsbVar.thumbs, eve.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, cwc cwcVar, int i) {
        m1(imageReceiver, cwcVar == null ? null : vci.b(cwcVar), i);
    }

    public static jwa o1(vf0 vf0Var, ImageReceiver imageReceiver, int i) {
        return k1(vf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(vf0 vf0Var, ImageReceiver imageReceiver, long j) {
        k1(vf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, yfb yfbVar, ave aveVar) {
        int i2;
        ny0[] ny0VarArr;
        rqe rqeVar;
        if (context == null) {
            return;
        }
        ny0 g = s98.g(1, aveVar, context, false);
        ny0[] ny0VarArr2 = new ny0[1];
        LinearLayout j2 = s98.j(context, 1);
        j2.setPadding(0, pm.M(20.0f), 0, pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, f2i.t(-1, jq7.f2, 7, 0, 0, 0, 10));
        uwa uwaVar = new uwa(context, 70, 0);
        frameLayout.addView(uwaVar, f2i.c(-1.0f, -1));
        bu4 bu4Var = new bu4(context, 1, 2);
        rt4 rt4Var = bu4Var.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        bu4Var.setStarParticlesView(uwaVar);
        frameLayout.addView(bu4Var, f2i.d(jq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        bu4Var.setPaused(false);
        TextView textView = new TextView(context);
        vd4.x(textView, eve.d5, aveVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(md6.H(' ', "BoostStars", (int) yfbVar.stars));
        TextView i3 = dja.i(j2, textView, f2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        i3.setBackground(eve.Z(pm.M(20.0f), -6915073));
        i3.setTextColor(-1);
        i3.setTextSize(1, 11.33f);
        i3.setPadding(pm.M(4.0f), 0, pm.M(8.33f), 0);
        i3.setGravity(17);
        i3.setTypeface(pm.o());
        int i4 = yfbVar.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(md6.H(' ', "BoostingBoostsCount", i4)));
        jm2 jm2Var = new jm2(R.drawable.mini_boost_badge, 2);
        float M = pm.M(0.66f);
        jm2Var.r = 0.0f;
        jm2Var.s = M;
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
        i3.setText(spannableStringBuilder);
        j2.addView(i3, f2i.t(-2, 20, 17, 20, 4, 20, 4));
        rqe rqeVar2 = new rqe(context, aveVar);
        rqeVar2.o(md6.M0(2131753582, null), i, j, new vva(ny0VarArr2, j, (byte) 6));
        rqeVar2.g(md6.M0(2131753581, null), md6.G((int) yfbVar.stars, "BoostStars", new Object[0]), null, null);
        if (yfbVar.giveaway_msg_id != 0) {
            i2 = 0;
            ny0VarArr = ny0VarArr2;
            rqeVar = rqeVar2;
            rqeVar.j(md6.M0(2131753570, null), md6.M0(2131753569, null), new ft9((Object) ny0VarArr, j, (Object) yfbVar, (byte) 4));
        } else {
            i2 = 0;
            ny0VarArr = ny0VarArr2;
            rqeVar = rqeVar2;
        }
        String M0 = md6.M0(2131753617, null);
        String format = md6.D0().r0().format(new Date(yfbVar.date * 1000));
        String format2 = md6.D0().o0().format(new Date(yfbVar.date * 1000));
        Object[] objArr = new Object[2];
        objArr[i2] = format;
        objArr[1] = format2;
        rqeVar.g(M0, md6.a0(null, null, 2131742030, objArr), null, null);
        String M02 = md6.M0(2131753562, null);
        String format3 = md6.D0().r0().format(new Date(yfbVar.expires * 1000));
        String format4 = md6.D0().o0().format(new Date(yfbVar.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[i2] = format3;
        objArr2[1] = format4;
        rqeVar.g(M02, md6.a0(null, null, 2131742030, objArr2), null, null);
        j2.addView(rqeVar, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        x76 x76Var = new x76(context, aveVar);
        fwe.X(x76Var, eve.t6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setText(pm.S2(md6.M0(2131744335, null), -1, i2, new wg1(context, (byte) 18), null));
        x76Var.setGravity(17);
        j2.addView(x76Var, f2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.i(md6.M0(2131747363, null), false, true);
        e61Var.setOnClickListener(new i5(ny0VarArr, (byte) 6));
        j2.addView(e61Var, f2i.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.Q = j2;
        ny0VarArr[0] = g;
        g.U0 = false;
        g.D();
        e T = LaunchActivity.T();
        if (!pm.S1() && !pm.w1(T)) {
            ny0VarArr[0].U(T);
        }
        bu4Var.setPaused(false);
        ny0VarArr[0].show();
        ny0VarArr[0].m(new kqa((Object) bu4Var, (byte) 8));
    }

    public static q3a r1(Context context, int i, kxc kxcVar, qjf qjfVar, ave aveVar) {
        xk xkVar = xk.a;
        q3a q3aVar = new q3a(context, aveVar, i, kxcVar == null ? wk.h(rd7.w1(i).r4.o.f(), xkVar) : kxcVar.resale_ton_only ? vci.c(kxcVar, xk.b) : vci.c(kxcVar, xkVar), new qe9(qjfVar, r8, (byte) 20));
        q3a[] q3aVarArr = {q3aVar};
        q3aVar.show();
        return q3aVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final qjf qjfVar, ave aveVar) {
        ny0[] ny0VarArr;
        ny0 g = s98.g(1, aveVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        e61 e61Var = null;
        textView.setText(md6.M0(2131747264, null));
        textView.setTextSize(1, 20.0f);
        int i = eve.A6;
        fwe.X(textView, i, aveVar);
        linearLayout.addView(textView, f2i.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        wx7 wx7Var = new wx7(context, aveVar);
        wx7Var.setForceForceUseCenter(true);
        wx7Var.setText(md6.M0(2131747265, null));
        wx7Var.setLeftPadding(pm.M(36.0f));
        fwe.X(editTextBoldCursor, i, aveVar);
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
        fwe.C(editTextBoldCursor, eve.fg, aveVar);
        fwe.l(editTextBoldCursor, 36, eve.gg, aveVar);
        editTextBoldCursor.setGravity(md6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new uu0(wx7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, f2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, f2i.p(-1, -2, 1.0f, jq7.D1));
        wx7Var.e(editTextBoldCursor);
        wx7Var.addView(linearLayout2, f2i.e(-1, -2, 48));
        linearLayout.addView(wx7Var, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        fwe.X(textView2, eve.u6, null);
        wx7Var.addView(textView2, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        x76 x76Var = new x76(context, null);
        x76Var.setText(pm.I2(pm.S2(md6.M0(2131747267, null), -1, 0, new wg1(context, (byte) 17), null), true));
        x76Var.setTextSize(1, 12.0f);
        fwe.X(x76Var, eve.t6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        linearLayout.addView(x76Var, f2i.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final e61 g2 = dja.g(24, aveVar, context, true);
        g2.i(md6.M0(j > 0 ? 2131747263 : 2131747269, null), false, true);
        linearLayout.addView(g2, f2i.o(-1, 48));
        if (j > 0 && z) {
            e61 g3 = dja.g(24, aveVar, context, false);
            g3.i(md6.M0(2131747268, null), false, false);
            linearLayout.addView(g3, f2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            e61Var = g3;
        }
        g.Q = linearLayout;
        final ny0[] ny0VarArr2 = {g};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new twa(editTextBoldCursor, wx7Var, j, z, g2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: bwa
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                if (i2 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                g2.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                qjfVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new dwa(editTextBoldCursor2, ny0VarArr2, (byte) 1));
                return true;
            }
        });
        cwa cwaVar = new cwa(zArr, qjfVar, editTextBoldCursor, g2, ny0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g2.setOnClickListener(cwaVar);
        if (e61Var != null) {
            e61 e61Var2 = e61Var;
            cwa cwaVar2 = new cwa(zArr, qjfVar, e61Var2, editTextBoldCursor2, ny0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ny0VarArr = ny0VarArr2;
            e61Var2.setOnClickListener(cwaVar2);
        } else {
            ny0VarArr = ny0VarArr2;
        }
        ny0VarArr[0].D();
        ny0VarArr[0].setOnDismissListener(new df4(editTextBoldCursor2, (byte) 3));
        ny0VarArr[0].show();
        e R = LaunchActivity.R();
        pm.i3(new dwa(ny0VarArr, editTextBoldCursor2), R instanceof ku1 ? ((ku1) R).pa() : false ? 200L : 80L);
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
    public static ny0 t1(final Context context, final boolean z, final long j, final int i, final nyc nycVar, final ave aveVar) {
        boolean z2;
        ny0 ny0Var;
        ny0[] ny0VarArr;
        Context context2;
        int i2;
        nyc nycVar2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        ave aveVar2;
        ylc ylcVar;
        long j3;
        vo5 vo5Var;
        vo5 c;
        int i3;
        final ny0[] ny0VarArr2;
        int i4;
        String L0;
        cwc cwcVar;
        ave aveVar3;
        ViewGroup viewGroup;
        ny0[] ny0VarArr3;
        CharSequence charSequence;
        nyc nycVar3;
        Context context3;
        int i5;
        final ny0[] ny0VarArr4;
        rqe rqeVar;
        rqe rqeVar2;
        rqe rqeVar3;
        rqe rqeVar4;
        rqe rqeVar5;
        rqe rqeVar6;
        oyc oycVar;
        boolean z5;
        cwc cwcVar2;
        ?? r3;
        e T;
        jlb O0;
        CharSequence charSequence2;
        int i6;
        int i7;
        vo5 vo5Var2;
        vo5 c2;
        nyc nycVar4;
        rqe rqeVar7;
        ny0[] ny0VarArr5;
        final int i8;
        final ny0[] ny0VarArr6;
        int i9;
        long j4;
        rqe rqeVar8;
        int i10;
        long j5;
        ayc aycVar;
        nyc nycVar5;
        ViewGroup viewGroup2;
        if (nycVar == null || context == null) {
            return null;
        }
        ayc aycVar2 = nycVar.amount;
        boolean z6 = aycVar2 instanceof cyc;
        int i11 = nycVar.flags;
        boolean z7 = (i11 & TLObject.FLAG_13) != 0;
        boolean z8 = ((131072 & i11) == 0 || nycVar.paid_message) ? false : true;
        boolean z9 = (z8 || (i11 & 65536) == 0 || nycVar.paid_message) ? false : true;
        boolean c3 = xci.c(aycVar2);
        boolean a = xci.a(nycVar.amount);
        ny0 ny0Var2 = new ny0(aveVar, context, false, false);
        ny0Var2.D();
        ny0[] ny0VarArr7 = new ny0[1];
        final LinearLayout j6 = s98.j(context, 1);
        j6.setPadding(0, pm.M((z7 || nycVar.gift || (nycVar.stargift_resale && (nycVar.stargift instanceof kxc))) ? 0.0f : 20.0f), 0, pm.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (nycVar.stargift_resale) {
            cwc cwcVar3 = nycVar.stargift;
            if (cwcVar3 instanceof kxc) {
                kxc kxcVar = (kxc) cwcVar3;
                qwc qwcVar = (qwc) nva.i(kxcVar.attributes, qwc.class);
                wwc wwcVar = (wwc) nva.i(kxcVar.attributes, wwc.class);
                cn cnVar = new cn(pm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                ny0VarArr = ny0VarArr7;
                ny0Var = ny0Var2;
                owa owaVar = new owa(context, matrix, radialGradient, paint, cnVar);
                cnVar.l(owaVar);
                cnVar.h(wwcVar.document, false);
                owaVar.setOrientation(1);
                vf0 vf0Var = new vf0(context);
                n1(vf0Var.getImageReceiver(), nycVar.stargift, jq7.p2);
                owaVar.addView(vf0Var, f2i.t(jq7.p2, jq7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(kxcVar.slug)) {
                    bai.a(vf0Var);
                    vf0Var.setOnClickListener(new ag((Object) context, i, (Object) kxcVar, (byte) 18));
                }
                TextView b = wdi.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(kxcVar.title);
                owaVar.addView(b, f2i.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = wdi.b(context, 13.0f, 0, false, null);
                b2.setTextColor(qwcVar.text_color | (-16777216));
                b2.setText(md6.I(kxcVar.num, "Gift2CollectionNumber"));
                owaVar.addView(b2, f2i.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = wdi.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                ayc aycVar3 = nycVar.amount;
                b3.setText(b1(aycVar3, TextUtils.concat(c3 ? "+" : "", O0(aycVar3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (nycVar.refund) {
                    L0(spannableStringBuilder, b3, md6.L0(2131744444));
                } else if (nycVar.failed) {
                    L0(spannableStringBuilder, b3, md6.L0(2131744527));
                } else if (nycVar.pending) {
                    L0(spannableStringBuilder, b3, md6.L0(2131744467));
                }
                b3.setText(spannableStringBuilder);
                owaVar.addView(b3, f2i.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(owaVar, f2i.o(-1, -2));
                aveVar2 = aveVar;
                context2 = context;
                nycVar2 = nycVar;
                linearLayout = j6;
                str = "";
                z3 = z9;
                ny0VarArr2 = ny0VarArr;
                rqe rqeVar9 = new rqe(context2, aveVar2);
                cwcVar = nycVar2.stargift;
                if (cwcVar == null) {
                    if (nycVar2.stargift_upgrade) {
                        if ((nycVar2.flags & 256) == 0 || nycVar2.msg_id <= 0) {
                            nycVar5 = nycVar2;
                            viewGroup2 = linearLayout;
                        } else {
                            a61 a61Var = (a61) ((oqe) rqeVar9.e(md6.L0(2131744637), md6.L0(2131744644)).getChildAt(1)).getChildAt(0);
                            l4c l4cVar = new l4c();
                            l4cVar.msg_id = nycVar2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            nycVar5 = nycVar;
                            nva.t(i).J(l4cVar, new lo2((Object) a61Var, i, (Object) context4, (Object) aveVar2, (byte) 9));
                        }
                        oyc oycVar2 = nycVar5.peer;
                        if (oycVar2 instanceof pyc) {
                            long n = pth.n(((pyc) oycVar2).peer);
                            rqeVar9.o(md6.L0(2131744627), i, n, new vva(ny0VarArr2, n, (byte) 5));
                            aveVar3 = aveVar;
                            rqeVar2 = rqeVar9;
                            i5 = i;
                            ny0VarArr3 = ny0VarArr2;
                            charSequence = " ";
                            nycVar3 = nycVar5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            aveVar3 = aveVar;
                            rqeVar6 = rqeVar9;
                            ny0VarArr3 = ny0VarArr2;
                            charSequence = " ";
                            nycVar3 = nycVar5;
                            viewGroup = viewGroup2;
                        }
                    } else {
                        final Context context5 = context2;
                        nyc nycVar6 = nycVar2;
                        if (cwcVar instanceof kxc) {
                            String str2 = cwcVar.slug;
                            if (TextUtils.isEmpty(str2)) {
                                i9 = 2131750071;
                            } else {
                                String L02 = md6.L0(2131750070);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750071;
                                sb.append(nycVar6.stargift.title);
                                sb.append(" #");
                                sb.append(nycVar6.stargift.num);
                                rqeVar9.j(L02, sb.toString(), new ft8((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = yhf.h(i).e();
                            long n2 = pth.n(((pyc) nycVar6.peer).peer);
                            if (!nycVar6.offer) {
                                if (nycVar6.stargift_resale) {
                                    if (a) {
                                        rqeVar9.e(md6.L0(nycVar6.refund ? 2131744639 : 2131744641), md6.L0(2131744644));
                                    } else {
                                        rqeVar9.e(md6.L0(nycVar6.refund ? 2131744641 : 2131744639), md6.L0(2131744644));
                                        j4 = e;
                                    }
                                } else if (nycVar6.stargift_drop_original_details) {
                                    rqeVar9.e(md6.L0(2131744640), md6.L0(2131744644));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    rqeVar9.e(md6.L0(2131744638), md6.L0(2131744644));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (a) {
                                rqeVar9.e(md6.L0(nycVar6.refund ? 2131744639 : 2131744643), md6.L0(2131744644));
                                j4 = n2;
                                n2 = e;
                            } else {
                                rqeVar9.e(md6.L0(nycVar6.refund ? 2131744642 : 2131744639), md6.L0(2131744644));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                ny0VarArr4 = ny0VarArr2;
                                final byte b4 = 0;
                                aveVar3 = aveVar;
                                rqeVar8 = rqeVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                rqeVar8.o(md6.L0(i9), i, j7, new Runnable() { // from class: awa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        ny0[] ny0VarArr8 = ny0VarArr4;
                                        switch (b5) {
                                            case 0:
                                                ny0VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = s98.i(j9, "user_id");
                                                    if (j9 == j8) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ny0VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = s98.i(j9, "user_id");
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
                                aveVar3 = aveVar;
                                rqeVar8 = rqeVar9;
                                viewGroup = linearLayout;
                                ny0VarArr4 = ny0VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final ny0[] ny0VarArr8 = ny0VarArr4;
                                rqeVar8.o(md6.L0(2131749802), i, j9, new Runnable() { // from class: awa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        ny0[] ny0VarArr82 = ny0VarArr8;
                                        switch (b52) {
                                            case 0:
                                                ny0VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = s98.i(j92, "user_id");
                                                    if (j92 == j82) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                ny0VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = s98.i(j92, "user_id");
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
                            rqe rqeVar10 = rqeVar8;
                            if ((i10 == 0 || nycVar6.stargift_resale) && (aycVar = nycVar6.starref_amount) != null && nycVar6.starref_commission_permille > 0) {
                                ayc aycVar4 = nycVar6.amount;
                                if ((aycVar4 instanceof cyc) && (aycVar instanceof cyc)) {
                                    cyc cycVar = new cyc();
                                    cycVar.amount = nycVar6.amount.amount + nycVar6.starref_amount.amount;
                                    jm2[] jm2VarArr = new jm2[1];
                                    rqeVar10.e(i1(nycVar6.amount, "⭐️ " + ((Object) O0(cycVar)), jm2VarArr), md6.L0(2131744364));
                                    jm2 jm2Var = jm2VarArr[0];
                                    if (jm2Var != null) {
                                        jm2Var.y = eve.u0(eve.xi, aveVar3);
                                    }
                                } else {
                                    rqeVar10.e(j1(nycVar6.amount instanceof cyc, "⭐️ ".concat(md6.E(Math.abs(Math.round(xci.d(nycVar6.starref_amount) + xci.d(aycVar4))), ',')), 0.8f, null), md6.L0(2131744364));
                                }
                            }
                            i5 = i;
                            rqeVar5 = rqeVar10;
                            charSequence = " ";
                            nycVar3 = nycVar6;
                            context3 = context5;
                            ny0VarArr3 = ny0VarArr4;
                            rqeVar2 = rqeVar5;
                        } else {
                            aveVar3 = aveVar;
                            viewGroup = linearLayout;
                            final ny0[] ny0VarArr9 = ny0VarArr2;
                            if (nycVar6.refund) {
                                i5 = i;
                                rqeVar6 = rqeVar9;
                                charSequence = " ";
                                nycVar3 = nycVar6;
                                ny0VarArr3 = ny0VarArr9;
                            } else {
                                long e2 = j == 0 ? yhf.h(i).e() : j;
                                final long n3 = pth.n(nycVar6.peer.peer);
                                w8d b22 = rd7.w1(i).b2(Long.valueOf(n3));
                                if (c3) {
                                    if (n3 != e2) {
                                        String L03 = md6.L0(2131744625);
                                        Runnable uvaVar = new uva(ny0VarArr9, nycVar6, n3, (byte) 4);
                                        String L04 = (b22 == null || hif.z(b22) || hif.b(n3)) ? null : md6.L0(2131750162);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: sva
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                ny0[] ny0VarArr10 = ny0VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        ny0 ny0Var3 = ny0VarArr10[0];
                                                        Objects.requireNonNull(ny0Var3);
                                                        new h05(context5, i8, n3, null, new tg9(ny0Var3, (byte) 16)).show();
                                                        break;
                                                    default:
                                                        ny0 ny0Var4 = ny0VarArr10[0];
                                                        Objects.requireNonNull(ny0Var4);
                                                        new h05(context5, i8, n3, null, new tg9(ny0Var4, (byte) 16)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        rqeVar7 = rqeVar9;
                                        ny0VarArr6 = ny0VarArr9;
                                        rqeVar7.n(L03, i8, n3, uvaVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        rqeVar7 = rqeVar9;
                                        ny0VarArr6 = ny0VarArr9;
                                    }
                                    final byte b7 = 0;
                                    rqeVar7.o(md6.L0(2131744624), i8, e2, new Runnable() { // from class: tva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            ny0[] ny0VarArr10 = ny0VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    ny0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", yhf.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ny0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", yhf.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ny0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", yhf.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ny0VarArr5 = ny0VarArr6;
                                    nycVar4 = nycVar;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        rqeVar9.o(md6.L0(2131744625), i, j10, new Runnable() { // from class: tva
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                ny0[] ny0VarArr10 = ny0VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        ny0VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", yhf.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ny0VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", yhf.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ny0VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", yhf.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = md6.L0(2131744624);
                                    Runnable uvaVar2 = new uva(ny0VarArr9, nycVar, n3, (byte) 0);
                                    nycVar4 = nycVar;
                                    String L06 = (b22 == null || hif.z(b22) || hif.b(n3)) ? null : md6.L0(2131750162);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: sva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            ny0[] ny0VarArr10 = ny0VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    ny0 ny0Var3 = ny0VarArr10[0];
                                                    Objects.requireNonNull(ny0Var3);
                                                    new h05(context, i, n3, null, new tg9(ny0Var3, (byte) 16)).show();
                                                    break;
                                                default:
                                                    ny0 ny0Var4 = ny0VarArr10[0];
                                                    Objects.requireNonNull(ny0Var4);
                                                    new h05(context, i, n3, null, new tg9(ny0Var4, (byte) 16)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    rqeVar7 = rqeVar9;
                                    ny0VarArr5 = ny0VarArr9;
                                    rqeVar7.n(L05, i, n3, uvaVar2, L06, runnable2);
                                }
                                rqeVar4 = rqeVar7;
                                charSequence = " ";
                                nycVar3 = nycVar4;
                                ny0VarArr3 = ny0VarArr5;
                                context3 = context;
                                rqeVar = rqeVar4;
                                i5 = i;
                                rqeVar2 = rqeVar;
                            }
                        }
                    }
                    context3 = context;
                    rqeVar2 = rqeVar6;
                } else {
                    nyc nycVar7 = nycVar2;
                    aveVar3 = aveVar2;
                    viewGroup = linearLayout;
                    oyc oycVar3 = nycVar7.peer;
                    if (oycVar3 instanceof pyc) {
                        final long n4 = pth.n(oycVar3.peer);
                        if (nycVar7.paid_message) {
                            rqeVar9.o(md6.L0(c3 ? 2131750071 : 2131749802), i, n4, new vva(ny0VarArr2, n4, (byte) 0));
                            if (nycVar7.starref_amount != null && nycVar7.starref_commission_permille > 0) {
                                rqeVar9.e(j1(nycVar7.amount instanceof cyc, "⭐️ ".concat(md6.E(Math.abs(Math.round(xci.d(nycVar7.starref_amount) + xci.d(nycVar7.amount))), ',')), 0.8f, null), md6.L0(2131744364));
                            }
                            rqeVar3 = rqeVar9;
                            ny0VarArr3 = ny0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = pth.n(nycVar7.starref_peer);
                            rqeVar9.j(md6.L0(2131744647), md6.L0(2131744646), new vva(ny0VarArr2, j, (byte) 1));
                            rqeVar9.o(md6.L0(2131744650), i, n5, new vva(ny0VarArr2, n5, (byte) 2));
                            rqeVar9.o(md6.L0(2131744645), i, n4, new vva(ny0VarArr2, n4, (byte) 3));
                            rqe rqeVar11 = rqeVar9;
                            rqeVar11.e(fc.R0(nycVar7.starref_commission_permille), md6.L0(2131744649));
                            i5 = i;
                            ny0VarArr3 = ny0VarArr2;
                            charSequence = " ";
                            nycVar3 = nycVar7;
                            rqeVar6 = rqeVar11;
                            context3 = context;
                            rqeVar2 = rqeVar6;
                        } else {
                            rqe rqeVar12 = rqeVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                rqeVar12.j(md6.L0(2131744647), md6.L0(2131744646), new yb2(i, context, j, n4, ny0VarArr2, aveVar3, (byte) 7));
                                rqeVar12.o(md6.L0(2131744648), i, n4, new vva(ny0VarArr2, n4, (byte) 4));
                                ny0VarArr3 = ny0VarArr2;
                                rqeVar3 = rqeVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    rqeVar12.o(md6.L0(2131744625), i, n4, new uva(ny0VarArr2, nycVar7, n4, (byte) 1));
                                    rqeVar12.o(md6.L0(2131744624), i, yhf.h(i).e(), new Runnable() { // from class: tva
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            ny0[] ny0VarArr10 = ny0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    ny0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", yhf.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    ny0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", yhf.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ny0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", yhf.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    ny0[] ny0VarArr10 = ny0VarArr2;
                                    nycVar3 = nycVar;
                                    rqeVar12.j(md6.L0(2131744623), md6.L0(2131744622), new uva(ny0VarArr10, nycVar, n4, (byte) 2));
                                    rqeVar12.e(R0(nycVar3.amount), md6.L0(2131744626));
                                    context3 = context;
                                    i5 = i;
                                    rqeVar2 = rqeVar12;
                                    ny0VarArr3 = ny0VarArr10;
                                } else {
                                    final ny0[] ny0VarArr11 = ny0VarArr2;
                                    nycVar3 = nycVar7;
                                    if (!nycVar3.subscription || z) {
                                        ny0VarArr4 = ny0VarArr11;
                                        rqe rqeVar13 = rqeVar12;
                                        if (nycVar3.premium_gift) {
                                            final byte b11 = 1;
                                            rqeVar13.o(md6.L0(2131749802), i, n4, new Runnable() { // from class: xva
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    ny0[] ny0VarArr12 = ny0VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            rqeVar13.e(md6.I(nycVar3.premium_gift_months, "Months"), md6.L0(2131744347));
                                        } else if (!nycVar3.posts_search) {
                                            final byte b12 = 2;
                                            ny0VarArr3 = ny0VarArr4;
                                            context3 = context;
                                            rqeVar13.o(md6.L0(2131744346), i, n4, new Runnable() { // from class: xva
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    ny0[] ny0VarArr12 = ny0VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ny0VarArr12[0].dismiss();
                                                            if (!hif.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(ku1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                i4h.u(context6, md6.M0(2131744333, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            rqeVar2 = rqeVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        rqeVar5 = rqeVar13;
                                        ny0VarArr3 = ny0VarArr4;
                                        rqeVar2 = rqeVar5;
                                    } else {
                                        final byte b13 = 0;
                                        rqeVar12.o(md6.L0(2131744579), i, n4, new Runnable() { // from class: xva
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                ny0[] ny0VarArr12 = ny0VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        ny0VarArr12[0].dismiss();
                                                        if (!hif.C(j11)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(ku1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            i4h.u(context6, md6.M0(2131744333, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        ny0VarArr12[0].dismiss();
                                                        if (!hif.C(j11)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(ku1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            i4h.u(context6, md6.M0(2131744333, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ny0VarArr12[0].dismiss();
                                                        if (!hif.C(j11)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(ku1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            i4h.u(context6, md6.M0(2131744333, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        rqeVar = rqeVar12;
                                        ny0VarArr3 = ny0VarArr11;
                                        i5 = i;
                                        rqeVar2 = rqeVar;
                                    }
                                }
                            }
                        }
                        nycVar3 = nycVar7;
                        rqeVar4 = rqeVar3;
                        context3 = context;
                        rqeVar = rqeVar4;
                        i5 = i;
                        rqeVar2 = rqeVar;
                    } else {
                        rqe rqeVar14 = rqeVar9;
                        ny0VarArr3 = ny0VarArr2;
                        charSequence = " ";
                        nycVar3 = nycVar7;
                        context3 = context;
                        i5 = i;
                        if (oycVar3 instanceof tyc) {
                            if (nycVar3.gift) {
                                x76 x76Var = new x76(context3, aveVar3);
                                x76Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                                x76Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = eve.Rc;
                                fwe.X(x76Var, i13, aveVar3);
                                fwe.G(x76Var, i13, aveVar3);
                                x76Var.setTextSize(1, 14.0f);
                                x76Var.setSingleLine(true);
                                x76Var.setDisablePaddingsOffsetY(true);
                                zd0 zd0Var = new zd0(24.0f, i5, x76Var);
                                String L07 = md6.L0(z6 ? 2131744337 : 2131744334);
                                mm2 a2 = ixa.a(24, "fragment");
                                int M = pm.M(16.0f);
                                int M2 = pm.M(16.0f);
                                a2.e = M;
                                a2.f = M2;
                                zd0Var.b.e0(a2);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(zd0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new qwa(ny0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                x76Var.setText(spannableStringBuilder2);
                                rqeVar14.m(x76Var, md6.L0(2131744346));
                                rqeVar2 = rqeVar14;
                            } else {
                                rqeVar14.e(md6.L0(2131750439), md6.L0(2131744344));
                                rqeVar2 = rqeVar14;
                            }
                        } else if (oycVar3 instanceof syc) {
                            rqeVar14.e(md6.L0(2131754184), md6.L0(2131744344));
                            rqeVar2 = rqeVar14;
                        } else if (oycVar3 instanceof uyc) {
                            rqeVar14.e(md6.L0(2131746750), md6.L0(2131744344));
                            rqeVar2 = rqeVar14;
                        } else {
                            rqeVar2 = rqeVar14;
                            if (oycVar3 instanceof vyc) {
                                rqeVar14.e(md6.L0(2131744375), md6.L0(2131744344));
                                rqeVar2 = rqeVar14;
                            }
                        }
                    }
                }
                oycVar = nycVar3.peer;
                if ((oycVar instanceof pyc) && (nycVar3.flags & 256) != 0) {
                    long n6 = pth.n(oycVar.peer);
                    if (z) {
                        n6 = j;
                    }
                    O0 = rd7.w1(i5).O0(Long.valueOf(-n6));
                    if (O0 != null) {
                        x76 x76Var2 = new x76(context3, aveVar3);
                        x76Var2.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                        x76Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = eve.Rc;
                        fwe.X(x76Var2, i14, aveVar3);
                        fwe.G(x76Var2, i14, aveVar3);
                        x76Var2.setTextSize(1, 14.0f);
                        x76Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!nycVar3.extended_media.isEmpty()) {
                            ArrayList a3 = mci.a(nycVar3.extended_media);
                            int size = a3.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj = a3.get(i16);
                                int i17 = i16 + 1;
                                ArrayList arrayList = a3;
                                fec fecVar = (fec) obj;
                                z5 = z6;
                                int i18 = size;
                                cp5 cp5Var = new cp5(24.0f, i5, x76Var2);
                                if (!(fecVar instanceof zec)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(fecVar instanceof kec)) {
                                        vo5Var2 = null;
                                        if (vo5Var2 == null) {
                                            cp5Var.a(6.0f);
                                            cp5Var.b.b0(vo5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(cp5Var, 0, spannableString.length(), 33);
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
                                        c2 = vo5.c(sc4.x(pm.M(24.0f), fecVar.document.thumbs, true), fecVar.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    c2 = vo5.h(sc4.x(pm.M(24.0f), fecVar.photo.sizes, true), fecVar.photo);
                                }
                                vo5Var2 = c2;
                                if (vo5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = lc2.K(false, O0);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            s98.r(sb2, rd7.w1(i5).S2, "/", K, "/");
                            sb2.append(nycVar3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        uva uvaVar3 = new uva(ny0VarArr3, n6, nycVar3);
                        byte b14 = 13;
                        spannableStringBuilder3.setSpan(new a41(uvaVar3, b14), length, spannableStringBuilder3.length(), 33);
                        x76Var2.setSingleLine(true);
                        x76Var2.setEllipsize(TextUtils.TruncateAt.END);
                        x76Var2.setText(spannableStringBuilder3);
                        x76Var2.setOnClickListener(new baa(uvaVar3, b14));
                        rqeVar2.m(x76Var2, md6.L0(nycVar3.reaction ? 2131744356 : 2131744357));
                        if (!TextUtils.isEmpty(nycVar3.id) && !z2) {
                            String L08 = md6.L0(2131744362);
                            String str3 = nycVar3.id;
                            rqeVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new npa((Object) ny0VarArr3, (Object) aveVar3, (byte) 18));
                        }
                        if (nycVar3.floodskip && nycVar3.floodskip_number > 0) {
                            rqeVar2.e(md6.I(nycVar3.floodskip_number, "StarsTransactionFloodskipNumber"), md6.L0(2131744368));
                        }
                        rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.date * 1000)), md6.D0().o0().format(new Date(nycVar3.date * 1000))), md6.L0(2131744374));
                        cwcVar2 = nycVar3.stargift;
                        if (cwcVar2 != null) {
                            if (cwcVar2.limited) {
                                K0(rqeVar2, i5, cwcVar2, aveVar3);
                            }
                            if (!TextUtils.isEmpty(nycVar3.description)) {
                                rqeVar2.b(new SpannableStringBuilder(nycVar3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(rqeVar2, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((nycVar3.flags & 32) != 0) {
                            rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.transaction_date * 1000)), md6.D0().o0().format(new Date(nycVar3.transaction_date * 1000))), md6.L0(2131744338));
                        }
                        if (!z5) {
                            x76 x76Var3 = new x76(context3, aveVar3);
                            fwe.X(x76Var3, eve.t6, aveVar3);
                            fwe.G(x76Var3, eve.Rc, aveVar3);
                            x76Var3.setTextSize(1, 14.0f);
                            x76Var3.setText(pm.U2(md6.L0(2131744335), new wg1(context3, (byte) 16)));
                            x76Var3.setGravity(17);
                            viewGroup3.addView(x76Var3, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        e61 e61Var = new e61(context3, aveVar3);
                        e61Var.f();
                        if ((nycVar3.flags & 32) != 0) {
                            r3 = 0;
                            e61Var.h(md6.L0(2131744331), false);
                        } else {
                            r3 = 0;
                            e61Var.h(md6.L0(2131747363), false);
                        }
                        viewGroup3.addView(e61Var, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        ny0 ny0Var3 = ny0Var;
                        ny0Var3.Q = viewGroup3;
                        ny0VarArr3[r3] = ny0Var3;
                        ny0Var3.U0 = r3;
                        if ((nycVar3.flags & 32) != 0) {
                            e61Var.setOnClickListener(new pr8(context3, nycVar3, (byte) 22));
                        } else {
                            e61Var.setOnClickListener(new i5(ny0VarArr3, (byte) 4));
                        }
                        ny0VarArr3[0].D();
                        T = LaunchActivity.T();
                        if (!pm.S1() && !pm.w1(T)) {
                            ny0VarArr3[0].U(T);
                        }
                        ny0VarArr3[0].show();
                        return ny0VarArr3[0];
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(nycVar3.id)) {
                    String L082 = md6.L0(2131744362);
                    String str32 = nycVar3.id;
                    rqeVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new npa((Object) ny0VarArr3, (Object) aveVar3, (byte) 18));
                }
                if (nycVar3.floodskip) {
                    rqeVar2.e(md6.I(nycVar3.floodskip_number, "StarsTransactionFloodskipNumber"), md6.L0(2131744368));
                }
                rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.date * 1000)), md6.D0().o0().format(new Date(nycVar3.date * 1000))), md6.L0(2131744374));
                cwcVar2 = nycVar3.stargift;
                if (cwcVar2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(rqeVar2, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((nycVar3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                e61 e61Var2 = new e61(context3, aveVar3);
                e61Var2.f();
                if ((nycVar3.flags & 32) != 0) {
                }
                viewGroup32.addView(e61Var2, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ny0 ny0Var32 = ny0Var;
                ny0Var32.Q = viewGroup32;
                ny0VarArr3[r3] = ny0Var32;
                ny0Var32.U0 = r3;
                if ((nycVar3.flags & 32) != 0) {
                }
                ny0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!pm.S1()) {
                    ny0VarArr3[0].U(T);
                }
                ny0VarArr3[0].show();
                return ny0VarArr3[0];
            }
        }
        z2 = z7;
        ny0Var = ny0Var2;
        ny0VarArr = ny0VarArr7;
        final vf0 vf0Var2 = new vf0(context);
        if (nycVar.premium_gift) {
            o1(vf0Var2, vf0Var2.getImageReceiver(), nycVar.premium_gift_months);
            j6.addView(vf0Var2, f2i.t(jq7.p2, jq7.p2, 17, 0, -8, 0, 10));
        } else if (nycVar.posts_search) {
            mm2 b15 = l8a.b(100, "search");
            int M3 = pm.M(40.0f);
            int M4 = pm.M(40.0f);
            b15.e = M3;
            b15.f = M4;
            vf0Var2.setImageDrawable(b15);
        } else {
            cwc cwcVar4 = nycVar.stargift;
            if (cwcVar4 == null) {
                if (z2 || nycVar.gift) {
                    context2 = context;
                    i2 = i;
                    nycVar2 = nycVar;
                    linearLayout = j6;
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    aveVar2 = aveVar;
                    if (nycVar2.amount instanceof cyc) {
                        p1(vf0Var2, vf0Var2.getImageReceiver(), nycVar2.amount.amount);
                    } else {
                        l1(vf0Var2, vf0Var2.getImageReceiver(), nycVar2.amount.amount);
                    }
                    linearLayout.addView(vf0Var2, f2i.t(jq7.p2, jq7.p2, 17, 0, -8, 0, 10));
                } else if (nycVar.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    nycVar2 = nycVar;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    aveVar2 = aveVar;
                    oyc oycVar4 = nycVar2.peer;
                    if (oycVar4 instanceof pyc) {
                        if (nycVar2.photo != null) {
                            vf0Var2.setRoundRadius(pm.M(50.0f));
                            z3 = z9;
                            vf0Var2.q(vo5.p(k6g.c(nycVar2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            vf0Var2.setRoundRadius(pm.M(50.0f));
                            if (z3) {
                                ylcVar = nycVar2.starref_peer;
                            } else if (nycVar2.subscription && z4) {
                                j3 = j2;
                                md0 md0Var = new md0();
                                str = "";
                                if (j3 < 0) {
                                    w8d b23 = rd7.w1(i2).b2(Long.valueOf(j3));
                                    md0Var.m(b23);
                                    vf0Var2.h(b23, md0Var);
                                } else {
                                    jlb O02 = rd7.w1(i2).O0(Long.valueOf(-j3));
                                    md0Var.k(O02);
                                    vf0Var2.h(O02, md0Var);
                                }
                            } else {
                                ylcVar = nycVar2.peer.peer;
                            }
                            j3 = pth.n(ylcVar);
                            md0 md0Var2 = new md0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(vf0Var2, f2i.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        mm2 b16 = l8a.b(100, oycVar4 instanceof syc ? "ios" : oycVar4 instanceof uyc ? "android" : oycVar4 instanceof vyc ? "premiumbot" : oycVar4 instanceof tyc ? "fragment" : oycVar4 instanceof ryc ? "ads" : oycVar4 instanceof qyc ? "api" : "?");
                        int M5 = pm.M(40.0f);
                        int M6 = pm.M(40.0f);
                        b16.e = M5;
                        b16.f = M6;
                        vf0Var2.setImageDrawable(b16);
                    }
                } else {
                    vf0Var2.setRoundRadius(pm.M(30.0f));
                    zdc zdcVar = nycVar.extended_media.get(0);
                    fec fecVar2 = zdcVar instanceof aec ? ((aec) zdcVar).media : null;
                    if (fecVar2 instanceof zec) {
                        c = vo5.h(sc4.x(pm.M(100.0f), fecVar2.photo.sizes, true), fecVar2.photo);
                    } else if (fecVar2 instanceof kec) {
                        c = vo5.c(sc4.x(pm.M(100.0f), fecVar2.document.thumbs, true), fecVar2.document);
                    } else {
                        vo5Var = null;
                        vf0Var2.k(vo5Var, "100_100", null, null, null, 0);
                        j6.addView(vf0Var2, f2i.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: wva
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                nyc nycVar8 = nycVar;
                                long n7 = z11 ? j : pth.n(nycVar8.peer.peer);
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList a4 = mci.a(nycVar8.extended_media);
                                int size2 = a4.size();
                                int i19 = 0;
                                while (i19 < size2) {
                                    Object obj2 = a4.get(i19);
                                    i19++;
                                    lgc lgcVar = new lgc();
                                    lgcVar.id = nycVar8.msg_id;
                                    lgcVar.dialog_id = n7;
                                    qmc qmcVar = new qmc();
                                    lgcVar.from_id = qmcVar;
                                    long j11 = -n7;
                                    qmcVar.channel_id = j11;
                                    qmc qmcVar2 = new qmc();
                                    lgcVar.peer_id = qmcVar2;
                                    qmcVar2.channel_id = j11;
                                    lgcVar.date = nycVar8.date;
                                    lgcVar.flags |= 512;
                                    lgcVar.media = (fec) obj2;
                                    lgcVar.noforwards = true;
                                    arrayList2.add(new n57(i, lgcVar, false, false));
                                }
                                if (arrayList2.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.s0().U1(null, LaunchActivity.R(), aveVar);
                                PhotoViewer.s0().o1(arrayList2, 0, n7, 0L, 0L, new pwa(vf0Var2, j6, n7));
                            }
                        };
                        nycVar2 = nycVar;
                        z4 = z;
                        aveVar2 = aveVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        vf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    vo5Var = c;
                    vf0Var2.k(vo5Var, "100_100", null, null, null, 0);
                    j6.addView(vf0Var2, f2i.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: wva
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            nyc nycVar8 = nycVar;
                            long n7 = z11 ? j : pth.n(nycVar8.peer.peer);
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList a4 = mci.a(nycVar8.extended_media);
                            int size2 = a4.size();
                            int i19 = 0;
                            while (i19 < size2) {
                                Object obj2 = a4.get(i19);
                                i19++;
                                lgc lgcVar = new lgc();
                                lgcVar.id = nycVar8.msg_id;
                                lgcVar.dialog_id = n7;
                                qmc qmcVar = new qmc();
                                lgcVar.from_id = qmcVar;
                                long j11 = -n7;
                                qmcVar.channel_id = j11;
                                qmc qmcVar2 = new qmc();
                                lgcVar.peer_id = qmcVar2;
                                qmcVar2.channel_id = j11;
                                lgcVar.date = nycVar8.date;
                                lgcVar.flags |= 512;
                                lgcVar.media = (fec) obj2;
                                lgcVar.noforwards = true;
                                arrayList2.add(new n57(i, lgcVar, false, false));
                            }
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            PhotoViewer.s0().U1(null, LaunchActivity.R(), aveVar);
                            PhotoViewer.s0().o1(arrayList2, 0, n7, 0L, 0L, new pwa(vf0Var2, j6, n7));
                        }
                    };
                    nycVar2 = nycVar;
                    z4 = z;
                    aveVar2 = aveVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    vf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = eve.d5;
                vd4.x(textView, i3, aveVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z4, nycVar2));
                TextView i19 = dja.i(linearLayout, textView, f2i.t(-1, -2, 17, 36, 0, 36, 4), context2);
                i19.setTextSize(1, 18.0f);
                i19.setTypeface(pm.o());
                i19.setGravity(17);
                fwe.X(i19, !c3 ? eve.dk : eve.fk, aveVar2);
                ayc aycVar5 = nycVar2.amount;
                i19.setText(j1(aycVar5 instanceof cyc, TextUtils.concat(c3 ? "+" : str, O0(aycVar5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(i19.getText());
                if (!nycVar2.refund) {
                    L0(spannableStringBuilder4, i19, md6.L0(2131744444));
                } else if (nycVar2.failed) {
                    fwe.X(i19, eve.fk, aveVar2);
                    L0(spannableStringBuilder4, i19, md6.L0(2131744527));
                } else if (nycVar2.pending) {
                    fwe.X(i19, eve.hk, aveVar2);
                    L0(spannableStringBuilder4, i19, md6.L0(2131744467));
                }
                i19.setText(spannableStringBuilder4);
                linearLayout.addView(i19, f2i.t(-1, -2, 17, 36, 0, 36, 4));
                if (!nycVar2.paid_message && nycVar2.starref_commission_permille > 0 && c3) {
                    x76 x76Var4 = new x76(context2);
                    fwe.X(x76Var4, i3, aveVar2);
                    x76Var4.setTextSize(1, 14.0f);
                    x76Var4.setGravity(17);
                    fwe.G(x76Var4, eve.Rc, aveVar2);
                    x76Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) pm.X2(md6.Z(2131744354, fc.R0(1000 - nycVar2.starref_commission_permille))));
                    if (j2 == yhf.h(i2).e() || lc2.w(2, rd7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) pm.I2(pm.U2(md6.L0(2131744353).replace(' ', (char) 160), new sn0(j2, i2, (byte) 3)), true));
                    }
                    x76Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(x76Var4, f2i.t(-1, -2, 17, 36, 0, 36, 4));
                    ny0VarArr2 = ny0VarArr;
                    rqe rqeVar92 = new rqe(context2, aveVar2);
                    cwcVar = nycVar2.stargift;
                    if (cwcVar == null) {
                    }
                    oycVar = nycVar3.peer;
                    if (oycVar instanceof pyc) {
                    }
                    z5 = z6;
                    if (!TextUtils.isEmpty(nycVar3.id)) {
                    }
                    if (nycVar3.floodskip) {
                    }
                    rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.date * 1000)), md6.D0().o0().format(new Date(nycVar3.date * 1000))), md6.L0(2131744374));
                    cwcVar2 = nycVar3.stargift;
                    if (cwcVar2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(rqeVar2, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((nycVar3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    e61 e61Var22 = new e61(context3, aveVar3);
                    e61Var22.f();
                    if ((nycVar3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(e61Var22, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    ny0 ny0Var322 = ny0Var;
                    ny0Var322.Q = viewGroup322;
                    ny0VarArr3[r3] = ny0Var322;
                    ny0Var322.U0 = r3;
                    if ((nycVar3.flags & 32) != 0) {
                    }
                    ny0VarArr3[0].D();
                    T = LaunchActivity.T();
                    if (!pm.S1()) {
                    }
                    ny0VarArr3[0].show();
                    return ny0VarArr3[0];
                }
                if ((nycVar2.amount instanceof cyc) && (z2 || nycVar2.gift)) {
                    w8d b24 = nycVar2.sent_by == null ? null : rd7.w1(i2).b2(Long.valueOf(pth.n(nycVar2.sent_by)));
                    w8d b25 = nycVar2.sent_by == null ? null : rd7.w1(i2).b2(Long.valueOf(pth.n(nycVar2.received_by)));
                    boolean D = hif.D(b24);
                    if (D) {
                        fwe.X(i19, eve.A6, aveVar2);
                        ayc aycVar6 = nycVar2.amount;
                        i4 = 1;
                        i19.setText(j1(aycVar6 instanceof cyc, TextUtils.concat(O0(aycVar6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    x76 x76Var5 = new x76(context2);
                    fwe.X(x76Var5, i3, aveVar2);
                    x76Var5.setTextSize(i4, 16.0f);
                    x76Var5.setGravity(17);
                    fwe.G(x76Var5, eve.Rc, aveVar2);
                    x76Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = hif.l(b25);
                        L0 = md6.Z(2131754624, objArr);
                    } else {
                        L0 = md6.L0(2131754623);
                    }
                    ny0VarArr2 = ny0VarArr;
                    x76Var5.setText(TextUtils.concat(pm.X2(L0), " ", pm.I2(pm.U2(md6.L0(2131749279).replace(' ', (char) 160), new zva(context2, ny0VarArr2)), true)));
                    linearLayout.addView(x76Var5, f2i.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    ny0VarArr2 = ny0VarArr;
                    if (nycVar2.description != null && nycVar2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        fwe.X(textView2, i3, aveVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(nycVar2.description);
                        linearLayout.addView(textView2, f2i.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                rqe rqeVar922 = new rqe(context2, aveVar2);
                cwcVar = nycVar2.stargift;
                if (cwcVar == null) {
                }
                oycVar = nycVar3.peer;
                if (oycVar instanceof pyc) {
                    long n62 = pth.n(oycVar.peer);
                    if (z) {
                    }
                    O0 = rd7.w1(i5).O0(Long.valueOf(-n62));
                    if (O0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(nycVar3.id)) {
                }
                if (nycVar3.floodskip) {
                }
                rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.date * 1000)), md6.D0().o0().format(new Date(nycVar3.date * 1000))), md6.L0(2131744374));
                cwcVar2 = nycVar3.stargift;
                if (cwcVar2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(rqeVar2, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((nycVar3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                e61 e61Var222 = new e61(context3, aveVar3);
                e61Var222.f();
                if ((nycVar3.flags & 32) != 0) {
                }
                viewGroup3222.addView(e61Var222, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                ny0 ny0Var3222 = ny0Var;
                ny0Var3222.Q = viewGroup3222;
                ny0VarArr3[r3] = ny0Var3222;
                ny0Var3222.U0 = r3;
                if ((nycVar3.flags & 32) != 0) {
                }
                ny0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!pm.S1()) {
                }
                ny0VarArr3[0].show();
                return ny0VarArr3[0];
            }
            if (cwcVar4 instanceof kxc) {
                vf0Var2.setImageDrawable(new qsa(vf0Var2, nycVar.stargift, 94, 0.44f));
                j6.addView(vf0Var2, f2i.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(vf0Var2.getImageReceiver(), nycVar.stargift, jq7.p2);
                j6.addView(vf0Var2, f2i.t(jq7.p2, jq7.p2, 17, 0, -8, 0, 10));
            }
        }
        aveVar2 = aveVar;
        context2 = context;
        i2 = i;
        nycVar2 = nycVar;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = eve.d5;
        vd4.x(textView3, i3, aveVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z4, nycVar2));
        TextView i192 = dja.i(linearLayout, textView3, f2i.t(-1, -2, 17, 36, 0, 36, 4), context2);
        i192.setTextSize(1, 18.0f);
        i192.setTypeface(pm.o());
        i192.setGravity(17);
        fwe.X(i192, !c3 ? eve.dk : eve.fk, aveVar2);
        ayc aycVar52 = nycVar2.amount;
        i192.setText(j1(aycVar52 instanceof cyc, TextUtils.concat(c3 ? "+" : str, O0(aycVar52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(i192.getText());
        if (!nycVar2.refund) {
        }
        i192.setText(spannableStringBuilder42);
        linearLayout.addView(i192, f2i.t(-1, -2, 17, 36, 0, 36, 4));
        if (!nycVar2.paid_message) {
        }
        if (nycVar2.amount instanceof cyc) {
        }
        ny0VarArr2 = ny0VarArr;
        if (nycVar2.description != null) {
            TextView textView22 = new TextView(context2);
            fwe.X(textView22, i3, aveVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(nycVar2.description);
            linearLayout.addView(textView22, f2i.t(-1, -2, 17, 36, 0, 36, 4));
        }
        rqe rqeVar9222 = new rqe(context2, aveVar2);
        cwcVar = nycVar2.stargift;
        if (cwcVar == null) {
        }
        oycVar = nycVar3.peer;
        if (oycVar instanceof pyc) {
        }
        z5 = z6;
        if (!TextUtils.isEmpty(nycVar3.id)) {
        }
        if (nycVar3.floodskip) {
        }
        rqeVar2.e(md6.Z(2131742030, md6.D0().r0().format(new Date(nycVar3.date * 1000)), md6.D0().o0().format(new Date(nycVar3.date * 1000))), md6.L0(2131744374));
        cwcVar2 = nycVar3.stargift;
        if (cwcVar2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(rqeVar2, f2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((nycVar3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        e61 e61Var2222 = new e61(context3, aveVar3);
        e61Var2222.f();
        if ((nycVar3.flags & 32) != 0) {
        }
        viewGroup32222.addView(e61Var2222, f2i.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        ny0 ny0Var32222 = ny0Var;
        ny0Var32222.Q = viewGroup32222;
        ny0VarArr3[r3] = ny0Var32222;
        ny0Var32222.U0 = r3;
        if ((nycVar3.flags & 32) != 0) {
        }
        ny0VarArr3[0].D();
        T = LaunchActivity.T();
        if (!pm.S1()) {
        }
        ny0VarArr3[0].show();
        return ny0VarArr3[0];
    }

    public static void u1(Activity activity, int i, int i2, gbc gbcVar, ave aveVar) {
        xyc xycVar = new xyc();
        xycVar.title = null;
        xycVar.description = null;
        xycVar.photo = null;
        pyc pycVar = new pyc();
        xycVar.peer = pycVar;
        pycVar.peer = gbcVar.peer;
        xycVar.date = i2;
        xycVar.amount = xci.b(gbcVar.total_amount);
        xycVar.id = gbcVar.charge.id;
        xycVar.refund = true;
        t1(activity, false, 0L, i, xycVar, aveVar);
    }

    public static void v1(Context context, int i, sqd sqdVar, ave aveVar) {
        xyc xycVar = new xyc();
        xycVar.title = sqdVar.title;
        xycVar.description = sqdVar.description;
        xycVar.photo = sqdVar.photo;
        pyc pycVar = new pyc();
        xycVar.peer = pycVar;
        pycVar.peer = rd7.w1(i).C1(sqdVar.bot_id);
        xycVar.date = sqdVar.date;
        xycVar.amount = xci.b(-sqdVar.total_amount);
        xycVar.id = sqdVar.transaction_id;
        t1(context, false, 0L, i, xycVar, aveVar);
    }

    @Override // i45
    public final void A0(boolean z) {
        wn0 wn0Var = this.d0;
        if (wn0Var == null || wn0Var.f == z) {
            return;
        }
        wn0Var.a(z, true);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        wn0 wn0Var = this.b0;
        float f = wn0Var == null ? 0.0f : wn0Var.e;
        wn0 wn0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (wn0Var2 != null ? wn0Var2.e : 0.0f)) * pm.M(44.0f)));
    }

    @Override // i45
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        ria riaVar = this.Y;
        this.i0 = riaVar != null && riaVar.i0;
        a89 a89Var = this.c;
        if (a89Var != null && this.T >= 0) {
            this.U -= a89Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        a89 a89Var = this.c;
        if (a89Var == null || this.Y == null || a89Var.getLayoutParams() == null) {
            return;
        }
        int z = b50.z(48.0f, this.f0, -pm.M(8.0f));
        int z2 = b50.z(48.0f, this.g0, -pm.M(8.0f));
        pm.A3(this.c, 0, z, 0, z2);
        a89 a89Var2 = this.c;
        int i = -z;
        a89Var2.setPadding(a89Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, jgf jgfVar) {
        a89 a89Var;
        w1("FILL_BEFORE");
        ria riaVar = this.Y;
        boolean z = riaVar != null && riaVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        nva v = nva.v(this.currentAccount, false);
        wb wbVar = (wb) super.w0(getParentActivity());
        zef zefVar = new zef(-2);
        zefVar.c = wbVar;
        arrayList.add(zefVar);
        arrayList.add(zef.k(this.m0));
        e61 e61Var = this.v0;
        if (e61Var != null) {
            e61Var.setVisibility(getMessagesController().r4.O2.f ? 0 : 8);
        }
        arrayList.add(zef.E(null));
        if (getMessagesController().r4.U2.f) {
            arrayList.add(bc.i(-4, getThemedColor(eve.dk), b92.h0(md6.M0(2131743117, null)), md6.M0(2131743118, null)));
            arrayList.add(zef.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(zef.v(md6.M0(2131744620, null)));
            for (int i = 0; i < v.v.size(); i++) {
                iyc iycVar = (iyc) v.v.get(i);
                int i2 = fxa.b;
                zef M = zef.M(fxa.class);
                M.H = iycVar;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(zef.q(arrayList.size(), 33));
            } else if (!v.y) {
                zef c = zef.c(-3, R.drawable.arrow_more, md6.M0(2131744619, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zef.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(zef.n(this.Z, -2));
            if (z && (a89Var = this.c) != null) {
                a89Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(zef.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04fa  */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U0(int i) {
        zef G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        jlb jlbVar;
        boolean[] zArr2;
        jlb jlbVar2;
        String str2;
        int i3;
        Activity activity;
        boolean z3;
        String str3;
        long currentTime;
        long j;
        int i4;
        final qv0 qv0Var;
        final ny0[] ny0VarArr;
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
            nva.v(this.currentAccount, false).r();
            mz4.c1(true, el0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            nva.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new gh1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(axa.class)) {
            if (G.H instanceof myc) {
                nva.v(this.currentAccount, false).d(getParentActivity(), (myc) G.H, new pa7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(fxa.class) && (G.H instanceof iyc)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final iyc iycVar = (iyc) G.H;
            ave resourceProvider = getResourceProvider();
            if (iycVar == null || parentActivity == null) {
                return;
            }
            ny0 j2 = qm8.j(parentActivity, false, 1, resourceProvider);
            ny0[] ny0VarArr2 = new ny0[1];
            LinearLayout n = vd4.n(parentActivity, 1);
            n.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
            n.setClipChildren(false);
            n.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            n.addView(frameLayout, f2i.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            qv0 qv0Var2 = new qv0(zArr3, ny0VarArr2);
            jq7.f(i7).a(qv0Var2, jq7.G3);
            long n2 = pth.n(iycVar.peer);
            vf0 vf0Var = new vf0(parentActivity);
            int i8 = (n2 > 0L ? 1 : (n2 == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                w8d b2 = rd7.w1(i7).b2(Long.valueOf(n2));
                String r = hif.r(b2);
                boolean v = hif.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                jlbVar = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                jlb O0 = rd7.w1(i7).O0(Long.valueOf(-n2));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                jlbVar = O0;
            }
            jlb jlbVar3 = jlbVar;
            if (iycVar.photo != null) {
                vf0Var.setRoundRadius(pm.M(21.0f));
                zArr2 = zArr;
                vf0Var.q(vo5.p(k6g.c(iycVar.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                vf0Var.setRoundRadius(pm.M(50.0f));
                md0 md0Var = new md0((ave) null);
                if (i2 < 0) {
                    jlbVar2 = jlbVar3;
                    str2 = str;
                    jlb O02 = rd7.w1(i7).O0(Long.valueOf(-n2));
                    md0Var.o(O02);
                    vf0Var.h(O02, md0Var);
                    frameLayout.addView(vf0Var, f2i.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    fwe.x(frameLayout, drawable, eve.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (iycVar.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, f2i.e(28, 28, 17));
                        imageView.setTranslationX(pm.M(34.0f));
                        imageView.setTranslationY(pm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, f2i.e(28, 28, 17));
                        imageView2.setTranslationX(pm.M(34.0f));
                        imageView2.setTranslationY(pm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    vd4.x(textView, eve.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(iycVar.title)) {
                        textView.setText(iycVar.title);
                    } else {
                        textView.setText(md6.M0(2131744385, null));
                    }
                    n.addView(textView, f2i.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    fwe.X(textView2, eve.v6, resourceProvider);
                    jyc jycVar = iycVar.pricing;
                    i3 = jycVar.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, md6.a0(null, null, 2131744397, Long.valueOf(jycVar.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, md6.a0(null, null, 2131744397, Long.valueOf(jycVar.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    n.addView(textView2, f2i.t(-1, -2, 17, 20, 0, 20, 4));
                    rqe rqeVar = new rqe(parentActivity, resourceProvider);
                    x76 x76Var = new x76(parentActivity, resourceProvider);
                    x76Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                    x76Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = eve.Rc;
                    fwe.X(x76Var, i9, resourceProvider);
                    fwe.G(x76Var, i9, resourceProvider);
                    x76Var.setTextSize(1, 14.0f);
                    x76Var.setSingleLine(true);
                    x76Var.setDisablePaddingsOffsetY(true);
                    zd0 zd0Var = new zd0(24.0f, i7, x76Var);
                    if (i2 < 0) {
                        w8d b22 = rd7.w1(i7).b2(Long.valueOf(n2));
                        z3 = b22 == null || hif.z(b22);
                        str4 = hif.r(b22);
                        zd0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        jlb O03 = rd7.w1(i7).O0(Long.valueOf(-n2));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        zd0Var.b(O03);
                    }
                    String str5 = str4;
                    final jlb jlbVar4 = jlbVar2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(zd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new lra(ny0VarArr2, n2, (byte) 2), 3, spannableStringBuilder.length(), 33);
                    x76Var.setText(spannableStringBuilder);
                    if (!z3) {
                        rqeVar.m(x76Var, md6.M0(i2 < 0 ? 2131744409 : z ? 2131744419 : 2131744424, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(iycVar.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        rqeVar.g(md6.M0(z ? 2131744417 : 2131744422, null), iycVar.title, null, null);
                    }
                    rqeVar.g(md6.M0(2131744390, str3), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date((iycVar.until_date - iycVar.pricing.period) * 1000)), md6.D0().o0().format(new Date((iycVar.until_date - iycVar.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!iycVar.canceled || iycVar.bot_canceled) {
                        j = n2;
                        i4 = 2131744383;
                    } else {
                        j = n2;
                        i4 = currentTime > ((long) iycVar.until_date) ? 2131744384 : 2131744382;
                    }
                    rqeVar.g(md6.M0(i4, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(iycVar.until_date * 1000)), md6.D0().o0().format(new Date(iycVar.until_date * 1000))), null, null);
                    n.addView(rqeVar, f2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    x76 x76Var2 = new x76(activity2, resourceProvider);
                    int i10 = eve.t6;
                    fwe.X(x76Var2, i10, resourceProvider);
                    fwe.G(x76Var2, i9, resourceProvider);
                    x76Var2.setTextSize(1, 14.0f);
                    x76Var2.setText(pm.S2(md6.M0(2131744335, null), -1, 0, new p9(activity2, (byte) 5), null));
                    x76Var2.setGravity(17);
                    n.addView(x76Var2, f2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < iycVar.until_date) {
                        qv0Var = qv0Var2;
                        ny0VarArr = ny0VarArr2;
                        i5 = i7;
                        x76 x76Var3 = new x76(activity2, resourceProvider);
                        fwe.X(x76Var3, i10, resourceProvider);
                        fwe.G(x76Var3, i9, resourceProvider);
                        x76Var3.setTextSize(1, 14.0f);
                        x76Var3.setText(md6.a0(null, null, 2131744399, md6.u(iycVar.until_date, false)));
                        x76Var3.setSingleLine(false);
                        x76Var3.setMaxLines(4);
                        x76Var3.setGravity(17);
                        n.addView(x76Var3, f2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (iycVar.chat_invite_hash != null || iycVar.invoice_slug != null) {
                            e61 e61Var = new e61(resourceProvider, activity2, true);
                            e61Var.setRoundRadius(24);
                            r5 = 0;
                            e61Var.i(md6.M0(2131744425, null), false, true);
                            n.addView(e61Var, f2i.o(-1, 48));
                            e61Var.setOnClickListener(new t53(e61Var, iycVar, i5, ny0VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = n;
                            ny0VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hwa
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    jq7.f(i5).n(qv0Var, jq7.G3);
                                }
                            });
                            ny0VarArr[r5].D();
                            T = LaunchActivity.T();
                            if (!pm.S1() && !pm.w1(T)) {
                                ny0VarArr[r5].U(T);
                            }
                            ny0VarArr[r5].show();
                        }
                    } else if (iycVar.can_refulfill) {
                        x76 x76Var4 = new x76(activity2, resourceProvider);
                        fwe.X(x76Var4, i10, resourceProvider);
                        fwe.G(x76Var4, i9, resourceProvider);
                        x76Var4.setTextSize(1, 14.0f);
                        x76Var4.setText(md6.a0(null, null, z2 ? 2131744420 : 2131744395, md6.u(iycVar.until_date, false)));
                        x76Var4.setSingleLine(false);
                        x76Var4.setMaxLines(4);
                        x76Var4.setGravity(17);
                        n.addView(x76Var4, f2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        e61 e61Var2 = new e61(resourceProvider, activity2, true);
                        e61Var2.i(md6.M0(z2 ? 2131744421 : 2131744396, null), false, true);
                        n.addView(e61Var2, f2i.o(-1, 48));
                        qv0Var = qv0Var2;
                        ny0VarArr = ny0VarArr2;
                        fwa fwaVar = new fwa(e61Var2, i7, iycVar, ny0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        e61Var2.setOnClickListener(fwaVar);
                    } else {
                        qv0Var = qv0Var2;
                        ny0VarArr = ny0VarArr2;
                        i5 = i7;
                        if (iycVar.bot_canceled) {
                            x76 x76Var5 = new x76(activity2, resourceProvider);
                            fwe.X(x76Var5, eve.fk, resourceProvider);
                            fwe.G(x76Var5, i9, resourceProvider);
                            x76Var5.setTextSize(1, 14.0f);
                            x76Var5.setText(md6.M0(z ? 2131744418 : 2131744423, null));
                            x76Var5.setSingleLine(false);
                            x76Var5.setMaxLines(4);
                            x76Var5.setGravity(17);
                            n.addView(x76Var5, f2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (iycVar.canceled) {
                            x76 x76Var6 = new x76(activity2, resourceProvider);
                            fwe.X(x76Var6, eve.fk, resourceProvider);
                            fwe.G(x76Var6, i9, resourceProvider);
                            x76Var6.setTextSize(1, 14.0f);
                            x76Var6.setText(md6.M0(2131744412, null));
                            x76Var6.setSingleLine(false);
                            x76Var6.setMaxLines(4);
                            x76Var6.setGravity(17);
                            n.addView(x76Var6, f2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (iycVar.chat_invite_hash != null || iycVar.invoice_slug != null) {
                                e61 e61Var3 = new e61(resourceProvider, activity2, true);
                                e61Var3.i(md6.M0(2131744394, null), false, true);
                                n.addView(e61Var3, f2i.o(-1, 48));
                                e61Var3.setOnClickListener(new bg(e61Var3, iycVar, i5, ny0VarArr, jlbVar4, str2));
                            }
                        } else {
                            x76 x76Var7 = new x76(activity2, resourceProvider);
                            fwe.X(x76Var7, i10, resourceProvider);
                            fwe.G(x76Var7, i9, resourceProvider);
                            x76Var7.setTextSize(1, 14.0f);
                            x76Var7.setText(md6.a0(null, null, 2131744415, md6.u(iycVar.until_date, false)));
                            x76Var7.setSingleLine(false);
                            x76Var7.setMaxLines(4);
                            x76Var7.setGravity(17);
                            n.addView(x76Var7, f2i.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final e61 e61Var4 = new e61(resourceProvider, activity2, false);
                            e61Var4.i(md6.M0(2131744416, null), false, true);
                            e61Var4.setTextColorKey(eve.fk);
                            n.addView(e61Var4, f2i.o(-1, 48));
                            e61Var4.setOnClickListener(new View.OnClickListener() { // from class: gwa
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final e61 e61Var5 = e61Var4;
                                    if (e61Var5.U) {
                                        return;
                                    }
                                    e61Var5.setLoading(true);
                                    ahe aheVar = new ahe();
                                    aheVar.canceled = Boolean.TRUE;
                                    aheVar.peer = new a3c();
                                    final iyc iycVar2 = iycVar;
                                    aheVar.subscription_id = iycVar2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = jlbVar4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final ny0[] ny0VarArr3 = ny0VarArr;
                                    connectionsManager.sendRequest(aheVar, new RequestDelegate() { // from class: lwa
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, bvb bvbVar) {
                                            pm.h3(new in7(i11, e61Var5, iycVar2, tLObject, z4, z5, ny0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = n;
                    ny0VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hwa
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            jq7.f(i5).n(qv0Var, jq7.G3);
                        }
                    });
                    ny0VarArr[r5].D();
                    T = LaunchActivity.T();
                    if (!pm.S1()) {
                        ny0VarArr[r5].U(T);
                    }
                    ny0VarArr[r5].show();
                }
                w8d b23 = rd7.w1(i7).b2(Long.valueOf(n2));
                md0Var.p(b23);
                vf0Var.h(b23, md0Var);
            }
            jlbVar2 = jlbVar3;
            str2 = str;
            frameLayout.addView(vf0Var, f2i.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            fwe.x(frameLayout, drawable3, eve.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (iycVar.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            vd4.x(textView3, eve.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(iycVar.title)) {
            }
            n.addView(textView3, f2i.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            fwe.X(textView22, eve.v6, resourceProvider);
            jyc jycVar2 = iycVar.pricing;
            i3 = jycVar2.period;
            if (i3 != 2592000) {
            }
            n.addView(textView22, f2i.t(-1, -2, 17, 20, 0, 20, 4));
            rqe rqeVar2 = new rqe(parentActivity, resourceProvider);
            x76 x76Var8 = new x76(parentActivity, resourceProvider);
            x76Var8.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
            x76Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = eve.Rc;
            fwe.X(x76Var8, i92, resourceProvider);
            fwe.G(x76Var8, i92, resourceProvider);
            x76Var8.setTextSize(1, 14.0f);
            x76Var8.setSingleLine(true);
            x76Var8.setDisablePaddingsOffsetY(true);
            zd0 zd0Var2 = new zd0(24.0f, i7, x76Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject jlbVar42 = jlbVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(zd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new lra(ny0VarArr2, n2, (byte) 2), 3, spannableStringBuilder2.length(), 33);
            x76Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            rqeVar2.g(md6.M0(2131744390, str3), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date((iycVar.until_date - iycVar.pricing.period) * 1000)), md6.D0().o0().format(new Date((iycVar.until_date - iycVar.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (iycVar.canceled) {
            }
            j = n2;
            i4 = 2131744383;
            rqeVar2.g(md6.M0(i4, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(iycVar.until_date * 1000)), md6.D0().o0().format(new Date(iycVar.until_date * 1000))), null, null);
            n.addView(rqeVar2, f2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            x76 x76Var22 = new x76(activity22, resourceProvider);
            int i102 = eve.t6;
            fwe.X(x76Var22, i102, resourceProvider);
            fwe.G(x76Var22, i92, resourceProvider);
            x76Var22.setTextSize(1, 14.0f);
            x76Var22.setText(pm.S2(md6.M0(2131744335, null), -1, 0, new p9(activity22, (byte) 5), null));
            x76Var22.setGravity(17);
            n.addView(x76Var22, f2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < iycVar.until_date) {
            }
            r5 = 0;
            j2.Q = n;
            ny0VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hwa
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    jq7.f(i5).n(qv0Var, jq7.G3);
                }
            });
            ny0VarArr[r5].D();
            T = LaunchActivity.T();
            if (!pm.S1()) {
            }
            ny0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (rd7.w1(this.currentAccount).B2()) {
            kzg.b(this.currentAccount);
        } else {
            new exa(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new exa(context, this.resourceProvider).show();
    }

    public final void X0() {
        nva.v(this.currentAccount, false).r();
        mz4.c1(true, el0.a(this.currentAccount).b());
    }

    public final void Y0(zef zefVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d41.b0(this).I(R.raw.stars_topup, md6.M0(2131744576, null), pm.X2(md6.G((int) zefVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                nva.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d41.b0(this).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
            }
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        hyc hycVar;
        final byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        ria riaVar = new ria(context);
        this.Y = riaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        riaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            hm5 hm5Var = this.parentLayout;
            this.f0 = (hm5Var == null || !((ActionBarLayout) hm5Var).W0) ? pm.m : 0;
            this.g0 = pm.n;
        }
        this.Y.setGeometry(new vm7(this, (byte) 28));
        this.Y.A(-b50.z(48.0f, this.f0, -pm.M(8.0f)), -b50.z(48.0f, this.g0, -pm.M(8.0f)));
        ria riaVar2 = this.Y;
        riaVar2.getClass();
        byte b2 = 13;
        this.Z = new zf8(b2, context, riaVar2);
        this.X = new nxa(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new zf8((byte) 14, context, this);
        super.createView(context);
        h45 h45Var = this.s;
        getBaseSimpleGlass().j(h45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new vh0(this, new nwa(h45Var, b), (byte) 9);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        ria riaVar3 = this.Y;
        riaVar3.addView(this.a0, riaVar3.indexOfChild(view), f2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        rva rvaVar = new rva(this, b);
        q33 q33Var = q33.h;
        wn0 wn0Var = new wn0(0, rvaVar, q33Var, 380L, false);
        this.b0 = wn0Var;
        this.c0 = new wn0(1, new rva(this, c3 == true ? 1 : 0), q33Var, 380L, false);
        this.d0 = new wn0(2, new rva(this, (byte) 2), q33Var, 380L, false);
        wn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new uha(this, (byte) 5));
        z1();
        zm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(n3h.m(this.resourceProvider));
        c4.r(pm.M(9.66f));
        c4.s(pm.M(18.0f));
        view.setBackground(c4);
        hm5 hm5Var2 = this.parentLayout;
        if (hm5Var2 != null && ((ActionBarLayout) hm5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        bu4 bu4Var = new bu4(context, 1, 2);
        this.W = bu4Var;
        rt4 rt4Var = bu4Var.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, f2i.d(jq7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(md6.M0(2131743566, null), pm.I2(pm.S2(md6.M0(2131743563, null), -1, 0, new wg1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33Var);
        wb3Var.n(350L);
        this.c.setItemAnimator(wb3Var);
        this.c.setOnItemClickListener(new k09(this, b2));
        gk4 gk4Var = new gk4(getParentActivity());
        this.l0 = gk4Var;
        this.s.addView(gk4Var, f2i.c(-1.0f, -1));
        nva v = nva.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(24.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        fwe.U(this.o0, eve.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        cp5 cp5Var = new cp5(42.0f, this.currentAccount, this.o0);
        n39 n39Var = new n39(R.raw.star_reaction, pm.M(42.0f), pm.M(42.0f));
        ImageReceiver imageReceiver = cp5Var.b;
        imageReceiver.e0(n39Var);
        imageReceiver.L(2);
        cp5Var.f = false;
        cp5Var.h = -pm.M(3.0f);
        this.n0.setSpan(cp5Var, 0, 1, 33);
        this.m0.addView(this.o0, f2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(md6.M0(2131742037, null));
        fwe.X(this.p0, eve.t6, this.resourceProvider);
        this.m0.addView(this.p0, f2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        nia niaVar = new nia((byte) 3, getParentActivity(), this);
        this.r0 = niaVar;
        frameLayout2.addView(niaVar);
        e61 e61Var = new e61(this.resourceProvider, getParentActivity(), true);
        this.s0 = e61Var;
        e61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: yva
            public final /* synthetic */ oxa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                oxa oxaVar = this.b;
                switch (b3) {
                    case 0:
                        oxaVar.V0(context2);
                        break;
                    default:
                        oxaVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, f2i.e(-1, 48, jq7.D1));
        rve rveVar = new rve((byte) 20, getParentActivity(), this);
        this.t0 = rveVar;
        frameLayout2.addView(rveVar);
        e61 e61Var2 = new e61(this.resourceProvider, getParentActivity(), true);
        this.u0 = e61Var2;
        e61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new jm2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131744379, null));
        this.u0.i(spannableStringBuilder, false, true);
        e61 e61Var3 = this.u0;
        final char c5 = c2 == true ? 1 : 0;
        e61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: yva
            public final /* synthetic */ oxa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                oxa oxaVar = this.b;
                switch (b3) {
                    case 0:
                        oxaVar.V0(context2);
                        break;
                    default:
                        oxaVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, f2i.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        e61 e61Var4 = new e61(this.resourceProvider, getParentActivity(), true);
        this.q0 = e61Var4;
        e61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new jm2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) md6.M0(2131744436, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: ewa
            public final /* synthetic */ oxa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                oxa oxaVar = this.b;
                switch (b3) {
                    case 0:
                        oxaVar.presentFragment(new du0(0, oxaVar.getUserConfig().e()));
                        break;
                    default:
                        oxaVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, f2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, f2i.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        e61 e61Var5 = new e61(this.resourceProvider, getParentActivity(), false);
        this.v0 = e61Var5;
        e61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new jm2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) md6.M0(2131743564, null));
        this.v0.i(spannableStringBuilder3, false, true);
        e61 e61Var6 = this.v0;
        final char c6 = c == true ? 1 : 0;
        e61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: ewa
            public final /* synthetic */ oxa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                oxa oxaVar = this.b;
                switch (b3) {
                    case 0:
                        oxaVar.presentFragment(new du0(0, oxaVar.getUserConfig().e()));
                        break;
                    default:
                        oxaVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, f2i.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        nu0.g(this.currentAccount).r(getUserConfig().e());
        wrd h = nu0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (hycVar = h.status) != null && xci.c(hycVar.overall_revenue), false);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.B3;
        int i4 = jq7.G3;
        int i5 = jq7.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            n0();
            return;
        }
        if (i == i5) {
            nva v = nva.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                zb zbVar2 = this.y0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                n0();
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
        if (i == jq7.E3) {
            x1();
        } else if (i == jq7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ria riaVar = this.Y;
        return riaVar == null || motionEvent == null || riaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // i45
    public final void n0() {
        ria riaVar;
        w1("RESTORE_BEFORE");
        super.n0();
        if (this.i0 && (riaVar = this.Y) != null && this.e0 != -1) {
            riaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.B3);
        jq7.f(this.currentAccount).b(this, jq7.E3);
        jq7.f(this.currentAccount).b(this, jq7.F3);
        jq7.f(this.currentAccount).b(this, jq7.G3);
        jq7.f(this.currentAccount).b(this, jq7.I3);
        nva.v(this.currentAccount, false).Q(true);
        nva.v(this.currentAccount, false).P();
        nva.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a89 a89Var = this.c;
        if (a89Var != null) {
            a89Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.B3);
        jq7.f(this.currentAccount).n(this, jq7.E3);
        jq7.f(this.currentAccount).n(this, jq7.F3);
        jq7.f(this.currentAccount).n(this, jq7.G3);
        jq7.f(this.currentAccount).n(this, jq7.I3);
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bu4 bu4Var = this.W;
        if (bu4Var != null) {
            bu4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bu4 bu4Var = this.W;
        if (bu4Var != null) {
            bu4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // i45
    public final void p0() {
        this.s.addView(this.Y, f2i.c(-1.0f, -1));
        this.Y.v(this.c, new rva(this, (byte) 3));
        ria riaVar = this.Y;
        nxa nxaVar = this.X;
        riaVar.y(nxaVar, nxaVar.b, new d7a((byte) 21));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // i45
    public final d89 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new uk8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // i45
    public final h66 t0(Context context) {
        ria riaVar = this.Y;
        riaVar.getClass();
        return new bf2((Object) riaVar, (byte) 5);
    }

    @Override // i45
    public final ita u0() {
        return new uwa(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // i45
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = qm8.p("Stars event=", str, " row=");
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
            zf8 zf8Var = this.Z;
            p.append((zf8Var == null || zf8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            zf8 zf8Var2 = this.Z;
            p.append(zf8Var2 == null ? 0 : zf8Var2.getTop());
            p.append(" boundaryHeight=");
            zf8 zf8Var3 = this.Z;
            p.append(zf8Var3 != null ? zf8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            ria riaVar = this.Y;
            if (riaVar.a) {
                riaVar.b = Math.max(riaVar.b, 30);
                riaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        hyc hycVar;
        boolean z = false;
        nva v = nva.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(md6.M0(v.m().amount > 0 ? 2131744567 : 2131744568, null), true, true);
        wrd h = nu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (hycVar = h.status) != null && xci.c(hycVar.overall_revenue)) {
            z = true;
        }
        y1(z, true);
    }

    @Override // i45
    public final float y0() {
        a89 a89Var = this.c;
        if (a89Var == null) {
            return 0.0f;
        }
        return a89Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        nia niaVar = this.r0;
        if (z2) {
            niaVar.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: kwa
                public final /* synthetic */ oxa b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    oxa oxaVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                oxaVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                oxaVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: kwa
                public final /* synthetic */ oxa b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    oxa oxaVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                oxaVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                oxaVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        niaVar.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // i45
    public final View z0() {
        return this.Y;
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
