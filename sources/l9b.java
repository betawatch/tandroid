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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l9b extends z85 implements ax7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public ly4 W;
    public k9b X;
    public fua Y;
    public vv8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public vv8 k0;
    public mo4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public TextView p0;
    public w61 q0;
    public c3b r0;
    public w61 s0;
    public mme t0;
    public w61 u0;
    public w61 v0;
    public boolean w0;
    public boolean x0;
    public xb y0;
    public int e0 = -1;
    public final qwa j0 = new qwa((Object) this, (byte) 11);

    public l9b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        wcf c;
        if (z && (charSequence instanceof Spanned)) {
            for (to2 to2Var : (to2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), to2.class)) {
                Drawable drawable = to2Var.c;
                if (drawable != null && !(drawable instanceof wcf) && (c = wcf.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(to2Var.c.getBounds());
                    to2Var.c = c;
                    to2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(jhe jheVar, int i, TL_stars.StarGift starGift, ule uleVar) {
        TextView textView = (TextView) ((ghe) jheVar.g(fj6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xh6 xh6Var = new xh6(textView, nm.M(90.0f), 0, uleVar);
        xh6Var.a(yle.q1(0.21f, textView.getPaint().getColor()), yle.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? fj6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fj6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? fj6.H(',', "Gift2Availability2ValueNone", i3) : fj6.K("Gift2Availability4Value", i2, ',', fj6.E(i3, ',')));
                return;
            }
        }
        final h7b v = h7b.v(i, false);
        final long j = starGift.id;
        final fq9 fq9Var = new fq9(textView, (byte) 16);
        final boolean[] zArr = {false};
        final ax7[] ax7VarArr = new ax7[1];
        ax7VarArr[0] = new ax7() { // from class: s6b
            @Override // ax7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                h7b h7bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ex7.L3) || (G = (h7bVar = h7b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ex7.f(h7bVar.a).n(ax7VarArr[0], i6);
                fq9Var.a(G);
            }
        };
        int i4 = v.a;
        ex7 f = ex7.f(i4);
        ax7 ax7Var = ax7VarArr[0];
        int i5 = ex7.L3;
        f.a(ax7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ex7.f(i4).n(ax7VarArr[0], i5);
            fq9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new o8b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(fj6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fj6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fj6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fj6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + nm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fj6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) fj6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fj6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131744504, null));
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
        return (j < 0 ? "-" : "").concat(fj6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return fj6.M0(2131744352, null);
        }
        if (starsTransaction.posts_search) {
            return fj6.M0(2131744356, null);
        }
        if (starsTransaction.premium_gift) {
            return fj6.M0(2131744355, null);
        }
        if (starsTransaction.phonegroup_message) {
            return fj6.M0(starsTransaction.reaction ? 2131744364 : 2131744365, null);
        }
        if (starsTransaction.paid_message) {
            return fj6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return fj6.M0(2131744379, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return fj6.M0(2131744624, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return fj6.a0(null, null, 2131744581, dc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return fj6.M0(2131749796, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return fj6.M0(z3 ? 2131749795 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return fj6.M0(z3 ? 2131749798 : starsAmount.amount > 0 ? 2131749797 : starsTransaction.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return fj6.M0(2131744583, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return fj6.M0(2131744513, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return fj6.M0(faf.D(mk7.w1(i).b2(Long.valueOf(gj3.n(starsTransaction.sent_by)))) ? 2131744521 : 2131744522, null);
            }
            return fj6.M0(2131744522, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = gj3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = t9f.w0;
            if (n >= 0) {
                return faf.r(mk7.w1(i5).b2(Long.valueOf(n)));
            }
            bxb O0 = mk7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        ntc ntcVar = starsTransaction.peer;
        if (!(ntcVar instanceof stc)) {
            return ntcVar instanceof utc ? fj6.M0(2131744381, null) : ntcVar instanceof qtc ? fj6.M0(2131744382, null) : fj6.M0(2131744343, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744371;
                return fj6.M0(i2, null);
            }
        }
        i2 = 2131744341;
        return fj6.M0(i2, null);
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
        to2 to2Var = new to2(R.drawable.diamond, 0);
        to2Var.d = false;
        to2Var.r = 0.0f;
        to2Var.s = f2;
        to2Var.K = f3;
        to2Var.L = f;
        to2Var.M = f;
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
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

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, to2[] to2VarArr) {
        return g1(false, charSequence, f, to2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, to2[] to2VarArr) {
        return g1(z, charSequence, f, to2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, to2[] to2VarArr, float f2, float f3, float f4) {
        to2 to2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (to2VarArr == null || (to2Var = to2VarArr[0]) == null) {
            to2Var = new to2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (to2VarArr != null) {
                to2VarArr[0] = to2Var;
            }
        }
        to2Var.r = f2;
        to2Var.s = f3;
        to2Var.K = f4;
        if (z) {
            to2Var.d = false;
            float f5 = f * 0.2f;
            to2Var.L = f5;
            to2Var.M = f5;
        } else {
            to2Var.L = f;
            to2Var.M = f;
        }
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, to2[] to2VarArr) {
        to2 to2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (to2VarArr == null || (to2Var = to2VarArr[0]) == null) {
            to2Var = new to2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            to2Var.L = f;
            to2Var.M = f;
        }
        if (z) {
            to2Var.d = false;
        }
        if (to2VarArr != null) {
            to2VarArr[0] = to2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, to2[] to2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, to2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, to2[] to2VarArr) {
        int i;
        String str;
        to2 to2Var;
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
        if (to2VarArr != null) {
            to2Var = to2VarArr[0];
            if (to2Var == null) {
                if (to2VarArr.length > 0) {
                    to2Var = new to2(i, 0);
                    to2VarArr[0] = to2Var;
                }
            }
            to2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            to2Var.L = f;
            to2Var.M = f;
            spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
            nm.N2(spannableStringBuilder, "⭐", "⭐️");
            nm.N2(spannableStringBuilder, "⭐", "⭐ ");
            nm.N2(spannableStringBuilder, spannableString, "⭐");
            nm.N2(spannableStringBuilder, "XTR", "XTR ");
            nm.N2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        to2Var = new to2(i, 0);
        to2Var.d = false;
        if (z) {
        }
        to2Var.L = f;
        to2Var.M = f;
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static d8b k1(cg0 cg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final nn3 nn3Var = new nn3(z, i, str, imageReceiver, new boolean[1]);
        nn3Var.run();
        final byte b2 = 0;
        return new d8b(ex7.f(i).h(cg0Var, z ? ex7.a3 : ex7.Z2, new ubf() { // from class: c8b
            @Override // ubf
            public final void a(Object obj) {
                byte b3 = b2;
                nn3 nn3Var2 = nn3Var;
                switch (b3) {
                    case 0:
                        nn3Var2.run();
                        break;
                    default:
                        nn3Var2.run();
                        break;
                }
            }
        }), ex7.f(i).h(cg0Var, ex7.A0, new ubf() { // from class: c8b
            @Override // ubf
            public final void a(Object obj) {
                byte b3 = b;
                nn3 nn3Var2 = nn3Var;
                switch (b3) {
                    case 0:
                        nn3Var2.run();
                        break;
                    default:
                        nn3Var2.run();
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
        TLRPC.PhotoSize y = pg4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(au5.b(document), sh4.o(i, i, "_"), au5.c(y, document), sh4.o(i, i, "_"), bt3.d(document.thumbs, yle.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static d8b o1(cg0 cg0Var, ImageReceiver imageReceiver, int i) {
        return k1(cg0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(cg0 cg0Var, ImageReceiver imageReceiver, long j) {
        k1(cg0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, ule uleVar) {
        int i2;
        if (context == null) {
            return;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(0, nm.M(20.0f), 0, nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, euh.t(-1, ex7.f2, 7, 0, 0, 0, 10));
        r8b r8bVar = new r8b(context, 70, 0);
        frameLayout.addView(r8bVar, euh.c(-1.0f, -1));
        ly4 ly4Var = new ly4(context, 1, 2);
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        ly4Var.setStarParticlesView(r8bVar);
        frameLayout.addView(ly4Var, euh.d(ex7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ly4Var.setPaused(false);
        TextView textView = new TextView(context);
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        dz0[] dz0VarArr = new dz0[1];
        textView.setText(fj6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = y69.l(j2, textView, euh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(yle.Z(nm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(nm.M(4.0f), 0, nm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(nm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fj6.H(' ', "BoostingBoostsCount", i3)));
        to2 to2Var = new to2(R.drawable.mini_boost_badge, 2);
        float M = nm.M(0.66f);
        to2Var.r = 0.0f;
        to2Var.s = M;
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, euh.t(-2, 20, 17, 20, 4, 20, 4));
        jhe jheVar = new jhe(context, uleVar);
        jheVar.o(fj6.M0(2131753582, null), i, j, new p7b(dz0VarArr, j, (byte) 6));
        jheVar.g(fj6.M0(2131753581, null), fj6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fj6.M0(2131753570, null);
            String M02 = fj6.M0(2131753569, null);
            i2 = 1;
            l3a l3aVar = new l3a((Object) dz0VarArr, j, (Object) boost, (byte) 4);
            dz0VarArr = dz0VarArr;
            jheVar.j(M0, M02, l3aVar);
        } else {
            i2 = 1;
        }
        String M03 = fj6.M0(2131753617, null);
        String format = fj6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fj6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        jheVar.g(M03, fj6.a0(null, null, 2131742094, objArr), null, null);
        String M04 = fj6.M0(2131753562, null);
        String format3 = fj6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fj6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        jheVar.g(M04, fj6.a0(null, null, 2131742094, objArr2), null, null);
        j2.addView(jheVar, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        od6 od6Var = new od6(context, uleVar);
        ane.X(od6Var, yle.t6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setTextSize(i2, 14.0f);
        od6Var.setText(nm.S2(fj6.M0(2131744346, null), -1, 0, new rh1(context, b), null));
        od6Var.setGravity(17);
        j2.addView(od6Var, euh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.i(fj6.M0(2131747363, null), false, true);
        w61Var.setOnClickListener(new g5(dz0VarArr, (byte) 5));
        j2.addView(w61Var, euh.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!nm.S1() && !nm.w1(T)) {
            dz0VarArr[0].U(T);
        }
        ly4Var.setPaused(false);
        dz0VarArr[0].show();
        dz0VarArr[0].m(new qwa((Object) ly4Var, (byte) 12));
    }

    public static eea r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, nbf nbfVar, ule uleVar) {
        vk vkVar = vk.a;
        eea eeaVar = new eea(context, uleVar, i, tL_starGiftUnique == null ? uk.h(mk7.w1(i).r4.o.f(), vkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(vk.b) : tL_starGiftUnique.getResellAmount(vkVar), new yn9(nbfVar, r8, (byte) 20));
        eea[] eeaVarArr = {eeaVar};
        eeaVar.show();
        return eeaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final nbf nbfVar, ule uleVar) {
        dz0[] dz0VarArr;
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        w61 w61Var = null;
        textView.setText(fj6.M0(2131747264, null));
        textView.setTextSize(1, 20.0f);
        int i = yle.A6;
        ane.X(textView, i, uleVar);
        linearLayout.addView(textView, euh.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        w48 w48Var = new w48(context, uleVar);
        w48Var.setForceForceUseCenter(true);
        w48Var.setText(fj6.M0(2131747265, null));
        w48Var.setLeftPadding(nm.M(36.0f));
        ane.X(editTextBoldCursor, i, uleVar);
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
        ane.C(editTextBoldCursor, yle.fg, uleVar);
        ane.l(editTextBoldCursor, 36, yle.gg, uleVar);
        editTextBoldCursor.setGravity(fj6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(w48Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, euh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, euh.p(-1, -2, 1.0f, ex7.D1));
        w48Var.e(editTextBoldCursor);
        w48Var.addView(linearLayout2, euh.e(-1, -2, 48));
        linearLayout.addView(w48Var, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        ane.X(textView2, yle.u6, null);
        w48Var.addView(textView2, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        od6 od6Var = new od6(context, null);
        od6Var.setText(nm.I2(nm.S2(fj6.M0(2131747267, null), -1, 0, new rh1(context, (byte) 18), null), true));
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.t6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        linearLayout.addView(od6Var, euh.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final w61 h2 = mob.h(24, uleVar, context, true);
        h2.i(fj6.M0(j > 0 ? 2131747263 : 2131747269, null), false, true);
        linearLayout.addView(h2, euh.o(-1, 48));
        if (j > 0 && z) {
            w61 h3 = mob.h(24, uleVar, context, false);
            h3.i(fj6.M0(2131747268, null), false, false);
            linearLayout.addView(h3, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            w61Var = h3;
        }
        h.Q = linearLayout;
        final dz0[] dz0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new p8b(editTextBoldCursor, w48Var, j, z, h2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: v7b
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
                nbfVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new y7b(editTextBoldCursor2, dz0VarArr2, (byte) 1));
                return true;
            }
        });
        w7b w7bVar = new w7b(zArr, nbfVar, editTextBoldCursor, h2, dz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        h2.setOnClickListener(w7bVar);
        if (w61Var != null) {
            w61 w61Var2 = w61Var;
            w7b w7bVar2 = new w7b(zArr, nbfVar, w61Var2, editTextBoldCursor2, dz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            dz0VarArr = dz0VarArr2;
            w61Var2.setOnClickListener(w7bVar2);
        } else {
            dz0VarArr = dz0VarArr2;
        }
        dz0VarArr[0].D();
        dz0VarArr[0].setOnDismissListener(new bj4(editTextBoldCursor2, (byte) 3));
        dz0VarArr[0].show();
        e R = LaunchActivity.R();
        nm.i3(new y7b(dz0VarArr, editTextBoldCursor2), R instanceof yv1 ? ((yv1) R).pa() : false ? 200L : 80L);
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
    public static dz0 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final ule uleVar) {
        boolean z2;
        dz0 dz0Var;
        dz0[] dz0VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        ule uleVar2;
        ukc ukcVar;
        long j3;
        au5 au5Var;
        au5 c;
        int i3;
        final dz0[] dz0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        ule uleVar3;
        ViewGroup viewGroup;
        dz0[] dz0VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final dz0[] dz0VarArr4;
        jhe jheVar;
        jhe jheVar2;
        jhe jheVar3;
        jhe jheVar4;
        jhe jheVar5;
        jhe jheVar6;
        ntc ntcVar;
        boolean z5;
        TL_stars.StarGift starGift2;
        ?? r3;
        e T;
        bxb O0;
        CharSequence charSequence2;
        int i6;
        int i7;
        au5 au5Var2;
        au5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        jhe jheVar7;
        dz0[] dz0VarArr5;
        final int i8;
        final dz0[] dz0VarArr6;
        int i9;
        long j4;
        jhe jheVar8;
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
        dz0 dz0Var2 = new dz0(uleVar, context, false, false);
        dz0Var2.D();
        dz0[] dz0VarArr7 = new dz0[1];
        final LinearLayout j6 = y69.j(context, 1);
        j6.setPadding(0, nm.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, nm.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                jsc jscVar = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
                psc pscVar = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
                an anVar = new an(nm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                dz0VarArr = dz0VarArr7;
                dz0Var = dz0Var2;
                i8b i8bVar = new i8b(context, matrix, radialGradient, paint, anVar);
                anVar.l(i8bVar);
                anVar.i(pscVar.document, false);
                i8bVar.setOrientation(1);
                cg0 cg0Var = new cg0(context);
                n1(cg0Var.getImageReceiver(), starsTransaction.stargift, ex7.p2);
                i8bVar.addView(cg0Var, euh.t(ex7.p2, ex7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    u0i.a(cg0Var);
                    cg0Var.setOnClickListener(new yf((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = s3i.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                i8bVar.addView(b, euh.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = s3i.b(context, 13.0f, 0, false, null);
                b2.setTextColor(jscVar.text_color | (-16777216));
                b2.setText(fj6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                i8bVar.addView(b2, euh.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = s3i.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b3, fj6.L0(2131744450));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b3, fj6.L0(2131744530));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b3, fj6.L0(2131744473));
                }
                b3.setText(spannableStringBuilder);
                i8bVar.addView(b3, euh.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(i8bVar, euh.o(-1, -2));
                uleVar2 = uleVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                str = "";
                z3 = z9;
                dz0VarArr2 = dz0VarArr;
                jhe jheVar9 = new jhe(context2, uleVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            s61 s61Var = (s61) ((ghe) jheVar9.e(fj6.L0(2131744640), fj6.L0(2131744647)).getChildAt(1)).getChildAt(0);
                            z9c z9cVar = new z9c();
                            z9cVar.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            h7b.t(i).J(z9cVar, new wq2((Object) s61Var, i, (Object) context4, (Object) uleVar2, (byte) 9));
                        }
                        ntc ntcVar2 = starsTransaction5.peer;
                        if (ntcVar2 instanceof otc) {
                            long n = gj3.n(((otc) ntcVar2).peer);
                            jheVar9.o(fj6.L0(2131744630), i, n, new p7b(dz0VarArr2, n, (byte) 5));
                            uleVar3 = uleVar;
                            jheVar2 = jheVar9;
                            i5 = i;
                            dz0VarArr3 = dz0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            uleVar3 = uleVar;
                            jheVar6 = jheVar9;
                            dz0VarArr3 = dz0VarArr2;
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
                                i9 = 2131750071;
                            } else {
                                String L02 = fj6.L0(2131750070);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750071;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                jheVar9.j(L02, sb.toString(), new n19((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = t9f.h(i).e();
                            long n2 = gj3.n(((otc) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        jheVar9.e(fj6.L0(starsTransaction6.refund ? 2131744642 : 2131744644), fj6.L0(2131744647));
                                    } else {
                                        jheVar9.e(fj6.L0(starsTransaction6.refund ? 2131744644 : 2131744642), fj6.L0(2131744647));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    jheVar9.e(fj6.L0(2131744643), fj6.L0(2131744647));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    jheVar9.e(fj6.L0(2131744641), fj6.L0(2131744647));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                jheVar9.e(fj6.L0(starsTransaction6.refund ? 2131744642 : 2131744646), fj6.L0(2131744647));
                                j4 = n2;
                                n2 = e;
                            } else {
                                jheVar9.e(fj6.L0(starsTransaction6.refund ? 2131744645 : 2131744642), fj6.L0(2131744647));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                dz0VarArr4 = dz0VarArr2;
                                final byte b4 = 0;
                                uleVar3 = uleVar;
                                jheVar8 = jheVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                jheVar8.o(fj6.L0(i9), i, j7, new Runnable() { // from class: u7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        dz0[] dz0VarArr8 = dz0VarArr4;
                                        switch (b5) {
                                            case 0:
                                                dz0VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle k = zt6.k(j9, "user_id");
                                                    if (j9 == j8) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                dz0VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle k2 = zt6.k(j9, "user_id");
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
                                uleVar3 = uleVar;
                                jheVar8 = jheVar9;
                                viewGroup = linearLayout;
                                dz0VarArr4 = dz0VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final dz0[] dz0VarArr8 = dz0VarArr4;
                                jheVar8.o(fj6.L0(2131749802), i, j9, new Runnable() { // from class: u7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        dz0[] dz0VarArr82 = dz0VarArr8;
                                        switch (b52) {
                                            case 0:
                                                dz0VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle k = zt6.k(j92, "user_id");
                                                    if (j92 == j82) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                dz0VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle k2 = zt6.k(j92, "user_id");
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
                            jhe jheVar10 = jheVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    to2[] to2VarArr = new to2[1];
                                    jheVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), to2VarArr), fj6.L0(2131744370));
                                    to2 to2Var = to2VarArr[0];
                                    if (to2Var != null) {
                                        to2Var.y = yle.u0(yle.xi, uleVar3);
                                    }
                                } else {
                                    jheVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fj6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), fj6.L0(2131744370));
                                }
                            }
                            i5 = i;
                            jheVar5 = jheVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            dz0VarArr3 = dz0VarArr4;
                            jheVar2 = jheVar5;
                        } else {
                            uleVar3 = uleVar;
                            viewGroup = linearLayout;
                            final dz0[] dz0VarArr9 = dz0VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                jheVar6 = jheVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                dz0VarArr3 = dz0VarArr9;
                            } else {
                                long e2 = j == 0 ? t9f.h(i).e() : j;
                                final long n3 = gj3.n(starsTransaction6.peer.peer);
                                k2d b22 = mk7.w1(i).b2(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = fj6.L0(2131744628);
                                        Runnable o7bVar = new o7b(dz0VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (b22 == null || faf.z(b22) || faf.b(n3)) ? null : fj6.L0(2131750162);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: m7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                dz0[] dz0VarArr10 = dz0VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        dz0 dz0Var3 = dz0VarArr10[0];
                                                        Objects.requireNonNull(dz0Var3);
                                                        new x45(context5, i8, n3, null, new fq9(dz0Var3, (byte) 15)).show();
                                                        break;
                                                    default:
                                                        dz0 dz0Var4 = dz0VarArr10[0];
                                                        Objects.requireNonNull(dz0Var4);
                                                        new x45(context5, i8, n3, null, new fq9(dz0Var4, (byte) 15)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        jheVar7 = jheVar9;
                                        dz0VarArr6 = dz0VarArr9;
                                        jheVar7.n(L03, i8, n3, o7bVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        jheVar7 = jheVar9;
                                        dz0VarArr6 = dz0VarArr9;
                                    }
                                    final byte b7 = 0;
                                    jheVar7.o(fj6.L0(2131744627), i8, e2, new Runnable() { // from class: n7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            dz0[] dz0VarArr10 = dz0VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    dz0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", t9f.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    dz0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", t9f.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    dz0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", t9f.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    dz0VarArr5 = dz0VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        jheVar9.o(fj6.L0(2131744628), i, j10, new Runnable() { // from class: n7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                dz0[] dz0VarArr10 = dz0VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        dz0VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", t9f.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        dz0VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", t9f.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        dz0VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", t9f.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = fj6.L0(2131744627);
                                    Runnable o7bVar2 = new o7b(dz0VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (b22 == null || faf.z(b22) || faf.b(n3)) ? null : fj6.L0(2131750162);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: m7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            dz0[] dz0VarArr10 = dz0VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    dz0 dz0Var3 = dz0VarArr10[0];
                                                    Objects.requireNonNull(dz0Var3);
                                                    new x45(context, i, n3, null, new fq9(dz0Var3, (byte) 15)).show();
                                                    break;
                                                default:
                                                    dz0 dz0Var4 = dz0VarArr10[0];
                                                    Objects.requireNonNull(dz0Var4);
                                                    new x45(context, i, n3, null, new fq9(dz0Var4, (byte) 15)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    jheVar7 = jheVar9;
                                    dz0VarArr5 = dz0VarArr9;
                                    jheVar7.n(L05, i, n3, o7bVar2, L06, runnable2);
                                }
                                jheVar4 = jheVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                dz0VarArr3 = dz0VarArr5;
                                context3 = context;
                                jheVar = jheVar4;
                                i5 = i;
                                jheVar2 = jheVar;
                            }
                        }
                    }
                    context3 = context;
                    jheVar2 = jheVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    uleVar3 = uleVar2;
                    viewGroup = linearLayout;
                    ntc ntcVar3 = starsTransaction7.peer;
                    if (ntcVar3 instanceof otc) {
                        final long n4 = gj3.n(ntcVar3.peer);
                        if (starsTransaction7.paid_message) {
                            jheVar9.o(fj6.L0(positive ? 2131750071 : 2131749802), i, n4, new p7b(dz0VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                jheVar9.e(j1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fj6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), fj6.L0(2131744370));
                            }
                            jheVar3 = jheVar9;
                            dz0VarArr3 = dz0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = gj3.n(starsTransaction7.starref_peer);
                            jheVar9.j(fj6.L0(2131744650), fj6.L0(2131744649), new p7b(dz0VarArr2, j, (byte) 1));
                            jheVar9.o(fj6.L0(2131744653), i, n5, new p7b(dz0VarArr2, n5, (byte) 2));
                            jheVar9.o(fj6.L0(2131744648), i, n4, new p7b(dz0VarArr2, n4, (byte) 3));
                            jhe jheVar11 = jheVar9;
                            jheVar11.e(dc.R0(starsTransaction7.starref_commission_permille), fj6.L0(2131744652));
                            i5 = i;
                            dz0VarArr3 = dz0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            jheVar6 = jheVar11;
                            context3 = context;
                            jheVar2 = jheVar6;
                        } else {
                            jhe jheVar12 = jheVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                jheVar12.j(fj6.L0(2131744650), fj6.L0(2131744649), new ce2(i, context, j, n4, dz0VarArr2, uleVar3, (byte) 7));
                                jheVar12.o(fj6.L0(2131744651), i, n4, new p7b(dz0VarArr2, n4, (byte) 4));
                                dz0VarArr3 = dz0VarArr2;
                                jheVar3 = jheVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    jheVar12.o(fj6.L0(2131744628), i, n4, new o7b(dz0VarArr2, starsTransaction7, n4, (byte) 1));
                                    jheVar12.o(fj6.L0(2131744627), i, t9f.h(i).e(), new Runnable() { // from class: n7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            dz0[] dz0VarArr10 = dz0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    dz0VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", t9f.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    dz0VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", t9f.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    dz0VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", t9f.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    dz0[] dz0VarArr10 = dz0VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    jheVar12.j(fj6.L0(2131744626), fj6.L0(2131744625), new o7b(dz0VarArr10, starsTransaction, n4, (byte) 2));
                                    jheVar12.e(R0(starsTransaction3.amount), fj6.L0(2131744629));
                                    context3 = context;
                                    i5 = i;
                                    jheVar2 = jheVar12;
                                    dz0VarArr3 = dz0VarArr10;
                                } else {
                                    final dz0[] dz0VarArr11 = dz0VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        dz0VarArr4 = dz0VarArr11;
                                        jhe jheVar13 = jheVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b11 = 1;
                                            jheVar13.o(fj6.L0(2131749802), i, n4, new Runnable() { // from class: r7b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    dz0[] dz0VarArr12 = dz0VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            jheVar13.e(fj6.I(starsTransaction3.premium_gift_months, "Months"), fj6.L0(2131744354));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b12 = 2;
                                            dz0VarArr3 = dz0VarArr4;
                                            context3 = context;
                                            jheVar13.o(fj6.L0(2131744353), i, n4, new Runnable() { // from class: r7b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    dz0[] dz0VarArr12 = dz0VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            dz0VarArr12[0].dismiss();
                                                            if (!faf.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yv1.ra(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                f21.u(context6, fj6.M0(2131744344, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            jheVar2 = jheVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        jheVar5 = jheVar13;
                                        dz0VarArr3 = dz0VarArr4;
                                        jheVar2 = jheVar5;
                                    } else {
                                        final byte b13 = 0;
                                        jheVar12.o(fj6.L0(2131744582), i, n4, new Runnable() { // from class: r7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                dz0[] dz0VarArr12 = dz0VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        dz0VarArr12[0].dismiss();
                                                        if (!faf.C(j11)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(yv1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            f21.u(context6, fj6.M0(2131744344, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        dz0VarArr12[0].dismiss();
                                                        if (!faf.C(j11)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(yv1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            f21.u(context6, fj6.M0(2131744344, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        dz0VarArr12[0].dismiss();
                                                        if (!faf.C(j11)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(yv1.ra(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            f21.u(context6, fj6.M0(2131744344, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        jheVar = jheVar12;
                                        dz0VarArr3 = dz0VarArr11;
                                        i5 = i;
                                        jheVar2 = jheVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        jheVar4 = jheVar3;
                        context3 = context;
                        jheVar = jheVar4;
                        i5 = i;
                        jheVar2 = jheVar;
                    } else {
                        jhe jheVar14 = jheVar9;
                        dz0VarArr3 = dz0VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (ntcVar3 instanceof stc) {
                            if (starsTransaction3.gift) {
                                od6 od6Var = new od6(context3, uleVar3);
                                od6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                                od6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = yle.Rc;
                                ane.X(od6Var, i13, uleVar3);
                                ane.G(od6Var, i13, uleVar3);
                                od6Var.setTextSize(1, 14.0f);
                                od6Var.setSingleLine(true);
                                od6Var.setDisablePaddingsOffsetY(true);
                                fe0 fe0Var = new fe0(24.0f, i5, od6Var);
                                String L07 = fj6.L0(z6 ? 2131744348 : 2131744345);
                                wo2 a = f9b.a(24, "fragment");
                                int M = nm.M(16.0f);
                                int M2 = nm.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                fe0Var.b.e0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(fe0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new k8b(dz0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                od6Var.setText(spannableStringBuilder2);
                                jheVar14.m(od6Var, fj6.L0(2131744353));
                                jheVar2 = jheVar14;
                            } else {
                                jheVar14.e(fj6.L0(2131750439), fj6.L0(2131744351));
                                jheVar2 = jheVar14;
                            }
                        } else if (ntcVar3 instanceof rtc) {
                            jheVar14.e(fj6.L0(2131754184), fj6.L0(2131744351));
                            jheVar2 = jheVar14;
                        } else if (ntcVar3 instanceof ttc) {
                            jheVar14.e(fj6.L0(2131746750), fj6.L0(2131744351));
                            jheVar2 = jheVar14;
                        } else {
                            jheVar2 = jheVar14;
                            if (ntcVar3 instanceof utc) {
                                jheVar14.e(fj6.L0(2131744381), fj6.L0(2131744351));
                                jheVar2 = jheVar14;
                            }
                        }
                    }
                }
                ntcVar = starsTransaction3.peer;
                if ((ntcVar instanceof otc) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = gj3.n(ntcVar.peer);
                    if (z) {
                        n6 = j;
                    }
                    O0 = mk7.w1(i5).O0(Long.valueOf(-n6));
                    if (O0 != null) {
                        od6 od6Var2 = new od6(context3, uleVar3);
                        od6Var2.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                        od6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = yle.Rc;
                        ane.X(od6Var2, i14, uleVar3);
                        ane.G(od6Var2, i14, uleVar3);
                        od6Var2.setTextSize(1, 14.0f);
                        od6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList a2 = imd.a(starsTransaction3.extended_media);
                            int size = a2.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj = a2.get(i16);
                                int i17 = i16 + 1;
                                ArrayList arrayList = a2;
                                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) obj;
                                z5 = z6;
                                int i18 = size;
                                iu5 iu5Var = new iu5(24.0f, i5, od6Var2);
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        au5Var2 = null;
                                        if (au5Var2 == null) {
                                            iu5Var.a(6.0f);
                                            iu5Var.b.b0(au5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(iu5Var, 0, spannableString.length(), 33);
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
                                        a2 = arrayList;
                                    } else {
                                        c2 = au5.c(pg4.x(nm.M(24.0f), messageMedia.document.thumbs, true), messageMedia.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    c2 = au5.i(pg4.x(nm.M(24.0f), messageMedia.photo.sizes, true), messageMedia.photo);
                                }
                                au5Var2 = c2;
                                if (au5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = qe2.K(O0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            zt6.x(sb2, mk7.w1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        o7b o7bVar3 = new o7b(dz0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new l8b(o7bVar3), length, spannableStringBuilder3.length(), 33);
                        od6Var2.setSingleLine(true);
                        od6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        od6Var2.setText(spannableStringBuilder3);
                        od6Var2.setOnClickListener(new yka(o7bVar3, (byte) 13));
                        jheVar2.m(od6Var2, fj6.L0(starsTransaction3.reaction ? 2131744362 : 2131744363));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = fj6.L0(2131744368);
                            String str3 = starsTransaction3.id;
                            jheVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new o1b((Object) dz0VarArr3, (Object) uleVar3, (byte) 18));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            jheVar2.e(fj6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fj6.L0(2131744374));
                        }
                        jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fj6.L0(2131744380));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                K0(jheVar2, i5, starGift2, uleVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                jheVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(jheVar2, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), fj6.L0(2131744349));
                        }
                        if (!z5) {
                            od6 od6Var3 = new od6(context3, uleVar3);
                            ane.X(od6Var3, yle.t6, uleVar3);
                            ane.G(od6Var3, yle.Rc, uleVar3);
                            od6Var3.setTextSize(1, 14.0f);
                            od6Var3.setText(nm.U2(fj6.L0(2131744346), new rh1(context3, (byte) 16)));
                            od6Var3.setGravity(17);
                            viewGroup3.addView(od6Var3, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        w61 w61Var = new w61(context3, uleVar3);
                        w61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            w61Var.h(fj6.L0(2131744342), false);
                        } else {
                            r3 = 0;
                            w61Var.h(fj6.L0(2131747363), false);
                        }
                        viewGroup3.addView(w61Var, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        dz0 dz0Var3 = dz0Var;
                        dz0Var3.Q = viewGroup3;
                        dz0VarArr3[r3] = dz0Var3;
                        dz0Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            w61Var.setOnClickListener(new rz8(context3, starsTransaction3, (byte) 23));
                        } else {
                            w61Var.setOnClickListener(new g5(dz0VarArr3, (byte) 4));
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
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = fj6.L0(2131744368);
                    String str32 = starsTransaction3.id;
                    jheVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new o1b((Object) dz0VarArr3, (Object) uleVar3, (byte) 18));
                }
                if (starsTransaction3.floodskip) {
                    jheVar2.e(fj6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fj6.L0(2131744374));
                }
                jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fj6.L0(2131744380));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(jheVar2, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                w61 w61Var2 = new w61(context3, uleVar3);
                w61Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(w61Var2, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                dz0 dz0Var32 = dz0Var;
                dz0Var32.Q = viewGroup32;
                dz0VarArr3[r3] = dz0Var32;
                dz0Var32.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                dz0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!nm.S1()) {
                    dz0VarArr3[0].U(T);
                }
                dz0VarArr3[0].show();
                return dz0VarArr3[0];
            }
        }
        z2 = z7;
        dz0Var = dz0Var2;
        dz0VarArr = dz0VarArr7;
        final cg0 cg0Var2 = new cg0(context);
        if (starsTransaction.premium_gift) {
            o1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(cg0Var2, euh.t(ex7.p2, ex7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            wo2 b14 = gja.b(100, "search");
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
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    uleVar2 = uleVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(cg0Var2, cg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(cg0Var2, euh.t(ex7.p2, ex7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    uleVar2 = uleVar;
                    ntc ntcVar4 = starsTransaction2.peer;
                    if (ntcVar4 instanceof otc) {
                        if (starsTransaction2.photo != null) {
                            cg0Var2.setRoundRadius(nm.M(50.0f));
                            z3 = z9;
                            cg0Var2.q(au5.p(wyf.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            cg0Var2.setRoundRadius(nm.M(50.0f));
                            if (z3) {
                                ukcVar = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                sd0 sd0Var = new sd0();
                                str = "";
                                if (j3 < 0) {
                                    k2d b23 = mk7.w1(i2).b2(Long.valueOf(j3));
                                    sd0Var.m(b23);
                                    cg0Var2.g(b23, sd0Var);
                                } else {
                                    bxb O02 = mk7.w1(i2).O0(Long.valueOf(-j3));
                                    sd0Var.k(O02);
                                    cg0Var2.g(O02, sd0Var);
                                }
                            } else {
                                ukcVar = starsTransaction2.peer.peer;
                            }
                            j3 = gj3.n(ukcVar);
                            sd0 sd0Var2 = new sd0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(cg0Var2, euh.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        wo2 b15 = gja.b(100, ntcVar4 instanceof rtc ? "ios" : ntcVar4 instanceof ttc ? "android" : ntcVar4 instanceof utc ? "premiumbot" : ntcVar4 instanceof stc ? "fragment" : ntcVar4 instanceof qtc ? "ads" : ntcVar4 instanceof ptc ? "api" : "?");
                        int M5 = nm.M(40.0f);
                        int M6 = nm.M(40.0f);
                        b15.e = M5;
                        b15.f = M6;
                        cg0Var2.setImageDrawable(b15);
                    }
                } else {
                    cg0Var2.setRoundRadius(nm.M(30.0f));
                    whc whcVar = starsTransaction.extended_media.get(0);
                    TLRPC.MessageMedia messageMedia2 = whcVar instanceof xhc ? ((xhc) whcVar).media : null;
                    if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = au5.i(pg4.x(nm.M(100.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                    } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                        c = au5.c(pg4.x(nm.M(100.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                    } else {
                        au5Var = null;
                        cg0Var2.k(au5Var, "100_100", null, null, null, 0);
                        j6.addView(cg0Var2, euh.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: q7b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z11 ? j : gj3.n(starsTransaction8.peer.peer);
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList a3 = imd.a(starsTransaction8.extended_media);
                                int size2 = a3.size();
                                int i19 = 0;
                                while (i19 < size2) {
                                    Object obj2 = a3.get(i19);
                                    i19++;
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction8.msg_id;
                                    tL_message.dialog_id = n7;
                                    hlc hlcVar = new hlc();
                                    tL_message.from_id = hlcVar;
                                    long j11 = -n7;
                                    hlcVar.channel_id = j11;
                                    hlc hlcVar2 = new hlc();
                                    tL_message.peer_id = hlcVar2;
                                    hlcVar2.channel_id = j11;
                                    tL_message.date = starsTransaction8.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = (TLRPC.MessageMedia) obj2;
                                    tL_message.noforwards = true;
                                    arrayList2.add(new dc7(i, tL_message, false, false));
                                }
                                if (arrayList2.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.s0().U1(null, LaunchActivity.R(), uleVar);
                                PhotoViewer.s0().o1(arrayList2, 0, n7, 0L, 0L, new j8b(cg0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        uleVar2 = uleVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        cg0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    au5Var = c;
                    cg0Var2.k(au5Var, "100_100", null, null, null, 0);
                    j6.addView(cg0Var2, euh.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: q7b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z11 ? j : gj3.n(starsTransaction8.peer.peer);
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList a3 = imd.a(starsTransaction8.extended_media);
                            int size2 = a3.size();
                            int i19 = 0;
                            while (i19 < size2) {
                                Object obj2 = a3.get(i19);
                                i19++;
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction8.msg_id;
                                tL_message.dialog_id = n7;
                                hlc hlcVar = new hlc();
                                tL_message.from_id = hlcVar;
                                long j11 = -n7;
                                hlcVar.channel_id = j11;
                                hlc hlcVar2 = new hlc();
                                tL_message.peer_id = hlcVar2;
                                hlcVar2.channel_id = j11;
                                tL_message.date = starsTransaction8.date;
                                tL_message.flags |= 512;
                                tL_message.media = (TLRPC.MessageMedia) obj2;
                                tL_message.noforwards = true;
                                arrayList2.add(new dc7(i, tL_message, false, false));
                            }
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            PhotoViewer.s0().U1(null, LaunchActivity.R(), uleVar);
                            PhotoViewer.s0().o1(arrayList2, 0, n7, 0L, 0L, new j8b(cg0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    uleVar2 = uleVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    cg0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = yle.d5;
                sh4.w(textView, i3, uleVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z4, starsTransaction2));
                TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(nm.o());
                l.setGravity(17);
                ane.X(l, !positive ? yle.dk : yle.fk, uleVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                l.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, l, fj6.L0(2131744450));
                } else if (starsTransaction2.failed) {
                    ane.X(l, yle.fk, uleVar2);
                    L0(spannableStringBuilder4, l, fj6.L0(2131744530));
                } else if (starsTransaction2.pending) {
                    ane.X(l, yle.hk, uleVar2);
                    L0(spannableStringBuilder4, l, fj6.L0(2131744473));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, euh.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    od6 od6Var4 = new od6(context2);
                    ane.X(od6Var4, i3, uleVar2);
                    od6Var4.setTextSize(1, 14.0f);
                    od6Var4.setGravity(17);
                    ane.G(od6Var4, yle.Rc, uleVar2);
                    od6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) nm.X2(fj6.Z(2131744360, dc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == t9f.h(i2).e() || qe2.w(2, mk7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) nm.I2(nm.U2(fj6.L0(2131744359).replace(' ', (char) 160), new bo0(j2, i2, (byte) 3)), true));
                    }
                    od6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(od6Var4, euh.t(-1, -2, 17, 36, 0, 36, 4));
                    dz0VarArr2 = dz0VarArr;
                    jhe jheVar92 = new jhe(context2, uleVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift == null) {
                    }
                    ntcVar = starsTransaction3.peer;
                    if (ntcVar instanceof otc) {
                    }
                    z5 = z6;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fj6.L0(2131744380));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(jheVar2, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    w61 w61Var22 = new w61(context3, uleVar3);
                    w61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(w61Var22, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    dz0 dz0Var322 = dz0Var;
                    dz0Var322.Q = viewGroup322;
                    dz0VarArr3[r3] = dz0Var322;
                    dz0Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    dz0VarArr3[0].D();
                    T = LaunchActivity.T();
                    if (!nm.S1()) {
                    }
                    dz0VarArr3[0].show();
                    return dz0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    k2d b24 = starsTransaction2.sent_by == null ? null : mk7.w1(i2).b2(Long.valueOf(gj3.n(starsTransaction2.sent_by)));
                    k2d b25 = starsTransaction2.sent_by == null ? null : mk7.w1(i2).b2(Long.valueOf(gj3.n(starsTransaction2.received_by)));
                    boolean D = faf.D(b24);
                    if (D) {
                        ane.X(l, yle.A6, uleVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        l.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    od6 od6Var5 = new od6(context2);
                    ane.X(od6Var5, i3, uleVar2);
                    od6Var5.setTextSize(i4, 16.0f);
                    od6Var5.setGravity(17);
                    ane.G(od6Var5, yle.Rc, uleVar2);
                    od6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = faf.l(b25);
                        L0 = fj6.Z(2131754624, objArr);
                    } else {
                        L0 = fj6.L0(2131754623);
                    }
                    dz0VarArr2 = dz0VarArr;
                    od6Var5.setText(TextUtils.concat(nm.X2(L0), " ", nm.I2(nm.U2(fj6.L0(2131749279).replace(' ', (char) 160), new t7b(context2, dz0VarArr2)), true)));
                    linearLayout.addView(od6Var5, euh.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    dz0VarArr2 = dz0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        ane.X(textView2, i3, uleVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, euh.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                jhe jheVar922 = new jhe(context2, uleVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                ntcVar = starsTransaction3.peer;
                if (ntcVar instanceof otc) {
                    long n62 = gj3.n(ntcVar.peer);
                    if (z) {
                    }
                    O0 = mk7.w1(i5).O0(Long.valueOf(-n62));
                    if (O0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fj6.L0(2131744380));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(jheVar2, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                w61 w61Var222 = new w61(context3, uleVar3);
                w61Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(w61Var222, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                dz0 dz0Var3222 = dz0Var;
                dz0Var3222.Q = viewGroup3222;
                dz0VarArr3[r3] = dz0Var3222;
                dz0Var3222.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                dz0VarArr3[0].D();
                T = LaunchActivity.T();
                if (!nm.S1()) {
                }
                dz0VarArr3[0].show();
                return dz0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                cg0Var2.setImageDrawable(new j4b(cg0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(cg0Var2, euh.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(cg0Var2.getImageReceiver(), starsTransaction.stargift, ex7.p2);
                j6.addView(cg0Var2, euh.t(ex7.p2, ex7.p2, 17, 0, -8, 0, 10));
            }
        }
        uleVar2 = uleVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = yle.d5;
        sh4.w(textView3, i3, uleVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z4, starsTransaction2));
        TextView l2 = y69.l(linearLayout, textView3, euh.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(nm.o());
        l2.setGravity(17);
        ane.X(l2, !positive ? yle.dk : yle.fk, uleVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        l2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!starsTransaction2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, euh.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        dz0VarArr2 = dz0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            ane.X(textView22, i3, uleVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, euh.t(-1, -2, 17, 36, 0, 36, 4));
        }
        jhe jheVar9222 = new jhe(context2, uleVar2);
        starGift = starsTransaction2.stargift;
        if (starGift == null) {
        }
        ntcVar = starsTransaction3.peer;
        if (ntcVar instanceof otc) {
        }
        z5 = z6;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        jheVar2.e(fj6.Z(2131742094, fj6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fj6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fj6.L0(2131744380));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(jheVar2, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        w61 w61Var2222 = new w61(context3, uleVar3);
        w61Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(w61Var2222, euh.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        dz0 dz0Var32222 = dz0Var;
        dz0Var32222.Q = viewGroup32222;
        dz0VarArr3[r3] = dz0Var32222;
        dz0Var32222.U0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        dz0VarArr3[0].D();
        T = LaunchActivity.T();
        if (!nm.S1()) {
        }
        dz0VarArr3[0].show();
        return dz0VarArr3[0];
    }

    public static void u1(Activity activity, int i, int i2, bgc bgcVar, ule uleVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        otc otcVar = new otc();
        starsTransaction.peer = otcVar;
        otcVar.peer = bgcVar.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(bgcVar.total_amount);
        starsTransaction.id = bgcVar.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, uleVar);
    }

    public static void v1(Context context, int i, yhd yhdVar, ule uleVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = yhdVar.title;
        starsTransaction.description = yhdVar.description;
        starsTransaction.photo = yhdVar.photo;
        otc otcVar = new otc();
        starsTransaction.peer = otcVar;
        otcVar.peer = mk7.w1(i).C1(yhdVar.bot_id);
        starsTransaction.date = yhdVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-yhdVar.total_amount);
        starsTransaction.id = yhdVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, uleVar);
    }

    @Override // z85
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

    @Override // z85
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        fua fuaVar = this.Y;
        this.i0 = fuaVar != null && fuaVar.i0;
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.T >= 0) {
            this.U -= ch9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        ch9 ch9Var = this.c;
        if (ch9Var == null || this.Y == null || ch9Var.getLayoutParams() == null) {
            return;
        }
        int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
        int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
        nm.A3(this.c, 0, z, 0, z2);
        ch9 ch9Var2 = this.c;
        int i = -z;
        ch9Var2.setPadding(ch9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, f8f f8fVar) {
        ch9 ch9Var;
        w1("FILL_BEFORE");
        fua fuaVar = this.Y;
        boolean z = fuaVar != null && fuaVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        h7b v = h7b.v(this.currentAccount, false);
        ub ubVar = (ub) super.w0(getParentActivity());
        v6f v6fVar = new v6f(-2);
        v6fVar.c = ubVar;
        arrayList.add(v6fVar);
        arrayList.add(v6f.k(this.m0));
        w61 w61Var = this.v0;
        if (w61Var != null) {
            w61Var.setVisibility(getMessagesController().r4.O2.f ? 0 : 8);
        }
        arrayList.add(v6f.E(null));
        if (getMessagesController().r4.U2.f) {
            arrayList.add(zb.i(-4, getThemedColor(yle.dk), bb2.j0(fj6.M0(2131743181, null)), fj6.M0(2131743182, null)));
            arrayList.add(v6f.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(v6f.v(fj6.M0(2131744623, null)));
            for (int i = 0; i < v.v.size(); i++) {
                itc itcVar = (itc) v.v.get(i);
                int i2 = c9b.b;
                v6f M = v6f.M(c9b.class);
                M.H = itcVar;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(v6f.q(arrayList.size(), 33));
            } else if (!v.y) {
                v6f c = v6f.c(-3, R.drawable.arrow_more, fj6.M0(2131744622, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(v6f.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(v6f.n(this.Z, -2));
            if (z && (ch9Var = this.c) != null) {
                ch9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(v6f.m(this.k0));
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
        v6f G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        bxb bxbVar;
        boolean[] zArr2;
        bxb bxbVar2;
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
            h7b.v(this.currentAccount, false).r();
            a45.c1(true, ml0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            h7b.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (mk7.w1(this.currentAccount).B2()) {
                csg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new bi1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(x8b.class)) {
            if (G.H instanceof mtc) {
                h7b.v(this.currentAccount, false).d(getParentActivity(), (mtc) G.H, new fh7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(c9b.class) && (G.H instanceof itc)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final itc itcVar = (itc) G.H;
            ule resourceProvider = getResourceProvider();
            if (itcVar == null || parentActivity == null) {
                return;
            }
            dz0 j2 = nu8.j(parentActivity, false, 1, resourceProvider);
            dz0[] dz0VarArr2 = new dz0[1];
            LinearLayout m = sh4.m(parentActivity, 1);
            m.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, euh.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            fw0 fw0Var2 = new fw0(zArr3, dz0VarArr2);
            ex7.f(i7).a(fw0Var2, ex7.G3);
            long n = gj3.n(itcVar.peer);
            cg0 cg0Var = new cg0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                k2d b2 = mk7.w1(i7).b2(Long.valueOf(n));
                String r = faf.r(b2);
                boolean v = faf.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                bxbVar = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                bxb O0 = mk7.w1(i7).O0(Long.valueOf(-n));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                bxbVar = O0;
            }
            bxb bxbVar3 = bxbVar;
            if (itcVar.photo != null) {
                cg0Var.setRoundRadius(nm.M(21.0f));
                zArr2 = zArr;
                cg0Var.q(au5.p(wyf.c(itcVar.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                cg0Var.setRoundRadius(nm.M(50.0f));
                sd0 sd0Var = new sd0((ule) null);
                if (i2 < 0) {
                    bxbVar2 = bxbVar3;
                    str2 = str;
                    bxb O02 = mk7.w1(i7).O0(Long.valueOf(-n));
                    sd0Var.o(O02);
                    cg0Var.g(O02, sd0Var);
                    frameLayout.addView(cg0Var, euh.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    ane.x(frameLayout, drawable, yle.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (itcVar.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, euh.e(28, 28, 17));
                        imageView.setTranslationX(nm.M(34.0f));
                        imageView.setTranslationY(nm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, euh.e(28, 28, 17));
                        imageView2.setTranslationX(nm.M(34.0f));
                        imageView2.setTranslationY(nm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    sh4.w(textView, yle.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(itcVar.title)) {
                        textView.setText(itcVar.title);
                    } else {
                        textView.setText(fj6.M0(2131744391, null));
                    }
                    m.addView(textView, euh.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    ane.X(textView2, yle.v6, resourceProvider);
                    jtc jtcVar = itcVar.pricing;
                    i3 = jtcVar.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, fj6.a0(null, null, 2131744403, Long.valueOf(jtcVar.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, fj6.a0(null, null, 2131744403, Long.valueOf(jtcVar.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, euh.t(-1, -2, 17, 20, 0, 20, 4));
                    jhe jheVar = new jhe(parentActivity, resourceProvider);
                    od6 od6Var = new od6(parentActivity, resourceProvider);
                    od6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                    od6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = yle.Rc;
                    ane.X(od6Var, i9, resourceProvider);
                    ane.G(od6Var, i9, resourceProvider);
                    od6Var.setTextSize(1, 14.0f);
                    od6Var.setSingleLine(true);
                    od6Var.setDisablePaddingsOffsetY(true);
                    fe0 fe0Var = new fe0(24.0f, i7, od6Var);
                    if (i2 < 0) {
                        k2d b22 = mk7.w1(i7).b2(Long.valueOf(n));
                        z3 = b22 == null || faf.z(b22);
                        str4 = faf.r(b22);
                        fe0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        bxb O03 = mk7.w1(i7).O0(Long.valueOf(-n));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        fe0Var.b(O03);
                    }
                    String str5 = str4;
                    final bxb bxbVar4 = bxbVar2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new m8b(dz0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    od6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        jheVar.m(od6Var, fj6.M0(i2 < 0 ? 2131744415 : z ? 2131744425 : 2131744430, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(itcVar.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        jheVar.g(fj6.M0(z ? 2131744423 : 2131744428, null), itcVar.title, null, null);
                    }
                    jheVar.g(fj6.M0(2131744396, str3), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date((itcVar.until_date - itcVar.pricing.period) * 1000)), fj6.D0().o0().format(new Date((itcVar.until_date - itcVar.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!itcVar.canceled || itcVar.bot_canceled) {
                        j = n;
                        i4 = 2131744389;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) itcVar.until_date) ? 2131744390 : 2131744388;
                    }
                    jheVar.g(fj6.M0(i4, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(itcVar.until_date * 1000)), fj6.D0().o0().format(new Date(itcVar.until_date * 1000))), null, null);
                    m.addView(jheVar, euh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    od6 od6Var2 = new od6(activity2, resourceProvider);
                    int i10 = yle.t6;
                    ane.X(od6Var2, i10, resourceProvider);
                    ane.G(od6Var2, i9, resourceProvider);
                    od6Var2.setTextSize(1, 14.0f);
                    od6Var2.setText(nm.S2(fj6.M0(2131744346, null), -1, 0, new n9(activity2, (byte) 5), null));
                    od6Var2.setGravity(17);
                    m.addView(od6Var2, euh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < itcVar.until_date) {
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        i5 = i7;
                        od6 od6Var3 = new od6(activity2, resourceProvider);
                        ane.X(od6Var3, i10, resourceProvider);
                        ane.G(od6Var3, i9, resourceProvider);
                        od6Var3.setTextSize(1, 14.0f);
                        od6Var3.setText(fj6.a0(null, null, 2131744405, fj6.u(itcVar.until_date, false)));
                        od6Var3.setSingleLine(false);
                        od6Var3.setMaxLines(4);
                        od6Var3.setGravity(17);
                        m.addView(od6Var3, euh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (itcVar.chat_invite_hash != null || itcVar.invoice_slug != null) {
                            w61 w61Var = new w61(resourceProvider, activity2, true);
                            w61Var.setRoundRadius(24);
                            r5 = 0;
                            w61Var.i(fj6.M0(2131744431, null), false, true);
                            m.addView(w61Var, euh.o(-1, 48));
                            w61Var.setOnClickListener(new m83(w61Var, itcVar, i5, dz0VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = m;
                            dz0VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b8b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ex7.f(i5).n(fw0Var, ex7.G3);
                                }
                            });
                            dz0VarArr[r5].D();
                            T = LaunchActivity.T();
                            if (!nm.S1() && !nm.w1(T)) {
                                dz0VarArr[r5].U(T);
                            }
                            dz0VarArr[r5].show();
                        }
                    } else if (itcVar.can_refulfill) {
                        od6 od6Var4 = new od6(activity2, resourceProvider);
                        ane.X(od6Var4, i10, resourceProvider);
                        ane.G(od6Var4, i9, resourceProvider);
                        od6Var4.setTextSize(1, 14.0f);
                        od6Var4.setText(fj6.a0(null, null, z2 ? 2131744426 : 2131744401, fj6.u(itcVar.until_date, false)));
                        od6Var4.setSingleLine(false);
                        od6Var4.setMaxLines(4);
                        od6Var4.setGravity(17);
                        m.addView(od6Var4, euh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        w61 w61Var2 = new w61(resourceProvider, activity2, true);
                        w61Var2.i(fj6.M0(z2 ? 2131744427 : 2131744402, null), false, true);
                        m.addView(w61Var2, euh.o(-1, 48));
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        z7b z7bVar = new z7b(w61Var2, i7, itcVar, dz0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        w61Var2.setOnClickListener(z7bVar);
                    } else {
                        fw0Var = fw0Var2;
                        dz0VarArr = dz0VarArr2;
                        i5 = i7;
                        if (itcVar.bot_canceled) {
                            od6 od6Var5 = new od6(activity2, resourceProvider);
                            ane.X(od6Var5, yle.fk, resourceProvider);
                            ane.G(od6Var5, i9, resourceProvider);
                            od6Var5.setTextSize(1, 14.0f);
                            od6Var5.setText(fj6.M0(z ? 2131744424 : 2131744429, null));
                            od6Var5.setSingleLine(false);
                            od6Var5.setMaxLines(4);
                            od6Var5.setGravity(17);
                            m.addView(od6Var5, euh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (itcVar.canceled) {
                            od6 od6Var6 = new od6(activity2, resourceProvider);
                            ane.X(od6Var6, yle.fk, resourceProvider);
                            ane.G(od6Var6, i9, resourceProvider);
                            od6Var6.setTextSize(1, 14.0f);
                            od6Var6.setText(fj6.M0(2131744418, null));
                            od6Var6.setSingleLine(false);
                            od6Var6.setMaxLines(4);
                            od6Var6.setGravity(17);
                            m.addView(od6Var6, euh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (itcVar.chat_invite_hash != null || itcVar.invoice_slug != null) {
                                w61 w61Var3 = new w61(resourceProvider, activity2, true);
                                w61Var3.i(fj6.M0(2131744400, null), false, true);
                                m.addView(w61Var3, euh.o(-1, 48));
                                w61Var3.setOnClickListener(new zf(w61Var3, itcVar, i5, dz0VarArr, bxbVar4, str2));
                            }
                        } else {
                            od6 od6Var7 = new od6(activity2, resourceProvider);
                            ane.X(od6Var7, i10, resourceProvider);
                            ane.G(od6Var7, i9, resourceProvider);
                            od6Var7.setTextSize(1, 14.0f);
                            od6Var7.setText(fj6.a0(null, null, 2131744421, fj6.u(itcVar.until_date, false)));
                            od6Var7.setSingleLine(false);
                            od6Var7.setMaxLines(4);
                            od6Var7.setGravity(17);
                            m.addView(od6Var7, euh.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final w61 w61Var4 = new w61(resourceProvider, activity2, false);
                            w61Var4.i(fj6.M0(2131744422, null), false, true);
                            w61Var4.setTextColorKey(yle.fk);
                            m.addView(w61Var4, euh.o(-1, 48));
                            w61Var4.setOnClickListener(new View.OnClickListener() { // from class: a8b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final w61 w61Var5 = w61Var4;
                                    if (w61Var5.U) {
                                        return;
                                    }
                                    w61Var5.setLoading(true);
                                    r7e r7eVar = new r7e();
                                    r7eVar.canceled = Boolean.TRUE;
                                    r7eVar.peer = new p8c();
                                    final itc itcVar2 = itcVar;
                                    r7eVar.subscription_id = itcVar2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = bxbVar4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final dz0[] dz0VarArr3 = dz0VarArr;
                                    connectionsManager.sendRequest(r7eVar, new RequestDelegate() { // from class: f8b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            nm.h3(new zt7(i11, w61Var5, itcVar2, tLObject, z4, z5, dz0VarArr3));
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
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b8b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ex7.f(i5).n(fw0Var, ex7.G3);
                        }
                    });
                    dz0VarArr[r5].D();
                    T = LaunchActivity.T();
                    if (!nm.S1()) {
                        dz0VarArr[r5].U(T);
                    }
                    dz0VarArr[r5].show();
                }
                k2d b23 = mk7.w1(i7).b2(Long.valueOf(n));
                sd0Var.p(b23);
                cg0Var.g(b23, sd0Var);
            }
            bxbVar2 = bxbVar3;
            str2 = str;
            frameLayout.addView(cg0Var, euh.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            ane.x(frameLayout, drawable3, yle.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (itcVar.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            sh4.w(textView3, yle.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(itcVar.title)) {
            }
            m.addView(textView3, euh.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            ane.X(textView22, yle.v6, resourceProvider);
            jtc jtcVar2 = itcVar.pricing;
            i3 = jtcVar2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, euh.t(-1, -2, 17, 20, 0, 20, 4));
            jhe jheVar2 = new jhe(parentActivity, resourceProvider);
            od6 od6Var8 = new od6(parentActivity, resourceProvider);
            od6Var8.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
            od6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = yle.Rc;
            ane.X(od6Var8, i92, resourceProvider);
            ane.G(od6Var8, i92, resourceProvider);
            od6Var8.setTextSize(1, 14.0f);
            od6Var8.setSingleLine(true);
            od6Var8.setDisablePaddingsOffsetY(true);
            fe0 fe0Var2 = new fe0(24.0f, i7, od6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject bxbVar42 = bxbVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(fe0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new m8b(dz0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            od6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            jheVar2.g(fj6.M0(2131744396, str3), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date((itcVar.until_date - itcVar.pricing.period) * 1000)), fj6.D0().o0().format(new Date((itcVar.until_date - itcVar.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (itcVar.canceled) {
            }
            j = n;
            i4 = 2131744389;
            jheVar2.g(fj6.M0(i4, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(itcVar.until_date * 1000)), fj6.D0().o0().format(new Date(itcVar.until_date * 1000))), null, null);
            m.addView(jheVar2, euh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            od6 od6Var22 = new od6(activity22, resourceProvider);
            int i102 = yle.t6;
            ane.X(od6Var22, i102, resourceProvider);
            ane.G(od6Var22, i92, resourceProvider);
            od6Var22.setTextSize(1, 14.0f);
            od6Var22.setText(nm.S2(fj6.M0(2131744346, null), -1, 0, new n9(activity22, (byte) 5), null));
            od6Var22.setGravity(17);
            m.addView(od6Var22, euh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < itcVar.until_date) {
            }
            r5 = 0;
            j2.Q = m;
            dz0VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b8b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ex7.f(i5).n(fw0Var, ex7.G3);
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
        if (mk7.w1(this.currentAccount).B2()) {
            csg.b(this.currentAccount);
        } else {
            new b9b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new b9b(context, this.resourceProvider).show();
    }

    public final void X0() {
        h7b.v(this.currentAccount, false).r();
        a45.c1(true, ml0.a(this.currentAccount).b());
    }

    public final void Y0(v6f v6fVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                v41.b0(this).I(R.raw.stars_topup, fj6.M0(2131744579, null), nm.X2(fj6.G((int) v6fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                h7b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                v41.b0(this).Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, str)).j();
            }
        }
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        htc htcVar;
        final byte b = 0;
        this.K = false;
        this.I = nm.M(238.0f);
        fua fuaVar = new fua(context);
        this.Y = fuaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        fuaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            lr5 lr5Var = this.parentLayout;
            this.f0 = (lr5Var == null || !((ActionBarLayout) lr5Var).W0) ? nm.m : 0;
            this.g0 = nm.n;
        }
        this.Y.setGeometry(new q8b(this, b));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        fua fuaVar2 = this.Y;
        fuaVar2.getClass();
        this.Z = new vv8((byte) 10, context, fuaVar2);
        this.X = new k9b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new vv8((byte) 11, context, this);
        super.createView(context);
        y85 y85Var = this.s;
        getBaseSimpleGlass().j(y85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new h8b(y85Var, b), (byte) 9);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        fua fuaVar3 = this.Y;
        fuaVar3.addView(this.a0, fuaVar3.indexOfChild(view), euh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        l7b l7bVar = new l7b(this, b);
        i63 i63Var = i63.h;
        fo0 fo0Var = new fo0(0, l7bVar, i63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new l7b(this, c4 == true ? 1 : 0), i63Var, 380L, false);
        this.d0 = new fo0(2, new l7b(this, (byte) 2), i63Var, 380L, false);
        fo0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new aua(this, (byte) 4));
        z1();
        in0 c5 = getBaseSimpleGlass().c.c(view, null, false);
        c5.q(awg.m(this.resourceProvider));
        c5.r(nm.M(9.66f));
        c5.s(nm.M(18.0f));
        view.setBackground(c5);
        lr5 lr5Var2 = this.parentLayout;
        if (lr5Var2 != null && ((ActionBarLayout) lr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        ly4 ly4Var = new ly4(context, 1, 2);
        this.W = ly4Var;
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, euh.d(ex7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(fj6.M0(2131743630, null), nm.I2(nm.S2(fj6.M0(2131743627, null), -1, 0, new rh1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63Var);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 13));
        mo4 mo4Var = new mo4(getParentActivity());
        this.l0 = mo4Var;
        this.s.addView(mo4Var, euh.c(-1.0f, -1));
        h7b v = h7b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(24.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        ane.U(this.o0, yle.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        iu5 iu5Var = new iu5(42.0f, this.currentAccount, this.o0);
        ic9 ic9Var = new ic9(R.raw.star_reaction, nm.M(42.0f), nm.M(42.0f));
        ImageReceiver imageReceiver = iu5Var.b;
        imageReceiver.e0(ic9Var);
        imageReceiver.L(2);
        iu5Var.f = false;
        iu5Var.h = -nm.M(3.0f);
        this.n0.setSpan(iu5Var, 0, 1, 33);
        this.m0.addView(this.o0, euh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(fj6.M0(2131742101, null));
        ane.X(this.p0, yle.t6, this.resourceProvider);
        this.m0.addView(this.p0, euh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        c3b c3bVar = new c3b(c3 == true ? 1 : 0, getParentActivity(), this);
        this.r0 = c3bVar;
        frameLayout2.addView(c3bVar);
        w61 w61Var = new w61(this.resourceProvider, getParentActivity(), true);
        this.s0 = w61Var;
        w61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: s7b
            public final /* synthetic */ l9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                Context context2 = context;
                l9b l9bVar = this.b;
                switch (b2) {
                    case 0:
                        l9bVar.V0(context2);
                        break;
                    default:
                        l9bVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, euh.e(-1, 48, ex7.D1));
        mme mmeVar = new mme((byte) 20, getParentActivity(), this);
        this.t0 = mmeVar;
        frameLayout2.addView(mmeVar);
        w61 w61Var2 = new w61(this.resourceProvider, getParentActivity(), true);
        this.u0 = w61Var2;
        w61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new to2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131744385, null));
        this.u0.i(spannableStringBuilder, false, true);
        w61 w61Var3 = this.u0;
        final char c6 = c2 == true ? 1 : 0;
        w61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: s7b
            public final /* synthetic */ l9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c6;
                Context context2 = context;
                l9b l9bVar = this.b;
                switch (b2) {
                    case 0:
                        l9bVar.V0(context2);
                        break;
                    default:
                        l9bVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, euh.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        w61 w61Var4 = new w61(this.resourceProvider, getParentActivity(), true);
        this.q0 = w61Var4;
        w61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new to2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131744442, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: x7b
            public final /* synthetic */ l9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                l9b l9bVar = this.b;
                switch (b2) {
                    case 0:
                        l9bVar.presentFragment(new ru0(0, l9bVar.getUserConfig().e()));
                        break;
                    default:
                        l9bVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, euh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, euh.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        w61 w61Var5 = new w61(this.resourceProvider, getParentActivity(), false);
        this.v0 = w61Var5;
        w61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new to2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fj6.M0(2131743628, null));
        this.v0.i(spannableStringBuilder3, false, true);
        w61 w61Var6 = this.v0;
        final char c7 = c == true ? 1 : 0;
        w61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: x7b
            public final /* synthetic */ l9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c7;
                l9b l9bVar = this.b;
                switch (b2) {
                    case 0:
                        l9bVar.presentFragment(new ru0(0, l9bVar.getUserConfig().e()));
                        break;
                    default:
                        l9bVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, euh.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        xb xbVar = this.y0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        bv0.g(this.currentAccount).r(getUserConfig().e());
        yid h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (htcVar = h.status) != null && htcVar.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.B3;
        int i4 = ex7.G3;
        int i5 = ex7.F3;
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
            h7b v = h7b.v(this.currentAccount, false);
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
        if (i == ex7.E3) {
            x1();
        } else if (i == ex7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fua fuaVar = this.Y;
        return fuaVar == null || motionEvent == null || fuaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.B3);
        ex7.f(this.currentAccount).b(this, ex7.E3);
        ex7.f(this.currentAccount).b(this, ex7.F3);
        ex7.f(this.currentAccount).b(this, ex7.G3);
        ex7.f(this.currentAccount).b(this, ex7.I3);
        h7b.v(this.currentAccount, false).Q(true);
        h7b.v(this.currentAccount, false).P();
        h7b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ch9 ch9Var = this.c;
        if (ch9Var != null) {
            ch9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.B3);
        ex7.f(this.currentAccount).n(this, ex7.E3);
        ex7.f(this.currentAccount).n(this, ex7.F3);
        ex7.f(this.currentAccount).n(this, ex7.G3);
        ex7.f(this.currentAccount).n(this, ex7.I3);
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ly4 ly4Var = this.W;
        if (ly4Var != null) {
            ly4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ly4 ly4Var = this.W;
        if (ly4Var != null) {
            ly4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // z85
    public final void p0() {
        fua fuaVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (fuaVar = this.Y) != null && this.e0 != -1) {
            fuaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // z85
    public final void q0() {
        this.s.addView(this.Y, euh.c(-1.0f, -1));
        this.Y.v(this.c, new l7b(this, (byte) 3));
        fua fuaVar = this.Y;
        k9b k9bVar = this.X;
        fuaVar.y(k9bVar, k9bVar.b, new xha((byte) 21));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // z85
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new ps8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override // z85
    public final xb6 t0(Context context) {
        fua fuaVar = this.Y;
        fuaVar.getClass();
        return new jh2((Object) fuaVar, (byte) 5);
    }

    @Override // z85
    public final c5b u0() {
        return new r8b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // z85
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = nu8.p("Stars event=", str, " row=");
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
            vv8 vv8Var = this.Z;
            p.append((vv8Var == null || vv8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            vv8 vv8Var2 = this.Z;
            p.append(vv8Var2 == null ? 0 : vv8Var2.getTop());
            p.append(" boundaryHeight=");
            vv8 vv8Var3 = this.Z;
            p.append(vv8Var3 != null ? vv8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            fua fuaVar = this.Y;
            if (fuaVar.a) {
                fuaVar.b = Math.max(fuaVar.b, 30);
                fuaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        htc htcVar;
        boolean z = false;
        h7b v = h7b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(fj6.M0(v.m().amount > 0 ? 2131744570 : 2131744571, null), true, true);
        yid h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (htcVar = h.status) != null && htcVar.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // z85
    public final float y0() {
        ch9 ch9Var = this.c;
        if (ch9Var == null) {
            return 0.0f;
        }
        return ch9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        c3b c3bVar = this.r0;
        if (z2) {
            c3bVar.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: e8b
                public final /* synthetic */ l9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    l9b l9bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                l9bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                l9bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: e8b
                public final /* synthetic */ l9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    l9b l9bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                l9bVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                l9bVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        c3bVar.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // z85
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
