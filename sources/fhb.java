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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fhb extends yb5 implements r18 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public m15 W;
    public ehb X;
    public e2b Y;
    public l69 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public l69 k0;
    public jr4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ko o0;
    public TextView p0;
    public f71 q0;
    public la6 r0;
    public f71 s0;
    public y6c t0;
    public f71 u0;
    public f71 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final ibb j0 = new ibb((Object) this, (byte) 3);

    public fhb() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        axc c;
        if (z && (charSequence instanceof Spanned)) {
            for (mq2 mq2Var : (mq2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), mq2.class)) {
                Drawable drawable = mq2Var.c;
                if (drawable != null && !(drawable instanceof axc) && (c = axc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(mq2Var.c.getBounds());
                    mq2Var.c = c;
                    mq2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(q1c q1cVar, int i, TL_stars.StarGift starGift, f6c f6cVar) {
        TextView textView = (TextView) ((n1c) q1cVar.g(on6.M0(2131750227, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xm6 xm6Var = new xm6(textView, cm.M(90.0f), 0, f6cVar);
        xm6Var.a(j6c.p1(0.21f, textView.getPaint().getColor()), j6c.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xm6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? on6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : on6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? on6.H(',', "Gift2Availability2ValueNone", i3) : on6.K("Gift2Availability4Value", i2, ',', on6.E(i3, ',')));
                return;
            }
        }
        final afb v = afb.v(i, false);
        final long j = starGift.id;
        final nx9 nx9Var = new nx9(textView, (byte) 13);
        final boolean[] zArr = {false};
        final r18[] r18VarArr = new r18[1];
        r18VarArr[0] = new r18() { // from class: meb
            @Override // r18
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                afb afbVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = v18.I3) || (G = (afbVar = afb.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                v18.f(afbVar.a).n(r18VarArr[0], i6);
                nx9Var.a(G);
            }
        };
        int i4 = v.a;
        v18 f = v18.f(i4);
        r18 r18Var = r18VarArr[0];
        int i5 = v18.I3;
        f.a(r18Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            v18.f(i4).n(r18VarArr[0], i5);
            nx9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new igb(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(on6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(on6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(on6.E(Math.abs(j3), c)));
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(on6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + cm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(on6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) on6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(on6.E(Math.abs(j2), ',')));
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131744608, null));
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
        return (j < 0 ? "-" : "").concat(on6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return on6.M0(2131744456, null);
        }
        if (starsTransaction.posts_search) {
            return on6.M0(2131744460, null);
        }
        if (starsTransaction.premium_gift) {
            return on6.M0(2131744459, null);
        }
        if (starsTransaction.phonegroup_message) {
            return on6.M0(starsTransaction.reaction ? 2131744468 : 2131744469, null);
        }
        if (starsTransaction.paid_message) {
            return on6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return on6.M0(2131744483, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return on6.M0(2131744728, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return on6.a0(null, null, 2131744685, fc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return on6.M0(2131749843, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return on6.M0(z3 ? 2131749842 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749839 : 2131749840 : 2131749841, null);
            }
            return on6.M0(z3 ? 2131749845 : starsAmount.amount > 0 ? 2131749844 : starsTransaction.stargift_upgrade ? 2131749836 : 2131749837, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return on6.M0(2131744687, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return on6.M0(2131744617, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return on6.M0(muc.D(ep7.s1(i).X1(Long.valueOf(gl3.n(starsTransaction.sent_by)))) ? 2131744625 : 2131744626, null);
            }
            return on6.M0(2131744626, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = gl3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = ztc.w0;
            if (n >= 0) {
                return muc.r(ep7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = ep7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? on6.M0(2131744485, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? on6.M0(2131744486, null) : on6.M0(2131744447, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744475;
                return on6.M0(i2, null);
            }
        }
        i2 = 2131744445;
        return on6.M0(i2, null);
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
        mq2 mq2Var = new mq2(R.drawable.diamond, 0);
        mq2Var.d = false;
        mq2Var.r = 0.0f;
        mq2Var.s = f2;
        mq2Var.K = f3;
        mq2Var.L = f;
        mq2Var.M = f;
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "💎", "💎️");
        cm.L2(spannableStringBuilder, "💎", "💎 ");
        cm.L2(spannableStringBuilder, spannableString, "💎");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, mq2[] mq2VarArr) {
        return g1(false, charSequence, f, mq2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, mq2[] mq2VarArr) {
        return g1(z, charSequence, f, mq2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, mq2[] mq2VarArr, float f2, float f3) {
        mq2 mq2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (mq2VarArr == null || (mq2Var = mq2VarArr[0]) == null) {
            mq2Var = new mq2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (mq2VarArr != null) {
                mq2VarArr[0] = mq2Var;
            }
        }
        mq2Var.r = 0.0f;
        mq2Var.s = f2;
        mq2Var.K = f3;
        if (z) {
            mq2Var.d = false;
            float f4 = f * 0.2f;
            mq2Var.L = f4;
            mq2Var.M = f4;
        } else {
            mq2Var.L = f;
            mq2Var.M = f;
        }
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "⭐", "⭐️");
        cm.L2(spannableStringBuilder, "⭐", "⭐ ");
        cm.L2(spannableStringBuilder, spannableString, "⭐");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, mq2[] mq2VarArr) {
        mq2 mq2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (mq2VarArr == null || (mq2Var = mq2VarArr[0]) == null) {
            mq2Var = new mq2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            mq2Var.L = f;
            mq2Var.M = f;
        }
        if (z) {
            mq2Var.d = false;
        }
        if (mq2VarArr != null) {
            mq2VarArr[0] = mq2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "⭐", "⭐️");
        cm.L2(spannableStringBuilder, "⭐", "⭐ ");
        cm.L2(spannableStringBuilder, spannableString, "⭐");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, mq2[] mq2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, mq2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, mq2[] mq2VarArr) {
        int i;
        String str;
        mq2 mq2Var;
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
        if (mq2VarArr != null) {
            mq2Var = mq2VarArr[0];
            if (mq2Var == null) {
                if (mq2VarArr.length > 0) {
                    mq2Var = new mq2(i, 0);
                    mq2VarArr[0] = mq2Var;
                }
            }
            mq2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            mq2Var.L = f;
            mq2Var.M = f;
            spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
            cm.L2(spannableStringBuilder, "⭐", "⭐️");
            cm.L2(spannableStringBuilder, "⭐", "⭐ ");
            cm.L2(spannableStringBuilder, spannableString, "⭐");
            cm.L2(spannableStringBuilder, "XTR", "XTR ");
            cm.L2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        mq2Var = new mq2(i, 0);
        mq2Var.d = false;
        if (z) {
        }
        mq2Var.L = f;
        mq2Var.M = f;
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "⭐", "⭐️");
        cm.L2(spannableStringBuilder, "⭐", "⭐ ");
        cm.L2(spannableStringBuilder, spannableString, "⭐");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static wfb k1(xf0 xf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final np3 np3Var = new np3(z, i, str, imageReceiver, new boolean[1]);
        np3Var.run();
        final byte b2 = 0;
        return new wfb(v18.f(i).h(xf0Var, z ? v18.a3 : v18.Z2, new yvc() { // from class: vfb
            @Override // yvc
            public final void a(Object obj) {
                byte b3 = b2;
                np3 np3Var2 = np3Var;
                switch (b3) {
                    case 0:
                        np3Var2.run();
                        break;
                    default:
                        np3Var2.run();
                        break;
                }
            }
        }), v18.f(i).h(xf0Var, v18.A0, new yvc() { // from class: vfb
            @Override // yvc
            public final void a(Object obj) {
                byte b3 = b;
                np3 np3Var2 = np3Var;
                switch (b3) {
                    case 0:
                        np3Var2.run();
                        break;
                    default:
                        np3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void l1(xf0 xf0Var, ImageReceiver imageReceiver, long j) {
        k1(xf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = kj4.x(document.thumbs, i, false, null, false);
        imageReceiver.Y(qy5.b(document), nk4.o(i, i, "_"), qy5.c(x, document), nk4.o(i, i, "_"), av3.d(document.thumbs, j6c.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static wfb o1(xf0 xf0Var, ImageReceiver imageReceiver, int i) {
        return k1(xf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(xf0 xf0Var, ImageReceiver imageReceiver, long j) {
        k1(xf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, f6c f6cVar) {
        int i2;
        if (context == null) {
            return;
        }
        jz0 i3 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(0, cm.M(20.0f), 0, cm.M(4.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        k.addView(frameLayout, zdf.t(-1, v18.f2, 7, 0, 0, 0, 10));
        lgb lgbVar = new lgb(context, 70, 0);
        frameLayout.addView(lgbVar, zdf.c(-1.0f, -1));
        m15 m15Var = new m15(context, 1, 2);
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        m15Var.setStarParticlesView(lgbVar);
        frameLayout.addView(m15Var, zdf.d(v18.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        m15Var.setPaused(false);
        TextView textView = new TextView(context);
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        jz0[] jz0VarArr = new jz0[1];
        textView.setText(on6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = wz8.m(k, textView, zdf.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(j6c.Y(cm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(cm.M(4.0f), 0, cm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(cm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(on6.H(' ', "BoostingBoostsCount", i4)));
        mq2 mq2Var = new mq2(R.drawable.mini_boost_badge, 2);
        float M = cm.M(0.66f);
        mq2Var.r = 0.0f;
        mq2Var.s = M;
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        k.addView(m, zdf.t(-2, 20, 17, 20, 4, 20, 4));
        q1c q1cVar = new q1c(context, f6cVar);
        q1cVar.o(on6.M0(2131753614, null), i, j, new ifb(jz0VarArr, j, (byte) 6));
        q1cVar.g(on6.M0(2131753613, null), on6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = on6.M0(2131753602, null);
            String M02 = on6.M0(2131753601, null);
            i2 = 1;
            exa exaVar = new exa((Object) jz0VarArr, j, (Object) boost, (byte) 3);
            jz0VarArr = jz0VarArr;
            q1cVar.j(M0, M02, exaVar);
        } else {
            i2 = 1;
        }
        String M03 = on6.M0(2131753649, null);
        String format = on6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = on6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        q1cVar.g(M03, on6.a0(null, null, 2131742202, objArr), null, null);
        String M04 = on6.M0(2131753594, null);
        String format3 = on6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = on6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        q1cVar.g(M04, on6.a0(null, null, 2131742202, objArr2), null, null);
        k.addView(q1cVar, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        mi6 mi6Var = new mi6(context, f6cVar);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setTextSize(i2, 14.0f);
        mi6Var.setText(cm.Q2(on6.M0(2131744450, null), -1, 0, new di1(context, b), null));
        mi6Var.setGravity(17);
        k.addView(mi6Var, zdf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.i(on6.M0(2131747437, null), false, true);
        f71Var.setOnClickListener(new g5(jz0VarArr, (byte) 5));
        k.addView(f71Var, zdf.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        i3.Q = k;
        jz0VarArr[0] = i3;
        i3.U0 = false;
        i3.D();
        e S = LaunchActivity.S();
        if (!cm.R1() && !cm.v1(S)) {
            jz0VarArr[0].T(S);
        }
        m15Var.setPaused(false);
        jz0VarArr[0].show();
        jz0VarArr[0].m(new ibb((Object) m15Var, (byte) 4));
    }

    public static dla r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, rvc rvcVar, f6c f6cVar) {
        kk kkVar = kk.a;
        dla dlaVar = new dla(context, f6cVar, i, tL_starGiftUnique == null ? jk.h(ep7.s1(i).q4.o.f(), kkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(kk.b) : tL_starGiftUnique.getResellAmount(kkVar), new tv9(rvcVar, r8, (byte) 16));
        dla[] dlaVarArr = {dlaVar};
        dlaVar.show();
        return dlaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final rvc rvcVar, f6c f6cVar) {
        jz0[] jz0VarArr;
        jz0 i = le9.i(1, f6cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        f71 f71Var = null;
        textView.setText(on6.M0(2131747338, null));
        textView.setTextSize(1, 20.0f);
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        linearLayout.addView(textView, zdf.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        l98 l98Var = new l98(context, f6cVar);
        l98Var.setForceForceUseCenter(true);
        l98Var.setText(on6.M0(2131747339, null));
        l98Var.setLeftPadding(cm.M(36.0f));
        m7c.X(editTextBoldCursor, i2, f6cVar);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cm.M(16.0f);
        editTextBoldCursor.setPadding(cm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        m7c.C(editTextBoldCursor, j6c.fg, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        editTextBoldCursor.setGravity(on6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new ov0(l98Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, zdf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, zdf.p(-1, -2, 1.0f, v18.D1));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(linearLayout2, zdf.e(-1, -2, 48));
        linearLayout.addView(l98Var, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        m7c.X(textView2, j6c.u6, null);
        l98Var.addView(textView2, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        mi6 mi6Var = new mi6(context, null);
        mi6Var.setText(cm.G2(cm.Q2(on6.M0(2131747341, null), -1, 0, new di1(context, (byte) 18), null), true));
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        linearLayout.addView(mi6Var, zdf.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final f71 f = cyb.f(24, f6cVar, context, true);
        f.i(on6.M0(j > 0 ? 2131747337 : 2131747343, null), false, true);
        linearLayout.addView(f, zdf.o(-1, 48));
        if (j > 0 && z) {
            f71 f2 = cyb.f(24, f6cVar, context, false);
            f2.i(on6.M0(2131747342, null), false, false);
            linearLayout.addView(f2, zdf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            f71Var = f2;
        }
        i.Q = linearLayout;
        final jz0[] jz0VarArr2 = {i};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new jgb(editTextBoldCursor, l98Var, j, z, f, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ofb
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                if (i3 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                f.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                rvcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new rfb(editTextBoldCursor2, jz0VarArr2, (byte) 1));
                return true;
            }
        });
        pfb pfbVar = new pfb(zArr, rvcVar, editTextBoldCursor, f, jz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        f.setOnClickListener(pfbVar);
        if (f71Var != null) {
            f71 f71Var2 = f71Var;
            pfb pfbVar2 = new pfb(zArr, rvcVar, f71Var2, editTextBoldCursor2, jz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            jz0VarArr = jz0VarArr2;
            f71Var2.setOnClickListener(pfbVar2);
        } else {
            jz0VarArr = jz0VarArr2;
        }
        jz0VarArr[0].D();
        jz0VarArr[0].setOnDismissListener(new vl4(editTextBoldCursor2, (byte) 3));
        jz0VarArr[0].show();
        e Q = LaunchActivity.Q();
        cm.g3(new rfb(jz0VarArr, editTextBoldCursor2), Q instanceof zw1 ? ((zw1) Q).ia() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0fad  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0fe3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x1028  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x107d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x10b5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x10db  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x10c2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x1089  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x106b  */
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
    /* JADX WARN: Removed duplicated region for block: B:92:0x0f29 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f3e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0f4b  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jz0 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final f6c f6cVar) {
        jz0 jz0Var;
        jz0[] jz0VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        f6c f6cVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        qy5 qy5Var;
        qy5 c;
        int i3;
        jz0[] jz0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        f6c f6cVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        jz0[] jz0VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        q1c q1cVar;
        q1c q1cVar2;
        q1c q1cVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        byte b;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e S;
        String str;
        int i6;
        qy5 c2;
        q1c q1cVar4;
        jz0[] jz0VarArr4;
        final int i7;
        final jz0[] jz0VarArr5;
        int i8;
        long j4;
        q1c q1cVar5;
        final jz0[] jz0VarArr6;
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
        jz0 jz0Var2 = new jz0(f6cVar, context, false, false);
        jz0Var2.D();
        jz0[] jz0VarArr7 = new jz0[1];
        final LinearLayout k = le9.k(context, 1);
        k.setPadding(0, cm.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, cm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                pm pmVar = new pm(cm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                jz0VarArr = jz0VarArr7;
                jz0Var = jz0Var2;
                bgb bgbVar = new bgb(context, matrix, radialGradient, paint, pmVar);
                pmVar.l(bgbVar);
                pmVar.i(stargiftattributepattern.document, false);
                bgbVar.setOrientation(1);
                xf0 xf0Var = new xf0(context);
                n1(xf0Var.getImageReceiver(), starsTransaction.stargift, v18.p2);
                bgbVar.addView(xf0Var, zdf.t(v18.p2, v18.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    nkf.a(xf0Var);
                    xf0Var.setOnClickListener(new ve((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b2 = ymf.b(context, 20.0f, 0, true, null);
                b2.setTextColor(-1);
                b2.setText(tL_starGiftUnique.title);
                bgbVar.addView(b2, zdf.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b3 = ymf.b(context, 13.0f, 0, false, null);
                b3.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b3.setText(on6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                bgbVar.addView(b3, zdf.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b4 = ymf.b(context, 18.0f, 0, true, null);
                b4.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b4.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b4.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b4, on6.L0(2131744554));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b4, on6.L0(2131744634));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b4, on6.L0(2131744577));
                }
                b4.setText(spannableStringBuilder);
                bgbVar.addView(b4, zdf.t(-2, -2, 17, 0, 11, 0, 17));
                k.addView(bgbVar, zdf.o(-1, -2));
                f6cVar2 = f6cVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = k;
                z3 = z9;
                z4 = z12;
                jz0VarArr2 = jz0VarArr;
                q1c q1cVar6 = new q1c(context2, f6cVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    f6cVar3 = f6cVar2;
                    viewGroup = linearLayout;
                    final jz0[] jz0VarArr8 = jz0VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        jz0VarArr3 = jz0VarArr8;
                        q1c q1cVar7 = q1cVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                q1cVar7.e(on6.L0(2131754216), on6.L0(2131744455));
                                q1cVar3 = q1cVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                q1cVar7.e(on6.L0(2131746825), on6.L0(2131744455));
                                q1cVar3 = q1cVar7;
                            } else {
                                q1cVar3 = q1cVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    q1cVar7.e(on6.L0(2131744485), on6.L0(2131744455));
                                    q1cVar3 = q1cVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            mi6 mi6Var = new mi6(context3, f6cVar3);
                            mi6Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
                            mi6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = j6c.Rc;
                            m7c.X(mi6Var, i11, f6cVar3);
                            m7c.G(mi6Var, i11, f6cVar3);
                            mi6Var.setTextSize(1, 14.0f);
                            mi6Var.setSingleLine(true);
                            mi6Var.setDisablePaddingsOffsetY(true);
                            ae0 ae0Var = new ae0(24.0f, i5, mi6Var);
                            String L02 = on6.L0(z3 ? 2131744452 : 2131744449);
                            pq2 a = zgb.a(24, "fragment");
                            int M = cm.M(16.0f);
                            int M2 = cm.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            ae0Var.b.f0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(ae0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new dgb(jz0VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            mi6Var.setText(spannableStringBuilder2);
                            q1cVar7.m(mi6Var, on6.L0(2131744457));
                            q1cVar3 = q1cVar7;
                        } else {
                            z7 = z3;
                            q1cVar7.e(on6.L0(2131750475), on6.L0(2131744455));
                            q1cVar3 = q1cVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        b = 10;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.date * 1000))), on6.L0(2131744484));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(q1cVar3, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        f71 f71Var = new f71(context4, f6cVar3);
                        f71Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(f71Var, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        jz0 jz0Var3 = jz0Var;
                        jz0Var3.Q = viewGroup3;
                        jz0VarArr3[r3] = jz0Var3;
                        jz0Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        jz0VarArr3[0].D();
                        S = LaunchActivity.S();
                        if (!cm.R1()) {
                        }
                        jz0VarArr3[0].show();
                        return jz0VarArr3[0];
                    }
                    final long n = gl3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        q1cVar6.o(on6.L0(positive ? 2131750118 : 2131749849), i, n, new ifb(jz0VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            q1cVar6.e(j1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(on6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), on6.L0(2131744474));
                        }
                        charSequence = " ";
                        jz0VarArr3 = jz0VarArr8;
                    } else {
                        if (!z13) {
                            final byte b5 = 2;
                            if (z4) {
                                f6cVar3 = f6cVar;
                                q1c q1cVar8 = q1cVar6;
                                charSequence = " ";
                                q1cVar8.j(on6.L0(2131744754), on6.L0(2131744753), new of2(i, context, j, n, jz0VarArr8, f6cVar3, (byte) 7));
                                q1cVar8.o(on6.L0(2131744755), i, n, new ifb(jz0VarArr8, n, (byte) 4));
                                context3 = context;
                                jz0VarArr3 = jz0VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                q1cVar2 = q1cVar8;
                            } else {
                                f6cVar3 = f6cVar;
                                charSequence = " ";
                                if (z2) {
                                    q1cVar6.o(on6.L0(2131744732), i, n, new hfb(jz0VarArr8, starsTransaction, n, (byte) 1));
                                    q1cVar6.o(on6.L0(2131744731), i, ztc.h(i).e(), new Runnable() { // from class: gfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            int i12 = i;
                                            jz0[] jz0VarArr9 = jz0VarArr8;
                                            switch (b6) {
                                                case 0:
                                                    jz0VarArr9[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", ztc.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    jz0VarArr9[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", ztc.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jz0VarArr9[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", ztc.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    q1cVar6.j(on6.L0(2131744730), on6.L0(2131744729), new hfb(jz0VarArr8, starsTransaction, n, (byte) 2));
                                    q1cVar6.e(R0(starsTransaction3.amount), on6.L0(2131744733));
                                    i5 = i;
                                    jz0VarArr3 = jz0VarArr8;
                                    q1cVar2 = q1cVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        q1c q1cVar9 = q1cVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b6 = 1;
                                            q1cVar9.o(on6.L0(2131749849), i, n, new Runnable() { // from class: kfb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b7 = b6;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    jz0[] jz0VarArr9 = jz0VarArr8;
                                                    switch (b7) {
                                                        case 0:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            q1cVar9.e(on6.I(starsTransaction3.premium_gift_months, "Months"), on6.L0(2131744458));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b7 = 2;
                                            jz0VarArr3 = jz0VarArr8;
                                            context3 = context;
                                            q1cVar9.o(on6.L0(2131744457), i, n, new Runnable() { // from class: kfb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b72 = b7;
                                                    Context context5 = context;
                                                    long j6 = n;
                                                    jz0[] jz0VarArr9 = jz0VarArr8;
                                                    switch (b72) {
                                                        case 0:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            jz0VarArr9[0].dismiss();
                                                            if (!muc.C(j6)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(zw1.ka(j6));
                                                                    break;
                                                                }
                                                            } else {
                                                                l21.u(context5, on6.M0(2131744448, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            q1cVar2 = q1cVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        jz0VarArr3 = jz0VarArr8;
                                        q1cVar2 = q1cVar9;
                                    } else {
                                        final byte b8 = 0;
                                        q1cVar6.o(on6.L0(2131744686), i, n, new Runnable() { // from class: kfb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b8;
                                                Context context5 = context;
                                                long j6 = n;
                                                jz0[] jz0VarArr9 = jz0VarArr8;
                                                switch (b72) {
                                                    case 0:
                                                        jz0VarArr9[0].dismiss();
                                                        if (!muc.C(j6)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(zw1.ka(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l21.u(context5, on6.M0(2131744448, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        jz0VarArr9[0].dismiss();
                                                        if (!muc.C(j6)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(zw1.ka(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l21.u(context5, on6.M0(2131744448, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        jz0VarArr9[0].dismiss();
                                                        if (!muc.C(j6)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(zw1.ka(j6));
                                                                break;
                                                            }
                                                        } else {
                                                            l21.u(context5, on6.M0(2131744448, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        q1cVar = q1cVar6;
                                        jz0VarArr3 = jz0VarArr8;
                                        i5 = i;
                                        q1cVar2 = q1cVar;
                                    }
                                }
                            }
                            z7 = z3;
                            q1cVar3 = q1cVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                            }
                            z8 = z7;
                            b = 10;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.date * 1000))), on6.L0(2131744484));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(q1cVar3, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            f71 f71Var2 = new f71(context4, f6cVar3);
                            f71Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(f71Var2, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            jz0 jz0Var32 = jz0Var;
                            jz0Var32.Q = viewGroup32;
                            jz0VarArr3[r3] = jz0Var32;
                            jz0Var32.U0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            jz0VarArr3[0].D();
                            S = LaunchActivity.S();
                            if (!cm.R1()) {
                            }
                            jz0VarArr3[0].show();
                            return jz0VarArr3[0];
                        }
                        long n2 = gl3.n(starsTransaction5.starref_peer);
                        q1cVar6.j(on6.L0(2131744754), on6.L0(2131744753), new ifb(jz0VarArr8, j, (byte) 1));
                        q1cVar6.o(on6.L0(2131744757), i, n2, new ifb(jz0VarArr8, n2, (byte) 2));
                        q1cVar6.o(on6.L0(2131744752), i, n, new ifb(jz0VarArr8, n, (byte) 3));
                        q1cVar6.e(fc.R0(starsTransaction5.starref_commission_permille), on6.L0(2131744756));
                        charSequence = " ";
                        jz0VarArr3 = jz0VarArr8;
                        f6cVar3 = f6cVar;
                    }
                    q1cVar = q1cVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    q1cVar2 = q1cVar;
                    z7 = z3;
                    q1cVar3 = q1cVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    b = 10;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.date * 1000))), on6.L0(2131744484));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(q1cVar3, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    f71 f71Var22 = new f71(context4, f6cVar3);
                    f71Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(f71Var22, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    jz0 jz0Var322 = jz0Var;
                    jz0Var322.Q = viewGroup322;
                    jz0VarArr3[r3] = jz0Var322;
                    jz0Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    jz0VarArr3[0].D();
                    S = LaunchActivity.S();
                    if (!cm.R1()) {
                    }
                    jz0VarArr3[0].show();
                    return jz0VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        b71 b71Var = (b71) ((n1c) q1cVar6.e(on6.L0(2131744744), on6.L0(2131744751)).getChildAt(1)).getChildAt(0);
                        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                        tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        afb.t(i).J(tL_inputSavedStarGiftUser, new ps2((Object) b71Var, i, (Object) context5, (Object) f6cVar2, (byte) 7));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n3 = gl3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        q1cVar6.o(on6.L0(2131744734), i, n3, new ifb(jz0VarArr2, n3, (byte) 5));
                        jz0VarArr3 = jz0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        f6cVar3 = f6cVar;
                        q1cVar2 = q1cVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        q1cVar3 = q1cVar2;
                    } else {
                        jz0VarArr3 = jz0VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        f6cVar3 = f6cVar;
                        q1cVar3 = q1cVar6;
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
                            i8 = 2131750118;
                        } else {
                            String L03 = on6.L0(2131750117);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750118;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            q1cVar6.j(L03, sb.toString(), new e59((Object) context6, i, (Object) str2, (byte) 19));
                        }
                        final long e = ztc.h(i).e();
                        long n4 = gl3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    q1cVar6.e(on6.L0(starsTransaction6.refund ? 2131744746 : 2131744748), on6.L0(2131744751));
                                } else {
                                    q1cVar6.e(on6.L0(starsTransaction6.refund ? 2131744748 : 2131744746), on6.L0(2131744751));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                q1cVar6.e(on6.L0(2131744747), on6.L0(2131744751));
                                j4 = e;
                                n4 = j4;
                            } else {
                                q1cVar6.e(on6.L0(2131744745), on6.L0(2131744751));
                            }
                            j4 = n4;
                            n4 = e;
                        } else if (negative) {
                            q1cVar6.e(on6.L0(starsTransaction6.refund ? 2131744746 : 2131744750), on6.L0(2131744751));
                            j4 = n4;
                            n4 = e;
                        } else {
                            q1cVar6.e(on6.L0(starsTransaction6.refund ? 2131744749 : 2131744746), on6.L0(2131744751));
                            j4 = e;
                        }
                        int i12 = (n4 > e ? 1 : (n4 == e ? 0 : -1));
                        if (i12 != 0) {
                            jz0VarArr6 = jz0VarArr2;
                            final byte b9 = 0;
                            f6cVar3 = f6cVar;
                            q1cVar5 = q1cVar6;
                            viewGroup = linearLayout;
                            i9 = i12;
                            final long j6 = n4;
                            j5 = e;
                            q1cVar5.o(on6.L0(i8), i, j6, new Runnable() { // from class: nfb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j7 = e;
                                    long j8 = j6;
                                    jz0[] jz0VarArr9 = jz0VarArr6;
                                    switch (b10) {
                                        case 0:
                                            jz0VarArr9[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle i13 = ny6.i(j8, "user_id");
                                                if (j8 == j7) {
                                                    i13.putBoolean("my_profile", true);
                                                }
                                                i13.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(i13, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            jz0VarArr9[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle i14 = ny6.i(j8, "user_id");
                                                if (j8 == j7) {
                                                    i14.putBoolean("my_profile", true);
                                                }
                                                i14.putBoolean("open_gifts", true);
                                                S3.presentFragment(new ProfileActivity(i14, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            f6cVar3 = f6cVar;
                            q1cVar5 = q1cVar6;
                            viewGroup = linearLayout;
                            jz0VarArr6 = jz0VarArr2;
                            i9 = i12;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j7 = j5;
                            final byte b10 = 1;
                            final long j8 = j4;
                            final jz0[] jz0VarArr9 = jz0VarArr6;
                            q1cVar5.o(on6.L0(2131749849), i, j8, new Runnable() { // from class: nfb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j72 = j7;
                                    long j82 = j8;
                                    jz0[] jz0VarArr92 = jz0VarArr9;
                                    switch (b102) {
                                        case 0:
                                            jz0VarArr92[0].dismiss();
                                            e S2 = LaunchActivity.S();
                                            if (S2 != null) {
                                                Bundle i13 = ny6.i(j82, "user_id");
                                                if (j82 == j72) {
                                                    i13.putBoolean("my_profile", true);
                                                }
                                                i13.putBoolean("open_gifts", true);
                                                S2.presentFragment(new ProfileActivity(i13, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            jz0VarArr92[0].dismiss();
                                            e S3 = LaunchActivity.S();
                                            if (S3 != null) {
                                                Bundle i14 = ny6.i(j82, "user_id");
                                                if (j82 == j72) {
                                                    i14.putBoolean("my_profile", true);
                                                }
                                                i14.putBoolean("open_gifts", true);
                                                S3.presentFragment(new ProfileActivity(i14, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        q1c q1cVar10 = q1cVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                mq2[] mq2VarArr = new mq2[1];
                                q1cVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), mq2VarArr), on6.L0(2131744474));
                                mq2 mq2Var = mq2VarArr[0];
                                if (mq2Var != null) {
                                    mq2Var.y = j6c.u0(j6c.xi, f6cVar3);
                                }
                            } else {
                                q1cVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(on6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), on6.L0(2131744474));
                            }
                        }
                        i5 = i;
                        q1cVar3 = q1cVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        jz0VarArr3 = jz0VarArr6;
                    } else {
                        f6cVar3 = f6cVar;
                        viewGroup = linearLayout;
                        final jz0[] jz0VarArr10 = jz0VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            q1cVar3 = q1cVar6;
                            charSequence = " ";
                            z7 = z3;
                            jz0VarArr3 = jz0VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? ztc.h(i).e() : j;
                            final long n5 = gl3.n(starsTransaction6.peer.peer);
                            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n5));
                            if (positive) {
                                if (n5 != e2) {
                                    String L04 = on6.L0(2131744732);
                                    Runnable hfbVar = new hfb(jz0VarArr10, starsTransaction6, n5, (byte) 4);
                                    String L05 = (X1 == null || muc.z(X1) || muc.b(n5)) ? null : on6.L0(2131750209);
                                    final byte b11 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: ffb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            jz0[] jz0VarArr11 = jz0VarArr10;
                                            switch (b12) {
                                                case 0:
                                                    jz0 jz0Var4 = jz0VarArr11[0];
                                                    Objects.requireNonNull(jz0Var4);
                                                    new u75(context6, i7, n5, null, new nx9(jz0Var4, (byte) 12)).show();
                                                    break;
                                                default:
                                                    jz0 jz0Var5 = jz0VarArr11[0];
                                                    Objects.requireNonNull(jz0Var5);
                                                    new u75(context6, i7, n5, null, new nx9(jz0Var5, (byte) 12)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    q1cVar4 = q1cVar6;
                                    jz0VarArr5 = jz0VarArr10;
                                    q1cVar4.n(L04, i7, n5, hfbVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    q1cVar4 = q1cVar6;
                                    jz0VarArr5 = jz0VarArr10;
                                }
                                final byte b12 = 0;
                                q1cVar4.o(on6.L0(2131744731), i7, e2, new Runnable() { // from class: gfb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i122 = i7;
                                        jz0[] jz0VarArr92 = jz0VarArr5;
                                        switch (b62) {
                                            case 0:
                                                jz0VarArr92[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", ztc.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                jz0VarArr92[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", ztc.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                jz0VarArr92[0].dismiss();
                                                e S4 = LaunchActivity.S();
                                                if (S4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", ztc.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    S4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                jz0VarArr4 = jz0VarArr5;
                            } else {
                                long j9 = e2;
                                if (n5 != j9) {
                                    final byte b13 = 1;
                                    q1cVar6.o(on6.L0(2131744732), i, j9, new Runnable() { // from class: gfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i122 = i;
                                            jz0[] jz0VarArr92 = jz0VarArr10;
                                            switch (b62) {
                                                case 0:
                                                    jz0VarArr92[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", ztc.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    jz0VarArr92[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", ztc.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    jz0VarArr92[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", ztc.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = on6.L0(2131744731);
                                Runnable hfbVar2 = new hfb(jz0VarArr10, starsTransaction, n5, (byte) 0);
                                String L07 = (X1 == null || muc.z(X1) || muc.b(n5)) ? null : on6.L0(2131750209);
                                final byte b14 = 1;
                                Runnable runnable2 = new Runnable() { // from class: ffb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        jz0[] jz0VarArr11 = jz0VarArr10;
                                        switch (b122) {
                                            case 0:
                                                jz0 jz0Var4 = jz0VarArr11[0];
                                                Objects.requireNonNull(jz0Var4);
                                                new u75(context, i, n5, null, new nx9(jz0Var4, (byte) 12)).show();
                                                break;
                                            default:
                                                jz0 jz0Var5 = jz0VarArr11[0];
                                                Objects.requireNonNull(jz0Var5);
                                                new u75(context, i, n5, null, new nx9(jz0Var5, (byte) 12)).show();
                                                break;
                                        }
                                    }
                                };
                                q1cVar4 = q1cVar6;
                                jz0VarArr4 = jz0VarArr10;
                                q1cVar4.n(L06, i, n5, hfbVar2, L07, runnable2);
                            }
                            jz0[] jz0VarArr11 = jz0VarArr4;
                            charSequence = " ";
                            jz0VarArr3 = jz0VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            q1cVar3 = q1cVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) || (starsTransaction3.flags & 256) == 0) {
                    z8 = z7;
                } else {
                    long n6 = gl3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    z8 = z7;
                    TLRPC.Chat M0 = ep7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        mi6 mi6Var2 = new mi6(context3, f6cVar3);
                        mi6Var2.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
                        mi6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = j6c.Rc;
                        m7c.X(mi6Var2, i13, f6cVar3);
                        m7c.G(mi6Var2, i13, f6cVar3);
                        mi6Var2.setTextSize(1, 14.0f);
                        mi6Var2.setDisablePaddingsOffsetY(true);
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
                                xy5 xy5Var = new xy5(24.0f, i5, mi6Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i16;
                                    c2 = qy5.i(kj4.w(cm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i16;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? qy5.c(kj4.w(cm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    xy5Var.a(6.0f);
                                    xy5Var.b.c0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(xy5Var, 0, spannableString.length(), 33);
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
                        String K = dg2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            ny6.v(sb2, ep7.s1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        hfb hfbVar3 = new hfb(jz0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new egb(hfbVar3), length, spannableStringBuilder3.length(), 33);
                        mi6Var2.setSingleLine(true);
                        mi6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        mi6Var2.setText(spannableStringBuilder3);
                        b = 10;
                        mi6Var2.setOnClickListener(new wya(hfbVar3, b));
                        q1cVar3.m(mi6Var2, on6.L0(starsTransaction3.reaction ? 2131744466 : 2131744467));
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = on6.L0(2131744472);
                            str = starsTransaction3.id;
                            byte b15 = 9;
                            if (str.length() > 25) {
                                b = 9;
                            }
                            q1cVar3.l(L08, str, b, new gab(jz0VarArr3, f6cVar3, b15));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            q1cVar3.e(on6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), on6.L0(2131744478));
                        }
                        q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.date * 1000))), on6.L0(2131744484));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                K0(q1cVar3, i5, starGift2, f6cVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                q1cVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(q1cVar3, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), on6.L0(2131744453));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            mi6 mi6Var3 = new mi6(context4, f6cVar3);
                            m7c.X(mi6Var3, j6c.t6, f6cVar3);
                            m7c.G(mi6Var3, j6c.Rc, f6cVar3);
                            mi6Var3.setTextSize(1, 14.0f);
                            mi6Var3.setText(cm.S2(on6.L0(2131744450), new di1(context4, (byte) 16)));
                            mi6Var3.setGravity(17);
                            viewGroup3222.addView(mi6Var3, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        f71 f71Var222 = new f71(context4, f6cVar3);
                        f71Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            f71Var222.h(on6.L0(2131744446), false);
                        } else {
                            r3 = 0;
                            f71Var222.h(on6.L0(2131747437), false);
                        }
                        viewGroup3222.addView(f71Var222, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        jz0 jz0Var3222 = jz0Var;
                        jz0Var3222.Q = viewGroup3222;
                        jz0VarArr3[r3] = jz0Var3222;
                        jz0Var3222.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            f71Var222.setOnClickListener(new g59(context4, starsTransaction3, (byte) 23));
                        } else {
                            f71Var222.setOnClickListener(new g5(jz0VarArr3, (byte) 4));
                        }
                        jz0VarArr3[0].D();
                        S = LaunchActivity.S();
                        if (!cm.R1() && !cm.v1(S)) {
                            jz0VarArr3[0].T(S);
                        }
                        jz0VarArr3[0].show();
                        return jz0VarArr3[0];
                    }
                }
                b = 10;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = on6.L0(2131744472);
                    str = starsTransaction3.id;
                    byte b152 = 9;
                    if (str.length() > 25) {
                    }
                    q1cVar3.l(L082, str, b, new gab(jz0VarArr3, f6cVar3, b152));
                }
                if (starsTransaction3.floodskip) {
                    q1cVar3.e(on6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), on6.L0(2131744478));
                }
                q1cVar3.e(on6.Z(2131742202, on6.D0().r0().format(new Date(starsTransaction3.date * 1000)), on6.D0().o0().format(new Date(starsTransaction3.date * 1000))), on6.L0(2131744484));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(q1cVar3, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                f71 f71Var2222 = new f71(context4, f6cVar3);
                f71Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(f71Var2222, zdf.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                jz0 jz0Var32222 = jz0Var;
                jz0Var32222.Q = viewGroup32222;
                jz0VarArr3[r3] = jz0Var32222;
                jz0Var32222.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                jz0VarArr3[0].D();
                S = LaunchActivity.S();
                if (!cm.R1()) {
                    jz0VarArr3[0].T(S);
                }
                jz0VarArr3[0].show();
                return jz0VarArr3[0];
            }
        }
        jz0Var = jz0Var2;
        jz0VarArr = jz0VarArr7;
        z2 = z10;
        final xf0 xf0Var2 = new xf0(context);
        if (starsTransaction.premium_gift) {
            o1(xf0Var2, xf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            k.addView(xf0Var2, zdf.t(v18.p2, v18.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            pq2 a2 = lqa.a(100, "search");
            int M3 = cm.M(40.0f);
            int M4 = cm.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            xf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = k;
                    z3 = z9;
                    z4 = z12;
                    z5 = z;
                    j2 = j;
                    f6cVar2 = f6cVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(xf0Var2, xf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(xf0Var2, xf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(xf0Var2, zdf.t(v18.p2, v18.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = k;
                    z5 = z;
                    j2 = j;
                    f6cVar2 = f6cVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            xf0Var2.setRoundRadius(cm.M(50.0f));
                            z4 = z12;
                            xf0Var2.q(qy5.p(vid.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            xf0Var2.setRoundRadius(cm.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                ld0 ld0Var = new ld0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User X12 = ep7.s1(i2).X1(Long.valueOf(j3));
                                    ld0Var.n(X12);
                                    xf0Var2.g(X12, ld0Var);
                                } else {
                                    TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(-j3));
                                    ld0Var.l(M02);
                                    xf0Var2.g(M02, ld0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = gl3.n(peer);
                            ld0 ld0Var2 = new ld0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(xf0Var2, zdf.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        pq2 a3 = lqa.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = cm.M(40.0f);
                        int M6 = cm.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        xf0Var2.setImageDrawable(a3);
                    }
                } else {
                    xf0Var2.setRoundRadius(cm.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = qy5.i(kj4.w(cm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = qy5.c(kj4.w(cm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        qy5Var = null;
                        xf0Var2.k(qy5Var, "100_100", null, null, null, 0);
                        k.addView(xf0Var2, zdf.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: jfb
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : gl3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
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
                                    arrayList3.add(new ug7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.q0().T1(null, LaunchActivity.Q(), f6cVar);
                                PhotoViewer.q0().n1(arrayList3, 0, n7, 0L, 0L, new cgb(xf0Var2, k, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        f6cVar2 = f6cVar;
                        i2 = i;
                        linearLayout = k;
                        j2 = j;
                        xf0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    qy5Var = c;
                    xf0Var2.k(qy5Var, "100_100", null, null, null, 0);
                    k.addView(xf0Var2, zdf.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: jfb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : gl3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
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
                                arrayList3.add(new ug7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.q0().T1(null, LaunchActivity.Q(), f6cVar);
                            PhotoViewer.q0().n1(arrayList3, 0, n7, 0L, 0L, new cgb(xf0Var2, k, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    f6cVar2 = f6cVar;
                    i2 = i;
                    linearLayout = k;
                    j2 = j;
                    xf0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = j6c.d5;
                nk4.w(textView, i3, f6cVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z5, starsTransaction2));
                TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(cm.o());
                m.setGravity(17);
                m7c.X(m, !positive ? j6c.dk : j6c.fk, f6cVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, m, on6.L0(2131744554));
                } else if (starsTransaction2.failed) {
                    m7c.X(m, j6c.fk, f6cVar2);
                    L0(spannableStringBuilder4, m, on6.L0(2131744634));
                } else if (starsTransaction2.pending) {
                    m7c.X(m, j6c.hk, f6cVar2);
                    L0(spannableStringBuilder4, m, on6.L0(2131744577));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, zdf.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User X13 = starsTransaction2.sent_by == null ? null : ep7.s1(i2).X1(Long.valueOf(gl3.n(starsTransaction2.sent_by)));
                        TLRPC.User X14 = starsTransaction2.sent_by == null ? null : ep7.s1(i2).X1(Long.valueOf(gl3.n(starsTransaction2.received_by)));
                        boolean D = muc.D(X13);
                        if (D) {
                            m7c.X(m, j6c.A6, f6cVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            m.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        mi6 mi6Var4 = new mi6(context2);
                        m7c.X(mi6Var4, i3, f6cVar2);
                        mi6Var4.setTextSize(i4, 16.0f);
                        mi6Var4.setGravity(17);
                        m7c.G(mi6Var4, j6c.Rc, f6cVar2);
                        mi6Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = muc.l(X14);
                            L0 = on6.Z(2131754624, objArr);
                        } else {
                            L0 = on6.L0(2131754623);
                        }
                        jz0VarArr2 = jz0VarArr;
                        mi6Var4.setText(TextUtils.concat(cm.V2(L0), " ", cm.G2(cm.S2(on6.L0(2131749322).replace(' ', (char) 160), new mfb(context2, jz0VarArr2)), true)));
                        linearLayout.addView(mi6Var4, zdf.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        jz0VarArr2 = jz0VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            m7c.X(textView2, i3, f6cVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, zdf.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    q1c q1cVar62 = new q1c(context2, f6cVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    mi6 mi6Var5 = new mi6(context2);
                    m7c.X(mi6Var5, i3, f6cVar2);
                    mi6Var5.setTextSize(1, 14.0f);
                    mi6Var5.setGravity(17);
                    m7c.G(mi6Var5, j6c.Rc, f6cVar2);
                    mi6Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) cm.V2(on6.Z(2131744464, fc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == ztc.h(i2).e() || dg2.w(2, ep7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) cm.G2(cm.S2(on6.L0(2131744463).replace(' ', (char) 160), new bo0(j2, i2, (byte) 3)), true));
                    }
                    mi6Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(mi6Var5, zdf.t(-1, -2, 17, 36, 0, 36, 4));
                    jz0VarArr2 = jz0VarArr;
                    q1c q1cVar622 = new q1c(context2, f6cVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                xf0Var2.setImageDrawable(new dcb(xf0Var2, starsTransaction.stargift, 94, 0.44f));
                k.addView(xf0Var2, zdf.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(xf0Var2.getImageReceiver(), starsTransaction.stargift, v18.p2);
                k.addView(xf0Var2, zdf.t(v18.p2, v18.p2, 17, 0, -8, 0, 10));
            }
        }
        f6cVar2 = f6cVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = k;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = j6c.d5;
        nk4.w(textView3, i3, f6cVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z5, starsTransaction2));
        TextView m2 = wz8.m(linearLayout, textView3, zdf.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(cm.o());
        m2.setGravity(17);
        m7c.X(m2, !positive ? j6c.dk : j6c.fk, f6cVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, zdf.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        jz0VarArr2 = jz0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            m7c.X(textView22, i3, f6cVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, zdf.t(-1, -2, 17, 36, 0, 36, 4));
        }
        q1c q1cVar6222 = new q1c(context2, f6cVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, f6c f6cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, f6cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, f6c f6cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ep7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, f6cVar);
    }

    @Override // yb5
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fo0Var2 != null ? fo0Var2.e : 0.0f)) * cm.M(44.0f)));
    }

    @Override // yb5
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        e2b e2bVar = this.Y;
        this.i0 = e2bVar != null && e2bVar.i0;
        bn9 bn9Var = this.c;
        if (bn9Var != null && this.T >= 0) {
            this.U -= bn9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        bn9 bn9Var = this.c;
        if (bn9Var == null || this.Y == null || bn9Var.getLayoutParams() == null) {
            return;
        }
        int z = y40.z(48.0f, this.f0, -cm.M(8.0f));
        int z2 = y40.z(48.0f, this.g0, -cm.M(8.0f));
        cm.y3(this.c, 0, z, 0, z2);
        bn9 bn9Var2 = this.c;
        int i = -z;
        bn9Var2.setPadding(bn9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, ksc kscVar) {
        bn9 bn9Var;
        w1("FILL_BEFORE");
        e2b e2bVar = this.Y;
        boolean z = e2bVar != null && e2bVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        afb v = afb.v(this.currentAccount, false);
        wb wbVar = (wb) super.v0(getParentActivity());
        zqc zqcVar = new zqc(-2);
        zqcVar.c = wbVar;
        arrayList.add(zqcVar);
        arrayList.add(zqc.k(this.m0));
        f71 f71Var = this.v0;
        if (f71Var != null) {
            f71Var.setVisibility(getMessagesController().q4.G2.f ? 0 : 8);
        }
        arrayList.add(zqc.E(null));
        if (getMessagesController().q4.M2.f) {
            arrayList.add(bc.i(-4, getThemedColor(j6c.dk), ic2.i0(on6.M0(2131743288, null)), on6.M0(2131743289, null)));
            arrayList.add(zqc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(zqc.v(on6.M0(2131744727, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = wgb.b;
                zqc M = zqc.M(wgb.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(zqc.q(arrayList.size(), 33));
            } else if (!v.y) {
                zqc c = zqc.c(-3, R.drawable.arrow_more, on6.M0(2131744726, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zqc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(zqc.n(this.Z, -2));
            if (z && (bn9Var = this.c) != null) {
                bn9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(zqc.m(this.k0));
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
        zqc G;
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
        final fgb fgbVar;
        final jz0[] jz0VarArr;
        final int i5;
        ?? r5;
        e S;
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
            afb.v(this.currentAccount, false).r();
            y65.b1(true, kl0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            afb.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ti1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(rgb.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                afb.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new tm7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.J(wgb.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            f6c resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            jz0 i8 = wz8.i(parentActivity, false, 1, resourceProvider);
            jz0[] jz0VarArr2 = new jz0[1];
            LinearLayout m = nk4.m(parentActivity, 1);
            m.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, zdf.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            fgb fgbVar2 = new fgb(zArr3, jz0VarArr2);
            v18.f(i7).a(fgbVar2, v18.D3);
            long n = gl3.n(starsSubscription.peer);
            xf0 xf0Var = new xf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = ep7.s1(i7).X1(Long.valueOf(n));
                String r = muc.r(X1);
                boolean v = muc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = ep7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                xf0Var.setRoundRadius(cm.M(21.0f));
                zArr2 = zArr;
                xf0Var.q(qy5.p(vid.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                xf0Var.setRoundRadius(cm.M(50.0f));
                ld0 ld0Var = new ld0((f6c) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = ep7.s1(i7).M0(Long.valueOf(-n));
                    ld0Var.p(M02);
                    xf0Var.g(M02, ld0Var);
                    frameLayout.addView(xf0Var, zdf.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    m7c.x(frameLayout, drawable, j6c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, zdf.e(28, 28, 17));
                        imageView.setTranslationX(cm.M(34.0f));
                        imageView.setTranslationY(cm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, zdf.e(28, 28, 17));
                        imageView2.setTranslationX(cm.M(34.0f));
                        imageView2.setTranslationY(cm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    nk4.w(textView, j6c.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(on6.M0(2131744495, null));
                    }
                    m.addView(textView, zdf.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    m7c.X(textView2, j6c.v6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, on6.a0(null, null, 2131744507, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, on6.a0(null, null, 2131744507, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 4));
                    q1c q1cVar = new q1c(parentActivity, resourceProvider);
                    mi6 mi6Var = new mi6(parentActivity, resourceProvider);
                    mi6Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
                    mi6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = j6c.Rc;
                    m7c.X(mi6Var, i10, resourceProvider);
                    m7c.G(mi6Var, i10, resourceProvider);
                    mi6Var.setTextSize(1, 14.0f);
                    mi6Var.setSingleLine(true);
                    mi6Var.setDisablePaddingsOffsetY(true);
                    ae0 ae0Var = new ae0(24.0f, i7, mi6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = ep7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || muc.z(X12);
                        str4 = muc.r(X12);
                        ae0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = ep7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        ae0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new ggb(jz0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    mi6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        q1cVar.m(mi6Var, on6.M0(i2 < 0 ? 2131744519 : z ? 2131744529 : 2131744534, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        q1cVar.g(on6.M0(z ? 2131744527 : 2131744532, null), starsSubscription.title, null, null);
                    }
                    q1cVar.g(on6.M0(2131744500, str3), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), on6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744493;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744494 : 2131744492;
                    }
                    q1cVar.g(on6.M0(i4, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), on6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(q1cVar, zdf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    mi6 mi6Var2 = new mi6(activity2, resourceProvider);
                    int i11 = j6c.t6;
                    m7c.X(mi6Var2, i11, resourceProvider);
                    m7c.G(mi6Var2, i10, resourceProvider);
                    mi6Var2.setTextSize(1, 14.0f);
                    mi6Var2.setText(cm.Q2(on6.M0(2131744450, null), -1, 0, new p9(activity2, (byte) 5), null));
                    mi6Var2.setGravity(17);
                    m.addView(mi6Var2, zdf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        fgbVar = fgbVar2;
                        jz0VarArr = jz0VarArr2;
                        i5 = i7;
                        mi6 mi6Var3 = new mi6(activity2, resourceProvider);
                        m7c.X(mi6Var3, i11, resourceProvider);
                        m7c.G(mi6Var3, i10, resourceProvider);
                        mi6Var3.setTextSize(1, 14.0f);
                        mi6Var3.setText(on6.a0(null, null, 2131744509, on6.u(starsSubscription.until_date, false)));
                        mi6Var3.setSingleLine(false);
                        mi6Var3.setMaxLines(4);
                        mi6Var3.setGravity(17);
                        m.addView(mi6Var3, zdf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            f71 f71Var = new f71(resourceProvider, activity2, true);
                            f71Var.setRoundRadius(24);
                            r5 = 0;
                            f71Var.i(on6.M0(2131744535, null), false, true);
                            m.addView(f71Var, zdf.o(-1, 48));
                            f71Var.setOnClickListener(new ma3(f71Var, starsSubscription, i5, jz0VarArr, resourceProvider, zArr2, activity2));
                            i8.Q = m;
                            jz0VarArr[r5] = i8;
                            i8.U0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ufb
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    v18.f(i5).n(fgbVar, v18.D3);
                                }
                            });
                            jz0VarArr[r5].D();
                            S = LaunchActivity.S();
                            if (!cm.R1() && !cm.v1(S)) {
                                jz0VarArr[r5].T(S);
                            }
                            jz0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        mi6 mi6Var4 = new mi6(activity2, resourceProvider);
                        m7c.X(mi6Var4, i11, resourceProvider);
                        m7c.G(mi6Var4, i10, resourceProvider);
                        mi6Var4.setTextSize(1, 14.0f);
                        mi6Var4.setText(on6.a0(null, null, z2 ? 2131744530 : 2131744505, on6.u(starsSubscription.until_date, false)));
                        mi6Var4.setSingleLine(false);
                        mi6Var4.setMaxLines(4);
                        mi6Var4.setGravity(17);
                        m.addView(mi6Var4, zdf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        f71 f71Var2 = new f71(resourceProvider, activity2, true);
                        f71Var2.i(on6.M0(z2 ? 2131744531 : 2131744506, null), false, true);
                        m.addView(f71Var2, zdf.o(-1, 48));
                        fgbVar = fgbVar2;
                        jz0VarArr = jz0VarArr2;
                        sfb sfbVar = new sfb(f71Var2, i7, starsSubscription, jz0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        f71Var2.setOnClickListener(sfbVar);
                    } else {
                        fgbVar = fgbVar2;
                        jz0VarArr = jz0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            mi6 mi6Var5 = new mi6(activity2, resourceProvider);
                            m7c.X(mi6Var5, j6c.fk, resourceProvider);
                            m7c.G(mi6Var5, i10, resourceProvider);
                            mi6Var5.setTextSize(1, 14.0f);
                            mi6Var5.setText(on6.M0(z ? 2131744528 : 2131744533, null));
                            mi6Var5.setSingleLine(false);
                            mi6Var5.setMaxLines(4);
                            mi6Var5.setGravity(17);
                            m.addView(mi6Var5, zdf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            mi6 mi6Var6 = new mi6(activity2, resourceProvider);
                            m7c.X(mi6Var6, j6c.fk, resourceProvider);
                            m7c.G(mi6Var6, i10, resourceProvider);
                            mi6Var6.setTextSize(1, 14.0f);
                            mi6Var6.setText(on6.M0(2131744522, null));
                            mi6Var6.setSingleLine(false);
                            mi6Var6.setMaxLines(4);
                            mi6Var6.setGravity(17);
                            m.addView(mi6Var6, zdf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                f71 f71Var3 = new f71(resourceProvider, activity2, true);
                                f71Var3.i(on6.M0(2131744504, null), false, true);
                                m.addView(f71Var3, zdf.o(-1, 48));
                                f71Var3.setOnClickListener(new we(f71Var3, starsSubscription, i5, jz0VarArr, chat4, str2));
                            }
                        } else {
                            mi6 mi6Var7 = new mi6(activity2, resourceProvider);
                            m7c.X(mi6Var7, i11, resourceProvider);
                            m7c.G(mi6Var7, i10, resourceProvider);
                            mi6Var7.setTextSize(1, 14.0f);
                            mi6Var7.setText(on6.a0(null, null, 2131744525, on6.u(starsSubscription.until_date, false)));
                            mi6Var7.setSingleLine(false);
                            mi6Var7.setMaxLines(4);
                            mi6Var7.setGravity(17);
                            m.addView(mi6Var7, zdf.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final f71 f71Var4 = new f71(resourceProvider, activity2, false);
                            f71Var4.i(on6.M0(2131744526, null), false, true);
                            f71Var4.setTextColorKey(j6c.fk);
                            m.addView(f71Var4, zdf.o(-1, 48));
                            f71Var4.setOnClickListener(new View.OnClickListener() { // from class: tfb
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final f71 f71Var5 = f71Var4;
                                    if (f71Var5.U) {
                                        return;
                                    }
                                    f71Var5.setLoading(true);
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
                                    final jz0[] jz0VarArr3 = jz0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: yfb
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            cm.f3(new d5a(i12, f71Var5, tLObject, starsSubscription2, z4, z5, jz0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.Q = m;
                    jz0VarArr[r5] = i8;
                    i8.U0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ufb
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            v18.f(i5).n(fgbVar, v18.D3);
                        }
                    });
                    jz0VarArr[r5].D();
                    S = LaunchActivity.S();
                    if (!cm.R1()) {
                        jz0VarArr[r5].T(S);
                    }
                    jz0VarArr[r5].show();
                }
                TLRPC.User X13 = ep7.s1(i7).X1(Long.valueOf(n));
                ld0Var.q(X13);
                xf0Var.g(X13, ld0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(xf0Var, zdf.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            m7c.x(frameLayout, drawable3, j6c.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            nk4.w(textView3, j6c.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, zdf.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            m7c.X(textView22, j6c.v6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, zdf.t(-1, -2, 17, 20, 0, 20, 4));
            q1c q1cVar2 = new q1c(parentActivity, resourceProvider);
            mi6 mi6Var8 = new mi6(parentActivity, resourceProvider);
            mi6Var8.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
            mi6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = j6c.Rc;
            m7c.X(mi6Var8, i102, resourceProvider);
            m7c.G(mi6Var8, i102, resourceProvider);
            mi6Var8.setTextSize(1, 14.0f);
            mi6Var8.setSingleLine(true);
            mi6Var8.setDisablePaddingsOffsetY(true);
            ae0 ae0Var2 = new ae0(24.0f, i7, mi6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(ae0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new ggb(jz0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            mi6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            q1cVar2.g(on6.M0(2131744500, str3), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), on6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744493;
            q1cVar2.g(on6.M0(i4, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), on6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(q1cVar2, zdf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            mi6 mi6Var22 = new mi6(activity22, resourceProvider);
            int i112 = j6c.t6;
            m7c.X(mi6Var22, i112, resourceProvider);
            m7c.G(mi6Var22, i102, resourceProvider);
            mi6Var22.setTextSize(1, 14.0f);
            mi6Var22.setText(cm.Q2(on6.M0(2131744450, null), -1, 0, new p9(activity22, (byte) 5), null));
            mi6Var22.setGravity(17);
            m.addView(mi6Var22, zdf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.Q = m;
            jz0VarArr[r5] = i8;
            i8.U0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ufb
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    v18.f(i5).n(fgbVar, v18.D3);
                }
            });
            jz0VarArr[r5].D();
            S = LaunchActivity.S();
            if (!cm.R1()) {
            }
            jz0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (ep7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new vgb(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new vgb(context, this.resourceProvider).show();
    }

    public final void X0() {
        afb.v(this.currentAccount, false).r();
        y65.b1(true, kl0.a(this.currentAccount).b());
    }

    public final void Y0(zqc zqcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d51.b0(this).I(R.raw.stars_topup, on6.M0(2131744683, null), cm.V2(on6.G((int) zqcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                afb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d51.b0(this).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
            }
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.K = false;
        this.I = cm.M(238.0f);
        e2b e2bVar = new e2b(context);
        this.Y = e2bVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        e2bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            aw5 aw5Var = this.parentLayout;
            this.f0 = (aw5Var == null || !((ActionBarLayout) aw5Var).W0) ? cm.m : 0;
            this.g0 = cm.n;
        }
        this.Y.setGeometry(new kf8(this, (byte) 27));
        this.Y.A(-y40.z(48.0f, this.f0, -cm.M(8.0f)), -y40.z(48.0f, this.g0, -cm.M(8.0f)));
        e2b e2bVar2 = this.Y;
        e2bVar2.getClass();
        byte b2 = 9;
        this.Z = new l69(b2, context, e2bVar2);
        this.X = new ehb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new l69((byte) 10, context, this);
        super.createView(context);
        xb5 xb5Var = this.s;
        getBaseSimpleGlass().j(xb5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yh0(this, new agb(xb5Var, b), b2);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        e2b e2bVar3 = this.Y;
        e2bVar3.addView(this.a0, e2bVar3.indexOfChild(view), zdf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        efb efbVar = new efb(this, b);
        i83 i83Var = i83.h;
        fo0 fo0Var = new fo0(0, efbVar, i83Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new efb(this, c3 == true ? 1 : 0), i83Var, 380L, false);
        this.d0 = new fo0(2, new efb(this, (byte) 2), i83Var, 380L, false);
        fo0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.K(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new kgb(this, b));
        z1();
        hn0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(pfe.l(this.resourceProvider));
        c4.r(cm.M(9.66f));
        c4.s(cm.M(18.0f));
        view.setBackground(c4);
        aw5 aw5Var2 = this.parentLayout;
        if (aw5Var2 != null && ((ActionBarLayout) aw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        m15 m15Var = new m15(context, 1, 2);
        this.W = m15Var;
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, zdf.d(v18.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(on6.M0(2131743735, null), cm.G2(cm.Q2(on6.M0(2131743732, null), -1, 0, new di1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83Var);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setOnItemClickListener(new fj9(this, (byte) 12));
        jr4 jr4Var = new jr4(getParentActivity());
        this.l0 = jr4Var;
        this.s.addView(jr4Var, zdf.c(-1.0f, -1));
        afb v = afb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cm.M(24.0f), 0, cm.M(10.0f));
        ko koVar = new ko(getParentActivity(), false, true, false);
        this.o0 = koVar;
        koVar.setTypeface(cm.o());
        this.o0.setTextSize(cm.M(32.0f));
        this.o0.setGravity(17);
        m7c.U(this.o0, j6c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        xy5 xy5Var = new xy5(42.0f, this.currentAccount, this.o0);
        bi9 bi9Var = new bi9(R.raw.star_reaction, cm.M(42.0f), cm.M(42.0f));
        ImageReceiver imageReceiver = xy5Var.b;
        imageReceiver.f0(bi9Var);
        imageReceiver.L(2);
        xy5Var.f = false;
        xy5Var.h = -cm.M(3.0f);
        this.n0.setSpan(xy5Var, 0, 1, 33);
        this.m0.addView(this.o0, zdf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(on6.M0(2131742209, null));
        m7c.X(this.p0, j6c.t6, this.resourceProvider);
        this.m0.addView(this.p0, zdf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        la6 la6Var = new la6((byte) 28, getParentActivity(), this);
        this.r0 = la6Var;
        frameLayout2.addView(la6Var);
        f71 f71Var = new f71(this.resourceProvider, getParentActivity(), true);
        this.s0 = f71Var;
        f71Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: lfb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.V0(context2);
                        break;
                    default:
                        fhbVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, zdf.e(-1, 48, v18.D1));
        y6c y6cVar = new y6c((byte) 19, getParentActivity(), this);
        this.t0 = y6cVar;
        frameLayout2.addView(y6cVar);
        f71 f71Var2 = new f71(this.resourceProvider, getParentActivity(), true);
        this.u0 = f71Var2;
        f71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new mq2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131744489, null));
        this.u0.i(spannableStringBuilder, false, true);
        f71 f71Var3 = this.u0;
        final char c5 = c2 == true ? 1 : 0;
        f71Var3.setOnClickListener(new View.OnClickListener(this) { // from class: lfb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c5;
                Context context2 = context;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.V0(context2);
                        break;
                    default:
                        fhbVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, zdf.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        f71 f71Var4 = new f71(this.resourceProvider, getParentActivity(), true);
        this.q0 = f71Var4;
        f71Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new mq2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131744546, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: qfb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.presentFragment(new xu0(0, fhbVar.getUserConfig().e()));
                        break;
                    default:
                        fhbVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, zdf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, zdf.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        f71 f71Var5 = new f71(this.resourceProvider, getParentActivity(), false);
        this.v0 = f71Var5;
        f71Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new mq2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) on6.M0(2131743733, null));
        this.v0.i(spannableStringBuilder3, false, true);
        f71 f71Var6 = this.v0;
        final char c6 = c == true ? 1 : 0;
        f71Var6.setOnClickListener(new View.OnClickListener(this) { // from class: qfb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.presentFragment(new xu0(0, fhbVar.getUserConfig().e()));
                        break;
                    default:
                        fhbVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, zdf.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        hv0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.y3;
        int i4 = v18.D3;
        int i5 = v18.C3;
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
            afb v = afb.v(this.currentAccount, false);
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
        if (i == v18.B3) {
            x1();
        } else if (i == v18.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        e2b e2bVar = this.Y;
        return e2bVar == null || motionEvent == null || e2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // yb5
    public final void o0() {
        e2b e2bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (e2bVar = this.Y) != null && this.e0 != -1) {
            e2bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.y3);
        v18.f(this.currentAccount).b(this, v18.B3);
        v18.f(this.currentAccount).b(this, v18.C3);
        v18.f(this.currentAccount).b(this, v18.D3);
        v18.f(this.currentAccount).b(this, v18.F3);
        afb.v(this.currentAccount, false).Q(true);
        afb.v(this.currentAccount, false).P();
        afb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        bn9 bn9Var = this.c;
        if (bn9Var != null) {
            bn9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.y3);
        v18.f(this.currentAccount).n(this, v18.B3);
        v18.f(this.currentAccount).n(this, v18.C3);
        v18.f(this.currentAccount).n(this, v18.D3);
        v18.f(this.currentAccount).n(this, v18.F3);
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m15 m15Var = this.W;
        if (m15Var != null) {
            m15Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m15 m15Var = this.W;
        if (m15Var != null) {
            m15Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // yb5
    public final void p0() {
        this.s.addView(this.Y, zdf.c(-1.0f, -1));
        this.Y.v(this.c, new efb(this, (byte) 3));
        e2b e2bVar = this.Y;
        ehb ehbVar = this.X;
        e2bVar.y(ehbVar, ehbVar.b, new ffa((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // yb5
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new zx8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // yb5
    public final ug6 s0(Context context) {
        e2b e2bVar = this.Y;
        e2bVar.getClass();
        return new zi2((Object) e2bVar, (byte) 5);
    }

    @Override // yb5
    public final wcb t0() {
        return new lgb(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // yb5
    public final View v0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = wz8.p("Stars event=", str, " row=");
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
            l69 l69Var = this.Z;
            p.append((l69Var == null || l69Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            l69 l69Var2 = this.Z;
            p.append(l69Var2 == null ? 0 : l69Var2.getTop());
            p.append(" boundaryHeight=");
            l69 l69Var3 = this.Z;
            p.append(l69Var3 != null ? l69Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            e2b e2bVar = this.Y;
            if (e2bVar.a) {
                e2bVar.b = Math.max(e2bVar.b, 30);
                e2bVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // yb5
    public final float x0() {
        bn9 bn9Var = this.c;
        if (bn9Var == null) {
            return 0.0f;
        }
        return bn9Var.getY();
    }

    public final void x1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        afb v = afb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(on6.M0(v.m().amount > 0 ? 2131744674 : 2131744675, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // yb5
    public final View y0() {
        return this.Y;
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        la6 la6Var = this.r0;
        if (z2) {
            la6Var.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: xfb
                public final /* synthetic */ fhb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    fhb fhbVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                fhbVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                fhbVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: xfb
                public final /* synthetic */ fhb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    fhb fhbVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                fhbVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                fhbVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        la6Var.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = cm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
