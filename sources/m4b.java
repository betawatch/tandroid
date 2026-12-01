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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m4b extends b45 implements kr7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public gv4 T;
    public l4b U;
    public xpa V;
    public iv8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public iv8 h0;
    public rl4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public TextView m0;
    public o51 n0;
    public f56 o0;
    public o51 p0;
    public stb q0;
    public o51 r0;
    public o51 s0;
    public boolean t0;
    public boolean u0;
    public vb v0;
    public int b0 = -1;
    public final ona g0 = new ona((Object) this, (byte) 16);

    public m4b() {
        this.N = true;
    }

    public static void C0(lob lobVar, int i, TL_stars.StarGift starGift, atb atbVar) {
        TextView textView = (TextView) ((iob) lobVar.g(ue6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        de6 de6Var = new de6(textView, gl.M(90.0f), 0, atbVar);
        de6Var.a(etb.p1(0.21f, textView.getPaint().getColor()), etb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(de6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? ue6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : ue6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ue6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? ue6.H(',', "Gift2Availability2ValueNone", i3) : ue6.K("Gift2Availability4Value", i2, ',', ue6.E(i3, ',')));
                return;
            }
        }
        final j2b v = j2b.v(i, false);
        final long j = starGift.id;
        final lm9 lm9Var = new lm9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final kr7[] kr7VarArr = new kr7[1];
        kr7VarArr[0] = new kr7() { // from class: u1b
            @Override // kr7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                j2b j2bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = or7.G3) || (G = (j2bVar = j2b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                or7.f(j2bVar.a).n(kr7VarArr[0], i6);
                lm9Var.a(G);
            }
        };
        int i4 = v.a;
        or7 f = or7.f(i4);
        kr7 kr7Var = kr7VarArr[0];
        int i5 = or7.G3;
        f.a(kr7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            or7.f(i4).n(kr7VarArr[0], i5);
            lm9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new r3b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(ue6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ue6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ue6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ue6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + gl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ue6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) ue6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(ue6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131744731, null));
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
        return (j < 0 ? "-" : "").concat(ue6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return ue6.M0(2131744579, null);
        }
        if (starsTransaction.posts_search) {
            return ue6.M0(2131744583, null);
        }
        if (starsTransaction.premium_gift) {
            return ue6.M0(2131744582, null);
        }
        if (starsTransaction.phonegroup_message) {
            return ue6.M0(starsTransaction.reaction ? 2131744591 : 2131744592, null);
        }
        if (starsTransaction.paid_message) {
            return ue6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return ue6.M0(2131744606, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return ue6.M0(2131744851, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return ue6.a0(null, null, 2131744808, bc.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return ue6.M0(2131749868, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return ue6.M0(z3 ? 2131749867 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null);
            }
            return ue6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? 2131749869 : starsTransaction.stargift_upgrade ? 2131749861 : 2131749862, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return ue6.M0(2131744810, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return ue6.M0(2131744740, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return ue6.M0(rgc.D(fg7.s1(i).X1(Long.valueOf(bh3.n(starsTransaction.sent_by)))) ? 2131744748 : 2131744749, null);
            }
            return ue6.M0(2131744749, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = bh3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = dgc.t0;
            if (n >= 0) {
                return rgc.r(fg7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = fg7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? ue6.M0(2131744608, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? ue6.M0(2131744609, null) : ue6.M0(2131744570, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744598;
                return ue6.M0(i2, null);
            }
        }
        i2 = 2131744568;
        return ue6.M0(i2, null);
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
        zn2 zn2Var = new zn2(R.drawable.diamond, 0);
        zn2Var.d = false;
        zn2Var.r = 0.0f;
        zn2Var.s = f2;
        zn2Var.H = f3;
        zn2Var.I = f;
        zn2Var.J = f;
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "💎", "💎️");
        gl.J2(spannableStringBuilder, "💎", "💎 ");
        gl.J2(spannableStringBuilder, spannableString, "💎");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, zn2[] zn2VarArr) {
        return Y0(false, charSequence, f, zn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, zn2[] zn2VarArr) {
        return Y0(z, charSequence, f, zn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, zn2[] zn2VarArr, float f2, float f3) {
        zn2 zn2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (zn2VarArr == null || (zn2Var = zn2VarArr[0]) == null) {
            zn2Var = new zn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (zn2VarArr != null) {
                zn2VarArr[0] = zn2Var;
            }
        }
        zn2Var.r = 0.0f;
        zn2Var.s = f2;
        zn2Var.H = f3;
        if (z) {
            zn2Var.d = false;
            float f4 = f * 0.2f;
            zn2Var.I = f4;
            zn2Var.J = f4;
        } else {
            zn2Var.I = f;
            zn2Var.J = f;
        }
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, zn2[] zn2VarArr) {
        zn2 zn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (zn2VarArr == null || (zn2Var = zn2VarArr[0]) == null) {
            zn2Var = new zn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            zn2Var.I = f;
            zn2Var.J = f;
        }
        if (z) {
            zn2Var.d = false;
        }
        if (zn2VarArr != null) {
            zn2VarArr[0] = zn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, zn2[] zn2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, zn2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, zn2[] zn2VarArr) {
        int i;
        String str;
        zn2 zn2Var;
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
        if (zn2VarArr != null) {
            zn2Var = zn2VarArr[0];
            if (zn2Var == null) {
                if (zn2VarArr.length > 0) {
                    zn2Var = new zn2(i, 0);
                    zn2VarArr[0] = zn2Var;
                }
            }
            zn2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            zn2Var.I = f;
            zn2Var.J = f;
            spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
            gl.J2(spannableStringBuilder, "⭐", "⭐️");
            gl.J2(spannableStringBuilder, "⭐", "⭐ ");
            gl.J2(spannableStringBuilder, spannableString, "⭐");
            gl.J2(spannableStringBuilder, "XTR", "XTR ");
            gl.J2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        zn2Var = new zn2(i, 0);
        zn2Var.d = false;
        if (z) {
        }
        zn2Var.I = f;
        zn2Var.J = f;
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static f3b c1(ne0 ne0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final kl3 kl3Var = new kl3(z, i, str, imageReceiver, new boolean[1]);
        kl3Var.run();
        final byte b2 = 0;
        return new f3b(or7.f(i).h(ne0Var, z ? or7.Y2 : or7.X2, new vhc() { // from class: e3b
            @Override // vhc
            public final void a(Object obj) {
                byte b3 = b2;
                kl3 kl3Var2 = kl3Var;
                switch (b3) {
                    case 0:
                        kl3Var2.run();
                        break;
                    default:
                        kl3Var2.run();
                        break;
                }
            }
        }), or7.f(i).h(ne0Var, or7.y0, new vhc() { // from class: e3b
            @Override // vhc
            public final void a(Object obj) {
                byte b3 = b;
                kl3 kl3Var2 = kl3Var;
                switch (b3) {
                    case 0:
                        kl3Var2.run();
                        break;
                    default:
                        kl3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void d1(ne0 ne0Var, ImageReceiver imageReceiver, long j) {
        c1(ne0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = ud4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(iq5.b(document), nf4.n(i, i, "_"), iq5.c(x, document), nf4.n(i, i, "_"), rq3.d(document.thumbs, etb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static f3b g1(ne0 ne0Var, ImageReceiver imageReceiver, int i) {
        return c1(ne0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(ne0 ne0Var, ImageReceiver imageReceiver, long j) {
        c1(ne0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, atb atbVar) {
        int i2;
        if (context == null) {
            return;
        }
        yx0 h = nm9.h(1, atbVar, context, false);
        LinearLayout i3 = nm9.i(context, 1);
        i3.setPadding(0, gl.M(20.0f), 0, gl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, vxe.t(-1, or7.f2, 7, 0, 0, 0, 10));
        t3b t3bVar = new t3b(context, 70, 0);
        frameLayout.addView(t3bVar, vxe.c(-1.0f, -1));
        gv4 gv4Var = new gv4(context, 1, 2);
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        gv4Var.setStarParticlesView(t3bVar);
        frameLayout.addView(gv4Var, vxe.d(or7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gv4Var.setPaused(false);
        TextView textView = new TextView(context);
        nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        yx0[] yx0VarArr = new yx0[1];
        textView.setText(ue6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = zo8.m(i3, textView, vxe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(etb.b0(gl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(gl.M(4.0f), 0, gl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(gl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ue6.H(' ', "BoostingBoostsCount", i4)));
        zn2 zn2Var = new zn2(R.drawable.mini_boost_badge, 2);
        float M = gl.M(0.66f);
        zn2Var.r = 0.0f;
        zn2Var.s = M;
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, vxe.t(-2, 20, 17, 20, 4, 20, 4));
        lob lobVar = new lob(context, atbVar);
        lobVar.o(ue6.M0(2131753612, null), i, j, new r2b(yx0VarArr, j, (byte) 6));
        lobVar.g(ue6.M0(2131753611, null), ue6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ue6.M0(2131753600, null);
            String M02 = ue6.M0(2131753599, null);
            i2 = 1;
            ft6 ft6Var = new ft6((Object) yx0VarArr, j, (Object) boost, (byte) 28);
            yx0VarArr = yx0VarArr;
            lobVar.j(M0, M02, ft6Var);
        } else {
            i2 = 1;
        }
        String M03 = ue6.M0(2131753647, null);
        String format = ue6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ue6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        lobVar.g(M03, ue6.a0(null, null, 2131742331, objArr), null, null);
        String M04 = ue6.M0(2131753592, null);
        String format3 = ue6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ue6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        lobVar.g(M04, ue6.a0(null, null, 2131742331, objArr2), null, null);
        i3.addView(lobVar, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        t96 t96Var = new t96(context, atbVar);
        cub.X(t96Var, etb.z6, atbVar);
        cub.G(t96Var, etb.Xc, atbVar);
        t96Var.setTextSize(i2, 14.0f);
        t96Var.setText(gl.O2(ue6.M0(2131744573, null), -1, 0, new lg1(context, b), null));
        t96Var.setGravity(17);
        i3.addView(t96Var, vxe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.i(ue6.M0(2131747548, null), false, true);
        o51Var.setOnClickListener(new g5(yx0VarArr, (byte) 5));
        i3.addView(o51Var, vxe.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = i3;
        yx0VarArr[0] = h;
        h.R0 = false;
        h.G();
        e S = LaunchActivity.S();
        if (!gl.P1() && !gl.t1(S)) {
            yx0VarArr[0].U(S);
        }
        gv4Var.setPaused(false);
        yx0VarArr[0].show();
        yx0VarArr[0].n(new ona(gv4Var, b));
    }

    public static d9a j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, ohc ohcVar, atb atbVar) {
        oj ojVar = oj.a;
        d9a d9aVar = new d9a(context, atbVar, i, tL_starGiftUnique == null ? nj.h(fg7.s1(i).l4.o.f(), ojVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(oj.b) : tL_starGiftUnique.getResellAmount(ojVar), new zv9(ohcVar, r8, (byte) 13));
        d9a[] d9aVarArr = {d9aVar};
        d9aVar.show();
        return d9aVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final ohc ohcVar, atb atbVar) {
        yx0[] yx0VarArr;
        yx0 h = nm9.h(1, atbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        o51 o51Var = null;
        textView.setText(ue6.M0(2131747449, null));
        textView.setTextSize(1, 20.0f);
        int i = etb.G6;
        cub.X(textView, i, atbVar);
        linearLayout.addView(textView, vxe.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        sy7 sy7Var = new sy7(context, atbVar);
        sy7Var.setForceForceUseCenter(true);
        sy7Var.setText(ue6.M0(2131747450, null));
        sy7Var.setLeftPadding(gl.M(36.0f));
        cub.X(editTextBoldCursor, i, atbVar);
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
        cub.C(editTextBoldCursor, etb.lg, atbVar);
        cub.l(editTextBoldCursor, 36, etb.mg, atbVar);
        editTextBoldCursor.setGravity(ue6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new du0(sy7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, vxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, vxe.p(-1, -2, 1.0f, or7.D1));
        sy7Var.e(editTextBoldCursor);
        sy7Var.addView(linearLayout2, vxe.e(-1, -2, 48));
        linearLayout.addView(sy7Var, vxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        cub.X(textView2, etb.A6, null);
        sy7Var.addView(textView2, vxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        t96Var.setText(gl.E2(gl.O2(ue6.M0(2131747452, null), -1, 0, new lg1(context, (byte) 18), null), true));
        t96Var.setTextSize(1, 12.0f);
        cub.X(t96Var, etb.z6, atbVar);
        cub.G(t96Var, etb.Xc, atbVar);
        linearLayout.addView(t96Var, vxe.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o51 i2 = psb.i(24, atbVar, context, true);
        i2.i(ue6.M0(j > 0 ? 2131747448 : 2131747454, null), false, true);
        linearLayout.addView(i2, vxe.o(-1, 48));
        if (j > 0 && z) {
            o51 i3 = psb.i(24, atbVar, context, false);
            i3.i(ue6.M0(2131747453, null), false, false);
            linearLayout.addView(i3, vxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            o51Var = i3;
        }
        h.N = linearLayout;
        final yx0[] yx0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new s3b(editTextBoldCursor, sy7Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: x2b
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
                ohcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new a3b(editTextBoldCursor2, yx0VarArr2, (byte) 1));
                return true;
            }
        });
        y2b y2bVar = new y2b(zArr, ohcVar, editTextBoldCursor, i2, yx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(y2bVar);
        if (o51Var != null) {
            o51 o51Var2 = o51Var;
            y2b y2bVar2 = new y2b(zArr, ohcVar, o51Var2, editTextBoldCursor2, yx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            yx0VarArr = yx0VarArr2;
            o51Var2.setOnClickListener(y2bVar2);
        } else {
            yx0VarArr = yx0VarArr2;
        }
        yx0VarArr[0].G();
        yx0VarArr[0].setOnDismissListener(new dg4(editTextBoldCursor2, (byte) 3));
        yx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        gl.e3(new a3b(yx0VarArr, editTextBoldCursor2), Q instanceof ov1 ? ((ov1) Q).ea() : false ? 200L : 80L);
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
    public static yx0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final atb atbVar) {
        yx0 yx0Var;
        yx0[] yx0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        atb atbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        iq5 iq5Var;
        iq5 c;
        int i3;
        yx0[] yx0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        atb atbVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        yx0[] yx0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        lob lobVar;
        lob lobVar2;
        lob lobVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        TLRPC.Chat M0;
        int i6;
        iq5 c2;
        lob lobVar4;
        yx0[] yx0VarArr4;
        final int i7;
        final yx0[] yx0VarArr5;
        int i8;
        long j4;
        lob lobVar5;
        final yx0[] yx0VarArr6;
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
        yx0 yx0Var2 = new yx0(atbVar, context, false, false);
        yx0Var2.G();
        yx0[] yx0VarArr7 = new yx0[1];
        final LinearLayout i10 = nm9.i(context, 1);
        i10.setPadding(0, gl.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, gl.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                tl tlVar = new tl(gl.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                yx0VarArr = yx0VarArr7;
                yx0Var = yx0Var2;
                k3b k3bVar = new k3b(context, matrix, radialGradient, paint, tlVar);
                tlVar.l(k3bVar);
                tlVar.i(stargiftattributepattern.document, false);
                k3bVar.setOrientation(1);
                ne0 ne0Var = new ne0(context);
                f1(ne0Var.getImageReceiver(), starsTransaction.stargift, or7.p2);
                k3bVar.addView(ne0Var, vxe.t(or7.p2, or7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    g4f.a(ne0Var);
                    ne0Var.setOnClickListener(new zd((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = v5f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                k3bVar.addView(b, vxe.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = v5f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(ue6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                k3bVar.addView(b2, vxe.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = v5f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, ue6.L0(2131744677));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, ue6.L0(2131744757));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, ue6.L0(2131744700));
                }
                b3.setText(spannableStringBuilder);
                k3bVar.addView(b3, vxe.t(-2, -2, 17, 0, 11, 0, 17));
                i10.addView(k3bVar, vxe.o(-1, -2));
                atbVar2 = atbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i10;
                z3 = z9;
                z4 = z12;
                yx0VarArr2 = yx0VarArr;
                lob lobVar6 = new lob(context2, atbVar2);
                starGift = starsTransaction2.stargift;
                byte b4 = 16;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    atbVar3 = atbVar2;
                    viewGroup = linearLayout;
                    final yx0[] yx0VarArr8 = yx0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        yx0VarArr3 = yx0VarArr8;
                        lob lobVar7 = lobVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                lobVar7.e(ue6.L0(2131754216), ue6.L0(2131744578));
                                lobVar3 = lobVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                lobVar7.e(ue6.L0(2131746936), ue6.L0(2131744578));
                                lobVar3 = lobVar7;
                            } else {
                                lobVar3 = lobVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    lobVar7.e(ue6.L0(2131744608), ue6.L0(2131744578));
                                    lobVar3 = lobVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            t96 t96Var = new t96(context3, atbVar3);
                            t96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                            t96Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = etb.Xc;
                            cub.X(t96Var, i11, atbVar3);
                            cub.G(t96Var, i11, atbVar3);
                            t96Var.setTextSize(1, 14.0f);
                            t96Var.setSingleLine(true);
                            t96Var.setDisablePaddingsOffsetY(true);
                            qc0 qc0Var = new qc0(24.0f, i5, t96Var);
                            String L02 = ue6.L0(z3 ? 2131744575 : 2131744572);
                            co2 a = h4b.a(24, "fragment");
                            int M = gl.M(16.0f);
                            int M2 = gl.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            qc0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(qc0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new m3b(yx0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            t96Var.setText(spannableStringBuilder2);
                            lobVar7.m(t96Var, ue6.L0(2131744580));
                            lobVar3 = lobVar7;
                        } else {
                            z7 = z3;
                            lobVar7.e(ue6.L0(2131750473), ue6.L0(2131744578));
                            lobVar3 = lobVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ue6.L0(2131744607));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(lobVar3, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        o51 o51Var = new o51(context4, atbVar3);
                        o51Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(o51Var, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        yx0 yx0Var3 = yx0Var;
                        yx0Var3.N = viewGroup3;
                        yx0VarArr3[r3] = yx0Var3;
                        yx0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        yx0VarArr3[0].G();
                        S = LaunchActivity.S();
                        if (!gl.P1()) {
                        }
                        yx0VarArr3[0].show();
                        return yx0VarArr3[0];
                    }
                    final long n = bh3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        lobVar6.o(ue6.L0(positive ? 2131750144 : 2131749874), i, n, new r2b(yx0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            lobVar6.e(b1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ue6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), ue6.L0(2131744597));
                        }
                        charSequence = " ";
                        yx0VarArr3 = yx0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b5 = 2;
                            if (z4) {
                                atbVar3 = atbVar;
                                lob lobVar8 = lobVar6;
                                charSequence = " ";
                                lobVar8.j(ue6.L0(2131744877), ue6.L0(2131744876), new kd2(i, context, j, n, yx0VarArr8, atbVar3, (byte) 7));
                                lobVar8.o(ue6.L0(2131744878), i, n, new r2b(yx0VarArr8, n, (byte) 4));
                                context3 = context;
                                yx0VarArr3 = yx0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                lobVar2 = lobVar8;
                            } else {
                                atbVar3 = atbVar;
                                charSequence = " ";
                                if (z2) {
                                    lobVar6.o(ue6.L0(2131744855), i, n, new q2b(yx0VarArr8, starsTransaction, n, (byte) 1));
                                    lobVar6.o(ue6.L0(2131744854), i, dgc.h(i).e(), new Runnable() { // from class: p2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            int i12 = i;
                                            yx0[] yx0VarArr9 = yx0VarArr8;
                                            switch (b6) {
                                                case 0:
                                                    yx0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", dgc.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    yx0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", dgc.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    yx0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", dgc.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    lobVar6.j(ue6.L0(2131744853), ue6.L0(2131744852), new q2b(yx0VarArr8, starsTransaction, n, (byte) 2));
                                    lobVar6.e(J0(starsTransaction3.amount), ue6.L0(2131744856));
                                    i5 = i;
                                    yx0VarArr3 = yx0VarArr8;
                                    lobVar2 = lobVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        lob lobVar9 = lobVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b6 = 1;
                                            lobVar9.o(ue6.L0(2131749874), i, n, new Runnable() { // from class: t2b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b7 = b6;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    yx0[] yx0VarArr9 = yx0VarArr8;
                                                    switch (b7) {
                                                        case 0:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lobVar9.e(ue6.I(starsTransaction3.premium_gift_months, "Months"), ue6.L0(2131744581));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b7 = 2;
                                            yx0VarArr3 = yx0VarArr8;
                                            context3 = context;
                                            lobVar9.o(ue6.L0(2131744580), i, n, new Runnable() { // from class: t2b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b72 = b7;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    yx0[] yx0VarArr9 = yx0VarArr8;
                                                    switch (b72) {
                                                        case 0:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            yx0VarArr9[0].dismiss();
                                                            if (!rgc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(ov1.ga(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                y01.u(context5, ue6.M0(2131744571, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            lobVar2 = lobVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        yx0VarArr3 = yx0VarArr8;
                                        lobVar2 = lobVar9;
                                    } else {
                                        final byte b8 = 0;
                                        lobVar6.o(ue6.L0(2131744809), i, n, new Runnable() { // from class: t2b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b8;
                                                Context context5 = context;
                                                long j6 = n;
                                                yx0[] yx0VarArr9 = yx0VarArr8;
                                                switch (b72) {
                                                    case 0:
                                                        yx0VarArr9[0].dismiss();
                                                        if (!rgc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(ov1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            y01.u(context5, ue6.M0(2131744571, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        yx0VarArr9[0].dismiss();
                                                        if (!rgc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(ov1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            y01.u(context5, ue6.M0(2131744571, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        yx0VarArr9[0].dismiss();
                                                        if (!rgc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(ov1.ga(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            y01.u(context5, ue6.M0(2131744571, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        lobVar = lobVar6;
                                        yx0VarArr3 = yx0VarArr8;
                                        i5 = i;
                                        lobVar2 = lobVar;
                                    }
                                }
                            }
                            z7 = z3;
                            lobVar3 = lobVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = bh3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                M0 = fg7.s1(i5).M0(Long.valueOf(-n2));
                                if (M0 != null) {
                                }
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ue6.L0(2131744607));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(lobVar3, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            o51 o51Var2 = new o51(context4, atbVar3);
                            o51Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(o51Var2, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            yx0 yx0Var32 = yx0Var;
                            yx0Var32.N = viewGroup32;
                            yx0VarArr3[r3] = yx0Var32;
                            yx0Var32.R0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            yx0VarArr3[0].G();
                            S = LaunchActivity.S();
                            if (!gl.P1()) {
                            }
                            yx0VarArr3[0].show();
                            return yx0VarArr3[0];
                        }
                        long n3 = bh3.n(starsTransaction5.starref_peer);
                        lobVar6.j(ue6.L0(2131744877), ue6.L0(2131744876), new r2b(yx0VarArr8, j, (byte) 1));
                        lobVar6.o(ue6.L0(2131744880), i, n3, new r2b(yx0VarArr8, n3, (byte) 2));
                        lobVar6.o(ue6.L0(2131744875), i, n, new r2b(yx0VarArr8, n, (byte) 3));
                        lobVar6.e(bc.J0(starsTransaction5.starref_commission_permille), ue6.L0(2131744879));
                        charSequence = " ";
                        yx0VarArr3 = yx0VarArr8;
                        atbVar3 = atbVar;
                    }
                    lobVar = lobVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    lobVar2 = lobVar;
                    z7 = z3;
                    lobVar3 = lobVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ue6.L0(2131744607));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(lobVar3, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    o51 o51Var22 = new o51(context4, atbVar3);
                    o51Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(o51Var22, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    yx0 yx0Var322 = yx0Var;
                    yx0Var322.N = viewGroup322;
                    yx0VarArr3[r3] = yx0Var322;
                    yx0Var322.R0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    yx0VarArr3[0].G();
                    S = LaunchActivity.S();
                    if (!gl.P1()) {
                    }
                    yx0VarArr3[0].show();
                    return yx0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        k51 k51Var = (k51) ((iob) lobVar6.e(ue6.L0(2131744867), ue6.L0(2131744874)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        j2b.t(i).J(tL_inputSavedStarGiftUser, new cq2((Object) k51Var, i, (Object) context5, (Object) atbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = bh3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        lobVar6.o(ue6.L0(2131744857), i, n4, new r2b(yx0VarArr2, n4, (byte) 5));
                        yx0VarArr3 = yx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        atbVar3 = atbVar;
                        lobVar2 = lobVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        lobVar3 = lobVar2;
                    } else {
                        yx0VarArr3 = yx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        atbVar3 = atbVar;
                        lobVar3 = lobVar6;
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
                            String L03 = ue6.L0(2131750143);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750144;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            lobVar6.j(L03, sb.toString(), new z39(context6, i, str, b4));
                        }
                        final long e = dgc.h(i).e();
                        long n5 = bh3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    lobVar6.e(ue6.L0(starsTransaction6.refund ? 2131744869 : 2131744871), ue6.L0(2131744874));
                                } else {
                                    lobVar6.e(ue6.L0(starsTransaction6.refund ? 2131744871 : 2131744869), ue6.L0(2131744874));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                lobVar6.e(ue6.L0(2131744870), ue6.L0(2131744874));
                                j4 = e;
                                n5 = j4;
                            } else {
                                lobVar6.e(ue6.L0(2131744868), ue6.L0(2131744874));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            lobVar6.e(ue6.L0(starsTransaction6.refund ? 2131744869 : 2131744873), ue6.L0(2131744874));
                            j4 = n5;
                            n5 = e;
                        } else {
                            lobVar6.e(ue6.L0(starsTransaction6.refund ? 2131744872 : 2131744869), ue6.L0(2131744874));
                            j4 = e;
                        }
                        if (n5 != e) {
                            yx0VarArr6 = yx0VarArr2;
                            final byte b9 = 0;
                            atbVar3 = atbVar;
                            lobVar5 = lobVar6;
                            viewGroup = linearLayout;
                            final long j6 = n5;
                            j5 = e;
                            lobVar5.o(ue6.L0(i8), i, j6, new Runnable() { // from class: w2b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j7 = e;
                                    long j8 = j6;
                                    yx0[] yx0VarArr9 = yx0VarArr6;
                                    switch (b10) {
                                        case 0:
                                            yx0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = rw6.k(j8, "user_id");
                                                if (j8 == j7) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            yx0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = rw6.k(j8, "user_id");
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
                            atbVar3 = atbVar;
                            lobVar5 = lobVar6;
                            viewGroup = linearLayout;
                            yx0VarArr6 = yx0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j7 = j5;
                            final byte b10 = 1;
                            final long j8 = j4;
                            final yx0[] yx0VarArr9 = yx0VarArr6;
                            lobVar5.o(ue6.L0(2131749874), i, j8, new Runnable() { // from class: w2b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j72 = j7;
                                    long j82 = j8;
                                    yx0[] yx0VarArr92 = yx0VarArr9;
                                    switch (b102) {
                                        case 0:
                                            yx0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = rw6.k(j82, "user_id");
                                                if (j82 == j72) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            yx0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = rw6.k(j82, "user_id");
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
                        lob lobVar10 = lobVar5;
                        if ((n5 == e || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                zn2[] zn2VarArr = new zn2[1];
                                lobVar10.e(a1(starsTransaction6.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), zn2VarArr), ue6.L0(2131744597));
                                zn2 zn2Var = zn2VarArr[0];
                                if (zn2Var != null) {
                                    zn2Var.y = etb.v0(etb.Fi, atbVar3);
                                }
                            } else {
                                lobVar10.e(b1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(ue6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), ue6.L0(2131744597));
                            }
                        }
                        i5 = i;
                        lobVar3 = lobVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        yx0VarArr3 = yx0VarArr6;
                    } else {
                        atbVar3 = atbVar;
                        viewGroup = linearLayout;
                        final yx0[] yx0VarArr10 = yx0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            lobVar3 = lobVar6;
                            charSequence = " ";
                            z7 = z3;
                            yx0VarArr3 = yx0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? dgc.h(i).e() : j;
                            final long n6 = bh3.n(starsTransaction6.peer.peer);
                            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = ue6.L0(2131744855);
                                    Runnable q2bVar = new q2b(yx0VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (X1 == null || rgc.z(X1) || rgc.b(n6)) ? null : ue6.L0(2131750235);
                                    final byte b11 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: o2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            yx0[] yx0VarArr11 = yx0VarArr10;
                                            switch (b12) {
                                                case 0:
                                                    yx0 yx0Var4 = yx0VarArr11[0];
                                                    Objects.requireNonNull(yx0Var4);
                                                    new m05(context6, i7, n6, null, new lm9(yx0Var4, (byte) 11)).show();
                                                    break;
                                                default:
                                                    yx0 yx0Var5 = yx0VarArr11[0];
                                                    Objects.requireNonNull(yx0Var5);
                                                    new m05(context6, i7, n6, null, new lm9(yx0Var5, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    lobVar4 = lobVar6;
                                    yx0VarArr5 = yx0VarArr10;
                                    lobVar4.n(L04, i7, n6, q2bVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    lobVar4 = lobVar6;
                                    yx0VarArr5 = yx0VarArr10;
                                }
                                final byte b12 = 0;
                                lobVar4.o(ue6.L0(2131744854), i7, e2, new Runnable() { // from class: p2b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i12 = i7;
                                        yx0[] yx0VarArr92 = yx0VarArr5;
                                        switch (b62) {
                                            case 0:
                                                yx0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", dgc.h(i12).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                yx0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", dgc.h(i12).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                yx0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", dgc.h(i12).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                yx0VarArr4 = yx0VarArr5;
                            } else {
                                long j9 = e2;
                                if (n6 != j9) {
                                    final byte b13 = 1;
                                    lobVar6.o(ue6.L0(2131744855), i, j9, new Runnable() { // from class: p2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i12 = i;
                                            yx0[] yx0VarArr92 = yx0VarArr10;
                                            switch (b62) {
                                                case 0:
                                                    yx0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", dgc.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    yx0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", dgc.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    yx0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", dgc.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = ue6.L0(2131744854);
                                Runnable q2bVar2 = new q2b(yx0VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (X1 == null || rgc.z(X1) || rgc.b(n6)) ? null : ue6.L0(2131750235);
                                final byte b14 = 1;
                                Runnable runnable2 = new Runnable() { // from class: o2b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        yx0[] yx0VarArr11 = yx0VarArr10;
                                        switch (b122) {
                                            case 0:
                                                yx0 yx0Var4 = yx0VarArr11[0];
                                                Objects.requireNonNull(yx0Var4);
                                                new m05(context, i, n6, null, new lm9(yx0Var4, (byte) 11)).show();
                                                break;
                                            default:
                                                yx0 yx0Var5 = yx0VarArr11[0];
                                                Objects.requireNonNull(yx0Var5);
                                                new m05(context, i, n6, null, new lm9(yx0Var5, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                lobVar4 = lobVar6;
                                yx0VarArr4 = yx0VarArr10;
                                lobVar4.n(L06, i, n6, q2bVar2, L07, runnable2);
                            }
                            yx0[] yx0VarArr11 = yx0VarArr4;
                            charSequence = " ";
                            yx0VarArr3 = yx0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            lobVar3 = lobVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = bh3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    M0 = fg7.s1(i5).M0(Long.valueOf(-n22));
                    if (M0 != null) {
                        t96 t96Var2 = new t96(context3, atbVar3);
                        z8 = z7;
                        t96Var2.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                        t96Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i12 = etb.Xc;
                        cub.X(t96Var2, i12, atbVar3);
                        cub.G(t96Var2, i12, atbVar3);
                        t96Var2.setTextSize(1, 14.0f);
                        t96Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i13 = 0;
                            int i14 = 0;
                            while (i14 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i14);
                                int i15 = i14 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                int i16 = size;
                                int i17 = i13;
                                qq5 qq5Var = new qq5(24.0f, i5, t96Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i15;
                                    c2 = iq5.i(ud4.w(gl.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i15;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? iq5.c(ud4.w(gl.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    qq5Var.a(6.0f);
                                    qq5Var.b.d0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(qq5Var, 0, spannableString.length(), 33);
                                    spannableStringBuilder3.append((CharSequence) spannableString);
                                    spannableStringBuilder3.append(charSequence);
                                    i13 = i17 + 1;
                                } else {
                                    i13 = i17;
                                }
                                if (i13 >= 3) {
                                    break;
                                }
                                size = i16;
                                i14 = i6;
                                arrayList = arrayList2;
                            }
                        }
                        spannableStringBuilder3.append(charSequence);
                        int length = spannableStringBuilder3.length();
                        String K = ae2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            rw6.v(sb2, fg7.s1(i5).N2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        q2b q2bVar3 = new q2b(yx0VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new n3b(q2bVar3), length, spannableStringBuilder3.length(), 33);
                        t96Var2.setSingleLine(true);
                        t96Var2.setEllipsize(TextUtils.TruncateAt.END);
                        t96Var2.setText(spannableStringBuilder3);
                        t96Var2.setOnClickListener(new nxa(q2bVar3, (byte) 4));
                        lobVar3.m(t96Var2, ue6.L0(starsTransaction3.reaction ? 2131744589 : 2131744590));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = ue6.L0(2131744595);
                            String str2 = starsTransaction3.id;
                            lobVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new w1b((Object) yx0VarArr3, (Object) atbVar3, (byte) 2));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            lobVar3.e(ue6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ue6.L0(2131744601));
                        }
                        lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ue6.L0(2131744607));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                C0(lobVar3, i5, starGift2, atbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                lobVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(lobVar3, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), ue6.L0(2131744576));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            t96 t96Var3 = new t96(context4, atbVar3);
                            cub.X(t96Var3, etb.z6, atbVar3);
                            cub.G(t96Var3, etb.Xc, atbVar3);
                            t96Var3.setTextSize(1, 14.0f);
                            t96Var3.setText(gl.Q2(ue6.L0(2131744573), new lg1(context4, (byte) 16)));
                            t96Var3.setGravity(17);
                            viewGroup3222.addView(t96Var3, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        o51 o51Var222 = new o51(context4, atbVar3);
                        o51Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            o51Var222.h(ue6.L0(2131744569), false);
                        } else {
                            r3 = 0;
                            o51Var222.h(ue6.L0(2131747548), false);
                        }
                        viewGroup3222.addView(o51Var222, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        yx0 yx0Var3222 = yx0Var;
                        yx0Var3222.N = viewGroup3222;
                        yx0VarArr3[r3] = yx0Var3222;
                        yx0Var3222.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            o51Var222.setOnClickListener(new f29(context4, starsTransaction3));
                        } else {
                            o51Var222.setOnClickListener(new g5(yx0VarArr3, (byte) 4));
                        }
                        yx0VarArr3[0].G();
                        S = LaunchActivity.S();
                        if (!gl.P1() && !gl.t1(S)) {
                            yx0VarArr3[0].U(S);
                        }
                        yx0VarArr3[0].show();
                        return yx0VarArr3[0];
                    }
                }
                z8 = z7;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = ue6.L0(2131744595);
                    String str22 = starsTransaction3.id;
                    lobVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new w1b((Object) yx0VarArr3, (Object) atbVar3, (byte) 2));
                }
                if (starsTransaction3.floodskip) {
                    lobVar3.e(ue6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), ue6.L0(2131744601));
                }
                lobVar3.e(ue6.Z(2131742331, ue6.D0().r0().format(new Date(starsTransaction3.date * 1000)), ue6.D0().o0().format(new Date(starsTransaction3.date * 1000))), ue6.L0(2131744607));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(lobVar3, vxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                o51 o51Var2222 = new o51(context4, atbVar3);
                o51Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(o51Var2222, vxe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                yx0 yx0Var32222 = yx0Var;
                yx0Var32222.N = viewGroup32222;
                yx0VarArr3[r3] = yx0Var32222;
                yx0Var32222.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                yx0VarArr3[0].G();
                S = LaunchActivity.S();
                if (!gl.P1()) {
                    yx0VarArr3[0].U(S);
                }
                yx0VarArr3[0].show();
                return yx0VarArr3[0];
            }
        }
        yx0Var = yx0Var2;
        yx0VarArr = yx0VarArr7;
        z2 = z10;
        final ne0 ne0Var2 = new ne0(context);
        if (starsTransaction.premium_gift) {
            g1(ne0Var2, ne0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i10.addView(ne0Var2, vxe.t(or7.p2, or7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            co2 a2 = eea.a(100, "search");
            int M3 = gl.M(40.0f);
            int M4 = gl.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            ne0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i10;
                    z3 = z9;
                    z4 = z12;
                    z5 = z;
                    j2 = j;
                    atbVar2 = atbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(ne0Var2, ne0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(ne0Var2, ne0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(ne0Var2, vxe.t(or7.p2, or7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i10;
                    z5 = z;
                    j2 = j;
                    atbVar2 = atbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            ne0Var2.setRoundRadius(gl.M(50.0f));
                            z4 = z12;
                            ne0Var2.q(iq5.p(c3d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            ne0Var2.setRoundRadius(gl.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                bc0 bc0Var = new bc0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = fg7.s1(i2).X1(Long.valueOf(j3));
                                    bc0Var.n(X12);
                                    ne0Var2.g(X12, bc0Var);
                                } else {
                                    TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(-j3));
                                    bc0Var.l(M02);
                                    ne0Var2.g(M02, bc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = bh3.n(peer);
                            bc0 bc0Var2 = new bc0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(ne0Var2, vxe.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        co2 a3 = eea.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = gl.M(40.0f);
                        int M6 = gl.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        ne0Var2.setImageDrawable(a3);
                    }
                } else {
                    ne0Var2.setRoundRadius(gl.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = iq5.i(ud4.w(gl.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = iq5.c(ud4.w(gl.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        iq5Var = null;
                        ne0Var2.k(iq5Var, "100_100", null, null, null, 0);
                        i10.addView(ne0Var2, vxe.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: s2b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : bh3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i18 = 0; i18 < starsTransaction7.extended_media.size(); i18++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i18);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction7.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j10 = -n7;
                                    tL_peerChannel.channel_id = j10;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j10;
                                    tL_message.date = starsTransaction7.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new z77(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), atbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new l3b(ne0Var2, i10, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        atbVar2 = atbVar;
                        i2 = i;
                        linearLayout = i10;
                        j2 = j;
                        ne0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    iq5Var = c;
                    ne0Var2.k(iq5Var, "100_100", null, null, null, 0);
                    i10.addView(ne0Var2, vxe.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: s2b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : bh3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < starsTransaction7.extended_media.size(); i18++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i18);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction7.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j10 = -n7;
                                tL_peerChannel.channel_id = j10;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j10;
                                tL_message.date = starsTransaction7.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new z77(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), atbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new l3b(ne0Var2, i10, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    atbVar2 = atbVar;
                    i2 = i;
                    linearLayout = i10;
                    j2 = j;
                    ne0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = etb.j5;
                nf4.x(textView, i3, atbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z5, starsTransaction2));
                TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(gl.o());
                m.setGravity(17);
                cub.X(m, !positive ? etb.lk : etb.nk, atbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, ue6.L0(2131744677));
                } else if (starsTransaction2.failed) {
                    cub.X(m, etb.nk, atbVar2);
                    D0(spannableStringBuilder4, m, ue6.L0(2131744757));
                } else if (starsTransaction2.pending) {
                    cub.X(m, etb.pk, atbVar2);
                    D0(spannableStringBuilder4, m, ue6.L0(2131744700));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, vxe.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : fg7.s1(i2).X1(Long.valueOf(bh3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : fg7.s1(i2).X1(Long.valueOf(bh3.n(starsTransaction2.received_by)));
                        boolean D = rgc.D(X13);
                        if (D) {
                            cub.X(m, etb.G6, atbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        t96 t96Var4 = new t96(context2);
                        cub.X(t96Var4, i3, atbVar2);
                        t96Var4.setTextSize(i4, 16.0f);
                        t96Var4.setGravity(17);
                        cub.G(t96Var4, etb.Xc, atbVar2);
                        t96Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = rgc.l(X14);
                            L0 = ue6.Z(2131754624, objArr);
                        } else {
                            L0 = ue6.L0(2131754623);
                        }
                        yx0VarArr2 = yx0VarArr;
                        t96Var4.setText(TextUtils.concat(gl.T2(L0), " ", gl.E2(gl.Q2(ue6.L0(2131749371).replace(' ', (char) 160), new v2b(context2, yx0VarArr2)), true)));
                        linearLayout.addView(t96Var4, vxe.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        yx0VarArr2 = yx0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            cub.X(textView2, i3, atbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, vxe.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    lob lobVar62 = new lob(context2, atbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b42 = 16;
                    if (starGift != null) {
                    }
                } else {
                    t96 t96Var5 = new t96(context2);
                    cub.X(t96Var5, i3, atbVar2);
                    t96Var5.setTextSize(1, 14.0f);
                    t96Var5.setGravity(17);
                    cub.G(t96Var5, etb.Xc, atbVar2);
                    t96Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) gl.T2(ue6.Z(2131744587, bc.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == dgc.h(i2).e() || ae2.w(2, fg7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) gl.E2(gl.Q2(ue6.L0(2131744586).replace(' ', (char) 160), new lm0(j2, i2, (byte) 3)), true));
                    }
                    t96Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(t96Var5, vxe.t(-1, -2, 17, 36, 0, 36, 4));
                    yx0VarArr2 = yx0VarArr;
                    lob lobVar622 = new lob(context2, atbVar2);
                    starGift = starsTransaction2.stargift;
                    byte b422 = 16;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                ne0Var2.setImageDrawable(new lza(ne0Var2, starsTransaction.stargift, 94, 0.44f));
                i10.addView(ne0Var2, vxe.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(ne0Var2.getImageReceiver(), starsTransaction.stargift, or7.p2);
                i10.addView(ne0Var2, vxe.t(or7.p2, or7.p2, 17, 0, -8, 0, 10));
            }
        }
        atbVar2 = atbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i10;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = etb.j5;
        nf4.x(textView3, i3, atbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z5, starsTransaction2));
        TextView m2 = zo8.m(linearLayout, textView3, vxe.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(gl.o());
        m2.setGravity(17);
        cub.X(m2, !positive ? etb.lk : etb.nk, atbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, vxe.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        yx0VarArr2 = yx0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            cub.X(textView22, i3, atbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, vxe.t(-1, -2, 17, 36, 0, 36, 4));
        }
        lob lobVar6222 = new lob(context2, atbVar2);
        starGift = starsTransaction2.stargift;
        byte b4222 = 16;
        if (starGift != null) {
        }
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, atb atbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, atbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, atb atbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = fg7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, atbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        yic c;
        if (z && (charSequence instanceof Spanned)) {
            for (zn2 zn2Var : (zn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), zn2.class)) {
                Drawable drawable = zn2Var.c;
                if (drawable != null && !(drawable instanceof yic) && (c = yic.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(zn2Var.c.getBounds());
                    zn2Var.c = c;
                    zn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        ub9 ub9Var = this.c;
        if (ub9Var == null || this.V == null || ub9Var.getLayoutParams() == null) {
            return;
        }
        int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
        int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
        gl.w3(this.c, 0, y, 0, y2);
        ub9 ub9Var2 = this.c;
        int i = -y;
        ub9Var2.setPadding(ub9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, qec qecVar) {
        ub9 ub9Var;
        o1("FILL_BEFORE");
        xpa xpaVar = this.V;
        boolean z = xpaVar != null && xpaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        j2b v = j2b.v(this.currentAccount, false);
        sb sbVar = (sb) super.o0(getParentActivity());
        hdc hdcVar = new hdc(-2);
        hdcVar.c = sbVar;
        arrayList.add(hdcVar);
        arrayList.add(hdc.k(this.j0));
        o51 o51Var = this.s0;
        if (o51Var != null) {
            o51Var.setVisibility(getMessagesController().l4.F2.f ? 0 : 8);
        }
        arrayList.add(hdc.D(null));
        if (getMessagesController().l4.L2.f) {
            arrayList.add(xb.i(-4, getThemedColor(etb.lk), ha2.b0(ue6.M0(2131743411, null)), ue6.M0(2131743412, null)));
            arrayList.add(hdc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            pp1.o(2131744850, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = e4b.b;
                hdc L = hdc.L(e4b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(hdc.q(arrayList.size(), 33));
            } else if (!v.y) {
                hdc c = hdc.c(-3, R.drawable.arrow_more, ue6.M0(2131744849, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(hdc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(hdc.n(this.W, -2));
            if (z && (ub9Var = this.c) != null) {
                ub9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(hdc.m(this.h0));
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
        hdc G;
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
        final o3b o3bVar;
        final yx0[] yx0VarArr;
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
            j2b.v(this.currentAccount, false).r();
            pz4.a1(true, ak0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            j2b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new bh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(z3b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                j2b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new td7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(e4b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            atb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            yx0 i8 = zo8.i(parentActivity, false, 1, resourceProvider);
            yx0[] yx0VarArr2 = new yx0[1];
            LinearLayout l = nf4.l(parentActivity, 1);
            l.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, vxe.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            o3b o3bVar2 = new o3b(zArr3, yx0VarArr2);
            or7.f(i7).a(o3bVar2, or7.B3);
            long n = bh3.n(starsSubscription.peer);
            ne0 ne0Var = new ne0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(n));
                String r = rgc.r(X1);
                boolean v = rgc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = fg7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                ne0Var.setRoundRadius(gl.M(21.0f));
                zArr2 = zArr;
                ne0Var.q(iq5.p(c3d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                ne0Var.setRoundRadius(gl.M(50.0f));
                bc0 bc0Var = new bc0((atb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = fg7.s1(i7).M0(Long.valueOf(-n));
                    bc0Var.p(M02);
                    ne0Var.g(M02, bc0Var);
                    frameLayout.addView(ne0Var, vxe.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    cub.x(frameLayout, drawable, etb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, vxe.e(28, 28, 17));
                        imageView.setTranslationX(gl.M(34.0f));
                        imageView.setTranslationY(gl.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, vxe.e(28, 28, 17));
                        imageView2.setTranslationX(gl.M(34.0f));
                        imageView2.setTranslationY(gl.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    nf4.x(textView, etb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(ue6.M0(2131744618, null));
                    }
                    l.addView(textView, vxe.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    cub.X(textView2, etb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, ue6.a0(null, null, 2131744630, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, ue6.a0(null, null, 2131744630, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, vxe.t(-1, -2, 17, 20, 0, 20, 4));
                    lob lobVar = new lob(parentActivity, resourceProvider);
                    t96 t96Var = new t96(parentActivity, resourceProvider);
                    t96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
                    t96Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = etb.Xc;
                    cub.X(t96Var, i10, resourceProvider);
                    cub.G(t96Var, i10, resourceProvider);
                    t96Var.setTextSize(1, 14.0f);
                    t96Var.setSingleLine(true);
                    t96Var.setDisablePaddingsOffsetY(true);
                    qc0 qc0Var = new qc0(24.0f, i7, t96Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = fg7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || rgc.z(X12);
                        str4 = rgc.r(X12);
                        qc0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = fg7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        qc0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new p3b(yx0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    t96Var.setText(spannableStringBuilder);
                    if (!z3) {
                        lobVar.m(t96Var, ue6.M0(i2 < 0 ? 2131744642 : z ? 2131744652 : 2131744657, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        lobVar.g(ue6.M0(z ? 2131744650 : 2131744655, null), starsSubscription.title, null, null);
                    }
                    lobVar.g(ue6.M0(2131744623, str3), ue6.a0(null, null, 2131742331, ue6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), ue6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744616;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744617 : 2131744615;
                    }
                    lobVar.g(ue6.M0(i4, null), ue6.a0(null, null, 2131742331, ue6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), ue6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(lobVar, vxe.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    t96 t96Var2 = new t96(activity2, resourceProvider);
                    int i11 = etb.z6;
                    cub.X(t96Var2, i11, resourceProvider);
                    cub.G(t96Var2, i10, resourceProvider);
                    t96Var2.setTextSize(1, 14.0f);
                    t96Var2.setText(gl.O2(ue6.M0(2131744573, null), -1, 0, new m9(activity2, (byte) 5), null));
                    t96Var2.setGravity(17);
                    l.addView(t96Var2, vxe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        o3bVar = o3bVar2;
                        yx0VarArr = yx0VarArr2;
                        i5 = i7;
                        t96 t96Var3 = new t96(activity2, resourceProvider);
                        cub.X(t96Var3, i11, resourceProvider);
                        cub.G(t96Var3, i10, resourceProvider);
                        t96Var3.setTextSize(1, 14.0f);
                        t96Var3.setText(ue6.a0(null, null, 2131744632, ue6.u(starsSubscription.until_date, false)));
                        t96Var3.setSingleLine(false);
                        t96Var3.setMaxLines(4);
                        t96Var3.setGravity(17);
                        l.addView(t96Var3, vxe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            o51 o51Var = new o51(resourceProvider, activity2, true);
                            o51Var.setRoundRadius(24);
                            r5 = 0;
                            o51Var.i(ue6.M0(2131744658, null), false, true);
                            l.addView(o51Var, vxe.o(-1, 48));
                            o51Var.setOnClickListener(new r73(o51Var, starsSubscription, i5, yx0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = l;
                            yx0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d3b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    or7.f(i5).n(o3bVar, or7.B3);
                                }
                            });
                            yx0VarArr[r5].G();
                            S = LaunchActivity.S();
                            if (!gl.P1() && !gl.t1(S)) {
                                yx0VarArr[r5].U(S);
                            }
                            yx0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        t96 t96Var4 = new t96(activity2, resourceProvider);
                        cub.X(t96Var4, i11, resourceProvider);
                        cub.G(t96Var4, i10, resourceProvider);
                        t96Var4.setTextSize(1, 14.0f);
                        t96Var4.setText(ue6.a0(null, null, z2 ? 2131744653 : 2131744628, ue6.u(starsSubscription.until_date, false)));
                        t96Var4.setSingleLine(false);
                        t96Var4.setMaxLines(4);
                        t96Var4.setGravity(17);
                        l.addView(t96Var4, vxe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        o51 o51Var2 = new o51(resourceProvider, activity2, true);
                        o51Var2.i(ue6.M0(z2 ? 2131744654 : 2131744629, null), false, true);
                        l.addView(o51Var2, vxe.o(-1, 48));
                        o3bVar = o3bVar2;
                        yx0VarArr = yx0VarArr2;
                        b3b b3bVar = new b3b(o51Var2, i7, starsSubscription, yx0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        o51Var2.setOnClickListener(b3bVar);
                    } else {
                        o3bVar = o3bVar2;
                        yx0VarArr = yx0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            t96 t96Var5 = new t96(activity2, resourceProvider);
                            cub.X(t96Var5, etb.nk, resourceProvider);
                            cub.G(t96Var5, i10, resourceProvider);
                            t96Var5.setTextSize(1, 14.0f);
                            t96Var5.setText(ue6.M0(z ? 2131744651 : 2131744656, null));
                            t96Var5.setSingleLine(false);
                            t96Var5.setMaxLines(4);
                            t96Var5.setGravity(17);
                            l.addView(t96Var5, vxe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            t96 t96Var6 = new t96(activity2, resourceProvider);
                            cub.X(t96Var6, etb.nk, resourceProvider);
                            cub.G(t96Var6, i10, resourceProvider);
                            t96Var6.setTextSize(1, 14.0f);
                            t96Var6.setText(ue6.M0(2131744645, null));
                            t96Var6.setSingleLine(false);
                            t96Var6.setMaxLines(4);
                            t96Var6.setGravity(17);
                            l.addView(t96Var6, vxe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                o51 o51Var3 = new o51(resourceProvider, activity2, true);
                                o51Var3.i(ue6.M0(2131744627, null), false, true);
                                l.addView(o51Var3, vxe.o(-1, 48));
                                o51Var3.setOnClickListener(new ae(o51Var3, starsSubscription, i5, yx0VarArr, chat4, str2));
                            }
                        } else {
                            t96 t96Var7 = new t96(activity2, resourceProvider);
                            cub.X(t96Var7, i11, resourceProvider);
                            cub.G(t96Var7, i10, resourceProvider);
                            t96Var7.setTextSize(1, 14.0f);
                            t96Var7.setText(ue6.a0(null, null, 2131744648, ue6.u(starsSubscription.until_date, false)));
                            t96Var7.setSingleLine(false);
                            t96Var7.setMaxLines(4);
                            t96Var7.setGravity(17);
                            l.addView(t96Var7, vxe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final o51 o51Var4 = new o51(resourceProvider, activity2, false);
                            o51Var4.i(ue6.M0(2131744649, null), false, true);
                            o51Var4.setTextColorKey(etb.nk);
                            l.addView(o51Var4, vxe.o(-1, 48));
                            o51Var4.setOnClickListener(new View.OnClickListener() { // from class: c3b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final o51 o51Var5 = o51Var4;
                                    if (o51Var5.R) {
                                        return;
                                    }
                                    o51Var5.setLoading(true);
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
                                    final yx0[] yx0VarArr3 = yx0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: h3b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            gl.d3(new pt9(i12, o51Var5, tLObject, starsSubscription2, z4, z5, yx0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = l;
                    yx0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d3b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            or7.f(i5).n(o3bVar, or7.B3);
                        }
                    });
                    yx0VarArr[r5].G();
                    S = LaunchActivity.S();
                    if (!gl.P1()) {
                        yx0VarArr[r5].U(S);
                    }
                    yx0VarArr[r5].show();
                }
                TLRPC.User X13 = fg7.s1(i7).X1(Long.valueOf(n));
                bc0Var.q(X13);
                ne0Var.g(X13, bc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(ne0Var, vxe.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            cub.x(frameLayout, drawable3, etb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            nf4.x(textView3, etb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, vxe.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            cub.X(textView22, etb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, vxe.t(-1, -2, 17, 20, 0, 20, 4));
            lob lobVar2 = new lob(parentActivity, resourceProvider);
            t96 t96Var8 = new t96(parentActivity, resourceProvider);
            t96Var8.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
            t96Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = etb.Xc;
            cub.X(t96Var8, i102, resourceProvider);
            cub.G(t96Var8, i102, resourceProvider);
            t96Var8.setTextSize(1, 14.0f);
            t96Var8.setSingleLine(true);
            t96Var8.setDisablePaddingsOffsetY(true);
            qc0 qc0Var2 = new qc0(24.0f, i7, t96Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(qc0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new p3b(yx0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            t96Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            lobVar2.g(ue6.M0(2131744623, str3), ue6.a0(null, null, 2131742331, ue6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), ue6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744616;
            lobVar2.g(ue6.M0(i4, null), ue6.a0(null, null, 2131742331, ue6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), ue6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(lobVar2, vxe.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            t96 t96Var22 = new t96(activity22, resourceProvider);
            int i112 = etb.z6;
            cub.X(t96Var22, i112, resourceProvider);
            cub.G(t96Var22, i102, resourceProvider);
            t96Var22.setTextSize(1, 14.0f);
            t96Var22.setText(gl.O2(ue6.M0(2131744573, null), -1, 0, new m9(activity22, (byte) 5), null));
            t96Var22.setGravity(17);
            l.addView(t96Var22, vxe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = l;
            yx0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d3b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    or7.f(i5).n(o3bVar, or7.B3);
                }
            });
            yx0VarArr[r5].G();
            S = LaunchActivity.S();
            if (!gl.P1()) {
            }
            yx0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new d4b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new d4b(context, this.resourceProvider).show();
    }

    public final void P0() {
        j2b.v(this.currentAccount, false).r();
        pz4.a1(true, ak0.a(this.currentAccount).b());
    }

    public final void Q0(hdc hdcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                p31.b0(this).I(R.raw.stars_topup, ue6.M0(2131744806, null), gl.T2(ue6.G((int) hdcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                j2b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                p31.b0(this).Q(R.raw.error, 36, ue6.a0(null, null, 2131743523, str)).j();
            }
        }
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = gl.M(238.0f);
        xpa xpaVar = new xpa(context);
        this.V = xpaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        xpaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            wn5 wn5Var = this.parentLayout;
            this.c0 = (wn5Var == null || !((ActionBarLayout) wn5Var).T0) ? gl.m : 0;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new jc9(this, (byte) 14));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        xpa xpaVar2 = this.V;
        xpaVar2.getClass();
        this.W = new iv8((byte) 8, context, xpaVar2);
        this.U = new l4b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new iv8((byte) 10, context, this);
        super.createView(context);
        a45 a45Var = this.s;
        getBaseSimpleGlass().j(a45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new j3b(a45Var, b), (byte) 9);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        xpa xpaVar3 = this.V;
        xpaVar3.addView(this.X, xpaVar3.indexOfChild(view), vxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        n2b n2bVar = new n2b(this, b);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, n2bVar, q53Var, 380L, false);
        this.Y = qm0Var;
        this.Z = new qm0(1, new n2b(this, c3 == true ? 1 : 0), q53Var, 380L, false);
        this.a0 = new qm0(2, new n2b(this, (byte) 2), q53Var, 380L, false);
        qm0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new wt7(this, (byte) 28));
        r1();
        ul0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(izd.l(this.resourceProvider));
        c4.r(gl.M(9.66f));
        c4.s(gl.M(18.0f));
        view.setBackground(c4);
        wn5 wn5Var2 = this.parentLayout;
        if (wn5Var2 != null && ((ActionBarLayout) wn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        gv4 gv4Var = new gv4(context, 1, 2);
        this.T = gv4Var;
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, vxe.d(or7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(ue6.M0(2131743858, null), gl.E2(gl.O2(ue6.M0(2131743855, null), -1, 0, new lg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new l89(this, (byte) 11));
        rl4 rl4Var = new rl4(getParentActivity());
        this.i0 = rl4Var;
        this.s.addView(rl4Var, vxe.c(-1.0f, -1));
        j2b v = j2b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(24.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        cub.U(this.l0, etb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        qq5 qq5Var = new qq5(42.0f, this.currentAccount, this.l0);
        t69 t69Var = new t69(R.raw.star_reaction, gl.M(42.0f), gl.M(42.0f));
        ImageReceiver imageReceiver = qq5Var.b;
        imageReceiver.g0(t69Var);
        imageReceiver.M(2);
        qq5Var.f = false;
        qq5Var.h = -gl.M(3.0f);
        this.k0.setSpan(qq5Var, 0, 1, 33);
        this.j0.addView(this.l0, vxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(ue6.M0(2131742338, null));
        cub.X(this.m0, etb.z6, this.resourceProvider);
        this.j0.addView(this.m0, vxe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        f56 f56Var = new f56((byte) 27, getParentActivity(), this);
        this.o0 = f56Var;
        frameLayout2.addView(f56Var);
        o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
        this.p0 = o51Var;
        o51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: u2b
            public final /* synthetic */ m4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                Context context2 = context;
                m4b m4bVar = this.b;
                switch (b2) {
                    case 0:
                        m4bVar.N0(context2);
                        break;
                    default:
                        m4bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, vxe.e(-1, 48, or7.D1));
        stb stbVar = new stb((byte) 19, getParentActivity(), this);
        this.q0 = stbVar;
        frameLayout2.addView(stbVar);
        o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
        this.r0 = o51Var2;
        o51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new zn2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131744612, null));
        this.r0.i(spannableStringBuilder, false, true);
        o51 o51Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        o51Var3.setOnClickListener(new View.OnClickListener(this) { // from class: u2b
            public final /* synthetic */ m4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c5;
                Context context2 = context;
                m4b m4bVar = this.b;
                switch (b2) {
                    case 0:
                        m4bVar.N0(context2);
                        break;
                    default:
                        m4bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, vxe.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o51 o51Var4 = new o51(this.resourceProvider, getParentActivity(), true);
        this.n0 = o51Var4;
        o51Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new zn2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131744669, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: z2b
            public final /* synthetic */ m4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                m4b m4bVar = this.b;
                switch (b2) {
                    case 0:
                        m4bVar.presentFragment(new mt0(0, m4bVar.getUserConfig().e()));
                        break;
                    default:
                        m4bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, vxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, vxe.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o51 o51Var5 = new o51(this.resourceProvider, getParentActivity(), false);
        this.s0 = o51Var5;
        o51Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new zn2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ue6.M0(2131743856, null));
        this.s0.i(spannableStringBuilder3, false, true);
        o51 o51Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        o51Var6.setOnClickListener(new View.OnClickListener(this) { // from class: z2b
            public final /* synthetic */ m4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = c6;
                m4b m4bVar = this.b;
                switch (b2) {
                    case 0:
                        m4bVar.presentFragment(new mt0(0, m4bVar.getUserConfig().e()));
                        break;
                    default:
                        m4bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, vxe.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        vb vbVar = this.v0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        wt0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.w3;
        int i4 = or7.B3;
        int i5 = or7.A3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            vb vbVar = this.v0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            h0();
            return;
        }
        if (i == i5) {
            j2b v = j2b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                vb vbVar2 = this.v0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                h0();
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
        if (i == or7.z3) {
            p1();
        } else if (i == or7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // b45
    public final void h0() {
        xpa xpaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (xpaVar = this.V) != null && this.b0 != -1) {
            xpaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // b45
    public final void i0() {
        this.s.addView(this.V, vxe.c(-1.0f, -1));
        this.V.v(this.c, new n2b(this, (byte) 3));
        xpa xpaVar = this.V;
        l4b l4bVar = this.U;
        xpaVar.y(l4bVar, l4bVar.b, new wka((byte) 11));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        xpa xpaVar = this.V;
        return xpaVar == null || motionEvent == null || xpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // b45
    public final cc9 k0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new cn8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override // b45
    public final a86 l0(Context context) {
        xpa xpaVar = this.V;
        xpaVar.getClass();
        return new rg2((Object) xpaVar, (byte) 5);
    }

    @Override // b45
    public final e0b m0() {
        return new t3b(getParentActivity(), 75, 1);
    }

    @Override // b45
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = zo8.p("Stars event=", str, " row=");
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
            iv8 iv8Var = this.W;
            p.append((iv8Var == null || iv8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            iv8 iv8Var2 = this.W;
            p.append(iv8Var2 == null ? 0 : iv8Var2.getTop());
            p.append(" boundaryHeight=");
            iv8 iv8Var3 = this.W;
            p.append(iv8Var3 != null ? iv8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            xpa xpaVar = this.V;
            if (xpaVar.a) {
                xpaVar.b = Math.max(xpaVar.b, 30);
                xpaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.w3);
        or7.f(this.currentAccount).b(this, or7.z3);
        or7.f(this.currentAccount).b(this, or7.A3);
        or7.f(this.currentAccount).b(this, or7.B3);
        or7.f(this.currentAccount).b(this, or7.D3);
        j2b.v(this.currentAccount, false).Q(true);
        j2b.v(this.currentAccount, false).P();
        j2b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ub9 ub9Var = this.c;
        if (ub9Var != null) {
            ub9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.w3);
        or7.f(this.currentAccount).n(this, or7.z3);
        or7.f(this.currentAccount).n(this, or7.A3);
        or7.f(this.currentAccount).n(this, or7.B3);
        or7.f(this.currentAccount).n(this, or7.D3);
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gv4 gv4Var = this.T;
        if (gv4Var != null) {
            gv4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gv4 gv4Var = this.T;
        if (gv4Var != null) {
            gv4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        j2b v = j2b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(ue6.M0(v.m().amount > 0 ? 2131744797 : 2131744798, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // b45
    public final float q0() {
        ub9 ub9Var = this.c;
        if (ub9Var == null) {
            return 0.0f;
        }
        return ub9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        f56 f56Var = this.o0;
        if (z2) {
            f56Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: g3b
                public final /* synthetic */ m4b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    m4b m4bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                m4bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                m4bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: g3b
                public final /* synthetic */ m4b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    m4b m4bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                m4bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                m4bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        f56Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // b45
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // b45
    public final void s0(boolean z) {
        qm0 qm0Var = this.a0;
        if (qm0Var == null || qm0Var.f == z) {
            return;
        }
        qm0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.Y;
        float f = qm0Var == null ? 0.0f : qm0Var.e;
        qm0 qm0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (qm0Var2 != null ? qm0Var2.e : 0.0f)) * gl.M(44.0f)));
    }

    @Override // b45
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        xpa xpaVar = this.V;
        this.f0 = xpaVar != null && xpaVar.f0;
        ub9 ub9Var = this.c;
        if (ub9Var != null && this.Q >= 0) {
            this.R -= ub9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
