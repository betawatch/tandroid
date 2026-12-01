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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bh1 extends c45 implements jr7 {
    public final long S;
    public FrameLayout T;
    public hv4 U;
    public u72 V;
    public vb W;

    public bh1(long j) {
        this.S = j;
        this.N = true;
        this.M = gl.M(60.0f);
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
    public static void I0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, ysb ysbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        ne0 ne0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final yx0 h = mm9.h(1, ysbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, uxe.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var2 = new ne0(context);
        ne0Var2.setRoundRadius(gl.M(30.0f));
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.q(X1);
        ne0Var2.g(X1, bc0Var);
        f4f.a(ne0Var2);
        frameLayout2.addView(ne0Var2, uxe.e(60, 60, nr7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = gl.M(10.0f);
            int i3 = ctb.h5;
            ShapeDrawable b0 = ctb.b0(M, ctb.v0(i3, ysbVar));
            wtb M2 = aub.M(i3);
            frameLayout3.setBackground(b0);
            aub.j(frameLayout3, b0, M2, null, ysbVar);
            frameLayout3.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = gl.M(10.0f);
            int i4 = ctb.lk;
            ShapeDrawable b02 = ctb.b0(M3, ctb.v0(i4, ysbVar));
            wtb M4 = aub.M(i4);
            textView2.setBackground(b02);
            aub.j(textView2, b02, M4, null, ysbVar);
            textView2.setTypeface(gl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) l4b.H0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(l4b.T0(sb.toString(), 0.75f, new zn2[1]));
            frameLayout3.addView(textView2, uxe.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, uxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = of4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-gl.M(2.0825f));
        int i5 = ctb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(k, i5, ysbVar, mode);
        frameLayout.addView(k, uxe.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, uxe.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        ne0 ne0Var3 = new ne0(context);
        ne0Var3.setRoundRadius(gl.M(30.0f));
        frameLayout4.addView(ne0Var3, uxe.e(60, 60, nr7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = gl.M(10.0f);
        int i6 = ctb.h5;
        Drawable b03 = ctb.b0(M5, ctb.v0(i6, ysbVar));
        wtb M6 = aub.M(i6);
        frameLayout5.setBackground(b03);
        aub.j(frameLayout5, b03, M6, null, ysbVar);
        frameLayout5.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = gl.M(10.0f);
        int i7 = ctb.Fi;
        Drawable b04 = ctb.b0(M7, ctb.v0(i7, ysbVar));
        wtb M8 = aub.M(i7);
        textView3.setBackground(b04);
        aub.j(textView3, b04, M8, null, ysbVar);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) bc.I0(starrefprogram.commission_permille)));
        zn2 zn2Var = new zn2(R.drawable.msg_link_1, 0);
        zn2Var.I = 0.65f;
        zn2Var.J = 0.65f;
        zn2Var.H = 0.7f;
        float M9 = gl.M(-2.0f);
        float M10 = gl.M(0.0f);
        zn2Var.r = M9;
        zn2Var.s = M10;
        spannableString.setSpan(zn2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, uxe.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, uxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = ctb.G6;
        aub.X(textView4, i8, ysbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(ve6.M0(2131752461, null));
        textView4.setTypeface(gl.o());
        i2.addView(textView4, uxe.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = gl.M(28.0f);
        int i9 = ctb.a7;
        ShapeDrawable b05 = ctb.b0(M11, ctb.v0(i9, ysbVar));
        wtb M12 = aub.M(i9);
        linearLayout2.setBackground(b05);
        aub.j(linearLayout2, b05, M12, null, ysbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        aub.X(textView5, i8, ysbVar);
        textView5.setText(ve6.a0(null, null, 2131752460, bh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, uxe.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = ctb.r5;
        aub.s(imageView, i10, ysbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, uxe.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, uxe.t(-2, 28, 1, 4, 0, 4, 0));
        f4f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        aub.X(textView6, i8, ysbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        nr7.i(textView6);
        SpannableString spannableString2 = new SpannableString(l4b.H0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new cdc(gl.o()), 0, spannableString2.length(), 33);
        textView6.setText(l4b.a1(false, ve6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = yo8.m(i2, textView6, uxe.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        aub.X(m, i8, ysbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        nr7.i(m);
        String r = ogc.r(X1);
        String I0 = bc.I0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = ve6.M0(2131752468, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = ve6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = I0;
                objArr[2] = G;
                m.setText(zw3.m(gl.T2(ve6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(m, uxe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    aub.X(textView7, i8, ysbVar);
                    textView7.setTextSize(1, 14.0f);
                    mm9.p(textView7, 17, null, 2131752453);
                    i2.addView(textView7, uxe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = ctb.b0(gl.M(28.0f), ctb.v0(i9, ysbVar));
                    wtb M13 = aub.M(i9);
                    linearLayout3.setBackground(b06);
                    aub.j(linearLayout3, b06, M13, null, ysbVar);
                    int M14 = gl.M(28.0f);
                    int v0 = ctb.v0(i9, ysbVar);
                    int v02 = ctb.v0(i9, ysbVar);
                    int i12 = ctb.i6;
                    int v = ctb.v(v02, ctb.v0(i12, ysbVar));
                    rf0 i0 = ctb.i0(M14, M14, M14, M14, v0, v, v);
                    wtb M15 = aub.M(i9);
                    wtb p = aub.p(i9, i12);
                    linearLayout3.setBackground(i0);
                    aub.j(linearLayout3, i0, M15, p, ysbVar);
                    ne0 ne0Var4 = new ne0(context);
                    ne0Var4.setRoundRadius(gl.M(14.0f));
                    linearLayout3.addView(ne0Var4, uxe.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    aub.X(textView8, i8, ysbVar);
                    linearLayout3.addView(textView8, uxe.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    aub.s(imageView2, i10, ysbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, uxe.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, uxe.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    ne0Var = ne0Var4;
                    textView = textView8;
                } else {
                    ne0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                o51 o51Var = new o51(ysbVar, context, true);
                o51Var.i(ve6.M0(2131752475, null), false, true);
                i2.addView(o51Var, uxe.o(-1, 48));
                t96 t96Var = new t96(context, ysbVar);
                t96Var.setText(gl.O2(ve6.M0(2131752474, null), -1, 0, new lg1(context, (byte) 0), null));
                t96Var.setGravity(17);
                t96Var.setTextSize(1, 12.0f);
                aub.X(t96Var, ctb.B6, ysbVar);
                aub.G(t96Var, ctb.Xc, ysbVar);
                i2.addView(t96Var, uxe.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = i2;
                final byte b = 0;
                ne0Var2.setOnClickListener(new View.OnClickListener() { // from class: mg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        yx0 yx0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    yx0Var.dismiss();
                                    S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    yx0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new wg1(bundle, yx0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                o51Var.setOnClickListener(new ng1(o51Var, jArr, i, starrefprogram, h, j, z, context, ysbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                va7 va7Var = new va7((Object) jArr, i, (Object) ne0Var3, (Object) ne0Var, (Object) textView, (byte) 7);
                va7Var.run();
                if (linearLayout != null) {
                    wt0.g(i).n();
                    wt0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ae(i, h, ysbVar, linearLayout4, jArr, va7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: mg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        yx0 yx0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    yx0Var.dismiss();
                                    S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    yx0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new wg1(bundle, yx0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.I(i6);
                h.show();
            }
            G = ve6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = I0;
        objArr2[2] = G;
        m.setText(zw3.m(gl.T2(ve6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(m, uxe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        o51 o51Var2 = new o51(ysbVar, context, true);
        o51Var2.i(ve6.M0(2131752475, null), false, true);
        i2.addView(o51Var2, uxe.o(-1, 48));
        t96 t96Var2 = new t96(context, ysbVar);
        t96Var2.setText(gl.O2(ve6.M0(2131752474, null), -1, 0, new lg1(context, (byte) 0), null));
        t96Var2.setGravity(17);
        t96Var2.setTextSize(1, 12.0f);
        aub.X(t96Var2, ctb.B6, ysbVar);
        aub.G(t96Var2, ctb.Xc, ysbVar);
        i2.addView(t96Var2, uxe.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = i2;
        final byte b3 = 0;
        ne0Var2.setOnClickListener(new View.OnClickListener() { // from class: mg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                yx0 yx0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            yx0Var.dismiss();
                            S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            yx0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new wg1(bundle, yx0Var));
                            break;
                        }
                        break;
                }
            }
        });
        o51Var2.setOnClickListener(new ng1(o51Var2, jArr, i, starrefprogram, h, j, z, context, ysbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        va7 va7Var2 = new va7((Object) jArr, i, (Object) ne0Var3, (Object) ne0Var, (Object) textView, (byte) 7);
        va7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: mg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                yx0 yx0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            yx0Var.dismiss();
                            S.presentFragment(ProfileActivity.P2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            yx0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new wg1(bundle, yx0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.I(i6);
        h.show();
    }

    public static yx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, ysb ysbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        yx0 yx0Var;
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
        yx0 h = mm9.h(1, ysbVar, context, false);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = mm9.i(context, 1);
        i5.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = ctb.K(gl.M(40.0f), ctb.v0(connectedbotstarref.revoked ? ctb.nk : ctb.Fi, ysbVar));
        wtb M = aub.M(connectedbotstarref.revoked ? ctb.nk : ctb.Fi);
        view.setBackground(K);
        aub.j(view, K, M, null, ysbVar);
        frameLayout.addView(view, uxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, uxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = gl.M(50.0f);
            int i6 = ctb.h5;
            Drawable b0 = ctb.b0(M2, ctb.v0(i6, ysbVar));
            wtb M3 = aub.M(i6);
            frameLayout2.setBackground(b0);
            aub.j(frameLayout2, b0, M3, null, ysbVar);
            frameLayout.addView(frameLayout2, uxe.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = ctb.b0(gl.M(9.5f), ctb.v0(connectedbotstarref.revoked ? ctb.nk : ctb.lk, ysbVar));
            wtb M4 = aub.M(connectedbotstarref.revoked ? ctb.nk : ctb.lk);
            textView.setBackground(b02);
            aub.j(textView, b02, M4, null, ysbVar);
            textView.setTextColor(-1);
            textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            zn2 zn2Var = new zn2(R.drawable.mini_reply_user, 0);
            zn2Var.I = 0.937f;
            zn2Var.J = 0.937f;
            float f = -gl.M(1.33f);
            float M5 = gl.M(1.0f);
            zn2Var.r = f;
            zn2Var.s = M5;
            zn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, uxe.d(-1, 19.0f, nr7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = ctb.G6;
        aub.X(textView2, i7, ysbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ve6.M0(2131752449, null));
        textView2.setTypeface(gl.o());
        i5.addView(textView2, uxe.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = gl.M(28.0f);
        int i8 = ctb.a7;
        ShapeDrawable b03 = ctb.b0(M6, ctb.v0(i8, ysbVar));
        wtb M7 = aub.M(i8);
        linearLayout3.setBackground(b03);
        aub.j(linearLayout3, b03, M7, null, ysbVar);
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(14.0f));
        bc0 bc0Var = new bc0((ysb) null);
        linearLayout3.addView(ne0Var, uxe.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        aub.X(textView3, i7, ysbVar);
        textView3.setText(bh3.k(i, connectedbotstarref.bot_id));
        bc0Var.q(X1);
        ne0Var.g(X1, bc0Var);
        linearLayout3.addView(textView3, uxe.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = ctb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView2, i9, ysbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, uxe.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, uxe.t(-2, 28, 1, 4, 0, 4, 0));
        f4f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        aub.X(textView4, i7, ysbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(gl.T2(ve6.M0(2131752451, null)));
            yx0Var = h;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String I0 = bc.I0(i10);
                String r = ogc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                yx0Var = h;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = ve6.M0(2131752468, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = ve6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ve6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                mm9.q(null, null, 2131752452, objArr, textView4);
            } else {
                yx0Var = h;
                i2 = i9;
                String I02 = bc.I0(i10);
                String r2 = ogc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = ve6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = ve6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = ve6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                mm9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i5.addView(textView4, uxe.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            aub.X(textView5, i7, ysbVar);
            textView5.setTextSize(1, 14.0f);
            mm9.p(textView5, 17, null, 2131752453);
            i5.addView(textView5, uxe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = ctb.b0(gl.M(28.0f), ctb.v0(i8, ysbVar));
            wtb M8 = aub.M(i8);
            linearLayout4.setBackground(b04);
            aub.j(linearLayout4, b04, M8, null, ysbVar);
            ne0 ne0Var2 = new ne0(context);
            ne0Var2.setRoundRadius(gl.M(14.0f));
            bc0 bc0Var2 = new bc0((ysb) null);
            linearLayout4.addView(ne0Var2, uxe.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            aub.X(textView6, i7, ysbVar);
            if (j >= 0) {
                TLRPC.User X12 = fg7.s1(i).X1(Long.valueOf(j));
                bc0Var2.q(X12);
                ne0Var2.g(X12, bc0Var2);
                textView6.setText(ogc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                bc0Var2.p(M0);
                ne0Var2.g(M0, bc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, uxe.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            aub.s(imageView3, i2, ysbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, uxe.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, uxe.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        aub.X(textView7, i7, ysbVar);
        int M9 = gl.M(8.0f);
        int i13 = i4;
        int v0 = ctb.v0(i13, ysbVar);
        int v02 = ctb.v0(i13, ysbVar);
        int i14 = ctb.i6;
        int v = ctb.v(v02, ctb.v0(i14, ysbVar));
        rf0 i0 = ctb.i0(M9, M9, M9, M9, v0, v, v);
        wtb M10 = aub.M(i13);
        wtb p = aub.p(i13, i14);
        textView7.setBackground(i0);
        aub.j(textView7, i0, M10, p, ysbVar);
        textView7.setPadding(gl.M(16.0f), gl.M(14.66f), gl.M(16.0f), gl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, uxe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        o51 o51Var = new o51(ysbVar, context, true);
        if (connectedbotstarref.revoked) {
            o51Var.i(ve6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new zn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ve6.M0(2131752459, null));
            o51Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(o51Var, uxe.o(-1, 48));
        t96 t96Var = new t96(context, ysbVar);
        long j2 = connectedbotstarref.participants;
        t96Var.setText(j2 <= 0 ? ve6.a0(null, null, 2131752457, ogc.r(X1)) : ve6.G((int) j2, "ChannelAffiliateProgramLinkOpened", ogc.r(X1)));
        t96Var.setGravity(17);
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.B6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        i5.addView(t96Var, uxe.t(-1, -2, 49, 14, 12, 14, 2));
        yx0 yx0Var2 = yx0Var;
        yx0Var2.N = i5;
        yc7 yc7Var = new yc7(connectedbotstarref, yx0Var2, ysbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new f91(yc7Var, b));
        }
        tg1 tg1Var = new tg1(connectedbotstarref, i, yx0Var2, context, j, ysbVar, yc7Var);
        yx0 yx0Var3 = yx0Var2;
        o51Var.setOnClickListener(tg1Var);
        yx0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            wt0.g(i).n();
            wt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener tg1Var2 = new tg1(i, yx0Var3, ysbVar, linearLayout5, j, context, connectedbotstarref);
            yx0Var3 = yx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(tg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new fc1((Object) yx0Var3, (Object) connectedbotstarref2, (byte) 1));
        yx0Var3.I(ctb.h5);
        e S = LaunchActivity.S();
        if (!gl.P1() && S != null && !gl.t1(S)) {
            yx0Var3.U(S);
        }
        yx0Var3.show();
        return yx0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(ArrayList arrayList, oec oecVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        sb sbVar = (sb) n0(getParentActivity());
        fdc fdcVar = new fdc(-2);
        fdcVar.c = sbVar;
        arrayList.add(fdcVar);
        arrayList.add(zb.i(R.drawable.menu_feature_reliable, ve6.M0(2131752480, null), ve6.M0(2131752481, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_transparent, ve6.M0(2131752478, null), ve6.M0(2131752479, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_simple, ve6.M0(2131752476, null), ve6.M0(2131752477, null)));
        arrayList.add(fdc.C(1, null));
        wt0 g = wt0.g(this.currentAccount);
        long j = this.S;
        tt0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            pp1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = xg1.b;
                fdc L = fdc.L(xg1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(fdc.p(29));
                arrayList.add(fdc.p(29));
                arrayList.add(fdc.p(29));
            }
            arrayList.add(fdc.C(2, null));
        }
        ut0 e = wt0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = ve6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(ve6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(ve6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(ve6.M0(2131752445, null).concat("v"));
                }
                int i4 = zg1.b;
                fdc L2 = fdc.L(zg1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = xg1.b;
                    fdc L3 = fdc.L(xg1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(fdc.p(29));
                    arrayList.add(fdc.p(29));
                    arrayList.add(fdc.p(29));
                }
                arrayList.add(fdc.C(3, null));
            }
            zn2 zn2Var = new zn2(R.drawable.arrow_more, 0);
            zn2Var.f = true;
            zn2Var.I = 0.6f;
            zn2Var.J = 0.6f;
            spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new vg1(this, i3, wt0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = zg1.b;
            fdc L22 = fdc.L(zg1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.C(3, null));
        }
        arrayList.add(fdc.k(this.V));
    }

    public final /* synthetic */ void D0(Context context, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                I0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                J0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void E0(TLObject tLObject, hd hdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            wt0 g = wt0.g(this.currentAccount);
            long j = this.S;
            tt0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            fg7.s1(i).j4(connectedstarrefbots.users, false);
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
            nr7.f(i).k(nr7.N3, Long.valueOf(d.b));
            d.a();
            ut0 e = wt0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        hdVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = fg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new pl(this, hdVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ve6.M0(2131748753, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ve6.a0(null, null, 2131748752, ogc.r(user)));
        alertDialog$Builder.j(ve6.M0(2131748751, null), new t01((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                ix5 K = ix5.K(this, view);
                K.l(R.drawable.msg_bot, ve6.M0(2131746427, null), new l31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, ve6.M0(2131752885, null), new l31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, ve6.M0(2131751719, null), new fv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new yc7(this, context, X1, connectedbotstarref, (byte) 23), ve6.M0(2131748751, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = gl.M(238.0f);
        byte b = 4;
        u72 u72Var = new u72(context, b);
        this.V = u72Var;
        aub.h(ctb.i5, null, u72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        hv4 hv4Var = new hv4(context, 1, 3);
        this.U = hv4Var;
        hv4Var.setImportantForAccessibility(4);
        xu4 xu4Var = this.U.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, uxe.d(nr7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(ve6.M0(2131752439, null), gl.T2(ve6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new t01((Object) this, (Object) context, (byte) 8));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb vbVar;
        int i3 = nr7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == nr7.M3 && ((Long) objArr[0]).longValue() == j && (vbVar = this.W) != null) {
                vbVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            vb vbVar2 = this.W;
            if (vbVar2 != null) {
                vbVar2.O(true);
            }
            wt0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // c45
    public final bc9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = vbVar;
        return vbVar;
    }

    @Override // c45
    public final d0b l0() {
        ub ubVar = new ub(getParentActivity(), (byte) 1);
        ubVar.c();
        return ubVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.N3);
        nr7.f(this.currentAccount).b(this, nr7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.N3);
        nr7.f(this.currentAccount).n(this, nr7.M3);
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hv4 hv4Var = this.U;
        if (hv4Var != null) {
            hv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hv4 hv4Var = this.U;
        if (hv4Var != null) {
            hv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
