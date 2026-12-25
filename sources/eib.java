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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class eib extends ed5 implements r28 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public o25 W;
    public dib X;
    public s2b Y;
    public a79 Z;
    public View a0;
    public ep0 b0;
    public ep0 c0;
    public ep0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public a79 k0;
    public ns4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public TextView p0;
    public d81 q0;
    public ff6 r0;
    public d81 s0;
    public r7c t0;
    public d81 u0;
    public d81 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final gab j0 = new gab((Object) this, (byte) 8);

    public eib() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        eyc c;
        if (z && (charSequence instanceof Spanned)) {
            for (nr2 nr2Var : (nr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nr2.class)) {
                Drawable drawable = nr2Var.c;
                if (drawable != null && !(drawable instanceof eyc) && (c = eyc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(nr2Var.c.getBounds());
                    nr2Var.c = c;
                    nr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(l2c l2cVar, int i, TL_stars.StarGift starGift, z6c z6cVar) {
        TextView textView = (TextView) ((i2c) l2cVar.g(uo6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        do6 do6Var = new do6(textView, cn.M(90.0f), 0, z6cVar);
        do6Var.a(d7c.q1(0.21f, textView.getPaint().getColor()), d7c.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(do6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? uo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : uo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? uo6.H(',', "Gift2Availability2ValueNone", i3) : uo6.K("Gift2Availability4Value", i2, ',', uo6.E(i3, ',')));
                return;
            }
        }
        final zfb v = zfb.v(i, false);
        final long j = starGift.id;
        final yw9 yw9Var = new yw9(textView, (byte) 16);
        final boolean[] zArr = {false};
        final r28[] r28VarArr = new r28[1];
        r28VarArr[0] = new r28() { // from class: lfb
            @Override // r28
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                zfb zfbVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = v28.L3) || (G = (zfbVar = zfb.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                v28.f(zfbVar.a).n(r28VarArr[0], i6);
                yw9Var.a(G);
            }
        };
        int i4 = v.a;
        v28 f = v28.f(i4);
        r28 r28Var = r28VarArr[0];
        int i5 = v28.L3;
        f.a(r28Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            v28.f(i4).n(r28VarArr[0], i5);
            yw9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new hhb(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(uo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(uo6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(uo6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(uo6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + cn.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(uo6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) uo6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(uo6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131744537, null));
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
        return (j < 0 ? "-" : "").concat(uo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return uo6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return uo6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return uo6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            return uo6.M0(starsTransaction.reaction ? 2131744397 : 2131744398, null);
        }
        if (starsTransaction.paid_message) {
            return uo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return uo6.M0(2131744412, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return uo6.M0(2131744657, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return uo6.a0(null, null, 2131744614, fc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return uo6.M0(2131749796, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return uo6.M0(z3 ? 2131749795 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return uo6.M0(z3 ? 2131749798 : starsAmount.amount > 0 ? 2131749797 : starsTransaction.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return uo6.M0(2131744616, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return uo6.M0(2131744546, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return uo6.M0(lvc.D(cq7.w1(i).b2(Long.valueOf(im3.n(starsTransaction.sent_by)))) ? 2131744554 : 2131744555, null);
            }
            return uo6.M0(2131744555, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = im3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = yuc.w0;
            if (n >= 0) {
                return lvc.r(cq7.w1(i5).b2(Long.valueOf(n)));
            }
            TLRPC.Chat O0 = cq7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? uo6.M0(2131744414, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? uo6.M0(2131744415, null) : uo6.M0(2131744376, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744404;
                return uo6.M0(i2, null);
            }
        }
        i2 = 2131744374;
        return uo6.M0(i2, null);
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
        nr2 nr2Var = new nr2(R.drawable.diamond, 0);
        nr2Var.d = false;
        nr2Var.r = 0.0f;
        nr2Var.s = f2;
        nr2Var.K = f3;
        nr2Var.L = f;
        nr2Var.M = f;
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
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

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, nr2[] nr2VarArr) {
        return g1(false, charSequence, f, nr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, nr2[] nr2VarArr) {
        return g1(z, charSequence, f, nr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, nr2[] nr2VarArr, float f2, float f3, float f4) {
        nr2 nr2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (nr2VarArr == null || (nr2Var = nr2VarArr[0]) == null) {
            nr2Var = new nr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (nr2VarArr != null) {
                nr2VarArr[0] = nr2Var;
            }
        }
        nr2Var.r = f2;
        nr2Var.s = f3;
        nr2Var.K = f4;
        if (z) {
            nr2Var.d = false;
            float f5 = f * 0.2f;
            nr2Var.L = f5;
            nr2Var.M = f5;
        } else {
            nr2Var.L = f;
            nr2Var.M = f;
        }
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, nr2[] nr2VarArr) {
        nr2 nr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (nr2VarArr == null || (nr2Var = nr2VarArr[0]) == null) {
            nr2Var = new nr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            nr2Var.L = f;
            nr2Var.M = f;
        }
        if (z) {
            nr2Var.d = false;
        }
        if (nr2VarArr != null) {
            nr2VarArr[0] = nr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, nr2[] nr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, nr2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, nr2[] nr2VarArr) {
        int i;
        String str;
        nr2 nr2Var;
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
        if (nr2VarArr != null) {
            nr2Var = nr2VarArr[0];
            if (nr2Var == null) {
                if (nr2VarArr.length > 0) {
                    nr2Var = new nr2(i, 0);
                    nr2VarArr[0] = nr2Var;
                }
            }
            nr2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            nr2Var.L = f;
            nr2Var.M = f;
            spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
            cn.M2(spannableStringBuilder, "⭐", "⭐️");
            cn.M2(spannableStringBuilder, "⭐", "⭐ ");
            cn.M2(spannableStringBuilder, spannableString, "⭐");
            cn.M2(spannableStringBuilder, "XTR", "XTR ");
            cn.M2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        nr2Var = new nr2(i, 0);
        nr2Var.d = false;
        if (z) {
        }
        nr2Var.L = f;
        nr2Var.M = f;
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static vgb k1(yg0 yg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final rq3 rq3Var = new rq3(z, i, str, imageReceiver, new boolean[1]);
        rq3Var.run();
        final byte b2 = 0;
        return new vgb(v28.f(i).h(yg0Var, z ? v28.a3 : v28.Z2, new cxc() { // from class: ugb
            @Override // cxc
            public final void a(Object obj) {
                byte b3 = b2;
                rq3 rq3Var2 = rq3Var;
                switch (b3) {
                    case 0:
                        rq3Var2.run();
                        break;
                    default:
                        rq3Var2.run();
                        break;
                }
            }
        }), v28.f(i).h(yg0Var, v28.A0, new cxc() { // from class: ugb
            @Override // cxc
            public final void a(Object obj) {
                byte b3 = b;
                rq3 rq3Var2 = rq3Var;
                switch (b3) {
                    case 0:
                        rq3Var2.run();
                        break;
                    default:
                        rq3Var2.run();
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
        TLRPC.PhotoSize y = mk4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(tz5.b(document), pl4.o(i, i, "_"), tz5.c(y, document), pl4.o(i, i, "_"), fw3.d(document.thumbs, d7c.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static vgb o1(yg0 yg0Var, ImageReceiver imageReceiver, int i) {
        return k1(yg0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(yg0 yg0Var, ImageReceiver imageReceiver, long j) {
        k1(yg0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, z6c z6cVar) {
        int i2;
        if (context == null) {
            return;
        }
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(0, cn.M(20.0f), 0, cn.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, eff.t(-1, v28.f2, 7, 0, 0, 0, 10));
        jhb jhbVar = new jhb(context, 70, 0);
        frameLayout.addView(jhbVar, eff.c(-1.0f, -1));
        o25 o25Var = new o25(context, 1, 2);
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        o25Var.setStarParticlesView(jhbVar);
        frameLayout.addView(o25Var, eff.d(v28.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        o25Var.setPaused(false);
        TextView textView = new TextView(context);
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        h01[] h01VarArr = new h01[1];
        textView.setText(uo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = hd9.l(j2, textView, eff.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(d7c.Z(cn.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(cn.M(4.0f), 0, cn.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(cn.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(uo6.H(' ', "BoostingBoostsCount", i3)));
        nr2 nr2Var = new nr2(R.drawable.mini_boost_badge, 2);
        float M = cn.M(0.66f);
        nr2Var.r = 0.0f;
        nr2Var.s = M;
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, eff.t(-2, 20, 17, 20, 4, 20, 4));
        l2c l2cVar = new l2c(context, z6cVar);
        l2cVar.o(uo6.M0(2131753582, null), i, j, new hgb(h01VarArr, j, (byte) 6));
        l2cVar.g(uo6.M0(2131753581, null), uo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = uo6.M0(2131753570, null);
            String M02 = uo6.M0(2131753569, null);
            i2 = 1;
            wxa wxaVar = new wxa((Object) h01VarArr, j, (Object) boost, (byte) 3);
            h01VarArr = h01VarArr;
            l2cVar.j(M0, M02, wxaVar);
        } else {
            i2 = 1;
        }
        String M03 = uo6.M0(2131753617, null);
        String format = uo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = uo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        l2cVar.g(M03, uo6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = uo6.M0(2131753562, null);
        String format3 = uo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = uo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        l2cVar.g(M04, uo6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(l2cVar, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        tj6 tj6Var = new tj6(context, z6cVar);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setTextSize(i2, 14.0f);
        tj6Var.setText(cn.R2(uo6.M0(2131744379, null), -1, 0, new zi1(context, b), null));
        tj6Var.setGravity(17);
        j2.addView(tj6Var, eff.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.i(uo6.M0(2131747396, null), false, true);
        d81Var.setOnClickListener(new g5(h01VarArr, (byte) 5));
        j2.addView(d81Var, eff.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        h01VarArr[0] = h;
        h.U0 = false;
        h.E();
        e T = LaunchActivity.T();
        if (!cn.S1() && !cn.w1(T)) {
            h01VarArr[0].U(T);
        }
        o25Var.setPaused(false);
        h01VarArr[0].show();
        h01VarArr[0].m(new gab((Object) o25Var, (byte) 9));
    }

    public static ula r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, vwc vwcVar, z6c z6cVar) {
        kl klVar = kl.a;
        ula ulaVar = new ula(context, z6cVar, i, tL_starGiftUnique == null ? jl.h(cq7.w1(i).r4.o.f(), klVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(kl.b) : tL_starGiftUnique.getResellAmount(klVar), new ut9(vwcVar, r8, (byte) 21));
        ula[] ulaVarArr = {ulaVar};
        ulaVar.show();
        return ulaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final vwc vwcVar, z6c z6cVar) {
        h01[] h01VarArr;
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        d81 d81Var = null;
        textView.setText(uo6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i = d7c.A6;
        f8c.X(textView, i, z6cVar);
        linearLayout.addView(textView, eff.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        da8 da8Var = new da8(context, z6cVar);
        da8Var.setForceForceUseCenter(true);
        da8Var.setText(uo6.M0(2131747298, null));
        da8Var.setLeftPadding(cn.M(36.0f));
        f8c.X(editTextBoldCursor, i, z6cVar);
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
        f8c.C(editTextBoldCursor, d7c.fg, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        editTextBoldCursor.setGravity(uo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new mw0(da8Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, eff.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, eff.p(-1, -2, 1.0f, v28.D1));
        da8Var.e(editTextBoldCursor);
        da8Var.addView(linearLayout2, eff.e(-1, -2, 48));
        linearLayout.addView(da8Var, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        f8c.X(textView2, d7c.u6, null);
        da8Var.addView(textView2, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        tj6 tj6Var = new tj6(context, null);
        tj6Var.setText(cn.H2(cn.R2(uo6.M0(2131747300, null), -1, 0, new zi1(context, (byte) 18), null), true));
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        linearLayout.addView(tj6Var, eff.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d81 g = bxb.g(24, z6cVar, context, true);
        g.i(uo6.M0(j > 0 ? 2131747296 : 2131747302, null), false, true);
        linearLayout.addView(g, eff.o(-1, 48));
        if (j > 0 && z) {
            d81 g2 = bxb.g(24, z6cVar, context, false);
            g2.i(uo6.M0(2131747301, null), false, false);
            linearLayout.addView(g2, eff.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            d81Var = g2;
        }
        h.Q = linearLayout;
        final h01[] h01VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new ihb(editTextBoldCursor, da8Var, j, z, g, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ngb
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
                vwcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new qgb(editTextBoldCursor2, h01VarArr2, (byte) 1));
                return true;
            }
        });
        ogb ogbVar = new ogb(zArr, vwcVar, editTextBoldCursor, g, h01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(ogbVar);
        if (d81Var != null) {
            d81 d81Var2 = d81Var;
            ogb ogbVar2 = new ogb(zArr, vwcVar, d81Var2, editTextBoldCursor2, h01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            h01VarArr = h01VarArr2;
            d81Var2.setOnClickListener(ogbVar2);
        } else {
            h01VarArr = h01VarArr2;
        }
        h01VarArr[0].E();
        h01VarArr[0].setOnDismissListener(new xm4(editTextBoldCursor2, (byte) 3));
        h01VarArr[0].show();
        e R = LaunchActivity.R();
        cn.h3(new qgb(h01VarArr, editTextBoldCursor2), R instanceof wx1 ? ((wx1) R).ma() : false ? 200L : 80L);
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
    public static h01 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final z6c z6cVar) {
        boolean z2;
        h01 h01Var;
        h01[] h01VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        z6c z6cVar2;
        TLRPC.Peer peer;
        long j3;
        tz5 tz5Var;
        tz5 c;
        int i3;
        final h01[] h01VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        z6c z6cVar3;
        ViewGroup viewGroup;
        h01[] h01VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final h01[] h01VarArr4;
        l2c l2cVar;
        l2c l2cVar2;
        l2c l2cVar3;
        l2c l2cVar4;
        l2c l2cVar5;
        l2c l2cVar6;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        TL_stars.StarGift starGift2;
        ?? r3;
        e T;
        TLRPC.Chat O0;
        CharSequence charSequence2;
        int i6;
        int i7;
        tz5 tz5Var2;
        tz5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        l2c l2cVar7;
        h01[] h01VarArr5;
        final int i8;
        final h01[] h01VarArr6;
        int i9;
        long j4;
        l2c l2cVar8;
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
        h01 h01Var2 = new h01(z6cVar, context, false, false);
        h01Var2.E();
        h01[] h01VarArr7 = new h01[1];
        final LinearLayout j6 = hd9.j(context, 1);
        j6.setPadding(0, cn.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, cn.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                pn pnVar = new pn(cn.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                h01VarArr = h01VarArr7;
                h01Var = h01Var2;
                ahb ahbVar = new ahb(context, matrix, radialGradient, paint, pnVar);
                pnVar.l(ahbVar);
                pnVar.i(stargiftattributepattern.document, false);
                ahbVar.setOrientation(1);
                yg0 yg0Var = new yg0(context);
                n1(yg0Var.getImageReceiver(), starsTransaction.stargift, v28.p2);
                ahbVar.addView(yg0Var, eff.t(v28.p2, v28.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    slf.a(yg0Var);
                    yg0Var.setOnClickListener(new wf((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = eof.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                ahbVar.addView(b, eff.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = eof.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(uo6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                ahbVar.addView(b2, eff.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = eof.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b3, uo6.L0(2131744483));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b3, uo6.L0(2131744563));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b3, uo6.L0(2131744506));
                }
                b3.setText(spannableStringBuilder);
                ahbVar.addView(b3, eff.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(ahbVar, eff.o(-1, -2));
                z6cVar2 = z6cVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                str = "";
                z3 = z9;
                h01VarArr2 = h01VarArr;
                l2c l2cVar9 = new l2c(context2, z6cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            z71 z71Var = (z71) ((i2c) l2cVar9.e(uo6.L0(2131744673), uo6.L0(2131744680)).getChildAt(1)).getChildAt(0);
                            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                            tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            zfb.t(i).J(tL_inputSavedStarGiftUser, new qt2((Object) z71Var, i, (Object) context4, (Object) z6cVar2, (byte) 9));
                        }
                        TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                            long n = im3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer2).peer);
                            l2cVar9.o(uo6.L0(2131744663), i, n, new hgb(h01VarArr2, n, (byte) 5));
                            z6cVar3 = z6cVar;
                            l2cVar2 = l2cVar9;
                            i5 = i;
                            h01VarArr3 = h01VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            z6cVar3 = z6cVar;
                            l2cVar6 = l2cVar9;
                            h01VarArr3 = h01VarArr2;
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
                                String L02 = uo6.L0(2131750070);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750071;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                l2cVar9.j(L02, sb.toString(), new v79((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = yuc.h(i).e();
                            long n2 = im3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        l2cVar9.e(uo6.L0(starsTransaction6.refund ? 2131744675 : 2131744677), uo6.L0(2131744680));
                                    } else {
                                        l2cVar9.e(uo6.L0(starsTransaction6.refund ? 2131744677 : 2131744675), uo6.L0(2131744680));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    l2cVar9.e(uo6.L0(2131744676), uo6.L0(2131744680));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    l2cVar9.e(uo6.L0(2131744674), uo6.L0(2131744680));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                l2cVar9.e(uo6.L0(starsTransaction6.refund ? 2131744675 : 2131744679), uo6.L0(2131744680));
                                j4 = n2;
                                n2 = e;
                            } else {
                                l2cVar9.e(uo6.L0(starsTransaction6.refund ? 2131744678 : 2131744675), uo6.L0(2131744680));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                h01VarArr4 = h01VarArr2;
                                final byte b4 = 0;
                                z6cVar3 = z6cVar;
                                l2cVar8 = l2cVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                l2cVar8.o(uo6.L0(i9), i, j7, new Runnable() { // from class: mgb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        h01[] h01VarArr8 = h01VarArr4;
                                        switch (b5) {
                                            case 0:
                                                h01VarArr8[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle j10 = jz6.j(j9, "user_id");
                                                    if (j9 == j8) {
                                                        j10.putBoolean("my_profile", true);
                                                    }
                                                    j10.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(j10, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                h01VarArr8[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle j11 = jz6.j(j9, "user_id");
                                                    if (j9 == j8) {
                                                        j11.putBoolean("my_profile", true);
                                                    }
                                                    j11.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(j11, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                z6cVar3 = z6cVar;
                                l2cVar8 = l2cVar9;
                                viewGroup = linearLayout;
                                h01VarArr4 = h01VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final h01[] h01VarArr8 = h01VarArr4;
                                l2cVar8.o(uo6.L0(2131749802), i, j9, new Runnable() { // from class: mgb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        h01[] h01VarArr82 = h01VarArr8;
                                        switch (b52) {
                                            case 0:
                                                h01VarArr82[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle j10 = jz6.j(j92, "user_id");
                                                    if (j92 == j82) {
                                                        j10.putBoolean("my_profile", true);
                                                    }
                                                    j10.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(j10, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                h01VarArr82[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle j11 = jz6.j(j92, "user_id");
                                                    if (j92 == j82) {
                                                        j11.putBoolean("my_profile", true);
                                                    }
                                                    j11.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(j11, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                            l2c l2cVar10 = l2cVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    nr2[] nr2VarArr = new nr2[1];
                                    l2cVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), nr2VarArr), uo6.L0(2131744403));
                                    nr2 nr2Var = nr2VarArr[0];
                                    if (nr2Var != null) {
                                        nr2Var.y = d7c.u0(d7c.xi, z6cVar3);
                                    }
                                } else {
                                    l2cVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(uo6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), uo6.L0(2131744403));
                                }
                            }
                            i5 = i;
                            l2cVar5 = l2cVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            h01VarArr3 = h01VarArr4;
                            l2cVar2 = l2cVar5;
                        } else {
                            z6cVar3 = z6cVar;
                            viewGroup = linearLayout;
                            final h01[] h01VarArr9 = h01VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                l2cVar6 = l2cVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                h01VarArr3 = h01VarArr9;
                            } else {
                                long e2 = j == 0 ? yuc.h(i).e() : j;
                                final long n3 = im3.n(starsTransaction6.peer.peer);
                                TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = uo6.L0(2131744661);
                                        Runnable ggbVar = new ggb(h01VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (b22 == null || lvc.z(b22) || lvc.b(n3)) ? null : uo6.L0(2131750162);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: egb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                h01[] h01VarArr10 = h01VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        h01 h01Var3 = h01VarArr10[0];
                                                        Objects.requireNonNull(h01Var3);
                                                        new b95(context5, i8, n3, null, new yw9(h01Var3, (byte) 15)).show();
                                                        break;
                                                    default:
                                                        h01 h01Var4 = h01VarArr10[0];
                                                        Objects.requireNonNull(h01Var4);
                                                        new b95(context5, i8, n3, null, new yw9(h01Var4, (byte) 15)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        l2cVar7 = l2cVar9;
                                        h01VarArr6 = h01VarArr9;
                                        l2cVar7.n(L03, i8, n3, ggbVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        l2cVar7 = l2cVar9;
                                        h01VarArr6 = h01VarArr9;
                                    }
                                    final byte b7 = 0;
                                    l2cVar7.o(uo6.L0(2131744660), i8, e2, new Runnable() { // from class: fgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            h01[] h01VarArr10 = h01VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    h01VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", yuc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    h01VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", yuc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    h01VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", yuc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    h01VarArr5 = h01VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        l2cVar9.o(uo6.L0(2131744661), i, j10, new Runnable() { // from class: fgb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                h01[] h01VarArr10 = h01VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        h01VarArr10[0].dismiss();
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", yuc.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            T2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        h01VarArr10[0].dismiss();
                                                        e T3 = LaunchActivity.T();
                                                        if (T3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", yuc.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            T3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        h01VarArr10[0].dismiss();
                                                        e T4 = LaunchActivity.T();
                                                        if (T4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", yuc.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            T4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = uo6.L0(2131744660);
                                    Runnable ggbVar2 = new ggb(h01VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (b22 == null || lvc.z(b22) || lvc.b(n3)) ? null : uo6.L0(2131750162);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: egb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            h01[] h01VarArr10 = h01VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    h01 h01Var3 = h01VarArr10[0];
                                                    Objects.requireNonNull(h01Var3);
                                                    new b95(context, i, n3, null, new yw9(h01Var3, (byte) 15)).show();
                                                    break;
                                                default:
                                                    h01 h01Var4 = h01VarArr10[0];
                                                    Objects.requireNonNull(h01Var4);
                                                    new b95(context, i, n3, null, new yw9(h01Var4, (byte) 15)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    l2cVar7 = l2cVar9;
                                    h01VarArr5 = h01VarArr9;
                                    l2cVar7.n(L05, i, n3, ggbVar2, L06, runnable2);
                                }
                                l2cVar4 = l2cVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                h01VarArr3 = h01VarArr5;
                                context3 = context;
                                l2cVar = l2cVar4;
                                i5 = i;
                                l2cVar2 = l2cVar;
                            }
                        }
                    }
                    context3 = context;
                    l2cVar2 = l2cVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    z6cVar3 = z6cVar2;
                    viewGroup = linearLayout;
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction7.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n4 = im3.n(starsTransactionPeer3.peer);
                        if (starsTransaction7.paid_message) {
                            l2cVar9.o(uo6.L0(positive ? 2131750071 : 2131749802), i, n4, new hgb(h01VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                l2cVar9.e(j1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(uo6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), uo6.L0(2131744403));
                            }
                            l2cVar3 = l2cVar9;
                            h01VarArr3 = h01VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = im3.n(starsTransaction7.starref_peer);
                            l2cVar9.j(uo6.L0(2131744683), uo6.L0(2131744682), new hgb(h01VarArr2, j, (byte) 1));
                            l2cVar9.o(uo6.L0(2131744686), i, n5, new hgb(h01VarArr2, n5, (byte) 2));
                            l2cVar9.o(uo6.L0(2131744681), i, n4, new hgb(h01VarArr2, n4, (byte) 3));
                            l2c l2cVar11 = l2cVar9;
                            l2cVar11.e(fc.R0(starsTransaction7.starref_commission_permille), uo6.L0(2131744685));
                            i5 = i;
                            h01VarArr3 = h01VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            l2cVar6 = l2cVar11;
                            context3 = context;
                            l2cVar2 = l2cVar6;
                        } else {
                            l2c l2cVar12 = l2cVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                l2cVar12.j(uo6.L0(2131744683), uo6.L0(2131744682), new qg2(i, context, j, n4, h01VarArr2, z6cVar3, (byte) 7));
                                l2cVar12.o(uo6.L0(2131744684), i, n4, new hgb(h01VarArr2, n4, (byte) 4));
                                h01VarArr3 = h01VarArr2;
                                l2cVar3 = l2cVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    l2cVar12.o(uo6.L0(2131744661), i, n4, new ggb(h01VarArr2, starsTransaction7, n4, (byte) 1));
                                    l2cVar12.o(uo6.L0(2131744660), i, yuc.h(i).e(), new Runnable() { // from class: fgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            h01[] h01VarArr10 = h01VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    h01VarArr10[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", yuc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    h01VarArr10[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", yuc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    h01VarArr10[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", yuc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    h01[] h01VarArr10 = h01VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    l2cVar12.j(uo6.L0(2131744659), uo6.L0(2131744658), new ggb(h01VarArr10, starsTransaction, n4, (byte) 2));
                                    l2cVar12.e(R0(starsTransaction3.amount), uo6.L0(2131744662));
                                    context3 = context;
                                    i5 = i;
                                    l2cVar2 = l2cVar12;
                                    h01VarArr3 = h01VarArr10;
                                } else {
                                    final h01[] h01VarArr11 = h01VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        h01VarArr4 = h01VarArr11;
                                        l2c l2cVar13 = l2cVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b11 = 1;
                                            l2cVar13.o(uo6.L0(2131749802), i, n4, new Runnable() { // from class: jgb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    h01[] h01VarArr12 = h01VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            l2cVar13.e(uo6.I(starsTransaction3.premium_gift_months, "Months"), uo6.L0(2131744387));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b12 = 2;
                                            h01VarArr3 = h01VarArr4;
                                            context3 = context;
                                            l2cVar13.o(uo6.L0(2131744386), i, n4, new Runnable() { // from class: jgb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    h01[] h01VarArr12 = h01VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            h01VarArr12[0].dismiss();
                                                            if (!lvc.C(j11)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(wx1.oa(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                k31.u(context6, uo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            l2cVar2 = l2cVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        l2cVar5 = l2cVar13;
                                        h01VarArr3 = h01VarArr4;
                                        l2cVar2 = l2cVar5;
                                    } else {
                                        final byte b13 = 0;
                                        l2cVar12.o(uo6.L0(2131744615), i, n4, new Runnable() { // from class: jgb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                h01[] h01VarArr12 = h01VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        h01VarArr12[0].dismiss();
                                                        if (!lvc.C(j11)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(wx1.oa(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            k31.u(context6, uo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        h01VarArr12[0].dismiss();
                                                        if (!lvc.C(j11)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(wx1.oa(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            k31.u(context6, uo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        h01VarArr12[0].dismiss();
                                                        if (!lvc.C(j11)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(wx1.oa(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            k31.u(context6, uo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        l2cVar = l2cVar12;
                                        h01VarArr3 = h01VarArr11;
                                        i5 = i;
                                        l2cVar2 = l2cVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        l2cVar4 = l2cVar3;
                        context3 = context;
                        l2cVar = l2cVar4;
                        i5 = i;
                        l2cVar2 = l2cVar;
                    } else {
                        l2c l2cVar14 = l2cVar9;
                        h01VarArr3 = h01VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                tj6 tj6Var = new tj6(context3, z6cVar3);
                                tj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                                tj6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = d7c.Rc;
                                f8c.X(tj6Var, i13, z6cVar3);
                                f8c.G(tj6Var, i13, z6cVar3);
                                tj6Var.setTextSize(1, 14.0f);
                                tj6Var.setSingleLine(true);
                                tj6Var.setDisablePaddingsOffsetY(true);
                                af0 af0Var = new af0(24.0f, i5, tj6Var);
                                String L07 = uo6.L0(z6 ? 2131744381 : 2131744378);
                                qr2 a = yhb.a(24, "fragment");
                                int M = cn.M(16.0f);
                                int M2 = cn.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                af0Var.b.f0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(af0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new chb(h01VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                tj6Var.setText(spannableStringBuilder2);
                                l2cVar14.m(tj6Var, uo6.L0(2131744386));
                                l2cVar2 = l2cVar14;
                            } else {
                                l2cVar14.e(uo6.L0(2131750439), uo6.L0(2131744384));
                                l2cVar2 = l2cVar14;
                            }
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            l2cVar14.e(uo6.L0(2131754184), uo6.L0(2131744384));
                            l2cVar2 = l2cVar14;
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            l2cVar14.e(uo6.L0(2131746783), uo6.L0(2131744384));
                            l2cVar2 = l2cVar14;
                        } else {
                            l2cVar2 = l2cVar14;
                            if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                l2cVar14.e(uo6.L0(2131744414), uo6.L0(2131744384));
                                l2cVar2 = l2cVar14;
                            }
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = im3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    O0 = cq7.w1(i5).O0(Long.valueOf(-n6));
                    if (O0 != null) {
                        tj6 tj6Var2 = new tj6(context3, z6cVar3);
                        tj6Var2.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                        tj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = d7c.Rc;
                        f8c.X(tj6Var2, i14, z6cVar3);
                        f8c.G(tj6Var2, i14, z6cVar3);
                        tj6Var2.setTextSize(1, 14.0f);
                        tj6Var2.setDisablePaddingsOffsetY(true);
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
                                a06 a06Var = new a06(24.0f, i5, tj6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        tz5Var2 = null;
                                        if (tz5Var2 == null) {
                                            a06Var.a(6.0f);
                                            a06Var.b.c0(tz5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(a06Var, 0, spannableString.length(), 33);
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
                                        c2 = tz5.c(mk4.x(cn.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    c2 = tz5.i(mk4.x(cn.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                tz5Var2 = c2;
                                if (tz5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = fh2.K(O0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            jz6.w(sb2, cq7.w1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        ggb ggbVar3 = new ggb(h01VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new dhb(ggbVar3), length, spannableStringBuilder3.length(), 33);
                        tj6Var2.setSingleLine(true);
                        tj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        tj6Var2.setText(spannableStringBuilder3);
                        tj6Var2.setOnClickListener(new usa(ggbVar3, (byte) 13));
                        l2cVar2.m(tj6Var2, uo6.L0(starsTransaction3.reaction ? 2131744395 : 2131744396));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = uo6.L0(2131744401);
                            String str3 = starsTransaction3.id;
                            l2cVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new xab((Object) h01VarArr3, (Object) z6cVar3, (byte) 14));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            l2cVar2.e(uo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), uo6.L0(2131744407));
                        }
                        l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), uo6.L0(2131744413));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                K0(l2cVar2, i5, starGift2, z6cVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                l2cVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(l2cVar2, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), uo6.L0(2131744382));
                        }
                        if (!z5) {
                            tj6 tj6Var3 = new tj6(context3, z6cVar3);
                            f8c.X(tj6Var3, d7c.t6, z6cVar3);
                            f8c.G(tj6Var3, d7c.Rc, z6cVar3);
                            tj6Var3.setTextSize(1, 14.0f);
                            tj6Var3.setText(cn.T2(uo6.L0(2131744379), new zi1(context3, (byte) 16)));
                            tj6Var3.setGravity(17);
                            viewGroup3.addView(tj6Var3, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        d81 d81Var = new d81(context3, z6cVar3);
                        d81Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            d81Var.h(uo6.L0(2131744375), false);
                        } else {
                            r3 = 0;
                            d81Var.h(uo6.L0(2131747396), false);
                        }
                        viewGroup3.addView(d81Var, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        h01 h01Var3 = h01Var;
                        h01Var3.Q = viewGroup3;
                        h01VarArr3[r3] = h01Var3;
                        h01Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            d81Var.setOnClickListener(new t59(context3, starsTransaction3, (byte) 23));
                        } else {
                            d81Var.setOnClickListener(new g5(h01VarArr3, (byte) 4));
                        }
                        h01VarArr3[0].E();
                        T = LaunchActivity.T();
                        if (!cn.S1() && !cn.w1(T)) {
                            h01VarArr3[0].U(T);
                        }
                        h01VarArr3[0].show();
                        return h01VarArr3[0];
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = uo6.L0(2131744401);
                    String str32 = starsTransaction3.id;
                    l2cVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new xab((Object) h01VarArr3, (Object) z6cVar3, (byte) 14));
                }
                if (starsTransaction3.floodskip) {
                    l2cVar2.e(uo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), uo6.L0(2131744407));
                }
                l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), uo6.L0(2131744413));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(l2cVar2, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                d81 d81Var2 = new d81(context3, z6cVar3);
                d81Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(d81Var2, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                h01 h01Var32 = h01Var;
                h01Var32.Q = viewGroup32;
                h01VarArr3[r3] = h01Var32;
                h01Var32.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                h01VarArr3[0].E();
                T = LaunchActivity.T();
                if (!cn.S1()) {
                    h01VarArr3[0].U(T);
                }
                h01VarArr3[0].show();
                return h01VarArr3[0];
            }
        }
        z2 = z7;
        h01Var = h01Var2;
        h01VarArr = h01VarArr7;
        final yg0 yg0Var2 = new yg0(context);
        if (starsTransaction.premium_gift) {
            o1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(yg0Var2, eff.t(v28.p2, v28.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            qr2 a2 = cra.a(100, "search");
            int M3 = cn.M(40.0f);
            int M4 = cn.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            yg0Var2.setImageDrawable(a2);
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
                    z6cVar2 = z6cVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(yg0Var2, yg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(yg0Var2, eff.t(v28.p2, v28.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    z6cVar2 = z6cVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            yg0Var2.setRoundRadius(cn.M(50.0f));
                            z3 = z9;
                            yg0Var2.q(tz5.p(bkd.c(starsTransaction2.photo)), "100_100", null, null);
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
                                    TLRPC.User b23 = cq7.w1(i2).b2(Long.valueOf(j3));
                                    le0Var.n(b23);
                                    yg0Var2.g(b23, le0Var);
                                } else {
                                    TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(-j3));
                                    le0Var.l(O02);
                                    yg0Var2.g(O02, le0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = im3.n(peer);
                            le0 le0Var2 = new le0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(yg0Var2, eff.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        qr2 a3 = cra.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = cn.M(40.0f);
                        int M6 = cn.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        yg0Var2.setImageDrawable(a3);
                    }
                } else {
                    yg0Var2.setRoundRadius(cn.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = tz5.i(mk4.x(cn.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = tz5.c(mk4.x(cn.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        tz5Var = null;
                        yg0Var2.k(tz5Var, "100_100", null, null, null, 0);
                        j6.addView(yg0Var2, eff.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: igb
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z11 ? j : im3.n(starsTransaction8.peer.peer);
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
                                    arrayList3.add(new qh7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().U1(null, LaunchActivity.R(), z6cVar);
                                PhotoViewer.r0().o1(arrayList3, 0, n7, 0L, 0L, new bhb(yg0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        z6cVar2 = z6cVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        yg0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    tz5Var = c;
                    yg0Var2.k(tz5Var, "100_100", null, null, null, 0);
                    j6.addView(yg0Var2, eff.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: igb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z11 ? j : im3.n(starsTransaction8.peer.peer);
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
                                arrayList3.add(new qh7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().U1(null, LaunchActivity.R(), z6cVar);
                            PhotoViewer.r0().o1(arrayList3, 0, n7, 0L, 0L, new bhb(yg0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    z6cVar2 = z6cVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    yg0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = d7c.d5;
                pl4.w(textView, i3, z6cVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z4, starsTransaction2));
                TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(cn.o());
                l.setGravity(17);
                f8c.X(l, !positive ? d7c.dk : d7c.fk, z6cVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                l.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, l, uo6.L0(2131744483));
                } else if (starsTransaction2.failed) {
                    f8c.X(l, d7c.fk, z6cVar2);
                    L0(spannableStringBuilder4, l, uo6.L0(2131744563));
                } else if (starsTransaction2.pending) {
                    f8c.X(l, d7c.hk, z6cVar2);
                    L0(spannableStringBuilder4, l, uo6.L0(2131744506));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, eff.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    tj6 tj6Var4 = new tj6(context2);
                    f8c.X(tj6Var4, i3, z6cVar2);
                    tj6Var4.setTextSize(1, 14.0f);
                    tj6Var4.setGravity(17);
                    f8c.G(tj6Var4, d7c.Rc, z6cVar2);
                    tj6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) cn.W2(uo6.Z(2131744393, fc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == yuc.h(i2).e() || fh2.w(2, cq7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) cn.H2(cn.T2(uo6.L0(2131744392).replace(' ', (char) 160), new ap0(j2, i2, (byte) 3)), true));
                    }
                    tj6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(tj6Var4, eff.t(-1, -2, 17, 36, 0, 36, 4));
                    h01VarArr2 = h01VarArr;
                    l2c l2cVar92 = new l2c(context2, z6cVar2);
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
                    l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), uo6.L0(2131744413));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(l2cVar2, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    d81 d81Var22 = new d81(context3, z6cVar3);
                    d81Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(d81Var22, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    h01 h01Var322 = h01Var;
                    h01Var322.Q = viewGroup322;
                    h01VarArr3[r3] = h01Var322;
                    h01Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    h01VarArr3[0].E();
                    T = LaunchActivity.T();
                    if (!cn.S1()) {
                    }
                    h01VarArr3[0].show();
                    return h01VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User b24 = starsTransaction2.sent_by == null ? null : cq7.w1(i2).b2(Long.valueOf(im3.n(starsTransaction2.sent_by)));
                    TLRPC.User b25 = starsTransaction2.sent_by == null ? null : cq7.w1(i2).b2(Long.valueOf(im3.n(starsTransaction2.received_by)));
                    boolean D = lvc.D(b24);
                    if (D) {
                        f8c.X(l, d7c.A6, z6cVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        l.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    tj6 tj6Var5 = new tj6(context2);
                    f8c.X(tj6Var5, i3, z6cVar2);
                    tj6Var5.setTextSize(i4, 16.0f);
                    tj6Var5.setGravity(17);
                    f8c.G(tj6Var5, d7c.Rc, z6cVar2);
                    tj6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = lvc.l(b25);
                        L0 = uo6.Z(2131754624, objArr);
                    } else {
                        L0 = uo6.L0(2131754623);
                    }
                    h01VarArr2 = h01VarArr;
                    tj6Var5.setText(TextUtils.concat(cn.W2(L0), " ", cn.H2(cn.T2(uo6.L0(2131749279).replace(' ', (char) 160), new lgb(context2, h01VarArr2)), true)));
                    linearLayout.addView(tj6Var5, eff.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    h01VarArr2 = h01VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        f8c.X(textView2, i3, z6cVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, eff.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                l2c l2cVar922 = new l2c(context2, z6cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    long n62 = im3.n(starsTransactionPeer.peer);
                    if (z) {
                    }
                    O0 = cq7.w1(i5).O0(Long.valueOf(-n62));
                    if (O0 != null) {
                    }
                }
                z5 = z6;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), uo6.L0(2131744413));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(l2cVar2, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                d81 d81Var222 = new d81(context3, z6cVar3);
                d81Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(d81Var222, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                h01 h01Var3222 = h01Var;
                h01Var3222.Q = viewGroup3222;
                h01VarArr3[r3] = h01Var3222;
                h01Var3222.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                h01VarArr3[0].E();
                T = LaunchActivity.T();
                if (!cn.S1()) {
                }
                h01VarArr3[0].show();
                return h01VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                yg0Var2.setImageDrawable(new bdb(yg0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(yg0Var2, eff.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(yg0Var2.getImageReceiver(), starsTransaction.stargift, v28.p2);
                j6.addView(yg0Var2, eff.t(v28.p2, v28.p2, 17, 0, -8, 0, 10));
            }
        }
        z6cVar2 = z6cVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = d7c.d5;
        pl4.w(textView3, i3, z6cVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z4, starsTransaction2));
        TextView l2 = hd9.l(linearLayout, textView3, eff.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(cn.o());
        l2.setGravity(17);
        f8c.X(l2, !positive ? d7c.dk : d7c.fk, z6cVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        l2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!starsTransaction2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, eff.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        h01VarArr2 = h01VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            f8c.X(textView22, i3, z6cVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, eff.t(-1, -2, 17, 36, 0, 36, 4));
        }
        l2c l2cVar9222 = new l2c(context2, z6cVar2);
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
        l2cVar2.e(uo6.Z(2131742129, uo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), uo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), uo6.L0(2131744413));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(l2cVar2, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        d81 d81Var2222 = new d81(context3, z6cVar3);
        d81Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(d81Var2222, eff.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        h01 h01Var32222 = h01Var;
        h01Var32222.Q = viewGroup32222;
        h01VarArr3[r3] = h01Var32222;
        h01Var32222.U0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        h01VarArr3[0].E();
        T = LaunchActivity.T();
        if (!cn.S1()) {
        }
        h01VarArr3[0].show();
        return h01VarArr3[0];
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, z6c z6cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, z6cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, z6c z6cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = cq7.w1(i).C1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, z6cVar);
    }

    @Override // ed5
    public final void A0(boolean z) {
        ep0 ep0Var = this.d0;
        if (ep0Var == null || ep0Var.f == z) {
            return;
        }
        ep0Var.a(z, true);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        ep0 ep0Var = this.b0;
        float f = ep0Var == null ? 0.0f : ep0Var.e;
        ep0 ep0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (ep0Var2 != null ? ep0Var2.e : 0.0f)) * cn.M(44.0f)));
    }

    @Override // ed5
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        s2b s2bVar = this.Y;
        this.i0 = s2bVar != null && s2bVar.i0;
        un9 un9Var = this.c;
        if (un9Var != null && this.T >= 0) {
            this.U -= un9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        un9 un9Var = this.c;
        if (un9Var == null || this.Y == null || un9Var.getLayoutParams() == null) {
            return;
        }
        int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
        int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
        cn.z3(this.c, 0, z, 0, z2);
        un9 un9Var2 = this.c;
        int i = -z;
        un9Var2.setPadding(un9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, jtc jtcVar) {
        un9 un9Var;
        w1("FILL_BEFORE");
        s2b s2bVar = this.Y;
        boolean z = s2bVar != null && s2bVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        zfb v = zfb.v(this.currentAccount, false);
        wb wbVar = (wb) super.w0(getParentActivity());
        yrc yrcVar = new yrc(-2);
        yrcVar.c = wbVar;
        arrayList.add(yrcVar);
        arrayList.add(yrc.k(this.m0));
        d81 d81Var = this.v0;
        if (d81Var != null) {
            d81Var.setVisibility(getMessagesController().r4.L2.f ? 0 : 8);
        }
        arrayList.add(yrc.E(null));
        if (getMessagesController().r4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(d7c.dk), id2.i0(uo6.M0(2131743215, null)), uo6.M0(2131743216, null)));
            arrayList.add(yrc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(yrc.v(uo6.M0(2131744656, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = vhb.b;
                yrc M = yrc.M(vhb.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(yrc.q(arrayList.size(), 33));
            } else if (!v.y) {
                yrc c = yrc.c(-3, R.drawable.arrow_more, uo6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(yrc.n(this.Z, -2));
            if (z && (un9Var = this.c) != null) {
                un9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(yrc.m(this.k0));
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
        yrc G;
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
        final ehb ehbVar;
        final h01[] h01VarArr;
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
            zfb.v(this.currentAccount, false).r();
            e85.c1(true, km0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            zfb.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (cq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new pj1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(phb.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                zfb.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new ym7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(vhb.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            z6c resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            h01 j2 = k09.j(parentActivity, false, 1, resourceProvider);
            h01[] h01VarArr2 = new h01[1];
            LinearLayout m = pl4.m(parentActivity, 1);
            m.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, eff.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            ehb ehbVar2 = new ehb(zArr3, h01VarArr2);
            v28.f(i7).a(ehbVar2, v28.G3);
            long n = im3.n(starsSubscription.peer);
            yg0 yg0Var = new yg0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                TLRPC.User b2 = cq7.w1(i7).b2(Long.valueOf(n));
                String r = lvc.r(b2);
                boolean v = lvc.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                chat = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                TLRPC.Chat O0 = cq7.w1(i7).O0(Long.valueOf(-n));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                chat = O0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                yg0Var.setRoundRadius(cn.M(21.0f));
                zArr2 = zArr;
                yg0Var.q(tz5.p(bkd.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                yg0Var.setRoundRadius(cn.M(50.0f));
                le0 le0Var = new le0((z6c) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat O02 = cq7.w1(i7).O0(Long.valueOf(-n));
                    le0Var.p(O02);
                    yg0Var.g(O02, le0Var);
                    frameLayout.addView(yg0Var, eff.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    f8c.x(frameLayout, drawable, d7c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, eff.e(28, 28, 17));
                        imageView.setTranslationX(cn.M(34.0f));
                        imageView.setTranslationY(cn.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, eff.e(28, 28, 17));
                        imageView2.setTranslationX(cn.M(34.0f));
                        imageView2.setTranslationY(cn.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    pl4.w(textView, d7c.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(uo6.M0(2131744424, null));
                    }
                    m.addView(textView, eff.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    f8c.X(textView2, d7c.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, uo6.a0(null, null, 2131744436, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, uo6.a0(null, null, 2131744436, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, eff.t(-1, -2, 17, 20, 0, 20, 4));
                    l2c l2cVar = new l2c(parentActivity, resourceProvider);
                    tj6 tj6Var = new tj6(parentActivity, resourceProvider);
                    tj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
                    tj6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = d7c.Rc;
                    f8c.X(tj6Var, i9, resourceProvider);
                    f8c.G(tj6Var, i9, resourceProvider);
                    tj6Var.setTextSize(1, 14.0f);
                    tj6Var.setSingleLine(true);
                    tj6Var.setDisablePaddingsOffsetY(true);
                    af0 af0Var = new af0(24.0f, i7, tj6Var);
                    if (i2 < 0) {
                        TLRPC.User b22 = cq7.w1(i7).b2(Long.valueOf(n));
                        z3 = b22 == null || lvc.z(b22);
                        str4 = lvc.r(b22);
                        af0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat O03 = cq7.w1(i7).O0(Long.valueOf(-n));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        af0Var.b(O03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new fhb(h01VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    tj6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        l2cVar.m(tj6Var, uo6.M0(i2 < 0 ? 2131744448 : z ? 2131744458 : 2131744463, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        l2cVar.g(uo6.M0(z ? 2131744456 : 2131744461, null), starsSubscription.title, null, null);
                    }
                    l2cVar.g(uo6.M0(2131744429, str3), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), uo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744422;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744423 : 2131744421;
                    }
                    l2cVar.g(uo6.M0(i4, null), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), uo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(l2cVar, eff.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    tj6 tj6Var2 = new tj6(activity2, resourceProvider);
                    int i10 = d7c.t6;
                    f8c.X(tj6Var2, i10, resourceProvider);
                    f8c.G(tj6Var2, i9, resourceProvider);
                    tj6Var2.setTextSize(1, 14.0f);
                    tj6Var2.setText(cn.R2(uo6.M0(2131744379, null), -1, 0, new p9(activity2, (byte) 5), null));
                    tj6Var2.setGravity(17);
                    m.addView(tj6Var2, eff.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        ehbVar = ehbVar2;
                        h01VarArr = h01VarArr2;
                        i5 = i7;
                        tj6 tj6Var3 = new tj6(activity2, resourceProvider);
                        f8c.X(tj6Var3, i10, resourceProvider);
                        f8c.G(tj6Var3, i9, resourceProvider);
                        tj6Var3.setTextSize(1, 14.0f);
                        tj6Var3.setText(uo6.a0(null, null, 2131744438, uo6.u(starsSubscription.until_date, false)));
                        tj6Var3.setSingleLine(false);
                        tj6Var3.setMaxLines(4);
                        tj6Var3.setGravity(17);
                        m.addView(tj6Var3, eff.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            d81 d81Var = new d81(resourceProvider, activity2, true);
                            d81Var.setRoundRadius(24);
                            r5 = 0;
                            d81Var.i(uo6.M0(2131744464, null), false, true);
                            m.addView(d81Var, eff.o(-1, 48));
                            d81Var.setOnClickListener(new ob3(d81Var, starsSubscription, i5, h01VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = m;
                            h01VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tgb
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    v28.f(i5).n(ehbVar, v28.G3);
                                }
                            });
                            h01VarArr[r5].E();
                            T = LaunchActivity.T();
                            if (!cn.S1() && !cn.w1(T)) {
                                h01VarArr[r5].U(T);
                            }
                            h01VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        tj6 tj6Var4 = new tj6(activity2, resourceProvider);
                        f8c.X(tj6Var4, i10, resourceProvider);
                        f8c.G(tj6Var4, i9, resourceProvider);
                        tj6Var4.setTextSize(1, 14.0f);
                        tj6Var4.setText(uo6.a0(null, null, z2 ? 2131744459 : 2131744434, uo6.u(starsSubscription.until_date, false)));
                        tj6Var4.setSingleLine(false);
                        tj6Var4.setMaxLines(4);
                        tj6Var4.setGravity(17);
                        m.addView(tj6Var4, eff.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        d81 d81Var2 = new d81(resourceProvider, activity2, true);
                        d81Var2.i(uo6.M0(z2 ? 2131744460 : 2131744435, null), false, true);
                        m.addView(d81Var2, eff.o(-1, 48));
                        ehbVar = ehbVar2;
                        h01VarArr = h01VarArr2;
                        rgb rgbVar = new rgb(d81Var2, i7, starsSubscription, h01VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        d81Var2.setOnClickListener(rgbVar);
                    } else {
                        ehbVar = ehbVar2;
                        h01VarArr = h01VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            tj6 tj6Var5 = new tj6(activity2, resourceProvider);
                            f8c.X(tj6Var5, d7c.fk, resourceProvider);
                            f8c.G(tj6Var5, i9, resourceProvider);
                            tj6Var5.setTextSize(1, 14.0f);
                            tj6Var5.setText(uo6.M0(z ? 2131744457 : 2131744462, null));
                            tj6Var5.setSingleLine(false);
                            tj6Var5.setMaxLines(4);
                            tj6Var5.setGravity(17);
                            m.addView(tj6Var5, eff.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            tj6 tj6Var6 = new tj6(activity2, resourceProvider);
                            f8c.X(tj6Var6, d7c.fk, resourceProvider);
                            f8c.G(tj6Var6, i9, resourceProvider);
                            tj6Var6.setTextSize(1, 14.0f);
                            tj6Var6.setText(uo6.M0(2131744451, null));
                            tj6Var6.setSingleLine(false);
                            tj6Var6.setMaxLines(4);
                            tj6Var6.setGravity(17);
                            m.addView(tj6Var6, eff.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                d81 d81Var3 = new d81(resourceProvider, activity2, true);
                                d81Var3.i(uo6.M0(2131744433, null), false, true);
                                m.addView(d81Var3, eff.o(-1, 48));
                                d81Var3.setOnClickListener(new xf(d81Var3, starsSubscription, i5, h01VarArr, chat4, str2));
                            }
                        } else {
                            tj6 tj6Var7 = new tj6(activity2, resourceProvider);
                            f8c.X(tj6Var7, i10, resourceProvider);
                            f8c.G(tj6Var7, i9, resourceProvider);
                            tj6Var7.setTextSize(1, 14.0f);
                            tj6Var7.setText(uo6.a0(null, null, 2131744454, uo6.u(starsSubscription.until_date, false)));
                            tj6Var7.setSingleLine(false);
                            tj6Var7.setMaxLines(4);
                            tj6Var7.setGravity(17);
                            m.addView(tj6Var7, eff.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final d81 d81Var4 = new d81(resourceProvider, activity2, false);
                            d81Var4.i(uo6.M0(2131744455, null), false, true);
                            d81Var4.setTextColorKey(d7c.fk);
                            m.addView(d81Var4, eff.o(-1, 48));
                            d81Var4.setOnClickListener(new View.OnClickListener() { // from class: sgb
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final d81 d81Var5 = d81Var4;
                                    if (d81Var5.U) {
                                        return;
                                    }
                                    d81Var5.setLoading(true);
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
                                    final h01[] h01VarArr3 = h01VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: xgb
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            cn.g3(new qz7(i11, d81Var5, tLObject, starsSubscription2, z4, z5, h01VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = m;
                    h01VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tgb
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            v28.f(i5).n(ehbVar, v28.G3);
                        }
                    });
                    h01VarArr[r5].E();
                    T = LaunchActivity.T();
                    if (!cn.S1()) {
                        h01VarArr[r5].U(T);
                    }
                    h01VarArr[r5].show();
                }
                TLRPC.User b23 = cq7.w1(i7).b2(Long.valueOf(n));
                le0Var.q(b23);
                yg0Var.g(b23, le0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(yg0Var, eff.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            f8c.x(frameLayout, drawable3, d7c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            pl4.w(textView3, d7c.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, eff.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            f8c.X(textView22, d7c.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, eff.t(-1, -2, 17, 20, 0, 20, 4));
            l2c l2cVar2 = new l2c(parentActivity, resourceProvider);
            tj6 tj6Var8 = new tj6(parentActivity, resourceProvider);
            tj6Var8.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
            tj6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = d7c.Rc;
            f8c.X(tj6Var8, i92, resourceProvider);
            f8c.G(tj6Var8, i92, resourceProvider);
            tj6Var8.setTextSize(1, 14.0f);
            tj6Var8.setSingleLine(true);
            tj6Var8.setDisablePaddingsOffsetY(true);
            af0 af0Var2 = new af0(24.0f, i7, tj6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(af0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new fhb(h01VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            tj6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            l2cVar2.g(uo6.M0(2131744429, str3), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), uo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744422;
            l2cVar2.g(uo6.M0(i4, null), uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), uo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(l2cVar2, eff.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            tj6 tj6Var22 = new tj6(activity22, resourceProvider);
            int i102 = d7c.t6;
            f8c.X(tj6Var22, i102, resourceProvider);
            f8c.G(tj6Var22, i92, resourceProvider);
            tj6Var22.setTextSize(1, 14.0f);
            tj6Var22.setText(cn.R2(uo6.M0(2131744379, null), -1, 0, new p9(activity22, (byte) 5), null));
            tj6Var22.setGravity(17);
            m.addView(tj6Var22, eff.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            j2.Q = m;
            h01VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tgb
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    v28.f(i5).n(ehbVar, v28.G3);
                }
            });
            h01VarArr[r5].E();
            T = LaunchActivity.T();
            if (!cn.S1()) {
            }
            h01VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (cq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new uhb(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new uhb(context, this.resourceProvider).show();
    }

    public final void X0() {
        zfb.v(this.currentAccount, false).r();
        e85.c1(true, km0.a(this.currentAccount).b());
    }

    public final void Y0(yrc yrcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                b61.b0(this).I(R.raw.stars_topup, uo6.M0(2131744612, null), cn.W2(uo6.G((int) yrcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                zfb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                b61.b0(this).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
            }
        }
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.K = false;
        this.I = cn.M(238.0f);
        s2b s2bVar = new s2b(context);
        this.Y = s2bVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        s2bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            dx5 dx5Var = this.parentLayout;
            this.f0 = (dx5Var == null || !((ActionBarLayout) dx5Var).W0) ? cn.m : 0;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new ef9(this, (byte) 17));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s2b s2bVar2 = this.Y;
        s2bVar2.getClass();
        byte b2 = 9;
        this.Z = new a79(b2, context, s2bVar2);
        this.X = new dib(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new a79((byte) 10, context, this);
        super.createView(context);
        dd5 dd5Var = this.s;
        getBaseSimpleGlass().j(dd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new zgb(dd5Var, b), b2);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        s2b s2bVar3 = this.Y;
        s2bVar3.addView(this.a0, s2bVar3.indexOfChild(view), eff.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        dgb dgbVar = new dgb(this, b);
        k93 k93Var = k93.h;
        ep0 ep0Var = new ep0(0, dgbVar, k93Var, 380L, false);
        this.b0 = ep0Var;
        this.c0 = new ep0(1, new dgb(this, c4 == true ? 1 : 0), k93Var, 380L, false);
        this.d0 = new ep0(2, new dgb(this, (byte) 2), k93Var, 380L, false);
        ep0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new wbb(this, c3 == true ? 1 : 0));
        z1();
        ho0 c5 = getBaseSimpleGlass().c.c(view, null, false);
        c5.q(che.m(this.resourceProvider));
        c5.r(cn.M(9.66f));
        c5.s(cn.M(18.0f));
        view.setBackground(c5);
        dx5 dx5Var2 = this.parentLayout;
        if (dx5Var2 != null && ((ActionBarLayout) dx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        o25 o25Var = new o25(context, 1, 2);
        this.W = o25Var;
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, eff.d(v28.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(uo6.M0(2131743664, null), cn.H2(cn.R2(uo6.M0(2131743661, null), -1, 0, new zi1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93Var);
        rh3Var.n(350L);
        this.c.setItemAnimator(rh3Var);
        this.c.setOnItemClickListener(new nf9(this, (byte) 13));
        ns4 ns4Var = new ns4(getParentActivity());
        this.l0 = ns4Var;
        this.s.addView(ns4Var, eff.c(-1.0f, -1));
        zfb v = zfb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(24.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        f8c.U(this.o0, d7c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        a06 a06Var = new a06(42.0f, this.currentAccount, this.o0);
        vi9 vi9Var = new vi9(R.raw.star_reaction, cn.M(42.0f), cn.M(42.0f));
        ImageReceiver imageReceiver = a06Var.b;
        imageReceiver.f0(vi9Var);
        imageReceiver.L(2);
        a06Var.f = false;
        a06Var.h = -cn.M(3.0f);
        this.n0.setSpan(a06Var, 0, 1, 33);
        this.m0.addView(this.o0, eff.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(uo6.M0(2131742136, null));
        f8c.X(this.p0, d7c.t6, this.resourceProvider);
        this.m0.addView(this.p0, eff.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        ff6 ff6Var = new ff6((byte) 27, getParentActivity(), this);
        this.r0 = ff6Var;
        frameLayout2.addView(ff6Var);
        d81 d81Var = new d81(this.resourceProvider, getParentActivity(), true);
        this.s0 = d81Var;
        d81Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: kgb
            public final /* synthetic */ eib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                eib eibVar = this.b;
                switch (b3) {
                    case 0:
                        eibVar.V0(context2);
                        break;
                    default:
                        eibVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, eff.e(-1, 48, v28.D1));
        r7c r7cVar = new r7c((byte) 19, getParentActivity(), this);
        this.t0 = r7cVar;
        frameLayout2.addView(r7cVar);
        d81 d81Var2 = new d81(this.resourceProvider, getParentActivity(), true);
        this.u0 = d81Var2;
        d81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new nr2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        d81 d81Var3 = this.u0;
        final char c6 = c2 == true ? 1 : 0;
        d81Var3.setOnClickListener(new View.OnClickListener(this) { // from class: kgb
            public final /* synthetic */ eib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                Context context2 = context;
                eib eibVar = this.b;
                switch (b3) {
                    case 0:
                        eibVar.V0(context2);
                        break;
                    default:
                        eibVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, eff.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d81 d81Var4 = new d81(this.resourceProvider, getParentActivity(), true);
        this.q0 = d81Var4;
        d81Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new nr2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: pgb
            public final /* synthetic */ eib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                eib eibVar = this.b;
                switch (b3) {
                    case 0:
                        eibVar.presentFragment(new vv0(0, eibVar.getUserConfig().e()));
                        break;
                    default:
                        eibVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, eff.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, eff.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d81 d81Var5 = new d81(this.resourceProvider, getParentActivity(), false);
        this.v0 = d81Var5;
        d81Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new nr2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) uo6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        d81 d81Var6 = this.v0;
        final char c7 = c == true ? 1 : 0;
        d81Var6.setOnClickListener(new View.OnClickListener(this) { // from class: pgb
            public final /* synthetic */ eib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c7;
                eib eibVar = this.b;
                switch (b3) {
                    case 0:
                        eibVar.presentFragment(new vv0(0, eibVar.getUserConfig().e()));
                        break;
                    default:
                        eibVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, eff.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        fw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.B3;
        int i4 = v28.G3;
        int i5 = v28.F3;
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
            zfb v = zfb.v(this.currentAccount, false);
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
        if (i == v28.E3) {
            x1();
        } else if (i == v28.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s2b s2bVar = this.Y;
        return s2bVar == null || motionEvent == null || s2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // ed5
    public final void o0() {
        s2b s2bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (s2bVar = this.Y) != null && this.e0 != -1) {
            s2bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.B3);
        v28.f(this.currentAccount).b(this, v28.E3);
        v28.f(this.currentAccount).b(this, v28.F3);
        v28.f(this.currentAccount).b(this, v28.G3);
        v28.f(this.currentAccount).b(this, v28.I3);
        zfb.v(this.currentAccount, false).Q(true);
        zfb.v(this.currentAccount, false).P();
        zfb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        un9 un9Var = this.c;
        if (un9Var != null) {
            un9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.B3);
        v28.f(this.currentAccount).n(this, v28.E3);
        v28.f(this.currentAccount).n(this, v28.F3);
        v28.f(this.currentAccount).n(this, v28.G3);
        v28.f(this.currentAccount).n(this, v28.I3);
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        o25 o25Var = this.W;
        if (o25Var != null) {
            o25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o25 o25Var = this.W;
        if (o25Var != null) {
            o25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // ed5
    public final void p0() {
        this.s.addView(this.Y, eff.c(-1.0f, -1));
        this.Y.v(this.c, new dgb(this, (byte) 3));
        s2b s2bVar = this.Y;
        dib dibVar = this.X;
        s2bVar.y(dibVar, dibVar.b, new wfa((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // ed5
    public final zn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new my8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // ed5
    public final bi6 s0(Context context) {
        s2b s2bVar = this.Y;
        s2bVar.getClass();
        return new bk2((Object) s2bVar, (byte) 5);
    }

    @Override // ed5
    public final udb t0() {
        return new jhb(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ed5
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = k09.p("Stars event=", str, " row=");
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
            a79 a79Var = this.Z;
            p.append((a79Var == null || a79Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            a79 a79Var2 = this.Z;
            p.append(a79Var2 == null ? 0 : a79Var2.getTop());
            p.append(" boundaryHeight=");
            a79 a79Var3 = this.Z;
            p.append(a79Var3 != null ? a79Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            s2b s2bVar = this.Y;
            if (s2bVar.a) {
                s2bVar.b = Math.max(s2bVar.b, 30);
                s2bVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        zfb v = zfb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(uo6.M0(v.m().amount > 0 ? 2131744603 : 2131744604, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // ed5
    public final float y0() {
        un9 un9Var = this.c;
        if (un9Var == null) {
            return 0.0f;
        }
        return un9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        ff6 ff6Var = this.r0;
        if (z2) {
            ff6Var.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: wgb
                public final /* synthetic */ eib b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    eib eibVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                eibVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                eibVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: wgb
                public final /* synthetic */ eib b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    eib eibVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                eibVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                eibVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        ff6Var.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // ed5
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
