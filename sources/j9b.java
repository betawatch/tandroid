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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j9b extends h75 implements nv7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public gx4 T;
    public i9b U;
    public hua V;
    public pz8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public pz8 h0;
    public qn4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public o61 n0;
    public s86 o0;
    public o61 p0;
    public qyb q0;
    public o61 r0;
    public o61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final zea g0 = new zea(this, 27);

    public j9b() {
        this.N = true;
    }

    public static void D0(jtb jtbVar, int i, TL_stars.StarGift starGift, yxb yxbVar) {
        TextView textView = (TextView) ((gtb) jtbVar.g(hi6.M0(2131750251, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        qh6 qh6Var = new qh6(textView, bm.M(90.0f), 0, yxbVar);
        qh6Var.a(cyb.p1(0.21f, textView.getPaint().getColor()), cyb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(qh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? hi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : hi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(hi6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? hi6.H(',', "Gift2Availability2ValueNone", i3) : hi6.K("Gift2Availability4Value", i2, ',', hi6.E(i3, ',')));
                return;
            }
        }
        final d7b v = d7b.v(i, false);
        final long j = starGift.id;
        final hp9 hp9Var = new hp9(textView, (byte) 14);
        final boolean[] zArr = {false};
        final nv7[] nv7VarArr = new nv7[1];
        nv7VarArr[0] = new nv7() { // from class: p6b
            @Override // nv7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                d7b d7bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = rv7.I3) || (G = (d7bVar = d7b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                rv7.f(d7bVar.a).n(nv7VarArr[0], i6);
                hp9Var.a(G);
            }
        };
        int i4 = v.a;
        rv7 f = rv7.f(i4);
        nv7 nv7Var = nv7VarArr[0];
        int i5 = rv7.I3;
        f.a(nv7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            rv7.f(i4).n(nv7VarArr[0], i5);
            hp9Var.a(G);
        }
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new l8b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount) {
        return I0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(hi6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(hi6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(hi6.E(Math.abs(j3), c)));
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

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(hi6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + bm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(hi6.E(Math.abs(j2), c)));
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

    public static SpannableStringBuilder K0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) hi6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(hi6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) hi6.M0(2131744644, null));
        return spannableStringBuilder;
    }

    public static String L0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(hi6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return hi6.M0(2131744492, null);
        }
        if (starsTransaction.posts_search) {
            return hi6.M0(2131744496, null);
        }
        if (starsTransaction.premium_gift) {
            return hi6.M0(2131744495, null);
        }
        if (starsTransaction.phonegroup_message) {
            return hi6.M0(starsTransaction.reaction ? 2131744504 : 2131744505, null);
        }
        if (starsTransaction.paid_message) {
            return hi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return hi6.M0(2131744519, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return hi6.M0(2131744764, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return hi6.a0(null, null, 2131744721, fc.K0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return hi6.M0(2131749867, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return hi6.M0(z3 ? 2131749866 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749863 : 2131749864 : 2131749865, null);
            }
            return hi6.M0(z3 ? 2131749869 : starsAmount.amount > 0 ? 2131749868 : starsTransaction.stargift_upgrade ? 2131749860 : 2131749861, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return hi6.M0(2131744723, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return hi6.M0(2131744653, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return hi6.M0(rlc.D(lj7.s1(i).X1(Long.valueOf(si3.n(starsTransaction.sent_by)))) ? 2131744661 : 2131744662, null);
            }
            return hi6.M0(2131744662, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = si3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = dlc.t0;
            if (n >= 0) {
                return rlc.r(lj7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = lj7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? hi6.M0(2131744521, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? hi6.M0(2131744522, null) : hi6.M0(2131744483, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744511;
                return hi6.M0(i2, null);
            }
        }
        i2 = 2131744481;
        return hi6.M0(i2, null);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f) {
        return T0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        ip2 ip2Var = new ip2(R.drawable.diamond, 0);
        ip2Var.d = false;
        ip2Var.r = 0.0f;
        ip2Var.s = f2;
        ip2Var.H = f3;
        ip2Var.I = f;
        ip2Var.J = f;
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "💎", "💎️");
        bm.L2(spannableStringBuilder, "💎", "💎 ");
        bm.L2(spannableStringBuilder, spannableString, "💎");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, ip2[] ip2VarArr) {
        return Z0(false, charSequence, f, ip2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, ip2[] ip2VarArr) {
        return Z0(z, charSequence, f, ip2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, ip2[] ip2VarArr, float f2, float f3) {
        ip2 ip2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (ip2VarArr == null || (ip2Var = ip2VarArr[0]) == null) {
            ip2Var = new ip2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (ip2VarArr != null) {
                ip2VarArr[0] = ip2Var;
            }
        }
        ip2Var.r = 0.0f;
        ip2Var.s = f2;
        ip2Var.H = f3;
        if (z) {
            ip2Var.d = false;
            float f4 = f * 0.2f;
            ip2Var.I = f4;
            ip2Var.J = f4;
        } else {
            ip2Var.I = f;
            ip2Var.J = f;
        }
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, ip2[] ip2VarArr) {
        ip2 ip2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (ip2VarArr == null || (ip2Var = ip2VarArr[0]) == null) {
            ip2Var = new ip2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            ip2Var.I = f;
            ip2Var.J = f;
        }
        if (z) {
            ip2Var.d = false;
        }
        if (ip2VarArr != null) {
            ip2VarArr[0] = ip2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, ip2[] ip2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, ip2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder c1(boolean z, CharSequence charSequence, float f, ip2[] ip2VarArr) {
        int i;
        String str;
        ip2 ip2Var;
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
        if (ip2VarArr != null) {
            ip2Var = ip2VarArr[0];
            if (ip2Var == null) {
                if (ip2VarArr.length > 0) {
                    ip2Var = new ip2(i, 0);
                    ip2VarArr[0] = ip2Var;
                }
            }
            ip2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            ip2Var.I = f;
            ip2Var.J = f;
            spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
            bm.L2(spannableStringBuilder, "⭐", "⭐️");
            bm.L2(spannableStringBuilder, "⭐", "⭐ ");
            bm.L2(spannableStringBuilder, spannableString, "⭐");
            bm.L2(spannableStringBuilder, "XTR", "XTR ");
            bm.L2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        ip2Var = new ip2(i, 0);
        ip2Var.d = false;
        if (z) {
        }
        ip2Var.I = f;
        ip2Var.J = f;
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static z7b d1(mf0 mf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final zm3 zm3Var = new zm3(z, i, str, imageReceiver, new boolean[1]);
        zm3Var.run();
        final byte b2 = 0;
        return new z7b(rv7.f(i).h(mf0Var, z ? rv7.a3 : rv7.Z2, new xmc() { // from class: y7b
            @Override // xmc
            public final void a(Object obj) {
                byte b3 = b2;
                zm3 zm3Var2 = zm3Var;
                switch (b3) {
                    case 0:
                        zm3Var2.run();
                        break;
                    default:
                        zm3Var2.run();
                        break;
                }
            }
        }), rv7.f(i).h(mf0Var, rv7.A0, new xmc() { // from class: y7b
            @Override // xmc
            public final void a(Object obj) {
                byte b3 = b;
                zm3 zm3Var2 = zm3Var;
                switch (b3) {
                    case 0:
                        zm3Var2.run();
                        break;
                    default:
                        zm3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void e1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        d1(mf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void f1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = wf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(st5.b(document), io4.m(i, i, "_"), st5.c(x, document), io4.m(i, i, "_"), ks3.d(document.thumbs, cyb.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void g1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        f1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static z7b h1(mf0 mf0Var, ImageReceiver imageReceiver, int i) {
        return d1(mf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void i1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        d1(mf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, yxb yxbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i3 = ps9.i(context, 1);
        i3.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, h3f.t(-1, rv7.f2, 7, 0, 0, 0, 10));
        o8b o8bVar = new o8b(context, 70, 0);
        frameLayout.addView(o8bVar, h3f.c(-1.0f, -1));
        gx4 gx4Var = new gx4(context, 1, 2);
        ww4 ww4Var = gx4Var.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        gx4Var.setStarParticlesView(o8bVar);
        frameLayout.addView(gx4Var, h3f.d(rv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gx4Var.setPaused(false);
        TextView textView = new TextView(context);
        zu2.s(textView, cyb.d5, yxbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(hi6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = ct8.m(i3, textView, h3f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(cyb.Y(bm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(bm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(hi6.H(' ', "BoostingBoostsCount", i4)));
        ip2 ip2Var = new ip2(R.drawable.mini_boost_badge, 2);
        float M = bm.M(0.66f);
        ip2Var.r = 0.0f;
        ip2Var.s = M;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, h3f.t(-2, 20, 17, 20, 4, 20, 4));
        jtb jtbVar = new jtb(context, yxbVar);
        jtbVar.o(hi6.M0(2131753614, null), i, j, new l7b(vy0VarArr, j, (byte) 6));
        jtbVar.g(hi6.M0(2131753613, null), hi6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = hi6.M0(2131753602, null);
            String M02 = hi6.M0(2131753601, null);
            i2 = 1;
            hw6 hw6Var = new hw6((Object) vy0VarArr, j, (Object) boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            jtbVar.j(M0, M02, hw6Var);
        } else {
            i2 = 1;
        }
        String M03 = hi6.M0(2131753649, null);
        String format = hi6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = hi6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        jtbVar.g(M03, hi6.a0(null, null, 2131742240, objArr), null, null);
        String M04 = hi6.M0(2131753594, null);
        String format3 = hi6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = hi6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        jtbVar.g(M04, hi6.a0(null, null, 2131742240, objArr2), null, null);
        i3.addView(jtbVar, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        fd6 fd6Var = new fd6(context, yxbVar);
        ezb.X(fd6Var, cyb.t6, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        fd6Var.setTextSize(i2, 14.0f);
        fd6Var.setText(bm.Q2(hi6.M0(2131744486, null), -1, 0, new jh1(context, b), null));
        fd6Var.setGravity(17);
        i3.addView(fd6Var, h3f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.i(hi6.M0(2131747473, null), false, true);
        o61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        i3.addView(o61Var, h3f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.N = i3;
        vy0VarArr[0] = g;
        g.R0 = false;
        g.G();
        e S = LaunchActivity.S();
        if (!bm.R1() && !bm.v1(S)) {
            vy0VarArr[0].U(S);
        }
        gx4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new zea(gx4Var, (byte) 28));
    }

    public static fda k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, qmc qmcVar, yxb yxbVar) {
        jk jkVar = jk.a;
        fda fdaVar = new fda(context, yxbVar, i, tL_starGiftUnique == null ? ik.h(lj7.s1(i).n4.o.f(), jkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(jk.b) : tL_starGiftUnique.getResellAmount(jkVar), new to9(qmcVar, r8, (byte) 16));
        fda[] fdaVarArr = {fdaVar};
        fdaVar.show();
        return fdaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final qmc qmcVar, yxb yxbVar) {
        vy0[] vy0VarArr;
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        o61 o61Var = null;
        textView.setText(hi6.M0(2131747374, null));
        textView.setTextSize(1, 20.0f);
        int i = cyb.A6;
        ezb.X(textView, i, yxbVar);
        linearLayout.addView(textView, h3f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        x28 x28Var = new x28(context, yxbVar);
        x28Var.setForceForceUseCenter(true);
        x28Var.setText(hi6.M0(2131747375, null));
        x28Var.setLeftPadding(bm.M(36.0f));
        ezb.X(editTextBoldCursor, i, yxbVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        ezb.C(editTextBoldCursor, cyb.fg, yxbVar);
        ezb.l(editTextBoldCursor, 36, cyb.gg, yxbVar);
        editTextBoldCursor.setGravity(hi6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(x28Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, h3f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, h3f.p(-1, -2, 1.0f, rv7.D1));
        x28Var.e(editTextBoldCursor);
        x28Var.addView(linearLayout2, h3f.e(-1, -2, 48));
        linearLayout.addView(x28Var, h3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        ezb.X(textView2, cyb.u6, null);
        x28Var.addView(textView2, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        fd6 fd6Var = new fd6(context, null);
        fd6Var.setText(bm.G2(bm.Q2(hi6.M0(2131747377, null), -1, 0, new jh1(context, (byte) 18), null), true));
        fd6Var.setTextSize(1, 12.0f);
        ezb.X(fd6Var, cyb.t6, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        linearLayout.addView(fd6Var, h3f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o61 i2 = j4c.i(24, yxbVar, context, true);
        i2.i(hi6.M0(j > 0 ? 2131747373 : 2131747379, null), false, true);
        linearLayout.addView(i2, h3f.o(-1, 48));
        if (j > 0 && z) {
            o61 i3 = j4c.i(24, yxbVar, context, false);
            i3.i(hi6.M0(2131747378, null), false, false);
            linearLayout.addView(i3, h3f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            o61Var = i3;
        }
        g.N = linearLayout;
        final vy0[] vy0VarArr2 = {g};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new m8b(editTextBoldCursor, x28Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: r7b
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
                qmcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new u7b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        s7b s7bVar = new s7b(zArr, qmcVar, editTextBoldCursor, i2, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(s7bVar);
        if (o61Var != null) {
            o61 o61Var2 = o61Var;
            s7b s7bVar2 = new s7b(zArr, qmcVar, o61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            o61Var2.setOnClickListener(s7bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].G();
        vy0VarArr[0].setOnDismissListener(new fi4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        bm.g3(new u7b(vy0VarArr, editTextBoldCursor2), Q instanceof gw1 ? ((gw1) Q).ba() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f7f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0fb5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0fff  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x1051  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x1089  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x10b3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1098  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x105d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0ffb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a94  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0d7b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0e36  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0e70 A[LOOP:0: B:68:0x0ddf->B:77:0x0e70, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0e7c A[EDGE_INSN: B:78:0x0e7c->B:79:0x0e7c BREAK  A[LOOP:0: B:68:0x0ddf->B:77:0x0e70], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0efa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0f0d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f1d  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v90 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vy0 m1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final yxb yxbVar) {
        vy0 vy0Var;
        vy0[] vy0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        yxb yxbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        st5 st5Var;
        st5 c;
        int i3;
        final vy0[] vy0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        TL_stars.StarsTransaction starsTransaction3;
        yxb yxbVar3;
        ViewGroup viewGroup;
        Context context3;
        CharSequence charSequence;
        int i5;
        boolean z7;
        jtb jtbVar;
        jtb jtbVar2;
        jtb jtbVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        byte b;
        TL_stars.StarGift starGift2;
        vy0[] vy0VarArr3;
        ?? r3;
        vy0[] vy0VarArr4;
        e S;
        String str;
        CharSequence charSequence2;
        int i6;
        int i7;
        st5 st5Var2;
        st5 c2;
        final vy0[] vy0VarArr5;
        jtb jtbVar4;
        jtb jtbVar5;
        vy0[] vy0VarArr6;
        final int i8;
        final vy0[] vy0VarArr7;
        int i9;
        long j4;
        jtb jtbVar6;
        long j5;
        TL_stars.StarsAmount starsAmount;
        ViewGroup viewGroup2;
        jtb jtbVar7;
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
        vy0 vy0Var2 = new vy0(yxbVar, context, false, false);
        vy0Var2.G();
        vy0[] vy0VarArr8 = new vy0[1];
        final LinearLayout i11 = ps9.i(context, 1);
        i11.setPadding(0, bm.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, bm.M(8.0f));
        i11.setClipChildren(false);
        i11.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                om omVar = new om(bm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                vy0VarArr = vy0VarArr8;
                vy0Var = vy0Var2;
                e8b e8bVar = new e8b(context, matrix, radialGradient, paint, omVar);
                omVar.l(e8bVar);
                omVar.i(stargiftattributepattern.document, false);
                e8bVar.setOrientation(1);
                mf0 mf0Var = new mf0(context);
                g1(mf0Var.getImageReceiver(), starsTransaction.stargift, rv7.p2);
                e8bVar.addView(mf0Var, h3f.t(rv7.p2, rv7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    r9f.a(mf0Var);
                    mf0Var.setOnClickListener(new ue((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b2 = kbf.b(context, 20.0f, 0, true, null);
                b2.setTextColor(-1);
                b2.setText(tL_starGiftUnique.title);
                e8bVar.addView(b2, h3f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b3 = kbf.b(context, 13.0f, 0, false, null);
                b3.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b3.setText(hi6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                e8bVar.addView(b3, h3f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b4 = kbf.b(context, 18.0f, 0, true, null);
                b4.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b4.setText(X0(starsAmount3, TextUtils.concat(positive ? "+" : "", H0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b4.getText());
                if (starsTransaction.refund) {
                    E0(spannableStringBuilder, b4, hi6.L0(2131744590));
                } else if (starsTransaction.failed) {
                    E0(spannableStringBuilder, b4, hi6.L0(2131744670));
                } else if (starsTransaction.pending) {
                    E0(spannableStringBuilder, b4, hi6.L0(2131744613));
                }
                b4.setText(spannableStringBuilder);
                e8bVar.addView(b4, h3f.t(-2, -2, 17, 0, 11, 0, 17));
                i11.addView(e8bVar, h3f.o(-1, -2));
                yxbVar2 = yxbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i11;
                z3 = z9;
                z4 = z12;
                vy0VarArr2 = vy0VarArr;
                jtb jtbVar8 = new jtb(context2, yxbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    starsTransaction3 = starsTransaction2;
                    yxbVar3 = yxbVar2;
                    viewGroup = linearLayout;
                    vy0[] vy0VarArr9 = vy0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction3.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        context3 = context;
                        charSequence = " ";
                        vy0VarArr2 = vy0VarArr9;
                        jtb jtbVar9 = jtbVar8;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                jtbVar9.e(hi6.L0(2131754216), hi6.L0(2131744491));
                                jtbVar3 = jtbVar9;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                jtbVar9.e(hi6.L0(2131746861), hi6.L0(2131744491));
                                jtbVar3 = jtbVar9;
                            } else {
                                jtbVar3 = jtbVar9;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    jtbVar9.e(hi6.L0(2131744521), hi6.L0(2131744491));
                                    jtbVar3 = jtbVar9;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            fd6 fd6Var = new fd6(context3, yxbVar3);
                            fd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                            fd6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i12 = cyb.Rc;
                            ezb.X(fd6Var, i12, yxbVar3);
                            ezb.G(fd6Var, i12, yxbVar3);
                            fd6Var.setTextSize(1, 14.0f);
                            fd6Var.setSingleLine(true);
                            fd6Var.setDisablePaddingsOffsetY(true);
                            pd0 pd0Var = new pd0(24.0f, i5, fd6Var);
                            String L02 = hi6.L0(z3 ? 2131744488 : 2131744485);
                            lp2 a = d9b.a(24, "fragment");
                            int M = bm.M(16.0f);
                            int M2 = bm.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            pd0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(pd0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new g8b(vy0VarArr2, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            fd6Var.setText(spannableStringBuilder2);
                            jtbVar9.m(fd6Var, hi6.L0(2131744493));
                            jtbVar3 = jtbVar9;
                        } else {
                            z7 = z3;
                            jtbVar9.e(hi6.L0(2131750475), hi6.L0(2131744491));
                            jtbVar3 = jtbVar9;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        b = 9;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) == 0) {
                        }
                        if (!z8) {
                        }
                        o61 o61Var = new o61(context3, yxbVar3);
                        o61Var.f();
                        if ((starsTransaction3.flags & 32) == 0) {
                        }
                        viewGroup3.addView(o61Var, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        vy0 vy0Var3 = vy0Var;
                        vy0Var3.N = viewGroup3;
                        vy0VarArr3[r3] = vy0Var3;
                        vy0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) == 0) {
                        }
                        vy0VarArr4[0].G();
                        S = LaunchActivity.S();
                        if (!bm.R1()) {
                        }
                        vy0VarArr4[0].show();
                        return vy0VarArr4[0];
                    }
                    final long n = si3.n(starsTransactionPeer2.peer);
                    if (starsTransaction3.paid_message) {
                        jtbVar8.o(hi6.L0(positive ? 2131750142 : 2131749873), i, n, new l7b(vy0VarArr9, n, (byte) 0));
                        if (starsTransaction3.starref_amount != null && starsTransaction3.starref_commission_permille > 0) {
                            jtbVar8.e(c1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(hi6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsTransaction3.amount.toDouble())), ',')), 0.8f, null), hi6.L0(2131744510));
                        }
                    } else {
                        if (!z13) {
                            final byte b5 = 2;
                            if (!z4) {
                                charSequence = " ";
                                vy0VarArr2 = vy0VarArr9;
                                if (z2) {
                                    jtbVar8.o(hi6.L0(2131744768), i, n, new k7b(vy0VarArr2, starsTransaction3, n, (byte) 1));
                                    jtbVar8.o(hi6.L0(2131744767), i, dlc.h(i).e(), new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            int i13 = i;
                                            vy0[] vy0VarArr10 = vy0VarArr2;
                                            switch (b6) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", dlc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr10[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", dlc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr10[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", dlc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    jtbVar8.j(hi6.L0(2131744766), hi6.L0(2131744765), new k7b(vy0VarArr2, starsTransaction, n, (byte) 2));
                                    jtbVar8.e(K0(starsTransaction3.amount), hi6.L0(2131744769));
                                    context3 = context;
                                    i5 = i;
                                    jtbVar2 = jtbVar8;
                                } else if (!starsTransaction3.subscription || z) {
                                    jtb jtbVar10 = jtbVar8;
                                    if (starsTransaction3.premium_gift) {
                                        final byte b6 = 1;
                                        jtbVar10.o(hi6.L0(2131749873), i, n, new Runnable() { // from class: n7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                Context context4 = context;
                                                long j6 = n;
                                                vy0[] vy0VarArr10 = vy0VarArr2;
                                                switch (b7) {
                                                    case 0:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        jtbVar10.e(hi6.I(starsTransaction3.premium_gift_months, "Months"), hi6.L0(2131744494));
                                    } else if (!starsTransaction3.posts_search) {
                                        String L03 = hi6.L0(2131744493);
                                        final byte b7 = 2;
                                        Runnable runnable = new Runnable() { // from class: n7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                Context context4 = context;
                                                long j6 = n;
                                                vy0[] vy0VarArr10 = vy0VarArr2;
                                                switch (b72) {
                                                    case 0:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr10[0].dismiss();
                                                        if (!rlc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(gw1.da(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, hi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        vy0VarArr2 = vy0VarArr2;
                                        context3 = context;
                                        jtbVar10.o(L03, i, n, runnable);
                                        i5 = i;
                                        jtbVar2 = jtbVar10;
                                    }
                                    context3 = context;
                                    i5 = i;
                                    vy0VarArr2 = vy0VarArr2;
                                    jtbVar2 = jtbVar10;
                                } else {
                                    final byte b8 = 0;
                                    jtbVar8.o(hi6.L0(2131744722), i, n, new Runnable() { // from class: n7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b8;
                                            Context context4 = context;
                                            long j6 = n;
                                            vy0[] vy0VarArr10 = vy0VarArr2;
                                            switch (b72) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    if (!rlc.C(j6)) {
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            S2.presentFragment(gw1.da(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        v11.u(context4, hi6.M0(2131744484, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr10[0].dismiss();
                                                    if (!rlc.C(j6)) {
                                                        e S3 = LaunchActivity.S();
                                                        if (S3 != null) {
                                                            S3.presentFragment(gw1.da(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        v11.u(context4, hi6.M0(2131744484, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr10[0].dismiss();
                                                    if (!rlc.C(j6)) {
                                                        e S4 = LaunchActivity.S();
                                                        if (S4 != null) {
                                                            S4.presentFragment(gw1.da(j6));
                                                            break;
                                                        }
                                                    } else {
                                                        v11.u(context4, hi6.M0(2131744484, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    context3 = context;
                                    jtbVar = jtbVar8;
                                    vy0VarArr2 = vy0VarArr2;
                                }
                                z7 = z3;
                                jtbVar3 = jtbVar2;
                                starsTransactionPeer = starsTransaction3.peer;
                                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                }
                                z8 = z7;
                                b = 9;
                                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                                }
                                if (starsTransaction3.floodskip) {
                                }
                                jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                                starGift2 = starsTransaction3.stargift;
                                if (starGift2 != null) {
                                }
                                ViewGroup viewGroup32 = viewGroup;
                                viewGroup32.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                                if ((starsTransaction3.flags & 32) == 0) {
                                }
                                if (!z8) {
                                }
                                o61 o61Var2 = new o61(context3, yxbVar3);
                                o61Var2.f();
                                if ((starsTransaction3.flags & 32) == 0) {
                                }
                                viewGroup32.addView(o61Var2, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                                vy0 vy0Var32 = vy0Var;
                                vy0Var32.N = viewGroup32;
                                vy0VarArr3[r3] = vy0Var32;
                                vy0Var32.R0 = r3;
                                if ((starsTransaction3.flags & 32) == 0) {
                                }
                                vy0VarArr4[0].G();
                                S = LaunchActivity.S();
                                if (!bm.R1()) {
                                }
                                vy0VarArr4[0].show();
                                return vy0VarArr4[0];
                            }
                            charSequence = " ";
                            vy0VarArr2 = vy0VarArr9;
                            jtb jtbVar11 = jtbVar8;
                            jtbVar11.j(hi6.L0(2131744790), hi6.L0(2131744789), new le2(i, context, j, n, vy0VarArr2, yxbVar3, (byte) 7));
                            jtbVar11.o(hi6.L0(2131744791), i, n, new l7b(vy0VarArr2, n, (byte) 4));
                            context3 = context;
                            jtbVar = jtbVar11;
                            i5 = i;
                            jtbVar2 = jtbVar;
                            z7 = z3;
                            jtbVar3 = jtbVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                            }
                            z8 = z7;
                            b = 9;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup322 = viewGroup;
                            viewGroup322.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            if (!z8) {
                            }
                            o61 o61Var22 = new o61(context3, yxbVar3);
                            o61Var22.f();
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            viewGroup322.addView(o61Var22, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            vy0 vy0Var322 = vy0Var;
                            vy0Var322.N = viewGroup322;
                            vy0VarArr3[r3] = vy0Var322;
                            vy0Var322.R0 = r3;
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            vy0VarArr4[0].G();
                            S = LaunchActivity.S();
                            if (!bm.R1()) {
                            }
                            vy0VarArr4[0].show();
                            return vy0VarArr4[0];
                        }
                        long n2 = si3.n(starsTransaction3.starref_peer);
                        jtbVar8.j(hi6.L0(2131744790), hi6.L0(2131744789), new l7b(vy0VarArr9, j, (byte) 1));
                        jtbVar8.o(hi6.L0(2131744793), i, n2, new l7b(vy0VarArr9, n2, (byte) 2));
                        jtbVar8.o(hi6.L0(2131744788), i, n, new l7b(vy0VarArr9, n, (byte) 3));
                        jtbVar8.e(fc.K0(starsTransaction3.starref_commission_permille), hi6.L0(2131744792));
                    }
                    context3 = context;
                    charSequence = " ";
                    vy0VarArr2 = vy0VarArr9;
                    jtbVar = jtbVar8;
                    i5 = i;
                    jtbVar2 = jtbVar;
                    z7 = z3;
                    jtbVar3 = jtbVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    b = 9;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup3222 = viewGroup;
                    viewGroup3222.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    if (!z8) {
                    }
                    o61 o61Var222 = new o61(context3, yxbVar3);
                    o61Var222.f();
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    viewGroup3222.addView(o61Var222, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    vy0 vy0Var3222 = vy0Var;
                    vy0Var3222.N = viewGroup3222;
                    vy0VarArr3[r3] = vy0Var3222;
                    vy0Var3222.R0 = r3;
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    vy0VarArr4[0].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                    }
                    vy0VarArr4[0].show();
                    return vy0VarArr4[0];
                }
                if (!starsTransaction2.stargift_upgrade) {
                    Context context4 = context2;
                    starsTransaction3 = starsTransaction2;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str2 = starGift.slug;
                        if (TextUtils.isEmpty(str2)) {
                            i9 = 2131750142;
                        } else {
                            String L04 = hi6.L0(2131750141);
                            StringBuilder sb = new StringBuilder();
                            i9 = 2131750142;
                            sb.append(starsTransaction3.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction3.stargift.num);
                            jtbVar8.j(L04, sb.toString(), new iy8((Object) context4, i, (Object) str2, (byte) 19));
                        }
                        final long e = dlc.h(i).e();
                        long n3 = si3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction3.peer).peer);
                        if (!starsTransaction3.offer) {
                            if (starsTransaction3.stargift_resale) {
                                if (negative) {
                                    jtbVar8.e(hi6.L0(starsTransaction3.refund ? 2131744782 : 2131744784), hi6.L0(2131744787));
                                } else {
                                    jtbVar8.e(hi6.L0(starsTransaction3.refund ? 2131744784 : 2131744782), hi6.L0(2131744787));
                                    j4 = e;
                                }
                            } else if (starsTransaction3.stargift_drop_original_details) {
                                jtbVar8.e(hi6.L0(2131744783), hi6.L0(2131744787));
                                j4 = e;
                                n3 = j4;
                            } else {
                                jtbVar8.e(hi6.L0(2131744781), hi6.L0(2131744787));
                            }
                            j4 = n3;
                            n3 = e;
                        } else if (negative) {
                            jtbVar8.e(hi6.L0(starsTransaction3.refund ? 2131744782 : 2131744786), hi6.L0(2131744787));
                            j4 = n3;
                            n3 = e;
                        } else {
                            jtbVar8.e(hi6.L0(starsTransaction3.refund ? 2131744785 : 2131744782), hi6.L0(2131744787));
                            j4 = e;
                        }
                        if (n3 != e) {
                            vy0VarArr5 = vy0VarArr2;
                            final byte b9 = 0;
                            yxbVar3 = yxbVar;
                            jtbVar6 = jtbVar8;
                            viewGroup = linearLayout;
                            final long j6 = n3;
                            j5 = e;
                            jtbVar6.o(hi6.L0(i9), i, j6, new Runnable() { // from class: q7b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j7 = e;
                                    long j8 = j6;
                                    vy0[] vy0VarArr10 = vy0VarArr5;
                                    switch (b10) {
                                        case 0:
                                            vy0VarArr10[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = d37.k(j8, "user_id");
                                                if (j8 == j7) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            vy0VarArr10[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = d37.k(j8, "user_id");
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
                            yxbVar3 = yxbVar;
                            jtbVar6 = jtbVar8;
                            viewGroup = linearLayout;
                            vy0VarArr5 = vy0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j7 = j5;
                            final byte b10 = 1;
                            final long j8 = j4;
                            final vy0[] vy0VarArr10 = vy0VarArr5;
                            jtbVar6.o(hi6.L0(2131749873), i, j8, new Runnable() { // from class: q7b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j72 = j7;
                                    long j82 = j8;
                                    vy0[] vy0VarArr102 = vy0VarArr10;
                                    switch (b102) {
                                        case 0:
                                            vy0VarArr102[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = d37.k(j82, "user_id");
                                                if (j82 == j72) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            vy0VarArr102[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = d37.k(j82, "user_id");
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
                        jtbVar4 = jtbVar6;
                        if ((n3 == e || starsTransaction3.stargift_resale) && (starsAmount = starsTransaction3.starref_amount) != null && starsTransaction3.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction3.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction3.amount.amount + starsTransaction3.starref_amount.amount;
                                ip2[] ip2VarArr = new ip2[1];
                                jtbVar4.e(b1(starsTransaction3.amount, "⭐️ " + ((Object) H0(tL_starsTonAmount)), ip2VarArr), hi6.L0(2131744510));
                                ip2 ip2Var = ip2VarArr[0];
                                if (ip2Var != null) {
                                    ip2Var.y = cyb.u0(cyb.xi, yxbVar3);
                                }
                            } else {
                                jtbVar4.e(c1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(hi6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), hi6.L0(2131744510));
                            }
                        }
                    } else {
                        yxbVar3 = yxbVar;
                        viewGroup = linearLayout;
                        vy0VarArr5 = vy0VarArr2;
                        jtbVar4 = jtbVar8;
                        if (!starsTransaction3.refund) {
                            long e2 = j == 0 ? dlc.h(i).e() : j;
                            final long n4 = si3.n(starsTransaction3.peer.peer);
                            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(n4));
                            if (positive) {
                                if (n4 != e2) {
                                    String L05 = hi6.L0(2131744768);
                                    Runnable k7bVar = new k7b(vy0VarArr5, starsTransaction3, n4, (byte) 4);
                                    String L06 = (X1 == null || rlc.z(X1) || rlc.b(n4)) ? null : hi6.L0(2131750233);
                                    final byte b11 = 0;
                                    i8 = i;
                                    Runnable runnable2 = new Runnable() { // from class: i7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            vy0[] vy0VarArr11 = vy0VarArr5;
                                            switch (b12) {
                                                case 0:
                                                    vy0 vy0Var4 = vy0VarArr11[0];
                                                    Objects.requireNonNull(vy0Var4);
                                                    new p35(context, i8, n4, null, new hp9(vy0Var4, (byte) 13)).show();
                                                    break;
                                                default:
                                                    vy0 vy0Var5 = vy0VarArr11[0];
                                                    Objects.requireNonNull(vy0Var5);
                                                    new p35(context, i8, n4, null, new hp9(vy0Var5, (byte) 13)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    jtbVar5 = jtbVar4;
                                    vy0VarArr7 = vy0VarArr5;
                                    jtbVar5.n(L05, i8, n4, k7bVar, L06, runnable2);
                                } else {
                                    i8 = i;
                                    jtbVar5 = jtbVar4;
                                    vy0VarArr7 = vy0VarArr5;
                                }
                                final byte b12 = 0;
                                jtbVar5.o(hi6.L0(2131744767), i8, e2, new Runnable() { // from class: j7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i13 = i8;
                                        vy0[] vy0VarArr102 = vy0VarArr7;
                                        switch (b62) {
                                            case 0:
                                                vy0VarArr102[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", dlc.h(i13).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                vy0VarArr102[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", dlc.h(i13).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr102[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", dlc.h(i13).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                vy0VarArr6 = vy0VarArr7;
                                starsTransaction3 = starsTransaction;
                            } else {
                                long j9 = e2;
                                if (n4 != j9) {
                                    final byte b13 = 1;
                                    jtbVar4.o(hi6.L0(2131744768), i, j9, new Runnable() { // from class: j7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i13 = i;
                                            vy0[] vy0VarArr102 = vy0VarArr5;
                                            switch (b62) {
                                                case 0:
                                                    vy0VarArr102[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", dlc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr102[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", dlc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr102[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", dlc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L07 = hi6.L0(2131744767);
                                Runnable k7bVar2 = new k7b(vy0VarArr5, starsTransaction, n4, (byte) 0);
                                starsTransaction3 = starsTransaction;
                                String L08 = (X1 == null || rlc.z(X1) || rlc.b(n4)) ? null : hi6.L0(2131750233);
                                final byte b14 = 1;
                                Runnable runnable3 = new Runnable() { // from class: i7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        vy0[] vy0VarArr11 = vy0VarArr5;
                                        switch (b122) {
                                            case 0:
                                                vy0 vy0Var4 = vy0VarArr11[0];
                                                Objects.requireNonNull(vy0Var4);
                                                new p35(context, i, n4, null, new hp9(vy0Var4, (byte) 13)).show();
                                                break;
                                            default:
                                                vy0 vy0Var5 = vy0VarArr11[0];
                                                Objects.requireNonNull(vy0Var5);
                                                new p35(context, i, n4, null, new hp9(vy0Var5, (byte) 13)).show();
                                                break;
                                        }
                                    }
                                };
                                jtbVar5 = jtbVar4;
                                String str3 = L08;
                                vy0VarArr6 = vy0VarArr5;
                                jtbVar5.n(L07, i, n4, k7bVar2, str3, runnable3);
                            }
                            context3 = context;
                            charSequence = " ";
                            vy0VarArr2 = vy0VarArr6;
                            z7 = z3;
                            jtbVar3 = jtbVar5;
                            i5 = i;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                            }
                            z8 = z7;
                            b = 9;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32222 = viewGroup;
                            viewGroup32222.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            if (!z8) {
                            }
                            o61 o61Var2222 = new o61(context3, yxbVar3);
                            o61Var2222.f();
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            viewGroup32222.addView(o61Var2222, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            vy0 vy0Var32222 = vy0Var;
                            vy0Var32222.N = viewGroup32222;
                            vy0VarArr3[r3] = vy0Var32222;
                            vy0Var32222.R0 = r3;
                            if ((starsTransaction3.flags & 32) == 0) {
                            }
                            vy0VarArr4[0].G();
                            S = LaunchActivity.S();
                            if (!bm.R1()) {
                            }
                            vy0VarArr4[0].show();
                            return vy0VarArr4[0];
                        }
                    }
                    context3 = context;
                    i5 = i;
                    jtbVar3 = jtbVar4;
                    charSequence = " ";
                    z7 = z3;
                    vy0VarArr2 = vy0VarArr5;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    b = 9;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322222 = viewGroup;
                    viewGroup322222.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    if (!z8) {
                    }
                    o61 o61Var22222 = new o61(context3, yxbVar3);
                    o61Var22222.f();
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    viewGroup322222.addView(o61Var22222, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    vy0 vy0Var322222 = vy0Var;
                    vy0Var322222.N = viewGroup322222;
                    vy0VarArr3[r3] = vy0Var322222;
                    vy0Var322222.R0 = r3;
                    if ((starsTransaction3.flags & 32) == 0) {
                    }
                    vy0VarArr4[0].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                    }
                    vy0VarArr4[0].show();
                    return vy0VarArr4[0];
                }
                if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                    starsTransaction3 = starsTransaction2;
                    viewGroup2 = linearLayout;
                } else {
                    k61 k61Var = (k61) ((gtb) jtbVar8.e(hi6.L0(2131744780), hi6.L0(2131744787)).getChildAt(1)).getChildAt(0);
                    TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                    tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                    viewGroup2 = linearLayout;
                    Context context5 = context2;
                    starsTransaction3 = starsTransaction;
                    d7b.t(i).J(tL_inputSavedStarGiftUser, new kr2((Object) k61Var, i, (Object) context5, (Object) yxbVar2, (byte) 7));
                }
                TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction3.peer;
                if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                    long n5 = si3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                    context3 = context;
                    jtbVar8.o(hi6.L0(2131744770), i, n5, new l7b(vy0VarArr2, n5, (byte) 5));
                    yxbVar3 = yxbVar;
                    jtbVar7 = jtbVar8;
                    i5 = i;
                } else {
                    context3 = context;
                    i5 = i;
                    yxbVar3 = yxbVar;
                    jtbVar7 = jtbVar8;
                }
                charSequence = " ";
                viewGroup = viewGroup2;
                jtbVar2 = jtbVar7;
                z7 = z3;
                jtbVar3 = jtbVar2;
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) || (starsTransaction3.flags & 256) == 0) {
                    z8 = z7;
                } else {
                    long n6 = si3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    z8 = z7;
                    TLRPC.Chat M0 = lj7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        fd6 fd6Var2 = new fd6(context3, yxbVar3);
                        fd6Var2.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                        fd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = cyb.Rc;
                        ezb.X(fd6Var2, i13, yxbVar3);
                        ezb.G(fd6Var2, i13, yxbVar3);
                        fd6Var2.setTextSize(1, 14.0f);
                        fd6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i15);
                                int i16 = i15 + 1;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                int i17 = size;
                                au5 au5Var = new au5(24.0f, i5, fd6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i14;
                                    i7 = i16;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        st5Var2 = null;
                                        if (st5Var2 == null) {
                                            au5Var.a(6.0f);
                                            au5Var.b.d0(st5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(au5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i14 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i14 = i6;
                                        }
                                        if (i14 < 3) {
                                            break;
                                        }
                                        size = i17;
                                        i15 = i7;
                                        charSequence = charSequence2;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = st5.c(wf4.w(bm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i14;
                                    i7 = i16;
                                    c2 = st5.i(wf4.w(bm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                st5Var2 = c2;
                                if (st5Var2 == null) {
                                }
                                if (i14 < 3) {
                                }
                            }
                        }
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = bf2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            d37.u(sb2, lj7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        k7b k7bVar3 = new k7b(vy0VarArr2, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new h8b(k7bVar3), length, spannableStringBuilder3.length(), 33);
                        fd6Var2.setSingleLine(true);
                        fd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        fd6Var2.setText(spannableStringBuilder3);
                        b = 9;
                        fd6Var2.setOnClickListener(new mra(k7bVar3, b));
                        jtbVar3.m(fd6Var2, hi6.L0(starsTransaction3.reaction ? 2131744502 : 2131744503));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L09 = hi6.L0(2131744508);
                            str = starsTransaction3.id;
                            if (str.length() <= 25) {
                                b = 10;
                            }
                            jtbVar3.l(L09, str, b, new ara((Object) vy0VarArr2, (Object) yxbVar3, (byte) 24));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            jtbVar3.e(hi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), hi6.L0(2131744514));
                        }
                        jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                D0(jtbVar3, i5, starGift2, yxbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                jtbVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222222 = viewGroup;
                        viewGroup3222222.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) == 0) {
                            vy0VarArr3 = vy0VarArr2;
                            jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), hi6.L0(2131744489));
                        } else {
                            vy0VarArr3 = vy0VarArr2;
                        }
                        if (!z8) {
                            fd6 fd6Var3 = new fd6(context3, yxbVar3);
                            ezb.X(fd6Var3, cyb.t6, yxbVar3);
                            ezb.G(fd6Var3, cyb.Rc, yxbVar3);
                            fd6Var3.setTextSize(1, 14.0f);
                            fd6Var3.setText(bm.S2(hi6.L0(2131744486), new jh1(context3, (byte) 16)));
                            fd6Var3.setGravity(17);
                            viewGroup3222222.addView(fd6Var3, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        o61 o61Var222222 = new o61(context3, yxbVar3);
                        o61Var222222.f();
                        if ((starsTransaction3.flags & 32) == 0) {
                            r3 = 0;
                            o61Var222222.h(hi6.L0(2131744482), false);
                        } else {
                            r3 = 0;
                            o61Var222222.h(hi6.L0(2131747473), false);
                        }
                        viewGroup3222222.addView(o61Var222222, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        vy0 vy0Var3222222 = vy0Var;
                        vy0Var3222222.N = viewGroup3222222;
                        vy0VarArr3[r3] = vy0Var3222222;
                        vy0Var3222222.R0 = r3;
                        if ((starsTransaction3.flags & 32) == 0) {
                            o61Var222222.setOnClickListener(new ky8(context3, starsTransaction3, (byte) 23));
                            vy0VarArr4 = vy0VarArr3;
                        } else {
                            vy0VarArr4 = vy0VarArr3;
                            o61Var222222.setOnClickListener(new g5(vy0VarArr4, (byte) 4));
                        }
                        vy0VarArr4[0].G();
                        S = LaunchActivity.S();
                        if (!bm.R1() && !bm.v1(S)) {
                            vy0VarArr4[0].U(S);
                        }
                        vy0VarArr4[0].show();
                        return vy0VarArr4[0];
                    }
                }
                b = 9;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L092 = hi6.L0(2131744508);
                    str = starsTransaction3.id;
                    if (str.length() <= 25) {
                    }
                    jtbVar3.l(L092, str, b, new ara((Object) vy0VarArr2, (Object) yxbVar3, (byte) 24));
                }
                if (starsTransaction3.floodskip) {
                    jtbVar3.e(hi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), hi6.L0(2131744514));
                }
                jtbVar3.e(hi6.Z(2131742240, hi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), hi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), hi6.L0(2131744520));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222222 = viewGroup;
                viewGroup32222222.addView(jtbVar3, h3f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) == 0) {
                }
                if (!z8) {
                }
                o61 o61Var2222222 = new o61(context3, yxbVar3);
                o61Var2222222.f();
                if ((starsTransaction3.flags & 32) == 0) {
                }
                viewGroup32222222.addView(o61Var2222222, h3f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var32222222 = vy0Var;
                vy0Var32222222.N = viewGroup32222222;
                vy0VarArr3[r3] = vy0Var32222222;
                vy0Var32222222.R0 = r3;
                if ((starsTransaction3.flags & 32) == 0) {
                }
                vy0VarArr4[0].G();
                S = LaunchActivity.S();
                if (!bm.R1()) {
                    vy0VarArr4[0].U(S);
                }
                vy0VarArr4[0].show();
                return vy0VarArr4[0];
            }
        }
        vy0Var = vy0Var2;
        vy0VarArr = vy0VarArr8;
        z2 = z10;
        final mf0 mf0Var2 = new mf0(context);
        if (starsTransaction.premium_gift) {
            h1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i11.addView(mf0Var2, h3f.t(rv7.p2, rv7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            lp2 a2 = lia.a(100, "search");
            int M3 = bm.M(40.0f);
            int M4 = bm.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            mf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i11;
                    z3 = z9;
                    z4 = z12;
                    z5 = z;
                    j2 = j;
                    yxbVar2 = yxbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        i1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        e1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(mf0Var2, h3f.t(rv7.p2, rv7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i11;
                    z5 = z;
                    j2 = j;
                    yxbVar2 = yxbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            z4 = z12;
                            mf0Var2.q(st5.p(k8d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                ad0 ad0Var = new ad0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = lj7.s1(i2).X1(Long.valueOf(j3));
                                    ad0Var.n(X12);
                                    mf0Var2.g(X12, ad0Var);
                                } else {
                                    TLRPC.Chat M02 = lj7.s1(i2).M0(Long.valueOf(-j3));
                                    ad0Var.l(M02);
                                    mf0Var2.g(M02, ad0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = si3.n(peer);
                            ad0 ad0Var2 = new ad0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(mf0Var2, h3f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        lp2 a3 = lia.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = bm.M(40.0f);
                        int M6 = bm.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        mf0Var2.setImageDrawable(a3);
                    }
                } else {
                    mf0Var2.setRoundRadius(bm.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = st5.i(wf4.w(bm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = st5.c(wf4.w(bm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        st5Var = null;
                        mf0Var2.k(st5Var, "100_100", null, null, null, 0);
                        i11.addView(mf0Var2, h3f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: m7b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction4 = starsTransaction;
                                long n7 = z14 ? j : si3.n(starsTransaction4.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i18 = 0; i18 < starsTransaction4.extended_media.size(); i18++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction4.extended_media.get(i18);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction4.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j10 = -n7;
                                    tL_peerChannel.channel_id = j10;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j10;
                                    tL_message.date = starsTransaction4.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new ab7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), yxbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new f8b(mf0Var2, i11, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        yxbVar2 = yxbVar;
                        i2 = i;
                        linearLayout = i11;
                        j2 = j;
                        mf0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    st5Var = c;
                    mf0Var2.k(st5Var, "100_100", null, null, null, 0);
                    i11.addView(mf0Var2, h3f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: m7b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction4 = starsTransaction;
                            long n7 = z14 ? j : si3.n(starsTransaction4.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i18 = 0; i18 < starsTransaction4.extended_media.size(); i18++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction4.extended_media.get(i18);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction4.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j10 = -n7;
                                tL_peerChannel.channel_id = j10;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j10;
                                tL_message.date = starsTransaction4.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new ab7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), yxbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new f8b(mf0Var2, i11, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    yxbVar2 = yxbVar;
                    i2 = i;
                    linearLayout = i11;
                    j2 = j;
                    mf0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = cyb.d5;
                zu2.s(textView, i3, yxbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(M0(i2, z5, starsTransaction2));
                TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(bm.o());
                m.setGravity(17);
                ezb.X(m, !positive ? cyb.dk : cyb.fk, yxbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(c1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", H0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    E0(spannableStringBuilder4, m, hi6.L0(2131744590));
                } else if (starsTransaction2.failed) {
                    ezb.X(m, cyb.fk, yxbVar2);
                    E0(spannableStringBuilder4, m, hi6.L0(2131744670));
                } else if (starsTransaction2.pending) {
                    ezb.X(m, cyb.hk, yxbVar2);
                    E0(spannableStringBuilder4, m, hi6.L0(2131744613));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, h3f.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : lj7.s1(i2).X1(Long.valueOf(si3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : lj7.s1(i2).X1(Long.valueOf(si3.n(starsTransaction2.received_by)));
                        boolean D = rlc.D(X13);
                        if (D) {
                            ezb.X(m, cyb.A6, yxbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(c1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(H0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        fd6 fd6Var4 = new fd6(context2);
                        ezb.X(fd6Var4, i3, yxbVar2);
                        fd6Var4.setTextSize(i4, 16.0f);
                        fd6Var4.setGravity(17);
                        ezb.G(fd6Var4, cyb.Rc, yxbVar2);
                        fd6Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = rlc.l(X14);
                            L0 = hi6.Z(2131754624, objArr);
                        } else {
                            L0 = hi6.L0(2131754623);
                        }
                        vy0VarArr2 = vy0VarArr;
                        fd6Var4.setText(TextUtils.concat(bm.V2(L0), " ", bm.G2(bm.S2(hi6.L0(2131749346).replace(' ', (char) 160), new p7b(context2, vy0VarArr2)), true)));
                        linearLayout.addView(fd6Var4, h3f.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        vy0VarArr2 = vy0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            ezb.X(textView2, i3, yxbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, h3f.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    jtb jtbVar82 = new jtb(context2, yxbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    fd6 fd6Var5 = new fd6(context2);
                    ezb.X(fd6Var5, i3, yxbVar2);
                    fd6Var5.setTextSize(1, 14.0f);
                    fd6Var5.setGravity(17);
                    ezb.G(fd6Var5, cyb.Rc, yxbVar2);
                    fd6Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) bm.V2(hi6.Z(2131744500, fc.K0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == dlc.h(i2).e() || bf2.w(2, lj7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) bm.G2(bm.S2(hi6.L0(2131744499).replace(' ', (char) 160), new kn0(j2, i2, (byte) 3)), true));
                    }
                    fd6Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(fd6Var5, h3f.t(-1, -2, 17, 36, 0, 36, 4));
                    vy0VarArr2 = vy0VarArr;
                    jtb jtbVar822 = new jtb(context2, yxbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                mf0Var2.setImageDrawable(new f4b(mf0Var2, starsTransaction.stargift, 94, 0.44f));
                i11.addView(mf0Var2, h3f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                g1(mf0Var2.getImageReceiver(), starsTransaction.stargift, rv7.p2);
                i11.addView(mf0Var2, h3f.t(rv7.p2, rv7.p2, 17, 0, -8, 0, 10));
            }
        }
        yxbVar2 = yxbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i11;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = cyb.d5;
        zu2.s(textView3, i3, yxbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(M0(i2, z5, starsTransaction2));
        TextView m2 = ct8.m(linearLayout, textView3, h3f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(bm.o());
        m2.setGravity(17);
        ezb.X(m2, !positive ? cyb.dk : cyb.fk, yxbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(c1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", H0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, h3f.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        vy0VarArr2 = vy0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            ezb.X(textView22, i3, yxbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, h3f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        jtb jtbVar8222 = new jtb(context2, yxbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, yxb yxbVar) {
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
        m1(activity, false, 0L, i, starsTransaction, yxbVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, yxb yxbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = lj7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, yxbVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        znc c;
        if (z && (charSequence instanceof Spanned)) {
            for (ip2 ip2Var : (ip2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ip2.class)) {
                Drawable drawable = ip2Var.c;
                if (drawable != null && !(drawable instanceof znc) && (c = znc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(ip2Var.c.getBounds());
                    ip2Var.c = c;
                    ip2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        dg9 dg9Var = this.c;
        if (dg9Var == null || this.V == null || dg9Var.getLayoutParams() == null) {
            return;
        }
        int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
        int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
        bm.y3(this.c, 0, z, 0, z2);
        dg9 dg9Var2 = this.c;
        int i = -z;
        dg9Var2.setPadding(dg9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
        this.V.A(i, -z2);
    }

    public final void G0(ArrayList arrayList, rjc rjcVar) {
        dg9 dg9Var;
        p1("FILL_BEFORE");
        hua huaVar = this.V;
        boolean z = huaVar != null && huaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        d7b v = d7b.v(this.currentAccount, false);
        wb wbVar = (wb) super.p0(getParentActivity());
        gic gicVar = new gic(-2);
        gicVar.c = wbVar;
        arrayList.add(gicVar);
        arrayList.add(gic.k(this.j0));
        o61 o61Var = this.s0;
        if (o61Var != null) {
            o61Var.setVisibility(getMessagesController().n4.F2.f ? 0 : 8);
        }
        arrayList.add(gic.E(null));
        if (getMessagesController().n4.L2.f) {
            arrayList.add(bc.i(-4, getThemedColor(cyb.dk), fb2.c0(hi6.M0(2131743324, null)), hi6.M0(2131743325, null)));
            arrayList.add(gic.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(gic.v(hi6.M0(2131744763, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = a9b.b;
                gic M = gic.M(a9b.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(gic.q(arrayList.size(), 33));
            } else if (!v.y) {
                gic c = gic.c(-3, R.drawable.arrow_more, hi6.M0(2131744762, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(gic.E(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(gic.n(this.W, -2));
            if (z && (dg9Var = this.c) != null) {
                dg9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(gic.m(this.h0));
        }
        p1("FILL_AFTER");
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
    public final void N0(int i) {
        gic G;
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
        final i8b i8bVar;
        final vy0[] vy0VarArr;
        final int i5;
        ?? r5;
        e S;
        zb zbVar = this.v0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            d7b.v(this.currentAccount, false).r();
            t25.a1(true, zk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            d7b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (lj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new zh1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(u8b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                d7b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new bh7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.J(a9b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            yxb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            vy0 i8 = ct8.i(parentActivity, false, 1, resourceProvider);
            vy0[] vy0VarArr2 = new vy0[1];
            LinearLayout k = zu2.k(parentActivity, 1);
            k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
            k.setClipChildren(false);
            k.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            k.addView(frameLayout, h3f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            i8b i8bVar2 = new i8b(zArr3, vy0VarArr2);
            rv7.f(i7).a(i8bVar2, rv7.D3);
            long n = si3.n(starsSubscription.peer);
            mf0 mf0Var = new mf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = lj7.s1(i7).X1(Long.valueOf(n));
                String r = rlc.r(X1);
                boolean v = rlc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = lj7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                mf0Var.setRoundRadius(bm.M(21.0f));
                zArr2 = zArr;
                mf0Var.q(st5.p(k8d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                mf0Var.setRoundRadius(bm.M(50.0f));
                ad0 ad0Var = new ad0((yxb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = lj7.s1(i7).M0(Long.valueOf(-n));
                    ad0Var.p(M02);
                    mf0Var.g(M02, ad0Var);
                    frameLayout.addView(mf0Var, h3f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    ezb.x(frameLayout, drawable, cyb.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, h3f.e(28, 28, 17));
                        imageView.setTranslationX(bm.M(34.0f));
                        imageView.setTranslationY(bm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, h3f.e(28, 28, 17));
                        imageView2.setTranslationX(bm.M(34.0f));
                        imageView2.setTranslationY(bm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    zu2.s(textView, cyb.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(hi6.M0(2131744531, null));
                    }
                    k.addView(textView, h3f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    ezb.X(textView2, cyb.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(c1(false, hi6.a0(null, null, 2131744543, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(c1(false, hi6.a0(null, null, 2131744543, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    k.addView(textView2, h3f.t(-1, -2, 17, 20, 0, 20, 4));
                    jtb jtbVar = new jtb(parentActivity, resourceProvider);
                    fd6 fd6Var = new fd6(parentActivity, resourceProvider);
                    fd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                    fd6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = cyb.Rc;
                    ezb.X(fd6Var, i10, resourceProvider);
                    ezb.G(fd6Var, i10, resourceProvider);
                    fd6Var.setTextSize(1, 14.0f);
                    fd6Var.setSingleLine(true);
                    fd6Var.setDisablePaddingsOffsetY(true);
                    pd0 pd0Var = new pd0(24.0f, i7, fd6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = lj7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || rlc.z(X12);
                        str4 = rlc.r(X12);
                        pd0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = lj7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        pd0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new j8b(vy0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    fd6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        jtbVar.m(fd6Var, hi6.M0(i2 < 0 ? 2131744555 : z ? 2131744565 : 2131744570, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        jtbVar.g(hi6.M0(z ? 2131744563 : 2131744568, null), starsSubscription.title, null, null);
                    }
                    jtbVar.g(hi6.M0(2131744536, str3), hi6.a0(null, null, 2131742240, hi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), hi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744529;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744530 : 2131744528;
                    }
                    jtbVar.g(hi6.M0(i4, null), hi6.a0(null, null, 2131742240, hi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), hi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    k.addView(jtbVar, h3f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    fd6 fd6Var2 = new fd6(activity2, resourceProvider);
                    int i11 = cyb.t6;
                    ezb.X(fd6Var2, i11, resourceProvider);
                    ezb.G(fd6Var2, i10, resourceProvider);
                    fd6Var2.setTextSize(1, 14.0f);
                    fd6Var2.setText(bm.Q2(hi6.M0(2131744486, null), -1, 0, new p9(activity2, (byte) 5), null));
                    fd6Var2.setGravity(17);
                    k.addView(fd6Var2, h3f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        i8bVar = i8bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        fd6 fd6Var3 = new fd6(activity2, resourceProvider);
                        ezb.X(fd6Var3, i11, resourceProvider);
                        ezb.G(fd6Var3, i10, resourceProvider);
                        fd6Var3.setTextSize(1, 14.0f);
                        fd6Var3.setText(hi6.a0(null, null, 2131744545, hi6.u(starsSubscription.until_date, false)));
                        fd6Var3.setSingleLine(false);
                        fd6Var3.setMaxLines(4);
                        fd6Var3.setGravity(17);
                        k.addView(fd6Var3, h3f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            o61 o61Var = new o61(resourceProvider, activity2, true);
                            o61Var.setRoundRadius(24);
                            r5 = 0;
                            o61Var.i(hi6.M0(2131744571, null), false, true);
                            k.addView(o61Var, h3f.o(-1, 48));
                            o61Var.setOnClickListener(new g93(o61Var, starsSubscription, i5, vy0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = k;
                            vy0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x7b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    rv7.f(i5).n(i8bVar, rv7.D3);
                                }
                            });
                            vy0VarArr[r5].G();
                            S = LaunchActivity.S();
                            if (!bm.R1() && !bm.v1(S)) {
                                vy0VarArr[r5].U(S);
                            }
                            vy0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        fd6 fd6Var4 = new fd6(activity2, resourceProvider);
                        ezb.X(fd6Var4, i11, resourceProvider);
                        ezb.G(fd6Var4, i10, resourceProvider);
                        fd6Var4.setTextSize(1, 14.0f);
                        fd6Var4.setText(hi6.a0(null, null, z2 ? 2131744566 : 2131744541, hi6.u(starsSubscription.until_date, false)));
                        fd6Var4.setSingleLine(false);
                        fd6Var4.setMaxLines(4);
                        fd6Var4.setGravity(17);
                        k.addView(fd6Var4, h3f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        o61 o61Var2 = new o61(resourceProvider, activity2, true);
                        o61Var2.i(hi6.M0(z2 ? 2131744567 : 2131744542, null), false, true);
                        k.addView(o61Var2, h3f.o(-1, 48));
                        i8bVar = i8bVar2;
                        vy0VarArr = vy0VarArr2;
                        v7b v7bVar = new v7b(o61Var2, i7, starsSubscription, vy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        o61Var2.setOnClickListener(v7bVar);
                    } else {
                        i8bVar = i8bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            fd6 fd6Var5 = new fd6(activity2, resourceProvider);
                            ezb.X(fd6Var5, cyb.fk, resourceProvider);
                            ezb.G(fd6Var5, i10, resourceProvider);
                            fd6Var5.setTextSize(1, 14.0f);
                            fd6Var5.setText(hi6.M0(z ? 2131744564 : 2131744569, null));
                            fd6Var5.setSingleLine(false);
                            fd6Var5.setMaxLines(4);
                            fd6Var5.setGravity(17);
                            k.addView(fd6Var5, h3f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            fd6 fd6Var6 = new fd6(activity2, resourceProvider);
                            ezb.X(fd6Var6, cyb.fk, resourceProvider);
                            ezb.G(fd6Var6, i10, resourceProvider);
                            fd6Var6.setTextSize(1, 14.0f);
                            fd6Var6.setText(hi6.M0(2131744558, null));
                            fd6Var6.setSingleLine(false);
                            fd6Var6.setMaxLines(4);
                            fd6Var6.setGravity(17);
                            k.addView(fd6Var6, h3f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                o61 o61Var3 = new o61(resourceProvider, activity2, true);
                                o61Var3.i(hi6.M0(2131744540, null), false, true);
                                k.addView(o61Var3, h3f.o(-1, 48));
                                o61Var3.setOnClickListener(new ve(o61Var3, starsSubscription, i5, vy0VarArr, chat4, str2));
                            }
                        } else {
                            fd6 fd6Var7 = new fd6(activity2, resourceProvider);
                            ezb.X(fd6Var7, i11, resourceProvider);
                            ezb.G(fd6Var7, i10, resourceProvider);
                            fd6Var7.setTextSize(1, 14.0f);
                            fd6Var7.setText(hi6.a0(null, null, 2131744561, hi6.u(starsSubscription.until_date, false)));
                            fd6Var7.setSingleLine(false);
                            fd6Var7.setMaxLines(4);
                            fd6Var7.setGravity(17);
                            k.addView(fd6Var7, h3f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final o61 o61Var4 = new o61(resourceProvider, activity2, false);
                            o61Var4.i(hi6.M0(2131744562, null), false, true);
                            o61Var4.setTextColorKey(cyb.fk);
                            k.addView(o61Var4, h3f.o(-1, 48));
                            o61Var4.setOnClickListener(new View.OnClickListener() { // from class: w7b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final o61 o61Var5 = o61Var4;
                                    if (o61Var5.R) {
                                        return;
                                    }
                                    o61Var5.setLoading(true);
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
                                    final vy0[] vy0VarArr3 = vy0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: b8b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            bm.f3(new rx9(i12, o61Var5, tLObject, starsSubscription2, z4, z5, vy0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = k;
                    vy0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x7b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            rv7.f(i5).n(i8bVar, rv7.D3);
                        }
                    });
                    vy0VarArr[r5].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                        vy0VarArr[r5].U(S);
                    }
                    vy0VarArr[r5].show();
                }
                TLRPC.User X13 = lj7.s1(i7).X1(Long.valueOf(n));
                ad0Var.q(X13);
                mf0Var.g(X13, ad0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(mf0Var, h3f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            ezb.x(frameLayout, drawable3, cyb.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            zu2.s(textView3, cyb.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            k.addView(textView3, h3f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            ezb.X(textView22, cyb.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            k.addView(textView22, h3f.t(-1, -2, 17, 20, 0, 20, 4));
            jtb jtbVar2 = new jtb(parentActivity, resourceProvider);
            fd6 fd6Var8 = new fd6(parentActivity, resourceProvider);
            fd6Var8.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
            fd6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = cyb.Rc;
            ezb.X(fd6Var8, i102, resourceProvider);
            ezb.G(fd6Var8, i102, resourceProvider);
            fd6Var8.setTextSize(1, 14.0f);
            fd6Var8.setSingleLine(true);
            fd6Var8.setDisablePaddingsOffsetY(true);
            pd0 pd0Var2 = new pd0(24.0f, i7, fd6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(pd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new j8b(vy0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            fd6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            jtbVar2.g(hi6.M0(2131744536, str3), hi6.a0(null, null, 2131742240, hi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), hi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744529;
            jtbVar2.g(hi6.M0(i4, null), hi6.a0(null, null, 2131742240, hi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), hi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            k.addView(jtbVar2, h3f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            fd6 fd6Var22 = new fd6(activity22, resourceProvider);
            int i112 = cyb.t6;
            ezb.X(fd6Var22, i112, resourceProvider);
            ezb.G(fd6Var22, i102, resourceProvider);
            fd6Var22.setTextSize(1, 14.0f);
            fd6Var22.setText(bm.Q2(hi6.M0(2131744486, null), -1, 0, new p9(activity22, (byte) 5), null));
            fd6Var22.setGravity(17);
            k.addView(fd6Var22, h3f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = k;
            vy0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x7b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    rv7.f(i5).n(i8bVar, rv7.D3);
                }
            });
            vy0VarArr[r5].G();
            S = LaunchActivity.S();
            if (!bm.R1()) {
            }
            vy0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        if (lj7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new z8b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void P0(Context context) {
        new z8b(context, this.resourceProvider).show();
    }

    public final void Q0() {
        d7b.v(this.currentAccount, false).r();
        t25.a1(true, zk0.a(this.currentAccount).b());
    }

    public final void R0(gic gicVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(R.raw.stars_topup, hi6.M0(2131744719, null), bm.V2(hi6.G((int) gicVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                d7b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(R.raw.error, 36, hi6.a0(null, null, 2131743436, str)).j();
            }
        }
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        hua huaVar = new hua(context);
        this.V = huaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        huaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            fr5 fr5Var = this.parentLayout;
            this.c0 = (fr5Var == null || !((ActionBarLayout) fr5Var).T0) ? bm.m : 0;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new kx8((Object) this, (byte) 19));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        hua huaVar2 = this.V;
        huaVar2.getClass();
        byte b2 = 9;
        this.W = new pz8(b2, context, huaVar2);
        this.U = new i9b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new pz8((byte) 10, context, this);
        super.createView(context);
        g75 g75Var = this.s;
        getBaseSimpleGlass().j(g75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new d8b(g75Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        hua huaVar3 = this.V;
        huaVar3.addView(this.X, huaVar3.indexOfChild(view), h3f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        h7b h7bVar = new h7b(this, b);
        f73 f73Var = f73.h;
        on0 on0Var = new on0(0, h7bVar, f73Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new h7b(this, c3 == true ? 1 : 0), f73Var, 380L, false);
        this.a0 = new on0(2, new h7b(this, (byte) 2), f73Var, 380L, false);
        on0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.k(new n8b(this, b));
        s1();
        rm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(q4e.l(this.resourceProvider));
        c4.r(bm.M(9.66f));
        c4.s(bm.M(18.0f));
        view.setBackground(c4);
        fr5 fr5Var2 = this.parentLayout;
        if (fr5Var2 != null && ((ActionBarLayout) fr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        gx4 gx4Var = new gx4(context, 1, 2);
        this.T = gx4Var;
        ww4 ww4Var = gx4Var.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, h3f.d(rv7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        k0(hi6.M0(2131743771, null), bm.G2(bm.Q2(hi6.M0(2131743768, null), -1, 0, new jh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnItemClickListener(new gc9(this, (byte) 12));
        qn4 qn4Var = new qn4(getParentActivity());
        this.i0 = qn4Var;
        this.s.addView(qn4Var, h3f.c(-1.0f, -1));
        d7b v = d7b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        ezb.U(this.l0, cyb.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        au5 au5Var = new au5(42.0f, this.currentAccount, this.l0);
        db9 db9Var = new db9(R.raw.star_reaction, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = au5Var.b;
        imageReceiver.g0(db9Var);
        imageReceiver.M(2);
        au5Var.f = false;
        au5Var.h = -bm.M(3.0f);
        this.k0.setSpan(au5Var, 0, 1, 33);
        this.j0.addView(this.l0, h3f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(hi6.M0(2131742247, null));
        ezb.X(this.m0, cyb.t6, this.resourceProvider);
        this.j0.addView(this.m0, h3f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        s86 s86Var = new s86((byte) 27, getParentActivity(), this);
        this.o0 = s86Var;
        frameLayout2.addView(s86Var);
        o61 o61Var = new o61(this.resourceProvider, getParentActivity(), true);
        this.p0 = o61Var;
        o61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: o7b
            public final /* synthetic */ j9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                j9b j9bVar = this.b;
                switch (b3) {
                    case 0:
                        j9bVar.O0(context2);
                        break;
                    default:
                        j9bVar.P0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, h3f.e(-1, 48, rv7.D1));
        qyb qybVar = new qyb((byte) 18, getParentActivity(), this);
        this.q0 = qybVar;
        frameLayout2.addView(qybVar);
        o61 o61Var2 = new o61(this.resourceProvider, getParentActivity(), true);
        this.r0 = o61Var2;
        o61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new ip2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) hi6.M0(2131744525, null));
        this.r0.i(spannableStringBuilder, false, true);
        o61 o61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        o61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: o7b
            public final /* synthetic */ j9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                j9b j9bVar = this.b;
                switch (b3) {
                    case 0:
                        j9bVar.O0(context2);
                        break;
                    default:
                        j9bVar.P0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, h3f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o61 o61Var4 = new o61(this.resourceProvider, getParentActivity(), true);
        this.n0 = o61Var4;
        o61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new ip2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) hi6.M0(2131744582, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: t7b
            public final /* synthetic */ j9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                j9b j9bVar = this.b;
                switch (b3) {
                    case 0:
                        j9bVar.presentFragment(new ju0(0, j9bVar.getUserConfig().e()));
                        break;
                    default:
                        j9bVar.Q0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, h3f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, h3f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o61 o61Var5 = new o61(this.resourceProvider, getParentActivity(), false);
        this.s0 = o61Var5;
        o61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new ip2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) hi6.M0(2131743769, null));
        this.s0.i(spannableStringBuilder3, false, true);
        o61 o61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        o61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: t7b
            public final /* synthetic */ j9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                j9b j9bVar = this.b;
                switch (b3) {
                    case 0:
                        j9bVar.presentFragment(new ju0(0, j9bVar.getUserConfig().e()));
                        break;
                    default:
                        j9bVar.Q0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, h3f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        tu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        r1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.y3;
        int i4 = rv7.D3;
        int i5 = rv7.C3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            i0();
            return;
        }
        if (i == i5) {
            d7b v = d7b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                i0();
                return;
            }
            return;
        }
        if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == rv7.B3) {
            q1();
        } else if (i == rv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override // h75
    public final void i0() {
        hua huaVar;
        p1("RESTORE_BEFORE");
        super.i0();
        if (this.f0 && (huaVar = this.V) != null && this.b0 != -1) {
            huaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        hua huaVar = this.V;
        return huaVar == null || motionEvent == null || huaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // h75
    public final void j0() {
        this.s.addView(this.V, h3f.c(-1.0f, -1));
        this.V.v(this.c, new h7b(this, (byte) 3));
        hua huaVar = this.V;
        i9b i9bVar = this.U;
        huaVar.y(i9bVar, i9bVar.b, new jja((byte) 17));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(h3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override // h75
    public final ig9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new fr8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // h75
    public final nb6 m0(Context context) {
        hua huaVar = this.V;
        huaVar.getClass();
        return new wh2((Object) huaVar, (byte) 5);
    }

    @Override // h75
    public final z4b n0() {
        return new o8b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.y3);
        rv7.f(this.currentAccount).b(this, rv7.B3);
        rv7.f(this.currentAccount).b(this, rv7.C3);
        rv7.f(this.currentAccount).b(this, rv7.D3);
        rv7.f(this.currentAccount).b(this, rv7.F3);
        d7b.v(this.currentAccount, false).Q(true);
        d7b.v(this.currentAccount, false).P();
        d7b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        dg9 dg9Var = this.c;
        if (dg9Var != null) {
            dg9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, rv7.y3);
        rv7.f(this.currentAccount).n(this, rv7.B3);
        rv7.f(this.currentAccount).n(this, rv7.C3);
        rv7.f(this.currentAccount).n(this, rv7.D3);
        rv7.f(this.currentAccount).n(this, rv7.F3);
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        F0();
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gx4 gx4Var = this.T;
        if (gx4Var != null) {
            gx4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gx4 gx4Var = this.T;
        if (gx4Var != null) {
            gx4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // h75
    public final View p0(Context context) {
        throw null;
    }

    public final void p1(String str) {
        if (this.V != null) {
            StringBuilder p = ct8.p("Stars event=", str, " row=");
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
            pz8 pz8Var = this.W;
            p.append((pz8Var == null || pz8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            pz8 pz8Var2 = this.W;
            p.append(pz8Var2 == null ? 0 : pz8Var2.getTop());
            p.append(" boundaryHeight=");
            pz8 pz8Var3 = this.W;
            p.append(pz8Var3 != null ? pz8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            hua huaVar = this.V;
            if (huaVar.a) {
                huaVar.b = Math.max(huaVar.b, 30);
                huaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void q1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        d7b v = d7b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(hi6.M0(v.m().amount > 0 ? 2131744710 : 2131744711, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override // h75
    public final float r0() {
        dg9 dg9Var = this.c;
        if (dg9Var == null) {
            return 0.0f;
        }
        return dg9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        this.u0 = z;
        s86 s86Var = this.o0;
        if (z2) {
            s86Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: a8b
                public final /* synthetic */ j9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    j9b j9bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                j9bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                j9bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: a8b
                public final /* synthetic */ j9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    j9b j9bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                j9bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                j9bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        s86Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // h75
    public final View s0() {
        return this.V;
    }

    public final void s1() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        t1();
    }

    @Override // h75
    public final void t0(boolean z) {
        on0 on0Var = this.a0;
        if (on0Var == null || on0Var.f == z) {
            return;
        }
        on0Var.a(z, true);
    }

    public final void t1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        on0 on0Var = this.Y;
        float f = on0Var == null ? 0.0f : on0Var.e;
        on0 on0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (on0Var2 != null ? on0Var2.e : 0.0f)) * bm.M(44.0f)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // h75
    public final void v0() {
        p1("SAVE_BEFORE");
        super.v0();
        hua huaVar = this.V;
        this.f0 = huaVar != null && huaVar.f0;
        dg9 dg9Var = this.c;
        if (dg9Var != null && this.Q >= 0) {
            this.R -= dg9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
