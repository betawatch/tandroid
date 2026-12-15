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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g9b extends f75 implements kv7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ex4 T;
    public f9b U;
    public eua V;
    public lz8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public lz8 h0;
    public on4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public o61 n0;
    public q86 o0;
    public o61 p0;
    public jyb q0;
    public o61 r0;
    public o61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final wea g0 = new wea(this, 27);

    public g9b() {
        this.N = true;
    }

    public static void D0(ctb ctbVar, int i, TL_stars.StarGift starGift, rxb rxbVar) {
        TextView textView = (TextView) ((zsb) ctbVar.g(fi6.M0(2131750251, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        oh6 oh6Var = new oh6(textView, bm.M(90.0f), 0, rxbVar);
        oh6Var.a(vxb.p1(0.21f, textView.getPaint().getColor()), vxb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(oh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? fi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : fi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? fi6.H(',', "Gift2Availability2ValueNone", i3) : fi6.K("Gift2Availability4Value", i2, ',', fi6.E(i3, ',')));
                return;
            }
        }
        final a7b v = a7b.v(i, false);
        final long j = starGift.id;
        final kq9 kq9Var = new kq9(textView, (byte) 13);
        final boolean[] zArr = {false};
        final kv7[] kv7VarArr = new kv7[1];
        kv7VarArr[0] = new kv7() { // from class: m6b
            @Override // kv7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                a7b a7bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ov7.I3) || (G = (a7bVar = a7b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ov7.f(a7bVar.a).n(kv7VarArr[0], i6);
                kq9Var.a(G);
            }
        };
        int i4 = v.a;
        ov7 f = ov7.f(i4);
        kv7 kv7Var = kv7VarArr[0];
        int i5 = ov7.I3;
        f.a(kv7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ov7.f(i4).n(kv7VarArr[0], i5);
            kq9Var.a(G);
        }
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new i8b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(fi6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fi6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fi6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fi6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + bm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fi6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) fi6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(fi6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fi6.M0(2131744644, null));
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
        return (j < 0 ? "-" : "").concat(fi6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return fi6.M0(2131744492, null);
        }
        if (starsTransaction.posts_search) {
            return fi6.M0(2131744496, null);
        }
        if (starsTransaction.premium_gift) {
            return fi6.M0(2131744495, null);
        }
        if (starsTransaction.phonegroup_message) {
            return fi6.M0(starsTransaction.reaction ? 2131744504 : 2131744505, null);
        }
        if (starsTransaction.paid_message) {
            return fi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return fi6.M0(2131744519, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return fi6.M0(2131744764, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return fi6.a0(null, null, 2131744721, fc.K0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return fi6.M0(2131749867, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return fi6.M0(z3 ? 2131749866 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749863 : 2131749864 : 2131749865, null);
            }
            return fi6.M0(z3 ? 2131749869 : starsAmount.amount > 0 ? 2131749868 : starsTransaction.stargift_upgrade ? 2131749860 : 2131749861, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return fi6.M0(2131744723, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return fi6.M0(2131744653, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return fi6.M0(klc.D(ij7.s1(i).X1(Long.valueOf(ri3.n(starsTransaction.sent_by)))) ? 2131744661 : 2131744662, null);
            }
            return fi6.M0(2131744662, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = ri3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = wkc.t0;
            if (n >= 0) {
                return klc.r(ij7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = ij7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? fi6.M0(2131744521, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? fi6.M0(2131744522, null) : fi6.M0(2131744483, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744511;
                return fi6.M0(i2, null);
            }
        }
        i2 = 2131744481;
        return fi6.M0(i2, null);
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

    public static w7b d1(mf0 mf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final zm3 zm3Var = new zm3(z, i, str, imageReceiver, new boolean[1]);
        zm3Var.run();
        final byte b2 = 0;
        return new w7b(ov7.f(i).h(mf0Var, z ? ov7.a3 : ov7.Z2, new qmc() { // from class: v7b
            @Override // qmc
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
        }), ov7.f(i).h(mf0Var, ov7.A0, new qmc() { // from class: v7b
            @Override // qmc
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
        TLRPC.PhotoSize x = uf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(qt5.b(document), go4.m(i, i, "_"), qt5.c(x, document), go4.m(i, i, "_"), is3.d(document.thumbs, vxb.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void g1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        f1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static w7b h1(mf0 mf0Var, ImageReceiver imageReceiver, int i) {
        return d1(mf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void i1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        d1(mf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, rxb rxbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 g = ms9.g(1, rxbVar, context, false);
        LinearLayout i3 = ms9.i(context, 1);
        i3.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, x2f.t(-1, ov7.f2, 7, 0, 0, 0, 10));
        l8b l8bVar = new l8b(context, 70, 0);
        frameLayout.addView(l8bVar, x2f.c(-1.0f, -1));
        ex4 ex4Var = new ex4(context, 1, 2);
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        ex4Var.setStarParticlesView(l8bVar);
        frameLayout.addView(ex4Var, x2f.d(ov7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ex4Var.setPaused(false);
        TextView textView = new TextView(context);
        zu2.s(textView, vxb.d5, rxbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(fi6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = zs8.m(i3, textView, x2f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(vxb.Y(bm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(bm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fi6.H(' ', "BoostingBoostsCount", i4)));
        ip2 ip2Var = new ip2(R.drawable.mini_boost_badge, 2);
        float M = bm.M(0.66f);
        ip2Var.r = 0.0f;
        ip2Var.s = M;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, x2f.t(-2, 20, 17, 20, 4, 20, 4));
        ctb ctbVar = new ctb(context, rxbVar);
        ctbVar.o(fi6.M0(2131753614, null), i, j, new i7b(vy0VarArr, j, (byte) 6));
        ctbVar.g(fi6.M0(2131753613, null), fi6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fi6.M0(2131753602, null);
            String M02 = fi6.M0(2131753601, null);
            i2 = 1;
            ew6 ew6Var = new ew6((Object) vy0VarArr, j, (Object) boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            ctbVar.j(M0, M02, ew6Var);
        } else {
            i2 = 1;
        }
        String M03 = fi6.M0(2131753649, null);
        String format = fi6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fi6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        ctbVar.g(M03, fi6.a0(null, null, 2131742240, objArr), null, null);
        String M04 = fi6.M0(2131753594, null);
        String format3 = fi6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fi6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        ctbVar.g(M04, fi6.a0(null, null, 2131742240, objArr2), null, null);
        i3.addView(ctbVar, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        dd6 dd6Var = new dd6(context, rxbVar);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setTextSize(i2, 14.0f);
        dd6Var.setText(bm.Q2(fi6.M0(2131744486, null), -1, 0, new jh1(context, b), null));
        dd6Var.setGravity(17);
        i3.addView(dd6Var, x2f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.i(fi6.M0(2131747473, null), false, true);
        o61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        i3.addView(o61Var, x2f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.N = i3;
        vy0VarArr[0] = g;
        g.R0 = false;
        g.G();
        e S = LaunchActivity.S();
        if (!bm.R1() && !bm.v1(S)) {
            vy0VarArr[0].U(S);
        }
        ex4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new wea(ex4Var, (byte) 28));
    }

    public static cda k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, jmc jmcVar, rxb rxbVar) {
        jk jkVar = jk.a;
        cda cdaVar = new cda(context, rxbVar, i, tL_starGiftUnique == null ? ik.h(ij7.s1(i).n4.o.f(), jkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(jk.b) : tL_starGiftUnique.getResellAmount(jkVar), new qo9(jmcVar, r8, (byte) 16));
        cda[] cdaVarArr = {cdaVar};
        cdaVar.show();
        return cdaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final jmc jmcVar, rxb rxbVar) {
        vy0[] vy0VarArr;
        vy0 g = ms9.g(1, rxbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        o61 o61Var = null;
        textView.setText(fi6.M0(2131747374, null));
        textView.setTextSize(1, 20.0f);
        int i = vxb.A6;
        xyb.X(textView, i, rxbVar);
        linearLayout.addView(textView, x2f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        t28 t28Var = new t28(context, rxbVar);
        t28Var.setForceForceUseCenter(true);
        t28Var.setText(fi6.M0(2131747375, null));
        t28Var.setLeftPadding(bm.M(36.0f));
        xyb.X(editTextBoldCursor, i, rxbVar);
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
        xyb.C(editTextBoldCursor, vxb.fg, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        editTextBoldCursor.setGravity(fi6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(t28Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, x2f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, x2f.p(-1, -2, 1.0f, ov7.D1));
        t28Var.e(editTextBoldCursor);
        t28Var.addView(linearLayout2, x2f.e(-1, -2, 48));
        linearLayout.addView(t28Var, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        xyb.X(textView2, vxb.u6, null);
        t28Var.addView(textView2, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        dd6 dd6Var = new dd6(context, null);
        dd6Var.setText(bm.G2(bm.Q2(fi6.M0(2131747377, null), -1, 0, new jh1(context, (byte) 18), null), true));
        dd6Var.setTextSize(1, 12.0f);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        linearLayout.addView(dd6Var, x2f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o61 i2 = c4c.i(24, rxbVar, context, true);
        i2.i(fi6.M0(j > 0 ? 2131747373 : 2131747379, null), false, true);
        linearLayout.addView(i2, x2f.o(-1, 48));
        if (j > 0 && z) {
            o61 i3 = c4c.i(24, rxbVar, context, false);
            i3.i(fi6.M0(2131747378, null), false, false);
            linearLayout.addView(i3, x2f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            o61Var = i3;
        }
        g.N = linearLayout;
        final vy0[] vy0VarArr2 = {g};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new j8b(editTextBoldCursor, t28Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: o7b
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
                jmcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new r7b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        p7b p7bVar = new p7b(zArr, jmcVar, editTextBoldCursor, i2, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(p7bVar);
        if (o61Var != null) {
            o61 o61Var2 = o61Var;
            p7b p7bVar2 = new p7b(zArr, jmcVar, o61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            o61Var2.setOnClickListener(p7bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].G();
        vy0VarArr[0].setOnDismissListener(new di4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        bm.g3(new r7b(vy0VarArr, editTextBoldCursor2), Q instanceof gw1 ? ((gw1) Q).ba() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0fd3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x1018  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x106a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x10c8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x10af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x1076  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0e81  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0e88 A[LOOP:0: B:66:0x0df5->B:75:0x0e88, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e98 A[EDGE_INSN: B:76:0x0e98->B:77:0x0e98 BREAK  A[LOOP:0: B:66:0x0df5->B:75:0x0e88], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0f1a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f2d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0f3b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0f9d  */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vy0 m1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final rxb rxbVar) {
        boolean z2;
        vy0 vy0Var;
        vy0[] vy0VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        rxb rxbVar2;
        TLRPC.Peer peer;
        long j3;
        qt5 qt5Var;
        qt5 c;
        int i3;
        final vy0[] vy0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        rxb rxbVar3;
        ViewGroup viewGroup;
        vy0[] vy0VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final vy0[] vy0VarArr4;
        ctb ctbVar;
        ctb ctbVar2;
        ctb ctbVar3;
        ctb ctbVar4;
        ctb ctbVar5;
        ctb ctbVar6;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        byte b;
        byte b2;
        TL_stars.StarGift starGift2;
        ?? r14;
        e S;
        String str2;
        CharSequence charSequence2;
        int i6;
        int i7;
        qt5 qt5Var2;
        qt5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        ctb ctbVar7;
        vy0[] vy0VarArr5;
        final int i8;
        final vy0[] vy0VarArr6;
        int i9;
        long j4;
        ctb ctbVar8;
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
        vy0 vy0Var2 = new vy0(rxbVar, context, false, false);
        vy0Var2.G();
        vy0[] vy0VarArr7 = new vy0[1];
        final LinearLayout i12 = ms9.i(context, 1);
        i12.setPadding(0, bm.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, bm.M(8.0f));
        i12.setClipChildren(false);
        i12.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                om omVar = new om(bm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                vy0VarArr = vy0VarArr7;
                vy0Var = vy0Var2;
                b8b b8bVar = new b8b(context, matrix, radialGradient, paint, omVar);
                omVar.l(b8bVar);
                omVar.i(stargiftattributepattern.document, false);
                b8bVar.setOrientation(1);
                mf0 mf0Var = new mf0(context);
                g1(mf0Var.getImageReceiver(), starsTransaction.stargift, ov7.p2);
                b8bVar.addView(mf0Var, x2f.t(ov7.p2, ov7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    h9f.a(mf0Var);
                    mf0Var.setOnClickListener(new ue((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b3 = abf.b(context, 20.0f, 0, true, null);
                b3.setTextColor(-1);
                b3.setText(tL_starGiftUnique.title);
                b8bVar.addView(b3, x2f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b4 = abf.b(context, 13.0f, 0, false, null);
                b4.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b4.setText(fi6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                b8bVar.addView(b4, x2f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b5 = abf.b(context, 18.0f, 0, true, null);
                b5.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b5.setText(X0(starsAmount3, TextUtils.concat(positive ? "+" : "", H0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b5.getText());
                if (starsTransaction.refund) {
                    E0(spannableStringBuilder, b5, fi6.L0(2131744590));
                } else if (starsTransaction.failed) {
                    E0(spannableStringBuilder, b5, fi6.L0(2131744670));
                } else if (starsTransaction.pending) {
                    E0(spannableStringBuilder, b5, fi6.L0(2131744613));
                }
                b5.setText(spannableStringBuilder);
                b8bVar.addView(b5, x2f.t(-2, -2, 17, 0, 11, 0, 17));
                i12.addView(b8bVar, x2f.o(-1, -2));
                rxbVar2 = rxbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i12;
                str = "";
                z3 = z9;
                vy0VarArr2 = vy0VarArr;
                ctb ctbVar9 = new ctb(context2, rxbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            k61 k61Var = (k61) ((zsb) ctbVar9.e(fi6.L0(2131744780), fi6.L0(2131744787)).getChildAt(1)).getChildAt(0);
                            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                            tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            a7b.t(i).J(tL_inputSavedStarGiftUser, new kr2((Object) k61Var, i, (Object) context4, (Object) rxbVar2, (byte) 7));
                        }
                        TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                            long n = ri3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer2).peer);
                            ctbVar9.o(fi6.L0(2131744770), i, n, new i7b(vy0VarArr2, n, (byte) 5));
                            rxbVar3 = rxbVar;
                            ctbVar2 = ctbVar9;
                            i5 = i;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            rxbVar3 = rxbVar;
                            ctbVar6 = ctbVar9;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            viewGroup = viewGroup2;
                        }
                    } else {
                        final Context context5 = context2;
                        TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            String str3 = starGift.slug;
                            if (TextUtils.isEmpty(str3)) {
                                i9 = 2131750142;
                            } else {
                                String L02 = fi6.L0(2131750141);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750142;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                ctbVar9.j(L02, sb.toString(), new i09((Object) context5, i, (Object) str3, (byte) 18));
                            }
                            final long e = wkc.h(i).e();
                            long n2 = ri3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        ctbVar9.e(fi6.L0(starsTransaction6.refund ? 2131744782 : 2131744784), fi6.L0(2131744787));
                                    } else {
                                        ctbVar9.e(fi6.L0(starsTransaction6.refund ? 2131744784 : 2131744782), fi6.L0(2131744787));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    ctbVar9.e(fi6.L0(2131744783), fi6.L0(2131744787));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    ctbVar9.e(fi6.L0(2131744781), fi6.L0(2131744787));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                ctbVar9.e(fi6.L0(starsTransaction6.refund ? 2131744782 : 2131744786), fi6.L0(2131744787));
                                j4 = n2;
                                n2 = e;
                            } else {
                                ctbVar9.e(fi6.L0(starsTransaction6.refund ? 2131744785 : 2131744782), fi6.L0(2131744787));
                                j4 = e;
                            }
                            int i13 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i13 != 0) {
                                vy0VarArr4 = vy0VarArr2;
                                final byte b6 = 0;
                                rxbVar3 = rxbVar;
                                ctbVar8 = ctbVar9;
                                viewGroup = linearLayout;
                                i10 = i13;
                                final long j6 = n2;
                                j5 = e;
                                ctbVar8.o(fi6.L0(i9), i, j6, new Runnable() { // from class: n7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b6;
                                        long j7 = e;
                                        long j8 = j6;
                                        vy0[] vy0VarArr8 = vy0VarArr4;
                                        switch (b7) {
                                            case 0:
                                                vy0VarArr8[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle k = a37.k(j8, "user_id");
                                                    if (j8 == j7) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr8[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle k2 = a37.k(j8, "user_id");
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
                                rxbVar3 = rxbVar;
                                ctbVar8 = ctbVar9;
                                viewGroup = linearLayout;
                                vy0VarArr4 = vy0VarArr2;
                                i10 = i13;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j7 = j5;
                                final byte b7 = 1;
                                final long j8 = j4;
                                final vy0[] vy0VarArr8 = vy0VarArr4;
                                ctbVar8.o(fi6.L0(2131749873), i, j8, new Runnable() { // from class: n7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        long j72 = j7;
                                        long j82 = j8;
                                        vy0[] vy0VarArr82 = vy0VarArr8;
                                        switch (b72) {
                                            case 0:
                                                vy0VarArr82[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle k = a37.k(j82, "user_id");
                                                    if (j82 == j72) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr82[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle k2 = a37.k(j82, "user_id");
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
                            ctb ctbVar10 = ctbVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    ip2[] ip2VarArr = new ip2[1];
                                    ctbVar10.e(b1(starsTransaction6.amount, "⭐️ " + ((Object) H0(tL_starsTonAmount)), ip2VarArr), fi6.L0(2131744510));
                                    ip2 ip2Var = ip2VarArr[0];
                                    if (ip2Var != null) {
                                        ip2Var.y = vxb.u0(vxb.xi, rxbVar3);
                                    }
                                } else {
                                    ctbVar10.e(c1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fi6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), fi6.L0(2131744510));
                                }
                            }
                            i5 = i;
                            ctbVar5 = ctbVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            vy0VarArr3 = vy0VarArr4;
                            ctbVar2 = ctbVar5;
                        } else {
                            rxbVar3 = rxbVar;
                            viewGroup = linearLayout;
                            final vy0[] vy0VarArr9 = vy0VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                ctbVar6 = ctbVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                vy0VarArr3 = vy0VarArr9;
                            } else {
                                long e2 = j == 0 ? wkc.h(i).e() : j;
                                final long n3 = ri3.n(starsTransaction6.peer.peer);
                                TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = fi6.L0(2131744768);
                                        Runnable h7bVar = new h7b(vy0VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (X1 == null || klc.z(X1) || klc.b(n3)) ? null : fi6.L0(2131750233);
                                        final byte b8 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: f7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b9 = b8;
                                                vy0[] vy0VarArr10 = vy0VarArr9;
                                                switch (b9) {
                                                    case 0:
                                                        vy0 vy0Var3 = vy0VarArr10[0];
                                                        Objects.requireNonNull(vy0Var3);
                                                        new n35(context5, i8, n3, null, new kq9(vy0Var3, (byte) 12)).show();
                                                        break;
                                                    default:
                                                        vy0 vy0Var4 = vy0VarArr10[0];
                                                        Objects.requireNonNull(vy0Var4);
                                                        new n35(context5, i8, n3, null, new kq9(vy0Var4, (byte) 12)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        ctbVar7 = ctbVar9;
                                        vy0VarArr6 = vy0VarArr9;
                                        ctbVar7.n(L03, i8, n3, h7bVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        ctbVar7 = ctbVar9;
                                        vy0VarArr6 = vy0VarArr9;
                                    }
                                    final byte b9 = 0;
                                    ctbVar7.o(fi6.L0(2131744767), i8, e2, new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            int i14 = i8;
                                            vy0[] vy0VarArr10 = vy0VarArr6;
                                            switch (b10) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", wkc.h(i14).e());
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
                                                        bundle2.putLong("user_id", wkc.h(i14).e());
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
                                                        bundle3.putLong("user_id", wkc.h(i14).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    vy0VarArr5 = vy0VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j9 = e2;
                                    if (n3 != j9) {
                                        final byte b10 = 1;
                                        ctbVar9.o(fi6.L0(2131744768), i, j9, new Runnable() { // from class: g7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b102 = b10;
                                                int i14 = i;
                                                vy0[] vy0VarArr10 = vy0VarArr9;
                                                switch (b102) {
                                                    case 0:
                                                        vy0VarArr10[0].dismiss();
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", wkc.h(i14).e());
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
                                                            bundle2.putLong("user_id", wkc.h(i14).e());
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
                                                            bundle3.putLong("user_id", wkc.h(i14).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            S4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = fi6.L0(2131744767);
                                    Runnable h7bVar2 = new h7b(vy0VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (X1 == null || klc.z(X1) || klc.b(n3)) ? null : fi6.L0(2131750233);
                                    final byte b11 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: f7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b92 = b11;
                                            vy0[] vy0VarArr10 = vy0VarArr9;
                                            switch (b92) {
                                                case 0:
                                                    vy0 vy0Var3 = vy0VarArr10[0];
                                                    Objects.requireNonNull(vy0Var3);
                                                    new n35(context, i, n3, null, new kq9(vy0Var3, (byte) 12)).show();
                                                    break;
                                                default:
                                                    vy0 vy0Var4 = vy0VarArr10[0];
                                                    Objects.requireNonNull(vy0Var4);
                                                    new n35(context, i, n3, null, new kq9(vy0Var4, (byte) 12)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    ctbVar7 = ctbVar9;
                                    vy0VarArr5 = vy0VarArr9;
                                    ctbVar7.n(L05, i, n3, h7bVar2, L06, runnable2);
                                }
                                ctbVar4 = ctbVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                vy0VarArr3 = vy0VarArr5;
                                context3 = context;
                                ctbVar = ctbVar4;
                                i5 = i;
                                ctbVar2 = ctbVar;
                            }
                        }
                    }
                    context3 = context;
                    ctbVar2 = ctbVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    rxbVar3 = rxbVar2;
                    viewGroup = linearLayout;
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction7.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n4 = ri3.n(starsTransactionPeer3.peer);
                        if (starsTransaction7.paid_message) {
                            ctbVar9.o(fi6.L0(positive ? 2131750142 : 2131749873), i, n4, new i7b(vy0VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                ctbVar9.e(c1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(fi6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), fi6.L0(2131744510));
                            }
                            ctbVar3 = ctbVar9;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = ri3.n(starsTransaction7.starref_peer);
                            ctbVar9.j(fi6.L0(2131744790), fi6.L0(2131744789), new i7b(vy0VarArr2, j, (byte) 1));
                            ctbVar9.o(fi6.L0(2131744793), i, n5, new i7b(vy0VarArr2, n5, (byte) 2));
                            ctbVar9.o(fi6.L0(2131744788), i, n4, new i7b(vy0VarArr2, n4, (byte) 3));
                            ctb ctbVar11 = ctbVar9;
                            ctbVar11.e(fc.K0(starsTransaction7.starref_commission_permille), fi6.L0(2131744792));
                            i5 = i;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            ctbVar6 = ctbVar11;
                            context3 = context;
                            ctbVar2 = ctbVar6;
                        } else {
                            ctb ctbVar12 = ctbVar9;
                            final byte b12 = 2;
                            if (z3) {
                                charSequence = " ";
                                ctbVar12.j(fi6.L0(2131744790), fi6.L0(2131744789), new le2(i, context, j, n4, vy0VarArr2, rxbVar3, (byte) 7));
                                ctbVar12.o(fi6.L0(2131744791), i, n4, new i7b(vy0VarArr2, n4, (byte) 4));
                                vy0VarArr3 = vy0VarArr2;
                                ctbVar3 = ctbVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    ctbVar12.o(fi6.L0(2131744768), i, n4, new h7b(vy0VarArr2, starsTransaction7, n4, (byte) 1));
                                    ctbVar12.o(fi6.L0(2131744767), i, wkc.h(i).e(), new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b102 = b12;
                                            int i14 = i;
                                            vy0[] vy0VarArr10 = vy0VarArr2;
                                            switch (b102) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", wkc.h(i14).e());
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
                                                        bundle2.putLong("user_id", wkc.h(i14).e());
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
                                                        bundle3.putLong("user_id", wkc.h(i14).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    vy0[] vy0VarArr10 = vy0VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    ctbVar12.j(fi6.L0(2131744766), fi6.L0(2131744765), new h7b(vy0VarArr10, starsTransaction, n4, (byte) 2));
                                    ctbVar12.e(K0(starsTransaction3.amount), fi6.L0(2131744769));
                                    context3 = context;
                                    i5 = i;
                                    ctbVar2 = ctbVar12;
                                    vy0VarArr3 = vy0VarArr10;
                                } else {
                                    final vy0[] vy0VarArr11 = vy0VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        vy0VarArr4 = vy0VarArr11;
                                        ctb ctbVar13 = ctbVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b13 = 1;
                                            ctbVar13.o(fi6.L0(2131749873), i, n4, new Runnable() { // from class: k7b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b14 = b13;
                                                    Context context6 = context;
                                                    long j10 = n4;
                                                    vy0[] vy0VarArr12 = vy0VarArr4;
                                                    switch (b14) {
                                                        case 0:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ctbVar13.e(fi6.I(starsTransaction3.premium_gift_months, "Months"), fi6.L0(2131744494));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b14 = 2;
                                            vy0VarArr3 = vy0VarArr4;
                                            context3 = context;
                                            ctbVar13.o(fi6.L0(2131744493), i, n4, new Runnable() { // from class: k7b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b142 = b14;
                                                    Context context6 = context;
                                                    long j10 = n4;
                                                    vy0[] vy0VarArr12 = vy0VarArr4;
                                                    switch (b142) {
                                                        case 0:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!klc.C(j10)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(gw1.da(j10));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, fi6.M0(2131744484, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            ctbVar2 = ctbVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        ctbVar5 = ctbVar13;
                                        vy0VarArr3 = vy0VarArr4;
                                        ctbVar2 = ctbVar5;
                                    } else {
                                        final byte b15 = 0;
                                        ctbVar12.o(fi6.L0(2131744722), i, n4, new Runnable() { // from class: k7b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b142 = b15;
                                                Context context6 = context;
                                                long j10 = n4;
                                                vy0[] vy0VarArr12 = vy0VarArr11;
                                                switch (b142) {
                                                    case 0:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!klc.C(j10)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(gw1.da(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, fi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!klc.C(j10)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(gw1.da(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, fi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!klc.C(j10)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(gw1.da(j10));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, fi6.M0(2131744484, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        ctbVar = ctbVar12;
                                        vy0VarArr3 = vy0VarArr11;
                                        i5 = i;
                                        ctbVar2 = ctbVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        ctbVar4 = ctbVar3;
                        context3 = context;
                        ctbVar = ctbVar4;
                        i5 = i;
                        ctbVar2 = ctbVar;
                    } else {
                        ctb ctbVar14 = ctbVar9;
                        vy0VarArr3 = vy0VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                dd6 dd6Var = new dd6(context3, rxbVar3);
                                dd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                dd6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i14 = vxb.Rc;
                                xyb.X(dd6Var, i14, rxbVar3);
                                xyb.G(dd6Var, i14, rxbVar3);
                                dd6Var.setTextSize(1, 14.0f);
                                dd6Var.setSingleLine(true);
                                dd6Var.setDisablePaddingsOffsetY(true);
                                pd0 pd0Var = new pd0(24.0f, i5, dd6Var);
                                String L07 = fi6.L0(z6 ? 2131744488 : 2131744485);
                                lp2 a = a9b.a(24, "fragment");
                                int M = bm.M(16.0f);
                                int M2 = bm.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                pd0Var.b.g0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(pd0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new d8b(vy0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                dd6Var.setText(spannableStringBuilder2);
                                ctbVar14.m(dd6Var, fi6.L0(2131744493));
                                ctbVar2 = ctbVar14;
                            } else {
                                ctbVar14.e(fi6.L0(2131750475), fi6.L0(2131744491));
                                ctbVar2 = ctbVar14;
                            }
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            ctbVar14.e(fi6.L0(2131754216), fi6.L0(2131744491));
                            ctbVar2 = ctbVar14;
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            ctbVar14.e(fi6.L0(2131746861), fi6.L0(2131744491));
                            ctbVar2 = ctbVar14;
                        } else {
                            ctbVar2 = ctbVar14;
                            if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                ctbVar14.e(fi6.L0(2131744521), fi6.L0(2131744491));
                                ctbVar2 = ctbVar14;
                            }
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) || (starsTransaction3.flags & 256) == 0) {
                    z5 = z6;
                } else {
                    long n6 = ri3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    boolean z11 = z6;
                    TLRPC.Chat M0 = ij7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        dd6 dd6Var2 = new dd6(context3, rxbVar3);
                        dd6Var2.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                        dd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i15 = vxb.Rc;
                        xyb.X(dd6Var2, i15, rxbVar3);
                        xyb.G(dd6Var2, i15, rxbVar3);
                        dd6Var2.setTextSize(1, 14.0f);
                        dd6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i16);
                                int i18 = i16 + 1;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                z5 = z11;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                yt5 yt5Var = new yt5(24.0f, i5, dd6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = size;
                                    i7 = i17;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        qt5Var2 = null;
                                        if (qt5Var2 == null) {
                                            yt5Var.a(6.0f);
                                            yt5Var.b.d0(qt5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(yt5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i17 = i7 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i17 = i7;
                                        }
                                        if (i17 < 3) {
                                            break;
                                        }
                                        z11 = z5;
                                        size = i6;
                                        charSequence = charSequence2;
                                        arrayList = arrayList2;
                                        i16 = i18;
                                    } else {
                                        c2 = qt5.c(uf4.w(bm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = size;
                                    i7 = i17;
                                    c2 = qt5.i(uf4.w(bm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                qt5Var2 = c2;
                                if (qt5Var2 == null) {
                                }
                                if (i17 < 3) {
                                }
                            }
                        }
                        z5 = z11;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = bf2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            a37.u(sb2, ij7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        h7b h7bVar3 = new h7b(vy0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new e8b(h7bVar3), length, spannableStringBuilder3.length(), 33);
                        dd6Var2.setSingleLine(true);
                        dd6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        dd6Var2.setText(spannableStringBuilder3);
                        b = 9;
                        dd6Var2.setOnClickListener(new jra(h7bVar3, b));
                        ctbVar2.m(dd6Var2, fi6.L0(starsTransaction3.reaction ? 2131744502 : 2131744503));
                        b2 = 23;
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = fi6.L0(2131744508);
                            str2 = starsTransaction3.id;
                            if (str2.length() <= 25) {
                                b = 10;
                            }
                            ctbVar2.l(L08, str2, b, new hra(vy0VarArr3, rxbVar3, b2));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            ctbVar2.e(fi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fi6.L0(2131744514));
                        }
                        ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fi6.L0(2131744520));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                D0(ctbVar2, i5, starGift2, rxbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                ctbVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(ctbVar2, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), fi6.L0(2131744489));
                        }
                        if (!z5) {
                            dd6 dd6Var3 = new dd6(context3, rxbVar3);
                            xyb.X(dd6Var3, vxb.t6, rxbVar3);
                            xyb.G(dd6Var3, vxb.Rc, rxbVar3);
                            dd6Var3.setTextSize(1, 14.0f);
                            dd6Var3.setText(bm.S2(fi6.L0(2131744486), new jh1(context3, (byte) 16)));
                            dd6Var3.setGravity(17);
                            viewGroup3.addView(dd6Var3, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        o61 o61Var = new o61(context3, rxbVar3);
                        o61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r14 = 0;
                            o61Var.h(fi6.L0(2131744482), false);
                        } else {
                            r14 = 0;
                            o61Var.h(fi6.L0(2131747473), false);
                        }
                        viewGroup3.addView(o61Var, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        vy0 vy0Var3 = vy0Var;
                        vy0Var3.N = viewGroup3;
                        vy0VarArr3[r14] = vy0Var3;
                        vy0Var3.R0 = r14;
                        if ((starsTransaction3.flags & 32) != 0) {
                            o61Var.setOnClickListener(new gy8(context3, starsTransaction3, b2));
                        } else {
                            o61Var.setOnClickListener(new g5(vy0VarArr3, (byte) 4));
                        }
                        vy0VarArr3[0].G();
                        S = LaunchActivity.S();
                        if (!bm.R1() && !bm.v1(S)) {
                            vy0VarArr3[0].U(S);
                        }
                        vy0VarArr3[0].show();
                        return vy0VarArr3[0];
                    }
                    z5 = z11;
                }
                b = 9;
                b2 = 23;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = fi6.L0(2131744508);
                    str2 = starsTransaction3.id;
                    if (str2.length() <= 25) {
                    }
                    ctbVar2.l(L082, str2, b, new hra(vy0VarArr3, rxbVar3, b2));
                }
                if (starsTransaction3.floodskip) {
                    ctbVar2.e(fi6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), fi6.L0(2131744514));
                }
                ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fi6.L0(2131744520));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(ctbVar2, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                o61 o61Var2 = new o61(context3, rxbVar3);
                o61Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(o61Var2, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var32 = vy0Var;
                vy0Var32.N = viewGroup32;
                vy0VarArr3[r14] = vy0Var32;
                vy0Var32.R0 = r14;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr3[0].G();
                S = LaunchActivity.S();
                if (!bm.R1()) {
                    vy0VarArr3[0].U(S);
                }
                vy0VarArr3[0].show();
                return vy0VarArr3[0];
            }
        }
        z2 = z7;
        vy0Var = vy0Var2;
        vy0VarArr = vy0VarArr7;
        final mf0 mf0Var2 = new mf0(context);
        if (starsTransaction.premium_gift) {
            h1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i12.addView(mf0Var2, x2f.t(ov7.p2, ov7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            lp2 a2 = iia.a(100, "search");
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
                    linearLayout = i12;
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    rxbVar2 = rxbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        i1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        e1(mf0Var2, mf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(mf0Var2, x2f.t(ov7.p2, ov7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i12;
                    z4 = z;
                    j2 = j;
                    rxbVar2 = rxbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            z3 = z9;
                            mf0Var2.q(qt5.p(b8d.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            mf0Var2.setRoundRadius(bm.M(50.0f));
                            if (z3) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                ad0 ad0Var = new ad0();
                                str = "";
                                if (j3 < 0) {
                                    TLRPC.User X12 = ij7.s1(i2).X1(Long.valueOf(j3));
                                    ad0Var.n(X12);
                                    mf0Var2.g(X12, ad0Var);
                                } else {
                                    TLRPC.Chat M02 = ij7.s1(i2).M0(Long.valueOf(-j3));
                                    ad0Var.l(M02);
                                    mf0Var2.g(M02, ad0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = ri3.n(peer);
                            ad0 ad0Var2 = new ad0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(mf0Var2, x2f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        lp2 a3 = iia.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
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
                        c = qt5.i(uf4.w(bm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = qt5.c(uf4.w(bm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        qt5Var = null;
                        mf0Var2.k(qt5Var, "100_100", null, null, null, 0);
                        i12.addView(mf0Var2, x2f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: j7b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z12 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z12 ? j : ri3.n(starsTransaction8.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction8.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j10 = -n7;
                                    tL_peerChannel.channel_id = j10;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j10;
                                    tL_message.date = starsTransaction8.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new xa7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), rxbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new c8b(mf0Var2, i12, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        rxbVar2 = rxbVar;
                        i2 = i;
                        linearLayout = i12;
                        j2 = j;
                        mf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    qt5Var = c;
                    mf0Var2.k(qt5Var, "100_100", null, null, null, 0);
                    i12.addView(mf0Var2, x2f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: j7b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z12 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z12 ? j : ri3.n(starsTransaction8.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction8.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j10 = -n7;
                                tL_peerChannel.channel_id = j10;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j10;
                                tL_message.date = starsTransaction8.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new xa7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), rxbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new c8b(mf0Var2, i12, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    rxbVar2 = rxbVar;
                    i2 = i;
                    linearLayout = i12;
                    j2 = j;
                    mf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = vxb.d5;
                zu2.s(textView, i3, rxbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(M0(i2, z4, starsTransaction2));
                TextView m = zs8.m(linearLayout, textView, x2f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(bm.o());
                m.setGravity(17);
                xyb.X(m, !positive ? vxb.dk : vxb.fk, rxbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(c1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    E0(spannableStringBuilder4, m, fi6.L0(2131744590));
                } else if (starsTransaction2.failed) {
                    xyb.X(m, vxb.fk, rxbVar2);
                    E0(spannableStringBuilder4, m, fi6.L0(2131744670));
                } else if (starsTransaction2.pending) {
                    xyb.X(m, vxb.hk, rxbVar2);
                    E0(spannableStringBuilder4, m, fi6.L0(2131744613));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, x2f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    dd6 dd6Var4 = new dd6(context2);
                    xyb.X(dd6Var4, i3, rxbVar2);
                    dd6Var4.setTextSize(1, 14.0f);
                    dd6Var4.setGravity(17);
                    xyb.G(dd6Var4, vxb.Rc, rxbVar2);
                    dd6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) bm.V2(fi6.Z(2131744500, fc.K0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == wkc.h(i2).e() || bf2.w(2, ij7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) bm.G2(bm.S2(fi6.L0(2131744499).replace(' ', (char) 160), new kn0(j2, i2, (byte) 3)), true));
                    }
                    dd6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(dd6Var4, x2f.t(-1, -2, 17, 36, 0, 36, 4));
                    vy0VarArr2 = vy0VarArr;
                    ctb ctbVar92 = new ctb(context2, rxbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift == null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z5 = z6;
                    b = 9;
                    b2 = 23;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fi6.L0(2131744520));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(ctbVar2, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    o61 o61Var22 = new o61(context3, rxbVar3);
                    o61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(o61Var22, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    vy0 vy0Var322 = vy0Var;
                    vy0Var322.N = viewGroup322;
                    vy0VarArr3[r14] = vy0Var322;
                    vy0Var322.R0 = r14;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    vy0VarArr3[0].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                    }
                    vy0VarArr3[0].show();
                    return vy0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User X13 = starsTransaction2.sent_by == null ? null : ij7.s1(i2).X1(Long.valueOf(ri3.n(starsTransaction2.sent_by)));
                    TLRPC.User X14 = starsTransaction2.sent_by == null ? null : ij7.s1(i2).X1(Long.valueOf(ri3.n(starsTransaction2.received_by)));
                    boolean D = klc.D(X13);
                    if (D) {
                        xyb.X(m, vxb.A6, rxbVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        m.setText(c1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(H0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    dd6 dd6Var5 = new dd6(context2);
                    xyb.X(dd6Var5, i3, rxbVar2);
                    dd6Var5.setTextSize(i4, 16.0f);
                    dd6Var5.setGravity(17);
                    xyb.G(dd6Var5, vxb.Rc, rxbVar2);
                    dd6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = klc.l(X14);
                        L0 = fi6.Z(2131754624, objArr);
                    } else {
                        L0 = fi6.L0(2131754623);
                    }
                    vy0VarArr2 = vy0VarArr;
                    dd6Var5.setText(TextUtils.concat(bm.V2(L0), " ", bm.G2(bm.S2(fi6.L0(2131749346).replace(' ', (char) 160), new m7b(context2, vy0VarArr2)), true)));
                    linearLayout.addView(dd6Var5, x2f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    vy0VarArr2 = vy0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        xyb.X(textView2, i3, rxbVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, x2f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                ctb ctbVar922 = new ctb(context2, rxbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                }
                z5 = z6;
                b = 9;
                b2 = 23;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fi6.L0(2131744520));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(ctbVar2, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                o61 o61Var222 = new o61(context3, rxbVar3);
                o61Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(o61Var222, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var3222 = vy0Var;
                vy0Var3222.N = viewGroup3222;
                vy0VarArr3[r14] = vy0Var3222;
                vy0Var3222.R0 = r14;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr3[0].G();
                S = LaunchActivity.S();
                if (!bm.R1()) {
                }
                vy0VarArr3[0].show();
                return vy0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                mf0Var2.setImageDrawable(new c4b(mf0Var2, starsTransaction.stargift, 94, 0.44f));
                i12.addView(mf0Var2, x2f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                g1(mf0Var2.getImageReceiver(), starsTransaction.stargift, ov7.p2);
                i12.addView(mf0Var2, x2f.t(ov7.p2, ov7.p2, 17, 0, -8, 0, 10));
            }
        }
        rxbVar2 = rxbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i12;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = vxb.d5;
        zu2.s(textView3, i3, rxbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(M0(i2, z4, starsTransaction2));
        TextView m2 = zs8.m(linearLayout, textView3, x2f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(bm.o());
        m2.setGravity(17);
        xyb.X(m2, !positive ? vxb.dk : vxb.fk, rxbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(c1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, x2f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        vy0VarArr2 = vy0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            xyb.X(textView22, i3, rxbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, x2f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        ctb ctbVar9222 = new ctb(context2, rxbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift == null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        z5 = z6;
        b = 9;
        b2 = 23;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        ctbVar2.e(fi6.Z(2131742240, fi6.D0().r0().format(new Date(starsTransaction3.date * 1000)), fi6.D0().o0().format(new Date(starsTransaction3.date * 1000))), fi6.L0(2131744520));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(ctbVar2, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        o61 o61Var2222 = new o61(context3, rxbVar3);
        o61Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(o61Var2222, x2f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        vy0 vy0Var32222 = vy0Var;
        vy0Var32222.N = viewGroup32222;
        vy0VarArr3[r14] = vy0Var32222;
        vy0Var32222.R0 = r14;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        vy0VarArr3[0].G();
        S = LaunchActivity.S();
        if (!bm.R1()) {
        }
        vy0VarArr3[0].show();
        return vy0VarArr3[0];
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, rxb rxbVar) {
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
        m1(activity, false, 0L, i, starsTransaction, rxbVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, rxb rxbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ij7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, rxbVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        snc c;
        if (z && (charSequence instanceof Spanned)) {
            for (ip2 ip2Var : (ip2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ip2.class)) {
                Drawable drawable = ip2Var.c;
                if (drawable != null && !(drawable instanceof snc) && (c = snc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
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
        ag9 ag9Var = this.c;
        if (ag9Var == null || this.V == null || ag9Var.getLayoutParams() == null) {
            return;
        }
        int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
        int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
        bm.y3(this.c, 0, z, 0, z2);
        ag9 ag9Var2 = this.c;
        int i = -z;
        ag9Var2.setPadding(ag9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
        this.V.A(i, -z2);
    }

    public final void G0(ArrayList arrayList, kjc kjcVar) {
        ag9 ag9Var;
        p1("FILL_BEFORE");
        eua euaVar = this.V;
        boolean z = euaVar != null && euaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        a7b v = a7b.v(this.currentAccount, false);
        wb wbVar = (wb) super.p0(getParentActivity());
        zhc zhcVar = new zhc(-2);
        zhcVar.c = wbVar;
        arrayList.add(zhcVar);
        arrayList.add(zhc.k(this.j0));
        o61 o61Var = this.s0;
        if (o61Var != null) {
            o61Var.setVisibility(getMessagesController().n4.F2.f ? 0 : 8);
        }
        arrayList.add(zhc.E(null));
        if (getMessagesController().n4.L2.f) {
            arrayList.add(bc.i(-4, getThemedColor(vxb.dk), fb2.c0(fi6.M0(2131743324, null)), fi6.M0(2131743325, null)));
            arrayList.add(zhc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(zhc.v(fi6.M0(2131744763, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = x8b.b;
                zhc M = zhc.M(x8b.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(zhc.q(arrayList.size(), 33));
            } else if (!v.y) {
                zhc c = zhc.c(-3, R.drawable.arrow_more, fi6.M0(2131744762, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zhc.E(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(zhc.n(this.W, -2));
            if (z && (ag9Var = this.c) != null) {
                ag9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(zhc.m(this.h0));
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
        zhc G;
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
        final f8b f8bVar;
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
            a7b.v(this.currentAccount, false).r();
            r25.a1(true, zk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            a7b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (ij7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new zh1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(r8b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                a7b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new yg7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.J(x8b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            rxb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            vy0 i8 = zs8.i(parentActivity, false, 1, resourceProvider);
            vy0[] vy0VarArr2 = new vy0[1];
            LinearLayout k = zu2.k(parentActivity, 1);
            k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
            k.setClipChildren(false);
            k.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            k.addView(frameLayout, x2f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            f8b f8bVar2 = new f8b(zArr3, vy0VarArr2);
            ov7.f(i7).a(f8bVar2, ov7.D3);
            long n = ri3.n(starsSubscription.peer);
            mf0 mf0Var = new mf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = ij7.s1(i7).X1(Long.valueOf(n));
                String r = klc.r(X1);
                boolean v = klc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = ij7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                mf0Var.setRoundRadius(bm.M(21.0f));
                zArr2 = zArr;
                mf0Var.q(qt5.p(b8d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                mf0Var.setRoundRadius(bm.M(50.0f));
                ad0 ad0Var = new ad0((rxb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = ij7.s1(i7).M0(Long.valueOf(-n));
                    ad0Var.p(M02);
                    mf0Var.g(M02, ad0Var);
                    frameLayout.addView(mf0Var, x2f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    xyb.x(frameLayout, drawable, vxb.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, x2f.e(28, 28, 17));
                        imageView.setTranslationX(bm.M(34.0f));
                        imageView.setTranslationY(bm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, x2f.e(28, 28, 17));
                        imageView2.setTranslationX(bm.M(34.0f));
                        imageView2.setTranslationY(bm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    zu2.s(textView, vxb.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(fi6.M0(2131744531, null));
                    }
                    k.addView(textView, x2f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    xyb.X(textView2, vxb.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(c1(false, fi6.a0(null, null, 2131744543, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(c1(false, fi6.a0(null, null, 2131744543, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    k.addView(textView2, x2f.t(-1, -2, 17, 20, 0, 20, 4));
                    ctb ctbVar = new ctb(parentActivity, resourceProvider);
                    dd6 dd6Var = new dd6(parentActivity, resourceProvider);
                    dd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                    dd6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = vxb.Rc;
                    xyb.X(dd6Var, i10, resourceProvider);
                    xyb.G(dd6Var, i10, resourceProvider);
                    dd6Var.setTextSize(1, 14.0f);
                    dd6Var.setSingleLine(true);
                    dd6Var.setDisablePaddingsOffsetY(true);
                    pd0 pd0Var = new pd0(24.0f, i7, dd6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = ij7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || klc.z(X12);
                        str4 = klc.r(X12);
                        pd0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = ij7.s1(i7).M0(Long.valueOf(-n));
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
                    spannableStringBuilder.setSpan(new g8b(vy0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    dd6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        ctbVar.m(dd6Var, fi6.M0(i2 < 0 ? 2131744555 : z ? 2131744565 : 2131744570, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        ctbVar.g(fi6.M0(z ? 2131744563 : 2131744568, null), starsSubscription.title, null, null);
                    }
                    ctbVar.g(fi6.M0(2131744536, str3), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), fi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744529;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744530 : 2131744528;
                    }
                    ctbVar.g(fi6.M0(i4, null), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), fi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    k.addView(ctbVar, x2f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    dd6 dd6Var2 = new dd6(activity2, resourceProvider);
                    int i11 = vxb.t6;
                    xyb.X(dd6Var2, i11, resourceProvider);
                    xyb.G(dd6Var2, i10, resourceProvider);
                    dd6Var2.setTextSize(1, 14.0f);
                    dd6Var2.setText(bm.Q2(fi6.M0(2131744486, null), -1, 0, new p9(activity2, (byte) 5), null));
                    dd6Var2.setGravity(17);
                    k.addView(dd6Var2, x2f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        f8bVar = f8bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        dd6 dd6Var3 = new dd6(activity2, resourceProvider);
                        xyb.X(dd6Var3, i11, resourceProvider);
                        xyb.G(dd6Var3, i10, resourceProvider);
                        dd6Var3.setTextSize(1, 14.0f);
                        dd6Var3.setText(fi6.a0(null, null, 2131744545, fi6.u(starsSubscription.until_date, false)));
                        dd6Var3.setSingleLine(false);
                        dd6Var3.setMaxLines(4);
                        dd6Var3.setGravity(17);
                        k.addView(dd6Var3, x2f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            o61 o61Var = new o61(resourceProvider, activity2, true);
                            o61Var.setRoundRadius(24);
                            r5 = 0;
                            o61Var.i(fi6.M0(2131744571, null), false, true);
                            k.addView(o61Var, x2f.o(-1, 48));
                            o61Var.setOnClickListener(new g93(o61Var, starsSubscription, i5, vy0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = k;
                            vy0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u7b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ov7.f(i5).n(f8bVar, ov7.D3);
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
                        dd6 dd6Var4 = new dd6(activity2, resourceProvider);
                        xyb.X(dd6Var4, i11, resourceProvider);
                        xyb.G(dd6Var4, i10, resourceProvider);
                        dd6Var4.setTextSize(1, 14.0f);
                        dd6Var4.setText(fi6.a0(null, null, z2 ? 2131744566 : 2131744541, fi6.u(starsSubscription.until_date, false)));
                        dd6Var4.setSingleLine(false);
                        dd6Var4.setMaxLines(4);
                        dd6Var4.setGravity(17);
                        k.addView(dd6Var4, x2f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        o61 o61Var2 = new o61(resourceProvider, activity2, true);
                        o61Var2.i(fi6.M0(z2 ? 2131744567 : 2131744542, null), false, true);
                        k.addView(o61Var2, x2f.o(-1, 48));
                        f8bVar = f8bVar2;
                        vy0VarArr = vy0VarArr2;
                        s7b s7bVar = new s7b(o61Var2, i7, starsSubscription, vy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        o61Var2.setOnClickListener(s7bVar);
                    } else {
                        f8bVar = f8bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            dd6 dd6Var5 = new dd6(activity2, resourceProvider);
                            xyb.X(dd6Var5, vxb.fk, resourceProvider);
                            xyb.G(dd6Var5, i10, resourceProvider);
                            dd6Var5.setTextSize(1, 14.0f);
                            dd6Var5.setText(fi6.M0(z ? 2131744564 : 2131744569, null));
                            dd6Var5.setSingleLine(false);
                            dd6Var5.setMaxLines(4);
                            dd6Var5.setGravity(17);
                            k.addView(dd6Var5, x2f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            dd6 dd6Var6 = new dd6(activity2, resourceProvider);
                            xyb.X(dd6Var6, vxb.fk, resourceProvider);
                            xyb.G(dd6Var6, i10, resourceProvider);
                            dd6Var6.setTextSize(1, 14.0f);
                            dd6Var6.setText(fi6.M0(2131744558, null));
                            dd6Var6.setSingleLine(false);
                            dd6Var6.setMaxLines(4);
                            dd6Var6.setGravity(17);
                            k.addView(dd6Var6, x2f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                o61 o61Var3 = new o61(resourceProvider, activity2, true);
                                o61Var3.i(fi6.M0(2131744540, null), false, true);
                                k.addView(o61Var3, x2f.o(-1, 48));
                                o61Var3.setOnClickListener(new ve(o61Var3, starsSubscription, i5, vy0VarArr, chat4, str2));
                            }
                        } else {
                            dd6 dd6Var7 = new dd6(activity2, resourceProvider);
                            xyb.X(dd6Var7, i11, resourceProvider);
                            xyb.G(dd6Var7, i10, resourceProvider);
                            dd6Var7.setTextSize(1, 14.0f);
                            dd6Var7.setText(fi6.a0(null, null, 2131744561, fi6.u(starsSubscription.until_date, false)));
                            dd6Var7.setSingleLine(false);
                            dd6Var7.setMaxLines(4);
                            dd6Var7.setGravity(17);
                            k.addView(dd6Var7, x2f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final o61 o61Var4 = new o61(resourceProvider, activity2, false);
                            o61Var4.i(fi6.M0(2131744562, null), false, true);
                            o61Var4.setTextColorKey(vxb.fk);
                            k.addView(o61Var4, x2f.o(-1, 48));
                            o61Var4.setOnClickListener(new View.OnClickListener() { // from class: t7b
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
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: y7b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            bm.f3(new ox9(i12, o61Var5, tLObject, starsSubscription2, z4, z5, vy0VarArr3));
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
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u7b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ov7.f(i5).n(f8bVar, ov7.D3);
                        }
                    });
                    vy0VarArr[r5].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                        vy0VarArr[r5].U(S);
                    }
                    vy0VarArr[r5].show();
                }
                TLRPC.User X13 = ij7.s1(i7).X1(Long.valueOf(n));
                ad0Var.q(X13);
                mf0Var.g(X13, ad0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(mf0Var, x2f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            xyb.x(frameLayout, drawable3, vxb.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            zu2.s(textView3, vxb.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            k.addView(textView3, x2f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            xyb.X(textView22, vxb.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            k.addView(textView22, x2f.t(-1, -2, 17, 20, 0, 20, 4));
            ctb ctbVar2 = new ctb(parentActivity, resourceProvider);
            dd6 dd6Var8 = new dd6(parentActivity, resourceProvider);
            dd6Var8.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
            dd6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = vxb.Rc;
            xyb.X(dd6Var8, i102, resourceProvider);
            xyb.G(dd6Var8, i102, resourceProvider);
            dd6Var8.setTextSize(1, 14.0f);
            dd6Var8.setSingleLine(true);
            dd6Var8.setDisablePaddingsOffsetY(true);
            pd0 pd0Var2 = new pd0(24.0f, i7, dd6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(pd0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new g8b(vy0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            dd6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            ctbVar2.g(fi6.M0(2131744536, str3), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), fi6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744529;
            ctbVar2.g(fi6.M0(i4, null), fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), fi6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            k.addView(ctbVar2, x2f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            dd6 dd6Var22 = new dd6(activity22, resourceProvider);
            int i112 = vxb.t6;
            xyb.X(dd6Var22, i112, resourceProvider);
            xyb.G(dd6Var22, i102, resourceProvider);
            dd6Var22.setTextSize(1, 14.0f);
            dd6Var22.setText(bm.Q2(fi6.M0(2131744486, null), -1, 0, new p9(activity22, (byte) 5), null));
            dd6Var22.setGravity(17);
            k.addView(dd6Var22, x2f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = k;
            vy0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: u7b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ov7.f(i5).n(f8bVar, ov7.D3);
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
        if (ij7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new w8b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void P0(Context context) {
        new w8b(context, this.resourceProvider).show();
    }

    public final void Q0() {
        a7b.v(this.currentAccount, false).r();
        r25.a1(true, zk0.a(this.currentAccount).b());
    }

    public final void R0(zhc zhcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(R.raw.stars_topup, fi6.M0(2131744719, null), bm.V2(fi6.G((int) zhcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                a7b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(R.raw.error, 36, fi6.a0(null, null, 2131743436, str)).j();
            }
        }
    }

    @Override // f75, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        eua euaVar = new eua(context);
        this.V = euaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        euaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            dr5 dr5Var = this.parentLayout;
            this.c0 = (dr5Var == null || !((ActionBarLayout) dr5Var).T0) ? bm.m : 0;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new hx8((Object) this, (byte) 19));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        eua euaVar2 = this.V;
        euaVar2.getClass();
        byte b2 = 9;
        this.W = new lz8(b2, context, euaVar2);
        this.U = new f9b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new lz8((byte) 10, context, this);
        super.createView(context);
        e75 e75Var = this.s;
        getBaseSimpleGlass().j(e75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new a8b(e75Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        eua euaVar3 = this.V;
        euaVar3.addView(this.X, euaVar3.indexOfChild(view), x2f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        e7b e7bVar = new e7b(this, b);
        f73 f73Var = f73.h;
        on0 on0Var = new on0(0, e7bVar, f73Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new e7b(this, c3 == true ? 1 : 0), f73Var, 380L, false);
        this.a0 = new on0(2, new e7b(this, (byte) 2), f73Var, 380L, false);
        on0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.k(new k8b(this, b));
        s1();
        rm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(g4e.l(this.resourceProvider));
        c4.r(bm.M(9.66f));
        c4.s(bm.M(18.0f));
        view.setBackground(c4);
        dr5 dr5Var2 = this.parentLayout;
        if (dr5Var2 != null && ((ActionBarLayout) dr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ex4 ex4Var = new ex4(context, 1, 2);
        this.T = ex4Var;
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, x2f.d(ov7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        k0(fi6.M0(2131743771, null), bm.G2(bm.Q2(fi6.M0(2131743768, null), -1, 0, new jh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnItemClickListener(new dc9(this, (byte) 12));
        on4 on4Var = new on4(getParentActivity());
        this.i0 = on4Var;
        this.s.addView(on4Var, x2f.c(-1.0f, -1));
        a7b v = a7b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        xyb.U(this.l0, vxb.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        yt5 yt5Var = new yt5(42.0f, this.currentAccount, this.l0);
        ab9 ab9Var = new ab9(R.raw.star_reaction, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = yt5Var.b;
        imageReceiver.g0(ab9Var);
        imageReceiver.M(2);
        yt5Var.f = false;
        yt5Var.h = -bm.M(3.0f);
        this.k0.setSpan(yt5Var, 0, 1, 33);
        this.j0.addView(this.l0, x2f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(fi6.M0(2131742247, null));
        xyb.X(this.m0, vxb.t6, this.resourceProvider);
        this.j0.addView(this.m0, x2f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        q86 q86Var = new q86((byte) 27, getParentActivity(), this);
        this.o0 = q86Var;
        frameLayout2.addView(q86Var);
        o61 o61Var = new o61(this.resourceProvider, getParentActivity(), true);
        this.p0 = o61Var;
        o61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: l7b
            public final /* synthetic */ g9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                g9b g9bVar = this.b;
                switch (b3) {
                    case 0:
                        g9bVar.O0(context2);
                        break;
                    default:
                        g9bVar.P0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, x2f.e(-1, 48, ov7.D1));
        jyb jybVar = new jyb((byte) 18, getParentActivity(), this);
        this.q0 = jybVar;
        frameLayout2.addView(jybVar);
        o61 o61Var2 = new o61(this.resourceProvider, getParentActivity(), true);
        this.r0 = o61Var2;
        o61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new ip2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fi6.M0(2131744525, null));
        this.r0.i(spannableStringBuilder, false, true);
        o61 o61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        o61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: l7b
            public final /* synthetic */ g9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                g9b g9bVar = this.b;
                switch (b3) {
                    case 0:
                        g9bVar.O0(context2);
                        break;
                    default:
                        g9bVar.P0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, x2f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o61 o61Var4 = new o61(this.resourceProvider, getParentActivity(), true);
        this.n0 = o61Var4;
        o61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new ip2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131744582, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: q7b
            public final /* synthetic */ g9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                g9b g9bVar = this.b;
                switch (b3) {
                    case 0:
                        g9bVar.presentFragment(new ju0(0, g9bVar.getUserConfig().e()));
                        break;
                    default:
                        g9bVar.Q0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, x2f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, x2f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o61 o61Var5 = new o61(this.resourceProvider, getParentActivity(), false);
        this.s0 = o61Var5;
        o61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new ip2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fi6.M0(2131743769, null));
        this.s0.i(spannableStringBuilder3, false, true);
        o61 o61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        o61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: q7b
            public final /* synthetic */ g9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                g9b g9bVar = this.b;
                switch (b3) {
                    case 0:
                        g9bVar.presentFragment(new ju0(0, g9bVar.getUserConfig().e()));
                        break;
                    default:
                        g9bVar.Q0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, x2f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.y3;
        int i4 = ov7.D3;
        int i5 = ov7.C3;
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
            a7b v = a7b.v(this.currentAccount, false);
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
        if (i == ov7.B3) {
            q1();
        } else if (i == ov7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override // f75
    public final void i0() {
        eua euaVar;
        p1("RESTORE_BEFORE");
        super.i0();
        if (this.f0 && (euaVar = this.V) != null && this.b0 != -1) {
            euaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override // f75, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        eua euaVar = this.V;
        return euaVar == null || motionEvent == null || euaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // f75
    public final void j0() {
        this.s.addView(this.V, x2f.c(-1.0f, -1));
        this.V.v(this.c, new e7b(this, (byte) 3));
        eua euaVar = this.V;
        f9b f9bVar = this.U;
        euaVar.y(f9bVar, f9bVar.b, new gja((byte) 17));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(x2f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override // f75
    public final fg9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new cr8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // f75
    public final lb6 m0(Context context) {
        eua euaVar = this.V;
        euaVar.getClass();
        return new wh2((Object) euaVar, (byte) 5);
    }

    @Override // f75
    public final w4b n0() {
        return new l8b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.y3);
        ov7.f(this.currentAccount).b(this, ov7.B3);
        ov7.f(this.currentAccount).b(this, ov7.C3);
        ov7.f(this.currentAccount).b(this, ov7.D3);
        ov7.f(this.currentAccount).b(this, ov7.F3);
        a7b.v(this.currentAccount, false).Q(true);
        a7b.v(this.currentAccount, false).P();
        a7b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ag9 ag9Var = this.c;
        if (ag9Var != null) {
            ag9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.y3);
        ov7.f(this.currentAccount).n(this, ov7.B3);
        ov7.f(this.currentAccount).n(this, ov7.C3);
        ov7.f(this.currentAccount).n(this, ov7.D3);
        ov7.f(this.currentAccount).n(this, ov7.F3);
    }

    @Override // f75, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        F0();
    }

    @Override // f75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ex4 ex4Var = this.T;
        if (ex4Var != null) {
            ex4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // f75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ex4 ex4Var = this.T;
        if (ex4Var != null) {
            ex4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // f75
    public final View p0(Context context) {
        throw null;
    }

    public final void p1(String str) {
        if (this.V != null) {
            StringBuilder p = zs8.p("Stars event=", str, " row=");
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
            lz8 lz8Var = this.W;
            p.append((lz8Var == null || lz8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            lz8 lz8Var2 = this.W;
            p.append(lz8Var2 == null ? 0 : lz8Var2.getTop());
            p.append(" boundaryHeight=");
            lz8 lz8Var3 = this.W;
            p.append(lz8Var3 != null ? lz8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            eua euaVar = this.V;
            if (euaVar.a) {
                euaVar.b = Math.max(euaVar.b, 30);
                euaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void q1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        a7b v = a7b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(fi6.M0(v.m().amount > 0 ? 2131744710 : 2131744711, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override // f75
    public final float r0() {
        ag9 ag9Var = this.c;
        if (ag9Var == null) {
            return 0.0f;
        }
        return ag9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        this.u0 = z;
        q86 q86Var = this.o0;
        if (z2) {
            q86Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: x7b
                public final /* synthetic */ g9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    g9b g9bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                g9bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                g9bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: x7b
                public final /* synthetic */ g9b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    g9b g9bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                g9bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                g9bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        q86Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // f75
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

    @Override // f75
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

    @Override // f75
    public final void v0() {
        p1("SAVE_BEFORE");
        super.v0();
        eua euaVar = this.V;
        this.f0 = euaVar != null && euaVar.f0;
        ag9 ag9Var = this.c;
        if (ag9Var != null && this.Q >= 0) {
            this.R -= ag9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
