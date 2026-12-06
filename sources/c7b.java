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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c7b extends l55 implements ut7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ow4 T;
    public b7b U;
    public gsa V;
    public ox8 W;
    public View X;
    public in0 Y;
    public in0 Z;
    public in0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ox8 h0;
    public xm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public ao l0;
    public TextView m0;
    public g61 n0;
    public p66 o0;
    public g61 p0;
    public gwb q0;
    public g61 r0;
    public g61 s0;
    public boolean t0;
    public boolean u0;
    public yb v0;
    public int b0 = -1;
    public final kna g0 = new kna((Object) this, (byte) 20);

    public c7b() {
        this.N = true;
    }

    public static void C0(zqb zqbVar, int i, TL_stars.StarGift starGift, nvb nvbVar) {
        TextView textView = (TextView) ((wqb) zqbVar.g(fg6.M0(2131750254, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        of6 of6Var = new of6(textView, ul.M(90.0f), 0, nvbVar);
        of6Var.a(svb.r1(0.21f, textView.getPaint().getColor()), svb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(of6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? fg6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fg6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fg6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? fg6.H(',', "Gift2Availability2ValueNone", i3) : fg6.K("Gift2Availability4Value", i2, ',', fg6.E(i3, ',')));
                return;
            }
        }
        final x4b v = x4b.v(i, false);
        final long j = starGift.id;
        final ax9 ax9Var = new ax9(textView, (byte) 11);
        final boolean[] zArr = {false};
        final ut7[] ut7VarArr = new ut7[1];
        ut7VarArr[0] = new ut7() { // from class: j4b
            @Override // ut7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                x4b x4bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = yt7.I3) || (G = (x4bVar = x4b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                yt7.f(x4bVar.a).n(ut7VarArr[0], i6);
                ax9Var.a(G);
            }
        };
        int i4 = v.a;
        yt7 f = yt7.f(i4);
        ut7 ut7Var = ut7VarArr[0];
        int i5 = yt7.I3;
        f.a(ut7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            yt7.f(i4).n(ut7VarArr[0], i5);
            ax9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new f6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(fg6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fg6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fg6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fg6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + ul.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fg6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) fg6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fg6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131744683, null));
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
        return (j < 0 ? "-" : "").concat(fg6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return fg6.M0(2131744531, null);
        }
        if (starsTransaction.posts_search) {
            return fg6.M0(2131744535, null);
        }
        if (starsTransaction.premium_gift) {
            return fg6.M0(2131744534, null);
        }
        if (starsTransaction.phonegroup_message) {
            return fg6.M0(starsTransaction.reaction ? 2131744543 : 2131744544, null);
        }
        if (starsTransaction.paid_message) {
            return fg6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return fg6.M0(2131744558, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return fg6.M0(2131744803, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return fg6.a0(null, null, 2131744760, ec.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return fg6.M0(2131749869, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return fg6.M0(z3 ? 2131749868 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749865 : 2131749866 : 2131749867, null);
            }
            return fg6.M0(z3 ? 2131749871 : starsAmount.amount > 0 ? 2131749870 : starsTransaction.stargift_upgrade ? 2131749862 : 2131749863, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return fg6.M0(2131744762, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return fg6.M0(2131744692, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return fg6.M0(ijc.D(qh7.s1(i).X1(Long.valueOf(ai3.n(starsTransaction.sent_by)))) ? 2131744700 : 2131744701, null);
            }
            return fg6.M0(2131744701, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = ai3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = uic.t0;
            if (n >= 0) {
                return ijc.r(qh7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = qh7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? fg6.M0(2131744560, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? fg6.M0(2131744561, null) : fg6.M0(2131744522, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744550;
                return fg6.M0(i2, null);
            }
        }
        i2 = 2131744520;
        return fg6.M0(i2, null);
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
        ro2 ro2Var = new ro2(R.drawable.diamond, 0);
        ro2Var.d = false;
        ro2Var.r = 0.0f;
        ro2Var.s = f2;
        ro2Var.H = f3;
        ro2Var.I = f;
        ro2Var.J = f;
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "💎", "💎️");
        ul.K2(spannableStringBuilder, "💎", "💎 ");
        ul.K2(spannableStringBuilder, spannableString, "💎");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, ro2[] ro2VarArr) {
        return Y0(false, charSequence, f, ro2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, ro2[] ro2VarArr) {
        return Y0(z, charSequence, f, ro2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, ro2[] ro2VarArr, float f2, float f3) {
        ro2 ro2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (ro2VarArr == null || (ro2Var = ro2VarArr[0]) == null) {
            ro2Var = new ro2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (ro2VarArr != null) {
                ro2VarArr[0] = ro2Var;
            }
        }
        ro2Var.r = 0.0f;
        ro2Var.s = f2;
        ro2Var.H = f3;
        if (z) {
            ro2Var.d = false;
            float f4 = f * 0.2f;
            ro2Var.I = f4;
            ro2Var.J = f4;
        } else {
            ro2Var.I = f;
            ro2Var.J = f;
        }
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "⭐", "⭐️");
        ul.K2(spannableStringBuilder, "⭐", "⭐ ");
        ul.K2(spannableStringBuilder, spannableString, "⭐");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, ro2[] ro2VarArr) {
        ro2 ro2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (ro2VarArr == null || (ro2Var = ro2VarArr[0]) == null) {
            ro2Var = new ro2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            ro2Var.I = f;
            ro2Var.J = f;
        }
        if (z) {
            ro2Var.d = false;
        }
        if (ro2VarArr != null) {
            ro2VarArr[0] = ro2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "⭐", "⭐️");
        ul.K2(spannableStringBuilder, "⭐", "⭐ ");
        ul.K2(spannableStringBuilder, spannableString, "⭐");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, ro2[] ro2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, ro2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, ro2[] ro2VarArr) {
        int i;
        String str;
        ro2 ro2Var;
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
        if (ro2VarArr != null) {
            ro2Var = ro2VarArr[0];
            if (ro2Var == null) {
                if (ro2VarArr.length > 0) {
                    ro2Var = new ro2(i, 0);
                    ro2VarArr[0] = ro2Var;
                }
            }
            ro2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            ro2Var.I = f;
            ro2Var.J = f;
            spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
            ul.K2(spannableStringBuilder, "⭐", "⭐️");
            ul.K2(spannableStringBuilder, "⭐", "⭐ ");
            ul.K2(spannableStringBuilder, spannableString, "⭐");
            ul.K2(spannableStringBuilder, "XTR", "XTR ");
            ul.K2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        ro2Var = new ro2(i, 0);
        ro2Var.d = false;
        if (z) {
        }
        ro2Var.I = f;
        ro2Var.J = f;
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "⭐", "⭐️");
        ul.K2(spannableStringBuilder, "⭐", "⭐ ");
        ul.K2(spannableStringBuilder, spannableString, "⭐");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static t5b c1(gf0 gf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final jm3 jm3Var = new jm3(z, i, str, imageReceiver, new boolean[1]);
        jm3Var.run();
        final byte b2 = 0;
        return new t5b(yt7.f(i).h(gf0Var, z ? yt7.a3 : yt7.Z2, new mkc() { // from class: s5b
            @Override // mkc
            public final void a(Object obj) {
                byte b3 = b2;
                jm3 jm3Var2 = jm3Var;
                switch (b3) {
                    case 0:
                        jm3Var2.run();
                        break;
                    default:
                        jm3Var2.run();
                        break;
                }
            }
        }), yt7.f(i).h(gf0Var, yt7.A0, new mkc() { // from class: s5b
            @Override // mkc
            public final void a(Object obj) {
                byte b3 = b;
                jm3 jm3Var2 = jm3Var;
                switch (b3) {
                    case 0:
                        jm3Var2.run();
                        break;
                    default:
                        jm3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void d1(gf0 gf0Var, ImageReceiver imageReceiver, long j) {
        c1(gf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = df4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(sr5.b(document), xg4.m(i, i, "_"), sr5.c(x, document), xg4.m(i, i, "_"), sr3.d(document.thumbs, svb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static t5b g1(gf0 gf0Var, ImageReceiver imageReceiver, int i) {
        return c1(gf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(gf0 gf0Var, ImageReceiver imageReceiver, long j) {
        c1(gf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, nvb nvbVar) {
        int i2;
        if (context == null) {
            return;
        }
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(0, ul.M(20.0f), 0, ul.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, n0f.t(-1, yt7.f2, 7, 0, 0, 0, 10));
        h6b h6bVar = new h6b(context, 70, 0);
        frameLayout.addView(h6bVar, n0f.c(-1.0f, -1));
        ow4 ow4Var = new ow4(context, 1, 2);
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        ow4Var.setStarParticlesView(h6bVar);
        frameLayout.addView(ow4Var, n0f.d(yt7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ow4Var.setPaused(false);
        TextView textView = new TextView(context);
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        qy0[] qy0VarArr = new qy0[1];
        textView.setText(fg6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = er8.m(j2, textView, n0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(svb.b0(ul.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(ul.M(4.0f), 0, ul.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(ul.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fg6.H(' ', "BoostingBoostsCount", i3)));
        ro2 ro2Var = new ro2(R.drawable.mini_boost_badge, 2);
        float M = ul.M(0.66f);
        ro2Var.r = 0.0f;
        ro2Var.s = M;
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, n0f.t(-2, 20, 17, 20, 4, 20, 4));
        zqb zqbVar = new zqb(context, nvbVar);
        zqbVar.o(fg6.M0(2131753613, null), i, j, new f5b(qy0VarArr, j, (byte) 6));
        zqbVar.g(fg6.M0(2131753612, null), fg6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fg6.M0(2131753601, null);
            String M02 = fg6.M0(2131753600, null);
            i2 = 1;
            qu6 qu6Var = new qu6((Object) qy0VarArr, j, (Object) boost, (byte) 28);
            qy0VarArr = qy0VarArr;
            zqbVar.j(M0, M02, qu6Var);
        } else {
            i2 = 1;
        }
        String M03 = fg6.M0(2131753648, null);
        String format = fg6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fg6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        zqbVar.g(M03, fg6.a0(null, null, 2131742283, objArr), null, null);
        String M04 = fg6.M0(2131753593, null);
        String format3 = fg6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fg6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        zqbVar.g(M04, fg6.a0(null, null, 2131742283, objArr2), null, null);
        j2.addView(zqbVar, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        db6 db6Var = new db6(context, nvbVar);
        qwb.X(db6Var, svb.z6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setTextSize(i2, 14.0f);
        db6Var.setText(ul.P2(fg6.M0(2131744525, null), -1, 0, new eh1(context, b), null));
        db6Var.setGravity(17);
        j2.addView(db6Var, n0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.i(fg6.M0(2131747506, null), false, true);
        g61Var.setOnClickListener(new g5(qy0VarArr, (byte) 5));
        j2.addView(g61Var, n0f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        qy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!ul.Q1() && !ul.u1(S)) {
            qy0VarArr[0].U(S);
        }
        ow4Var.setPaused(false);
        qy0VarArr[0].show();
        qy0VarArr[0].n(new kna((Object) ow4Var, (byte) 21));
    }

    public static lba j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, fkc fkcVar, nvb nvbVar) {
        dk dkVar = dk.a;
        lba lbaVar = new lba(context, nvbVar, i, tL_starGiftUnique == null ? ck.h(qh7.s1(i).n4.o.f(), dkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(dk.b) : tL_starGiftUnique.getResellAmount(dkVar), new iy9(fkcVar, r8, (byte) 13));
        lba[] lbaVarArr = {lbaVar};
        lbaVar.show();
        return lbaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final fkc fkcVar, nvb nvbVar) {
        qy0[] qy0VarArr;
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        g61 g61Var = null;
        textView.setText(fg6.M0(2131747407, null));
        textView.setTextSize(1, 20.0f);
        int i = svb.G6;
        qwb.X(textView, i, nvbVar);
        linearLayout.addView(textView, n0f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        x08 x08Var = new x08(context, nvbVar);
        x08Var.setForceForceUseCenter(true);
        x08Var.setText(fg6.M0(2131747408, null));
        x08Var.setLeftPadding(ul.M(36.0f));
        qwb.X(editTextBoldCursor, i, nvbVar);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ul.M(16.0f);
        editTextBoldCursor.setPadding(ul.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qwb.C(editTextBoldCursor, svb.lg, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        editTextBoldCursor.setGravity(fg6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new vu0(x08Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, n0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, n0f.p(-1, -2, 1.0f, yt7.D1));
        x08Var.e(editTextBoldCursor);
        x08Var.addView(linearLayout2, n0f.e(-1, -2, 48));
        linearLayout.addView(x08Var, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        qwb.X(textView2, svb.A6, null);
        x08Var.addView(textView2, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        db6 db6Var = new db6(context, null);
        db6Var.setText(ul.F2(ul.P2(fg6.M0(2131747410, null), -1, 0, new eh1(context, (byte) 18), null), true));
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.z6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        linearLayout.addView(db6Var, n0f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final g61 i2 = pvb.i(24, nvbVar, context, true);
        i2.i(fg6.M0(j > 0 ? 2131747406 : 2131747412, null), false, true);
        linearLayout.addView(i2, n0f.o(-1, 48));
        if (j > 0 && z) {
            g61 i3 = pvb.i(24, nvbVar, context, false);
            i3.i(fg6.M0(2131747411, null), false, false);
            linearLayout.addView(i3, n0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            g61Var = i3;
        }
        h.N = linearLayout;
        final qy0[] qy0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new g6b(editTextBoldCursor, x08Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: l5b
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
                fkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new o5b(editTextBoldCursor2, qy0VarArr2, (byte) 1));
                return true;
            }
        });
        m5b m5bVar = new m5b(zArr, fkcVar, editTextBoldCursor, i2, qy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(m5bVar);
        if (g61Var != null) {
            g61 g61Var2 = g61Var;
            m5b m5bVar2 = new m5b(zArr, fkcVar, g61Var2, editTextBoldCursor2, qy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            qy0VarArr = qy0VarArr2;
            g61Var2.setOnClickListener(m5bVar2);
        } else {
            qy0VarArr = qy0VarArr2;
        }
        qy0VarArr[0].F();
        qy0VarArr[0].setOnDismissListener(new nh4(editTextBoldCursor2, (byte) 3));
        qy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        ul.f3(new o5b(qy0VarArr, editTextBoldCursor2), Q instanceof gw1 ? ((gw1) Q).ea() : false ? 200L : 80L);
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
    public static qy0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final nvb nvbVar) {
        qy0 qy0Var;
        qy0[] qy0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        nvb nvbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        sr5 sr5Var;
        sr5 c;
        int i3;
        final qy0[] qy0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        TL_stars.StarsTransaction starsTransaction3;
        ViewGroup viewGroup;
        nvb nvbVar3;
        CharSequence charSequence;
        Context context3;
        int i5;
        boolean z7;
        zqb zqbVar;
        zqb zqbVar2;
        zqb zqbVar3;
        zqb zqbVar4;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        qy0[] qy0VarArr3;
        TL_stars.StarGift starGift2;
        ?? r3;
        e S;
        CharSequence charSequence2;
        int i6;
        int i7;
        sr5 sr5Var2;
        sr5 c2;
        nvb nvbVar4;
        final qy0[] qy0VarArr4;
        zqb zqbVar5;
        qy0[] qy0VarArr5;
        zqb zqbVar6;
        final int i8;
        final qy0[] qy0VarArr6;
        zqb zqbVar7;
        int i9;
        long j4;
        zqb zqbVar8;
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
        qy0 qy0Var2 = new qy0(nvbVar, context, false, false);
        qy0Var2.F();
        qy0[] qy0VarArr7 = new qy0[1];
        final LinearLayout j6 = to9.j(context, 1);
        j6.setPadding(0, ul.M((z9 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, ul.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z12 = z10;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                hm hmVar = new hm(ul.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ul.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z9;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                qy0VarArr = qy0VarArr7;
                qy0Var = qy0Var2;
                y5b y5bVar = new y5b(context, matrix, radialGradient, paint, hmVar);
                hmVar.l(y5bVar);
                hmVar.i(stargiftattributepattern.document, false);
                y5bVar.setOrientation(1);
                gf0 gf0Var = new gf0(context);
                f1(gf0Var.getImageReceiver(), starsTransaction.stargift, yt7.p2);
                y5bVar.addView(gf0Var, n0f.t(yt7.p2, yt7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    b7f.a(gf0Var);
                    gf0Var.setOnClickListener(new oe((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = s8f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                y5bVar.addView(b, n0f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = s8f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(fg6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                y5bVar.addView(b2, n0f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = s8f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, fg6.L0(2131744629));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, fg6.L0(2131744709));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, fg6.L0(2131744652));
                }
                b3.setText(spannableStringBuilder);
                y5bVar.addView(b3, n0f.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(y5bVar, n0f.o(-1, -2));
                nvbVar2 = nvbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z8;
                z4 = z11;
                qy0VarArr2 = qy0VarArr;
                zqb zqbVar9 = new zqb(context2, nvbVar2);
                starGift = starsTransaction2.stargift;
                byte b4 = 16;
                byte b5 = 5;
                if (starGift != null) {
                    starsTransaction3 = starsTransaction2;
                    nvb nvbVar5 = nvbVar2;
                    ViewGroup viewGroup3 = linearLayout;
                    qy0[] qy0VarArr8 = qy0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction3.peer;
                    if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n = ai3.n(starsTransactionPeer2.peer);
                        if (starsTransaction3.paid_message) {
                            zqbVar9.o(fg6.L0(positive ? 2131750145 : 2131749875), i, n, new f5b(qy0VarArr8, n, (byte) 0));
                            if (starsTransaction3.starref_amount != null && starsTransaction3.starref_commission_permille > 0) {
                                zqbVar9.e(b1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fg6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsTransaction3.amount.toDouble())), ',')), 0.8f, null), fg6.L0(2131744549));
                            }
                            zqbVar3 = zqbVar9;
                            qy0VarArr2 = qy0VarArr8;
                            viewGroup = viewGroup3;
                            nvbVar3 = nvbVar5;
                            charSequence = " ";
                            context3 = context;
                        } else if (z12) {
                            long n2 = ai3.n(starsTransaction3.starref_peer);
                            zqbVar9.j(fg6.L0(2131744829), fg6.L0(2131744828), new f5b(qy0VarArr8, j, (byte) 1));
                            zqbVar9.o(fg6.L0(2131744832), i, n2, new f5b(qy0VarArr8, n2, (byte) 2));
                            zqbVar9.o(fg6.L0(2131744827), i, n, new f5b(qy0VarArr8, n, (byte) 3));
                            zqbVar9.e(ec.J0(starsTransaction3.starref_commission_permille), fg6.L0(2131744831));
                            context3 = context;
                            nvbVar3 = nvbVar;
                            zqbVar3 = zqbVar9;
                            qy0VarArr2 = qy0VarArr8;
                            viewGroup = viewGroup3;
                            charSequence = " ";
                        } else {
                            final byte b6 = 2;
                            if (z4) {
                                nvbVar3 = nvbVar;
                                viewGroup = viewGroup3;
                                charSequence = " ";
                                qy0VarArr2 = qy0VarArr8;
                                zqbVar9.j(fg6.L0(2131744829), fg6.L0(2131744828), new ce2(i, context, j, n, qy0VarArr2, nvbVar3, (byte) 7));
                                zqbVar9.o(fg6.L0(2131744830), i, n, new f5b(qy0VarArr2, n, (byte) 4));
                                context3 = context;
                                zqbVar3 = zqbVar9;
                            } else {
                                nvbVar3 = nvbVar;
                                qy0VarArr2 = qy0VarArr8;
                                viewGroup = viewGroup3;
                                charSequence = " ";
                                if (z2) {
                                    zqbVar9.o(fg6.L0(2131744807), i, n, new e5b(qy0VarArr2, starsTransaction3, n, (byte) 1));
                                    zqbVar9.o(fg6.L0(2131744806), i, uic.h(i).e(), new Runnable() { // from class: d5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            int i11 = i;
                                            qy0[] qy0VarArr9 = qy0VarArr2;
                                            switch (b7) {
                                                case 0:
                                                    qy0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", uic.h(i11).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    qy0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", uic.h(i11).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    qy0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", uic.h(i11).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    zqbVar9.j(fg6.L0(2131744805), fg6.L0(2131744804), new e5b(qy0VarArr2, starsTransaction, n, (byte) 2));
                                    zqbVar9.e(J0(starsTransaction3.amount), fg6.L0(2131744808));
                                    context3 = context;
                                    i5 = i;
                                    zqbVar2 = zqbVar9;
                                } else if (!starsTransaction3.subscription || z) {
                                    if (starsTransaction3.premium_gift) {
                                        final byte b7 = 1;
                                        zqbVar9.o(fg6.L0(2131749875), i, n, new Runnable() { // from class: h5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b8 = b7;
                                                Context context4 = context;
                                                long j7 = n;
                                                qy0[] qy0VarArr9 = qy0VarArr2;
                                                switch (b8) {
                                                    case 0:
                                                        qy0VarArr9[0].dismiss();
                                                        if (!ijc.C(j7)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(gw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            q11.u(context4, fg6.M0(2131744523, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        qy0VarArr9[0].dismiss();
                                                        if (!ijc.C(j7)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(gw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            q11.u(context4, fg6.M0(2131744523, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        qy0VarArr9[0].dismiss();
                                                        if (!ijc.C(j7)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(gw1.ga(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            q11.u(context4, fg6.M0(2131744523, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        zqbVar = zqbVar9;
                                        zqbVar.e(fg6.I(starsTransaction3.premium_gift_months, "Months"), fg6.L0(2131744533));
                                    } else {
                                        zqbVar = zqbVar9;
                                        if (!starsTransaction3.posts_search) {
                                            String L02 = fg6.L0(2131744532);
                                            final byte b8 = 2;
                                            Runnable runnable = new Runnable() { // from class: h5b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b82 = b8;
                                                    Context context4 = context;
                                                    long j7 = n;
                                                    qy0[] qy0VarArr9 = qy0VarArr2;
                                                    switch (b82) {
                                                        case 0:
                                                            qy0VarArr9[0].dismiss();
                                                            if (!ijc.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(gw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                q11.u(context4, fg6.M0(2131744523, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            qy0VarArr9[0].dismiss();
                                                            if (!ijc.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(gw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                q11.u(context4, fg6.M0(2131744523, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            qy0VarArr9[0].dismiss();
                                                            if (!ijc.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(gw1.ga(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                q11.u(context4, fg6.M0(2131744523, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            };
                                            qy0VarArr2 = qy0VarArr2;
                                            context3 = context;
                                            zqbVar.o(L02, i, n, runnable);
                                            zqbVar2 = zqbVar;
                                            i5 = i;
                                        }
                                    }
                                    context3 = context;
                                    i5 = i;
                                    zqbVar2 = zqbVar;
                                    qy0VarArr2 = qy0VarArr2;
                                } else {
                                    final byte b9 = 0;
                                    zqbVar9.o(fg6.L0(2131744761), i, n, new Runnable() { // from class: h5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b9;
                                            Context context4 = context;
                                            long j7 = n;
                                            qy0[] qy0VarArr9 = qy0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    qy0VarArr9[0].dismiss();
                                                    if (!ijc.C(j7)) {
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            S2.presentFragment(gw1.ga(j7));
                                                            break;
                                                        }
                                                    } else {
                                                        q11.u(context4, fg6.M0(2131744523, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    qy0VarArr9[0].dismiss();
                                                    if (!ijc.C(j7)) {
                                                        e S3 = LaunchActivity.S();
                                                        if (S3 != null) {
                                                            S3.presentFragment(gw1.ga(j7));
                                                            break;
                                                        }
                                                    } else {
                                                        q11.u(context4, fg6.M0(2131744523, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    qy0VarArr9[0].dismiss();
                                                    if (!ijc.C(j7)) {
                                                        e S4 = LaunchActivity.S();
                                                        if (S4 != null) {
                                                            S4.presentFragment(gw1.ga(j7));
                                                            break;
                                                        }
                                                    } else {
                                                        q11.u(context4, fg6.M0(2131744523, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    context3 = context;
                                    zqbVar3 = zqbVar9;
                                    qy0VarArr2 = qy0VarArr2;
                                }
                                z7 = z3;
                                zqbVar4 = zqbVar2;
                            }
                        }
                        i5 = i;
                        zqbVar2 = zqbVar3;
                        z7 = z3;
                        zqbVar4 = zqbVar2;
                    } else {
                        zqb zqbVar10 = zqbVar9;
                        qy0VarArr2 = qy0VarArr8;
                        viewGroup = viewGroup3;
                        nvbVar3 = nvbVar5;
                        charSequence = " ";
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                zqbVar10.e(fg6.L0(2131754216), fg6.L0(2131744530));
                                zqbVar4 = zqbVar10;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                zqbVar10.e(fg6.L0(2131746894), fg6.L0(2131744530));
                                zqbVar4 = zqbVar10;
                            } else {
                                zqbVar4 = zqbVar10;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    zqbVar10.e(fg6.L0(2131744560), fg6.L0(2131744530));
                                    zqbVar4 = zqbVar10;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            db6 db6Var = new db6(context3, nvbVar3);
                            db6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
                            db6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = svb.Xc;
                            qwb.X(db6Var, i11, nvbVar3);
                            qwb.G(db6Var, i11, nvbVar3);
                            db6Var.setTextSize(1, 14.0f);
                            db6Var.setSingleLine(true);
                            db6Var.setDisablePaddingsOffsetY(true);
                            jd0 jd0Var = new jd0(24.0f, i5, db6Var);
                            String L03 = fg6.L0(z3 ? 2131744527 : 2131744524);
                            uo2 a = v6b.a(24, "fragment");
                            int M = ul.M(16.0f);
                            int M2 = ul.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            jd0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L03));
                            spannableStringBuilder2.setSpan(jd0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new a6b(qy0VarArr2, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            db6Var.setText(spannableStringBuilder2);
                            zqbVar10.m(db6Var, fg6.L0(2131744532));
                            zqbVar4 = zqbVar10;
                        } else {
                            z7 = z3;
                            zqbVar10.e(fg6.L0(2131750474), fg6.L0(2131744530));
                            zqbVar4 = zqbVar10;
                        }
                    }
                } else if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        c61 c61Var = (c61) ((wqb) zqbVar9.e(fg6.L0(2131744819), fg6.L0(2131744826)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        Context context4 = context2;
                        viewGroup2 = linearLayout;
                        starsTransaction4 = starsTransaction;
                        x4b.t(i).J(tL_inputSavedStarGiftUser, new uq2((Object) c61Var, i, (Object) context4, (Object) nvbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n3 = ai3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        zqbVar9.o(fg6.L0(2131744809), i, n3, new f5b(qy0VarArr2, n3, b5));
                        nvbVar3 = nvbVar;
                        zqbVar4 = zqbVar9;
                        i5 = i;
                        starsTransaction3 = starsTransaction4;
                        viewGroup = viewGroup2;
                        charSequence = " ";
                        z7 = z3;
                        context3 = context;
                    } else {
                        i5 = i;
                        nvbVar3 = nvbVar;
                        zqbVar7 = zqbVar9;
                        starsTransaction3 = starsTransaction4;
                        viewGroup = viewGroup2;
                        charSequence = " ";
                        z7 = z3;
                        context3 = context;
                        zqbVar4 = zqbVar7;
                    }
                } else {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    Context context5 = context2;
                    ViewGroup viewGroup4 = linearLayout;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str = starGift.slug;
                        if (TextUtils.isEmpty(str)) {
                            i9 = 2131750145;
                        } else {
                            String L04 = fg6.L0(2131750144);
                            StringBuilder sb = new StringBuilder();
                            i9 = 2131750145;
                            sb.append(starsTransaction5.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction5.stargift.num);
                            zqbVar9.j(L04, sb.toString(), new j69(context5, i, str, b4));
                        }
                        final long e = uic.h(i).e();
                        long n4 = ai3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction5.peer).peer);
                        if (!starsTransaction5.offer) {
                            if (starsTransaction5.stargift_resale) {
                                if (negative) {
                                    zqbVar9.e(fg6.L0(starsTransaction5.refund ? 2131744821 : 2131744823), fg6.L0(2131744826));
                                } else {
                                    zqbVar9.e(fg6.L0(starsTransaction5.refund ? 2131744823 : 2131744821), fg6.L0(2131744826));
                                    j4 = e;
                                }
                            } else if (starsTransaction5.stargift_drop_original_details) {
                                zqbVar9.e(fg6.L0(2131744822), fg6.L0(2131744826));
                                n4 = e;
                                j4 = n4;
                            } else {
                                zqbVar9.e(fg6.L0(2131744820), fg6.L0(2131744826));
                            }
                            j4 = n4;
                            n4 = e;
                        } else if (negative) {
                            zqbVar9.e(fg6.L0(starsTransaction5.refund ? 2131744821 : 2131744825), fg6.L0(2131744826));
                            j4 = n4;
                            n4 = e;
                        } else {
                            zqbVar9.e(fg6.L0(starsTransaction5.refund ? 2131744824 : 2131744821), fg6.L0(2131744826));
                            j4 = e;
                        }
                        if (n4 != e) {
                            qy0VarArr4 = qy0VarArr2;
                            final byte b10 = 0;
                            final long j7 = n4;
                            nvbVar4 = nvbVar;
                            j5 = e;
                            zqbVar8 = zqbVar9;
                            zqbVar8.o(fg6.L0(i9), i, j7, new Runnable() { // from class: k5b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    long j8 = e;
                                    long j9 = j7;
                                    qy0[] qy0VarArr9 = qy0VarArr4;
                                    switch (b11) {
                                        case 0:
                                            qy0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = ez6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            qy0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = ez6.k(j9, "user_id");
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
                            nvbVar4 = nvbVar;
                            zqbVar8 = zqbVar9;
                            qy0VarArr4 = qy0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b11 = 1;
                            final long j9 = j4;
                            final qy0[] qy0VarArr9 = qy0VarArr4;
                            zqbVar8.o(fg6.L0(2131749875), i, j9, new Runnable() { // from class: k5b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    long j82 = j8;
                                    long j92 = j9;
                                    qy0[] qy0VarArr92 = qy0VarArr9;
                                    switch (b112) {
                                        case 0:
                                            qy0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = ez6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            qy0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = ez6.k(j92, "user_id");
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
                        zqbVar5 = zqbVar8;
                        if ((n4 == e || starsTransaction5.stargift_resale) && (starsAmount = starsTransaction5.starref_amount) != null && starsTransaction5.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction5.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction5.amount.amount + starsTransaction5.starref_amount.amount;
                                ro2[] ro2VarArr = new ro2[1];
                                zqbVar5.e(a1(starsTransaction5.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), ro2VarArr), fg6.L0(2131744549));
                                ro2 ro2Var = ro2VarArr[0];
                                if (ro2Var != null) {
                                    ro2Var.y = svb.w0(svb.Di, nvbVar4);
                                }
                            } else {
                                zqbVar5.e(b1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fg6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), fg6.L0(2131744549));
                            }
                        }
                    } else {
                        nvbVar4 = nvbVar;
                        qy0VarArr4 = qy0VarArr2;
                        zqbVar5 = zqbVar9;
                        if (!starsTransaction5.refund) {
                            long e2 = j == 0 ? uic.h(i).e() : j;
                            final long n5 = ai3.n(starsTransaction5.peer.peer);
                            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(n5));
                            if (positive) {
                                if (n5 != e2) {
                                    String L05 = fg6.L0(2131744807);
                                    Runnable e5bVar = new e5b(qy0VarArr4, starsTransaction5, n5, (byte) 4);
                                    String L06 = (X1 == null || ijc.z(X1) || ijc.b(n5)) ? null : fg6.L0(2131750236);
                                    final byte b12 = 0;
                                    i8 = i;
                                    Runnable runnable2 = new Runnable() { // from class: c5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b13 = b12;
                                            qy0[] qy0VarArr10 = qy0VarArr4;
                                            switch (b13) {
                                                case 0:
                                                    qy0 qy0Var3 = qy0VarArr10[0];
                                                    Objects.requireNonNull(qy0Var3);
                                                    new w15(context, i8, n5, null, new ax9(qy0Var3, (byte) 10)).show();
                                                    break;
                                                default:
                                                    qy0 qy0Var4 = qy0VarArr10[0];
                                                    Objects.requireNonNull(qy0Var4);
                                                    new w15(context, i8, n5, null, new ax9(qy0Var4, (byte) 10)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    zqbVar6 = zqbVar5;
                                    qy0VarArr6 = qy0VarArr4;
                                    zqbVar6.n(L05, i8, n5, e5bVar, L06, runnable2);
                                } else {
                                    i8 = i;
                                    zqbVar6 = zqbVar5;
                                    qy0VarArr6 = qy0VarArr4;
                                }
                                final byte b13 = 0;
                                zqbVar6.o(fg6.L0(2131744806), i8, e2, new Runnable() { // from class: d5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b13;
                                        int i112 = i8;
                                        qy0[] qy0VarArr92 = qy0VarArr6;
                                        switch (b72) {
                                            case 0:
                                                qy0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", uic.h(i112).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                qy0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", uic.h(i112).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                qy0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", uic.h(i112).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                qy0VarArr5 = qy0VarArr6;
                                starsTransaction3 = starsTransaction;
                            } else {
                                long j10 = e2;
                                if (n5 != j10) {
                                    final byte b14 = 1;
                                    zqbVar5.o(fg6.L0(2131744807), i, j10, new Runnable() { // from class: d5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b14;
                                            int i112 = i;
                                            qy0[] qy0VarArr92 = qy0VarArr4;
                                            switch (b72) {
                                                case 0:
                                                    qy0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", uic.h(i112).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    qy0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", uic.h(i112).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    qy0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", uic.h(i112).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L07 = fg6.L0(2131744806);
                                Runnable e5bVar2 = new e5b(qy0VarArr4, starsTransaction, n5, (byte) 0);
                                starsTransaction3 = starsTransaction;
                                String L08 = (X1 == null || ijc.z(X1) || ijc.b(n5)) ? null : fg6.L0(2131750236);
                                final byte b15 = 1;
                                Runnable runnable3 = new Runnable() { // from class: c5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b15;
                                        qy0[] qy0VarArr10 = qy0VarArr4;
                                        switch (b132) {
                                            case 0:
                                                qy0 qy0Var3 = qy0VarArr10[0];
                                                Objects.requireNonNull(qy0Var3);
                                                new w15(context, i, n5, null, new ax9(qy0Var3, (byte) 10)).show();
                                                break;
                                            default:
                                                qy0 qy0Var4 = qy0VarArr10[0];
                                                Objects.requireNonNull(qy0Var4);
                                                new w15(context, i, n5, null, new ax9(qy0Var4, (byte) 10)).show();
                                                break;
                                        }
                                    }
                                };
                                qy0VarArr5 = qy0VarArr4;
                                zqbVar6 = zqbVar5;
                                zqbVar6.n(L07, i, n5, e5bVar2, L08, runnable3);
                            }
                            zqbVar4 = zqbVar6;
                            qy0VarArr2 = qy0VarArr5;
                            viewGroup = viewGroup4;
                            nvbVar3 = nvbVar4;
                            charSequence = " ";
                            z7 = z3;
                            context3 = context;
                            i5 = i;
                        }
                    }
                    i5 = i;
                    zqbVar7 = zqbVar5;
                    starsTransaction3 = starsTransaction5;
                    viewGroup = viewGroup4;
                    nvbVar3 = nvbVar4;
                    charSequence = " ";
                    z7 = z3;
                    qy0VarArr2 = qy0VarArr4;
                    context3 = context;
                    zqbVar4 = zqbVar7;
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) || (starsTransaction3.flags & 256) == 0) {
                    qy0VarArr3 = qy0VarArr2;
                } else {
                    long n6 = ai3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    qy0[] qy0VarArr10 = qy0VarArr2;
                    TLRPC.Chat M0 = qh7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        db6 db6Var2 = new db6(context3, nvbVar3);
                        db6Var2.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
                        db6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i12 = svb.Xc;
                        qwb.X(db6Var2, i12, nvbVar3);
                        qwb.G(db6Var2, i12, nvbVar3);
                        db6Var2.setTextSize(1, 14.0f);
                        db6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (i14 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i14);
                                int i15 = i14 + 1;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                int i16 = size;
                                as5 as5Var = new as5(24.0f, i5, db6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i13;
                                    i7 = i15;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        sr5Var2 = null;
                                        if (sr5Var2 == null) {
                                            as5Var.a(6.0f);
                                            as5Var.b.d0(sr5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(as5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i13 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i13 = i6;
                                        }
                                        if (i13 < 3) {
                                            break;
                                        }
                                        size = i16;
                                        i14 = i7;
                                        charSequence = charSequence2;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = sr5.c(df4.w(ul.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i13;
                                    i7 = i15;
                                    c2 = sr5.i(df4.w(ul.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                sr5Var2 = c2;
                                if (sr5Var2 == null) {
                                }
                                if (i13 < 3) {
                                }
                            }
                        }
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = se2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            ez6.u(sb2, qh7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        qy0VarArr3 = qy0VarArr10;
                        e5b e5bVar3 = new e5b(qy0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new b6b(e5bVar3), length, spannableStringBuilder3.length(), 33);
                        db6Var2.setSingleLine(true);
                        db6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        db6Var2.setText(spannableStringBuilder3);
                        db6Var2.setOnClickListener(new mya(e5bVar3, (byte) 5));
                        zqbVar4.m(db6Var2, fg6.L0(starsTransaction3.reaction ? 2131744541 : 2131744542));
                    } else {
                        qy0VarArr3 = qy0VarArr10;
                    }
                }
                if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                    String L09 = fg6.L0(2131744547);
                    String str2 = starsTransaction3.id;
                    zqbVar4.l(L09, str2, str2.length() <= 25 ? 9 : 10, new yza((Object) qy0VarArr3, (Object) nvbVar3, (byte) 13));
                }
                if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                    zqbVar4.e(fg6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fg6.L0(2131744553));
                }
                zqbVar4.e(fg6.Z(2131742283, fg6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fg6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fg6.L0(2131744559));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                    if (starGift2.limited) {
                        C0(zqbVar4, i5, starGift2, nvbVar3);
                    }
                    if (!TextUtils.isEmpty(starsTransaction3.description)) {
                        zqbVar4.b(new SpannableStringBuilder(starsTransaction3.description));
                    }
                }
                ViewGroup viewGroup5 = viewGroup;
                viewGroup5.addView(zqbVar4, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                    zqbVar4.e(fg6.Z(2131742283, fg6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), fg6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), fg6.L0(2131744528));
                }
                if (!z7) {
                    db6 db6Var3 = new db6(context3, nvbVar3);
                    qwb.X(db6Var3, svb.z6, nvbVar3);
                    qwb.G(db6Var3, svb.Xc, nvbVar3);
                    db6Var3.setTextSize(1, 14.0f);
                    db6Var3.setText(ul.R2(fg6.L0(2131744525), new eh1(context3, (byte) 16)));
                    db6Var3.setGravity(17);
                    viewGroup5.addView(db6Var3, n0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                }
                g61 g61Var = new g61(context3, nvbVar3);
                g61Var.f();
                if ((starsTransaction3.flags & 32) == 0) {
                    r3 = 0;
                    g61Var.h(fg6.L0(2131744521), false);
                } else {
                    r3 = 0;
                    g61Var.h(fg6.L0(2131747506), false);
                }
                viewGroup5.addView(g61Var, n0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                qy0 qy0Var3 = qy0Var;
                qy0Var3.N = viewGroup5;
                qy0VarArr3[r3] = qy0Var3;
                qy0Var3.R0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                    g61Var.setOnClickListener(new x39(context3, starsTransaction3, (byte) 23));
                } else {
                    g61Var.setOnClickListener(new g5(qy0VarArr3, (byte) 4));
                }
                qy0VarArr3[0].F();
                S = LaunchActivity.S();
                if (!ul.Q1() && !ul.u1(S)) {
                    qy0VarArr3[0].U(S);
                }
                qy0VarArr3[0].show();
                return qy0VarArr3[0];
            }
        }
        qy0Var = qy0Var2;
        qy0VarArr = qy0VarArr7;
        z2 = z9;
        final gf0 gf0Var2 = new gf0(context);
        if (starsTransaction.premium_gift) {
            g1(gf0Var2, gf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(gf0Var2, n0f.t(yt7.p2, yt7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            uo2 a2 = lga.a(100, "search");
            int M3 = ul.M(40.0f);
            int M4 = ul.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            gf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z3 = z8;
                    z4 = z11;
                    z5 = z;
                    j2 = j;
                    nvbVar2 = nvbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(gf0Var2, gf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(gf0Var2, gf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(gf0Var2, n0f.t(yt7.p2, yt7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    nvbVar2 = nvbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            gf0Var2.setRoundRadius(ul.M(50.0f));
                            z4 = z11;
                            gf0Var2.q(sr5.p(x5d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z8;
                        } else {
                            z4 = z11;
                            gf0Var2.setRoundRadius(ul.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z8;
                                j3 = j2;
                                uc0 uc0Var = new uc0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = qh7.s1(i2).X1(Long.valueOf(j3));
                                    uc0Var.n(X12);
                                    gf0Var2.g(X12, uc0Var);
                                } else {
                                    TLRPC.Chat M02 = qh7.s1(i2).M0(Long.valueOf(-j3));
                                    uc0Var.l(M02);
                                    gf0Var2.g(M02, uc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z8;
                            j3 = ai3.n(peer);
                            uc0 uc0Var2 = new uc0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(gf0Var2, n0f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z8;
                        z4 = z11;
                        uo2 a3 = lga.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = ul.M(40.0f);
                        int M6 = ul.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        gf0Var2.setImageDrawable(a3);
                    }
                } else {
                    gf0Var2.setRoundRadius(ul.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = sr5.i(df4.w(ul.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = sr5.c(df4.w(ul.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        sr5Var = null;
                        gf0Var2.k(sr5Var, "100_100", null, null, null, 0);
                        j6.addView(gf0Var2, n0f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: g5b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z13 = z;
                                TL_stars.StarsTransaction starsTransaction6 = starsTransaction;
                                long n7 = z13 ? j : ai3.n(starsTransaction6.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i17 = 0; i17 < starsTransaction6.extended_media.size(); i17++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction6.extended_media.get(i17);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction6.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction6.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new k97(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), nvbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new z5b(gf0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        nvbVar2 = nvbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        gf0Var2.setOnClickListener(onClickListener);
                        z3 = z8;
                        z4 = z11;
                    }
                    sr5Var = c;
                    gf0Var2.k(sr5Var, "100_100", null, null, null, 0);
                    j6.addView(gf0Var2, n0f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: g5b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z13 = z;
                            TL_stars.StarsTransaction starsTransaction6 = starsTransaction;
                            long n7 = z13 ? j : ai3.n(starsTransaction6.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i17 = 0; i17 < starsTransaction6.extended_media.size(); i17++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction6.extended_media.get(i17);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction6.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction6.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new k97(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), nvbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new z5b(gf0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    nvbVar2 = nvbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    gf0Var2.setOnClickListener(onClickListener2);
                    z3 = z8;
                    z4 = z11;
                }
                TextView textView = new TextView(context2);
                i3 = svb.j5;
                xg4.w(textView, i3, nvbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z5, starsTransaction2));
                TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(ul.o());
                m.setGravity(17);
                qwb.X(m, !positive ? svb.jk : svb.lk, nvbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, fg6.L0(2131744629));
                } else if (starsTransaction2.failed) {
                    qwb.X(m, svb.lk, nvbVar2);
                    D0(spannableStringBuilder4, m, fg6.L0(2131744709));
                } else if (starsTransaction2.pending) {
                    qwb.X(m, svb.nk, nvbVar2);
                    D0(spannableStringBuilder4, m, fg6.L0(2131744652));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, n0f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    db6 db6Var4 = new db6(context2);
                    qwb.X(db6Var4, i3, nvbVar2);
                    db6Var4.setTextSize(1, 14.0f);
                    db6Var4.setGravity(17);
                    qwb.G(db6Var4, svb.Xc, nvbVar2);
                    db6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) ul.U2(fg6.Z(2131744539, ec.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == uic.h(i2).e() || se2.w(2, qh7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) ul.F2(ul.R2(fg6.L0(2131744538).replace(' ', (char) 160), new dn0(j2, i2, (byte) 3)), true));
                    }
                    db6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(db6Var4, n0f.t(-1, -2, 17, 36, 0, 36, 4));
                    qy0VarArr2 = qy0VarArr;
                    zqb zqbVar92 = new zqb(context2, nvbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b42 = 16;
                    byte b52 = 5;
                    if (starGift != null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    qy0VarArr3 = qy0VarArr2;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    zqbVar4.e(fg6.Z(2131742283, fg6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fg6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fg6.L0(2131744559));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup52 = viewGroup;
                    viewGroup52.addView(zqbVar4, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z7) {
                    }
                    g61 g61Var2 = new g61(context3, nvbVar3);
                    g61Var2.f();
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    viewGroup52.addView(g61Var2, n0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    qy0 qy0Var32 = qy0Var;
                    qy0Var32.N = viewGroup52;
                    qy0VarArr3[r3] = qy0Var32;
                    qy0Var32.R0 = r3;
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    qy0VarArr3[0].F();
                    S = LaunchActivity.S();
                    if (!ul.Q1()) {
                    }
                    qy0VarArr3[0].show();
                    return qy0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User X13 = starsTransaction2.sent_by == null ? null : qh7.s1(i2).X1(Long.valueOf(ai3.n(starsTransaction2.sent_by)));
                    TLRPC.User X14 = starsTransaction2.sent_by == null ? null : qh7.s1(i2).X1(Long.valueOf(ai3.n(starsTransaction2.received_by)));
                    boolean D = ijc.D(X13);
                    if (D) {
                        qwb.X(m, svb.G6, nvbVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    db6 db6Var5 = new db6(context2);
                    qwb.X(db6Var5, i3, nvbVar2);
                    db6Var5.setTextSize(i4, 16.0f);
                    db6Var5.setGravity(17);
                    qwb.G(db6Var5, svb.Xc, nvbVar2);
                    db6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = ijc.l(X14);
                        L0 = fg6.Z(2131754624, objArr);
                    } else {
                        L0 = fg6.L0(2131754623);
                    }
                    qy0VarArr2 = qy0VarArr;
                    db6Var5.setText(TextUtils.concat(ul.U2(L0), " ", ul.F2(ul.R2(fg6.L0(2131749372).replace(' ', (char) 160), new j5b(context2, qy0VarArr2)), true)));
                    linearLayout.addView(db6Var5, n0f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    qy0VarArr2 = qy0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        qwb.X(textView2, i3, nvbVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, n0f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                zqb zqbVar922 = new zqb(context2, nvbVar2);
                starGift = starsTransaction2.stargift;
                byte b422 = 16;
                byte b522 = 5;
                if (starGift != null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                }
                qy0VarArr3 = qy0VarArr2;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L092 = fg6.L0(2131744547);
                    String str22 = starsTransaction3.id;
                    zqbVar4.l(L092, str22, str22.length() <= 25 ? 9 : 10, new yza((Object) qy0VarArr3, (Object) nvbVar3, (byte) 13));
                }
                if (starsTransaction3.floodskip) {
                    zqbVar4.e(fg6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fg6.L0(2131744553));
                }
                zqbVar4.e(fg6.Z(2131742283, fg6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fg6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fg6.L0(2131744559));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup522 = viewGroup;
                viewGroup522.addView(zqbVar4, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z7) {
                }
                g61 g61Var22 = new g61(context3, nvbVar3);
                g61Var22.f();
                if ((starsTransaction3.flags & 32) == 0) {
                }
                viewGroup522.addView(g61Var22, n0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                qy0 qy0Var322 = qy0Var;
                qy0Var322.N = viewGroup522;
                qy0VarArr3[r3] = qy0Var322;
                qy0Var322.R0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                }
                qy0VarArr3[0].F();
                S = LaunchActivity.S();
                if (!ul.Q1()) {
                    qy0VarArr3[0].U(S);
                }
                qy0VarArr3[0].show();
                return qy0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                gf0Var2.setImageDrawable(new a2b(gf0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(gf0Var2, n0f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(gf0Var2.getImageReceiver(), starsTransaction.stargift, yt7.p2);
                j6.addView(gf0Var2, n0f.t(yt7.p2, yt7.p2, 17, 0, -8, 0, 10));
            }
        }
        nvbVar2 = nvbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z8;
        z4 = z11;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = svb.j5;
        xg4.w(textView3, i3, nvbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z5, starsTransaction2));
        TextView m2 = er8.m(linearLayout, textView3, n0f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(ul.o());
        m2.setGravity(17);
        qwb.X(m2, !positive ? svb.jk : svb.lk, nvbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, n0f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        qy0VarArr2 = qy0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            qwb.X(textView22, i3, nvbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, n0f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        zqb zqbVar9222 = new zqb(context2, nvbVar2);
        starGift = starsTransaction2.stargift;
        byte b4222 = 16;
        byte b5222 = 5;
        if (starGift != null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        qy0VarArr3 = qy0VarArr2;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        zqbVar4.e(fg6.Z(2131742283, fg6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fg6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fg6.L0(2131744559));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup5222 = viewGroup;
        viewGroup5222.addView(zqbVar4, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z7) {
        }
        g61 g61Var222 = new g61(context3, nvbVar3);
        g61Var222.f();
        if ((starsTransaction3.flags & 32) == 0) {
        }
        viewGroup5222.addView(g61Var222, n0f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        qy0 qy0Var3222 = qy0Var;
        qy0Var3222.N = viewGroup5222;
        qy0VarArr3[r3] = qy0Var3222;
        qy0Var3222.R0 = r3;
        if ((starsTransaction3.flags & 32) == 0) {
        }
        qy0VarArr3[0].F();
        S = LaunchActivity.S();
        if (!ul.Q1()) {
        }
        qy0VarArr3[0].show();
        return qy0VarArr3[0];
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, nvb nvbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, nvbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, nvb nvbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = qh7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, nvbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        olc c;
        if (z && (charSequence instanceof Spanned)) {
            for (ro2 ro2Var : (ro2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ro2.class)) {
                Drawable drawable = ro2Var.c;
                if (drawable != null && !(drawable instanceof olc) && (c = olc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(ro2Var.c.getBounds());
                    ro2Var.c = c;
                    ro2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        ce9 ce9Var = this.c;
        if (ce9Var == null || this.V == null || ce9Var.getLayoutParams() == null) {
            return;
        }
        int y = f10.y(48.0f, this.c0, -ul.M(8.0f));
        int y2 = f10.y(48.0f, this.d0, -ul.M(8.0f));
        ul.x3(this.c, 0, y, 0, y2);
        ce9 ce9Var2 = this.c;
        int i = -y;
        ce9Var2.setPadding(ce9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, hhc hhcVar) {
        ce9 ce9Var;
        o1("FILL_BEFORE");
        gsa gsaVar = this.V;
        boolean z = gsaVar != null && gsaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        x4b v = x4b.v(this.currentAccount, false);
        vb vbVar = (vb) super.o0(getParentActivity());
        yfc yfcVar = new yfc(-2);
        yfcVar.c = vbVar;
        arrayList.add(yfcVar);
        arrayList.add(yfc.k(this.j0));
        g61 g61Var = this.s0;
        if (g61Var != null) {
            g61Var.setVisibility(getMessagesController().n4.H2.f ? 0 : 8);
        }
        arrayList.add(yfc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(ac.i(-4, getThemedColor(svb.jk), za2.b0(fg6.M0(2131743363, null)), fg6.M0(2131743364, null)));
            arrayList.add(yfc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(yfc.v(fg6.M0(2131744802, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = s6b.b;
                yfc L = yfc.L(s6b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(yfc.q(arrayList.size(), 33));
            } else if (!v.y) {
                yfc c = yfc.c(-3, R.drawable.arrow_more, fg6.M0(2131744801, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yfc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(yfc.n(this.W, -2));
            if (z && (ce9Var = this.c) != null) {
                ce9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(yfc.m(this.h0));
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
        yfc G;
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
        final c6b c6bVar;
        final qy0[] qy0VarArr;
        final int i5;
        ?? r5;
        e S;
        yb ybVar = this.v0;
        if (ybVar == null || (G = ybVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            x4b.v(this.currentAccount, false).r();
            z05.a1(true, tk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            x4b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (qh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new uh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(n6b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                x4b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new ff7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(s6b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            nvb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            qy0 i8 = er8.i(parentActivity, false, 1, resourceProvider);
            qy0[] qy0VarArr2 = new qy0[1];
            LinearLayout l = gu2.l(parentActivity, 1);
            l.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, n0f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            c6b c6bVar2 = new c6b(zArr3, qy0VarArr2);
            yt7.f(i7).a(c6bVar2, yt7.D3);
            long n = ai3.n(starsSubscription.peer);
            gf0 gf0Var = new gf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = qh7.s1(i7).X1(Long.valueOf(n));
                String r = ijc.r(X1);
                boolean v = ijc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = qh7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                gf0Var.setRoundRadius(ul.M(21.0f));
                zArr2 = zArr;
                gf0Var.q(sr5.p(x5d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                gf0Var.setRoundRadius(ul.M(50.0f));
                uc0 uc0Var = new uc0((nvb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = qh7.s1(i7).M0(Long.valueOf(-n));
                    uc0Var.p(M02);
                    gf0Var.g(M02, uc0Var);
                    frameLayout.addView(gf0Var, n0f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    qwb.x(frameLayout, drawable, svb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, n0f.e(28, 28, 17));
                        imageView.setTranslationX(ul.M(34.0f));
                        imageView.setTranslationY(ul.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, n0f.e(28, 28, 17));
                        imageView2.setTranslationX(ul.M(34.0f));
                        imageView2.setTranslationY(ul.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    xg4.w(textView, svb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(fg6.M0(2131744570, null));
                    }
                    l.addView(textView, n0f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    qwb.X(textView2, svb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, fg6.a0(null, null, 2131744582, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, fg6.a0(null, null, 2131744582, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, n0f.t(-1, -2, 17, 20, 0, 20, 4));
                    zqb zqbVar = new zqb(parentActivity, resourceProvider);
                    db6 db6Var = new db6(parentActivity, resourceProvider);
                    db6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
                    db6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = svb.Xc;
                    qwb.X(db6Var, i10, resourceProvider);
                    qwb.G(db6Var, i10, resourceProvider);
                    db6Var.setTextSize(1, 14.0f);
                    db6Var.setSingleLine(true);
                    db6Var.setDisablePaddingsOffsetY(true);
                    jd0 jd0Var = new jd0(24.0f, i7, db6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = qh7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || ijc.z(X12);
                        str4 = ijc.r(X12);
                        jd0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = qh7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        jd0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new d6b(qy0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    db6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        zqbVar.m(db6Var, fg6.M0(i2 < 0 ? 2131744594 : z ? 2131744604 : 2131744609, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        zqbVar.g(fg6.M0(z ? 2131744602 : 2131744607, null), starsSubscription.title, null, null);
                    }
                    zqbVar.g(fg6.M0(2131744575, str3), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), fg6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744568;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744569 : 2131744567;
                    }
                    zqbVar.g(fg6.M0(i4, null), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), fg6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(zqbVar, n0f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    db6 db6Var2 = new db6(activity2, resourceProvider);
                    int i11 = svb.z6;
                    qwb.X(db6Var2, i11, resourceProvider);
                    qwb.G(db6Var2, i10, resourceProvider);
                    db6Var2.setTextSize(1, 14.0f);
                    db6Var2.setText(ul.P2(fg6.M0(2131744525, null), -1, 0, new o9(activity2, (byte) 5), null));
                    db6Var2.setGravity(17);
                    l.addView(db6Var2, n0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        c6bVar = c6bVar2;
                        qy0VarArr = qy0VarArr2;
                        i5 = i7;
                        db6 db6Var3 = new db6(activity2, resourceProvider);
                        qwb.X(db6Var3, i11, resourceProvider);
                        qwb.G(db6Var3, i10, resourceProvider);
                        db6Var3.setTextSize(1, 14.0f);
                        db6Var3.setText(fg6.a0(null, null, 2131744584, fg6.u(starsSubscription.until_date, false)));
                        db6Var3.setSingleLine(false);
                        db6Var3.setMaxLines(4);
                        db6Var3.setGravity(17);
                        l.addView(db6Var3, n0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            g61 g61Var = new g61(resourceProvider, activity2, true);
                            g61Var.setRoundRadius(24);
                            r5 = 0;
                            g61Var.i(fg6.M0(2131744610, null), false, true);
                            l.addView(g61Var, n0f.o(-1, 48));
                            g61Var.setOnClickListener(new p83(g61Var, starsSubscription, i5, qy0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = l;
                            qy0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r5b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    yt7.f(i5).n(c6bVar, yt7.D3);
                                }
                            });
                            qy0VarArr[r5].F();
                            S = LaunchActivity.S();
                            if (!ul.Q1() && !ul.u1(S)) {
                                qy0VarArr[r5].U(S);
                            }
                            qy0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        db6 db6Var4 = new db6(activity2, resourceProvider);
                        qwb.X(db6Var4, i11, resourceProvider);
                        qwb.G(db6Var4, i10, resourceProvider);
                        db6Var4.setTextSize(1, 14.0f);
                        db6Var4.setText(fg6.a0(null, null, z2 ? 2131744605 : 2131744580, fg6.u(starsSubscription.until_date, false)));
                        db6Var4.setSingleLine(false);
                        db6Var4.setMaxLines(4);
                        db6Var4.setGravity(17);
                        l.addView(db6Var4, n0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        g61 g61Var2 = new g61(resourceProvider, activity2, true);
                        g61Var2.i(fg6.M0(z2 ? 2131744606 : 2131744581, null), false, true);
                        l.addView(g61Var2, n0f.o(-1, 48));
                        c6bVar = c6bVar2;
                        qy0VarArr = qy0VarArr2;
                        p5b p5bVar = new p5b(g61Var2, i7, starsSubscription, qy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        g61Var2.setOnClickListener(p5bVar);
                    } else {
                        c6bVar = c6bVar2;
                        qy0VarArr = qy0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            db6 db6Var5 = new db6(activity2, resourceProvider);
                            qwb.X(db6Var5, svb.lk, resourceProvider);
                            qwb.G(db6Var5, i10, resourceProvider);
                            db6Var5.setTextSize(1, 14.0f);
                            db6Var5.setText(fg6.M0(z ? 2131744603 : 2131744608, null));
                            db6Var5.setSingleLine(false);
                            db6Var5.setMaxLines(4);
                            db6Var5.setGravity(17);
                            l.addView(db6Var5, n0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            db6 db6Var6 = new db6(activity2, resourceProvider);
                            qwb.X(db6Var6, svb.lk, resourceProvider);
                            qwb.G(db6Var6, i10, resourceProvider);
                            db6Var6.setTextSize(1, 14.0f);
                            db6Var6.setText(fg6.M0(2131744597, null));
                            db6Var6.setSingleLine(false);
                            db6Var6.setMaxLines(4);
                            db6Var6.setGravity(17);
                            l.addView(db6Var6, n0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                g61 g61Var3 = new g61(resourceProvider, activity2, true);
                                g61Var3.i(fg6.M0(2131744579, null), false, true);
                                l.addView(g61Var3, n0f.o(-1, 48));
                                g61Var3.setOnClickListener(new pe(g61Var3, starsSubscription, i5, qy0VarArr, chat4, str2));
                            }
                        } else {
                            db6 db6Var7 = new db6(activity2, resourceProvider);
                            qwb.X(db6Var7, i11, resourceProvider);
                            qwb.G(db6Var7, i10, resourceProvider);
                            db6Var7.setTextSize(1, 14.0f);
                            db6Var7.setText(fg6.a0(null, null, 2131744600, fg6.u(starsSubscription.until_date, false)));
                            db6Var7.setSingleLine(false);
                            db6Var7.setMaxLines(4);
                            db6Var7.setGravity(17);
                            l.addView(db6Var7, n0f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final g61 g61Var4 = new g61(resourceProvider, activity2, false);
                            g61Var4.i(fg6.M0(2131744601, null), false, true);
                            g61Var4.setTextColorKey(svb.lk);
                            l.addView(g61Var4, n0f.o(-1, 48));
                            g61Var4.setOnClickListener(new View.OnClickListener() { // from class: q5b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final g61 g61Var5 = g61Var4;
                                    if (g61Var5.R) {
                                        return;
                                    }
                                    g61Var5.setLoading(true);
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
                                    final qy0[] qy0VarArr3 = qy0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: v5b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            ul.e3(new vv9(i12, g61Var5, tLObject, starsSubscription2, z4, z5, qy0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = l;
                    qy0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r5b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            yt7.f(i5).n(c6bVar, yt7.D3);
                        }
                    });
                    qy0VarArr[r5].F();
                    S = LaunchActivity.S();
                    if (!ul.Q1()) {
                        qy0VarArr[r5].U(S);
                    }
                    qy0VarArr[r5].show();
                }
                TLRPC.User X13 = qh7.s1(i7).X1(Long.valueOf(n));
                uc0Var.q(X13);
                gf0Var.g(X13, uc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(gf0Var, n0f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            qwb.x(frameLayout, drawable3, svb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            xg4.w(textView3, svb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, n0f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            qwb.X(textView22, svb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, n0f.t(-1, -2, 17, 20, 0, 20, 4));
            zqb zqbVar2 = new zqb(parentActivity, resourceProvider);
            db6 db6Var8 = new db6(parentActivity, resourceProvider);
            db6Var8.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
            db6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = svb.Xc;
            qwb.X(db6Var8, i102, resourceProvider);
            qwb.G(db6Var8, i102, resourceProvider);
            db6Var8.setTextSize(1, 14.0f);
            db6Var8.setSingleLine(true);
            db6Var8.setDisablePaddingsOffsetY(true);
            jd0 jd0Var2 = new jd0(24.0f, i7, db6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(jd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new d6b(qy0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            db6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            zqbVar2.g(fg6.M0(2131744575, str3), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), fg6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744568;
            zqbVar2.g(fg6.M0(i4, null), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), fg6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(zqbVar2, n0f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            db6 db6Var22 = new db6(activity22, resourceProvider);
            int i112 = svb.z6;
            qwb.X(db6Var22, i112, resourceProvider);
            qwb.G(db6Var22, i102, resourceProvider);
            db6Var22.setTextSize(1, 14.0f);
            db6Var22.setText(ul.P2(fg6.M0(2131744525, null), -1, 0, new o9(activity22, (byte) 5), null));
            db6Var22.setGravity(17);
            l.addView(db6Var22, n0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = l;
            qy0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r5b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    yt7.f(i5).n(c6bVar, yt7.D3);
                }
            });
            qy0VarArr[r5].F();
            S = LaunchActivity.S();
            if (!ul.Q1()) {
            }
            qy0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (qh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new r6b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new r6b(context, this.resourceProvider).show();
    }

    public final void P0() {
        x4b.v(this.currentAccount, false).r();
        z05.a1(true, tk0.a(this.currentAccount).b());
    }

    public final void Q0(yfc yfcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                h41.b0(this).I(R.raw.stars_topup, fg6.M0(2131744758, null), ul.U2(fg6.G((int) yfcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                x4b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                h41.b0(this).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
            }
        }
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = ul.M(238.0f);
        gsa gsaVar = new gsa(context);
        this.V = gsaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        gsaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            fp5 fp5Var = this.parentLayout;
            this.c0 = (fp5Var == null || !((ActionBarLayout) fp5Var).T0) ? ul.m : 0;
            this.d0 = ul.n;
        }
        byte b2 = 19;
        this.V.setGeometry(new cp8(this, b2));
        this.V.A(-f10.y(48.0f, this.c0, -ul.M(8.0f)), -f10.y(48.0f, this.d0, -ul.M(8.0f)));
        gsa gsaVar2 = this.V;
        gsaVar2.getClass();
        byte b3 = 9;
        this.W = new ox8(b3, context, gsaVar2);
        this.U = new b7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ox8((byte) 10, context, this);
        super.createView(context);
        k55 k55Var = this.s;
        getBaseSimpleGlass().j(k55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new gh0(this, new x5b(k55Var, b), b3);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        gsa gsaVar3 = this.V;
        gsaVar3.addView(this.X, gsaVar3.indexOfChild(view), n0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        b5b b5bVar = new b5b(this, b);
        n63 n63Var = n63.h;
        in0 in0Var = new in0(0, b5bVar, n63Var, 380L, false);
        this.Y = in0Var;
        this.Z = new in0(1, new b5b(this, c3 == true ? 1 : 0), n63Var, 380L, false);
        this.a0 = new in0(2, new b5b(this, (byte) 2), n63Var, 380L, false);
        in0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new wr7(this, (byte) 29));
        r1();
        lm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(c2e.l(this.resourceProvider));
        c4.r(ul.M(9.66f));
        c4.s(ul.M(18.0f));
        view.setBackground(c4);
        fp5 fp5Var2 = this.parentLayout;
        if (fp5Var2 != null && ((ActionBarLayout) fp5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ow4 ow4Var = new ow4(context, 1, 2);
        this.T = ow4Var;
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, n0f.d(yt7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(fg6.M0(2131743810, null), ul.F2(ul.P2(fg6.M0(2131743807, null), -1, 0, new eh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63Var);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setOnItemClickListener(new ua9(this, (byte) 11));
        xm4 xm4Var = new xm4(getParentActivity());
        this.i0 = xm4Var;
        this.s.addView(xm4Var, n0f.c(-1.0f, -1));
        x4b v = x4b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ul.M(24.0f), 0, ul.M(10.0f));
        ao aoVar = new ao(getParentActivity(), false, true, false);
        this.l0 = aoVar;
        aoVar.setTypeface(ul.o());
        this.l0.setTextSize(ul.M(32.0f));
        this.l0.setGravity(17);
        qwb.U(this.l0, svb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        as5 as5Var = new as5(42.0f, this.currentAccount, this.l0);
        d99 d99Var = new d99(R.raw.star_reaction, ul.M(42.0f), ul.M(42.0f));
        ImageReceiver imageReceiver = as5Var.b;
        imageReceiver.g0(d99Var);
        imageReceiver.M(2);
        as5Var.f = false;
        as5Var.h = -ul.M(3.0f);
        this.k0.setSpan(as5Var, 0, 1, 33);
        this.j0.addView(this.l0, n0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(fg6.M0(2131742290, null));
        qwb.X(this.m0, svb.z6, this.resourceProvider);
        this.j0.addView(this.m0, n0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        p66 p66Var = new p66((byte) 27, getParentActivity(), this);
        this.o0 = p66Var;
        frameLayout2.addView(p66Var);
        g61 g61Var = new g61(this.resourceProvider, getParentActivity(), true);
        this.p0 = g61Var;
        g61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                Context context2 = context;
                c7b c7bVar = this.b;
                switch (b4) {
                    case 0:
                        c7bVar.N0(context2);
                        break;
                    default:
                        c7bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, n0f.e(-1, 48, yt7.D1));
        gwb gwbVar = new gwb(b2, getParentActivity(), this);
        this.q0 = gwbVar;
        frameLayout2.addView(gwbVar);
        g61 g61Var2 = new g61(this.resourceProvider, getParentActivity(), true);
        this.r0 = g61Var2;
        g61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new ro2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131744564, null));
        this.r0.i(spannableStringBuilder, false, true);
        g61 g61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        g61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c5;
                Context context2 = context;
                c7b c7bVar = this.b;
                switch (b4) {
                    case 0:
                        c7bVar.N0(context2);
                        break;
                    default:
                        c7bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, n0f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        g61 g61Var4 = new g61(this.resourceProvider, getParentActivity(), true);
        this.n0 = g61Var4;
        g61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new ro2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131744621, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: n5b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                c7b c7bVar = this.b;
                switch (b4) {
                    case 0:
                        c7bVar.presentFragment(new eu0(0, c7bVar.getUserConfig().e()));
                        break;
                    default:
                        c7bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, n0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, n0f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        g61 g61Var5 = new g61(this.resourceProvider, getParentActivity(), false);
        this.s0 = g61Var5;
        g61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new ro2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fg6.M0(2131743808, null));
        this.s0.i(spannableStringBuilder3, false, true);
        g61 g61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        g61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: n5b
            public final /* synthetic */ c7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c6;
                c7b c7bVar = this.b;
                switch (b4) {
                    case 0:
                        c7bVar.presentFragment(new eu0(0, c7bVar.getUserConfig().e()));
                        break;
                    default:
                        c7bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, n0f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        yb ybVar = this.v0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        ou0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.y3;
        int i4 = yt7.D3;
        int i5 = yt7.C3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            yb ybVar = this.v0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            h0();
            return;
        }
        if (i == i5) {
            x4b v = x4b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                yb ybVar2 = this.v0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == i4) {
            yb ybVar3 = this.v0;
            if (ybVar3 != null) {
                ybVar3.O(true);
                return;
            }
            return;
        }
        if (i == yt7.B3) {
            p1();
        } else if (i == yt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // l55
    public final void h0() {
        gsa gsaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (gsaVar = this.V) != null && this.b0 != -1) {
            gsaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // l55
    public final void i0() {
        this.s.addView(this.V, n0f.c(-1.0f, -1));
        this.V.v(this.c, new b5b(this, (byte) 3));
        gsa gsaVar = this.V;
        b7b b7bVar = this.U;
        gsaVar.y(b7bVar, b7bVar.b, new dma((byte) 14));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        gsa gsaVar = this.V;
        return gsaVar == null || motionEvent == null || gsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // l55
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new hp8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override // l55
    public final l96 l0(Context context) {
        gsa gsaVar = this.V;
        gsaVar.getClass();
        return new jh2((Object) gsaVar, (byte) 5);
    }

    @Override // l55
    public final t2b m0() {
        return new h6b(getParentActivity(), 75, 1);
    }

    @Override // l55
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = er8.p("Stars event=", str, " row=");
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
            ox8 ox8Var = this.W;
            p.append((ox8Var == null || ox8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            ox8 ox8Var2 = this.W;
            p.append(ox8Var2 == null ? 0 : ox8Var2.getTop());
            p.append(" boundaryHeight=");
            ox8 ox8Var3 = this.W;
            p.append(ox8Var3 != null ? ox8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            gsa gsaVar = this.V;
            if (gsaVar.a) {
                gsaVar.b = Math.max(gsaVar.b, 30);
                gsaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.y3);
        yt7.f(this.currentAccount).b(this, yt7.B3);
        yt7.f(this.currentAccount).b(this, yt7.C3);
        yt7.f(this.currentAccount).b(this, yt7.D3);
        yt7.f(this.currentAccount).b(this, yt7.F3);
        x4b.v(this.currentAccount, false).Q(true);
        x4b.v(this.currentAccount, false).P();
        x4b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ce9 ce9Var = this.c;
        if (ce9Var != null) {
            ce9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.y3);
        yt7.f(this.currentAccount).n(this, yt7.B3);
        yt7.f(this.currentAccount).n(this, yt7.C3);
        yt7.f(this.currentAccount).n(this, yt7.D3);
        yt7.f(this.currentAccount).n(this, yt7.F3);
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ow4 ow4Var = this.T;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.T;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        x4b v = x4b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(fg6.M0(v.m().amount > 0 ? 2131744749 : 2131744750, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // l55
    public final float q0() {
        ce9 ce9Var = this.c;
        if (ce9Var == null) {
            return 0.0f;
        }
        return ce9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        p66 p66Var = this.o0;
        if (z2) {
            p66Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: u5b
                public final /* synthetic */ c7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    c7b c7bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                c7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                c7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: u5b
                public final /* synthetic */ c7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    c7b c7bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                c7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                c7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        p66Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // l55
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = ul.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // l55
    public final void s0(boolean z) {
        in0 in0Var = this.a0;
        if (in0Var == null || in0Var.f == z) {
            return;
        }
        in0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        in0 in0Var = this.Y;
        float f = in0Var == null ? 0.0f : in0Var.e;
        in0 in0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (in0Var2 != null ? in0Var2.e : 0.0f)) * ul.M(44.0f)));
    }

    @Override // l55
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        gsa gsaVar = this.V;
        this.f0 = gsaVar != null && gsaVar.f0;
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.Q >= 0) {
            this.R -= ce9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
