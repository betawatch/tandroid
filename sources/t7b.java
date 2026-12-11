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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t7b extends p65 implements nu7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public rw4 T;
    public s7b U;
    public vsa V;
    public ly8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ly8 h0;
    public an4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public TextView m0;
    public l61 n0;
    public u76 o0;
    public l61 p0;
    public xwb q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public yb v0;
    public int b0 = -1;
    public final jia g0 = new jia(this, 24);

    public t7b() {
        this.N = true;
    }

    public static void D0(qrb qrbVar, int i, TL_stars.StarGift starGift, ewb ewbVar) {
        TextView textView = (TextView) ((nrb) qrbVar.g(jh6.M0(2131750255, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        sg6 sg6Var = new sg6(textView, am.M(90.0f), 0, ewbVar);
        sg6Var.a(jwb.r1(0.21f, textView.getPaint().getColor()), jwb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(sg6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? jh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : jh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? jh6.H(',', "Gift2Availability2ValueNone", i3) : jh6.K("Gift2Availability4Value", i2, ',', jh6.E(i3, ',')));
                return;
            }
        }
        final o5b v = o5b.v(i, false);
        final long j = starGift.id;
        final ox9 ox9Var = new ox9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final nu7[] nu7VarArr = new nu7[1];
        nu7VarArr[0] = new nu7() { // from class: a5b
            @Override // nu7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                o5b o5bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = ru7.I3) || (G = (o5bVar = o5b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                ru7.f(o5bVar.a).n(nu7VarArr[0], i6);
                ox9Var.a(G);
            }
        };
        int i4 = v.a;
        ru7 f = ru7.f(i4);
        nu7 nu7Var = nu7VarArr[0];
        int i5 = ru7.I3;
        f.a(nu7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            ru7.f(i4).n(nu7VarArr[0], i5);
            ox9Var.a(G);
        }
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new w6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(jh6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(jh6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(jh6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(jh6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + am.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(jh6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) jh6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(jh6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131744660, null));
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
        return (j < 0 ? "-" : "").concat(jh6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return jh6.M0(2131744508, null);
        }
        if (starsTransaction.posts_search) {
            return jh6.M0(2131744512, null);
        }
        if (starsTransaction.premium_gift) {
            return jh6.M0(2131744511, null);
        }
        if (starsTransaction.phonegroup_message) {
            return jh6.M0(starsTransaction.reaction ? 2131744520 : 2131744521, null);
        }
        if (starsTransaction.paid_message) {
            return jh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return jh6.M0(2131744535, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return jh6.M0(2131744780, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return jh6.a0(null, null, 2131744737, ec.K0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return jh6.M0(2131749871, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return jh6.M0(z3 ? 2131749870 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749867 : 2131749868 : 2131749869, null);
            }
            return jh6.M0(z3 ? 2131749873 : starsAmount.amount > 0 ? 2131749872 : starsTransaction.stargift_upgrade ? 2131749864 : 2131749865, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return jh6.M0(2131744739, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return jh6.M0(2131744669, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return jh6.M0(rjc.D(li7.s1(i).X1(Long.valueOf(fi3.n(starsTransaction.sent_by)))) ? 2131744677 : 2131744678, null);
            }
            return jh6.M0(2131744678, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = fi3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = djc.t0;
            if (n >= 0) {
                return rjc.r(li7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = li7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? jh6.M0(2131744537, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? jh6.M0(2131744538, null) : jh6.M0(2131744499, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744527;
                return jh6.M0(i2, null);
            }
        }
        i2 = 2131744497;
        return jh6.M0(i2, null);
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
        wo2 wo2Var = new wo2(R.drawable.diamond, 0);
        wo2Var.d = false;
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "💎", "💎️");
        am.L2(spannableStringBuilder, "💎", "💎 ");
        am.L2(spannableStringBuilder, spannableString, "💎");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Z0(false, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Z0(z, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr, float f2, float f3) {
        wo2 wo2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            wo2Var = new wo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (wo2VarArr != null) {
                wo2VarArr[0] = wo2Var;
            }
        }
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        if (z) {
            wo2Var.d = false;
            float f4 = f * 0.2f;
            wo2Var.I = f4;
            wo2Var.J = f4;
        } else {
            wo2Var.I = f;
            wo2Var.J = f;
        }
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "⭐", "⭐️");
        am.L2(spannableStringBuilder, "⭐", "⭐ ");
        am.L2(spannableStringBuilder, spannableString, "⭐");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, wo2[] wo2VarArr) {
        wo2 wo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            wo2Var = new wo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            wo2Var.I = f;
            wo2Var.J = f;
        }
        if (z) {
            wo2Var.d = false;
        }
        if (wo2VarArr != null) {
            wo2VarArr[0] = wo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "⭐", "⭐️");
        am.L2(spannableStringBuilder, "⭐", "⭐ ");
        am.L2(spannableStringBuilder, spannableString, "⭐");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, wo2[] wo2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, wo2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder c1(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        int i;
        String str;
        wo2 wo2Var;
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
        if (wo2VarArr != null) {
            wo2Var = wo2VarArr[0];
            if (wo2Var == null) {
                if (wo2VarArr.length > 0) {
                    wo2Var = new wo2(i, 0);
                    wo2VarArr[0] = wo2Var;
                }
            }
            wo2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            wo2Var.I = f;
            wo2Var.J = f;
            spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
            am.L2(spannableStringBuilder, "⭐", "⭐️");
            am.L2(spannableStringBuilder, "⭐", "⭐ ");
            am.L2(spannableStringBuilder, spannableString, "⭐");
            am.L2(spannableStringBuilder, "XTR", "XTR ");
            am.L2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        wo2Var = new wo2(i, 0);
        wo2Var.d = false;
        if (z) {
        }
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "⭐", "⭐️");
        am.L2(spannableStringBuilder, "⭐", "⭐ ");
        am.L2(spannableStringBuilder, spannableString, "⭐");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static k6b d1(lf0 lf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final mm3 mm3Var = new mm3(z, i, str, imageReceiver, new boolean[1]);
        mm3Var.run();
        final byte b2 = 0;
        return new k6b(ru7.f(i).h(lf0Var, z ? ru7.a3 : ru7.Z2, new xkc() { // from class: j6b
            @Override // xkc
            public final void a(Object obj) {
                byte b3 = b2;
                mm3 mm3Var2 = mm3Var;
                switch (b3) {
                    case 0:
                        mm3Var2.run();
                        break;
                    default:
                        mm3Var2.run();
                        break;
                }
            }
        }), ru7.f(i).h(lf0Var, ru7.A0, new xkc() { // from class: j6b
            @Override // xkc
            public final void a(Object obj) {
                byte b3 = b;
                mm3 mm3Var2 = mm3Var;
                switch (b3) {
                    case 0:
                        mm3Var2.run();
                        break;
                    default:
                        mm3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void e1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        d1(lf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void f1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = gf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(vs5.b(document), ah4.m(i, i, "_"), vs5.c(x, document), ah4.m(i, i, "_"), ur3.d(document.thumbs, jwb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void g1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        f1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static k6b h1(lf0 lf0Var, ImageReceiver imageReceiver, int i) {
        return d1(lf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void i1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        d1(lf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, ewb ewbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(0, am.M(20.0f), 0, am.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, b1f.t(-1, ru7.f2, 7, 0, 0, 0, 10));
        z6b z6bVar = new z6b(context, 70, 0);
        frameLayout.addView(z6bVar, b1f.c(-1.0f, -1));
        rw4 rw4Var = new rw4(context, 1, 2);
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        rw4Var.setStarParticlesView(z6bVar);
        frameLayout.addView(rw4Var, b1f.d(ru7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        rw4Var.setPaused(false);
        TextView textView = new TextView(context);
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(jh6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = zr8.m(j2, textView, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(jwb.b0(am.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(am.M(4.0f), 0, am.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(am.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(jh6.H(' ', "BoostingBoostsCount", i3)));
        wo2 wo2Var = new wo2(R.drawable.mini_boost_badge, 2);
        float M = am.M(0.66f);
        wo2Var.r = 0.0f;
        wo2Var.s = M;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, b1f.t(-2, 20, 17, 20, 4, 20, 4));
        qrb qrbVar = new qrb(context, ewbVar);
        qrbVar.o(jh6.M0(2131753614, null), i, j, new w5b(vy0VarArr, j, (byte) 6));
        qrbVar.g(jh6.M0(2131753613, null), jh6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = jh6.M0(2131753602, null);
            String M02 = jh6.M0(2131753601, null);
            i2 = 1;
            jv6 jv6Var = new jv6((Object) vy0VarArr, j, (Object) boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            qrbVar.j(M0, M02, jv6Var);
        } else {
            i2 = 1;
        }
        String M03 = jh6.M0(2131753649, null);
        String format = jh6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = jh6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        qrbVar.g(M03, jh6.a0(null, null, 2131742260, objArr), null, null);
        String M04 = jh6.M0(2131753594, null);
        String format3 = jh6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = jh6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        qrbVar.g(M04, jh6.a0(null, null, 2131742260, objArr2), null, null);
        j2.addView(qrbVar, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        hc6 hc6Var = new hc6(context, ewbVar);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setTextSize(i2, 14.0f);
        hc6Var.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new gh1(context, b), null));
        hc6Var.setGravity(17);
        j2.addView(hc6Var, b1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131747489, null), false, true);
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        j2.addView(l61Var, b1f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!am.R1() && !am.v1(S)) {
            vy0VarArr[0].U(S);
        }
        rw4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new jia(rw4Var, (byte) 25));
    }

    public static yba k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, qkc qkcVar, ewb ewbVar) {
        ik ikVar = ik.a;
        yba ybaVar = new yba(context, ewbVar, i, tL_starGiftUnique == null ? hk.h(li7.s1(i).n4.o.f(), ikVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(ik.b) : tL_starGiftUnique.getResellAmount(ikVar), new yn9(qkcVar, r8, (byte) 14));
        yba[] ybaVarArr = {ybaVar};
        ybaVar.show();
        return ybaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final qkc qkcVar, ewb ewbVar) {
        vy0[] vy0VarArr;
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        l61 l61Var = null;
        textView.setText(jh6.M0(2131747390, null));
        textView.setTextSize(1, 20.0f);
        int i = jwb.G6;
        hxb.X(textView, i, ewbVar);
        linearLayout.addView(textView, b1f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        r18 r18Var = new r18(context, ewbVar);
        r18Var.setForceForceUseCenter(true);
        r18Var.setText(jh6.M0(2131747391, null));
        r18Var.setLeftPadding(am.M(36.0f));
        hxb.X(editTextBoldCursor, i, ewbVar);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = am.M(16.0f);
        editTextBoldCursor.setPadding(am.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hxb.C(editTextBoldCursor, jwb.lg, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        editTextBoldCursor.setGravity(jh6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(r18Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, b1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, b1f.p(-1, -2, 1.0f, ru7.D1));
        r18Var.e(editTextBoldCursor);
        r18Var.addView(linearLayout2, b1f.e(-1, -2, 48));
        linearLayout.addView(r18Var, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        hxb.X(textView2, jwb.A6, null);
        r18Var.addView(textView2, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        hc6 hc6Var = new hc6(context, null);
        hc6Var.setText(am.G2(am.Q2(jh6.M0(2131747393, null), -1, 0, new gh1(context, (byte) 18), null), true));
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        linearLayout.addView(hc6Var, b1f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i2 = gwb.i(24, ewbVar, context, true);
        i2.i(jh6.M0(j > 0 ? 2131747389 : 2131747395, null), false, true);
        linearLayout.addView(i2, b1f.o(-1, 48));
        if (j > 0 && z) {
            l61 i3 = gwb.i(24, ewbVar, context, false);
            i3.i(jh6.M0(2131747394, null), false, false);
            linearLayout.addView(i3, b1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i3;
        }
        h.N = linearLayout;
        final vy0[] vy0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new x6b(editTextBoldCursor, r18Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c6b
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
                qkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f6b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        d6b d6bVar = new d6b(zArr, qkcVar, editTextBoldCursor, i2, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(d6bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            d6b d6bVar2 = new d6b(zArr, qkcVar, l61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            l61Var2.setOnClickListener(d6bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].F();
        vy0VarArr[0].setOnDismissListener(new qh4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        am.g3(new f6b(vy0VarArr, editTextBoldCursor2), Q instanceof hw1 ? ((hw1) Q).fa() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0fb2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0ff7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x1049  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x108e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x1055  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0e63  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a8a  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0d73  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0d92  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e30  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0e6a A[LOOP:0: B:66:0x0dd7->B:75:0x0e6a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e7b A[EDGE_INSN: B:76:0x0e7b->B:77:0x0e7b BREAK  A[LOOP:0: B:66:0x0dd7->B:75:0x0e6a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0ef7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f0a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0f1a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0f7c  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v104 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vy0 m1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final ewb ewbVar) {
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
        ewb ewbVar2;
        TLRPC.Peer peer;
        long j3;
        vs5 vs5Var;
        vs5 c;
        int i3;
        final vy0[] vy0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        TL_stars.StarsTransaction starsTransaction3;
        ewb ewbVar3;
        ViewGroup viewGroup;
        qrb qrbVar;
        vy0[] vy0VarArr3;
        Context context3;
        CharSequence charSequence;
        ewb ewbVar4;
        int i5;
        final vy0[] vy0VarArr4;
        qrb qrbVar2;
        qrb qrbVar3;
        qrb qrbVar4;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        byte b;
        TL_stars.StarGift starGift2;
        ?? r3;
        e S;
        String str2;
        TLRPC.Chat M0;
        CharSequence charSequence2;
        int i6;
        int i7;
        vs5 vs5Var2;
        vs5 c2;
        int i8;
        qrb qrbVar5;
        final int i9;
        final vy0[] vy0VarArr5;
        int i10;
        long j4;
        qrb qrbVar6;
        long j5;
        TL_stars.StarsAmount starsAmount;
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
        vy0 vy0Var2 = new vy0(ewbVar, context, false, false);
        vy0Var2.F();
        vy0[] vy0VarArr6 = new vy0[1];
        final LinearLayout j6 = gp9.j(context, 1);
        j6.setPadding(0, am.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, am.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                nm nmVar = new nm(am.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, am.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                vy0VarArr = vy0VarArr6;
                vy0Var = vy0Var2;
                p6b p6bVar = new p6b(context, matrix, radialGradient, paint, nmVar);
                nmVar.l(p6bVar);
                nmVar.i(stargiftattributepattern.document, false);
                p6bVar.setOrientation(1);
                lf0 lf0Var = new lf0(context);
                g1(lf0Var.getImageReceiver(), starsTransaction.stargift, ru7.p2);
                p6bVar.addView(lf0Var, b1f.t(ru7.p2, ru7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    n7f.a(lf0Var);
                    lf0Var.setOnClickListener(new te((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b2 = e9f.b(context, 20.0f, 0, true, null);
                b2.setTextColor(-1);
                b2.setText(tL_starGiftUnique.title);
                p6bVar.addView(b2, b1f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b3 = e9f.b(context, 13.0f, 0, false, null);
                b3.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b3.setText(jh6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                p6bVar.addView(b3, b1f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b4 = e9f.b(context, 18.0f, 0, true, null);
                b4.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b4.setText(X0(starsAmount3, TextUtils.concat(positive ? "+" : "", H0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b4.getText());
                if (starsTransaction.refund) {
                    E0(spannableStringBuilder, b4, jh6.L0(2131744606));
                } else if (starsTransaction.failed) {
                    E0(spannableStringBuilder, b4, jh6.L0(2131744686));
                } else if (starsTransaction.pending) {
                    E0(spannableStringBuilder, b4, jh6.L0(2131744629));
                }
                b4.setText(spannableStringBuilder);
                p6bVar.addView(b4, b1f.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(p6bVar, b1f.o(-1, -2));
                ewbVar2 = ewbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                str = "";
                z3 = z9;
                vy0VarArr2 = vy0VarArr;
                qrb qrbVar7 = new qrb(context2, ewbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    starsTransaction3 = starsTransaction2;
                    ewbVar3 = ewbVar2;
                    viewGroup = linearLayout;
                    qrbVar = qrbVar7;
                    vy0VarArr3 = vy0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction3.peer;
                    if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n = fi3.n(starsTransactionPeer2.peer);
                        if (starsTransaction3.paid_message) {
                            qrbVar.o(jh6.L0(positive ? 2131750146 : 2131749877), i, n, new w5b(vy0VarArr3, n, (byte) 0));
                            if (starsTransaction3.starref_amount != null && starsTransaction3.starref_commission_permille > 0) {
                                qrbVar.e(c1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(jh6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsTransaction3.amount.toDouble())), ',')), 0.8f, null), jh6.L0(2131744526));
                            }
                            context3 = context;
                            qrbVar4 = qrbVar;
                            charSequence = " ";
                            vy0VarArr2 = vy0VarArr3;
                            ewbVar4 = ewbVar3;
                            i5 = i;
                            qrbVar2 = qrbVar4;
                        } else {
                            if (z10) {
                                long n2 = fi3.n(starsTransaction3.starref_peer);
                                qrbVar.j(jh6.L0(2131744806), jh6.L0(2131744805), new w5b(vy0VarArr3, j, (byte) 1));
                                qrbVar.o(jh6.L0(2131744809), i, n2, new w5b(vy0VarArr3, n2, (byte) 2));
                                qrbVar.o(jh6.L0(2131744804), i, n, new w5b(vy0VarArr3, n, (byte) 3));
                                qrbVar.e(ec.K0(starsTransaction3.starref_commission_permille), jh6.L0(2131744808));
                                context3 = context;
                                qrbVar4 = qrbVar;
                                vy0VarArr2 = vy0VarArr3;
                                ewbVar4 = ewbVar3;
                                charSequence = " ";
                            } else {
                                final byte b5 = 2;
                                if (z3) {
                                    ewbVar4 = ewbVar3;
                                    charSequence = " ";
                                    vy0VarArr2 = vy0VarArr3;
                                    qrbVar.j(jh6.L0(2131744806), jh6.L0(2131744805), new fe2(i, context, j, n, vy0VarArr2, ewbVar4, (byte) 7));
                                    qrbVar.o(jh6.L0(2131744807), i, n, new w5b(vy0VarArr2, n, (byte) 4));
                                    context3 = context;
                                    qrbVar4 = qrbVar;
                                } else {
                                    vy0VarArr2 = vy0VarArr3;
                                    ewbVar4 = ewbVar3;
                                    charSequence = " ";
                                    if (z2) {
                                        qrbVar.o(jh6.L0(2131744784), i, n, new v5b(vy0VarArr2, starsTransaction3, n, (byte) 1));
                                        qrbVar.o(jh6.L0(2131744783), i, djc.h(i).e(), new Runnable() { // from class: u5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b5;
                                                int i12 = i;
                                                vy0[] vy0VarArr7 = vy0VarArr2;
                                                switch (b6) {
                                                    case 0:
                                                        vy0VarArr7[0].dismiss();
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", djc.h(i12).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            S2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr7[0].dismiss();
                                                        e S3 = LaunchActivity.S();
                                                        if (S3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", djc.h(i12).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            S3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr7[0].dismiss();
                                                        e S4 = LaunchActivity.S();
                                                        if (S4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", djc.h(i12).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            S4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        starsTransaction3 = starsTransaction;
                                        qrbVar.j(jh6.L0(2131744782), jh6.L0(2131744781), new v5b(vy0VarArr2, starsTransaction, n, (byte) 2));
                                        qrbVar.e(K0(starsTransaction3.amount), jh6.L0(2131744785));
                                        context3 = context;
                                        i5 = i;
                                        qrbVar2 = qrbVar;
                                    } else if (!starsTransaction3.subscription || z) {
                                        vy0VarArr4 = vy0VarArr2;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b6 = 1;
                                            qrbVar.o(jh6.L0(2131749877), i, n, new Runnable() { // from class: y5b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b7 = b6;
                                                    Context context4 = context;
                                                    long j7 = n;
                                                    vy0[] vy0VarArr7 = vy0VarArr4;
                                                    switch (b7) {
                                                        case 0:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            qrbVar.e(jh6.I(starsTransaction3.premium_gift_months, "Months"), jh6.L0(2131744510));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b7 = 2;
                                            vy0VarArr2 = vy0VarArr4;
                                            context3 = context;
                                            qrbVar.o(jh6.L0(2131744509), i, n, new Runnable() { // from class: y5b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b72 = b7;
                                                    Context context4 = context;
                                                    long j7 = n;
                                                    vy0[] vy0VarArr7 = vy0VarArr4;
                                                    switch (b72) {
                                                        case 0:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr7[0].dismiss();
                                                            if (!rjc.C(j7)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(hw1.ha(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context4, jh6.M0(2131744500, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            qrbVar2 = qrbVar;
                                            i5 = i;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        qrbVar3 = qrbVar;
                                        vy0VarArr2 = vy0VarArr4;
                                        qrbVar2 = qrbVar3;
                                    } else {
                                        final byte b8 = 0;
                                        qrbVar.o(jh6.L0(2131744738), i, n, new Runnable() { // from class: y5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b8;
                                                Context context4 = context;
                                                long j7 = n;
                                                vy0[] vy0VarArr7 = vy0VarArr2;
                                                switch (b72) {
                                                    case 0:
                                                        vy0VarArr7[0].dismiss();
                                                        if (!rjc.C(j7)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(hw1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, jh6.M0(2131744500, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr7[0].dismiss();
                                                        if (!rjc.C(j7)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(hw1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, jh6.M0(2131744500, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr7[0].dismiss();
                                                        if (!rjc.C(j7)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(hw1.ha(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context4, jh6.M0(2131744500, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        qrbVar4 = qrbVar;
                                        vy0VarArr2 = vy0VarArr2;
                                    }
                                }
                            }
                            i5 = i;
                            qrbVar2 = qrbVar4;
                        }
                    } else {
                        context3 = context;
                        qrb qrbVar8 = qrbVar;
                        charSequence = " ";
                        vy0VarArr2 = vy0VarArr3;
                        ewbVar4 = ewbVar3;
                        i5 = i;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                hc6 hc6Var = new hc6(context3, ewbVar4);
                                hc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
                                hc6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i12 = jwb.Xc;
                                hxb.X(hc6Var, i12, ewbVar4);
                                hxb.G(hc6Var, i12, ewbVar4);
                                hc6Var.setTextSize(1, 14.0f);
                                hc6Var.setSingleLine(true);
                                hc6Var.setDisablePaddingsOffsetY(true);
                                od0 od0Var = new od0(24.0f, i5, hc6Var);
                                String L02 = jh6.L0(z6 ? 2131744504 : 2131744501);
                                zo2 a = n7b.a(24, "fragment");
                                int M = am.M(16.0f);
                                int M2 = am.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                od0Var.b.g0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                                spannableStringBuilder2.setSpan(od0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new r6b(vy0VarArr2, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                hc6Var.setText(spannableStringBuilder2);
                                qrbVar8.m(hc6Var, jh6.L0(2131744509));
                                qrbVar2 = qrbVar8;
                            } else {
                                qrbVar8.e(jh6.L0(2131750475), jh6.L0(2131744507));
                                qrbVar2 = qrbVar8;
                            }
                        } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            qrbVar8.e(jh6.L0(2131754216), jh6.L0(2131744507));
                            qrbVar2 = qrbVar8;
                        } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            qrbVar8.e(jh6.L0(2131746877), jh6.L0(2131744507));
                            qrbVar2 = qrbVar8;
                        } else {
                            qrbVar2 = qrbVar8;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                qrbVar8.e(jh6.L0(2131744537), jh6.L0(2131744507));
                                qrbVar2 = qrbVar8;
                            }
                        }
                    }
                } else if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction3 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        h61 h61Var = (h61) ((nrb) qrbVar7.e(jh6.L0(2131744796), jh6.L0(2131744803)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context4 = context2;
                        starsTransaction3 = starsTransaction;
                        o5b.t(i).J(tL_inputSavedStarGiftUser, new yq2((Object) h61Var, i, (Object) context4, (Object) ewbVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction3.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n3 = fi3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        qrbVar7.o(jh6.L0(2131744786), i, n3, new w5b(vy0VarArr2, n3, (byte) 5));
                        ewbVar4 = ewbVar;
                        qrbVar2 = qrbVar7;
                        i5 = i;
                        charSequence = " ";
                        context3 = context;
                        viewGroup = viewGroup2;
                    } else {
                        i5 = i;
                        ewbVar4 = ewbVar;
                        qrbVar2 = qrbVar7;
                        charSequence = " ";
                        viewGroup = viewGroup2;
                        context3 = context;
                    }
                } else {
                    final Context context5 = context2;
                    starsTransaction3 = starsTransaction2;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str3 = starGift.slug;
                        if (TextUtils.isEmpty(str3)) {
                            i10 = 2131750146;
                        } else {
                            String L03 = jh6.L0(2131750145);
                            StringBuilder sb = new StringBuilder();
                            i10 = 2131750146;
                            sb.append(starsTransaction3.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction3.stargift.num);
                            qrbVar7.j(L03, sb.toString(), new hz8((Object) context5, i, (Object) str3, (byte) 18));
                        }
                        final long e = djc.h(i).e();
                        long n4 = fi3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction3.peer).peer);
                        if (!starsTransaction3.offer) {
                            if (starsTransaction3.stargift_resale) {
                                if (negative) {
                                    qrbVar7.e(jh6.L0(starsTransaction3.refund ? 2131744798 : 2131744800), jh6.L0(2131744803));
                                } else {
                                    qrbVar7.e(jh6.L0(starsTransaction3.refund ? 2131744800 : 2131744798), jh6.L0(2131744803));
                                    j4 = e;
                                }
                            } else if (starsTransaction3.stargift_drop_original_details) {
                                qrbVar7.e(jh6.L0(2131744799), jh6.L0(2131744803));
                                j4 = e;
                                n4 = j4;
                            } else {
                                qrbVar7.e(jh6.L0(2131744797), jh6.L0(2131744803));
                            }
                            j4 = n4;
                            n4 = e;
                        } else if (negative) {
                            qrbVar7.e(jh6.L0(starsTransaction3.refund ? 2131744798 : 2131744802), jh6.L0(2131744803));
                            j4 = n4;
                            n4 = e;
                        } else {
                            qrbVar7.e(jh6.L0(starsTransaction3.refund ? 2131744801 : 2131744798), jh6.L0(2131744803));
                            j4 = e;
                        }
                        if (n4 != e) {
                            vy0VarArr4 = vy0VarArr2;
                            final byte b9 = 0;
                            ewbVar3 = ewbVar;
                            qrbVar6 = qrbVar7;
                            viewGroup = linearLayout;
                            final long j7 = n4;
                            j5 = e;
                            qrbVar6.o(jh6.L0(i10), i, j7, new Runnable() { // from class: b6b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j8 = e;
                                    long j9 = j7;
                                    vy0[] vy0VarArr7 = vy0VarArr4;
                                    switch (b10) {
                                        case 0:
                                            vy0VarArr7[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = xz6.k(j9, "user_id");
                                                if (j9 == j8) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            vy0VarArr7[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = xz6.k(j9, "user_id");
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
                            ewbVar3 = ewbVar;
                            qrbVar6 = qrbVar7;
                            viewGroup = linearLayout;
                            vy0VarArr4 = vy0VarArr2;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b10 = 1;
                            final long j9 = j4;
                            final vy0[] vy0VarArr7 = vy0VarArr4;
                            qrbVar6.o(jh6.L0(2131749877), i, j9, new Runnable() { // from class: b6b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j82 = j8;
                                    long j92 = j9;
                                    vy0[] vy0VarArr72 = vy0VarArr7;
                                    switch (b102) {
                                        case 0:
                                            vy0VarArr72[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle k = xz6.k(j92, "user_id");
                                                if (j92 == j82) {
                                                    k.putBoolean("my_profile", true);
                                                }
                                                k.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(k, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            vy0VarArr72[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle k2 = xz6.k(j92, "user_id");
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
                        qrb qrbVar9 = qrbVar6;
                        if ((n4 == e || starsTransaction3.stargift_resale) && (starsAmount = starsTransaction3.starref_amount) != null && starsTransaction3.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction3.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction3.amount.amount + starsTransaction3.starref_amount.amount;
                                wo2[] wo2VarArr = new wo2[1];
                                qrbVar9.e(b1(starsTransaction3.amount, "⭐️ " + ((Object) H0(tL_starsTonAmount)), wo2VarArr), jh6.L0(2131744526));
                                wo2 wo2Var = wo2VarArr[0];
                                if (wo2Var != null) {
                                    wo2Var.y = jwb.w0(jwb.Di, ewbVar3);
                                }
                            } else {
                                qrbVar9.e(c1(starsTransaction3.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(jh6.E(Math.abs(Math.round(starsTransaction3.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), jh6.L0(2131744526));
                            }
                        }
                        i5 = i;
                        qrbVar5 = qrbVar9;
                        charSequence = " ";
                        context3 = context5;
                    } else {
                        ewbVar3 = ewbVar;
                        viewGroup = linearLayout;
                        vy0VarArr4 = vy0VarArr2;
                        if (starsTransaction3.refund) {
                            context3 = context;
                            i5 = i;
                            qrbVar5 = qrbVar7;
                            charSequence = " ";
                        } else {
                            long e2 = j == 0 ? djc.h(i).e() : j;
                            final long n5 = fi3.n(starsTransaction3.peer.peer);
                            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(n5));
                            if (positive) {
                                if (n5 != e2) {
                                    String L04 = jh6.L0(2131744784);
                                    Runnable v5bVar = new v5b(vy0VarArr4, starsTransaction3, n5, (byte) 4);
                                    String L05 = (X1 == null || rjc.z(X1) || rjc.b(n5)) ? null : jh6.L0(2131750237);
                                    final byte b11 = 0;
                                    i9 = i;
                                    Runnable runnable = new Runnable() { // from class: t5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            vy0[] vy0VarArr8 = vy0VarArr4;
                                            switch (b12) {
                                                case 0:
                                                    vy0 vy0Var3 = vy0VarArr8[0];
                                                    Objects.requireNonNull(vy0Var3);
                                                    new a35(context5, i9, n5, null, new ox9(vy0Var3, (byte) 11)).show();
                                                    break;
                                                default:
                                                    vy0 vy0Var4 = vy0VarArr8[0];
                                                    Objects.requireNonNull(vy0Var4);
                                                    new a35(context5, i9, n5, null, new ox9(vy0Var4, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    qrbVar = qrbVar7;
                                    vy0VarArr5 = vy0VarArr4;
                                    qrbVar.n(L04, i9, n5, v5bVar, L05, runnable);
                                } else {
                                    i9 = i;
                                    qrbVar = qrbVar7;
                                    vy0VarArr5 = vy0VarArr4;
                                }
                                final byte b12 = 0;
                                qrbVar.o(jh6.L0(2131744783), i9, e2, new Runnable() { // from class: u5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i122 = i9;
                                        vy0[] vy0VarArr72 = vy0VarArr5;
                                        switch (b62) {
                                            case 0:
                                                vy0VarArr72[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", djc.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                vy0VarArr72[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", djc.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr72[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", djc.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                vy0VarArr3 = vy0VarArr5;
                                starsTransaction3 = starsTransaction;
                            } else {
                                long j10 = e2;
                                if (n5 != j10) {
                                    final byte b13 = 1;
                                    qrbVar7.o(jh6.L0(2131744784), i, j10, new Runnable() { // from class: u5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i122 = i;
                                            vy0[] vy0VarArr72 = vy0VarArr4;
                                            switch (b62) {
                                                case 0:
                                                    vy0VarArr72[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", djc.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr72[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", djc.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr72[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", djc.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = jh6.L0(2131744783);
                                Runnable v5bVar2 = new v5b(vy0VarArr4, starsTransaction, n5, (byte) 0);
                                starsTransaction3 = starsTransaction;
                                String L07 = (X1 == null || rjc.z(X1) || rjc.b(n5)) ? null : jh6.L0(2131750237);
                                final byte b14 = 1;
                                Runnable runnable2 = new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        vy0[] vy0VarArr8 = vy0VarArr4;
                                        switch (b122) {
                                            case 0:
                                                vy0 vy0Var3 = vy0VarArr8[0];
                                                Objects.requireNonNull(vy0Var3);
                                                new a35(context, i, n5, null, new ox9(vy0Var3, (byte) 11)).show();
                                                break;
                                            default:
                                                vy0 vy0Var4 = vy0VarArr8[0];
                                                Objects.requireNonNull(vy0Var4);
                                                new a35(context, i, n5, null, new ox9(vy0Var4, (byte) 11)).show();
                                                break;
                                        }
                                    }
                                };
                                qrbVar = qrbVar7;
                                vy0VarArr3 = vy0VarArr4;
                                qrbVar.n(L06, i, n5, v5bVar2, L07, runnable2);
                            }
                            context3 = context;
                            qrbVar4 = qrbVar;
                            charSequence = " ";
                            vy0VarArr2 = vy0VarArr3;
                            ewbVar4 = ewbVar3;
                            i5 = i;
                            qrbVar2 = qrbVar4;
                        }
                    }
                    ewbVar4 = ewbVar3;
                    qrbVar3 = qrbVar5;
                    vy0VarArr2 = vy0VarArr4;
                    qrbVar2 = qrbVar3;
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = fi3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    M0 = li7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        hc6 hc6Var2 = new hc6(context3, ewbVar4);
                        hc6Var2.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
                        hc6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = jwb.Xc;
                        hxb.X(hc6Var2, i13, ewbVar4);
                        hxb.G(hc6Var2, i13, ewbVar4);
                        hc6Var2.setTextSize(1, 14.0f);
                        hc6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i14 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i14);
                                int i16 = i14 + 1;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                z5 = z6;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                dt5 dt5Var = new dt5(24.0f, i5, hc6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = size;
                                    i7 = i15;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        vs5Var2 = null;
                                        if (vs5Var2 == null) {
                                            dt5Var.a(6.0f);
                                            dt5Var.b.d0(vs5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(dt5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i8 = i7 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i8 = i7;
                                        }
                                        if (i8 < 3) {
                                            break;
                                        }
                                        size = i6;
                                        charSequence = charSequence2;
                                        z6 = z5;
                                        arrayList = arrayList2;
                                        i15 = i8;
                                        i14 = i16;
                                    } else {
                                        c2 = vs5.c(gf4.w(am.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = size;
                                    i7 = i15;
                                    c2 = vs5.i(gf4.w(am.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                vs5Var2 = c2;
                                if (vs5Var2 == null) {
                                }
                                if (i8 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = ve2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            xz6.u(sb2, li7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        v5b v5bVar3 = new v5b(vy0VarArr2, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new s6b(v5bVar3), length, spannableStringBuilder3.length(), 33);
                        hc6Var2.setSingleLine(true);
                        hc6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        hc6Var2.setText(spannableStringBuilder3);
                        b = 10;
                        hc6Var2.setOnClickListener(new opa(v5bVar3, b));
                        qrbVar2.m(hc6Var2, jh6.L0(starsTransaction3.reaction ? 2131744518 : 2131744519));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = jh6.L0(2131744524);
                            str2 = starsTransaction3.id;
                            if (str2.length() > 25) {
                                b = 9;
                            }
                            qrbVar2.l(L08, str2, b, new zpa((Object) vy0VarArr2, (Object) ewbVar4, (byte) 23));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            qrbVar2.e(jh6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), jh6.L0(2131744530));
                        }
                        qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), jh6.L0(2131744536));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                D0(qrbVar2, i5, starGift2, ewbVar4);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                qrbVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(qrbVar2, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), jh6.L0(2131744505));
                        }
                        if (!z5) {
                            hc6 hc6Var3 = new hc6(context3, ewbVar4);
                            hxb.X(hc6Var3, jwb.z6, ewbVar4);
                            hxb.G(hc6Var3, jwb.Xc, ewbVar4);
                            hc6Var3.setTextSize(1, 14.0f);
                            hc6Var3.setText(am.S2(jh6.L0(2131744502), new gh1(context3, (byte) 16)));
                            hc6Var3.setGravity(17);
                            viewGroup3.addView(hc6Var3, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        l61 l61Var = new l61(context3, ewbVar4);
                        l61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            l61Var.h(jh6.L0(2131744498), false);
                        } else {
                            r3 = 0;
                            l61Var.h(jh6.L0(2131747489), false);
                        }
                        viewGroup3.addView(l61Var, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        vy0 vy0Var3 = vy0Var;
                        vy0Var3.N = viewGroup3;
                        vy0VarArr2[r3] = vy0Var3;
                        vy0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            l61Var.setOnClickListener(new gx8(context3, starsTransaction3, (byte) 24));
                        } else {
                            l61Var.setOnClickListener(new g5(vy0VarArr2, (byte) 4));
                        }
                        vy0VarArr2[0].F();
                        S = LaunchActivity.S();
                        if (!am.R1() && !am.v1(S)) {
                            vy0VarArr2[0].U(S);
                        }
                        vy0VarArr2[0].show();
                        return vy0VarArr2[0];
                    }
                }
                z5 = z6;
                b = 10;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = jh6.L0(2131744524);
                    str2 = starsTransaction3.id;
                    if (str2.length() > 25) {
                    }
                    qrbVar2.l(L082, str2, b, new zpa((Object) vy0VarArr2, (Object) ewbVar4, (byte) 23));
                }
                if (starsTransaction3.floodskip) {
                    qrbVar2.e(jh6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), jh6.L0(2131744530));
                }
                qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), jh6.L0(2131744536));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(qrbVar2, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var2 = new l61(context3, ewbVar4);
                l61Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(l61Var2, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var32 = vy0Var;
                vy0Var32.N = viewGroup32;
                vy0VarArr2[r3] = vy0Var32;
                vy0Var32.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr2[0].F();
                S = LaunchActivity.S();
                if (!am.R1()) {
                    vy0VarArr2[0].U(S);
                }
                vy0VarArr2[0].show();
                return vy0VarArr2[0];
            }
        }
        z2 = z7;
        vy0Var = vy0Var2;
        vy0VarArr = vy0VarArr6;
        final lf0 lf0Var2 = new lf0(context);
        if (starsTransaction.premium_gift) {
            h1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(lf0Var2, b1f.t(ru7.p2, ru7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            zo2 a2 = yga.a(100, "search");
            int M3 = am.M(40.0f);
            int M4 = am.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            lf0Var2.setImageDrawable(a2);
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
                    ewbVar2 = ewbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        i1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        e1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(lf0Var2, b1f.t(ru7.p2, ru7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    ewbVar2 = ewbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            lf0Var2.setRoundRadius(am.M(50.0f));
                            z3 = z9;
                            lf0Var2.q(vs5.p(g6d.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            lf0Var2.setRoundRadius(am.M(50.0f));
                            if (z3) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                zc0 zc0Var = new zc0();
                                str = "";
                                if (j3 < 0) {
                                    TLRPC.User X12 = li7.s1(i2).X1(Long.valueOf(j3));
                                    zc0Var.n(X12);
                                    lf0Var2.g(X12, zc0Var);
                                } else {
                                    TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(-j3));
                                    zc0Var.l(M02);
                                    lf0Var2.g(M02, zc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = fi3.n(peer);
                            zc0 zc0Var2 = new zc0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(lf0Var2, b1f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        zo2 a3 = yga.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = am.M(40.0f);
                        int M6 = am.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        lf0Var2.setImageDrawable(a3);
                    }
                } else {
                    lf0Var2.setRoundRadius(am.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = vs5.i(gf4.w(am.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = vs5.c(gf4.w(am.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        vs5Var = null;
                        lf0Var2.k(vs5Var, "100_100", null, null, null, 0);
                        j6.addView(lf0Var2, b1f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: x5b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction4 = starsTransaction;
                                long n7 = z11 ? j : fi3.n(starsTransaction4.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i17 = 0; i17 < starsTransaction4.extended_media.size(); i17++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction4.extended_media.get(i17);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction4.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction4.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new ca7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), ewbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new q6b(lf0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        ewbVar2 = ewbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        lf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    vs5Var = c;
                    lf0Var2.k(vs5Var, "100_100", null, null, null, 0);
                    j6.addView(lf0Var2, b1f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: x5b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction4 = starsTransaction;
                            long n7 = z11 ? j : fi3.n(starsTransaction4.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i17 = 0; i17 < starsTransaction4.extended_media.size(); i17++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction4.extended_media.get(i17);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction4.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction4.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new ca7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), ewbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new q6b(lf0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    ewbVar2 = ewbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    lf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = jwb.j5;
                ah4.w(textView, i3, ewbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(M0(i2, z4, starsTransaction2));
                TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(am.o());
                m.setGravity(17);
                hxb.X(m, !positive ? jwb.jk : jwb.lk, ewbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(c1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    E0(spannableStringBuilder4, m, jh6.L0(2131744606));
                } else if (starsTransaction2.failed) {
                    hxb.X(m, jwb.lk, ewbVar2);
                    E0(spannableStringBuilder4, m, jh6.L0(2131744686));
                } else if (starsTransaction2.pending) {
                    hxb.X(m, jwb.nk, ewbVar2);
                    E0(spannableStringBuilder4, m, jh6.L0(2131744629));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, b1f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    hc6 hc6Var4 = new hc6(context2);
                    hxb.X(hc6Var4, i3, ewbVar2);
                    hc6Var4.setTextSize(1, 14.0f);
                    hc6Var4.setGravity(17);
                    hxb.G(hc6Var4, jwb.Xc, ewbVar2);
                    hc6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) am.V2(jh6.Z(2131744516, ec.K0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == djc.h(i2).e() || ve2.w(2, li7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) am.G2(am.S2(jh6.L0(2131744515).replace(' ', (char) 160), new kn0(j2, i2, (byte) 3)), true));
                    }
                    hc6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(hc6Var4, b1f.t(-1, -2, 17, 36, 0, 36, 4));
                    vy0VarArr2 = vy0VarArr;
                    qrb qrbVar72 = new qrb(context2, ewbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z5 = z6;
                    b = 10;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), jh6.L0(2131744536));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(qrbVar2, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    l61 l61Var22 = new l61(context3, ewbVar4);
                    l61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(l61Var22, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    vy0 vy0Var322 = vy0Var;
                    vy0Var322.N = viewGroup322;
                    vy0VarArr2[r3] = vy0Var322;
                    vy0Var322.R0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    vy0VarArr2[0].F();
                    S = LaunchActivity.S();
                    if (!am.R1()) {
                    }
                    vy0VarArr2[0].show();
                    return vy0VarArr2[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User X13 = starsTransaction2.sent_by == null ? null : li7.s1(i2).X1(Long.valueOf(fi3.n(starsTransaction2.sent_by)));
                    TLRPC.User X14 = starsTransaction2.sent_by == null ? null : li7.s1(i2).X1(Long.valueOf(fi3.n(starsTransaction2.received_by)));
                    boolean D = rjc.D(X13);
                    if (D) {
                        hxb.X(m, jwb.G6, ewbVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        m.setText(c1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(H0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    hc6 hc6Var5 = new hc6(context2);
                    hxb.X(hc6Var5, i3, ewbVar2);
                    hc6Var5.setTextSize(i4, 16.0f);
                    hc6Var5.setGravity(17);
                    hxb.G(hc6Var5, jwb.Xc, ewbVar2);
                    hc6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = rjc.l(X14);
                        L0 = jh6.Z(2131754624, objArr);
                    } else {
                        L0 = jh6.L0(2131754623);
                    }
                    vy0VarArr2 = vy0VarArr;
                    hc6Var5.setText(TextUtils.concat(am.V2(L0), " ", am.G2(am.S2(jh6.L0(2131749355).replace(' ', (char) 160), new a6b(context2, vy0VarArr2)), true)));
                    linearLayout.addView(hc6Var5, b1f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    vy0VarArr2 = vy0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        hxb.X(textView2, i3, ewbVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, b1f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                qrb qrbVar722 = new qrb(context2, ewbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    long n62 = fi3.n(starsTransactionPeer.peer);
                    if (z) {
                    }
                    M0 = li7.s1(i5).M0(Long.valueOf(-n62));
                    if (M0 != null) {
                    }
                }
                z5 = z6;
                b = 10;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), jh6.L0(2131744536));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(qrbVar2, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var222 = new l61(context3, ewbVar4);
                l61Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(l61Var222, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var3222 = vy0Var;
                vy0Var3222.N = viewGroup3222;
                vy0VarArr2[r3] = vy0Var3222;
                vy0Var3222.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr2[0].F();
                S = LaunchActivity.S();
                if (!am.R1()) {
                }
                vy0VarArr2[0].show();
                return vy0VarArr2[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                lf0Var2.setImageDrawable(new q2b(lf0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(lf0Var2, b1f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                g1(lf0Var2.getImageReceiver(), starsTransaction.stargift, ru7.p2);
                j6.addView(lf0Var2, b1f.t(ru7.p2, ru7.p2, 17, 0, -8, 0, 10));
            }
        }
        ewbVar2 = ewbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = jwb.j5;
        ah4.w(textView3, i3, ewbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(M0(i2, z4, starsTransaction2));
        TextView m2 = zr8.m(linearLayout, textView3, b1f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(am.o());
        m2.setGravity(17);
        hxb.X(m2, !positive ? jwb.jk : jwb.lk, ewbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(c1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, H0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, b1f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        vy0VarArr2 = vy0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            hxb.X(textView22, i3, ewbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, b1f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        qrb qrbVar7222 = new qrb(context2, ewbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        z5 = z6;
        b = 10;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        qrbVar2.e(jh6.Z(2131742260, jh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), jh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), jh6.L0(2131744536));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(qrbVar2, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        l61 l61Var2222 = new l61(context3, ewbVar4);
        l61Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(l61Var2222, b1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        vy0 vy0Var32222 = vy0Var;
        vy0Var32222.N = viewGroup32222;
        vy0VarArr2[r3] = vy0Var32222;
        vy0Var32222.R0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        vy0VarArr2[0].F();
        S = LaunchActivity.S();
        if (!am.R1()) {
        }
        vy0VarArr2[0].show();
        return vy0VarArr2[0];
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, ewb ewbVar) {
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
        m1(activity, false, 0L, i, starsTransaction, ewbVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, ewb ewbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = li7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, ewbVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        zlc c;
        if (z && (charSequence instanceof Spanned)) {
            for (wo2 wo2Var : (wo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                Drawable drawable = wo2Var.c;
                if (drawable != null && !(drawable instanceof zlc) && (c = zlc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(wo2Var.c.getBounds());
                    wo2Var.c = c;
                    wo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        ye9 ye9Var = this.c;
        if (ye9Var == null || this.V == null || ye9Var.getLayoutParams() == null) {
            return;
        }
        int y = j10.y(48.0f, this.c0, -am.M(8.0f));
        int y2 = j10.y(48.0f, this.d0, -am.M(8.0f));
        am.y3(this.c, 0, y, 0, y2);
        ye9 ye9Var2 = this.c;
        int i = -y;
        ye9Var2.setPadding(ye9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void G0(ArrayList arrayList, rhc rhcVar) {
        ye9 ye9Var;
        p1("FILL_BEFORE");
        vsa vsaVar = this.V;
        boolean z = vsaVar != null && vsaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o5b v = o5b.v(this.currentAccount, false);
        vb vbVar = (vb) super.p0(getParentActivity());
        ggc ggcVar = new ggc(-2);
        ggcVar.c = vbVar;
        arrayList.add(ggcVar);
        arrayList.add(ggc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            l61Var.setVisibility(getMessagesController().n4.G2.f ? 0 : 8);
        }
        arrayList.add(ggc.D(null));
        if (getMessagesController().n4.M2.f) {
            arrayList.add(ac.i(-4, getThemedColor(jwb.jk), cb2.c0(jh6.M0(2131743340, null)), jh6.M0(2131743341, null)));
            arrayList.add(ggc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(ggc.v(jh6.M0(2131744779, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = k7b.b;
                ggc L = ggc.L(k7b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(ggc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ggc c = ggc.c(-3, R.drawable.arrow_more, jh6.M0(2131744778, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ggc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(ggc.n(this.W, -2));
            if (z && (ye9Var = this.c) != null) {
                ye9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ggc.m(this.h0));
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
        ggc G;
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
        final t6b t6bVar;
        final vy0[] vy0VarArr;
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
            o5b.v(this.currentAccount, false).r();
            d25.a1(true, zk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            o5b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (li7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new wh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(f7b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                o5b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new yf7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(k7b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            ewb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            vy0 i8 = zr8.i(parentActivity, false, 1, resourceProvider);
            vy0[] vy0VarArr2 = new vy0[1];
            LinearLayout l = ku2.l(parentActivity, 1);
            l.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, b1f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            t6b t6bVar2 = new t6b(zArr3, vy0VarArr2);
            ru7.f(i7).a(t6bVar2, ru7.D3);
            long n = fi3.n(starsSubscription.peer);
            lf0 lf0Var = new lf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = li7.s1(i7).X1(Long.valueOf(n));
                String r = rjc.r(X1);
                boolean v = rjc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = li7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                lf0Var.setRoundRadius(am.M(21.0f));
                zArr2 = zArr;
                lf0Var.q(vs5.p(g6d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                lf0Var.setRoundRadius(am.M(50.0f));
                zc0 zc0Var = new zc0((ewb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = li7.s1(i7).M0(Long.valueOf(-n));
                    zc0Var.p(M02);
                    lf0Var.g(M02, zc0Var);
                    frameLayout.addView(lf0Var, b1f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    hxb.x(frameLayout, drawable, jwb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, b1f.e(28, 28, 17));
                        imageView.setTranslationX(am.M(34.0f));
                        imageView.setTranslationY(am.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, b1f.e(28, 28, 17));
                        imageView2.setTranslationX(am.M(34.0f));
                        imageView2.setTranslationY(am.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    ah4.w(textView, jwb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(jh6.M0(2131744547, null));
                    }
                    l.addView(textView, b1f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    hxb.X(textView2, jwb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(c1(false, jh6.a0(null, null, 2131744559, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(c1(false, jh6.a0(null, null, 2131744559, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, b1f.t(-1, -2, 17, 20, 0, 20, 4));
                    qrb qrbVar = new qrb(parentActivity, resourceProvider);
                    hc6 hc6Var = new hc6(parentActivity, resourceProvider);
                    hc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
                    hc6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = jwb.Xc;
                    hxb.X(hc6Var, i10, resourceProvider);
                    hxb.G(hc6Var, i10, resourceProvider);
                    hc6Var.setTextSize(1, 14.0f);
                    hc6Var.setSingleLine(true);
                    hc6Var.setDisablePaddingsOffsetY(true);
                    od0 od0Var = new od0(24.0f, i7, hc6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = li7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || rjc.z(X12);
                        str4 = rjc.r(X12);
                        od0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = li7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        od0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new u6b(vy0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    hc6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        qrbVar.m(hc6Var, jh6.M0(i2 < 0 ? 2131744571 : z ? 2131744581 : 2131744586, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        qrbVar.g(jh6.M0(z ? 2131744579 : 2131744584, null), starsSubscription.title, null, null);
                    }
                    qrbVar.g(jh6.M0(2131744552, str3), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), jh6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744545;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744546 : 2131744544;
                    }
                    qrbVar.g(jh6.M0(i4, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), jh6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(qrbVar, b1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    hc6 hc6Var2 = new hc6(activity2, resourceProvider);
                    int i11 = jwb.z6;
                    hxb.X(hc6Var2, i11, resourceProvider);
                    hxb.G(hc6Var2, i10, resourceProvider);
                    hc6Var2.setTextSize(1, 14.0f);
                    hc6Var2.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new o9(activity2, (byte) 5), null));
                    hc6Var2.setGravity(17);
                    l.addView(hc6Var2, b1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        t6bVar = t6bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        hc6 hc6Var3 = new hc6(activity2, resourceProvider);
                        hxb.X(hc6Var3, i11, resourceProvider);
                        hxb.G(hc6Var3, i10, resourceProvider);
                        hc6Var3.setTextSize(1, 14.0f);
                        hc6Var3.setText(jh6.a0(null, null, 2131744561, jh6.u(starsSubscription.until_date, false)));
                        hc6Var3.setSingleLine(false);
                        hc6Var3.setMaxLines(4);
                        hc6Var3.setGravity(17);
                        l.addView(hc6Var3, b1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            l61 l61Var = new l61(resourceProvider, activity2, true);
                            l61Var.setRoundRadius(24);
                            r5 = 0;
                            l61Var.i(jh6.M0(2131744587, null), false, true);
                            l.addView(l61Var, b1f.o(-1, 48));
                            l61Var.setOnClickListener(new s83(l61Var, starsSubscription, i5, vy0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = l;
                            vy0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    ru7.f(i5).n(t6bVar, ru7.D3);
                                }
                            });
                            vy0VarArr[r5].F();
                            S = LaunchActivity.S();
                            if (!am.R1() && !am.v1(S)) {
                                vy0VarArr[r5].U(S);
                            }
                            vy0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        hc6 hc6Var4 = new hc6(activity2, resourceProvider);
                        hxb.X(hc6Var4, i11, resourceProvider);
                        hxb.G(hc6Var4, i10, resourceProvider);
                        hc6Var4.setTextSize(1, 14.0f);
                        hc6Var4.setText(jh6.a0(null, null, z2 ? 2131744582 : 2131744557, jh6.u(starsSubscription.until_date, false)));
                        hc6Var4.setSingleLine(false);
                        hc6Var4.setMaxLines(4);
                        hc6Var4.setGravity(17);
                        l.addView(hc6Var4, b1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        l61 l61Var2 = new l61(resourceProvider, activity2, true);
                        l61Var2.i(jh6.M0(z2 ? 2131744583 : 2131744558, null), false, true);
                        l.addView(l61Var2, b1f.o(-1, 48));
                        t6bVar = t6bVar2;
                        vy0VarArr = vy0VarArr2;
                        g6b g6bVar = new g6b(l61Var2, i7, starsSubscription, vy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        l61Var2.setOnClickListener(g6bVar);
                    } else {
                        t6bVar = t6bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            hc6 hc6Var5 = new hc6(activity2, resourceProvider);
                            hxb.X(hc6Var5, jwb.lk, resourceProvider);
                            hxb.G(hc6Var5, i10, resourceProvider);
                            hc6Var5.setTextSize(1, 14.0f);
                            hc6Var5.setText(jh6.M0(z ? 2131744580 : 2131744585, null));
                            hc6Var5.setSingleLine(false);
                            hc6Var5.setMaxLines(4);
                            hc6Var5.setGravity(17);
                            l.addView(hc6Var5, b1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            hc6 hc6Var6 = new hc6(activity2, resourceProvider);
                            hxb.X(hc6Var6, jwb.lk, resourceProvider);
                            hxb.G(hc6Var6, i10, resourceProvider);
                            hc6Var6.setTextSize(1, 14.0f);
                            hc6Var6.setText(jh6.M0(2131744574, null));
                            hc6Var6.setSingleLine(false);
                            hc6Var6.setMaxLines(4);
                            hc6Var6.setGravity(17);
                            l.addView(hc6Var6, b1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                l61 l61Var3 = new l61(resourceProvider, activity2, true);
                                l61Var3.i(jh6.M0(2131744556, null), false, true);
                                l.addView(l61Var3, b1f.o(-1, 48));
                                l61Var3.setOnClickListener(new ue(l61Var3, starsSubscription, i5, vy0VarArr, chat4, str2));
                            }
                        } else {
                            hc6 hc6Var7 = new hc6(activity2, resourceProvider);
                            hxb.X(hc6Var7, i11, resourceProvider);
                            hxb.G(hc6Var7, i10, resourceProvider);
                            hc6Var7.setTextSize(1, 14.0f);
                            hc6Var7.setText(jh6.a0(null, null, 2131744577, jh6.u(starsSubscription.until_date, false)));
                            hc6Var7.setSingleLine(false);
                            hc6Var7.setMaxLines(4);
                            hc6Var7.setGravity(17);
                            l.addView(hc6Var7, b1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final l61 l61Var4 = new l61(resourceProvider, activity2, false);
                            l61Var4.i(jh6.M0(2131744578, null), false, true);
                            l61Var4.setTextColorKey(jwb.lk);
                            l.addView(l61Var4, b1f.o(-1, 48));
                            l61Var4.setOnClickListener(new View.OnClickListener() { // from class: h6b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final l61 l61Var5 = l61Var4;
                                    if (l61Var5.R) {
                                        return;
                                    }
                                    l61Var5.setLoading(true);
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
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: m6b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            am.f3(new hw9(i12, l61Var5, tLObject, starsSubscription2, z4, z5, vy0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = l;
                    vy0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ru7.f(i5).n(t6bVar, ru7.D3);
                        }
                    });
                    vy0VarArr[r5].F();
                    S = LaunchActivity.S();
                    if (!am.R1()) {
                        vy0VarArr[r5].U(S);
                    }
                    vy0VarArr[r5].show();
                }
                TLRPC.User X13 = li7.s1(i7).X1(Long.valueOf(n));
                zc0Var.q(X13);
                lf0Var.g(X13, zc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(lf0Var, b1f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            hxb.x(frameLayout, drawable3, jwb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            ah4.w(textView3, jwb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, b1f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            hxb.X(textView22, jwb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, b1f.t(-1, -2, 17, 20, 0, 20, 4));
            qrb qrbVar2 = new qrb(parentActivity, resourceProvider);
            hc6 hc6Var8 = new hc6(parentActivity, resourceProvider);
            hc6Var8.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
            hc6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = jwb.Xc;
            hxb.X(hc6Var8, i102, resourceProvider);
            hxb.G(hc6Var8, i102, resourceProvider);
            hc6Var8.setTextSize(1, 14.0f);
            hc6Var8.setSingleLine(true);
            hc6Var8.setDisablePaddingsOffsetY(true);
            od0 od0Var2 = new od0(24.0f, i7, hc6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(od0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new u6b(vy0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            hc6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            qrbVar2.g(jh6.M0(2131744552, str3), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), jh6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744545;
            qrbVar2.g(jh6.M0(i4, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), jh6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(qrbVar2, b1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            hc6 hc6Var22 = new hc6(activity22, resourceProvider);
            int i112 = jwb.z6;
            hxb.X(hc6Var22, i112, resourceProvider);
            hxb.G(hc6Var22, i102, resourceProvider);
            hc6Var22.setTextSize(1, 14.0f);
            hc6Var22.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new o9(activity22, (byte) 5), null));
            hc6Var22.setGravity(17);
            l.addView(hc6Var22, b1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = l;
            vy0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i6b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ru7.f(i5).n(t6bVar, ru7.D3);
                }
            });
            vy0VarArr[r5].F();
            S = LaunchActivity.S();
            if (!am.R1()) {
            }
            vy0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        if (li7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new j7b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void P0(Context context) {
        new j7b(context, this.resourceProvider).show();
    }

    public final void Q0() {
        o5b.v(this.currentAccount, false).r();
        d25.a1(true, zk0.a(this.currentAccount).b());
    }

    public final void R0(ggc ggcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(R.raw.stars_topup, jh6.M0(2131744735, null), am.V2(jh6.G((int) ggcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                o5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
            }
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = am.M(238.0f);
        vsa vsaVar = new vsa(context);
        this.V = vsaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        vsaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            iq5 iq5Var = this.parentLayout;
            this.c0 = (iq5Var == null || !((ActionBarLayout) iq5Var).T0) ? am.m : 0;
            this.d0 = am.n;
        }
        this.V.setGeometry(new q79(this, (byte) 16));
        this.V.A(-j10.y(48.0f, this.c0, -am.M(8.0f)), -j10.y(48.0f, this.d0, -am.M(8.0f)));
        vsa vsaVar2 = this.V;
        vsaVar2.getClass();
        byte b2 = 9;
        this.W = new ly8(b2, context, vsaVar2);
        this.U = new s7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ly8((byte) 10, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new o6b(o65Var, b), b2);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        vsa vsaVar3 = this.V;
        vsaVar3.addView(this.X, vsaVar3.indexOfChild(view), b1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        s5b s5bVar = new s5b(this, b);
        r63 r63Var = r63.h;
        on0 on0Var = new on0(0, s5bVar, r63Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new s5b(this, c3 == true ? 1 : 0), r63Var, 380L, false);
        this.a0 = new on0(2, new s5b(this, (byte) 2), r63Var, 380L, false);
        on0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new y6b(this, b));
        s1();
        rm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(o2e.l(this.resourceProvider));
        c4.r(am.M(9.66f));
        c4.s(am.M(18.0f));
        view.setBackground(c4);
        iq5 iq5Var2 = this.parentLayout;
        if (iq5Var2 != null && ((ActionBarLayout) iq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        rw4 rw4Var = new rw4(context, 1, 2);
        this.T = rw4Var;
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, b1f.d(ru7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        k0(jh6.M0(2131743787, null), am.G2(am.Q2(jh6.M0(2131743784, null), -1, 0, new gh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63Var);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        this.c.setOnItemClickListener(new cb9(this, (byte) 12));
        an4 an4Var = new an4(getParentActivity());
        this.i0 = an4Var;
        this.s.addView(an4Var, b1f.c(-1.0f, -1));
        o5b v = o5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, am.M(24.0f), 0, am.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(am.o());
        this.l0.setTextSize(am.M(32.0f));
        this.l0.setGravity(17);
        hxb.U(this.l0, jwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        dt5 dt5Var = new dt5(42.0f, this.currentAccount, this.l0);
        z99 z99Var = new z99(R.raw.star_reaction, am.M(42.0f), am.M(42.0f));
        ImageReceiver imageReceiver = dt5Var.b;
        imageReceiver.g0(z99Var);
        imageReceiver.M(2);
        dt5Var.f = false;
        dt5Var.h = -am.M(3.0f);
        this.k0.setSpan(dt5Var, 0, 1, 33);
        this.j0.addView(this.l0, b1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(jh6.M0(2131742267, null));
        hxb.X(this.m0, jwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, b1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        u76 u76Var = new u76((byte) 27, getParentActivity(), this);
        this.o0 = u76Var;
        frameLayout2.addView(u76Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: z5b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                t7b t7bVar = this.b;
                switch (b3) {
                    case 0:
                        t7bVar.O0(context2);
                        break;
                    default:
                        t7bVar.P0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, b1f.e(-1, 48, ru7.D1));
        xwb xwbVar = new xwb((byte) 18, getParentActivity(), this);
        this.q0 = xwbVar;
        frameLayout2.addView(xwbVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new wo2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131744541, null));
        this.r0.i(spannableStringBuilder, false, true);
        l61 l61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        l61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: z5b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                t7b t7bVar = this.b;
                switch (b3) {
                    case 0:
                        t7bVar.O0(context2);
                        break;
                    default:
                        t7bVar.P0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, b1f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new wo2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131744598, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: e6b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                t7b t7bVar = this.b;
                switch (b3) {
                    case 0:
                        t7bVar.presentFragment(new ju0(0, t7bVar.getUserConfig().e()));
                        break;
                    default:
                        t7bVar.Q0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, b1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, b1f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var5 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var5;
        l61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new wo2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) jh6.M0(2131743785, null));
        this.s0.i(spannableStringBuilder3, false, true);
        l61 l61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        l61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: e6b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                t7b t7bVar = this.b;
                switch (b3) {
                    case 0:
                        t7bVar.presentFragment(new ju0(0, t7bVar.getUserConfig().e()));
                        break;
                    default:
                        t7bVar.Q0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, b1f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        yb ybVar = this.v0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        tu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        r1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.y3;
        int i4 = ru7.D3;
        int i5 = ru7.C3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            yb ybVar = this.v0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            i0();
            return;
        }
        if (i == i5) {
            o5b v = o5b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                yb ybVar2 = this.v0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                i0();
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
        if (i == ru7.B3) {
            q1();
        } else if (i == ru7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override // p65
    public final void i0() {
        vsa vsaVar;
        p1("RESTORE_BEFORE");
        super.i0();
        if (this.f0 && (vsaVar = this.V) != null && this.b0 != -1) {
            vsaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        vsa vsaVar = this.V;
        return vsaVar == null || motionEvent == null || vsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // p65
    public final void j0() {
        this.s.addView(this.V, b1f.c(-1.0f, -1));
        this.V.v(this.c, new s5b(this, (byte) 3));
        vsa vsaVar = this.V;
        s7b s7bVar = this.U;
        vsaVar.y(s7bVar, s7bVar.b, new sma((byte) 15));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override // p65
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new cq8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override // p65
    public final pa6 m0(Context context) {
        vsa vsaVar = this.V;
        vsaVar.getClass();
        return new mh2((Object) vsaVar, (byte) 5);
    }

    @Override // p65
    public final k3b n0() {
        return new z6b(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.y3);
        ru7.f(this.currentAccount).b(this, ru7.B3);
        ru7.f(this.currentAccount).b(this, ru7.C3);
        ru7.f(this.currentAccount).b(this, ru7.D3);
        ru7.f(this.currentAccount).b(this, ru7.F3);
        o5b.v(this.currentAccount, false).Q(true);
        o5b.v(this.currentAccount, false).P();
        o5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ye9 ye9Var = this.c;
        if (ye9Var != null) {
            ye9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.y3);
        ru7.f(this.currentAccount).n(this, ru7.B3);
        ru7.f(this.currentAccount).n(this, ru7.C3);
        ru7.f(this.currentAccount).n(this, ru7.D3);
        ru7.f(this.currentAccount).n(this, ru7.F3);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        F0();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rw4 rw4Var = this.T;
        if (rw4Var != null) {
            rw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rw4 rw4Var = this.T;
        if (rw4Var != null) {
            rw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override // p65
    public final View p0(Context context) {
        throw null;
    }

    public final void p1(String str) {
        if (this.V != null) {
            StringBuilder p = zr8.p("Stars event=", str, " row=");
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
            ly8 ly8Var = this.W;
            p.append((ly8Var == null || ly8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            ly8 ly8Var2 = this.W;
            p.append(ly8Var2 == null ? 0 : ly8Var2.getTop());
            p.append(" boundaryHeight=");
            ly8 ly8Var3 = this.W;
            p.append(ly8Var3 != null ? ly8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            vsa vsaVar = this.V;
            if (vsaVar.a) {
                vsaVar.b = Math.max(vsaVar.b, 30);
                vsaVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void q1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(jh6.M0(v.m().amount > 0 ? 2131744726 : 2131744727, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override // p65
    public final float r0() {
        ye9 ye9Var = this.c;
        if (ye9Var == null) {
            return 0.0f;
        }
        return ye9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        this.u0 = z;
        u76 u76Var = this.o0;
        if (z2) {
            u76Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: l6b
                public final /* synthetic */ t7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    t7b t7bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                t7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                t7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: l6b
                public final /* synthetic */ t7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    t7b t7bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                t7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                t7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        u76Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // p65
    public final View s0() {
        return this.V;
    }

    public final void s1() {
        if (this.X == null) {
            return;
        }
        int M = am.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        t1();
    }

    @Override // p65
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (on0Var2 != null ? on0Var2.e : 0.0f)) * am.M(44.0f)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // p65
    public final void v0() {
        p1("SAVE_BEFORE");
        super.v0();
        vsa vsaVar = this.V;
        this.f0 = vsaVar != null && vsaVar.f0;
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.Q >= 0) {
            this.R -= ye9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
