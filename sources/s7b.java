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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s7b extends y85 implements uv7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public ky4 W;
    public r7b X;
    public msa Y;
    public cu8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public cu8 k0;
    public lo4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public TextView p0;
    public v61 q0;
    public j1b r0;
    public v61 s0;
    public oje t0;
    public v61 u0;
    public v61 v0;
    public boolean w0;
    public boolean x0;
    public xb y0;
    public int e0 = -1;
    public final zya j0 = new zya((Object) this, (byte) 9);

    public s7b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        f9f c;
        if (z && (charSequence instanceof Spanned)) {
            for (so2 so2Var : (so2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), so2.class)) {
                Drawable drawable = so2Var.c;
                if (drawable != null && !(drawable instanceof f9f) && (c = f9f.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(so2Var.c.getBounds());
                    so2Var.c = c;
                    so2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(nee neeVar, int i, TL_stars.StarGift starGift, wie wieVar) {
        TextView textView = (TextView) ((kee) neeVar.g(ki6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        th6 th6Var = new th6(textView, nm.M(90.0f), 0, wieVar);
        th6Var.a(aje.q1(0.21f, textView.getPaint().getColor()), aje.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(th6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? ki6.H(',', "Gift2Availability2ValueNone", i3) : ki6.K("Gift2Availability4Value", i2, ',', ki6.E(i3, ',')));
                return;
            }
        }
        final o5b v = o5b.v(i, false);
        final long j = starGift.id;
        final mo9 mo9Var = new mo9(textView, (byte) 16);
        final boolean[] zArr = {false};
        final uv7[] uv7VarArr = new uv7[1];
        uv7VarArr[0] = new uv7() { // from class: z4b
            @Override // uv7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                o5b o5bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = yv7.L3) || (G = (o5bVar = o5b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                yv7.f(o5bVar.a).n(uv7VarArr[0], i6);
                mo9Var.a(G);
            }
        };
        int i4 = v.a;
        yv7 f = yv7.f(i4);
        uv7 uv7Var = uv7VarArr[0];
        int i5 = yv7.L3;
        f.a(uv7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            yv7.f(i4).n(uv7VarArr[0], i5);
            mo9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new v6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(TL_stars.StarsAmount starsAmount) {
        return P0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(ki6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ki6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ki6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = A0;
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

    public static SpannableStringBuilder Q0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = A0.format(starsAmount.amount / 1.0E9d);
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ki6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + nm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ki6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = A0;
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

    public static SpannableStringBuilder R0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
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
            spannableStringBuilder.append((CharSequence) ki6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ki6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = A0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            A0 = decimalFormat2;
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131744537, null));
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
        return (j < 0 ? "-" : "").concat(ki6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return ki6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return ki6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return ki6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            return ki6.M0(starsTransaction.reaction ? 2131744397 : 2131744398, null);
        }
        if (starsTransaction.paid_message) {
            return ki6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return ki6.M0(2131744412, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return ki6.M0(2131744657, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return ki6.a0(null, null, 2131744614, dc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return ki6.M0(2131749796, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return ki6.M0(z3 ? 2131749795 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return ki6.M0(z3 ? 2131749798 : starsAmount.amount > 0 ? 2131749797 : starsTransaction.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return ki6.M0(2131744616, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return ki6.M0(2131744546, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return ki6.M0(n6f.D(gj7.w1(i).b2(Long.valueOf(fj3.n(starsTransaction.sent_by)))) ? 2131744554 : 2131744555, null);
            }
            return ki6.M0(2131744555, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = fj3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = b6f.w0;
            if (n >= 0) {
                return n6f.r(gj7.w1(i5).b2(Long.valueOf(n)));
            }
            tub O0 = gj7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        vqc vqcVar = starsTransaction.peer;
        if (!(vqcVar instanceof arc)) {
            return vqcVar instanceof crc ? ki6.M0(2131744414, null) : vqcVar instanceof yqc ? ki6.M0(2131744415, null) : ki6.M0(2131744376, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744404;
                return ki6.M0(i2, null);
            }
        }
        i2 = 2131744374;
        return ki6.M0(i2, null);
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
        so2 so2Var = new so2(R.drawable.diamond, 0);
        so2Var.d = false;
        so2Var.r = 0.0f;
        so2Var.s = f2;
        so2Var.K = f3;
        so2Var.L = f;
        so2Var.M = f;
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "💎", "💎️");
        nm.N2(spannableStringBuilder, "💎", "💎 ");
        nm.N2(spannableStringBuilder, spannableString, "💎");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, so2[] so2VarArr) {
        return g1(false, charSequence, f, so2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, so2[] so2VarArr) {
        return g1(z, charSequence, f, so2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, so2[] so2VarArr, float f2, float f3, float f4) {
        so2 so2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (so2VarArr == null || (so2Var = so2VarArr[0]) == null) {
            so2Var = new so2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (so2VarArr != null) {
                so2VarArr[0] = so2Var;
            }
        }
        so2Var.r = f2;
        so2Var.s = f3;
        so2Var.K = f4;
        if (z) {
            so2Var.d = false;
            float f5 = f * 0.2f;
            so2Var.L = f5;
            so2Var.M = f5;
        } else {
            so2Var.L = f;
            so2Var.M = f;
        }
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, so2[] so2VarArr) {
        so2 so2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (so2VarArr == null || (so2Var = so2VarArr[0]) == null) {
            so2Var = new so2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            so2Var.L = f;
            so2Var.M = f;
        }
        if (z) {
            so2Var.d = false;
        }
        if (so2VarArr != null) {
            so2VarArr[0] = so2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, so2[] so2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, so2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, so2[] so2VarArr) {
        int i;
        String str;
        so2 so2Var;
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
        if (so2VarArr != null) {
            so2Var = so2VarArr[0];
            if (so2Var == null) {
                if (so2VarArr.length > 0) {
                    so2Var = new so2(i, 0);
                    so2VarArr[0] = so2Var;
                }
            }
            so2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            so2Var.L = f;
            so2Var.M = f;
            spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
            nm.N2(spannableStringBuilder, "⭐", "⭐️");
            nm.N2(spannableStringBuilder, "⭐", "⭐ ");
            nm.N2(spannableStringBuilder, spannableString, "⭐");
            nm.N2(spannableStringBuilder, "XTR", "XTR ");
            nm.N2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        so2Var = new so2(i, 0);
        so2Var.d = false;
        if (z) {
        }
        so2Var.L = f;
        so2Var.M = f;
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static k6b k1(cg0 cg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final mn3 mn3Var = new mn3(z, i, str, imageReceiver, new boolean[1]);
        mn3Var.run();
        final byte b2 = 0;
        return new k6b(yv7.f(i).h(cg0Var, z ? yv7.a3 : yv7.Z2, new d8f() { // from class: j6b
            @Override // d8f
            public final void a(Object obj) {
                byte b3 = b2;
                mn3 mn3Var2 = mn3Var;
                switch (b3) {
                    case 0:
                        mn3Var2.run();
                        break;
                    default:
                        mn3Var2.run();
                        break;
                }
            }
        }), yv7.f(i).h(cg0Var, yv7.A0, new d8f() { // from class: j6b
            @Override // d8f
            public final void a(Object obj) {
                byte b3 = b;
                mn3 mn3Var2 = mn3Var;
                switch (b3) {
                    case 0:
                        mn3Var2.run();
                        break;
                    default:
                        mn3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void l1(cg0 cg0Var, ImageReceiver imageReceiver, long j) {
        k1(cg0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = og4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(yt5.b(document), rh4.o(i, i, "_"), yt5.c(y, document), rh4.o(i, i, "_"), at3.d(document.thumbs, aje.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static k6b o1(cg0 cg0Var, ImageReceiver imageReceiver, int i) {
        return k1(cg0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(cg0 cg0Var, ImageReceiver imageReceiver, long j) {
        k1(cg0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, wie wieVar) {
        int i2;
        if (context == null) {
            return;
        }
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(0, nm.M(20.0f), 0, nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, nqh.t(-1, yv7.f2, 7, 0, 0, 0, 10));
        y6b y6bVar = new y6b(context, 70, 0);
        frameLayout.addView(y6bVar, nqh.c(-1.0f, -1));
        ky4 ky4Var = new ky4(context, 1, 2);
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        ky4Var.setStarParticlesView(y6bVar);
        frameLayout.addView(ky4Var, nqh.d(yv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ky4Var.setPaused(false);
        TextView textView = new TextView(context);
        rh4.w(textView, aje.d5, wieVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        dz0[] dz0VarArr = new dz0[1];
        textView.setText(ki6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = g59.l(j2, textView, nqh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(aje.Z(nm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(nm.M(4.0f), 0, nm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(nm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ki6.H(' ', "BoostingBoostsCount", i3)));
        so2 so2Var = new so2(R.drawable.mini_boost_badge, 2);
        float M = nm.M(0.66f);
        so2Var.r = 0.0f;
        so2Var.s = M;
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, nqh.t(-2, 20, 17, 20, 4, 20, 4));
        nee neeVar = new nee(context, wieVar);
        neeVar.o(ki6.M0(2131753582, null), i, j, new w5b(dz0VarArr, j, (byte) 6));
        neeVar.g(ki6.M0(2131753581, null), ki6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ki6.M0(2131753570, null);
            String M02 = ki6.M0(2131753569, null);
            i2 = 1;
            eoa eoaVar = new eoa((Object) dz0VarArr, j, (Object) boost, (byte) 3);
            dz0VarArr = dz0VarArr;
            neeVar.j(M0, M02, eoaVar);
        } else {
            i2 = 1;
        }
        String M03 = ki6.M0(2131753617, null);
        String format = ki6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ki6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        neeVar.g(M03, ki6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = ki6.M0(2131753562, null);
        String format3 = ki6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ki6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        neeVar.g(M04, ki6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(neeVar, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        kd6 kd6Var = new kd6(context, wieVar);
        cke.X(kd6Var, aje.t6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setTextSize(i2, 14.0f);
        kd6Var.setText(nm.S2(ki6.M0(2131744379, null), -1, 0, new qh1(context, b), null));
        kd6Var.setGravity(17);
        j2.addView(kd6Var, nqh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.i(ki6.M0(2131747396, null), false, true);
        v61Var.setOnClickListener(new g5(dz0VarArr, (byte) 5));
        j2.addView(v61Var, nqh.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!nm.S1() && !nm.w1(T)) {
            dz0VarArr[0].U(T);
        }
        ky4Var.setPaused(false);
        dz0VarArr[0].show();
        dz0VarArr[0].m(new zya((Object) ky4Var, (byte) 10));
    }

    public static kca r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, w7f w7fVar, wie wieVar) {
        vk vkVar = vk.a;
        kca kcaVar = new kca(context, wieVar, i, tL_starGiftUnique == null ? uk.h(gj7.w1(i).r4.o.f(), vkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(vk.b) : tL_starGiftUnique.getResellAmount(vkVar), new jl9(w7fVar, r8, (byte) 21));
        kca[] kcaVarArr = {kcaVar};
        kcaVar.show();
        return kcaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final w7f w7fVar, wie wieVar) {
        dz0[] dz0VarArr;
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        v61 v61Var = null;
        textView.setText(ki6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i = aje.A6;
        cke.X(textView, i, wieVar);
        linearLayout.addView(textView, nqh.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        f38 f38Var = new f38(context, wieVar);
        f38Var.setForceForceUseCenter(true);
        f38Var.setText(ki6.M0(2131747298, null));
        f38Var.setLeftPadding(nm.M(36.0f));
        cke.X(editTextBoldCursor, i, wieVar);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = nm.M(16.0f);
        editTextBoldCursor.setPadding(nm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        cke.C(editTextBoldCursor, aje.fg, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        editTextBoldCursor.setGravity(ki6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(f38Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, nqh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, nqh.p(-1, -2, 1.0f, yv7.D1));
        f38Var.e(editTextBoldCursor);
        f38Var.addView(linearLayout2, nqh.e(-1, -2, 48));
        linearLayout.addView(f38Var, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        cke.X(textView2, aje.u6, null);
        f38Var.addView(textView2, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        kd6 kd6Var = new kd6(context, null);
        kd6Var.setText(nm.I2(nm.S2(ki6.M0(2131747300, null), -1, 0, new qh1(context, (byte) 18), null), true));
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.t6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        linearLayout.addView(kd6Var, nqh.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final v61 h2 = emb.h(24, wieVar, context, true);
        h2.i(ki6.M0(j > 0 ? 2131747296 : 2131747302, null), false, true);
        linearLayout.addView(h2, nqh.o(-1, 48));
        if (j > 0 && z) {
            v61 h3 = emb.h(24, wieVar, context, false);
            h3.i(ki6.M0(2131747301, null), false, false);
            linearLayout.addView(h3, nqh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            v61Var = h3;
        }
        h.Q = linearLayout;
        final dz0[] dz0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new w6b(editTextBoldCursor, f38Var, j, z, h2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c6b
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
                h2.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                w7fVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f6b(editTextBoldCursor2, dz0VarArr2, (byte) 1));
                return true;
            }
        });
        d6b d6bVar = new d6b(zArr, w7fVar, editTextBoldCursor, h2, dz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        h2.setOnClickListener(d6bVar);
        if (v61Var != null) {
            v61 v61Var2 = v61Var;
            d6b d6bVar2 = new d6b(zArr, w7fVar, v61Var2, editTextBoldCursor2, dz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            dz0VarArr = dz0VarArr2;
            v61Var2.setOnClickListener(d6bVar2);
        } else {
            dz0VarArr = dz0VarArr2;
        }
        dz0VarArr[0].D();
        dz0VarArr[0].setOnDismissListener(new aj4(editTextBoldCursor2, (byte) 3));
        dz0VarArr[0].show();
        e R = LaunchActivity.R();
        nm.i3(new f6b(dz0VarArr, editTextBoldCursor2), R instanceof yv1 ? ((yv1) R).pa() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0f4c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fae  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0fe4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x107e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x10b6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x10dc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x10c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x108a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x106c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0db3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f26 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f39  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0f3c  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dz0 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final wie wieVar) {
        dz0 dz0Var;
        dz0[] dz0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        wie wieVar2;
        cic cicVar;
        boolean z6;
        long j3;
        yt5 yt5Var;
        yt5 c;
        int i3;
        dz0[] dz0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        wie wieVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        dz0[] dz0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        nee neeVar;
        nee neeVar2;
        nee neeVar3;
        vqc vqcVar;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e T;
        int i6;
        yt5 c2;
        nee neeVar4;
        dz0[] dz0VarArr4;
        final int i7;
        final dz0[] dz0VarArr5;
        int i8;
        long j4;
        nee neeVar5;
        final dz0[] dz0VarArr6;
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
        dz0 dz0Var2 = new dz0(wieVar, context, false, false);
        dz0Var2.D();
        dz0[] dz0VarArr7 = new dz0[1];
        final LinearLayout j6 = g59.j(context, 1);
        j6.setPadding(0, nm.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, nm.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                rpc rpcVar = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
                xpc xpcVar = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
                an anVar = new an(nm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                dz0VarArr = dz0VarArr7;
                dz0Var = dz0Var2;
                p6b p6bVar = new p6b(context, matrix, radialGradient, paint, anVar);
                anVar.l(p6bVar);
                anVar.i(xpcVar.document, false);
                p6bVar.setOrientation(1);
                cg0 cg0Var = new cg0(context);
                n1(cg0Var.getImageReceiver(), starsTransaction.stargift, yv7.p2);
                p6bVar.addView(cg0Var, nqh.t(yv7.p2, yv7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    cxh.a(cg0Var);
                    cg0Var.setOnClickListener(new yf((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = c0i.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                p6bVar.addView(b, nqh.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = c0i.b(context, 13.0f, 0, false, null);
                b2.setTextColor(rpcVar.text_color | (-16777216));
                b2.setText(ki6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                p6bVar.addView(b2, nqh.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = c0i.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b3, ki6.L0(2131744483));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b3, ki6.L0(2131744563));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b3, ki6.L0(2131744506));
                }
                b3.setText(spannableStringBuilder);
                p6bVar.addView(b3, nqh.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(p6bVar, nqh.o(-1, -2));
                wieVar2 = wieVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z9;
                z4 = z12;
                dz0VarArr2 = dz0VarArr;
                nee neeVar6 = new nee(context2, wieVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    wieVar3 = wieVar2;
                    viewGroup = linearLayout;
                    final dz0[] dz0VarArr8 = dz0VarArr2;
                    vqc vqcVar2 = starsTransaction5.peer;
                    if (!(vqcVar2 instanceof wqc)) {
                        charSequence = " ";
                        dz0VarArr3 = dz0VarArr8;
                        nee neeVar7 = neeVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(vqcVar2 instanceof arc)) {
                            z7 = z3;
                            if (vqcVar2 instanceof zqc) {
                                neeVar7.e(ki6.L0(2131754184), ki6.L0(2131744384));
                                neeVar3 = neeVar7;
                            } else if (vqcVar2 instanceof brc) {
                                neeVar7.e(ki6.L0(2131746783), ki6.L0(2131744384));
                                neeVar3 = neeVar7;
                            } else {
                                neeVar3 = neeVar7;
                                if (vqcVar2 instanceof crc) {
                                    neeVar7.e(ki6.L0(2131744414), ki6.L0(2131744384));
                                    neeVar3 = neeVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            kd6 kd6Var = new kd6(context3, wieVar3);
                            kd6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                            kd6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = aje.Rc;
                            cke.X(kd6Var, i11, wieVar3);
                            cke.G(kd6Var, i11, wieVar3);
                            kd6Var.setTextSize(1, 14.0f);
                            kd6Var.setSingleLine(true);
                            kd6Var.setDisablePaddingsOffsetY(true);
                            fe0 fe0Var = new fe0(24.0f, i5, kd6Var);
                            String L02 = ki6.L0(z3 ? 2131744381 : 2131744378);
                            vo2 a = m7b.a(24, "fragment");
                            int M = nm.M(16.0f);
                            int M2 = nm.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            fe0Var.b.e0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(fe0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new r6b(dz0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            kd6Var.setText(spannableStringBuilder2);
                            neeVar7.m(kd6Var, ki6.L0(2131744386));
                            neeVar3 = neeVar7;
                        } else {
                            z7 = z3;
                            neeVar7.e(ki6.L0(2131750439), ki6.L0(2131744384));
                            neeVar3 = neeVar7;
                        }
                        vqcVar = starsTransaction3.peer;
                        if (vqcVar instanceof wqc) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        neeVar3.e(ki6.Z(2131742129, ki6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ki6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ki6.L0(2131744413));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(neeVar3, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        v61 v61Var = new v61(context4, wieVar3);
                        v61Var.f();
                        if ((starsTransaction3.flags & 32) == 0) {
                        }
                        viewGroup3.addView(v61Var, nqh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        dz0 dz0Var3 = dz0Var;
                        dz0Var3.Q = viewGroup3;
                        dz0VarArr3[r3] = dz0Var3;
                        dz0Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) == 0) {
                        }
                        dz0VarArr3[0].D();
                        T = LaunchActivity.T();
                        if (!nm.S1()) {
                        }
                        dz0VarArr3[0].show();
                        return dz0VarArr3[0];
                    }
                    final long n = fj3.n(vqcVar2.peer);
                    if (starsTransaction5.paid_message) {
                        neeVar6.o(ki6.L0(positive ? 2131750071 : 2131749802), i, n, new w5b(dz0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            neeVar6.e(j1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ki6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), ki6.L0(2131744403));
                        }
                        charSequence = " ";
                        dz0VarArr3 = dz0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b4 = 2;
                            if (z4) {
                                wieVar3 = wieVar;
                                nee neeVar8 = neeVar6;
                                charSequence = " ";
                                neeVar8.j(ki6.L0(2131744683), ki6.L0(2131744682), new be2(i, context, j, n, dz0VarArr8, wieVar3, (byte) 7));
                                neeVar8.o(ki6.L0(2131744684), i, n, new w5b(dz0VarArr8, n, (byte) 4));
                                context3 = context;
                                dz0VarArr3 = dz0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                neeVar2 = neeVar8;
                            } else {
                                wieVar3 = wieVar;
                                charSequence = " ";
                                if (z2) {
                                    neeVar6.o(ki6.L0(2131744661), i, n, new v5b(dz0VarArr8, starsTransaction, n, (byte) 1));
                                    neeVar6.o(ki6.L0(2131744660), i, b6f.h(i).e(), new Runnable() { // from class: u5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            int i12 = i;
                                            dz0[] dz0VarArr9 = dz0VarArr8;
                                            switch (b5) {
                                                case 0:
                                                    dz0VarArr9[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", b6f.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    dz0VarArr9[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", b6f.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    dz0VarArr9[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", b6f.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    neeVar6.j(ki6.L0(2131744659), ki6.L0(2131744658), new v5b(dz0VarArr8, starsTransaction, n, (byte) 2));
                                    neeVar6.e(R0(starsTransaction3.amount), ki6.L0(2131744662));
                                    i5 = i;
                                    dz0VarArr3 = dz0VarArr8;
                                    neeVar2 = neeVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        nee neeVar9 = neeVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b5 = 1;
                                            neeVar9.o(ki6.L0(2131749802), i, n, new Runnable() { // from class: y5b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b6 = b5;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    dz0[] dz0VarArr9 = dz0VarArr8;
                                                    switch (b6) {
                                                        case 0:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            neeVar9.e(ki6.I(starsTransaction3.premium_gift_months, "Months"), ki6.L0(2131744387));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b6 = 2;
                                            dz0VarArr3 = dz0VarArr8;
                                            context3 = context;
                                            neeVar9.o(ki6.L0(2131744386), i, n, new Runnable() { // from class: y5b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    dz0[] dz0VarArr9 = dz0VarArr8;
                                                    switch (b62) {
                                                        case 0:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            dz0VarArr9[0].dismiss();
                                                            if (!n6f.C(j7)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yv1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                e21.u(context5, ki6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            neeVar2 = neeVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        dz0VarArr3 = dz0VarArr8;
                                        neeVar2 = neeVar9;
                                    } else {
                                        final byte b7 = 0;
                                        neeVar6.o(ki6.L0(2131744615), i, n, new Runnable() { // from class: y5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b7;
                                                Context context5 = context;
                                                long j7 = n;
                                                dz0[] dz0VarArr9 = dz0VarArr8;
                                                switch (b62) {
                                                    case 0:
                                                        dz0VarArr9[0].dismiss();
                                                        if (!n6f.C(j7)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(yv1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            e21.u(context5, ki6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        dz0VarArr9[0].dismiss();
                                                        if (!n6f.C(j7)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(yv1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            e21.u(context5, ki6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        dz0VarArr9[0].dismiss();
                                                        if (!n6f.C(j7)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(yv1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            e21.u(context5, ki6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        neeVar = neeVar6;
                                        dz0VarArr3 = dz0VarArr8;
                                        i5 = i;
                                        neeVar2 = neeVar;
                                    }
                                }
                            }
                            z7 = z3;
                            neeVar3 = neeVar2;
                            vqcVar = starsTransaction3.peer;
                            if (vqcVar instanceof wqc) {
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                                String L03 = ki6.L0(2131744401);
                                String str = starsTransaction3.id;
                                neeVar3.l(L03, str, str.length() <= 25 ? 9 : 10, new r0b((Object) dz0VarArr3, (Object) wieVar3, (byte) 13));
                            }
                            if (starsTransaction3.floodskip) {
                                neeVar3.e(ki6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ki6.L0(2131744407));
                            }
                            neeVar3.e(ki6.Z(2131742129, ki6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ki6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ki6.L0(2131744413));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(neeVar3, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            v61 v61Var2 = new v61(context4, wieVar3);
                            v61Var2.f();
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            viewGroup32.addView(v61Var2, nqh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            dz0 dz0Var32 = dz0Var;
                            dz0Var32.Q = viewGroup32;
                            dz0VarArr3[r3] = dz0Var32;
                            dz0Var32.U0 = r3;
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            dz0VarArr3[0].D();
                            T = LaunchActivity.T();
                            if (!nm.S1()) {
                                dz0VarArr3[0].U(T);
                            }
                            dz0VarArr3[0].show();
                            return dz0VarArr3[0];
                        }
                        long n2 = fj3.n(starsTransaction5.starref_peer);
                        neeVar6.j(ki6.L0(2131744683), ki6.L0(2131744682), new w5b(dz0VarArr8, j, (byte) 1));
                        neeVar6.o(ki6.L0(2131744686), i, n2, new w5b(dz0VarArr8, n2, (byte) 2));
                        neeVar6.o(ki6.L0(2131744681), i, n, new w5b(dz0VarArr8, n, (byte) 3));
                        neeVar6.e(dc.R0(starsTransaction5.starref_commission_permille), ki6.L0(2131744685));
                        charSequence = " ";
                        dz0VarArr3 = dz0VarArr8;
                        wieVar3 = wieVar;
                    }
                    neeVar = neeVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    neeVar2 = neeVar;
                    z7 = z3;
                    neeVar3 = neeVar2;
                    vqcVar = starsTransaction3.peer;
                    if (vqcVar instanceof wqc) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    neeVar3.e(ki6.Z(2131742129, ki6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ki6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ki6.L0(2131744413));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(neeVar3, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    v61 v61Var22 = new v61(context4, wieVar3);
                    v61Var22.f();
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    viewGroup322.addView(v61Var22, nqh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    dz0 dz0Var322 = dz0Var;
                    dz0Var322.Q = viewGroup322;
                    dz0VarArr3[r3] = dz0Var322;
                    dz0Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    dz0VarArr3[0].D();
                    T = LaunchActivity.T();
                    if (!nm.S1()) {
                    }
                    dz0VarArr3[0].show();
                    return dz0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        r61 r61Var = (r61) ((kee) neeVar6.e(ki6.L0(2131744673), ki6.L0(2131744680)).getChildAt(1)).getChildAt(0);
                        i7c i7cVar = new i7c();
                        i7cVar.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        o5b.t(i).J(i7cVar, new vq2((Object) r61Var, i, (Object) context5, (Object) wieVar2, (byte) 9));
                    }
                    vqc vqcVar3 = starsTransaction4.peer;
                    if (vqcVar3 instanceof wqc) {
                        long n3 = fj3.n(((wqc) vqcVar3).peer);
                        neeVar6.o(ki6.L0(2131744663), i, n3, new w5b(dz0VarArr2, n3, (byte) 5));
                        dz0VarArr3 = dz0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        wieVar3 = wieVar;
                        neeVar2 = neeVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        neeVar3 = neeVar2;
                    } else {
                        dz0VarArr3 = dz0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        wieVar3 = wieVar;
                        neeVar3 = neeVar6;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        context3 = context;
                    }
                } else {
                    final Context context6 = context2;
                    TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str2 = starGift.slug;
                        if (TextUtils.isEmpty(str2)) {
                            i8 = 2131750071;
                        } else {
                            String L04 = ki6.L0(2131750070);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750071;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            neeVar6.j(L04, sb.toString(), new wz8((Object) context6, i, (Object) str2, (byte) 20));
                        }
                        final long e = b6f.h(i).e();
                        long n4 = fj3.n(((wqc) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    neeVar6.e(ki6.L0(starsTransaction6.refund ? 2131744675 : 2131744677), ki6.L0(2131744680));
                                } else {
                                    neeVar6.e(ki6.L0(starsTransaction6.refund ? 2131744677 : 2131744675), ki6.L0(2131744680));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                neeVar6.e(ki6.L0(2131744676), ki6.L0(2131744680));
                                j4 = e;
                                n4 = j4;
                            } else {
                                neeVar6.e(ki6.L0(2131744674), ki6.L0(2131744680));
                            }
                            j4 = n4;
                            n4 = e;
                        } else if (negative) {
                            neeVar6.e(ki6.L0(starsTransaction6.refund ? 2131744675 : 2131744679), ki6.L0(2131744680));
                            j4 = n4;
                            n4 = e;
                        } else {
                            neeVar6.e(ki6.L0(starsTransaction6.refund ? 2131744678 : 2131744675), ki6.L0(2131744680));
                            j4 = e;
                        }
                        int i12 = (n4 > e ? 1 : (n4 == e ? 0 : -1));
                        if (i12 != 0) {
                            dz0VarArr6 = dz0VarArr2;
                            final byte b8 = 0;
                            wieVar3 = wieVar;
                            neeVar5 = neeVar6;
                            viewGroup = linearLayout;
                            i9 = i12;
                            final long j7 = n4;
                            j5 = e;
                            neeVar5.o(ki6.L0(i8), i, j7, new Runnable() { // from class: b6b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b9 = b8;
                                    long j8 = e;
                                    long j9 = j7;
                                    dz0[] dz0VarArr9 = dz0VarArr6;
                                    switch (b9) {
                                        case 0:
                                            dz0VarArr9[0].dismiss();
                                            e T2 = LaunchActivity.T();
                                            if (T2 != null) {
                                                Bundle k = ss6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                T2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            dz0VarArr9[0].dismiss();
                                            e T3 = LaunchActivity.T();
                                            if (T3 != null) {
                                                Bundle k2 = ss6.k(j9, "user_id");
                                                if (j9 == j8) {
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
                            wieVar3 = wieVar;
                            neeVar5 = neeVar6;
                            viewGroup = linearLayout;
                            dz0VarArr6 = dz0VarArr2;
                            i9 = i12;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b9 = 1;
                            final long j9 = j4;
                            final dz0[] dz0VarArr9 = dz0VarArr6;
                            neeVar5.o(ki6.L0(2131749802), i, j9, new Runnable() { // from class: b6b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    long j82 = j8;
                                    long j92 = j9;
                                    dz0[] dz0VarArr92 = dz0VarArr9;
                                    switch (b92) {
                                        case 0:
                                            dz0VarArr92[0].dismiss();
                                            e T2 = LaunchActivity.T();
                                            if (T2 != null) {
                                                Bundle k = ss6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                T2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            dz0VarArr92[0].dismiss();
                                            e T3 = LaunchActivity.T();
                                            if (T3 != null) {
                                                Bundle k2 = ss6.k(j92, "user_id");
                                                if (j92 == j82) {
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
                        nee neeVar10 = neeVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                so2[] so2VarArr = new so2[1];
                                neeVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), so2VarArr), ki6.L0(2131744403));
                                so2 so2Var = so2VarArr[0];
                                if (so2Var != null) {
                                    so2Var.y = aje.u0(aje.xi, wieVar3);
                                }
                            } else {
                                neeVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ki6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), ki6.L0(2131744403));
                            }
                        }
                        i5 = i;
                        neeVar3 = neeVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        dz0VarArr3 = dz0VarArr6;
                    } else {
                        wieVar3 = wieVar;
                        viewGroup = linearLayout;
                        final dz0[] dz0VarArr10 = dz0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            neeVar3 = neeVar6;
                            charSequence = " ";
                            z7 = z3;
                            dz0VarArr3 = dz0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? b6f.h(i).e() : j;
                            final long n5 = fj3.n(starsTransaction6.peer.peer);
                            qzc b22 = gj7.w1(i).b2(Long.valueOf(n5));
                            if (positive) {
                                if (n5 != e2) {
                                    String L05 = ki6.L0(2131744661);
                                    Runnable v5bVar = new v5b(dz0VarArr10, starsTransaction6, n5, (byte) 4);
                                    String L06 = (b22 == null || n6f.z(b22) || n6f.b(n5)) ? null : ki6.L0(2131750162);
                                    final byte b10 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: t5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            dz0[] dz0VarArr11 = dz0VarArr10;
                                            switch (b11) {
                                                case 0:
                                                    dz0 dz0Var4 = dz0VarArr11[0];
                                                    Objects.requireNonNull(dz0Var4);
                                                    new w45(context6, i7, n5, null, new mo9(dz0Var4, (byte) 15)).show();
                                                    break;
                                                default:
                                                    dz0 dz0Var5 = dz0VarArr11[0];
                                                    Objects.requireNonNull(dz0Var5);
                                                    new w45(context6, i7, n5, null, new mo9(dz0Var5, (byte) 15)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    neeVar4 = neeVar6;
                                    dz0VarArr5 = dz0VarArr10;
                                    neeVar4.n(L05, i7, n5, v5bVar, L06, runnable);
                                } else {
                                    i7 = i;
                                    neeVar4 = neeVar6;
                                    dz0VarArr5 = dz0VarArr10;
                                }
                                final byte b11 = 0;
                                neeVar4.o(ki6.L0(2131744660), i7, e2, new Runnable() { // from class: u5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b11;
                                        int i122 = i7;
                                        dz0[] dz0VarArr92 = dz0VarArr5;
                                        switch (b52) {
                                            case 0:
                                                dz0VarArr92[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", b6f.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                dz0VarArr92[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", b6f.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                dz0VarArr92[0].dismiss();
                                                e T4 = LaunchActivity.T();
                                                if (T4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", b6f.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    T4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                dz0VarArr4 = dz0VarArr5;
                            } else {
                                long j10 = e2;
                                if (n5 != j10) {
                                    final byte b12 = 1;
                                    neeVar6.o(ki6.L0(2131744661), i, j10, new Runnable() { // from class: u5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b12;
                                            int i122 = i;
                                            dz0[] dz0VarArr92 = dz0VarArr10;
                                            switch (b52) {
                                                case 0:
                                                    dz0VarArr92[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", b6f.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    dz0VarArr92[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", b6f.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    dz0VarArr92[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", b6f.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L07 = ki6.L0(2131744660);
                                Runnable v5bVar2 = new v5b(dz0VarArr10, starsTransaction, n5, (byte) 0);
                                String L08 = (b22 == null || n6f.z(b22) || n6f.b(n5)) ? null : ki6.L0(2131750162);
                                final byte b13 = 1;
                                Runnable runnable2 = new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b13;
                                        dz0[] dz0VarArr11 = dz0VarArr10;
                                        switch (b112) {
                                            case 0:
                                                dz0 dz0Var4 = dz0VarArr11[0];
                                                Objects.requireNonNull(dz0Var4);
                                                new w45(context, i, n5, null, new mo9(dz0Var4, (byte) 15)).show();
                                                break;
                                            default:
                                                dz0 dz0Var5 = dz0VarArr11[0];
                                                Objects.requireNonNull(dz0Var5);
                                                new w45(context, i, n5, null, new mo9(dz0Var5, (byte) 15)).show();
                                                break;
                                        }
                                    }
                                };
                                neeVar4 = neeVar6;
                                dz0VarArr4 = dz0VarArr10;
                                neeVar4.n(L07, i, n5, v5bVar2, L08, runnable2);
                            }
                            dz0[] dz0VarArr11 = dz0VarArr4;
                            charSequence = " ";
                            dz0VarArr3 = dz0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            neeVar3 = neeVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                vqcVar = starsTransaction3.peer;
                if ((vqcVar instanceof wqc) || (starsTransaction3.flags & 256) == 0) {
                    z8 = z7;
                } else {
                    long n6 = fj3.n(vqcVar.peer);
                    if (z) {
                        n6 = j;
                    }
                    z8 = z7;
                    tub O0 = gj7.w1(i5).O0(Long.valueOf(-n6));
                    if (O0 != null) {
                        kd6 kd6Var2 = new kd6(context3, wieVar3);
                        kd6Var2.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                        kd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = aje.Rc;
                        cke.X(kd6Var2, i13, wieVar3);
                        cke.G(kd6Var2, i13, wieVar3);
                        kd6Var2.setTextSize(1, 14.0f);
                        kd6Var2.setDisablePaddingsOffsetY(true);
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
                                gu5 gu5Var = new gu5(24.0f, i5, kd6Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i16;
                                    c2 = yt5.i(og4.x(nm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i16;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? yt5.c(og4.x(nm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    gu5Var.a(6.0f);
                                    gu5Var.b.b0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(gu5Var, 0, spannableString.length(), 33);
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
                        String K = pe2.K(O0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            ss6.x(sb2, gj7.w1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        v5b v5bVar3 = new v5b(dz0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new s6b(v5bVar3), length, spannableStringBuilder3.length(), 33);
                        kd6Var2.setSingleLine(true);
                        kd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        kd6Var2.setText(spannableStringBuilder3);
                        kd6Var2.setOnClickListener(new dja(v5bVar3, (byte) 13));
                        neeVar3.m(kd6Var2, ki6.L0(starsTransaction3.reaction ? 2131744395 : 2131744396));
                    }
                }
                if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                    String L032 = ki6.L0(2131744401);
                    String str3 = starsTransaction3.id;
                    neeVar3.l(L032, str3, str3.length() <= 25 ? 9 : 10, new r0b((Object) dz0VarArr3, (Object) wieVar3, (byte) 13));
                }
                if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                    neeVar3.e(ki6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ki6.L0(2131744407));
                }
                neeVar3.e(ki6.Z(2131742129, ki6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ki6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ki6.L0(2131744413));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                    if (starGift2.limited) {
                        K0(neeVar3, i5, starGift2, wieVar3);
                    }
                    if (!TextUtils.isEmpty(starsTransaction3.description)) {
                        neeVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                    }
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(neeVar3, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                    neeVar3.e(ki6.Z(2131742129, ki6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), ki6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), ki6.L0(2131744382));
                }
                if (z8) {
                    context4 = context;
                    kd6 kd6Var3 = new kd6(context4, wieVar3);
                    cke.X(kd6Var3, aje.t6, wieVar3);
                    cke.G(kd6Var3, aje.Rc, wieVar3);
                    kd6Var3.setTextSize(1, 14.0f);
                    kd6Var3.setText(nm.U2(ki6.L0(2131744379), new qh1(context4, (byte) 16)));
                    kd6Var3.setGravity(17);
                    viewGroup3222.addView(kd6Var3, nqh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                } else {
                    context4 = context;
                }
                v61 v61Var222 = new v61(context4, wieVar3);
                v61Var222.f();
                if ((starsTransaction3.flags & 32) == 0) {
                    r3 = 0;
                    v61Var222.h(ki6.L0(2131744375), false);
                } else {
                    r3 = 0;
                    v61Var222.h(ki6.L0(2131747396), false);
                }
                viewGroup3222.addView(v61Var222, nqh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                dz0 dz0Var3222 = dz0Var;
                dz0Var3222.Q = viewGroup3222;
                dz0VarArr3[r3] = dz0Var3222;
                dz0Var3222.U0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                    v61Var222.setOnClickListener(new zx8(context4, starsTransaction3, (byte) 23));
                } else {
                    v61Var222.setOnClickListener(new g5(dz0VarArr3, (byte) 4));
                }
                dz0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!nm.S1() && !nm.w1(T)) {
                    dz0VarArr3[0].U(T);
                }
                dz0VarArr3[0].show();
                return dz0VarArr3[0];
            }
        }
        dz0Var = dz0Var2;
        dz0VarArr = dz0VarArr7;
        z2 = z10;
        final cg0 cg0Var2 = new cg0(context);
        if (starsTransaction.premium_gift) {
            o1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(cg0Var2, nqh.t(yv7.p2, yv7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            vo2 b14 = mha.b(100, "search");
            int M3 = nm.M(40.0f);
            int M4 = nm.M(40.0f);
            b14.e = M3;
            b14.f = M4;
            cg0Var2.setImageDrawable(b14);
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
                    wieVar2 = wieVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(cg0Var2, nqh.t(yv7.p2, yv7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    wieVar2 = wieVar;
                    vqc vqcVar4 = starsTransaction2.peer;
                    if (vqcVar4 instanceof wqc) {
                        if (starsTransaction2.photo != null) {
                            cg0Var2.setRoundRadius(nm.M(50.0f));
                            z4 = z12;
                            cg0Var2.q(yt5.p(zuf.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            cg0Var2.setRoundRadius(nm.M(50.0f));
                            if (z4) {
                                cicVar = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                sd0 sd0Var = new sd0();
                                z3 = z6;
                                if (j3 < 0) {
                                    qzc b23 = gj7.w1(i2).b2(Long.valueOf(j3));
                                    sd0Var.m(b23);
                                    cg0Var2.g(b23, sd0Var);
                                } else {
                                    tub O02 = gj7.w1(i2).O0(Long.valueOf(-j3));
                                    sd0Var.k(O02);
                                    cg0Var2.g(O02, sd0Var);
                                }
                            } else {
                                cicVar = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = fj3.n(cicVar);
                            sd0 sd0Var2 = new sd0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(cg0Var2, nqh.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        vo2 b15 = mha.b(100, vqcVar4 instanceof zqc ? "ios" : vqcVar4 instanceof brc ? "android" : vqcVar4 instanceof crc ? "premiumbot" : vqcVar4 instanceof arc ? "fragment" : vqcVar4 instanceof yqc ? "ads" : vqcVar4 instanceof xqc ? "api" : "?");
                        int M5 = nm.M(40.0f);
                        int M6 = nm.M(40.0f);
                        b15.e = M5;
                        b15.f = M6;
                        cg0Var2.setImageDrawable(b15);
                    }
                } else {
                    cg0Var2.setRoundRadius(nm.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = yt5.i(og4.x(nm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = yt5.c(og4.x(nm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        yt5Var = null;
                        cg0Var2.k(yt5Var, "100_100", null, null, null, 0);
                        j6.addView(cg0Var2, nqh.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: x5b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : fj3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction7.msg_id;
                                    tL_message.dialog_id = n7;
                                    pic picVar = new pic();
                                    tL_message.from_id = picVar;
                                    long j11 = -n7;
                                    picVar.channel_id = j11;
                                    pic picVar2 = new pic();
                                    tL_message.peer_id = picVar2;
                                    picVar2.channel_id = j11;
                                    tL_message.date = starsTransaction7.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new xa7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.s0().U1(null, LaunchActivity.R(), wieVar);
                                PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new q6b(cg0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        wieVar2 = wieVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        cg0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    yt5Var = c;
                    cg0Var2.k(yt5Var, "100_100", null, null, null, 0);
                    j6.addView(cg0Var2, nqh.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: x5b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : fj3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction7.msg_id;
                                tL_message.dialog_id = n7;
                                pic picVar = new pic();
                                tL_message.from_id = picVar;
                                long j11 = -n7;
                                picVar.channel_id = j11;
                                pic picVar2 = new pic();
                                tL_message.peer_id = picVar2;
                                picVar2.channel_id = j11;
                                tL_message.date = starsTransaction7.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new xa7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.s0().U1(null, LaunchActivity.R(), wieVar);
                            PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new q6b(cg0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    wieVar2 = wieVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    cg0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = aje.d5;
                rh4.w(textView, i3, wieVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z5, starsTransaction2));
                TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(nm.o());
                l.setGravity(17);
                cke.X(l, !positive ? aje.dk : aje.fk, wieVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                l.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, l, ki6.L0(2131744483));
                } else if (starsTransaction2.failed) {
                    cke.X(l, aje.fk, wieVar2);
                    L0(spannableStringBuilder4, l, ki6.L0(2131744563));
                } else if (starsTransaction2.pending) {
                    cke.X(l, aje.hk, wieVar2);
                    L0(spannableStringBuilder4, l, ki6.L0(2131744506));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, nqh.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        qzc b24 = starsTransaction2.sent_by == null ? null : gj7.w1(i2).b2(Long.valueOf(fj3.n(starsTransaction2.sent_by)));
                        qzc b25 = starsTransaction2.sent_by == null ? null : gj7.w1(i2).b2(Long.valueOf(fj3.n(starsTransaction2.received_by)));
                        boolean D = n6f.D(b24);
                        if (D) {
                            cke.X(l, aje.A6, wieVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            l.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        kd6 kd6Var4 = new kd6(context2);
                        cke.X(kd6Var4, i3, wieVar2);
                        kd6Var4.setTextSize(i4, 16.0f);
                        kd6Var4.setGravity(17);
                        cke.G(kd6Var4, aje.Rc, wieVar2);
                        kd6Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = n6f.l(b25);
                            L0 = ki6.Z(2131754624, objArr);
                        } else {
                            L0 = ki6.L0(2131754623);
                        }
                        dz0VarArr2 = dz0VarArr;
                        kd6Var4.setText(TextUtils.concat(nm.X2(L0), " ", nm.I2(nm.U2(ki6.L0(2131749279).replace(' ', (char) 160), new a6b(context2, dz0VarArr2)), true)));
                        linearLayout.addView(kd6Var4, nqh.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        dz0VarArr2 = dz0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            cke.X(textView2, i3, wieVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, nqh.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    nee neeVar62 = new nee(context2, wieVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    kd6 kd6Var5 = new kd6(context2);
                    cke.X(kd6Var5, i3, wieVar2);
                    kd6Var5.setTextSize(1, 14.0f);
                    kd6Var5.setGravity(17);
                    cke.G(kd6Var5, aje.Rc, wieVar2);
                    kd6Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) nm.X2(ki6.Z(2131744393, dc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == b6f.h(i2).e() || pe2.w(2, gj7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) nm.I2(nm.U2(ki6.L0(2131744392).replace(' ', (char) 160), new bo0(j2, i2, (byte) 3)), true));
                    }
                    kd6Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(kd6Var5, nqh.t(-1, -2, 17, 36, 0, 36, 4));
                    dz0VarArr2 = dz0VarArr;
                    nee neeVar622 = new nee(context2, wieVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                cg0Var2.setImageDrawable(new q2b(cg0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(cg0Var2, nqh.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(cg0Var2.getImageReceiver(), starsTransaction.stargift, yv7.p2);
                j6.addView(cg0Var2, nqh.t(yv7.p2, yv7.p2, 17, 0, -8, 0, 10));
            }
        }
        wieVar2 = wieVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = aje.d5;
        rh4.w(textView3, i3, wieVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z5, starsTransaction2));
        TextView l2 = g59.l(linearLayout, textView3, nqh.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(nm.o());
        l2.setGravity(17);
        cke.X(l2, !positive ? aje.dk : aje.fk, wieVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        l2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!starsTransaction2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, nqh.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        dz0VarArr2 = dz0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            cke.X(textView22, i3, wieVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, nqh.t(-1, -2, 17, 36, 0, 36, 4));
        }
        nee neeVar6222 = new nee(context2, wieVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void u1(Activity activity, int i, int i2, jdc jdcVar, wie wieVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        wqc wqcVar = new wqc();
        starsTransaction.peer = wqcVar;
        wqcVar.peer = jdcVar.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(jdcVar.total_amount);
        starsTransaction.id = jdcVar.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, wieVar);
    }

    public static void v1(Context context, int i, efd efdVar, wie wieVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = efdVar.title;
        starsTransaction.description = efdVar.description;
        starsTransaction.photo = efdVar.photo;
        wqc wqcVar = new wqc();
        starsTransaction.peer = wqcVar;
        wqcVar.peer = gj7.w1(i).C1(efdVar.bot_id);
        starsTransaction.date = efdVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-efdVar.total_amount);
        starsTransaction.id = efdVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, wieVar);
    }

    @Override // y85
    public final void A0(boolean z) {
        fo0 fo0Var = this.d0;
        if (fo0Var == null || fo0Var.f == z) {
            return;
        }
        fo0Var.a(z, true);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.b0;
        float f = fo0Var == null ? 0.0f : fo0Var.e;
        fo0 fo0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fo0Var2 != null ? fo0Var2.e : 0.0f)) * nm.M(44.0f)));
    }

    @Override // y85
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        msa msaVar = this.Y;
        this.i0 = msaVar != null && msaVar.i0;
        kf9 kf9Var = this.c;
        if (kf9Var != null && this.T >= 0) {
            this.U -= kf9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        kf9 kf9Var = this.c;
        if (kf9Var == null || this.Y == null || kf9Var.getLayoutParams() == null) {
            return;
        }
        int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
        int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
        nm.A3(this.c, 0, z, 0, z2);
        kf9 kf9Var2 = this.c;
        int i = -z;
        kf9Var2.setPadding(kf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, o4f o4fVar) {
        kf9 kf9Var;
        w1("FILL_BEFORE");
        msa msaVar = this.Y;
        boolean z = msaVar != null && msaVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o5b v = o5b.v(this.currentAccount, false);
        ub ubVar = (ub) super.w0(getParentActivity());
        d3f d3fVar = new d3f(-2);
        d3fVar.c = ubVar;
        arrayList.add(d3fVar);
        arrayList.add(d3f.k(this.m0));
        v61 v61Var = this.v0;
        if (v61Var != null) {
            v61Var.setVisibility(getMessagesController().r4.M2.f ? 0 : 8);
        }
        arrayList.add(d3f.E(null));
        if (getMessagesController().r4.S2.f) {
            arrayList.add(zb.i(-4, getThemedColor(aje.dk), ab2.j0(ki6.M0(2131743215, null)), ki6.M0(2131743216, null)));
            arrayList.add(d3f.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(d3f.v(ki6.M0(2131744656, null)));
            for (int i = 0; i < v.v.size(); i++) {
                qqc qqcVar = (qqc) v.v.get(i);
                int i2 = j7b.b;
                d3f M = d3f.M(j7b.class);
                M.H = qqcVar;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(d3f.q(arrayList.size(), 33));
            } else if (!v.y) {
                d3f c = d3f.c(-3, R.drawable.arrow_more, ki6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(d3f.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(d3f.n(this.Z, -2));
            if (z && (kf9Var = this.c) != null) {
                kf9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(d3f.m(this.k0));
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
        d3f G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        tub tubVar;
        boolean[] zArr2;
        tub tubVar2;
        String str2;
        int i3;
        Activity activity;
        boolean z3;
        String str3;
        long currentTime;
        long j;
        int i4;
        final fw0 fw0Var;
        final dz0[] dz0VarArr;
        final int i5;
        ?? r5;
        e T;
        xb xbVar = this.y0;
        if (xbVar == null || (G = xbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.y0.O(true);
            return;
        }
        if (i6 == -2) {
            o5b.v(this.currentAccount, false).r();
            z35.c1(true, ml0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            o5b.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ai1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(e7b.class)) {
            if (G.H instanceof uqc) {
                o5b.v(this.currentAccount, false).d(getParentActivity(), (uqc) G.H, new yf7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(j7b.class) && (G.H instanceof qqc)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final qqc qqcVar = (qqc) G.H;
            wie resourceProvider = getResourceProvider();
            if (qqcVar == null || parentActivity == null) {
                return;
            }
            dz0 j2 = vs8.j(parentActivity, false, 1, resourceProvider);
            dz0[] dz0VarArr2 = new dz0[1];
            LinearLayout m = rh4.m(parentActivity, 1);
            m.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, nqh.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            fw0 fw0Var2 = new fw0(zArr3, dz0VarArr2);
            yv7.f(i7).a(fw0Var2, yv7.G3);
            long n = fj3.n(qqcVar.peer);
            cg0 cg0Var = new cg0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                qzc b2 = gj7.w1(i7).b2(Long.valueOf(n));
                String r = n6f.r(b2);
                boolean v = n6f.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                tubVar = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                tub O0 = gj7.w1(i7).O0(Long.valueOf(-n));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                tubVar = O0;
            }
            tub tubVar3 = tubVar;
            if (qqcVar.photo != null) {
                cg0Var.setRoundRadius(nm.M(21.0f));
                zArr2 = zArr;
                cg0Var.q(yt5.p(zuf.c(qqcVar.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                cg0Var.setRoundRadius(nm.M(50.0f));
                sd0 sd0Var = new sd0((wie) null);
                if (i2 < 0) {
                    tubVar2 = tubVar3;
                    str2 = str;
                    tub O02 = gj7.w1(i7).O0(Long.valueOf(-n));
                    sd0Var.o(O02);
                    cg0Var.g(O02, sd0Var);
                    frameLayout.addView(cg0Var, nqh.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    cke.x(frameLayout, drawable, aje.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (qqcVar.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, nqh.e(28, 28, 17));
                        imageView.setTranslationX(nm.M(34.0f));
                        imageView.setTranslationY(nm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, nqh.e(28, 28, 17));
                        imageView2.setTranslationX(nm.M(34.0f));
                        imageView2.setTranslationY(nm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    rh4.w(textView, aje.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(qqcVar.title)) {
                        textView.setText(qqcVar.title);
                    } else {
                        textView.setText(ki6.M0(2131744424, null));
                    }
                    m.addView(textView, nqh.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    cke.X(textView2, aje.v6, resourceProvider);
                    rqc rqcVar = qqcVar.pricing;
                    i3 = rqcVar.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, ki6.a0(null, null, 2131744436, Long.valueOf(rqcVar.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, ki6.a0(null, null, 2131744436, Long.valueOf(rqcVar.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, nqh.t(-1, -2, 17, 20, 0, 20, 4));
                    nee neeVar = new nee(parentActivity, resourceProvider);
                    kd6 kd6Var = new kd6(parentActivity, resourceProvider);
                    kd6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                    kd6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = aje.Rc;
                    cke.X(kd6Var, i9, resourceProvider);
                    cke.G(kd6Var, i9, resourceProvider);
                    kd6Var.setTextSize(1, 14.0f);
                    kd6Var.setSingleLine(true);
                    kd6Var.setDisablePaddingsOffsetY(true);
                    fe0 fe0Var = new fe0(24.0f, i7, kd6Var);
                    if (i2 < 0) {
                        qzc b22 = gj7.w1(i7).b2(Long.valueOf(n));
                        z3 = b22 == null || n6f.z(b22);
                        str4 = n6f.r(b22);
                        fe0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        tub O03 = gj7.w1(i7).O0(Long.valueOf(-n));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        fe0Var.b(O03);
                    }
                    String str5 = str4;
                    final tub tubVar4 = tubVar2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new t6b(dz0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    kd6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        neeVar.m(kd6Var, ki6.M0(i2 < 0 ? 2131744448 : z ? 2131744458 : 2131744463, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(qqcVar.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        neeVar.g(ki6.M0(z ? 2131744456 : 2131744461, null), qqcVar.title, null, null);
                    }
                    neeVar.g(ki6.M0(2131744429, str3), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date((qqcVar.until_date - qqcVar.pricing.period) * 1000)), ki6.D0().o0().format(new Date((qqcVar.until_date - qqcVar.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!qqcVar.canceled || qqcVar.bot_canceled) {
                        j = n;
                        i4 = 2131744422;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) qqcVar.until_date) ? 2131744423 : 2131744421;
                    }
                    neeVar.g(ki6.M0(i4, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(qqcVar.until_date * 1000)), ki6.D0().o0().format(new Date(qqcVar.until_date * 1000))), null, null);
                    m.addView(neeVar, nqh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    kd6 kd6Var2 = new kd6(activity2, resourceProvider);
                    int i10 = aje.t6;
                    cke.X(kd6Var2, i10, resourceProvider);
                    cke.G(kd6Var2, i9, resourceProvider);
                    kd6Var2.setTextSize(1, 14.0f);
                    kd6Var2.setText(nm.S2(ki6.M0(2131744379, null), -1, 0, new n9(activity2, (byte) 5), null));
                    kd6Var2.setGravity(17);
                    m.addView(kd6Var2, nqh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < qqcVar.until_date) {
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        i5 = i7;
                        kd6 kd6Var3 = new kd6(activity2, resourceProvider);
                        cke.X(kd6Var3, i10, resourceProvider);
                        cke.G(kd6Var3, i9, resourceProvider);
                        kd6Var3.setTextSize(1, 14.0f);
                        kd6Var3.setText(ki6.a0(null, null, 2131744438, ki6.u(qqcVar.until_date, false)));
                        kd6Var3.setSingleLine(false);
                        kd6Var3.setMaxLines(4);
                        kd6Var3.setGravity(17);
                        m.addView(kd6Var3, nqh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (qqcVar.chat_invite_hash != null || qqcVar.invoice_slug != null) {
                            v61 v61Var = new v61(resourceProvider, activity2, true);
                            v61Var.setRoundRadius(24);
                            r5 = 0;
                            v61Var.i(ki6.M0(2131744464, null), false, true);
                            m.addView(v61Var, nqh.o(-1, 48));
                            v61Var.setOnClickListener(new l83(v61Var, qqcVar, i5, dz0VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = m;
                            dz0VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    yv7.f(i5).n(fw0Var, yv7.G3);
                                }
                            });
                            dz0VarArr[r5].D();
                            T = LaunchActivity.T();
                            if (!nm.S1() && !nm.w1(T)) {
                                dz0VarArr[r5].U(T);
                            }
                            dz0VarArr[r5].show();
                        }
                    } else if (qqcVar.can_refulfill) {
                        kd6 kd6Var4 = new kd6(activity2, resourceProvider);
                        cke.X(kd6Var4, i10, resourceProvider);
                        cke.G(kd6Var4, i9, resourceProvider);
                        kd6Var4.setTextSize(1, 14.0f);
                        kd6Var4.setText(ki6.a0(null, null, z2 ? 2131744459 : 2131744434, ki6.u(qqcVar.until_date, false)));
                        kd6Var4.setSingleLine(false);
                        kd6Var4.setMaxLines(4);
                        kd6Var4.setGravity(17);
                        m.addView(kd6Var4, nqh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        v61 v61Var2 = new v61(resourceProvider, activity2, true);
                        v61Var2.i(ki6.M0(z2 ? 2131744460 : 2131744435, null), false, true);
                        m.addView(v61Var2, nqh.o(-1, 48));
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        g6b g6bVar = new g6b(v61Var2, i7, qqcVar, dz0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        v61Var2.setOnClickListener(g6bVar);
                    } else {
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        i5 = i7;
                        if (qqcVar.bot_canceled) {
                            kd6 kd6Var5 = new kd6(activity2, resourceProvider);
                            cke.X(kd6Var5, aje.fk, resourceProvider);
                            cke.G(kd6Var5, i9, resourceProvider);
                            kd6Var5.setTextSize(1, 14.0f);
                            kd6Var5.setText(ki6.M0(z ? 2131744457 : 2131744462, null));
                            kd6Var5.setSingleLine(false);
                            kd6Var5.setMaxLines(4);
                            kd6Var5.setGravity(17);
                            m.addView(kd6Var5, nqh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (qqcVar.canceled) {
                            kd6 kd6Var6 = new kd6(activity2, resourceProvider);
                            cke.X(kd6Var6, aje.fk, resourceProvider);
                            cke.G(kd6Var6, i9, resourceProvider);
                            kd6Var6.setTextSize(1, 14.0f);
                            kd6Var6.setText(ki6.M0(2131744451, null));
                            kd6Var6.setSingleLine(false);
                            kd6Var6.setMaxLines(4);
                            kd6Var6.setGravity(17);
                            m.addView(kd6Var6, nqh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (qqcVar.chat_invite_hash != null || qqcVar.invoice_slug != null) {
                                v61 v61Var3 = new v61(resourceProvider, activity2, true);
                                v61Var3.i(ki6.M0(2131744433, null), false, true);
                                m.addView(v61Var3, nqh.o(-1, 48));
                                v61Var3.setOnClickListener(new zf(v61Var3, qqcVar, i5, dz0VarArr, tubVar4, str2));
                            }
                        } else {
                            kd6 kd6Var7 = new kd6(activity2, resourceProvider);
                            cke.X(kd6Var7, i10, resourceProvider);
                            cke.G(kd6Var7, i9, resourceProvider);
                            kd6Var7.setTextSize(1, 14.0f);
                            kd6Var7.setText(ki6.a0(null, null, 2131744454, ki6.u(qqcVar.until_date, false)));
                            kd6Var7.setSingleLine(false);
                            kd6Var7.setMaxLines(4);
                            kd6Var7.setGravity(17);
                            m.addView(kd6Var7, nqh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final v61 v61Var4 = new v61(resourceProvider, activity2, false);
                            v61Var4.i(ki6.M0(2131744455, null), false, true);
                            v61Var4.setTextColorKey(aje.fk);
                            m.addView(v61Var4, nqh.o(-1, 48));
                            v61Var4.setOnClickListener(new View.OnClickListener() { // from class: h6b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final v61 v61Var5 = v61Var4;
                                    if (v61Var5.U) {
                                        return;
                                    }
                                    v61Var5.setLoading(true);
                                    u4e u4eVar = new u4e();
                                    u4eVar.canceled = Boolean.TRUE;
                                    u4eVar.peer = new y5c();
                                    final qqc qqcVar2 = qqcVar;
                                    u4eVar.subscription_id = qqcVar2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = tubVar4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final dz0[] dz0VarArr3 = dz0VarArr;
                                    connectionsManager.sendRequest(u4eVar, new RequestDelegate() { // from class: m6b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            nm.h3(new us7(i11, v61Var5, qqcVar2, tLObject, z4, z5, dz0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = m;
                    dz0VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            yv7.f(i5).n(fw0Var, yv7.G3);
                        }
                    });
                    dz0VarArr[r5].D();
                    T = LaunchActivity.T();
                    if (!nm.S1()) {
                        dz0VarArr[r5].U(T);
                    }
                    dz0VarArr[r5].show();
                }
                qzc b23 = gj7.w1(i7).b2(Long.valueOf(n));
                sd0Var.p(b23);
                cg0Var.g(b23, sd0Var);
            }
            tubVar2 = tubVar3;
            str2 = str;
            frameLayout.addView(cg0Var, nqh.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            cke.x(frameLayout, drawable3, aje.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (qqcVar.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            rh4.w(textView3, aje.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(qqcVar.title)) {
            }
            m.addView(textView3, nqh.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            cke.X(textView22, aje.v6, resourceProvider);
            rqc rqcVar2 = qqcVar.pricing;
            i3 = rqcVar2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, nqh.t(-1, -2, 17, 20, 0, 20, 4));
            nee neeVar2 = new nee(parentActivity, resourceProvider);
            kd6 kd6Var8 = new kd6(parentActivity, resourceProvider);
            kd6Var8.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
            kd6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = aje.Rc;
            cke.X(kd6Var8, i92, resourceProvider);
            cke.G(kd6Var8, i92, resourceProvider);
            kd6Var8.setTextSize(1, 14.0f);
            kd6Var8.setSingleLine(true);
            kd6Var8.setDisablePaddingsOffsetY(true);
            fe0 fe0Var2 = new fe0(24.0f, i7, kd6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject tubVar42 = tubVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(fe0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new t6b(dz0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            kd6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            neeVar2.g(ki6.M0(2131744429, str3), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date((qqcVar.until_date - qqcVar.pricing.period) * 1000)), ki6.D0().o0().format(new Date((qqcVar.until_date - qqcVar.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (qqcVar.canceled) {
            }
            j = n;
            i4 = 2131744422;
            neeVar2.g(ki6.M0(i4, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(qqcVar.until_date * 1000)), ki6.D0().o0().format(new Date(qqcVar.until_date * 1000))), null, null);
            m.addView(neeVar2, nqh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            kd6 kd6Var22 = new kd6(activity22, resourceProvider);
            int i102 = aje.t6;
            cke.X(kd6Var22, i102, resourceProvider);
            cke.G(kd6Var22, i92, resourceProvider);
            kd6Var22.setTextSize(1, 14.0f);
            kd6Var22.setText(nm.S2(ki6.M0(2131744379, null), -1, 0, new n9(activity22, (byte) 5), null));
            kd6Var22.setGravity(17);
            m.addView(kd6Var22, nqh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < qqcVar.until_date) {
            }
            r5 = 0;
            j2.Q = m;
            dz0VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    yv7.f(i5).n(fw0Var, yv7.G3);
                }
            });
            dz0VarArr[r5].D();
            T = LaunchActivity.T();
            if (!nm.S1()) {
            }
            dz0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (gj7.w1(this.currentAccount).B2()) {
            jog.b(this.currentAccount);
        } else {
            new i7b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new i7b(context, this.resourceProvider).show();
    }

    public final void X0() {
        o5b.v(this.currentAccount, false).r();
        z35.c1(true, ml0.a(this.currentAccount).b());
    }

    public final void Y0(d3f d3fVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                u41.b0(this).I(R.raw.stars_topup, ki6.M0(2131744612, null), nm.X2(ki6.G((int) d3fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                o5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                u41.b0(this).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, str)).j();
            }
        }
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        pqc pqcVar;
        final byte b = 0;
        this.K = false;
        this.I = nm.M(238.0f);
        msa msaVar = new msa(context);
        this.Y = msaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        msaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            jr5 jr5Var = this.parentLayout;
            this.f0 = (jr5Var == null || !((ActionBarLayout) jr5Var).W0) ? nm.m : 0;
            this.g0 = nm.n;
        }
        this.Y.setGeometry(new x6b(this, b));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        msa msaVar2 = this.Y;
        msaVar2.getClass();
        this.Z = new cu8((byte) 10, context, msaVar2);
        this.X = new r7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new cu8((byte) 11, context, this);
        super.createView(context);
        x85 x85Var = this.s;
        getBaseSimpleGlass().j(x85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new o6b(x85Var, b), (byte) 9);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        msa msaVar3 = this.Y;
        msaVar3.addView(this.a0, msaVar3.indexOfChild(view), nqh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        s5b s5bVar = new s5b(this, b);
        h63 h63Var = h63.h;
        fo0 fo0Var = new fo0(0, s5bVar, h63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new s5b(this, c4 == true ? 1 : 0), h63Var, 380L, false);
        this.d0 = new fo0(2, new s5b(this, (byte) 2), h63Var, 380L, false);
        fo0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new hsa(this, (byte) 4));
        z1();
        in0 c5 = getBaseSimpleGlass().c.c(view, null, false);
        c5.q(ksg.m(this.resourceProvider));
        c5.r(nm.M(9.66f));
        c5.s(nm.M(18.0f));
        view.setBackground(c5);
        jr5 jr5Var2 = this.parentLayout;
        if (jr5Var2 != null && ((ActionBarLayout) jr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        ky4 ky4Var = new ky4(context, 1, 2);
        this.W = ky4Var;
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, nqh.d(yv7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(ki6.M0(2131743664, null), nm.I2(nm.S2(ki6.M0(2131743661, null), -1, 0, new qh1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new i79(this, (byte) 13));
        lo4 lo4Var = new lo4(getParentActivity());
        this.l0 = lo4Var;
        this.s.addView(lo4Var, nqh.c(-1.0f, -1));
        o5b v = o5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(24.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        cke.U(this.o0, aje.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        gu5 gu5Var = new gu5(42.0f, this.currentAccount, this.o0);
        pa9 pa9Var = new pa9(R.raw.star_reaction, nm.M(42.0f), nm.M(42.0f));
        ImageReceiver imageReceiver = gu5Var.b;
        imageReceiver.e0(pa9Var);
        imageReceiver.L(2);
        gu5Var.f = false;
        gu5Var.h = -nm.M(3.0f);
        this.n0.setSpan(gu5Var, 0, 1, 33);
        this.m0.addView(this.o0, nqh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(ki6.M0(2131742136, null));
        cke.X(this.p0, aje.t6, this.resourceProvider);
        this.m0.addView(this.p0, nqh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        j1b j1bVar = new j1b(c3 == true ? 1 : 0, getParentActivity(), this);
        this.r0 = j1bVar;
        frameLayout2.addView(j1bVar);
        v61 v61Var = new v61(this.resourceProvider, getParentActivity(), true);
        this.s0 = v61Var;
        v61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: z5b
            public final /* synthetic */ s7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                Context context2 = context;
                s7b s7bVar = this.b;
                switch (b2) {
                    case 0:
                        s7bVar.V0(context2);
                        break;
                    default:
                        s7bVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, nqh.e(-1, 48, yv7.D1));
        oje ojeVar = new oje((byte) 20, getParentActivity(), this);
        this.t0 = ojeVar;
        frameLayout2.addView(ojeVar);
        v61 v61Var2 = new v61(this.resourceProvider, getParentActivity(), true);
        this.u0 = v61Var2;
        v61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new so2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        v61 v61Var3 = this.u0;
        final char c6 = c2 == true ? 1 : 0;
        v61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: z5b
            public final /* synthetic */ s7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c6;
                Context context2 = context;
                s7b s7bVar = this.b;
                switch (b2) {
                    case 0:
                        s7bVar.V0(context2);
                        break;
                    default:
                        s7bVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, nqh.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        v61 v61Var4 = new v61(this.resourceProvider, getParentActivity(), true);
        this.q0 = v61Var4;
        v61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new so2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: e6b
            public final /* synthetic */ s7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                s7b s7bVar = this.b;
                switch (b2) {
                    case 0:
                        s7bVar.presentFragment(new ru0(0, s7bVar.getUserConfig().e()));
                        break;
                    default:
                        s7bVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, nqh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, nqh.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        v61 v61Var5 = new v61(this.resourceProvider, getParentActivity(), false);
        this.v0 = v61Var5;
        v61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new so2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ki6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        v61 v61Var6 = this.v0;
        final char c7 = c == true ? 1 : 0;
        v61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: e6b
            public final /* synthetic */ s7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c7;
                s7b s7bVar = this.b;
                switch (b2) {
                    case 0:
                        s7bVar.presentFragment(new ru0(0, s7bVar.getUserConfig().e()));
                        break;
                    default:
                        s7bVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, nqh.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        xb xbVar = this.y0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        bv0.g(this.currentAccount).r(getUserConfig().e());
        egd h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (pqcVar = h.status) != null && pqcVar.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.B3;
        int i4 = yv7.G3;
        int i5 = yv7.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            xb xbVar = this.y0;
            if (xbVar != null) {
                xbVar.O(true);
            }
            p0();
            return;
        }
        if (i == i5) {
            o5b v = o5b.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                xb xbVar2 = this.y0;
                if (xbVar2 != null) {
                    xbVar2.O(false);
                }
                p0();
                return;
            }
            return;
        }
        if (i == i4) {
            xb xbVar3 = this.y0;
            if (xbVar3 != null) {
                xbVar3.O(true);
                return;
            }
            return;
        }
        if (i == yv7.E3) {
            x1();
        } else if (i == yv7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        msa msaVar = this.Y;
        return msaVar == null || motionEvent == null || msaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.B3);
        yv7.f(this.currentAccount).b(this, yv7.E3);
        yv7.f(this.currentAccount).b(this, yv7.F3);
        yv7.f(this.currentAccount).b(this, yv7.G3);
        yv7.f(this.currentAccount).b(this, yv7.I3);
        o5b.v(this.currentAccount, false).Q(true);
        o5b.v(this.currentAccount, false).P();
        o5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        kf9 kf9Var = this.c;
        if (kf9Var != null) {
            kf9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.B3);
        yv7.f(this.currentAccount).n(this, yv7.E3);
        yv7.f(this.currentAccount).n(this, yv7.F3);
        yv7.f(this.currentAccount).n(this, yv7.G3);
        yv7.f(this.currentAccount).n(this, yv7.I3);
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ky4 ky4Var = this.W;
        if (ky4Var != null) {
            ky4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ky4 ky4Var = this.W;
        if (ky4Var != null) {
            ky4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // y85
    public final void p0() {
        msa msaVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (msaVar = this.Y) != null && this.e0 != -1) {
            msaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // y85
    public final void q0() {
        this.s.addView(this.Y, nqh.c(-1.0f, -1));
        this.Y.v(this.c, new s5b(this, (byte) 3));
        msa msaVar = this.Y;
        r7b r7bVar = this.X;
        msaVar.y(r7bVar, r7bVar.b, new t6a((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // y85
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new xq8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override // y85
    public final tb6 t0(Context context) {
        msa msaVar = this.Y;
        msaVar.getClass();
        return new ih2((Object) msaVar, (byte) 5);
    }

    @Override // y85
    public final j3b u0() {
        return new y6b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // y85
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = vs8.p("Stars event=", str, " row=");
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
            cu8 cu8Var = this.Z;
            p.append((cu8Var == null || cu8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            cu8 cu8Var2 = this.Z;
            p.append(cu8Var2 == null ? 0 : cu8Var2.getTop());
            p.append(" boundaryHeight=");
            cu8 cu8Var3 = this.Z;
            p.append(cu8Var3 != null ? cu8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            msa msaVar = this.Y;
            if (msaVar.a) {
                msaVar.b = Math.max(msaVar.b, 30);
                msaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        pqc pqcVar;
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(ki6.M0(v.m().amount > 0 ? 2131744603 : 2131744604, null), true, true);
        egd h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (pqcVar = h.status) != null && pqcVar.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // y85
    public final float y0() {
        kf9 kf9Var = this.c;
        if (kf9Var == null) {
            return 0.0f;
        }
        return kf9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        j1b j1bVar = this.r0;
        if (z2) {
            j1bVar.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: l6b
                public final /* synthetic */ s7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    s7b s7bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                s7bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                s7bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: l6b
                public final /* synthetic */ s7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    s7b s7bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                s7bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                s7bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        j1bVar.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // y85
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = nm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
