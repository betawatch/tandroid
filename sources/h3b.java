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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h3b extends e35 implements hq7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ku4 T;
    public g3b U;
    public poa V;
    public eu8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public eu8 h0;
    public uk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public in l0;
    public TextView m0;
    public d51 n0;
    public i46 o0;
    public d51 p0;
    public lsb q0;
    public d51 r0;
    public d51 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final lqa g0 = new lqa((Object) this, (byte) 12);

    public h3b() {
        this.N = true;
    }

    public static void B0(fnb fnbVar, int i, TL_stars.StarGift starGift, trb trbVar) {
        TextView textView = (TextView) ((cnb) fnbVar.g(xd6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        gd6 gd6Var = new gd6(textView, hl.M(90.0f), 0, trbVar);
        gd6Var.a(xrb.p1(0.21f, textView.getPaint().getColor()), xrb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(gd6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? xd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : xd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xd6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? xd6.H(',', "Gift2Availability2ValueNone", i3) : xd6.K("Gift2Availability4Value", i2, ',', xd6.E(i3, ',')));
                return;
            }
        }
        final e1b v = e1b.v(i, false);
        final long j = starGift.id;
        final hl9 hl9Var = new hl9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final hq7[] hq7VarArr = new hq7[1];
        hq7VarArr[0] = new hq7() { // from class: p0b
            @Override // hq7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                e1b e1bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = lq7.G3) || (G = (e1bVar = e1b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                lq7.f(e1bVar.a).n(hq7VarArr[0], i6);
                hl9Var.a(G);
            }
        };
        int i4 = v.a;
        lq7 f = lq7.f(i4);
        hq7 hq7Var = hq7VarArr[0];
        int i5 = lq7.G3;
        f.a(hq7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            lq7.f(i4).n(hq7VarArr[0], i5);
            hl9Var.a(G);
        }
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new m2b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder F0(TL_stars.StarsAmount starsAmount) {
        return G0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(xd6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xd6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xd6.E(Math.abs(j3), c)));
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

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xd6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + hl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xd6.E(Math.abs(j2), c)));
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

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) xd6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(xd6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131744733, null));
        return spannableStringBuilder;
    }

    public static String J0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(xd6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return xd6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return xd6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return xd6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            return xd6.M0(starsTransaction.reaction ? 2131744593 : 2131744594, null);
        }
        if (starsTransaction.paid_message) {
            return xd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return xd6.M0(2131744608, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return xd6.M0(2131744853, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return xd6.a0(null, null, 2131744810, cc.I0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return xd6.M0(2131749868, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return xd6.M0(z3 ? 2131749867 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null);
            }
            return xd6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? 2131749869 : starsTransaction.stargift_upgrade ? 2131749861 : 2131749862, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return xd6.M0(2131744812, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return xd6.M0(2131744742, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return xd6.M0(jfc.D(ef7.s1(i).X1(Long.valueOf(ig3.n(starsTransaction.sent_by)))) ? 2131744750 : 2131744751, null);
            }
            return xd6.M0(2131744751, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = ig3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = wec.t0;
            if (n >= 0) {
                return jfc.r(ef7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = ef7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? xd6.M0(2131744610, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? xd6.M0(2131744611, null) : xd6.M0(2131744572, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744600;
                return xd6.M0(i2, null);
            }
        }
        i2 = 2131744570;
        return xd6.M0(i2, null);
    }

    public static SpannableStringBuilder Q0(CharSequence charSequence, float f) {
        return R0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        gn2 gn2Var = new gn2(R.drawable.diamond, 0);
        gn2Var.d = false;
        gn2Var.r = 0.0f;
        gn2Var.s = f2;
        gn2Var.H = f3;
        gn2Var.I = f;
        gn2Var.J = f;
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "💎", "💎️");
        hl.J2(spannableStringBuilder, "💎", "💎 ");
        hl.J2(spannableStringBuilder, spannableString, "💎");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder S0(CharSequence charSequence) {
        return T0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, gn2[] gn2VarArr) {
        return X0(false, charSequence, f, gn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, boolean z) {
        return W0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return W0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder W0(boolean z, CharSequence charSequence, float f, gn2[] gn2VarArr) {
        return X0(z, charSequence, f, gn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, gn2[] gn2VarArr, float f2, float f3) {
        gn2 gn2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (gn2VarArr == null || (gn2Var = gn2VarArr[0]) == null) {
            gn2Var = new gn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (gn2VarArr != null) {
                gn2VarArr[0] = gn2Var;
            }
        }
        gn2Var.r = 0.0f;
        gn2Var.s = f2;
        gn2Var.H = f3;
        if (z) {
            gn2Var.d = false;
            float f4 = f * 0.2f;
            gn2Var.I = f4;
            gn2Var.J = f4;
        } else {
            gn2Var.I = f;
            gn2Var.J = f;
        }
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "⭐", "⭐️");
        hl.J2(spannableStringBuilder, "⭐", "⭐ ");
        hl.J2(spannableStringBuilder, spannableString, "⭐");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Y0(boolean z, String str, gn2[] gn2VarArr) {
        gn2 gn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (gn2VarArr == null || (gn2Var = gn2VarArr[0]) == null) {
            gn2Var = new gn2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            gn2Var.I = f;
            gn2Var.J = f;
        }
        if (z) {
            gn2Var.d = false;
        }
        if (gn2VarArr != null) {
            gn2VarArr[0] = gn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "⭐", "⭐️");
        hl.J2(spannableStringBuilder, "⭐", "⭐ ");
        hl.J2(spannableStringBuilder, spannableString, "⭐");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(TL_stars.StarsAmount starsAmount, String str, gn2[] gn2VarArr) {
        return a1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, gn2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder a1(boolean z, CharSequence charSequence, float f, gn2[] gn2VarArr) {
        int i;
        String str;
        gn2 gn2Var;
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
        if (gn2VarArr != null) {
            gn2Var = gn2VarArr[0];
            if (gn2Var == null) {
                if (gn2VarArr.length > 0) {
                    gn2Var = new gn2(i, 0);
                    gn2VarArr[0] = gn2Var;
                }
            }
            gn2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            gn2Var.I = f;
            gn2Var.J = f;
            spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
            hl.J2(spannableStringBuilder, "⭐", "⭐️");
            hl.J2(spannableStringBuilder, "⭐", "⭐ ");
            hl.J2(spannableStringBuilder, spannableString, "⭐");
            hl.J2(spannableStringBuilder, "XTR", "XTR ");
            hl.J2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        gn2Var = new gn2(i, 0);
        gn2Var.d = false;
        if (z) {
        }
        gn2Var.I = f;
        gn2Var.J = f;
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "⭐", "⭐️");
        hl.J2(spannableStringBuilder, "⭐", "⭐ ");
        hl.J2(spannableStringBuilder, spannableString, "⭐");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static a2b b1(de0 de0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final sk3 sk3Var = new sk3(z, i, str, imageReceiver, new boolean[1]);
        sk3Var.run();
        final byte b2 = 0;
        return new a2b(lq7.f(i).h(de0Var, z ? lq7.Y2 : lq7.X2, new ngc() { // from class: z1b
            @Override // ngc
            public final void a(Object obj) {
                byte b3 = b2;
                sk3 sk3Var2 = sk3Var;
                switch (b3) {
                    case 0:
                        sk3Var2.run();
                        break;
                    default:
                        sk3Var2.run();
                        break;
                }
            }
        }), lq7.f(i).h(de0Var, lq7.y0, new ngc() { // from class: z1b
            @Override // ngc
            public final void a(Object obj) {
                byte b3 = b;
                sk3 sk3Var2 = sk3Var;
                switch (b3) {
                    case 0:
                        sk3Var2.run();
                        break;
                    default:
                        sk3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void c1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        b1(de0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void d1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = zc4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(mp5.b(document), se4.n(i, i, "_"), mp5.c(x, document), se4.n(i, i, "_"), yp3.d(document.thumbs, xrb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void e1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        d1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static a2b f1(de0 de0Var, ImageReceiver imageReceiver, int i) {
        return b1(de0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void g1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        b1(de0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, trb trbVar) {
        int i2;
        if (context == null) {
            return;
        }
        nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout i3 = jl9.i(context, 1);
        i3.setPadding(0, hl.M(20.0f), 0, hl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, rwe.t(-1, lq7.f2, 7, 0, 0, 0, 10));
        o2b o2bVar = new o2b(context, 70, 0);
        frameLayout.addView(o2bVar, rwe.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o2bVar);
        frameLayout.addView(ku4Var, rwe.d(lq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        TextView textView = new TextView(context);
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        nx0[] nx0VarArr = new nx0[1];
        textView.setText(xd6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = tn8.m(i3, textView, rwe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(xrb.b0(hl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(hl.M(4.0f), 0, hl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(hl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(xd6.H(' ', "BoostingBoostsCount", i4)));
        gn2 gn2Var = new gn2(R.drawable.mini_boost_badge, 2);
        float M = hl.M(0.66f);
        gn2Var.r = 0.0f;
        gn2Var.s = M;
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, rwe.t(-2, 20, 17, 20, 4, 20, 4));
        fnb fnbVar = new fnb(context, trbVar);
        fnbVar.o(xd6.M0(2131753612, null), i, j, new m1b(nx0VarArr, j, (byte) 6));
        fnbVar.g(xd6.M0(2131753611, null), xd6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = xd6.M0(2131753600, null);
            String M02 = xd6.M0(2131753599, null);
            i2 = 1;
            is6 is6Var = new is6((Object) nx0VarArr, j, (Object) boost, (byte) 28);
            nx0VarArr = nx0VarArr;
            fnbVar.j(M0, M02, is6Var);
        } else {
            i2 = 1;
        }
        String M03 = xd6.M0(2131753647, null);
        String format = xd6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = xd6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        fnbVar.g(M03, xd6.a0(null, null, 2131742333, objArr), null, null);
        String M04 = xd6.M0(2131753592, null);
        String format3 = xd6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = xd6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        fnbVar.g(M04, xd6.a0(null, null, 2131742333, objArr2), null, null);
        i3.addView(fnbVar, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        v86 v86Var = new v86(context, trbVar);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setTextSize(i2, 14.0f);
        v86Var.setText(hl.O2(xd6.M0(2131744575, null), -1, 0, new zf1(context, b), null));
        v86Var.setGravity(17);
        i3.addView(v86Var, rwe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.i(xd6.M0(2131747550, null), false, true);
        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 5));
        i3.addView(d51Var, rwe.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = i3;
        nx0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!hl.P1() && !hl.t1(S)) {
            nx0VarArr[0].Y(S);
        }
        ku4Var.setPaused(false);
        nx0VarArr[0].show();
        nx0VarArr[0].n(new lqa((Object) ku4Var, (byte) 13));
    }

    public static z7a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, ggc ggcVar, trb trbVar) {
        pj pjVar = pj.a;
        z7a z7aVar = new z7a(context, trbVar, i, tL_starGiftUnique == null ? oj.h(ef7.s1(i).l4.o.f(), pjVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(pj.b) : tL_starGiftUnique.getResellAmount(pjVar), new wu9(ggcVar, r8, (byte) 13));
        z7a[] z7aVarArr = {z7aVar};
        z7aVar.show();
        return z7aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final ggc ggcVar, trb trbVar) {
        nx0[] nx0VarArr;
        nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        d51 d51Var = null;
        textView.setText(xd6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i = xrb.G6;
        vsb.X(textView, i, trbVar);
        linearLayout.addView(textView, rwe.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        nx7 nx7Var = new nx7(context, trbVar);
        nx7Var.setForceForceUseCenter(true);
        nx7Var.setText(xd6.M0(2131747452, null));
        nx7Var.setLeftPadding(hl.M(36.0f));
        vsb.X(editTextBoldCursor, i, trbVar);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = hl.M(16.0f);
        editTextBoldCursor.setPadding(hl.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        vsb.C(editTextBoldCursor, xrb.lg, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        editTextBoldCursor.setGravity(xd6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(nx7Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, rwe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, rwe.p(-1, -2, 1.0f, lq7.D1));
        nx7Var.e(editTextBoldCursor);
        nx7Var.addView(linearLayout2, rwe.e(-1, -2, 48));
        linearLayout.addView(nx7Var, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        vsb.X(textView2, xrb.A6, null);
        nx7Var.addView(textView2, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        v86 v86Var = new v86(context, null);
        v86Var.setText(hl.E2(hl.O2(xd6.M0(2131747454, null), -1, 0, new zf1(context, (byte) 18), null), true));
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        linearLayout.addView(v86Var, rwe.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d51 i2 = irb.i(24, trbVar, context, true);
        i2.i(xd6.M0(j > 0 ? 2131747450 : 2131747456, null), false, true);
        linearLayout.addView(i2, rwe.o(-1, 48));
        if (j > 0 && z) {
            d51 i3 = irb.i(24, trbVar, context, false);
            i3.i(xd6.M0(2131747455, null), false, false);
            linearLayout.addView(i3, rwe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            d51Var = i3;
        }
        h.O = linearLayout;
        final nx0[] nx0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new n2b(editTextBoldCursor, nx7Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: s1b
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
                ggcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new v1b(editTextBoldCursor2, nx0VarArr2, (byte) 1));
                return true;
            }
        });
        t1b t1bVar = new t1b(zArr, ggcVar, editTextBoldCursor, i2, nx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(t1bVar);
        if (d51Var != null) {
            d51 d51Var2 = d51Var;
            t1b t1bVar2 = new t1b(zArr, ggcVar, d51Var2, editTextBoldCursor2, nx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            nx0VarArr = nx0VarArr2;
            d51Var2.setOnClickListener(t1bVar2);
        } else {
            nx0VarArr = nx0VarArr2;
        }
        nx0VarArr[0].J();
        nx0VarArr[0].setOnDismissListener(new if4(editTextBoldCursor2, (byte) 3));
        nx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        hl.e3(new v1b(nx0VarArr, editTextBoldCursor2), Q instanceof cv1 ? ((cv1) Q).da() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f49  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0fab  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x107b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x10b3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10d7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x10be  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1087  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1069  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0db2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0dc0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0dd1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0f24 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f3a  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nx0 k1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final trb trbVar) {
        nx0 nx0Var;
        nx0[] nx0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        trb trbVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        mp5 mp5Var;
        mp5 c;
        int i3;
        nx0[] nx0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        trb trbVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        nx0[] nx0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        fnb fnbVar;
        fnb fnbVar2;
        fnb fnbVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        TLRPC.Chat M0;
        int i6;
        mp5 c2;
        fnb fnbVar4;
        nx0[] nx0VarArr4;
        final int i7;
        final nx0[] nx0VarArr5;
        int i8;
        long j4;
        fnb fnbVar5;
        final nx0[] nx0VarArr6;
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
        nx0 nx0Var2 = new nx0(trbVar, context, false, false);
        nx0Var2.J();
        nx0[] nx0VarArr7 = new nx0[1];
        final LinearLayout i11 = jl9.i(context, 1);
        i11.setPadding(0, hl.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, hl.M(8.0f));
        i11.setClipChildren(false);
        i11.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                ul ulVar = new ul(hl.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                nx0VarArr = nx0VarArr7;
                nx0Var = nx0Var2;
                f2b f2bVar = new f2b(context, matrix, radialGradient, paint, ulVar);
                ulVar.l(f2bVar);
                ulVar.i(stargiftattributepattern.document, false);
                f2bVar.setOrientation(1);
                de0 de0Var = new de0(context);
                e1(de0Var.getImageReceiver(), starsTransaction.stargift, lq7.p2);
                f2bVar.addView(de0Var, rwe.t(lq7.p2, lq7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    c3f.a(de0Var);
                    de0Var.setOnClickListener(new ae((Object) context, i, (Object) tL_starGiftUnique, (byte) 17));
                }
                TextView b = r4f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                f2bVar.addView(b, rwe.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = r4f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(xd6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                f2bVar.addView(b2, rwe.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = r4f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(V0(starsAmount3, TextUtils.concat(positive ? "+" : "", F0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    C0(spannableStringBuilder, b3, xd6.L0(2131744679));
                } else if (starsTransaction.failed) {
                    C0(spannableStringBuilder, b3, xd6.L0(2131744759));
                } else if (starsTransaction.pending) {
                    C0(spannableStringBuilder, b3, xd6.L0(2131744702));
                }
                b3.setText(spannableStringBuilder);
                f2bVar.addView(b3, rwe.t(-2, -2, 17, 0, 11, 0, 17));
                i11.addView(f2bVar, rwe.o(-1, -2));
                trbVar2 = trbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = i11;
                z3 = z9;
                z4 = z12;
                nx0VarArr2 = nx0VarArr;
                fnb fnbVar6 = new fnb(context2, trbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    trbVar3 = trbVar2;
                    viewGroup = linearLayout;
                    final nx0[] nx0VarArr8 = nx0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                        fnb fnbVar7 = fnbVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                fnbVar7.e(xd6.L0(2131754216), xd6.L0(2131744580));
                                fnbVar3 = fnbVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                fnbVar7.e(xd6.L0(2131746938), xd6.L0(2131744580));
                                fnbVar3 = fnbVar7;
                            } else {
                                fnbVar3 = fnbVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    fnbVar7.e(xd6.L0(2131744610), xd6.L0(2131744580));
                                    fnbVar3 = fnbVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            v86 v86Var = new v86(context3, trbVar3);
                            v86Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
                            v86Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i12 = xrb.Xc;
                            vsb.X(v86Var, i12, trbVar3);
                            vsb.G(v86Var, i12, trbVar3);
                            v86Var.setTextSize(1, 14.0f);
                            v86Var.setSingleLine(true);
                            v86Var.setDisablePaddingsOffsetY(true);
                            gc0 gc0Var = new gc0(24.0f, i5, v86Var);
                            String L02 = xd6.L0(z3 ? 2131744577 : 2131744574);
                            jn2 a = c3b.a(24, "fragment");
                            int M = hl.M(16.0f);
                            int M2 = hl.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            gc0Var.b.g0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(gc0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new h2b(nx0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            v86Var.setText(spannableStringBuilder2);
                            fnbVar7.m(v86Var, xd6.L0(2131744582));
                            fnbVar3 = fnbVar7;
                        } else {
                            z7 = z3;
                            fnbVar7.e(xd6.L0(2131750473), xd6.L0(2131744580));
                            fnbVar3 = fnbVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xd6.L0(2131744609));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(fnbVar3, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        d51 d51Var = new d51(context4, trbVar3);
                        d51Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(d51Var, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        nx0 nx0Var3 = nx0Var;
                        nx0Var3.O = viewGroup3;
                        nx0VarArr3[r3] = nx0Var3;
                        nx0Var3.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        nx0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!hl.P1()) {
                        }
                        nx0VarArr3[0].show();
                        return nx0VarArr3[0];
                    }
                    final long n = ig3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        fnbVar6.o(xd6.L0(positive ? 2131750144 : 2131749874), i, n, new m1b(nx0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            fnbVar6.e(a1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(xd6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), xd6.L0(2131744599));
                        }
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b4 = 2;
                            if (z4) {
                                trbVar3 = trbVar;
                                fnb fnbVar8 = fnbVar6;
                                charSequence = " ";
                                fnbVar8.j(xd6.L0(2131744879), xd6.L0(2131744878), new rc2(i, context, j, n, nx0VarArr8, trbVar3, (byte) 7));
                                fnbVar8.o(xd6.L0(2131744880), i, n, new m1b(nx0VarArr8, n, (byte) 4));
                                context3 = context;
                                nx0VarArr3 = nx0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                fnbVar2 = fnbVar8;
                            } else {
                                trbVar3 = trbVar;
                                charSequence = " ";
                                if (z2) {
                                    fnbVar6.o(xd6.L0(2131744857), i, n, new l1b(nx0VarArr8, starsTransaction, n, (byte) 1));
                                    fnbVar6.o(xd6.L0(2131744856), i, wec.h(i).e(), new Runnable() { // from class: k1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            int i13 = i;
                                            nx0[] nx0VarArr9 = nx0VarArr8;
                                            switch (b5) {
                                                case 0:
                                                    nx0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", wec.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    nx0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", wec.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    nx0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", wec.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    fnbVar6.j(xd6.L0(2131744855), xd6.L0(2131744854), new l1b(nx0VarArr8, starsTransaction, n, (byte) 2));
                                    fnbVar6.e(I0(starsTransaction3.amount), xd6.L0(2131744858));
                                    i5 = i;
                                    nx0VarArr3 = nx0VarArr8;
                                    fnbVar2 = fnbVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        fnb fnbVar9 = fnbVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b5 = 1;
                                            fnbVar9.o(xd6.L0(2131749874), i, n, new Runnable() { // from class: o1b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b6 = b5;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    nx0[] nx0VarArr9 = nx0VarArr8;
                                                    switch (b6) {
                                                        case 0:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            fnbVar9.e(xd6.I(starsTransaction3.premium_gift_months, "Months"), xd6.L0(2131744583));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b6 = 2;
                                            nx0VarArr3 = nx0VarArr8;
                                            context3 = context;
                                            fnbVar9.o(xd6.L0(2131744582), i, n, new Runnable() { // from class: o1b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    nx0[] nx0VarArr9 = nx0VarArr8;
                                                    switch (b62) {
                                                        case 0:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            nx0VarArr9[0].dismiss();
                                                            if (!jfc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(cv1.fa(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                n01.u(context5, xd6.M0(2131744573, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            fnbVar2 = fnbVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        nx0VarArr3 = nx0VarArr8;
                                        fnbVar2 = fnbVar9;
                                    } else {
                                        final byte b7 = 0;
                                        fnbVar6.o(xd6.L0(2131744811), i, n, new Runnable() { // from class: o1b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b7;
                                                Context context5 = context;
                                                long j6 = n;
                                                nx0[] nx0VarArr9 = nx0VarArr8;
                                                switch (b62) {
                                                    case 0:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!jfc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(cv1.fa(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, xd6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!jfc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(cv1.fa(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, xd6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nx0VarArr9[0].dismiss();
                                                        if (!jfc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(cv1.fa(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            n01.u(context5, xd6.M0(2131744573, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        fnbVar = fnbVar6;
                                        nx0VarArr3 = nx0VarArr8;
                                        i5 = i;
                                        fnbVar2 = fnbVar;
                                    }
                                }
                            }
                            z7 = z3;
                            fnbVar3 = fnbVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = ig3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                M0 = ef7.s1(i5).M0(Long.valueOf(-n2));
                                if (M0 != null) {
                                }
                            }
                            z8 = z7;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xd6.L0(2131744609));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(fnbVar3, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            d51 d51Var2 = new d51(context4, trbVar3);
                            d51Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(d51Var2, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            nx0 nx0Var32 = nx0Var;
                            nx0Var32.O = viewGroup32;
                            nx0VarArr3[r3] = nx0Var32;
                            nx0Var32.T0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            nx0VarArr3[0].J();
                            S = LaunchActivity.S();
                            if (!hl.P1()) {
                            }
                            nx0VarArr3[0].show();
                            return nx0VarArr3[0];
                        }
                        long n3 = ig3.n(starsTransaction5.starref_peer);
                        fnbVar6.j(xd6.L0(2131744879), xd6.L0(2131744878), new m1b(nx0VarArr8, j, (byte) 1));
                        fnbVar6.o(xd6.L0(2131744882), i, n3, new m1b(nx0VarArr8, n3, (byte) 2));
                        fnbVar6.o(xd6.L0(2131744877), i, n, new m1b(nx0VarArr8, n, (byte) 3));
                        fnbVar6.e(cc.I0(starsTransaction5.starref_commission_permille), xd6.L0(2131744881));
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr8;
                        trbVar3 = trbVar;
                    }
                    fnbVar = fnbVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    fnbVar2 = fnbVar;
                    z7 = z3;
                    fnbVar3 = fnbVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xd6.L0(2131744609));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(fnbVar3, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    d51 d51Var22 = new d51(context4, trbVar3);
                    d51Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(d51Var22, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    nx0 nx0Var322 = nx0Var;
                    nx0Var322.O = viewGroup322;
                    nx0VarArr3[r3] = nx0Var322;
                    nx0Var322.T0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    nx0VarArr3[0].J();
                    S = LaunchActivity.S();
                    if (!hl.P1()) {
                    }
                    nx0VarArr3[0].show();
                    return nx0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        z41 z41Var = (z41) ((cnb) fnbVar6.e(xd6.L0(2131744869), xd6.L0(2131744876)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        e1b.t(i).J(tL_inputSavedStarGiftUser, new jp2((Object) z41Var, i, (Object) context5, (Object) trbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = ig3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        fnbVar6.o(xd6.L0(2131744859), i, n4, new m1b(nx0VarArr2, n4, (byte) 5));
                        nx0VarArr3 = nx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        trbVar3 = trbVar;
                        fnbVar2 = fnbVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        fnbVar3 = fnbVar2;
                    } else {
                        nx0VarArr3 = nx0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        trbVar3 = trbVar;
                        fnbVar3 = fnbVar6;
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
                            String L03 = xd6.L0(2131750143);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750144;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            fnbVar6.j(L03, sb.toString(), new o69((Object) context6, i, (Object) str, (byte) 15));
                        }
                        final long e = wec.h(i).e();
                        long n5 = ig3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    fnbVar6.e(xd6.L0(starsTransaction6.refund ? 2131744871 : 2131744873), xd6.L0(2131744876));
                                } else {
                                    fnbVar6.e(xd6.L0(starsTransaction6.refund ? 2131744873 : 2131744871), xd6.L0(2131744876));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                fnbVar6.e(xd6.L0(2131744872), xd6.L0(2131744876));
                                j4 = e;
                                n5 = j4;
                            } else {
                                fnbVar6.e(xd6.L0(2131744870), xd6.L0(2131744876));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            fnbVar6.e(xd6.L0(starsTransaction6.refund ? 2131744871 : 2131744875), xd6.L0(2131744876));
                            j4 = n5;
                            n5 = e;
                        } else {
                            fnbVar6.e(xd6.L0(starsTransaction6.refund ? 2131744874 : 2131744871), xd6.L0(2131744876));
                            j4 = e;
                        }
                        int i13 = (n5 > e ? 1 : (n5 == e ? 0 : -1));
                        if (i13 != 0) {
                            nx0VarArr6 = nx0VarArr2;
                            final byte b8 = 0;
                            trbVar3 = trbVar;
                            fnbVar5 = fnbVar6;
                            viewGroup = linearLayout;
                            i9 = i13;
                            final long j6 = n5;
                            j5 = e;
                            fnbVar5.o(xd6.L0(i8), i, j6, new Runnable() { // from class: r1b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b9 = b8;
                                    long j7 = e;
                                    long j8 = j6;
                                    nx0[] nx0VarArr9 = nx0VarArr6;
                                    switch (b9) {
                                        case 0:
                                            nx0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = uv6.k(j8, "user_id");
                                                if (j8 == j7) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            nx0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = uv6.k(j8, "user_id");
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
                            trbVar3 = trbVar;
                            fnbVar5 = fnbVar6;
                            viewGroup = linearLayout;
                            nx0VarArr6 = nx0VarArr2;
                            i9 = i13;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j7 = j5;
                            final byte b9 = 1;
                            final long j8 = j4;
                            final nx0[] nx0VarArr9 = nx0VarArr6;
                            fnbVar5.o(xd6.L0(2131749874), i, j8, new Runnable() { // from class: r1b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    long j72 = j7;
                                    long j82 = j8;
                                    nx0[] nx0VarArr92 = nx0VarArr9;
                                    switch (b92) {
                                        case 0:
                                            nx0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = uv6.k(j82, "user_id");
                                                if (j82 == j72) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            nx0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = uv6.k(j82, "user_id");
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
                        fnb fnbVar10 = fnbVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                gn2[] gn2VarArr = new gn2[1];
                                fnbVar10.e(Z0(starsTransaction6.amount, "⭐️ " + ((Object) F0(tL_starsTonAmount)), gn2VarArr), xd6.L0(2131744599));
                                gn2 gn2Var = gn2VarArr[0];
                                if (gn2Var != null) {
                                    gn2Var.y = xrb.v0(xrb.Fi, trbVar3);
                                }
                            } else {
                                fnbVar10.e(a1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(xd6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), xd6.L0(2131744599));
                            }
                        }
                        i5 = i;
                        fnbVar3 = fnbVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        nx0VarArr3 = nx0VarArr6;
                    } else {
                        trbVar3 = trbVar;
                        viewGroup = linearLayout;
                        final nx0[] nx0VarArr10 = nx0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            fnbVar3 = fnbVar6;
                            charSequence = " ";
                            z7 = z3;
                            nx0VarArr3 = nx0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? wec.h(i).e() : j;
                            final long n6 = ig3.n(starsTransaction6.peer.peer);
                            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = xd6.L0(2131744857);
                                    Runnable l1bVar = new l1b(nx0VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (X1 == null || jfc.z(X1) || jfc.b(n6)) ? null : xd6.L0(2131750235);
                                    final byte b10 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: j1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            nx0[] nx0VarArr11 = nx0VarArr10;
                                            switch (b11) {
                                                case 0:
                                                    nx0 nx0Var4 = nx0VarArr11[0];
                                                    Objects.requireNonNull(nx0Var4);
                                                    new qz4(context6, i7, n6, null, new hl9(nx0Var4, (byte) 11)).show();
                                                    break;
                                                default:
                                                    nx0 nx0Var5 = nx0VarArr11[0];
                                                    Objects.requireNonNull(nx0Var5);
                                                    new qz4(context6, i7, n6, null, new hl9(nx0Var5, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    fnbVar4 = fnbVar6;
                                    nx0VarArr5 = nx0VarArr10;
                                    fnbVar4.n(L04, i7, n6, l1bVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    fnbVar4 = fnbVar6;
                                    nx0VarArr5 = nx0VarArr10;
                                }
                                final byte b11 = 0;
                                fnbVar4.o(xd6.L0(2131744856), i7, e2, new Runnable() { // from class: k1b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b11;
                                        int i132 = i7;
                                        nx0[] nx0VarArr92 = nx0VarArr5;
                                        switch (b52) {
                                            case 0:
                                                nx0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", wec.h(i132).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                nx0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", wec.h(i132).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                nx0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", wec.h(i132).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                nx0VarArr4 = nx0VarArr5;
                            } else {
                                long j9 = e2;
                                if (n6 != j9) {
                                    final byte b12 = 1;
                                    fnbVar6.o(xd6.L0(2131744857), i, j9, new Runnable() { // from class: k1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b12;
                                            int i132 = i;
                                            nx0[] nx0VarArr92 = nx0VarArr10;
                                            switch (b52) {
                                                case 0:
                                                    nx0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", wec.h(i132).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    nx0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", wec.h(i132).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    nx0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", wec.h(i132).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = xd6.L0(2131744856);
                                Runnable l1bVar2 = new l1b(nx0VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (X1 == null || jfc.z(X1) || jfc.b(n6)) ? null : xd6.L0(2131750235);
                                final byte b13 = 1;
                                Runnable runnable2 = new Runnable() { // from class: j1b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b112 = b13;
                                        nx0[] nx0VarArr11 = nx0VarArr10;
                                        switch (b112) {
                                            case 0:
                                                nx0 nx0Var4 = nx0VarArr11[0];
                                                Objects.requireNonNull(nx0Var4);
                                                new qz4(context, i, n6, null, new hl9(nx0Var4, (byte) 11)).show();
                                                break;
                                            default:
                                                nx0 nx0Var5 = nx0VarArr11[0];
                                                Objects.requireNonNull(nx0Var5);
                                                new qz4(context, i, n6, null, new hl9(nx0Var5, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                fnbVar4 = fnbVar6;
                                nx0VarArr4 = nx0VarArr10;
                                fnbVar4.n(L06, i, n6, l1bVar2, L07, runnable2);
                            }
                            nx0[] nx0VarArr11 = nx0VarArr4;
                            charSequence = " ";
                            nx0VarArr3 = nx0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            fnbVar3 = fnbVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = ig3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    M0 = ef7.s1(i5).M0(Long.valueOf(-n22));
                    if (M0 != null) {
                        v86 v86Var2 = new v86(context3, trbVar3);
                        z8 = z7;
                        v86Var2.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
                        v86Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = xrb.Xc;
                        vsb.X(v86Var2, i14, trbVar3);
                        vsb.G(v86Var2, i14, trbVar3);
                        v86Var2.setTextSize(1, 14.0f);
                        v86Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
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
                                int i18 = size;
                                int i19 = i15;
                                up5 up5Var = new up5(24.0f, i5, v86Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i17;
                                    c2 = mp5.i(zc4.w(hl.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i17;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? mp5.c(zc4.w(hl.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    up5Var.a(6.0f);
                                    up5Var.b.d0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(up5Var, 0, spannableString.length(), 33);
                                    spannableStringBuilder3.append((CharSequence) spannableString);
                                    spannableStringBuilder3.append(charSequence);
                                    i15 = i19 + 1;
                                } else {
                                    i15 = i19;
                                }
                                if (i15 >= 3) {
                                    break;
                                }
                                size = i18;
                                i16 = i6;
                                arrayList = arrayList2;
                            }
                        }
                        spannableStringBuilder3.append(charSequence);
                        int length = spannableStringBuilder3.length();
                        String K = gd2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            uv6.v(sb2, ef7.s1(i5).N2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        l1b l1bVar3 = new l1b(nx0VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new i2b(l1bVar3), length, spannableStringBuilder3.length(), 33);
                        v86Var2.setSingleLine(true);
                        v86Var2.setEllipsize(TextUtils.TruncateAt.END);
                        v86Var2.setText(spannableStringBuilder3);
                        v86Var2.setOnClickListener(new iwa(l1bVar3, (byte) 4));
                        fnbVar3.m(v86Var2, xd6.L0(starsTransaction3.reaction ? 2131744591 : 2131744592));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = xd6.L0(2131744597);
                            String str2 = starsTransaction3.id;
                            fnbVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new u0b(nx0VarArr3, trbVar3, (byte) 1));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            fnbVar3.e(xd6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), xd6.L0(2131744603));
                        }
                        fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xd6.L0(2131744609));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                B0(fnbVar3, i5, starGift2, trbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                fnbVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(fnbVar3, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), xd6.L0(2131744578));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            v86 v86Var3 = new v86(context4, trbVar3);
                            vsb.X(v86Var3, xrb.z6, trbVar3);
                            vsb.G(v86Var3, xrb.Xc, trbVar3);
                            v86Var3.setTextSize(1, 14.0f);
                            v86Var3.setText(hl.Q2(xd6.L0(2131744575), new zf1(context4, (byte) 16)));
                            v86Var3.setGravity(17);
                            viewGroup3222.addView(v86Var3, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        d51 d51Var222 = new d51(context4, trbVar3);
                        d51Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            d51Var222.h(xd6.L0(2131744571), false);
                        } else {
                            r3 = 0;
                            d51Var222.h(xd6.L0(2131747550), false);
                        }
                        viewGroup3222.addView(d51Var222, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        nx0 nx0Var3222 = nx0Var;
                        nx0Var3222.O = viewGroup3222;
                        nx0VarArr3[r3] = nx0Var3222;
                        nx0Var3222.T0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            d51Var222.setOnClickListener(new b19(context4, starsTransaction3));
                        } else {
                            d51Var222.setOnClickListener(new g5(nx0VarArr3, (byte) 4));
                        }
                        nx0VarArr3[0].J();
                        S = LaunchActivity.S();
                        if (!hl.P1() && !hl.t1(S)) {
                            nx0VarArr3[0].Y(S);
                        }
                        nx0VarArr3[0].show();
                        return nx0VarArr3[0];
                    }
                }
                z8 = z7;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = xd6.L0(2131744597);
                    String str22 = starsTransaction3.id;
                    fnbVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new u0b(nx0VarArr3, trbVar3, (byte) 1));
                }
                if (starsTransaction3.floodskip) {
                    fnbVar3.e(xd6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), xd6.L0(2131744603));
                }
                fnbVar3.e(xd6.Z(2131742333, xd6.D0().r0().format(new Date(starsTransaction3.date * 1000)), xd6.D0().o0().format(new Date(starsTransaction3.date * 1000))), xd6.L0(2131744609));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(fnbVar3, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                d51 d51Var2222 = new d51(context4, trbVar3);
                d51Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(d51Var2222, rwe.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                nx0 nx0Var32222 = nx0Var;
                nx0Var32222.O = viewGroup32222;
                nx0VarArr3[r3] = nx0Var32222;
                nx0Var32222.T0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                nx0VarArr3[0].J();
                S = LaunchActivity.S();
                if (!hl.P1()) {
                    nx0VarArr3[0].Y(S);
                }
                nx0VarArr3[0].show();
                return nx0VarArr3[0];
            }
        }
        nx0Var = nx0Var2;
        nx0VarArr = nx0VarArr7;
        z2 = z10;
        final de0 de0Var2 = new de0(context);
        if (starsTransaction.premium_gift) {
            f1(de0Var2, de0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            i11.addView(de0Var2, rwe.t(lq7.p2, lq7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            jn2 a2 = zca.a(100, "search");
            int M3 = hl.M(40.0f);
            int M4 = hl.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            de0Var2.setImageDrawable(a2);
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
                    trbVar2 = trbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        g1(de0Var2, de0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        c1(de0Var2, de0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(de0Var2, rwe.t(lq7.p2, lq7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = i11;
                    z5 = z;
                    j2 = j;
                    trbVar2 = trbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            de0Var2.setRoundRadius(hl.M(50.0f));
                            z4 = z12;
                            de0Var2.q(mp5.p(y1d.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            de0Var2.setRoundRadius(hl.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                rb0 rb0Var = new rb0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = ef7.s1(i2).X1(Long.valueOf(j3));
                                    rb0Var.n(X12);
                                    de0Var2.g(X12, rb0Var);
                                } else {
                                    TLRPC.Chat M02 = ef7.s1(i2).M0(Long.valueOf(-j3));
                                    rb0Var.l(M02);
                                    de0Var2.g(M02, rb0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = ig3.n(peer);
                            rb0 rb0Var2 = new rb0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(de0Var2, rwe.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        jn2 a3 = zca.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = hl.M(40.0f);
                        int M6 = hl.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        de0Var2.setImageDrawable(a3);
                    }
                } else {
                    de0Var2.setRoundRadius(hl.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = mp5.i(zc4.w(hl.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = mp5.c(zc4.w(hl.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        mp5Var = null;
                        de0Var2.k(mp5Var, "100_100", null, null, null, 0);
                        i11.addView(de0Var2, rwe.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: n1b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : ig3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i20 = 0; i20 < starsTransaction7.extended_media.size(); i20++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i20);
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
                                    arrayList3.add(new a77(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), trbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new g2b(de0Var2, i11, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        trbVar2 = trbVar;
                        i2 = i;
                        linearLayout = i11;
                        j2 = j;
                        de0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    mp5Var = c;
                    de0Var2.k(mp5Var, "100_100", null, null, null, 0);
                    i11.addView(de0Var2, rwe.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: n1b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : ig3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i20 = 0; i20 < starsTransaction7.extended_media.size(); i20++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i20);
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
                                arrayList3.add(new a77(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), trbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new g2b(de0Var2, i11, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    trbVar2 = trbVar;
                    i2 = i;
                    linearLayout = i11;
                    j2 = j;
                    de0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = xrb.j5;
                se4.x(textView, i3, trbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(K0(i2, z5, starsTransaction2));
                TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(hl.o());
                m.setGravity(17);
                vsb.X(m, !positive ? xrb.lk : xrb.nk, trbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(a1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", F0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    C0(spannableStringBuilder4, m, xd6.L0(2131744679));
                } else if (starsTransaction2.failed) {
                    vsb.X(m, xrb.nk, trbVar2);
                    C0(spannableStringBuilder4, m, xd6.L0(2131744759));
                } else if (starsTransaction2.pending) {
                    vsb.X(m, xrb.pk, trbVar2);
                    C0(spannableStringBuilder4, m, xd6.L0(2131744702));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, rwe.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : ef7.s1(i2).X1(Long.valueOf(ig3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : ef7.s1(i2).X1(Long.valueOf(ig3.n(starsTransaction2.received_by)));
                        boolean D = jfc.D(X13);
                        if (D) {
                            vsb.X(m, xrb.G6, trbVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(a1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(F0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        v86 v86Var4 = new v86(context2);
                        vsb.X(v86Var4, i3, trbVar2);
                        v86Var4.setTextSize(i4, 16.0f);
                        v86Var4.setGravity(17);
                        vsb.G(v86Var4, xrb.Xc, trbVar2);
                        v86Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = jfc.l(X14);
                            L0 = xd6.Z(2131754624, objArr);
                        } else {
                            L0 = xd6.L0(2131754623);
                        }
                        nx0VarArr2 = nx0VarArr;
                        v86Var4.setText(TextUtils.concat(hl.T2(L0), " ", hl.E2(hl.Q2(xd6.L0(2131749371).replace(' ', (char) 160), new q1b(context2, nx0VarArr2)), true)));
                        linearLayout.addView(v86Var4, rwe.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        nx0VarArr2 = nx0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            vsb.X(textView2, i3, trbVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, rwe.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    fnb fnbVar62 = new fnb(context2, trbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    v86 v86Var5 = new v86(context2);
                    vsb.X(v86Var5, i3, trbVar2);
                    v86Var5.setTextSize(1, 14.0f);
                    v86Var5.setGravity(17);
                    vsb.G(v86Var5, xrb.Xc, trbVar2);
                    v86Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) hl.T2(xd6.Z(2131744589, cc.I0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == wec.h(i2).e() || gd2.w(2, ef7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) hl.E2(hl.Q2(xd6.L0(2131744588).replace(' ', (char) 160), new am0(j2, i2, (byte) 3)), true));
                    }
                    v86Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(v86Var5, rwe.t(-1, -2, 17, 36, 0, 36, 4));
                    nx0VarArr2 = nx0VarArr;
                    fnb fnbVar622 = new fnb(context2, trbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                de0Var2.setImageDrawable(new gya(de0Var2, starsTransaction.stargift, 94, 0.44f));
                i11.addView(de0Var2, rwe.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                e1(de0Var2.getImageReceiver(), starsTransaction.stargift, lq7.p2);
                i11.addView(de0Var2, rwe.t(lq7.p2, lq7.p2, 17, 0, -8, 0, 10));
            }
        }
        trbVar2 = trbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = i11;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = xrb.j5;
        se4.x(textView3, i3, trbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(K0(i2, z5, starsTransaction2));
        TextView m2 = tn8.m(linearLayout, textView3, rwe.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(hl.o());
        m2.setGravity(17);
        vsb.X(m2, !positive ? xrb.lk : xrb.nk, trbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(a1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", F0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, rwe.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        nx0VarArr2 = nx0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            vsb.X(textView22, i3, trbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, rwe.t(-1, -2, 17, 36, 0, 36, 4));
        }
        fnb fnbVar6222 = new fnb(context2, trbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, trb trbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, trbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, trb trbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ef7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        k1(context, false, 0L, i, starsTransaction, trbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        qhc c;
        if (z && (charSequence instanceof Spanned)) {
            for (gn2 gn2Var : (gn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gn2.class)) {
                Drawable drawable = gn2Var.c;
                if (drawable != null && !(drawable instanceof qhc) && (c = qhc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(gn2Var.c.getBounds());
                    gn2Var.c = c;
                    gn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void D0() {
        q1();
        ra9 ra9Var = this.c;
        if (ra9Var == null || this.V == null || ra9Var.getLayoutParams() == null) {
            return;
        }
        int y = b00.y(48.0f, this.c0, -hl.M(8.0f));
        int y2 = b00.y(48.0f, this.d0, -hl.M(8.0f));
        hl.w3(this.c, 0, y, 0, y2);
        ra9 ra9Var2 = this.c;
        int i = -y;
        ra9Var2.setPadding(ra9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void E0(ArrayList arrayList, jdc jdcVar) {
        ra9 ra9Var;
        n1("FILL_BEFORE");
        poa poaVar = this.V;
        boolean z = poaVar != null && poaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        e1b v = e1b.v(this.currentAccount, false);
        tb tbVar = (tb) super.n0(getParentActivity());
        acc accVar = new acc(-2);
        accVar.c = tbVar;
        arrayList.add(accVar);
        arrayList.add(acc.k(this.j0));
        d51 d51Var = this.s0;
        if (d51Var != null) {
            d51Var.setVisibility(getMessagesController().l4.F2.f ? 0 : 8);
        }
        arrayList.add(acc.C(null));
        if (getMessagesController().l4.L2.f) {
            arrayList.add(yb.i(-4, getThemedColor(xrb.lk), n92.a0(xd6.M0(2131743413, null)), xd6.M0(2131743414, null)));
            arrayList.add(acc.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            dp1.o(2131744852, null, arrayList);
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = z2b.b;
                acc K = acc.K(z2b.class);
                K.H = starsSubscription;
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(acc.q(arrayList.size(), 33));
            } else if (!v.y) {
                acc c = acc.c(-3, R.drawable.arrow_more, xd6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(acc.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(acc.n(this.W, -2));
            if (z && (ra9Var = this.c) != null) {
                ra9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(acc.m(this.h0));
        }
        n1("FILL_AFTER");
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
    public final void L0(int i) {
        acc G;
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
        final j2b j2bVar;
        final nx0[] nx0VarArr;
        final int i5;
        ?? r5;
        e S;
        wb wbVar = this.v0;
        if (wbVar == null || (G = wbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            e1b.v(this.currentAccount, false).r();
            ty4.g1(true, pj0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            e1b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new pg1(getUserConfig().e()));
                return;
            }
        }
        if (G.H(u2b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                e1b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new sc7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.H(z2b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            trb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            nx0 i8 = tn8.i(parentActivity, false, 1, resourceProvider);
            nx0[] nx0VarArr2 = new nx0[1];
            LinearLayout l = se4.l(parentActivity, 1);
            l.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, rwe.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            j2b j2bVar2 = new j2b(zArr3, nx0VarArr2);
            lq7.f(i7).a(j2bVar2, lq7.B3);
            long n = ig3.n(starsSubscription.peer);
            de0 de0Var = new de0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = ef7.s1(i7).X1(Long.valueOf(n));
                String r = jfc.r(X1);
                boolean v = jfc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = ef7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                de0Var.setRoundRadius(hl.M(21.0f));
                zArr2 = zArr;
                de0Var.q(mp5.p(y1d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                de0Var.setRoundRadius(hl.M(50.0f));
                rb0 rb0Var = new rb0((trb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = ef7.s1(i7).M0(Long.valueOf(-n));
                    rb0Var.p(M02);
                    de0Var.g(M02, rb0Var);
                    frameLayout.addView(de0Var, rwe.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    vsb.x(frameLayout, drawable, xrb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, rwe.e(28, 28, 17));
                        imageView.setTranslationX(hl.M(34.0f));
                        imageView.setTranslationY(hl.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, rwe.e(28, 28, 17));
                        imageView2.setTranslationX(hl.M(34.0f));
                        imageView2.setTranslationY(hl.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    se4.x(textView, xrb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(xd6.M0(2131744620, null));
                    }
                    l.addView(textView, rwe.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    vsb.X(textView2, xrb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(a1(false, xd6.a0(null, null, 2131744632, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(a1(false, xd6.a0(null, null, 2131744632, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, rwe.t(-1, -2, 17, 20, 0, 20, 4));
                    fnb fnbVar = new fnb(parentActivity, resourceProvider);
                    v86 v86Var = new v86(parentActivity, resourceProvider);
                    v86Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
                    v86Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = xrb.Xc;
                    vsb.X(v86Var, i10, resourceProvider);
                    vsb.G(v86Var, i10, resourceProvider);
                    v86Var.setTextSize(1, 14.0f);
                    v86Var.setSingleLine(true);
                    v86Var.setDisablePaddingsOffsetY(true);
                    gc0 gc0Var = new gc0(24.0f, i7, v86Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = ef7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || jfc.z(X12);
                        str4 = jfc.r(X12);
                        gc0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = ef7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        gc0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new k2b(nx0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    v86Var.setText(spannableStringBuilder);
                    if (!z3) {
                        fnbVar.m(v86Var, xd6.M0(i2 < 0 ? 2131744644 : z ? 2131744654 : 2131744659, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        fnbVar.g(xd6.M0(z ? 2131744652 : 2131744657, null), starsSubscription.title, null, null);
                    }
                    fnbVar.g(xd6.M0(2131744625, str3), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), xd6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744618;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744619 : 2131744617;
                    }
                    fnbVar.g(xd6.M0(i4, null), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), xd6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(fnbVar, rwe.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    v86 v86Var2 = new v86(activity2, resourceProvider);
                    int i11 = xrb.z6;
                    vsb.X(v86Var2, i11, resourceProvider);
                    vsb.G(v86Var2, i10, resourceProvider);
                    v86Var2.setTextSize(1, 14.0f);
                    v86Var2.setText(hl.O2(xd6.M0(2131744575, null), -1, 0, new m9(activity2, (byte) 5), null));
                    v86Var2.setGravity(17);
                    l.addView(v86Var2, rwe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        j2bVar = j2bVar2;
                        nx0VarArr = nx0VarArr2;
                        i5 = i7;
                        v86 v86Var3 = new v86(activity2, resourceProvider);
                        vsb.X(v86Var3, i11, resourceProvider);
                        vsb.G(v86Var3, i10, resourceProvider);
                        v86Var3.setTextSize(1, 14.0f);
                        v86Var3.setText(xd6.a0(null, null, 2131744634, xd6.u(starsSubscription.until_date, false)));
                        v86Var3.setSingleLine(false);
                        v86Var3.setMaxLines(4);
                        v86Var3.setGravity(17);
                        l.addView(v86Var3, rwe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            d51 d51Var = new d51(resourceProvider, activity2, true);
                            d51Var.setRoundRadius(24);
                            r5 = 0;
                            d51Var.i(xd6.M0(2131744660, null), false, true);
                            l.addView(d51Var, rwe.o(-1, 48));
                            d51Var.setOnClickListener(new x63(d51Var, starsSubscription, i5, nx0VarArr, resourceProvider, zArr2, activity2));
                            i8.O = l;
                            nx0VarArr[r5] = i8;
                            i8.T0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y1b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    lq7.f(i5).n(j2bVar, lq7.B3);
                                }
                            });
                            nx0VarArr[r5].J();
                            S = LaunchActivity.S();
                            if (!hl.P1() && !hl.t1(S)) {
                                nx0VarArr[r5].Y(S);
                            }
                            nx0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        v86 v86Var4 = new v86(activity2, resourceProvider);
                        vsb.X(v86Var4, i11, resourceProvider);
                        vsb.G(v86Var4, i10, resourceProvider);
                        v86Var4.setTextSize(1, 14.0f);
                        v86Var4.setText(xd6.a0(null, null, z2 ? 2131744655 : 2131744630, xd6.u(starsSubscription.until_date, false)));
                        v86Var4.setSingleLine(false);
                        v86Var4.setMaxLines(4);
                        v86Var4.setGravity(17);
                        l.addView(v86Var4, rwe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        d51 d51Var2 = new d51(resourceProvider, activity2, true);
                        d51Var2.i(xd6.M0(z2 ? 2131744656 : 2131744631, null), false, true);
                        l.addView(d51Var2, rwe.o(-1, 48));
                        j2bVar = j2bVar2;
                        nx0VarArr = nx0VarArr2;
                        w1b w1bVar = new w1b(d51Var2, i7, starsSubscription, nx0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        d51Var2.setOnClickListener(w1bVar);
                    } else {
                        j2bVar = j2bVar2;
                        nx0VarArr = nx0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            v86 v86Var5 = new v86(activity2, resourceProvider);
                            vsb.X(v86Var5, xrb.nk, resourceProvider);
                            vsb.G(v86Var5, i10, resourceProvider);
                            v86Var5.setTextSize(1, 14.0f);
                            v86Var5.setText(xd6.M0(z ? 2131744653 : 2131744658, null));
                            v86Var5.setSingleLine(false);
                            v86Var5.setMaxLines(4);
                            v86Var5.setGravity(17);
                            l.addView(v86Var5, rwe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            v86 v86Var6 = new v86(activity2, resourceProvider);
                            vsb.X(v86Var6, xrb.nk, resourceProvider);
                            vsb.G(v86Var6, i10, resourceProvider);
                            v86Var6.setTextSize(1, 14.0f);
                            v86Var6.setText(xd6.M0(2131744647, null));
                            v86Var6.setSingleLine(false);
                            v86Var6.setMaxLines(4);
                            v86Var6.setGravity(17);
                            l.addView(v86Var6, rwe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                d51 d51Var3 = new d51(resourceProvider, activity2, true);
                                d51Var3.i(xd6.M0(2131744629, null), false, true);
                                l.addView(d51Var3, rwe.o(-1, 48));
                                d51Var3.setOnClickListener(new be(d51Var3, starsSubscription, i5, nx0VarArr, chat4, str2));
                            }
                        } else {
                            v86 v86Var7 = new v86(activity2, resourceProvider);
                            vsb.X(v86Var7, i11, resourceProvider);
                            vsb.G(v86Var7, i10, resourceProvider);
                            v86Var7.setTextSize(1, 14.0f);
                            v86Var7.setText(xd6.a0(null, null, 2131744650, xd6.u(starsSubscription.until_date, false)));
                            v86Var7.setSingleLine(false);
                            v86Var7.setMaxLines(4);
                            v86Var7.setGravity(17);
                            l.addView(v86Var7, rwe.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final d51 d51Var4 = new d51(resourceProvider, activity2, false);
                            d51Var4.i(xd6.M0(2131744651, null), false, true);
                            d51Var4.setTextColorKey(xrb.nk);
                            l.addView(d51Var4, rwe.o(-1, 48));
                            d51Var4.setOnClickListener(new View.OnClickListener() { // from class: x1b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final d51 d51Var5 = d51Var4;
                                    if (d51Var5.R) {
                                        return;
                                    }
                                    d51Var5.setLoading(true);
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
                                    final nx0[] nx0VarArr3 = nx0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: c2b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            hl.d3(new ms9(i12, d51Var5, tLObject, starsSubscription2, z4, z5, nx0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.O = l;
                    nx0VarArr[r5] = i8;
                    i8.T0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y1b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            lq7.f(i5).n(j2bVar, lq7.B3);
                        }
                    });
                    nx0VarArr[r5].J();
                    S = LaunchActivity.S();
                    if (!hl.P1()) {
                        nx0VarArr[r5].Y(S);
                    }
                    nx0VarArr[r5].show();
                }
                TLRPC.User X13 = ef7.s1(i7).X1(Long.valueOf(n));
                rb0Var.q(X13);
                de0Var.g(X13, rb0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(de0Var, rwe.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            vsb.x(frameLayout, drawable3, xrb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            se4.x(textView3, xrb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, rwe.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            vsb.X(textView22, xrb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, rwe.t(-1, -2, 17, 20, 0, 20, 4));
            fnb fnbVar2 = new fnb(parentActivity, resourceProvider);
            v86 v86Var8 = new v86(parentActivity, resourceProvider);
            v86Var8.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
            v86Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = xrb.Xc;
            vsb.X(v86Var8, i102, resourceProvider);
            vsb.G(v86Var8, i102, resourceProvider);
            v86Var8.setTextSize(1, 14.0f);
            v86Var8.setSingleLine(true);
            v86Var8.setDisablePaddingsOffsetY(true);
            gc0 gc0Var2 = new gc0(24.0f, i7, v86Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(gc0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new k2b(nx0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            v86Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            fnbVar2.g(xd6.M0(2131744625, str3), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), xd6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744618;
            fnbVar2.g(xd6.M0(i4, null), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), xd6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(fnbVar2, rwe.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            v86 v86Var22 = new v86(activity22, resourceProvider);
            int i112 = xrb.z6;
            vsb.X(v86Var22, i112, resourceProvider);
            vsb.G(v86Var22, i102, resourceProvider);
            v86Var22.setTextSize(1, 14.0f);
            v86Var22.setText(hl.O2(xd6.M0(2131744575, null), -1, 0, new m9(activity22, (byte) 5), null));
            v86Var22.setGravity(17);
            l.addView(v86Var22, rwe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.O = l;
            nx0VarArr[r5] = i8;
            i8.T0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: y1b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    lq7.f(i5).n(j2bVar, lq7.B3);
                }
            });
            nx0VarArr[r5].J();
            S = LaunchActivity.S();
            if (!hl.P1()) {
            }
            nx0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void M0(Context context) {
        if (ef7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new y2b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        new y2b(context, this.resourceProvider).show();
    }

    public final void O0() {
        e1b.v(this.currentAccount, false).r();
        ty4.g1(true, pj0.a(this.currentAccount).b());
    }

    public final void P0(acc accVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                e31.b0(this).I(R.raw.stars_topup, xd6.M0(2131744808, null), hl.T2(xd6.G((int) accVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                e1b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                e31.b0(this).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
            }
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = hl.M(238.0f);
        poa poaVar = new poa(context);
        this.V = poaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        poaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zm5 zm5Var = this.parentLayout;
            this.c0 = (zm5Var == null || !((ActionBarLayout) zm5Var).T0) ? hl.m : 0;
            this.d0 = hl.n;
        }
        this.V.setGeometry(new es8(this, (byte) 19));
        this.V.A(-b00.y(48.0f, this.c0, -hl.M(8.0f)), -b00.y(48.0f, this.d0, -hl.M(8.0f)));
        poa poaVar2 = this.V;
        poaVar2.getClass();
        this.W = new eu8((byte) 8, context, poaVar2);
        this.U = new g3b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new eu8((byte) 10, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new e2b(d35Var, b), (byte) 9);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        poa poaVar3 = this.V;
        poaVar3.addView(this.X, poaVar3.indexOfChild(view), rwe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        i1b i1bVar = new i1b(this, b);
        v43 v43Var = v43.h;
        fm0 fm0Var = new fm0(0, i1bVar, v43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new i1b(this, c3 == true ? 1 : 0), v43Var, 380L, false);
        this.a0 = new fm0(2, new i1b(this, (byte) 2), v43Var, 380L, false);
        fm0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.y(), false);
        this.Z.a(this.V.f0, false);
        byte b2 = 27;
        this.c.j(new jc8(this, b2));
        q1();
        jl0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(cyd.l(this.resourceProvider));
        c4.r(hl.M(9.66f));
        c4.s(hl.M(18.0f));
        view.setBackground(c4);
        zm5 zm5Var2 = this.parentLayout;
        if (zm5Var2 != null && ((ActionBarLayout) zm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 2);
        this.T = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, rwe.d(lq7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        i0(xd6.M0(2131743860, null), hl.E2(hl.O2(xd6.M0(2131743857, null), -1, 0, new zf1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43Var);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setOnItemClickListener(new h79(this, (byte) 11));
        uk4 uk4Var = new uk4(getParentActivity());
        this.i0 = uk4Var;
        this.s.addView(uk4Var, rwe.c(-1.0f, -1));
        e1b v = e1b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hl.M(24.0f), 0, hl.M(10.0f));
        in inVar = new in(getParentActivity(), false, true, false);
        this.l0 = inVar;
        inVar.setTypeface(hl.o());
        this.l0.setTextSize(hl.M(32.0f));
        this.l0.setGravity(17);
        vsb.U(this.l0, xrb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        up5 up5Var = new up5(42.0f, this.currentAccount, this.l0);
        p59 p59Var = new p59(R.raw.star_reaction, hl.M(42.0f), hl.M(42.0f));
        ImageReceiver imageReceiver = up5Var.b;
        imageReceiver.g0(p59Var);
        imageReceiver.M(2);
        up5Var.f = false;
        up5Var.h = -hl.M(3.0f);
        this.k0.setSpan(up5Var, 0, 1, 33);
        this.j0.addView(this.l0, rwe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(xd6.M0(2131742340, null));
        vsb.X(this.m0, xrb.z6, this.resourceProvider);
        this.j0.addView(this.m0, rwe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        i46 i46Var = new i46(b2, getParentActivity(), this);
        this.o0 = i46Var;
        frameLayout2.addView(i46Var);
        d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
        this.p0 = d51Var;
        d51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: p1b
            public final /* synthetic */ h3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                h3b h3bVar = this.b;
                switch (b3) {
                    case 0:
                        h3bVar.M0(context2);
                        break;
                    default:
                        h3bVar.N0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, rwe.e(-1, 48, lq7.D1));
        lsb lsbVar = new lsb((byte) 19, getParentActivity(), this);
        this.q0 = lsbVar;
        frameLayout2.addView(lsbVar);
        d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
        this.r0 = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new gn2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        d51 d51Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        d51Var3.setOnClickListener(new View.OnClickListener(this) { // from class: p1b
            public final /* synthetic */ h3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                h3b h3bVar = this.b;
                switch (b3) {
                    case 0:
                        h3bVar.M0(context2);
                        break;
                    default:
                        h3bVar.N0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, rwe.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d51 d51Var4 = new d51(this.resourceProvider, getParentActivity(), true);
        this.n0 = d51Var4;
        d51Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new gn2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: u1b
            public final /* synthetic */ h3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                h3b h3bVar = this.b;
                switch (b3) {
                    case 0:
                        h3bVar.presentFragment(new at0(0, h3bVar.getUserConfig().e()));
                        break;
                    default:
                        h3bVar.O0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, rwe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, rwe.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d51 d51Var5 = new d51(this.resourceProvider, getParentActivity(), false);
        this.s0 = d51Var5;
        d51Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new gn2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) xd6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        d51 d51Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        d51Var6.setOnClickListener(new View.OnClickListener(this) { // from class: u1b
            public final /* synthetic */ h3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                h3b h3bVar = this.b;
                switch (b3) {
                    case 0:
                        h3bVar.presentFragment(new at0(0, h3bVar.getUserConfig().e()));
                        break;
                    default:
                        h3bVar.O0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, rwe.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        o1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        kt0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        p1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.w3;
        int i4 = lq7.B3;
        int i5 = lq7.A3;
        if (i == i5 || i == i4 || i == i3) {
            n1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            t0();
            wb wbVar = this.v0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            g0();
            return;
        }
        if (i == i5) {
            e1b v = e1b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                t0();
                wb wbVar2 = this.v0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                g0();
                return;
            }
            return;
        }
        if (i == i4) {
            wb wbVar3 = this.v0;
            if (wbVar3 != null) {
                wbVar3.O(true);
                return;
            }
            return;
        }
        if (i == lq7.z3) {
            o1();
        } else if (i == lq7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override // e35
    public final void g0() {
        poa poaVar;
        n1("RESTORE_BEFORE");
        super.g0();
        if (this.f0 && (poaVar = this.V) != null && this.b0 != -1) {
            poaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override // e35
    public final void h0() {
        this.s.addView(this.V, rwe.c(-1.0f, -1));
        this.V.v(this.c, new i1b(this, (byte) 3));
        poa poaVar = this.V;
        g3b g3bVar = this.U;
        poaVar.y(g3bVar, g3bVar.b, new qja((byte) 11));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        poa poaVar = this.V;
        return poaVar == null || motionEvent == null || poaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // e35
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new wl8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // e35
    public final e76 k0(Context context) {
        poa poaVar = this.V;
        poaVar.getClass();
        return new yf2((Object) poaVar, (byte) 5);
    }

    @Override // e35
    public final zya l0() {
        return new o2b(getParentActivity(), 75, 1);
    }

    @Override // e35
    public final View n0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        if (this.V != null) {
            StringBuilder p = tn8.p("Stars event=", str, " row=");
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
            eu8 eu8Var = this.W;
            p.append((eu8Var == null || eu8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            eu8 eu8Var2 = this.W;
            p.append(eu8Var2 == null ? 0 : eu8Var2.getTop());
            p.append(" boundaryHeight=");
            eu8 eu8Var3 = this.W;
            p.append(eu8Var3 != null ? eu8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            poa poaVar = this.V;
            if (poaVar.a) {
                poaVar.b = Math.max(poaVar.b, 30);
                poaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void o1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        e1b v = e1b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) G0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(xd6.M0(v.m().amount > 0 ? 2131744799 : 2131744800, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.w3);
        lq7.f(this.currentAccount).b(this, lq7.z3);
        lq7.f(this.currentAccount).b(this, lq7.A3);
        lq7.f(this.currentAccount).b(this, lq7.B3);
        lq7.f(this.currentAccount).b(this, lq7.D3);
        e1b.v(this.currentAccount, false).Q(true);
        e1b.v(this.currentAccount, false).P();
        e1b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ra9 ra9Var = this.c;
        if (ra9Var != null) {
            ra9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.w3);
        lq7.f(this.currentAccount).n(this, lq7.z3);
        lq7.f(this.currentAccount).n(this, lq7.A3);
        lq7.f(this.currentAccount).n(this, lq7.B3);
        lq7.f(this.currentAccount).n(this, lq7.D3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        D0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // e35
    public final float p0() {
        ra9 ra9Var = this.c;
        if (ra9Var == null) {
            return 0.0f;
        }
        return ra9Var.getY();
    }

    public final void p1(final boolean z, boolean z2) {
        this.u0 = z;
        i46 i46Var = this.o0;
        if (z2) {
            i46Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: b2b
                public final /* synthetic */ h3b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    h3b h3bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                h3bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                h3bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: b2b
                public final /* synthetic */ h3b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    h3b h3bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                h3bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                h3bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        i46Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // e35
    public final View q0() {
        return this.V;
    }

    public final void q1() {
        if (this.X == null) {
            return;
        }
        int M = hl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        r1();
    }

    @Override // e35
    public final void r0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var == null || fm0Var.f == z) {
            return;
        }
        fm0Var.a(z, true);
    }

    public final void r1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.Y;
        float f = fm0Var == null ? 0.0f : fm0Var.e;
        fm0 fm0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fm0Var2 != null ? fm0Var2.e : 0.0f)) * hl.M(44.0f)));
    }

    @Override // e35
    public final void t0() {
        n1("SAVE_BEFORE");
        super.t0();
        poa poaVar = this.V;
        this.f0 = poaVar != null && poaVar.f0;
        ra9 ra9Var = this.c;
        if (ra9Var != null && this.Q >= 0) {
            this.R -= ra9Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
