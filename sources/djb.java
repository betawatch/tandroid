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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class djb extends hd5 implements f38 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public q25 W;
    public cjb X;
    public s3b Y;
    public x79 Z;
    public View a0;
    public fp0 b0;
    public fp0 c0;
    public fp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public x79 k0;
    public ps4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public TextView p0;
    public f81 q0;
    public if6 r0;
    public f81 s0;
    public z8c t0;
    public f81 u0;
    public f81 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final adb j0 = new adb((Object) this, (byte) 6);

    public djb() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        mzc c;
        if (z && (charSequence instanceof Spanned)) {
            for (pr2 pr2Var : (pr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pr2.class)) {
                Drawable drawable = pr2Var.c;
                if (drawable != null && !(drawable instanceof mzc) && (c = mzc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(pr2Var.c.getBounds());
                    pr2Var.c = c;
                    pr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(r3c r3cVar, int i, TL_stars.StarGift starGift, h8c h8cVar) {
        TextView textView = (TextView) ((o3c) r3cVar.g(xo6.M0(2131750181, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        go6 go6Var = new go6(textView, cn.M(90.0f), 0, h8cVar);
        go6Var.a(l8c.q1(0.21f, textView.getPaint().getColor()), l8c.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(go6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? xo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : xo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? xo6.H(',', "Gift2Availability2ValueNone", i3) : xo6.K("Gift2Availability4Value", i2, ',', xo6.E(i3, ',')));
                return;
            }
        }
        final ygb v = ygb.v(i, false);
        final long j = starGift.id;
        final fz9 fz9Var = new fz9(textView, (byte) 16);
        final boolean[] zArr = {false};
        final f38[] f38VarArr = new f38[1];
        f38VarArr[0] = new f38() { // from class: kgb
            @Override // f38
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                ygb ygbVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = j38.L3) || (G = (ygbVar = ygb.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                j38.f(ygbVar.a).n(f38VarArr[0], i6);
                fz9Var.a(G);
            }
        };
        int i4 = v.a;
        j38 f = j38.f(i4);
        f38 f38Var = f38VarArr[0];
        int i5 = j38.L3;
        f.a(f38Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            j38.f(i4).n(f38VarArr[0], i5);
            fz9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new gib(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(xo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xo6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xo6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xo6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + cn.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xo6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) xo6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xo6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131744534, null));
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
        return (j < 0 ? "-" : "").concat(xo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return xo6.M0(2131744382, null);
        }
        if (starsTransaction.posts_search) {
            return xo6.M0(2131744386, null);
        }
        if (starsTransaction.premium_gift) {
            return xo6.M0(2131744385, null);
        }
        if (starsTransaction.phonegroup_message) {
            return xo6.M0(starsTransaction.reaction ? 2131744394 : 2131744395, null);
        }
        if (starsTransaction.paid_message) {
            return xo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return xo6.M0(2131744409, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return xo6.M0(2131744654, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return xo6.a0(null, null, 2131744611, fc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return xo6.M0(2131749797, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return xo6.M0(z3 ? 2131749796 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749793 : 2131749794 : 2131749795, null);
            }
            return xo6.M0(z3 ? 2131749799 : starsAmount.amount > 0 ? 2131749798 : starsTransaction.stargift_upgrade ? 2131749790 : 2131749791, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return xo6.M0(2131744613, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return xo6.M0(2131744543, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return xo6.M0(uwc.D(pq7.v1(i).a2(Long.valueOf(km3.n(starsTransaction.sent_by)))) ? 2131744551 : 2131744552, null);
            }
            return xo6.M0(2131744552, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = km3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = hwc.w0;
            if (n >= 0) {
                return uwc.r(pq7.v1(i5).a2(Long.valueOf(n)));
            }
            TLRPC.Chat N0 = pq7.v1(i5).N0(Long.valueOf(-n));
            return N0 == null ? "" : N0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? xo6.M0(2131744411, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? xo6.M0(2131744412, null) : xo6.M0(2131744373, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744401;
                return xo6.M0(i2, null);
            }
        }
        i2 = 2131744371;
        return xo6.M0(i2, null);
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
        pr2 pr2Var = new pr2(R.drawable.diamond, 0);
        pr2Var.d = false;
        pr2Var.r = 0.0f;
        pr2Var.s = f2;
        pr2Var.K = f3;
        pr2Var.L = f;
        pr2Var.M = f;
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "💎", "💎️");
        cn.M2(spannableStringBuilder, "💎", "💎 ");
        cn.M2(spannableStringBuilder, spannableString, "💎");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, pr2[] pr2VarArr) {
        return g1(false, charSequence, f, pr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, pr2[] pr2VarArr) {
        return g1(z, charSequence, f, pr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, pr2[] pr2VarArr, float f2, float f3, float f4) {
        pr2 pr2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (pr2VarArr == null || (pr2Var = pr2VarArr[0]) == null) {
            pr2Var = new pr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (pr2VarArr != null) {
                pr2VarArr[0] = pr2Var;
            }
        }
        pr2Var.r = f2;
        pr2Var.s = f3;
        pr2Var.K = f4;
        if (z) {
            pr2Var.d = false;
            float f5 = f * 0.2f;
            pr2Var.L = f5;
            pr2Var.M = f5;
        } else {
            pr2Var.L = f;
            pr2Var.M = f;
        }
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, pr2[] pr2VarArr) {
        pr2 pr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (pr2VarArr == null || (pr2Var = pr2VarArr[0]) == null) {
            pr2Var = new pr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            pr2Var.L = f;
            pr2Var.M = f;
        }
        if (z) {
            pr2Var.d = false;
        }
        if (pr2VarArr != null) {
            pr2VarArr[0] = pr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, pr2[] pr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, pr2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, pr2[] pr2VarArr) {
        int i;
        String str;
        pr2 pr2Var;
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
        if (pr2VarArr != null) {
            pr2Var = pr2VarArr[0];
            if (pr2Var == null) {
                if (pr2VarArr.length > 0) {
                    pr2Var = new pr2(i, 0);
                    pr2VarArr[0] = pr2Var;
                }
            }
            pr2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            pr2Var.L = f;
            pr2Var.M = f;
            spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
            cn.M2(spannableStringBuilder, "⭐", "⭐️");
            cn.M2(spannableStringBuilder, "⭐", "⭐ ");
            cn.M2(spannableStringBuilder, spannableString, "⭐");
            cn.M2(spannableStringBuilder, "XTR", "XTR ");
            cn.M2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        pr2Var = new pr2(i, 0);
        pr2Var.d = false;
        if (z) {
        }
        pr2Var.L = f;
        pr2Var.M = f;
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static uhb k1(yg0 yg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final tq3 tq3Var = new tq3(z, i, str, imageReceiver, new boolean[1]);
        tq3Var.run();
        final byte b2 = 0;
        return new uhb(j38.f(i).h(yg0Var, z ? j38.a3 : j38.Z2, new kyc() { // from class: thb
            @Override // kyc
            public final void a(Object obj) {
                byte b3 = b2;
                tq3 tq3Var2 = tq3Var;
                switch (b3) {
                    case 0:
                        tq3Var2.run();
                        break;
                    default:
                        tq3Var2.run();
                        break;
                }
            }
        }), j38.f(i).h(yg0Var, j38.A0, new kyc() { // from class: thb
            @Override // kyc
            public final void a(Object obj) {
                byte b3 = b;
                tq3 tq3Var2 = tq3Var;
                switch (b3) {
                    case 0:
                        tq3Var2.run();
                        break;
                    default:
                        tq3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void l1(yg0 yg0Var, ImageReceiver imageReceiver, long j) {
        k1(yg0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = ok4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(xz5.b(document), rl4.o(i, i, "_"), xz5.c(y, document), rl4.o(i, i, "_"), hw3.d(document.thumbs, l8c.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static uhb o1(yg0 yg0Var, ImageReceiver imageReceiver, int i) {
        return k1(yg0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(yg0 yg0Var, ImageReceiver imageReceiver, long j) {
        k1(yg0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, h8c h8cVar) {
        int i2;
        if (context == null) {
            return;
        }
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(0, cn.M(20.0f), 0, cn.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, mgf.t(-1, j38.f2, 7, 0, 0, 0, 10));
        iib iibVar = new iib(context, 70, 0);
        frameLayout.addView(iibVar, mgf.c(-1.0f, -1));
        q25 q25Var = new q25(context, 1, 2);
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        q25Var.setStarParticlesView(iibVar);
        frameLayout.addView(q25Var, mgf.d(j38.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q25Var.setPaused(false);
        TextView textView = new TextView(context);
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        i01[] i01VarArr = new i01[1];
        textView.setText(xo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = dg9.l(j2, textView, mgf.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(l8c.Z(cn.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(cn.M(4.0f), 0, cn.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(cn.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(xo6.H(' ', "BoostingBoostsCount", i3)));
        pr2 pr2Var = new pr2(R.drawable.mini_boost_badge, 2);
        float M = cn.M(0.66f);
        pr2Var.r = 0.0f;
        pr2Var.s = M;
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, mgf.t(-2, 20, 17, 20, 4, 20, 4));
        r3c r3cVar = new r3c(context, h8cVar);
        r3cVar.o(xo6.M0(2131753582, null), i, j, new ghb(i01VarArr, j, (byte) 6));
        r3cVar.g(xo6.M0(2131753581, null), xo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = xo6.M0(2131753570, null);
            String M02 = xo6.M0(2131753569, null);
            i2 = 1;
            wya wyaVar = new wya((Object) i01VarArr, j, (Object) boost, (byte) 3);
            i01VarArr = i01VarArr;
            r3cVar.j(M0, M02, wyaVar);
        } else {
            i2 = 1;
        }
        String M03 = xo6.M0(2131753617, null);
        String format = xo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = xo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        r3cVar.g(M03, xo6.a0(null, null, 2131742126, objArr), null, null);
        String M04 = xo6.M0(2131753562, null);
        String format3 = xo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = xo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        r3cVar.g(M04, xo6.a0(null, null, 2131742126, objArr2), null, null);
        j2.addView(r3cVar, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        vj6 vj6Var = new vj6(context, h8cVar);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setTextSize(i2, 14.0f);
        vj6Var.setText(cn.R2(xo6.M0(2131744376, null), -1, 0, new bj1(context, b), null));
        vj6Var.setGravity(17);
        j2.addView(vj6Var, mgf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.i(xo6.M0(2131747393, null), false, true);
        f81Var.setOnClickListener(new g5(i01VarArr, (byte) 5));
        j2.addView(f81Var, mgf.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        i01VarArr[0] = h;
        h.U0 = false;
        h.E();
        e T = LaunchActivity.T();
        if (!cn.S1() && !cn.w1(T)) {
            i01VarArr[0].U(T);
        }
        q25Var.setPaused(false);
        i01VarArr[0].show();
        i01VarArr[0].m(new adb((Object) q25Var, (byte) 7));
    }

    public static uma r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, dyc dycVar, h8c h8cVar) {
        kl klVar = kl.a;
        uma umaVar = new uma(context, h8cVar, i, tL_starGiftUnique == null ? jl.h(pq7.v1(i).r4.o.f(), klVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(kl.b) : tL_starGiftUnique.getResellAmount(klVar), new vh9(dycVar, r8, (byte) 22));
        uma[] umaVarArr = {umaVar};
        umaVar.show();
        return umaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final dyc dycVar, h8c h8cVar) {
        i01[] i01VarArr;
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        f81 f81Var = null;
        textView.setText(xo6.M0(2131747294, null));
        textView.setTextSize(1, 20.0f);
        int i = l8c.A6;
        n9c.X(textView, i, h8cVar);
        linearLayout.addView(textView, mgf.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        ab8 ab8Var = new ab8(context, h8cVar);
        ab8Var.setForceForceUseCenter(true);
        ab8Var.setText(xo6.M0(2131747295, null));
        ab8Var.setLeftPadding(cn.M(36.0f));
        n9c.X(editTextBoldCursor, i, h8cVar);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cn.M(16.0f);
        editTextBoldCursor.setPadding(cn.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        n9c.C(editTextBoldCursor, l8c.fg, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        editTextBoldCursor.setGravity(xo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new nw0(ab8Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, mgf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, mgf.p(-1, -2, 1.0f, j38.D1));
        ab8Var.e(editTextBoldCursor);
        ab8Var.addView(linearLayout2, mgf.e(-1, -2, 48));
        linearLayout.addView(ab8Var, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        n9c.X(textView2, l8c.u6, null);
        ab8Var.addView(textView2, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        vj6 vj6Var = new vj6(context, null);
        vj6Var.setText(cn.H2(cn.R2(xo6.M0(2131747297, null), -1, 0, new bj1(context, (byte) 18), null), true));
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        linearLayout.addView(vj6Var, mgf.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final f81 g = xyb.g(24, h8cVar, context, true);
        g.i(xo6.M0(j > 0 ? 2131747293 : 2131747299, null), false, true);
        linearLayout.addView(g, mgf.o(-1, 48));
        if (j > 0 && z) {
            f81 g2 = xyb.g(24, h8cVar, context, false);
            g2.i(xo6.M0(2131747298, null), false, false);
            linearLayout.addView(g2, mgf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            f81Var = g2;
        }
        h.Q = linearLayout;
        final i01[] i01VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new hib(editTextBoldCursor, ab8Var, j, z, g, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: mhb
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
                g.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                dycVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new phb(editTextBoldCursor2, i01VarArr2, (byte) 1));
                return true;
            }
        });
        nhb nhbVar = new nhb(zArr, dycVar, editTextBoldCursor, g, i01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(nhbVar);
        if (f81Var != null) {
            f81 f81Var2 = f81Var;
            nhb nhbVar2 = new nhb(zArr, dycVar, f81Var2, editTextBoldCursor2, i01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            i01VarArr = i01VarArr2;
            f81Var2.setOnClickListener(nhbVar2);
        } else {
            i01VarArr = i01VarArr2;
        }
        i01VarArr[0].E();
        i01VarArr[0].setOnDismissListener(new zm4(editTextBoldCursor2, (byte) 3));
        i01VarArr[0].show();
        e R = LaunchActivity.R();
        cn.h3(new phb(i01VarArr, editTextBoldCursor2), R instanceof yx1 ? ((yx1) R).la() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fd0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x1015  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1067  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x109f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x10c5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1073  */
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
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f38  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0f9a  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i01 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final h8c h8cVar) {
        boolean z2;
        i01 i01Var;
        i01[] i01VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        h8c h8cVar2;
        TLRPC.Peer peer;
        long j3;
        xz5 xz5Var;
        xz5 c;
        int i3;
        final i01[] i01VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        h8c h8cVar3;
        ViewGroup viewGroup;
        i01[] i01VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final i01[] i01VarArr4;
        r3c r3cVar;
        r3c r3cVar2;
        r3c r3cVar3;
        r3c r3cVar4;
        r3c r3cVar5;
        r3c r3cVar6;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        TL_stars.StarGift starGift2;
        ?? r3;
        e T;
        TLRPC.Chat N0;
        CharSequence charSequence2;
        int i6;
        int i7;
        xz5 xz5Var2;
        xz5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        r3c r3cVar7;
        i01[] i01VarArr5;
        final int i8;
        final i01[] i01VarArr6;
        int i9;
        long j4;
        r3c r3cVar8;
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
        i01 i01Var2 = new i01(h8cVar, context, false, false);
        i01Var2.E();
        i01[] i01VarArr7 = new i01[1];
        final LinearLayout j6 = dg9.j(context, 1);
        j6.setPadding(0, cn.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, cn.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                pn pnVar = new pn(cn.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                i01VarArr = i01VarArr7;
                i01Var = i01Var2;
                zhb zhbVar = new zhb(context, matrix, radialGradient, paint, pnVar);
                pnVar.l(zhbVar);
                pnVar.i(stargiftattributepattern.document, false);
                zhbVar.setOrientation(1);
                yg0 yg0Var = new yg0(context);
                n1(yg0Var.getImageReceiver(), starsTransaction.stargift, j38.p2);
                zhbVar.addView(yg0Var, mgf.t(j38.p2, j38.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    anf.a(yg0Var);
                    yg0Var.setOnClickListener(new wf((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = lpf.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                zhbVar.addView(b, mgf.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = lpf.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(xo6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                zhbVar.addView(b2, mgf.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = lpf.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b3, xo6.L0(2131744480));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b3, xo6.L0(2131744560));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b3, xo6.L0(2131744503));
                }
                b3.setText(spannableStringBuilder);
                zhbVar.addView(b3, mgf.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(zhbVar, mgf.o(-1, -2));
                h8cVar2 = h8cVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                str = "";
                z3 = z9;
                i01VarArr2 = i01VarArr;
                r3c r3cVar9 = new r3c(context2, h8cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            b81 b81Var = (b81) ((o3c) r3cVar9.e(xo6.L0(2131744670), xo6.L0(2131744677)).getChildAt(1)).getChildAt(0);
                            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                            tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            ygb.t(i).J(tL_inputSavedStarGiftUser, new st2((Object) b81Var, i, (Object) context4, (Object) h8cVar2, (byte) 9));
                        }
                        TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                            long n = km3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer2).peer);
                            r3cVar9.o(xo6.L0(2131744660), i, n, new ghb(i01VarArr2, n, (byte) 5));
                            h8cVar3 = h8cVar;
                            r3cVar2 = r3cVar9;
                            i5 = i;
                            i01VarArr3 = i01VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            h8cVar3 = h8cVar;
                            r3cVar6 = r3cVar9;
                            i01VarArr3 = i01VarArr2;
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
                                i9 = 2131750072;
                            } else {
                                String L02 = xo6.L0(2131750071);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750072;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                r3cVar9.j(L02, sb.toString(), new s89((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = hwc.h(i).e();
                            long n2 = km3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        r3cVar9.e(xo6.L0(starsTransaction6.refund ? 2131744672 : 2131744674), xo6.L0(2131744677));
                                    } else {
                                        r3cVar9.e(xo6.L0(starsTransaction6.refund ? 2131744674 : 2131744672), xo6.L0(2131744677));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    r3cVar9.e(xo6.L0(2131744673), xo6.L0(2131744677));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    r3cVar9.e(xo6.L0(2131744671), xo6.L0(2131744677));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                r3cVar9.e(xo6.L0(starsTransaction6.refund ? 2131744672 : 2131744676), xo6.L0(2131744677));
                                j4 = n2;
                                n2 = e;
                            } else {
                                r3cVar9.e(xo6.L0(starsTransaction6.refund ? 2131744675 : 2131744672), xo6.L0(2131744677));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                i01VarArr4 = i01VarArr2;
                                final byte b4 = 0;
                                h8cVar3 = h8cVar;
                                r3cVar8 = r3cVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                r3cVar8.o(xo6.L0(i9), i, j7, new Runnable() { // from class: lhb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        i01[] i01VarArr8 = i01VarArr4;
                                        switch (b5) {
                                            case 0:
                                                i01VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = yz6.i(j9, "user_id");
                                                    if (j9 == j8) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                i01VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = yz6.i(j9, "user_id");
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
                                h8cVar3 = h8cVar;
                                r3cVar8 = r3cVar9;
                                viewGroup = linearLayout;
                                i01VarArr4 = i01VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final i01[] i01VarArr8 = i01VarArr4;
                                r3cVar8.o(xo6.L0(2131749803), i, j9, new Runnable() { // from class: lhb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        i01[] i01VarArr82 = i01VarArr8;
                                        switch (b52) {
                                            case 0:
                                                i01VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle i13 = yz6.i(j92, "user_id");
                                                    if (j92 == j82) {
                                                        i13.putBoolean("my_profile", true);
                                                    }
                                                    i13.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(i13, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                i01VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle i14 = yz6.i(j92, "user_id");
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
                            r3c r3cVar10 = r3cVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    pr2[] pr2VarArr = new pr2[1];
                                    r3cVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), pr2VarArr), xo6.L0(2131744400));
                                    pr2 pr2Var = pr2VarArr[0];
                                    if (pr2Var != null) {
                                        pr2Var.y = l8c.u0(l8c.xi, h8cVar3);
                                    }
                                } else {
                                    r3cVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(xo6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), xo6.L0(2131744400));
                                }
                            }
                            i5 = i;
                            r3cVar5 = r3cVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            i01VarArr3 = i01VarArr4;
                            r3cVar2 = r3cVar5;
                        } else {
                            h8cVar3 = h8cVar;
                            viewGroup = linearLayout;
                            final i01[] i01VarArr9 = i01VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                r3cVar6 = r3cVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                i01VarArr3 = i01VarArr9;
                            } else {
                                long e2 = j == 0 ? hwc.h(i).e() : j;
                                final long n3 = km3.n(starsTransaction6.peer.peer);
                                TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = xo6.L0(2131744658);
                                        Runnable fhbVar = new fhb(i01VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (a2 == null || uwc.z(a2) || uwc.b(n3)) ? null : xo6.L0(2131750163);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: dhb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                i01[] i01VarArr10 = i01VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        i01 i01Var3 = i01VarArr10[0];
                                                        Objects.requireNonNull(i01Var3);
                                                        new c95(context5, i8, n3, null, new fz9(i01Var3, (byte) 15)).show();
                                                        break;
                                                    default:
                                                        i01 i01Var4 = i01VarArr10[0];
                                                        Objects.requireNonNull(i01Var4);
                                                        new c95(context5, i8, n3, null, new fz9(i01Var4, (byte) 15)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        r3cVar7 = r3cVar9;
                                        i01VarArr6 = i01VarArr9;
                                        r3cVar7.n(L03, i8, n3, fhbVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        r3cVar7 = r3cVar9;
                                        i01VarArr6 = i01VarArr9;
                                    }
                                    final byte b7 = 0;
                                    r3cVar7.o(xo6.L0(2131744657), i8, e2, new Runnable() { // from class: ehb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            i01[] i01VarArr10 = i01VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    i01VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", hwc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    i01VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", hwc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    i01VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", hwc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i01VarArr5 = i01VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        r3cVar9.o(xo6.L0(2131744658), i, j10, new Runnable() { // from class: ehb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                i01[] i01VarArr10 = i01VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        i01VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", hwc.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        i01VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", hwc.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        i01VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", hwc.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = xo6.L0(2131744657);
                                    Runnable fhbVar2 = new fhb(i01VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (a2 == null || uwc.z(a2) || uwc.b(n3)) ? null : xo6.L0(2131750163);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: dhb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            i01[] i01VarArr10 = i01VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    i01 i01Var3 = i01VarArr10[0];
                                                    Objects.requireNonNull(i01Var3);
                                                    new c95(context, i, n3, null, new fz9(i01Var3, (byte) 15)).show();
                                                    break;
                                                default:
                                                    i01 i01Var4 = i01VarArr10[0];
                                                    Objects.requireNonNull(i01Var4);
                                                    new c95(context, i, n3, null, new fz9(i01Var4, (byte) 15)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    r3cVar7 = r3cVar9;
                                    i01VarArr5 = i01VarArr9;
                                    r3cVar7.n(L05, i, n3, fhbVar2, L06, runnable2);
                                }
                                r3cVar4 = r3cVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                i01VarArr3 = i01VarArr5;
                                context3 = context;
                                r3cVar = r3cVar4;
                                i5 = i;
                                r3cVar2 = r3cVar;
                            }
                        }
                    }
                    context3 = context;
                    r3cVar2 = r3cVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    h8cVar3 = h8cVar2;
                    viewGroup = linearLayout;
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction7.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n4 = km3.n(starsTransactionPeer3.peer);
                        if (starsTransaction7.paid_message) {
                            r3cVar9.o(xo6.L0(positive ? 2131750072 : 2131749803), i, n4, new ghb(i01VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                r3cVar9.e(j1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(xo6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), xo6.L0(2131744400));
                            }
                            r3cVar3 = r3cVar9;
                            i01VarArr3 = i01VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = km3.n(starsTransaction7.starref_peer);
                            r3cVar9.j(xo6.L0(2131744680), xo6.L0(2131744679), new ghb(i01VarArr2, j, (byte) 1));
                            r3cVar9.o(xo6.L0(2131744683), i, n5, new ghb(i01VarArr2, n5, (byte) 2));
                            r3cVar9.o(xo6.L0(2131744678), i, n4, new ghb(i01VarArr2, n4, (byte) 3));
                            r3c r3cVar11 = r3cVar9;
                            r3cVar11.e(fc.R0(starsTransaction7.starref_commission_permille), xo6.L0(2131744682));
                            i5 = i;
                            i01VarArr3 = i01VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            r3cVar6 = r3cVar11;
                            context3 = context;
                            r3cVar2 = r3cVar6;
                        } else {
                            r3c r3cVar12 = r3cVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                r3cVar12.j(xo6.L0(2131744680), xo6.L0(2131744679), new sg2(i, context, j, n4, i01VarArr2, h8cVar3, (byte) 7));
                                r3cVar12.o(xo6.L0(2131744681), i, n4, new ghb(i01VarArr2, n4, (byte) 4));
                                i01VarArr3 = i01VarArr2;
                                r3cVar3 = r3cVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    r3cVar12.o(xo6.L0(2131744658), i, n4, new fhb(i01VarArr2, starsTransaction7, n4, (byte) 1));
                                    r3cVar12.o(xo6.L0(2131744657), i, hwc.h(i).e(), new Runnable() { // from class: ehb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            i01[] i01VarArr10 = i01VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    i01VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", hwc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    i01VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", hwc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    i01VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", hwc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    i01[] i01VarArr10 = i01VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    r3cVar12.j(xo6.L0(2131744656), xo6.L0(2131744655), new fhb(i01VarArr10, starsTransaction, n4, (byte) 2));
                                    r3cVar12.e(R0(starsTransaction3.amount), xo6.L0(2131744659));
                                    context3 = context;
                                    i5 = i;
                                    r3cVar2 = r3cVar12;
                                    i01VarArr3 = i01VarArr10;
                                } else {
                                    final i01[] i01VarArr11 = i01VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        i01VarArr4 = i01VarArr11;
                                        r3c r3cVar13 = r3cVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b11 = 1;
                                            r3cVar13.o(xo6.L0(2131749803), i, n4, new Runnable() { // from class: ihb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    i01[] i01VarArr12 = i01VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            r3cVar13.e(xo6.I(starsTransaction3.premium_gift_months, "Months"), xo6.L0(2131744384));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b12 = 2;
                                            i01VarArr3 = i01VarArr4;
                                            context3 = context;
                                            r3cVar13.o(xo6.L0(2131744383), i, n4, new Runnable() { // from class: ihb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    i01[] i01VarArr12 = i01VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            i01VarArr12[0].dismiss();
                                                            if (!uwc.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(yx1.na(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                m31.u(context6, xo6.M0(2131744374, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            r3cVar2 = r3cVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        r3cVar5 = r3cVar13;
                                        i01VarArr3 = i01VarArr4;
                                        r3cVar2 = r3cVar5;
                                    } else {
                                        final byte b13 = 0;
                                        r3cVar12.o(xo6.L0(2131744612), i, n4, new Runnable() { // from class: ihb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                i01[] i01VarArr12 = i01VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        i01VarArr12[0].dismiss();
                                                        if (!uwc.C(j11)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(yx1.na(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            m31.u(context6, xo6.M0(2131744374, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        i01VarArr12[0].dismiss();
                                                        if (!uwc.C(j11)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(yx1.na(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            m31.u(context6, xo6.M0(2131744374, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        i01VarArr12[0].dismiss();
                                                        if (!uwc.C(j11)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(yx1.na(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            m31.u(context6, xo6.M0(2131744374, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        r3cVar = r3cVar12;
                                        i01VarArr3 = i01VarArr11;
                                        i5 = i;
                                        r3cVar2 = r3cVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        r3cVar4 = r3cVar3;
                        context3 = context;
                        r3cVar = r3cVar4;
                        i5 = i;
                        r3cVar2 = r3cVar;
                    } else {
                        r3c r3cVar14 = r3cVar9;
                        i01VarArr3 = i01VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                vj6 vj6Var = new vj6(context3, h8cVar3);
                                vj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                                vj6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = l8c.Rc;
                                n9c.X(vj6Var, i13, h8cVar3);
                                n9c.G(vj6Var, i13, h8cVar3);
                                vj6Var.setTextSize(1, 14.0f);
                                vj6Var.setSingleLine(true);
                                vj6Var.setDisablePaddingsOffsetY(true);
                                af0 af0Var = new af0(24.0f, i5, vj6Var);
                                String L07 = xo6.L0(z6 ? 2131744378 : 2131744375);
                                sr2 a = xib.a(24, "fragment");
                                int M = cn.M(16.0f);
                                int M2 = cn.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                af0Var.b.f0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(af0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new bib(i01VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                vj6Var.setText(spannableStringBuilder2);
                                r3cVar14.m(vj6Var, xo6.L0(2131744383));
                                r3cVar2 = r3cVar14;
                            } else {
                                r3cVar14.e(xo6.L0(2131750439), xo6.L0(2131744381));
                                r3cVar2 = r3cVar14;
                            }
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            r3cVar14.e(xo6.L0(2131754184), xo6.L0(2131744381));
                            r3cVar2 = r3cVar14;
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            r3cVar14.e(xo6.L0(2131746780), xo6.L0(2131744381));
                            r3cVar2 = r3cVar14;
                        } else {
                            r3cVar2 = r3cVar14;
                            if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                r3cVar14.e(xo6.L0(2131744411), xo6.L0(2131744381));
                                r3cVar2 = r3cVar14;
                            }
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = km3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    N0 = pq7.v1(i5).N0(Long.valueOf(-n6));
                    if (N0 != null) {
                        vj6 vj6Var2 = new vj6(context3, h8cVar3);
                        vj6Var2.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                        vj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = l8c.Rc;
                        n9c.X(vj6Var2, i14, h8cVar3);
                        n9c.G(vj6Var2, i14, h8cVar3);
                        vj6Var2.setTextSize(1, 14.0f);
                        vj6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i16);
                                int i17 = i16 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                z5 = z6;
                                int i18 = size;
                                e06 e06Var = new e06(24.0f, i5, vj6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        xz5Var2 = null;
                                        if (xz5Var2 == null) {
                                            e06Var.a(6.0f);
                                            e06Var.b.c0(xz5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(e06Var, 0, spannableString.length(), 33);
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
                                        i16 = i7;
                                        charSequence = charSequence2;
                                        z6 = z5;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = xz5.c(ok4.x(cn.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    c2 = xz5.i(ok4.x(cn.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                xz5Var2 = c2;
                                if (xz5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = hh2.K(N0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) N0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            yz6.v(sb2, pq7.v1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        fhb fhbVar3 = new fhb(i01VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new cib(fhbVar3), length, spannableStringBuilder3.length(), 33);
                        vj6Var2.setSingleLine(true);
                        vj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        vj6Var2.setText(spannableStringBuilder3);
                        vj6Var2.setOnClickListener(new rxa(fhbVar3, (byte) 12));
                        r3cVar2.m(vj6Var2, xo6.L0(starsTransaction3.reaction ? 2131744392 : 2131744393));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = xo6.L0(2131744398);
                            String str3 = starsTransaction3.id;
                            r3cVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new abb((Object) i01VarArr3, (Object) h8cVar3, (byte) 18));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            r3cVar2.e(xo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), xo6.L0(2131744404));
                        }
                        r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xo6.L0(2131744410));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                K0(r3cVar2, i5, starGift2, h8cVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                r3cVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(r3cVar2, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), xo6.L0(2131744379));
                        }
                        if (!z5) {
                            vj6 vj6Var3 = new vj6(context3, h8cVar3);
                            n9c.X(vj6Var3, l8c.t6, h8cVar3);
                            n9c.G(vj6Var3, l8c.Rc, h8cVar3);
                            vj6Var3.setTextSize(1, 14.0f);
                            vj6Var3.setText(cn.T2(xo6.L0(2131744376), new bj1(context3, (byte) 16)));
                            vj6Var3.setGravity(17);
                            viewGroup3.addView(vj6Var3, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        f81 f81Var = new f81(context3, h8cVar3);
                        f81Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            f81Var.h(xo6.L0(2131744372), false);
                        } else {
                            r3 = 0;
                            f81Var.h(xo6.L0(2131747393), false);
                        }
                        viewGroup3.addView(f81Var, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        i01 i01Var3 = i01Var;
                        i01Var3.Q = viewGroup3;
                        i01VarArr3[r3] = i01Var3;
                        i01Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            f81Var.setOnClickListener(new s69(context3, starsTransaction3, (byte) 23));
                        } else {
                            f81Var.setOnClickListener(new g5(i01VarArr3, (byte) 4));
                        }
                        i01VarArr3[0].E();
                        T = LaunchActivity.T();
                        if (!cn.S1() && !cn.w1(T)) {
                            i01VarArr3[0].U(T);
                        }
                        i01VarArr3[0].show();
                        return i01VarArr3[0];
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = xo6.L0(2131744398);
                    String str32 = starsTransaction3.id;
                    r3cVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new abb((Object) i01VarArr3, (Object) h8cVar3, (byte) 18));
                }
                if (starsTransaction3.floodskip) {
                    r3cVar2.e(xo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), xo6.L0(2131744404));
                }
                r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xo6.L0(2131744410));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(r3cVar2, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                f81 f81Var2 = new f81(context3, h8cVar3);
                f81Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(f81Var2, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                i01 i01Var32 = i01Var;
                i01Var32.Q = viewGroup32;
                i01VarArr3[r3] = i01Var32;
                i01Var32.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                i01VarArr3[0].E();
                T = LaunchActivity.T();
                if (!cn.S1()) {
                    i01VarArr3[0].U(T);
                }
                i01VarArr3[0].show();
                return i01VarArr3[0];
            }
        }
        z2 = z7;
        i01Var = i01Var2;
        i01VarArr = i01VarArr7;
        final yg0 yg0Var2 = new yg0(context);
        if (starsTransaction.premium_gift) {
            o1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(yg0Var2, mgf.t(j38.p2, j38.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            sr2 a3 = csa.a(100, "search");
            int M3 = cn.M(40.0f);
            int M4 = cn.M(40.0f);
            a3.e = M3;
            a3.f = M4;
            yg0Var2.setImageDrawable(a3);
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
                    h8cVar2 = h8cVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(yg0Var2, mgf.t(j38.p2, j38.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    h8cVar2 = h8cVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            yg0Var2.setRoundRadius(cn.M(50.0f));
                            z3 = z9;
                            yg0Var2.q(xz5.p(kld.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            yg0Var2.setRoundRadius(cn.M(50.0f));
                            if (z3) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                le0 le0Var = new le0();
                                str = "";
                                if (j3 < 0) {
                                    TLRPC.User a22 = pq7.v1(i2).a2(Long.valueOf(j3));
                                    le0Var.n(a22);
                                    yg0Var2.g(a22, le0Var);
                                } else {
                                    TLRPC.Chat N02 = pq7.v1(i2).N0(Long.valueOf(-j3));
                                    le0Var.l(N02);
                                    yg0Var2.g(N02, le0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = km3.n(peer);
                            le0 le0Var2 = new le0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(yg0Var2, mgf.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        sr2 a4 = csa.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = cn.M(40.0f);
                        int M6 = cn.M(40.0f);
                        a4.e = M5;
                        a4.f = M6;
                        yg0Var2.setImageDrawable(a4);
                    }
                } else {
                    yg0Var2.setRoundRadius(cn.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = xz5.i(ok4.x(cn.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = xz5.c(ok4.x(cn.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        xz5Var = null;
                        yg0Var2.k(xz5Var, "100_100", null, null, null, 0);
                        j6.addView(yg0Var2, mgf.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: hhb
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z11 ? j : km3.n(starsTransaction8.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction8.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction8.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new fi7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().U1(null, LaunchActivity.R(), h8cVar);
                                PhotoViewer.r0().o1(arrayList3, 0, n7, 0L, 0L, new aib(yg0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        h8cVar2 = h8cVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        yg0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    xz5Var = c;
                    yg0Var2.k(xz5Var, "100_100", null, null, null, 0);
                    j6.addView(yg0Var2, mgf.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: hhb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z11 ? j : km3.n(starsTransaction8.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction8.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction8.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new fi7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().U1(null, LaunchActivity.R(), h8cVar);
                            PhotoViewer.r0().o1(arrayList3, 0, n7, 0L, 0L, new aib(yg0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    h8cVar2 = h8cVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    yg0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = l8c.d5;
                rl4.w(textView, i3, h8cVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z4, starsTransaction2));
                TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(cn.o());
                l.setGravity(17);
                n9c.X(l, !positive ? l8c.dk : l8c.fk, h8cVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                l.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, l, xo6.L0(2131744480));
                } else if (starsTransaction2.failed) {
                    n9c.X(l, l8c.fk, h8cVar2);
                    L0(spannableStringBuilder4, l, xo6.L0(2131744560));
                } else if (starsTransaction2.pending) {
                    n9c.X(l, l8c.hk, h8cVar2);
                    L0(spannableStringBuilder4, l, xo6.L0(2131744503));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, mgf.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    vj6 vj6Var4 = new vj6(context2);
                    n9c.X(vj6Var4, i3, h8cVar2);
                    vj6Var4.setTextSize(1, 14.0f);
                    vj6Var4.setGravity(17);
                    n9c.G(vj6Var4, l8c.Rc, h8cVar2);
                    vj6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) cn.W2(xo6.Z(2131744390, fc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == hwc.h(i2).e() || hh2.w(2, pq7.v1(i2).N0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) cn.H2(cn.T2(xo6.L0(2131744389).replace(' ', (char) 160), new bp0(j2, i2, (byte) 3)), true));
                    }
                    vj6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(vj6Var4, mgf.t(-1, -2, 17, 36, 0, 36, 4));
                    i01VarArr2 = i01VarArr;
                    r3c r3cVar92 = new r3c(context2, h8cVar2);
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
                    r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xo6.L0(2131744410));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(r3cVar2, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    f81 f81Var22 = new f81(context3, h8cVar3);
                    f81Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(f81Var22, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    i01 i01Var322 = i01Var;
                    i01Var322.Q = viewGroup322;
                    i01VarArr3[r3] = i01Var322;
                    i01Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    i01VarArr3[0].E();
                    T = LaunchActivity.T();
                    if (!cn.S1()) {
                    }
                    i01VarArr3[0].show();
                    return i01VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User a23 = starsTransaction2.sent_by == null ? null : pq7.v1(i2).a2(Long.valueOf(km3.n(starsTransaction2.sent_by)));
                    TLRPC.User a24 = starsTransaction2.sent_by == null ? null : pq7.v1(i2).a2(Long.valueOf(km3.n(starsTransaction2.received_by)));
                    boolean D = uwc.D(a23);
                    if (D) {
                        n9c.X(l, l8c.A6, h8cVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        l.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    vj6 vj6Var5 = new vj6(context2);
                    n9c.X(vj6Var5, i3, h8cVar2);
                    vj6Var5.setTextSize(i4, 16.0f);
                    vj6Var5.setGravity(17);
                    n9c.G(vj6Var5, l8c.Rc, h8cVar2);
                    vj6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = uwc.l(a24);
                        L0 = xo6.Z(2131754624, objArr);
                    } else {
                        L0 = xo6.L0(2131754623);
                    }
                    i01VarArr2 = i01VarArr;
                    vj6Var5.setText(TextUtils.concat(cn.W2(L0), " ", cn.H2(cn.T2(xo6.L0(2131749276).replace(' ', (char) 160), new khb(context2, i01VarArr2)), true)));
                    linearLayout.addView(vj6Var5, mgf.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    i01VarArr2 = i01VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        n9c.X(textView2, i3, h8cVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, mgf.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                r3c r3cVar922 = new r3c(context2, h8cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    long n62 = km3.n(starsTransactionPeer.peer);
                    if (z) {
                    }
                    N0 = pq7.v1(i5).N0(Long.valueOf(-n62));
                    if (N0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xo6.L0(2131744410));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(r3cVar2, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                f81 f81Var222 = new f81(context3, h8cVar3);
                f81Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(f81Var222, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                i01 i01Var3222 = i01Var;
                i01Var3222.Q = viewGroup3222;
                i01VarArr3[r3] = i01Var3222;
                i01Var3222.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                i01VarArr3[0].E();
                T = LaunchActivity.T();
                if (!cn.S1()) {
                }
                i01VarArr3[0].show();
                return i01VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                yg0Var2.setImageDrawable(new aeb(yg0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(yg0Var2, mgf.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(yg0Var2.getImageReceiver(), starsTransaction.stargift, j38.p2);
                j6.addView(yg0Var2, mgf.t(j38.p2, j38.p2, 17, 0, -8, 0, 10));
            }
        }
        h8cVar2 = h8cVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = l8c.d5;
        rl4.w(textView3, i3, h8cVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z4, starsTransaction2));
        TextView l2 = dg9.l(linearLayout, textView3, mgf.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(cn.o());
        l2.setGravity(17);
        n9c.X(l2, !positive ? l8c.dk : l8c.fk, h8cVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        l2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!starsTransaction2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, mgf.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        i01VarArr2 = i01VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            n9c.X(textView22, i3, h8cVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, mgf.t(-1, -2, 17, 36, 0, 36, 4));
        }
        r3c r3cVar9222 = new r3c(context2, h8cVar2);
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
        r3cVar2.e(xo6.Z(2131742126, xo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xo6.L0(2131744410));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(r3cVar2, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        f81 f81Var2222 = new f81(context3, h8cVar3);
        f81Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(f81Var2222, mgf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        i01 i01Var32222 = i01Var;
        i01Var32222.Q = viewGroup32222;
        i01VarArr3[r3] = i01Var32222;
        i01Var32222.U0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        i01VarArr3[0].E();
        T = LaunchActivity.T();
        if (!cn.S1()) {
        }
        i01VarArr3[0].show();
        return i01VarArr3[0];
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, h8c h8cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, h8cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, h8c h8cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = pq7.v1(i).B1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, h8cVar);
    }

    @Override // hd5
    public final void A0(boolean z) {
        fp0 fp0Var = this.d0;
        if (fp0Var == null || fp0Var.f == z) {
            return;
        }
        fp0Var.a(z, true);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.b0;
        float f = fp0Var == null ? 0.0f : fp0Var.e;
        fp0 fp0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fp0Var2 != null ? fp0Var2.e : 0.0f)) * cn.M(44.0f)));
    }

    @Override // hd5
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        s3b s3bVar = this.Y;
        this.i0 = s3bVar != null && s3bVar.i0;
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.T >= 0) {
            this.U -= uo9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        uo9 uo9Var = this.c;
        if (uo9Var == null || this.Y == null || uo9Var.getLayoutParams() == null) {
            return;
        }
        int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
        int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
        cn.z3(this.c, 0, z, 0, z2);
        uo9 uo9Var2 = this.c;
        int i = -z;
        uo9Var2.setPadding(uo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, suc sucVar) {
        uo9 uo9Var;
        w1("FILL_BEFORE");
        s3b s3bVar = this.Y;
        boolean z = s3bVar != null && s3bVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        ygb v = ygb.v(this.currentAccount, false);
        wb wbVar = (wb) super.w0(getParentActivity());
        htc htcVar = new htc(-2);
        htcVar.c = wbVar;
        arrayList.add(htcVar);
        arrayList.add(htc.k(this.m0));
        f81 f81Var = this.v0;
        if (f81Var != null) {
            f81Var.setVisibility(getMessagesController().r4.L2.f ? 0 : 8);
        }
        arrayList.add(htc.E(null));
        if (getMessagesController().r4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(l8c.dk), jd2.i0(xo6.M0(2131743212, null)), xo6.M0(2131743213, null)));
            arrayList.add(htc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(htc.v(xo6.M0(2131744653, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = uib.b;
                htc M = htc.M(uib.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(htc.q(arrayList.size(), 33));
            } else if (!v.y) {
                htc c = htc.c(-3, R.drawable.arrow_more, xo6.M0(2131744652, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(htc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(htc.n(this.Z, -2));
            if (z && (uo9Var = this.c) != null) {
                uo9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(htc.m(this.k0));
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
        htc G;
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
        final dib dibVar;
        final i01[] i01VarArr;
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
            ygb.v(this.currentAccount, false).r();
            g85.c1(true, km0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            ygb.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (pq7.v1(this.currentAccount).A2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new rj1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(oib.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                ygb.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new nn7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(uib.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            h8c resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            i01 j2 = j19.j(parentActivity, false, 1, resourceProvider);
            i01[] i01VarArr2 = new i01[1];
            LinearLayout m = rl4.m(parentActivity, 1);
            m.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, mgf.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            dib dibVar2 = new dib(zArr3, i01VarArr2);
            j38.f(i7).a(dibVar2, j38.G3);
            long n = km3.n(starsSubscription.peer);
            yg0 yg0Var = new yg0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(n));
                String r = uwc.r(a2);
                boolean v = uwc.v(a2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                chat = a2;
            } else {
                i2 = i8;
                zArr = zArr3;
                TLRPC.Chat N0 = pq7.v1(i7).N0(Long.valueOf(-n));
                str = N0 == null ? "" : N0.title;
                z = false;
                z2 = false;
                chat = N0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                yg0Var.setRoundRadius(cn.M(21.0f));
                zArr2 = zArr;
                yg0Var.q(xz5.p(kld.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                yg0Var.setRoundRadius(cn.M(50.0f));
                le0 le0Var = new le0((h8c) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat N02 = pq7.v1(i7).N0(Long.valueOf(-n));
                    le0Var.p(N02);
                    yg0Var.g(N02, le0Var);
                    frameLayout.addView(yg0Var, mgf.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    n9c.x(frameLayout, drawable, l8c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, mgf.e(28, 28, 17));
                        imageView.setTranslationX(cn.M(34.0f));
                        imageView.setTranslationY(cn.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, mgf.e(28, 28, 17));
                        imageView2.setTranslationX(cn.M(34.0f));
                        imageView2.setTranslationY(cn.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    rl4.w(textView, l8c.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(xo6.M0(2131744421, null));
                    }
                    m.addView(textView, mgf.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    n9c.X(textView2, l8c.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, xo6.a0(null, null, 2131744433, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, xo6.a0(null, null, 2131744433, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 4));
                    r3c r3cVar = new r3c(parentActivity, resourceProvider);
                    vj6 vj6Var = new vj6(parentActivity, resourceProvider);
                    vj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                    vj6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = l8c.Rc;
                    n9c.X(vj6Var, i9, resourceProvider);
                    n9c.G(vj6Var, i9, resourceProvider);
                    vj6Var.setTextSize(1, 14.0f);
                    vj6Var.setSingleLine(true);
                    vj6Var.setDisablePaddingsOffsetY(true);
                    af0 af0Var = new af0(24.0f, i7, vj6Var);
                    if (i2 < 0) {
                        TLRPC.User a22 = pq7.v1(i7).a2(Long.valueOf(n));
                        z3 = a22 == null || uwc.z(a22);
                        str4 = uwc.r(a22);
                        af0Var.e(a22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat N03 = pq7.v1(i7).N0(Long.valueOf(-n));
                        if (N03 == null) {
                            z3 = true;
                        } else {
                            str4 = N03.title;
                            z3 = false;
                        }
                        af0Var.b(N03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new eib(i01VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    vj6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        r3cVar.m(vj6Var, xo6.M0(i2 < 0 ? 2131744445 : z ? 2131744455 : 2131744460, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        r3cVar.g(xo6.M0(z ? 2131744453 : 2131744458, null), starsSubscription.title, null, null);
                    }
                    r3cVar.g(xo6.M0(2131744426, str3), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), xo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744419;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744420 : 2131744418;
                    }
                    r3cVar.g(xo6.M0(i4, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), xo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(r3cVar, mgf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    vj6 vj6Var2 = new vj6(activity2, resourceProvider);
                    int i10 = l8c.t6;
                    n9c.X(vj6Var2, i10, resourceProvider);
                    n9c.G(vj6Var2, i9, resourceProvider);
                    vj6Var2.setTextSize(1, 14.0f);
                    vj6Var2.setText(cn.R2(xo6.M0(2131744376, null), -1, 0, new p9(activity2, (byte) 5), null));
                    vj6Var2.setGravity(17);
                    m.addView(vj6Var2, mgf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        dibVar = dibVar2;
                        i01VarArr = i01VarArr2;
                        i5 = i7;
                        vj6 vj6Var3 = new vj6(activity2, resourceProvider);
                        n9c.X(vj6Var3, i10, resourceProvider);
                        n9c.G(vj6Var3, i9, resourceProvider);
                        vj6Var3.setTextSize(1, 14.0f);
                        vj6Var3.setText(xo6.a0(null, null, 2131744435, xo6.u(starsSubscription.until_date, false)));
                        vj6Var3.setSingleLine(false);
                        vj6Var3.setMaxLines(4);
                        vj6Var3.setGravity(17);
                        m.addView(vj6Var3, mgf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            f81 f81Var = new f81(resourceProvider, activity2, true);
                            f81Var.setRoundRadius(24);
                            r5 = 0;
                            f81Var.i(xo6.M0(2131744461, null), false, true);
                            m.addView(f81Var, mgf.o(-1, 48));
                            f81Var.setOnClickListener(new qb3(f81Var, starsSubscription, i5, i01VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = m;
                            i01VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: shb
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    j38.f(i5).n(dibVar, j38.G3);
                                }
                            });
                            i01VarArr[r5].E();
                            T = LaunchActivity.T();
                            if (!cn.S1() && !cn.w1(T)) {
                                i01VarArr[r5].U(T);
                            }
                            i01VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        vj6 vj6Var4 = new vj6(activity2, resourceProvider);
                        n9c.X(vj6Var4, i10, resourceProvider);
                        n9c.G(vj6Var4, i9, resourceProvider);
                        vj6Var4.setTextSize(1, 14.0f);
                        vj6Var4.setText(xo6.a0(null, null, z2 ? 2131744456 : 2131744431, xo6.u(starsSubscription.until_date, false)));
                        vj6Var4.setSingleLine(false);
                        vj6Var4.setMaxLines(4);
                        vj6Var4.setGravity(17);
                        m.addView(vj6Var4, mgf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        f81 f81Var2 = new f81(resourceProvider, activity2, true);
                        f81Var2.i(xo6.M0(z2 ? 2131744457 : 2131744432, null), false, true);
                        m.addView(f81Var2, mgf.o(-1, 48));
                        dibVar = dibVar2;
                        i01VarArr = i01VarArr2;
                        qhb qhbVar = new qhb(f81Var2, i7, starsSubscription, i01VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        f81Var2.setOnClickListener(qhbVar);
                    } else {
                        dibVar = dibVar2;
                        i01VarArr = i01VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            vj6 vj6Var5 = new vj6(activity2, resourceProvider);
                            n9c.X(vj6Var5, l8c.fk, resourceProvider);
                            n9c.G(vj6Var5, i9, resourceProvider);
                            vj6Var5.setTextSize(1, 14.0f);
                            vj6Var5.setText(xo6.M0(z ? 2131744454 : 2131744459, null));
                            vj6Var5.setSingleLine(false);
                            vj6Var5.setMaxLines(4);
                            vj6Var5.setGravity(17);
                            m.addView(vj6Var5, mgf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            vj6 vj6Var6 = new vj6(activity2, resourceProvider);
                            n9c.X(vj6Var6, l8c.fk, resourceProvider);
                            n9c.G(vj6Var6, i9, resourceProvider);
                            vj6Var6.setTextSize(1, 14.0f);
                            vj6Var6.setText(xo6.M0(2131744448, null));
                            vj6Var6.setSingleLine(false);
                            vj6Var6.setMaxLines(4);
                            vj6Var6.setGravity(17);
                            m.addView(vj6Var6, mgf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                f81 f81Var3 = new f81(resourceProvider, activity2, true);
                                f81Var3.i(xo6.M0(2131744430, null), false, true);
                                m.addView(f81Var3, mgf.o(-1, 48));
                                f81Var3.setOnClickListener(new xf(f81Var3, starsSubscription, i5, i01VarArr, chat4, str2));
                            }
                        } else {
                            vj6 vj6Var7 = new vj6(activity2, resourceProvider);
                            n9c.X(vj6Var7, i10, resourceProvider);
                            n9c.G(vj6Var7, i9, resourceProvider);
                            vj6Var7.setTextSize(1, 14.0f);
                            vj6Var7.setText(xo6.a0(null, null, 2131744451, xo6.u(starsSubscription.until_date, false)));
                            vj6Var7.setSingleLine(false);
                            vj6Var7.setMaxLines(4);
                            vj6Var7.setGravity(17);
                            m.addView(vj6Var7, mgf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final f81 f81Var4 = new f81(resourceProvider, activity2, false);
                            f81Var4.i(xo6.M0(2131744452, null), false, true);
                            f81Var4.setTextColorKey(l8c.fk);
                            m.addView(f81Var4, mgf.o(-1, 48));
                            f81Var4.setOnClickListener(new View.OnClickListener() { // from class: rhb
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final f81 f81Var5 = f81Var4;
                                    if (f81Var5.U) {
                                        return;
                                    }
                                    f81Var5.setLoading(true);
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
                                    final i01[] i01VarArr3 = i01VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: whb
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            cn.g3(new e08(i11, f81Var5, tLObject, starsSubscription2, z4, z5, i01VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = m;
                    i01VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: shb
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            j38.f(i5).n(dibVar, j38.G3);
                        }
                    });
                    i01VarArr[r5].E();
                    T = LaunchActivity.T();
                    if (!cn.S1()) {
                        i01VarArr[r5].U(T);
                    }
                    i01VarArr[r5].show();
                }
                TLRPC.User a23 = pq7.v1(i7).a2(Long.valueOf(n));
                le0Var.q(a23);
                yg0Var.g(a23, le0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(yg0Var, mgf.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            n9c.x(frameLayout, drawable3, l8c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            rl4.w(textView3, l8c.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, mgf.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            n9c.X(textView22, l8c.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, mgf.t(-1, -2, 17, 20, 0, 20, 4));
            r3c r3cVar2 = new r3c(parentActivity, resourceProvider);
            vj6 vj6Var8 = new vj6(parentActivity, resourceProvider);
            vj6Var8.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
            vj6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = l8c.Rc;
            n9c.X(vj6Var8, i92, resourceProvider);
            n9c.G(vj6Var8, i92, resourceProvider);
            vj6Var8.setTextSize(1, 14.0f);
            vj6Var8.setSingleLine(true);
            vj6Var8.setDisablePaddingsOffsetY(true);
            af0 af0Var2 = new af0(24.0f, i7, vj6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(af0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new eib(i01VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            vj6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            r3cVar2.g(xo6.M0(2131744426, str3), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), xo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744419;
            r3cVar2.g(xo6.M0(i4, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), xo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(r3cVar2, mgf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            vj6 vj6Var22 = new vj6(activity22, resourceProvider);
            int i102 = l8c.t6;
            n9c.X(vj6Var22, i102, resourceProvider);
            n9c.G(vj6Var22, i92, resourceProvider);
            vj6Var22.setTextSize(1, 14.0f);
            vj6Var22.setText(cn.R2(xo6.M0(2131744376, null), -1, 0, new p9(activity22, (byte) 5), null));
            vj6Var22.setGravity(17);
            m.addView(vj6Var22, mgf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            j2.Q = m;
            i01VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: shb
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    j38.f(i5).n(dibVar, j38.G3);
                }
            });
            i01VarArr[r5].E();
            T = LaunchActivity.T();
            if (!cn.S1()) {
            }
            i01VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (pq7.v1(this.currentAccount).A2()) {
            i5.b(this.currentAccount);
        } else {
            new tib(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new tib(context, this.resourceProvider).show();
    }

    public final void X0() {
        ygb.v(this.currentAccount, false).r();
        g85.c1(true, km0.a(this.currentAccount).b());
    }

    public final void Y0(htc htcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d61.b0(this).I(R.raw.stars_topup, xo6.M0(2131744609, null), cn.W2(xo6.G((int) htcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                ygb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d61.b0(this).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
            }
        }
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.K = false;
        this.I = cn.M(238.0f);
        s3b s3bVar = new s3b(context);
        this.Y = s3bVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        s3bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            hx5 hx5Var = this.parentLayout;
            this.f0 = (hx5Var == null || !((ActionBarLayout) hx5Var).W0) ? cn.m : 0;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new eg9(this, (byte) 17));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s3b s3bVar2 = this.Y;
        s3bVar2.getClass();
        byte b2 = 9;
        this.Z = new x79(b2, context, s3bVar2);
        this.X = new cjb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new x79((byte) 10, context, this);
        super.createView(context);
        gd5 gd5Var = this.s;
        getBaseSimpleGlass().j(gd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new yhb(gd5Var, b), b2);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        s3b s3bVar3 = this.Y;
        s3bVar3.addView(this.a0, s3bVar3.indexOfChild(view), mgf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        chb chbVar = new chb(this, b);
        m93 m93Var = m93.h;
        fp0 fp0Var = new fp0(0, chbVar, m93Var, 380L, false);
        this.b0 = fp0Var;
        this.c0 = new fp0(1, new chb(this, c4 == true ? 1 : 0), m93Var, 380L, false);
        this.d0 = new fp0(2, new chb(this, (byte) 2), m93Var, 380L, false);
        fp0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ucb(this, c3 == true ? 1 : 0));
        z1();
        io0 c5 = getBaseSimpleGlass().c.c(view, null, false);
        c5.q(fie.m(this.resourceProvider));
        c5.r(cn.M(9.66f));
        c5.s(cn.M(18.0f));
        view.setBackground(c5);
        hx5 hx5Var2 = this.parentLayout;
        if (hx5Var2 != null && ((ActionBarLayout) hx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        q25 q25Var = new q25(context, 1, 2);
        this.W = q25Var;
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, mgf.d(j38.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(xo6.M0(2131743661, null), cn.H2(cn.R2(xo6.M0(2131743658, null), -1, 0, new bj1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93Var);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setOnItemClickListener(new ng9(this, (byte) 13));
        ps4 ps4Var = new ps4(getParentActivity());
        this.l0 = ps4Var;
        this.s.addView(ps4Var, mgf.c(-1.0f, -1));
        ygb v = ygb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(24.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        n9c.U(this.o0, l8c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        e06 e06Var = new e06(42.0f, this.currentAccount, this.o0);
        vj9 vj9Var = new vj9(R.raw.star_reaction, cn.M(42.0f), cn.M(42.0f));
        ImageReceiver imageReceiver = e06Var.b;
        imageReceiver.f0(vj9Var);
        imageReceiver.L(2);
        e06Var.f = false;
        e06Var.h = -cn.M(3.0f);
        this.n0.setSpan(e06Var, 0, 1, 33);
        this.m0.addView(this.o0, mgf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(xo6.M0(2131742133, null));
        n9c.X(this.p0, l8c.t6, this.resourceProvider);
        this.m0.addView(this.p0, mgf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        if6 if6Var = new if6((byte) 27, getParentActivity(), this);
        this.r0 = if6Var;
        frameLayout2.addView(if6Var);
        f81 f81Var = new f81(this.resourceProvider, getParentActivity(), true);
        this.s0 = f81Var;
        f81Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: jhb
            public final /* synthetic */ djb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                djb djbVar = this.b;
                switch (b3) {
                    case 0:
                        djbVar.V0(context2);
                        break;
                    default:
                        djbVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, mgf.e(-1, 48, j38.D1));
        z8c z8cVar = new z8c((byte) 19, getParentActivity(), this);
        this.t0 = z8cVar;
        frameLayout2.addView(z8cVar);
        f81 f81Var2 = new f81(this.resourceProvider, getParentActivity(), true);
        this.u0 = f81Var2;
        f81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new pr2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131744415, null));
        this.u0.i(spannableStringBuilder, false, true);
        f81 f81Var3 = this.u0;
        final char c6 = c2 == true ? 1 : 0;
        f81Var3.setOnClickListener(new View.OnClickListener(this) { // from class: jhb
            public final /* synthetic */ djb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                Context context2 = context;
                djb djbVar = this.b;
                switch (b3) {
                    case 0:
                        djbVar.V0(context2);
                        break;
                    default:
                        djbVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, mgf.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        f81 f81Var4 = new f81(this.resourceProvider, getParentActivity(), true);
        this.q0 = f81Var4;
        f81Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new pr2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131744472, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: ohb
            public final /* synthetic */ djb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                djb djbVar = this.b;
                switch (b3) {
                    case 0:
                        djbVar.presentFragment(new wv0(0, djbVar.getUserConfig().e()));
                        break;
                    default:
                        djbVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, mgf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, mgf.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        f81 f81Var5 = new f81(this.resourceProvider, getParentActivity(), false);
        this.v0 = f81Var5;
        f81Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new pr2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) xo6.M0(2131743659, null));
        this.v0.i(spannableStringBuilder3, false, true);
        f81 f81Var6 = this.v0;
        final char c7 = c == true ? 1 : 0;
        f81Var6.setOnClickListener(new View.OnClickListener(this) { // from class: ohb
            public final /* synthetic */ djb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c7;
                djb djbVar = this.b;
                switch (b3) {
                    case 0:
                        djbVar.presentFragment(new wv0(0, djbVar.getUserConfig().e()));
                        break;
                    default:
                        djbVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, mgf.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        gw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.B3;
        int i4 = j38.G3;
        int i5 = j38.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
            return;
        }
        if (i == i5) {
            ygb v = ygb.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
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
        if (i == j38.E3) {
            x1();
        } else if (i == j38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s3b s3bVar = this.Y;
        return s3bVar == null || motionEvent == null || s3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // hd5
    public final void o0() {
        s3b s3bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (s3bVar = this.Y) != null && this.e0 != -1) {
            s3bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.B3);
        j38.f(this.currentAccount).b(this, j38.E3);
        j38.f(this.currentAccount).b(this, j38.F3);
        j38.f(this.currentAccount).b(this, j38.G3);
        j38.f(this.currentAccount).b(this, j38.I3);
        ygb.v(this.currentAccount, false).Q(true);
        ygb.v(this.currentAccount, false).P();
        ygb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        uo9 uo9Var = this.c;
        if (uo9Var != null) {
            uo9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.B3);
        j38.f(this.currentAccount).n(this, j38.E3);
        j38.f(this.currentAccount).n(this, j38.F3);
        j38.f(this.currentAccount).n(this, j38.G3);
        j38.f(this.currentAccount).n(this, j38.I3);
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        q25 q25Var = this.W;
        if (q25Var != null) {
            q25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q25 q25Var = this.W;
        if (q25Var != null) {
            q25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // hd5
    public final void p0() {
        this.s.addView(this.Y, mgf.c(-1.0f, -1));
        this.Y.v(this.c, new chb(this, (byte) 3));
        s3b s3bVar = this.Y;
        cjb cjbVar = this.X;
        s3bVar.y(cjbVar, cjbVar.b, new vga((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // hd5
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new mz8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // hd5
    public final di6 s0(Context context) {
        s3b s3bVar = this.Y;
        s3bVar.getClass();
        return new dk2((Object) s3bVar, (byte) 5);
    }

    @Override // hd5
    public final teb t0() {
        return new iib(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hd5
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = j19.p("Stars event=", str, " row=");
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
            x79 x79Var = this.Z;
            p.append((x79Var == null || x79Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            x79 x79Var2 = this.Z;
            p.append(x79Var2 == null ? 0 : x79Var2.getTop());
            p.append(" boundaryHeight=");
            x79 x79Var3 = this.Z;
            p.append(x79Var3 != null ? x79Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            s3b s3bVar = this.Y;
            if (s3bVar.a) {
                s3bVar.b = Math.max(s3bVar.b, 30);
                s3bVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        ygb v = ygb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(xo6.M0(v.m().amount > 0 ? 2131744600 : 2131744601, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // hd5
    public final float y0() {
        uo9 uo9Var = this.c;
        if (uo9Var == null) {
            return 0.0f;
        }
        return uo9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        if6 if6Var = this.r0;
        if (z2) {
            if6Var.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: vhb
                public final /* synthetic */ djb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    djb djbVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                djbVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                djbVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: vhb
                public final /* synthetic */ djb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    djb djbVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                djbVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                djbVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        if6Var.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // hd5
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = cn.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
