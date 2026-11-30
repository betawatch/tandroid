// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pg1 extends e35 implements hq7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public a72 V;
    public wb W;

    public pg1(long j) {
        this.S = j;
        this.N = true;
        this.M = hl.M(60.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0569  */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, trb trbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        de0 de0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final nx0 h = jl9.h(1, trbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, rwe.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var2 = new de0(context);
        de0Var2.setRoundRadius(hl.M(30.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(X1);
        de0Var2.g(X1, rb0Var);
        c3f.a(de0Var2);
        frameLayout2.addView(de0Var2, rwe.e(60, 60, lq7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = hl.M(10.0f);
            int i3 = xrb.h5;
            ShapeDrawable b0 = xrb.b0(M, xrb.v0(i3, trbVar));
            rsb M2 = vsb.M(i3);
            frameLayout3.setBackground(b0);
            vsb.j(frameLayout3, b0, M2, null, trbVar);
            frameLayout3.setPadding(hl.M(1.33f), hl.M(1.33f), hl.M(1.33f), hl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = hl.M(10.0f);
            int i4 = xrb.lk;
            ShapeDrawable b02 = xrb.b0(M3, xrb.v0(i4, trbVar));
            rsb M4 = vsb.M(i4);
            textView2.setBackground(b02);
            vsb.j(textView2, b02, M4, null, trbVar);
            textView2.setTypeface(hl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(hl.M(5.33f), 0, hl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) h3b.H0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(h3b.T0(sb.toString(), 0.75f, new gn2[1]));
            frameLayout3.addView(textView2, rwe.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = se4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-hl.M(2.0825f));
        int i5 = xrb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(k, i5, trbVar, mode);
        frameLayout.addView(k, rwe.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, rwe.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        de0 de0Var3 = new de0(context);
        de0Var3.setRoundRadius(hl.M(30.0f));
        frameLayout4.addView(de0Var3, rwe.e(60, 60, lq7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = hl.M(10.0f);
        int i6 = xrb.h5;
        Drawable b03 = xrb.b0(M5, xrb.v0(i6, trbVar));
        rsb M6 = vsb.M(i6);
        frameLayout5.setBackground(b03);
        vsb.j(frameLayout5, b03, M6, null, trbVar);
        frameLayout5.setPadding(hl.M(1.33f), hl.M(1.33f), hl.M(1.33f), hl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = hl.M(10.0f);
        int i7 = xrb.Fi;
        Drawable b04 = xrb.b0(M7, xrb.v0(i7, trbVar));
        rsb M8 = vsb.M(i7);
        textView3.setBackground(b04);
        vsb.j(textView3, b04, M8, null, trbVar);
        textView3.setTypeface(hl.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(hl.M(5.33f), 0, hl.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) cc.I0(starrefprogram.commission_permille)));
        gn2 gn2Var = new gn2(R.drawable.msg_link_1, 0);
        gn2Var.I = 0.65f;
        gn2Var.J = 0.65f;
        gn2Var.H = 0.7f;
        float M9 = hl.M(-2.0f);
        float M10 = hl.M(0.0f);
        gn2Var.r = M9;
        gn2Var.s = M10;
        spannableString.setSpan(gn2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, rwe.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, rwe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = xrb.G6;
        vsb.X(textView4, i8, trbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(xd6.M0(2131752461, null));
        textView4.setTypeface(hl.o());
        i2.addView(textView4, rwe.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = hl.M(28.0f);
        int i9 = xrb.a7;
        ShapeDrawable b05 = xrb.b0(M11, xrb.v0(i9, trbVar));
        rsb M12 = vsb.M(i9);
        linearLayout2.setBackground(b05);
        vsb.j(linearLayout2, b05, M12, null, trbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        vsb.X(textView5, i8, trbVar);
        textView5.setText(xd6.a0(null, null, 2131752460, ig3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, rwe.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = xrb.r5;
        vsb.s(imageView, i10, trbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, rwe.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, rwe.t(-2, 28, 1, 4, 0, 4, 0));
        c3f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        vsb.X(textView6, i8, trbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        lq7.i(textView6);
        SpannableString spannableString2 = new SpannableString(h3b.H0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new xbc(hl.o()), 0, spannableString2.length(), 33);
        textView6.setText(h3b.a1(false, xd6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = tn8.m(i2, textView6, rwe.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        vsb.X(m, i8, trbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        lq7.i(m);
        String r = jfc.r(X1);
        String I0 = cc.I0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = xd6.M0(2131752468, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = xd6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = I0;
                objArr[2] = G;
                m.setText(bw3.m(hl.T2(xd6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(m, rwe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    vsb.X(textView7, i8, trbVar);
                    textView7.setTextSize(1, 14.0f);
                    jl9.p(textView7, 17, null, 2131752453);
                    i2.addView(textView7, rwe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = xrb.b0(hl.M(28.0f), xrb.v0(i9, trbVar));
                    rsb M13 = vsb.M(i9);
                    linearLayout3.setBackground(b06);
                    vsb.j(linearLayout3, b06, M13, null, trbVar);
                    int M14 = hl.M(28.0f);
                    int v0 = xrb.v0(i9, trbVar);
                    int v02 = xrb.v0(i9, trbVar);
                    int i12 = xrb.i6;
                    int v = xrb.v(v02, xrb.v0(i12, trbVar));
                    hf0 i0 = xrb.i0(M14, M14, M14, M14, v0, v, v);
                    rsb M15 = vsb.M(i9);
                    rsb p = vsb.p(i9, i12);
                    linearLayout3.setBackground(i0);
                    vsb.j(linearLayout3, i0, M15, p, trbVar);
                    de0 de0Var4 = new de0(context);
                    de0Var4.setRoundRadius(hl.M(14.0f));
                    linearLayout3.addView(de0Var4, rwe.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    vsb.X(textView8, i8, trbVar);
                    linearLayout3.addView(textView8, rwe.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    vsb.s(imageView2, i10, trbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, rwe.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, rwe.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    de0Var = de0Var4;
                    textView = textView8;
                } else {
                    de0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                d51 d51Var = new d51(trbVar, context, true);
                d51Var.i(xd6.M0(2131752475, null), false, true);
                i2.addView(d51Var, rwe.o(-1, 48));
                v86 v86Var = new v86(context, trbVar);
                v86Var.setText(hl.O2(xd6.M0(2131752474, null), -1, 0, new zf1(context, (byte) 0), null));
                v86Var.setGravity(17);
                v86Var.setTextSize(1, 12.0f);
                vsb.X(v86Var, xrb.B6, trbVar);
                vsb.G(v86Var, xrb.Xc, trbVar);
                i2.addView(v86Var, rwe.t(-1, -2, 49, 14, 14, 14, 6));
                h.O = i2;
                final byte b = 0;
                de0Var2.setOnClickListener(new View.OnClickListener() { // from class: ag1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        nx0 nx0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    nx0Var.dismiss();
                                    S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    nx0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new kg1(bundle, nx0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                d51Var.setOnClickListener(new bg1(d51Var, jArr, i, starrefprogram, h, j, z, context, trbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                u97 u97Var = new u97((Object) jArr, i, (Object) de0Var3, (Object) de0Var, (Object) textView, (byte) 7);
                u97Var.run();
                if (linearLayout != null) {
                    kt0.g(i).n();
                    kt0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new be(i, h, trbVar, linearLayout4, jArr, u97Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ag1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        nx0 nx0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    nx0Var.dismiss();
                                    S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    nx0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new kg1(bundle, nx0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.L(i6);
                h.show();
            }
            G = xd6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = I0;
        objArr2[2] = G;
        m.setText(bw3.m(hl.T2(xd6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(m, rwe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        d51 d51Var2 = new d51(trbVar, context, true);
        d51Var2.i(xd6.M0(2131752475, null), false, true);
        i2.addView(d51Var2, rwe.o(-1, 48));
        v86 v86Var2 = new v86(context, trbVar);
        v86Var2.setText(hl.O2(xd6.M0(2131752474, null), -1, 0, new zf1(context, (byte) 0), null));
        v86Var2.setGravity(17);
        v86Var2.setTextSize(1, 12.0f);
        vsb.X(v86Var2, xrb.B6, trbVar);
        vsb.G(v86Var2, xrb.Xc, trbVar);
        i2.addView(v86Var2, rwe.t(-1, -2, 49, 14, 14, 14, 6));
        h.O = i2;
        final byte b3 = 0;
        de0Var2.setOnClickListener(new View.OnClickListener() { // from class: ag1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                nx0 nx0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            nx0Var.dismiss();
                            S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            nx0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new kg1(bundle, nx0Var));
                            break;
                        }
                        break;
                }
            }
        });
        d51Var2.setOnClickListener(new bg1(d51Var2, jArr, i, starrefprogram, h, j, z, context, trbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        u97 u97Var2 = new u97((Object) jArr, i, (Object) de0Var3, (Object) de0Var, (Object) textView, (byte) 7);
        u97Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ag1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                nx0 nx0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            nx0Var.dismiss();
                            S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            nx0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new kg1(bundle, nx0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.L(i6);
        h.show();
    }

    public static nx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, trb trbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        nx0 nx0Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        TL_payments.connectedBotStarRef connectedbotstarref2;
        if (connectedbotstarref == null || context == null) {
            return null;
        }
        nx0 h = jl9.h(1, trbVar, context, false);
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = jl9.i(context, 1);
        i5.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = xrb.K(hl.M(40.0f), xrb.v0(connectedbotstarref.revoked ? xrb.nk : xrb.Fi, trbVar));
        rsb M = vsb.M(connectedbotstarref.revoked ? xrb.nk : xrb.Fi);
        view.setBackground(K);
        vsb.j(view, K, M, null, trbVar);
        frameLayout.addView(view, rwe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, rwe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = hl.M(50.0f);
            int i6 = xrb.h5;
            Drawable b0 = xrb.b0(M2, xrb.v0(i6, trbVar));
            rsb M3 = vsb.M(i6);
            frameLayout2.setBackground(b0);
            vsb.j(frameLayout2, b0, M3, null, trbVar);
            frameLayout.addView(frameLayout2, rwe.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(hl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = xrb.b0(hl.M(9.5f), xrb.v0(connectedbotstarref.revoked ? xrb.nk : xrb.lk, trbVar));
            rsb M4 = vsb.M(connectedbotstarref.revoked ? xrb.nk : xrb.lk);
            textView.setBackground(b02);
            vsb.j(textView, b02, M4, null, trbVar);
            textView.setTextColor(-1);
            textView.setPadding(hl.M(6.66f), 0, hl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            gn2 gn2Var = new gn2(R.drawable.mini_reply_user, 0);
            gn2Var.I = 0.937f;
            gn2Var.J = 0.937f;
            float f = -hl.M(1.33f);
            float M5 = hl.M(1.0f);
            gn2Var.r = f;
            gn2Var.s = M5;
            gn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, rwe.d(-1, 19.0f, lq7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, rwe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = xrb.G6;
        vsb.X(textView2, i7, trbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131752449, null));
        textView2.setTypeface(hl.o());
        i5.addView(textView2, rwe.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = hl.M(28.0f);
        int i8 = xrb.a7;
        ShapeDrawable b03 = xrb.b0(M6, xrb.v0(i8, trbVar));
        rsb M7 = vsb.M(i8);
        linearLayout3.setBackground(b03);
        vsb.j(linearLayout3, b03, M7, null, trbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(14.0f));
        rb0 rb0Var = new rb0((trb) null);
        linearLayout3.addView(de0Var, rwe.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        vsb.X(textView3, i7, trbVar);
        textView3.setText(ig3.k(i, connectedbotstarref.bot_id));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout3.addView(textView3, rwe.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = xrb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView2, i9, trbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, rwe.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, rwe.t(-2, 28, 1, 4, 0, 4, 0));
        c3f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        vsb.X(textView4, i7, trbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(hl.T2(xd6.M0(2131752451, null)));
            nx0Var = h;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String I0 = cc.I0(i10);
                String r = jfc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                nx0Var = h;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = xd6.M0(2131752468, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = xd6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = xd6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                jl9.q(null, null, 2131752452, objArr, textView4);
            } else {
                nx0Var = h;
                i2 = i9;
                String I02 = cc.I0(i10);
                String r2 = jfc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = xd6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = xd6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = xd6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                jl9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i5.addView(textView4, rwe.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            vsb.X(textView5, i7, trbVar);
            textView5.setTextSize(1, 14.0f);
            jl9.p(textView5, 17, null, 2131752453);
            i5.addView(textView5, rwe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = xrb.b0(hl.M(28.0f), xrb.v0(i8, trbVar));
            rsb M8 = vsb.M(i8);
            linearLayout4.setBackground(b04);
            vsb.j(linearLayout4, b04, M8, null, trbVar);
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(hl.M(14.0f));
            rb0 rb0Var2 = new rb0((trb) null);
            linearLayout4.addView(de0Var2, rwe.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            vsb.X(textView6, i7, trbVar);
            if (j >= 0) {
                TLRPC.User X12 = ef7.s1(i).X1(Long.valueOf(j));
                rb0Var2.q(X12);
                de0Var2.g(X12, rb0Var2);
                textView6.setText(jfc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                rb0Var2.p(M0);
                de0Var2.g(M0, rb0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, rwe.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            vsb.s(imageView3, i2, trbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, rwe.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, rwe.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        vsb.X(textView7, i7, trbVar);
        int M9 = hl.M(8.0f);
        int i13 = i4;
        int v0 = xrb.v0(i13, trbVar);
        int v02 = xrb.v0(i13, trbVar);
        int i14 = xrb.i6;
        int v = xrb.v(v02, xrb.v0(i14, trbVar));
        hf0 i0 = xrb.i0(M9, M9, M9, M9, v0, v, v);
        rsb M10 = vsb.M(i13);
        rsb p = vsb.p(i13, i14);
        textView7.setBackground(i0);
        vsb.j(textView7, i0, M10, p, trbVar);
        textView7.setPadding(hl.M(16.0f), hl.M(14.66f), hl.M(16.0f), hl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, rwe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d51 d51Var = new d51(trbVar, context, true);
        if (connectedbotstarref.revoked) {
            d51Var.i(xd6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new gn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xd6.M0(2131752459, null));
            d51Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(d51Var, rwe.o(-1, 48));
        v86 v86Var = new v86(context, trbVar);
        long j2 = connectedbotstarref.participants;
        v86Var.setText(j2 <= 0 ? xd6.a0(null, null, 2131752457, jfc.r(X1)) : xd6.G((int) j2, "ChannelAffiliateProgramLinkOpened", jfc.r(X1)));
        v86Var.setGravity(17);
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        i5.addView(v86Var, rwe.t(-1, -2, 49, 14, 12, 14, 2));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = i5;
        xb7 xb7Var = new xb7(connectedbotstarref, nx0Var2, trbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new t81(xb7Var, b));
        }
        hg1 hg1Var = new hg1(connectedbotstarref, i, nx0Var2, context, j, trbVar, xb7Var);
        nx0 nx0Var3 = nx0Var2;
        d51Var.setOnClickListener(hg1Var);
        nx0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            kt0.g(i).n();
            kt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener hg1Var2 = new hg1(i, nx0Var3, trbVar, linearLayout5, j, context, connectedbotstarref);
            nx0Var3 = nx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ub1((Object) nx0Var3, (Object) connectedbotstarref2, (byte) 1));
        nx0Var3.L(xrb.h5);
        e S = LaunchActivity.S();
        if (!hl.P1() && S != null && !hl.t1(S)) {
            nx0Var3.Y(S);
        }
        nx0Var3.show();
        return nx0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(ArrayList arrayList, jdc jdcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) n0(getParentActivity());
        acc accVar = new acc(-2);
        accVar.c = tbVar;
        arrayList.add(accVar);
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, xd6.M0(2131752480, null), xd6.M0(2131752481, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, xd6.M0(2131752478, null), xd6.M0(2131752479, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, xd6.M0(2131752476, null), xd6.M0(2131752477, null)));
        arrayList.add(acc.B(1, null));
        kt0 g = kt0.g(this.currentAccount);
        long j = this.S;
        ht0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            dp1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = lg1.b;
                acc K = acc.K(lg1.class);
                K.H = connectedbotstarref;
                K.s = true;
                arrayList.add(K);
            }
            if (!d.d || d.g) {
                arrayList.add(acc.p(29));
                arrayList.add(acc.p(29));
                arrayList.add(acc.p(29));
            }
            arrayList.add(acc.B(2, null));
        }
        it0 e = kt0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = xd6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xd6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(xd6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(xd6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(xd6.M0(2131752445, null).concat("v"));
                }
                int i4 = ng1.b;
                acc K2 = acc.K(ng1.class);
                K2.m = M0;
                K2.n = spannableStringBuilder;
                arrayList.add(K2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = lg1.b;
                    acc K3 = acc.K(lg1.class);
                    K3.H = obj;
                    K3.s = true;
                    arrayList.add(K3);
                }
                if (e.d || e.h) {
                    arrayList.add(acc.p(29));
                    arrayList.add(acc.p(29));
                    arrayList.add(acc.p(29));
                }
                arrayList.add(acc.B(3, null));
            }
            gn2 gn2Var = new gn2(R.drawable.arrow_more, 0);
            gn2Var.f = true;
            gn2Var.I = 0.6f;
            gn2Var.J = 0.6f;
            spannableString.setSpan(gn2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new jg1(this, i3, kt0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = ng1.b;
            acc K22 = acc.K(ng1.class);
            K22.m = M0;
            K22.n = spannableStringBuilder;
            arrayList.add(K22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            arrayList.add(acc.B(3, null));
        }
        arrayList.add(acc.k(this.V));
    }

    public final /* synthetic */ void D0(Context context, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                I0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                J0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void E0(TLObject tLObject, id idVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            kt0 g = kt0.g(this.currentAccount);
            long j = this.S;
            ht0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ef7.s1(i).j4(connectedstarrefbots.users, false);
            for (int i2 = 0; i2 < connectedstarrefbots.connected_bots.size(); i2++) {
                TL_payments.connectedBotStarRef connectedbotstarref = connectedstarrefbots.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((TL_payments.connectedBotStarRef) arrayList.get(i3)).bot_id != connectedbotstarref.bot_id) {
                        i3++;
                    } else if (connectedbotstarref.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, connectedbotstarref);
                    }
                }
            }
            lq7.f(i).k(lq7.N3, Long.valueOf(d.b));
            d.a();
            it0 e = kt0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        idVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        id idVar = new id(3, null, getParentActivity());
        idVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ef7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new ql(this, idVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = xd6.M0(2131748753, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0(null, null, 2131748752, jfc.r(user)));
        alertDialog$Builder.j(xd6.M0(2131748751, null), new i01((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                jw5 K = jw5.K(this, view);
                K.l(R.drawable.msg_bot, xd6.M0(2131746427, null), new a31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, xd6.M0(2131752885, null), new a31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, xd6.M0(2131751719, null), new tu0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new xb7(this, context, X1, connectedbotstarref, (byte) 23), xd6.M0(2131748751, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = hl.M(238.0f);
        byte b = 4;
        a72 a72Var = new a72(context, b);
        this.V = a72Var;
        vsb.h(xrb.i5, null, a72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        ku4Var.setImportantForAccessibility(4);
        au4 au4Var = this.U.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, rwe.d(lq7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(xd6.M0(2131752439, null), hl.T2(xd6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new i01((Object) this, (Object) context, (byte) 8));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = lq7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == lq7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
                wbVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            wb wbVar2 = this.W;
            if (wbVar2 != null) {
                wbVar2.O(true);
            }
            kt0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // e35
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // e35
    public final zya l0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.N3);
        lq7.f(this.currentAccount).b(this, lq7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N3);
        lq7.f(this.currentAccount).n(this, lq7.M3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
