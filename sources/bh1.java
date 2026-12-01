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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bh1 extends b45 implements kr7 {
    public final long S;
    public FrameLayout T;
    public gv4 U;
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, atb atbVar, boolean z) {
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
        final yx0 h = nm9.h(1, atbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, vxe.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var2 = new ne0(context);
        ne0Var2.setRoundRadius(gl.M(30.0f));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(X1);
        ne0Var2.g(X1, bc0Var);
        g4f.a(ne0Var2);
        frameLayout2.addView(ne0Var2, vxe.e(60, 60, or7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = gl.M(10.0f);
            int i3 = etb.h5;
            ShapeDrawable b0 = etb.b0(M, etb.v0(i3, atbVar));
            ytb M2 = cub.M(i3);
            frameLayout3.setBackground(b0);
            cub.j(frameLayout3, b0, M2, null, atbVar);
            frameLayout3.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = gl.M(10.0f);
            int i4 = etb.lk;
            ShapeDrawable b02 = etb.b0(M3, etb.v0(i4, atbVar));
            ytb M4 = cub.M(i4);
            textView2.setBackground(b02);
            cub.j(textView2, b02, M4, null, atbVar);
            textView2.setTypeface(gl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) m4b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(m4b.U0(sb.toString(), 0.75f, new zn2[1]));
            frameLayout3.addView(textView2, vxe.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = nf4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-gl.M(2.0825f));
        int i5 = etb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(k, i5, atbVar, mode);
        frameLayout.addView(k, vxe.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, vxe.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        ne0 ne0Var3 = new ne0(context);
        ne0Var3.setRoundRadius(gl.M(30.0f));
        frameLayout4.addView(ne0Var3, vxe.e(60, 60, or7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = gl.M(10.0f);
        int i6 = etb.h5;
        Drawable b03 = etb.b0(M5, etb.v0(i6, atbVar));
        ytb M6 = cub.M(i6);
        frameLayout5.setBackground(b03);
        cub.j(frameLayout5, b03, M6, null, atbVar);
        frameLayout5.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = gl.M(10.0f);
        int i7 = etb.Fi;
        Drawable b04 = etb.b0(M7, etb.v0(i7, atbVar));
        ytb M8 = cub.M(i7);
        textView3.setBackground(b04);
        cub.j(textView3, b04, M8, null, atbVar);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) bc.J0(starrefprogram.commission_permille)));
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
        frameLayout5.addView(textView3, vxe.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, vxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = etb.G6;
        cub.X(textView4, i8, atbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(ue6.M0(2131752461, null));
        textView4.setTypeface(gl.o());
        i2.addView(textView4, vxe.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = gl.M(28.0f);
        int i9 = etb.a7;
        ShapeDrawable b05 = etb.b0(M11, etb.v0(i9, atbVar));
        ytb M12 = cub.M(i9);
        linearLayout2.setBackground(b05);
        cub.j(linearLayout2, b05, M12, null, atbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        cub.X(textView5, i8, atbVar);
        textView5.setText(ue6.a0(null, null, 2131752460, bh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, vxe.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = etb.r5;
        cub.s(imageView, i10, atbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, vxe.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, vxe.t(-2, 28, 1, 4, 0, 4, 0));
        g4f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        cub.X(textView6, i8, atbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        or7.i(textView6);
        SpannableString spannableString2 = new SpannableString(m4b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new edc(gl.o()), 0, spannableString2.length(), 33);
        textView6.setText(m4b.b1(false, ue6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = zo8.m(i2, textView6, vxe.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        cub.X(m, i8, atbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        or7.i(m);
        String r = rgc.r(X1);
        String J0 = bc.J0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = ue6.M0(2131752468, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = ue6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(yw3.m(gl.T2(ue6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(m, vxe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    cub.X(textView7, i8, atbVar);
                    textView7.setTextSize(1, 14.0f);
                    nm9.p(textView7, 17, null, 2131752453);
                    i2.addView(textView7, vxe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = etb.b0(gl.M(28.0f), etb.v0(i9, atbVar));
                    ytb M13 = cub.M(i9);
                    linearLayout3.setBackground(b06);
                    cub.j(linearLayout3, b06, M13, null, atbVar);
                    int M14 = gl.M(28.0f);
                    int v0 = etb.v0(i9, atbVar);
                    int v02 = etb.v0(i9, atbVar);
                    int i12 = etb.i6;
                    int v = etb.v(v02, etb.v0(i12, atbVar));
                    rf0 i0 = etb.i0(M14, M14, M14, M14, v0, v, v);
                    ytb M15 = cub.M(i9);
                    ytb p = cub.p(i9, i12);
                    linearLayout3.setBackground(i0);
                    cub.j(linearLayout3, i0, M15, p, atbVar);
                    ne0 ne0Var4 = new ne0(context);
                    ne0Var4.setRoundRadius(gl.M(14.0f));
                    linearLayout3.addView(ne0Var4, vxe.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    cub.X(textView8, i8, atbVar);
                    linearLayout3.addView(textView8, vxe.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    cub.s(imageView2, i10, atbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, vxe.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, vxe.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    ne0Var = ne0Var4;
                    textView = textView8;
                } else {
                    ne0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                o51 o51Var = new o51(atbVar, context, true);
                o51Var.i(ue6.M0(2131752475, null), false, true);
                i2.addView(o51Var, vxe.o(-1, 48));
                t96 t96Var = new t96(context, atbVar);
                t96Var.setText(gl.O2(ue6.M0(2131752474, null), -1, 0, new lg1(context, (byte) 0), null));
                t96Var.setGravity(17);
                t96Var.setTextSize(1, 12.0f);
                cub.X(t96Var, etb.B6, atbVar);
                cub.G(t96Var, etb.Xc, atbVar);
                i2.addView(t96Var, vxe.t(-1, -2, 49, 14, 14, 14, 6));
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
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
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
                o51Var.setOnClickListener(new ng1(o51Var, jArr, i, starrefprogram, h, j, z, context, atbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                va7 va7Var = new va7((Object) jArr, i, (Object) ne0Var3, (Object) ne0Var, (Object) textView, (byte) 7);
                va7Var.run();
                if (linearLayout != null) {
                    wt0.g(i).n();
                    wt0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ae(i, h, atbVar, linearLayout4, jArr, va7Var));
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
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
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
            G = ue6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(yw3.m(gl.T2(ue6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(m, vxe.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        o51 o51Var2 = new o51(atbVar, context, true);
        o51Var2.i(ue6.M0(2131752475, null), false, true);
        i2.addView(o51Var2, vxe.o(-1, 48));
        t96 t96Var2 = new t96(context, atbVar);
        t96Var2.setText(gl.O2(ue6.M0(2131752474, null), -1, 0, new lg1(context, (byte) 0), null));
        t96Var2.setGravity(17);
        t96Var2.setTextSize(1, 12.0f);
        cub.X(t96Var2, etb.B6, atbVar);
        cub.G(t96Var2, etb.Xc, atbVar);
        i2.addView(t96Var2, vxe.t(-1, -2, 49, 14, 14, 14, 6));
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
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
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
        o51Var2.setOnClickListener(new ng1(o51Var2, jArr, i, starrefprogram, h, j, z, context, atbVar, X1));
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
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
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

    public static yx0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, atb atbVar) {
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
        yx0 h = nm9.h(1, atbVar, context, false);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = nm9.i(context, 1);
        i5.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = etb.K(gl.M(40.0f), etb.v0(connectedbotstarref.revoked ? etb.nk : etb.Fi, atbVar));
        ytb M = cub.M(connectedbotstarref.revoked ? etb.nk : etb.Fi);
        view.setBackground(K);
        cub.j(view, K, M, null, atbVar);
        frameLayout.addView(view, vxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, vxe.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = gl.M(50.0f);
            int i6 = etb.h5;
            Drawable b0 = etb.b0(M2, etb.v0(i6, atbVar));
            ytb M3 = cub.M(i6);
            frameLayout2.setBackground(b0);
            cub.j(frameLayout2, b0, M3, null, atbVar);
            frameLayout.addView(frameLayout2, vxe.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = etb.b0(gl.M(9.5f), etb.v0(connectedbotstarref.revoked ? etb.nk : etb.lk, atbVar));
            ytb M4 = cub.M(connectedbotstarref.revoked ? etb.nk : etb.lk);
            textView.setBackground(b02);
            cub.j(textView, b02, M4, null, atbVar);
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
            frameLayout2.addView(textView, vxe.d(-1, 19.0f, or7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, vxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = etb.G6;
        cub.X(textView2, i7, atbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ue6.M0(2131752449, null));
        textView2.setTypeface(gl.o());
        i5.addView(textView2, vxe.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = gl.M(28.0f);
        int i8 = etb.a7;
        ShapeDrawable b03 = etb.b0(M6, etb.v0(i8, atbVar));
        ytb M7 = cub.M(i8);
        linearLayout3.setBackground(b03);
        cub.j(linearLayout3, b03, M7, null, atbVar);
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(14.0f));
        bc0 bc0Var = new bc0((atb) null);
        linearLayout3.addView(ne0Var, vxe.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        cub.X(textView3, i7, atbVar);
        textView3.setText(bh3.k(i, connectedbotstarref.bot_id));
        bc0Var.q(X1);
        ne0Var.g(X1, bc0Var);
        linearLayout3.addView(textView3, vxe.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = etb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView2, i9, atbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, vxe.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, vxe.t(-2, 28, 1, 4, 0, 4, 0));
        g4f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        cub.X(textView4, i7, atbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(gl.T2(ue6.M0(2131752451, null)));
            yx0Var = h;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = bc.J0(i10);
                String r = rgc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                yx0Var = h;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = ue6.M0(2131752468, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = ue6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ue6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                nm9.q(null, null, 2131752452, objArr, textView4);
            } else {
                yx0Var = h;
                i2 = i9;
                String J02 = bc.J0(i10);
                String r2 = rgc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = ue6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = ue6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = ue6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                nm9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i5.addView(textView4, vxe.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            cub.X(textView5, i7, atbVar);
            textView5.setTextSize(1, 14.0f);
            nm9.p(textView5, 17, null, 2131752453);
            i5.addView(textView5, vxe.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = etb.b0(gl.M(28.0f), etb.v0(i8, atbVar));
            ytb M8 = cub.M(i8);
            linearLayout4.setBackground(b04);
            cub.j(linearLayout4, b04, M8, null, atbVar);
            ne0 ne0Var2 = new ne0(context);
            ne0Var2.setRoundRadius(gl.M(14.0f));
            bc0 bc0Var2 = new bc0((atb) null);
            linearLayout4.addView(ne0Var2, vxe.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            cub.X(textView6, i7, atbVar);
            if (j >= 0) {
                TLRPC.User X12 = fg7.s1(i).X1(Long.valueOf(j));
                bc0Var2.q(X12);
                ne0Var2.g(X12, bc0Var2);
                textView6.setText(rgc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                bc0Var2.p(M0);
                ne0Var2.g(M0, bc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, vxe.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            cub.s(imageView3, i2, atbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, vxe.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, vxe.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        cub.X(textView7, i7, atbVar);
        int M9 = gl.M(8.0f);
        int i13 = i4;
        int v0 = etb.v0(i13, atbVar);
        int v02 = etb.v0(i13, atbVar);
        int i14 = etb.i6;
        int v = etb.v(v02, etb.v0(i14, atbVar));
        rf0 i0 = etb.i0(M9, M9, M9, M9, v0, v, v);
        ytb M10 = cub.M(i13);
        ytb p = cub.p(i13, i14);
        textView7.setBackground(i0);
        cub.j(textView7, i0, M10, p, atbVar);
        textView7.setPadding(gl.M(16.0f), gl.M(14.66f), gl.M(16.0f), gl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, vxe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        o51 o51Var = new o51(atbVar, context, true);
        if (connectedbotstarref.revoked) {
            o51Var.i(ue6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new zn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ue6.M0(2131752459, null));
            o51Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(o51Var, vxe.o(-1, 48));
        t96 t96Var = new t96(context, atbVar);
        long j2 = connectedbotstarref.participants;
        t96Var.setText(j2 <= 0 ? ue6.a0(null, null, 2131752457, rgc.r(X1)) : ue6.G((int) j2, "ChannelAffiliateProgramLinkOpened", rgc.r(X1)));
        t96Var.setGravity(17);
        t96Var.setTextSize(1, 12.0f);
        cub.X(t96Var, etb.B6, atbVar);
        cub.G(t96Var, etb.Xc, atbVar);
        i5.addView(t96Var, vxe.t(-1, -2, 49, 14, 12, 14, 2));
        yx0 yx0Var2 = yx0Var;
        yx0Var2.N = i5;
        yc7 yc7Var = new yc7(connectedbotstarref, yx0Var2, atbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new f91(yc7Var, b));
        }
        tg1 tg1Var = new tg1(connectedbotstarref, i, yx0Var2, context, j, atbVar, yc7Var);
        yx0 yx0Var3 = yx0Var2;
        o51Var.setOnClickListener(tg1Var);
        yx0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            wt0.g(i).n();
            wt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener tg1Var2 = new tg1(i, yx0Var3, atbVar, linearLayout5, j, context, connectedbotstarref);
            yx0Var3 = yx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(tg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new fc1((Object) yx0Var3, (Object) connectedbotstarref2, (byte) 1));
        yx0Var3.I(etb.h5);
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
    public final void D0(ArrayList arrayList, qec qecVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        sb sbVar = (sb) o0(getParentActivity());
        hdc hdcVar = new hdc(-2);
        hdcVar.c = sbVar;
        arrayList.add(hdcVar);
        arrayList.add(zb.i(R.drawable.menu_feature_reliable, ue6.M0(2131752480, null), ue6.M0(2131752481, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_transparent, ue6.M0(2131752478, null), ue6.M0(2131752479, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_simple, ue6.M0(2131752476, null), ue6.M0(2131752477, null)));
        arrayList.add(hdc.C(1, null));
        wt0 g = wt0.g(this.currentAccount);
        long j = this.S;
        tt0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            pp1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = xg1.b;
                hdc L = hdc.L(xg1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(hdc.p(29));
                arrayList.add(hdc.p(29));
                arrayList.add(hdc.p(29));
            }
            arrayList.add(hdc.C(2, null));
        }
        ut0 e = wt0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = ue6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ue6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(ue6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(ue6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(ue6.M0(2131752445, null).concat("v"));
                }
                int i4 = zg1.b;
                hdc L2 = hdc.L(zg1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = xg1.b;
                    hdc L3 = hdc.L(xg1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(hdc.p(29));
                    arrayList.add(hdc.p(29));
                    arrayList.add(hdc.p(29));
                }
                arrayList.add(hdc.C(3, null));
            }
            zn2 zn2Var = new zn2(R.drawable.arrow_more, 0);
            zn2Var.f = true;
            zn2Var.I = 0.6f;
            zn2Var.J = 0.6f;
            spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new vg1(this, i3, wt0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = zg1.b;
            hdc L22 = hdc.L(zg1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(hdc.p(29));
            arrayList.add(hdc.p(29));
            arrayList.add(hdc.p(29));
            arrayList.add(hdc.C(3, null));
        }
        arrayList.add(hdc.k(this.V));
    }

    public final /* synthetic */ void E0(Context context, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, hd hdVar) {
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
            or7.f(i).k(or7.N3, Long.valueOf(d.b));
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

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = fg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new pl(this, hdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ue6.M0(2131748753, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ue6.a0(null, null, 2131748752, rgc.r(user)));
        alertDialog$Builder.j(ue6.M0(2131748751, null), new t01((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                hx5 K = hx5.K(this, view);
                K.l(R.drawable.msg_bot, ue6.M0(2131746425, null), new l31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, ue6.M0(2131752885, null), new l31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, ue6.M0(2131751719, null), new fv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new yc7(this, context, X1, connectedbotstarref, (byte) 23), ue6.M0(2131748751, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = gl.M(238.0f);
        byte b = 4;
        u72 u72Var = new u72(context, b);
        this.V = u72Var;
        cub.h(etb.i5, null, u72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        gv4 gv4Var = new gv4(context, 1, 3);
        this.U = gv4Var;
        gv4Var.setImportantForAccessibility(4);
        wu4 wu4Var = this.U.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, vxe.d(or7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(ue6.M0(2131752439, null), gl.T2(ue6.M0(2131752440, null)), this.T, null);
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb vbVar;
        int i3 = or7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == or7.M3 && ((Long) objArr[0]).longValue() == j && (vbVar = this.W) != null) {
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

    @Override // b45
    public final cc9 k0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = vbVar;
        return vbVar;
    }

    @Override // b45
    public final e0b m0() {
        ub ubVar = new ub(getParentActivity(), (byte) 1);
        ubVar.c();
        return ubVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.N3);
        or7.f(this.currentAccount).b(this, or7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.N3);
        or7.f(this.currentAccount).n(this, or7.M3);
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gv4 gv4Var = this.U;
        if (gv4Var != null) {
            gv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // b45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gv4 gv4Var = this.U;
        if (gv4Var != null) {
            gv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
