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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oh1 extends f55 implements nt7 {
    public final long S;
    public FrameLayout T;
    public jw4 U;
    public h82 V;
    public wb W;

    public oh1(long j) {
        this.S = j;
        this.N = true;
        this.M = pl.M(60.0f);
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, hvb hvbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        bf0 bf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final ly0 h = io9.h(1, hvbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = io9.i(context, 1);
        i2.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, j0f.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var2 = new bf0(context);
        bf0Var2.setRoundRadius(pl.M(30.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(X1);
        bf0Var2.g(X1, pc0Var);
        x6f.a(bf0Var2);
        frameLayout2.addView(bf0Var2, j0f.e(60, 60, rt7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pl.M(10.0f);
            int i3 = lvb.h5;
            ShapeDrawable b0 = lvb.b0(M, lvb.v0(i3, hvbVar));
            fwb M2 = jwb.M(i3);
            frameLayout3.setBackground(b0);
            jwb.j(frameLayout3, b0, M2, null, hvbVar);
            frameLayout3.setPadding(pl.M(1.33f), pl.M(1.33f), pl.M(1.33f), pl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = pl.M(10.0f);
            int i4 = lvb.lk;
            ShapeDrawable b02 = lvb.b0(M3, lvb.v0(i4, hvbVar));
            fwb M4 = jwb.M(i4);
            textView2.setBackground(b02);
            jwb.j(textView2, b02, M4, null, hvbVar);
            textView2.setTypeface(pl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(pl.M(5.33f), 0, pl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) t6b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(t6b.U0(sb.toString(), 0.75f, new no2[1]));
            frameLayout3.addView(textView2, j0f.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = tg4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-pl.M(2.0825f));
        int i5 = lvb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(k, i5, hvbVar, mode);
        frameLayout.addView(k, j0f.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, j0f.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        bf0 bf0Var3 = new bf0(context);
        bf0Var3.setRoundRadius(pl.M(30.0f));
        frameLayout4.addView(bf0Var3, j0f.e(60, 60, rt7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = pl.M(10.0f);
        int i6 = lvb.h5;
        Drawable b03 = lvb.b0(M5, lvb.v0(i6, hvbVar));
        fwb M6 = jwb.M(i6);
        frameLayout5.setBackground(b03);
        jwb.j(frameLayout5, b03, M6, null, hvbVar);
        frameLayout5.setPadding(pl.M(1.33f), pl.M(1.33f), pl.M(1.33f), pl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = pl.M(10.0f);
        int i7 = lvb.Fi;
        Drawable b04 = lvb.b0(M7, lvb.v0(i7, hvbVar));
        fwb M8 = jwb.M(i7);
        textView3.setBackground(b04);
        jwb.j(textView3, b04, M8, null, hvbVar);
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(pl.M(5.33f), 0, pl.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) cc.J0(starrefprogram.commission_permille)));
        no2 no2Var = new no2(R.drawable.msg_link_1, 0);
        no2Var.I = 0.65f;
        no2Var.J = 0.65f;
        no2Var.H = 0.7f;
        float M9 = pl.M(-2.0f);
        float M10 = pl.M(0.0f);
        no2Var.r = M9;
        no2Var.s = M10;
        spannableString.setSpan(no2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, j0f.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, j0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = lvb.G6;
        jwb.X(textView4, i8, hvbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(ag6.M0(2131752461, null));
        textView4.setTypeface(pl.o());
        i2.addView(textView4, j0f.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = pl.M(28.0f);
        int i9 = lvb.a7;
        ShapeDrawable b05 = lvb.b0(M11, lvb.v0(i9, hvbVar));
        fwb M12 = jwb.M(i9);
        linearLayout2.setBackground(b05);
        jwb.j(linearLayout2, b05, M12, null, hvbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        jwb.X(textView5, i8, hvbVar);
        textView5.setText(ag6.a0(null, null, 2131752460, uh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, j0f.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = lvb.r5;
        jwb.s(imageView, i10, hvbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, j0f.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, j0f.t(-2, 28, 1, 4, 0, 4, 0));
        x6f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        jwb.X(textView6, i8, hvbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        rt7.i(textView6);
        SpannableString spannableString2 = new SpannableString(t6b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new ofc(pl.o()), 0, spannableString2.length(), 33);
        textView6.setText(t6b.b1(false, ag6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = xq8.m(i2, textView6, j0f.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        jwb.X(m, i8, hvbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        rt7.i(m);
        String r = bjc.r(X1);
        String J0 = cc.J0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = ag6.M0(2131752468, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = ag6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(ux3.m(pl.U2(ag6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(m, j0f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    jwb.X(textView7, i8, hvbVar);
                    textView7.setTextSize(1, 14.0f);
                    io9.p(textView7, 17, null, 2131752453);
                    i2.addView(textView7, j0f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = lvb.b0(pl.M(28.0f), lvb.v0(i9, hvbVar));
                    fwb M13 = jwb.M(i9);
                    linearLayout3.setBackground(b06);
                    jwb.j(linearLayout3, b06, M13, null, hvbVar);
                    int M14 = pl.M(28.0f);
                    int v0 = lvb.v0(i9, hvbVar);
                    int v02 = lvb.v0(i9, hvbVar);
                    int i12 = lvb.i6;
                    int v = lvb.v(v02, lvb.v0(i12, hvbVar));
                    fg0 i0 = lvb.i0(M14, M14, M14, M14, v0, v, v);
                    fwb M15 = jwb.M(i9);
                    fwb p = jwb.p(i9, i12);
                    linearLayout3.setBackground(i0);
                    jwb.j(linearLayout3, i0, M15, p, hvbVar);
                    bf0 bf0Var4 = new bf0(context);
                    bf0Var4.setRoundRadius(pl.M(14.0f));
                    linearLayout3.addView(bf0Var4, j0f.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    jwb.X(textView8, i8, hvbVar);
                    linearLayout3.addView(textView8, j0f.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    jwb.s(imageView2, i10, hvbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, j0f.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, j0f.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    bf0Var = bf0Var4;
                    textView = textView8;
                } else {
                    bf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                b61 b61Var = new b61(hvbVar, context, true);
                b61Var.i(ag6.M0(2131752475, null), false, true);
                i2.addView(b61Var, j0f.o(-1, 48));
                ya6 ya6Var = new ya6(context, hvbVar);
                ya6Var.setText(pl.P2(ag6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
                ya6Var.setGravity(17);
                ya6Var.setTextSize(1, 12.0f);
                jwb.X(ya6Var, lvb.B6, hvbVar);
                jwb.G(ya6Var, lvb.Xc, hvbVar);
                i2.addView(ya6Var, j0f.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = i2;
                final byte b = 0;
                bf0Var2.setOnClickListener(new View.OnClickListener() { // from class: zg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ly0 ly0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    ly0Var.dismiss();
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    ly0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new jh1(bundle, ly0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                b61Var.setOnClickListener(new ah1(b61Var, jArr, i, starrefprogram, h, j, z, context, hvbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                zb7 zb7Var = new zb7((Object) jArr, i, (Object) bf0Var3, (Object) bf0Var, (Object) textView, (byte) 7);
                zb7Var.run();
                if (linearLayout != null) {
                    ju0.g(i).n();
                    ju0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new je(i, h, hvbVar, linearLayout4, jArr, zb7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: zg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ly0 ly0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    ly0Var.dismiss();
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    ly0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new jh1(bundle, ly0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.H(i6);
                h.show();
            }
            G = ag6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(ux3.m(pl.U2(ag6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(m, j0f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        b61 b61Var2 = new b61(hvbVar, context, true);
        b61Var2.i(ag6.M0(2131752475, null), false, true);
        i2.addView(b61Var2, j0f.o(-1, 48));
        ya6 ya6Var2 = new ya6(context, hvbVar);
        ya6Var2.setText(pl.P2(ag6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
        ya6Var2.setGravity(17);
        ya6Var2.setTextSize(1, 12.0f);
        jwb.X(ya6Var2, lvb.B6, hvbVar);
        jwb.G(ya6Var2, lvb.Xc, hvbVar);
        i2.addView(ya6Var2, j0f.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = i2;
        final byte b3 = 0;
        bf0Var2.setOnClickListener(new View.OnClickListener() { // from class: zg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ly0 ly0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            ly0Var.dismiss();
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ly0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new jh1(bundle, ly0Var));
                            break;
                        }
                        break;
                }
            }
        });
        b61Var2.setOnClickListener(new ah1(b61Var2, jArr, i, starrefprogram, h, j, z, context, hvbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        zb7 zb7Var2 = new zb7((Object) jArr, i, (Object) bf0Var3, (Object) bf0Var, (Object) textView, (byte) 7);
        zb7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: zg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ly0 ly0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            ly0Var.dismiss();
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ly0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new jh1(bundle, ly0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.H(i6);
        h.show();
    }

    public static ly0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, hvb hvbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ly0 ly0Var;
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
        ly0 h = io9.h(1, hvbVar, context, false);
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = io9.i(context, 1);
        i5.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = lvb.K(pl.M(40.0f), lvb.v0(connectedbotstarref.revoked ? lvb.nk : lvb.Fi, hvbVar));
        fwb M = jwb.M(connectedbotstarref.revoked ? lvb.nk : lvb.Fi);
        view.setBackground(K);
        jwb.j(view, K, M, null, hvbVar);
        frameLayout.addView(view, j0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, j0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = pl.M(50.0f);
            int i6 = lvb.h5;
            Drawable b0 = lvb.b0(M2, lvb.v0(i6, hvbVar));
            fwb M3 = jwb.M(i6);
            frameLayout2.setBackground(b0);
            jwb.j(frameLayout2, b0, M3, null, hvbVar);
            frameLayout.addView(frameLayout2, j0f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = lvb.b0(pl.M(9.5f), lvb.v0(connectedbotstarref.revoked ? lvb.nk : lvb.lk, hvbVar));
            fwb M4 = jwb.M(connectedbotstarref.revoked ? lvb.nk : lvb.lk);
            textView.setBackground(b02);
            jwb.j(textView, b02, M4, null, hvbVar);
            textView.setTextColor(-1);
            textView.setPadding(pl.M(6.66f), 0, pl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            no2 no2Var = new no2(R.drawable.mini_reply_user, 0);
            no2Var.I = 0.937f;
            no2Var.J = 0.937f;
            float f = -pl.M(1.33f);
            float M5 = pl.M(1.0f);
            no2Var.r = f;
            no2Var.s = M5;
            no2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, j0f.d(-1, 19.0f, rt7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, j0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = lvb.G6;
        jwb.X(textView2, i7, hvbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ag6.M0(2131752449, null));
        textView2.setTypeface(pl.o());
        i5.addView(textView2, j0f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = pl.M(28.0f);
        int i8 = lvb.a7;
        ShapeDrawable b03 = lvb.b0(M6, lvb.v0(i8, hvbVar));
        fwb M7 = jwb.M(i8);
        linearLayout3.setBackground(b03);
        jwb.j(linearLayout3, b03, M7, null, hvbVar);
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(14.0f));
        pc0 pc0Var = new pc0((hvb) null);
        linearLayout3.addView(bf0Var, j0f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        jwb.X(textView3, i7, hvbVar);
        textView3.setText(uh3.k(i, connectedbotstarref.bot_id));
        pc0Var.q(X1);
        bf0Var.g(X1, pc0Var);
        linearLayout3.addView(textView3, j0f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = lvb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView2, i9, hvbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, j0f.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, j0f.t(-2, 28, 1, 4, 0, 4, 0));
        x6f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        jwb.X(textView4, i7, hvbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(pl.U2(ag6.M0(2131752451, null)));
            ly0Var = h;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = cc.J0(i10);
                String r = bjc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                ly0Var = h;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = ag6.M0(2131752468, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = ag6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ag6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                io9.q(null, null, 2131752452, objArr, textView4);
            } else {
                ly0Var = h;
                i2 = i9;
                String J02 = cc.J0(i10);
                String r2 = bjc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = ag6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = ag6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = ag6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                io9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i5.addView(textView4, j0f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            jwb.X(textView5, i7, hvbVar);
            textView5.setTextSize(1, 14.0f);
            io9.p(textView5, 17, null, 2131752453);
            i5.addView(textView5, j0f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = lvb.b0(pl.M(28.0f), lvb.v0(i8, hvbVar));
            fwb M8 = jwb.M(i8);
            linearLayout4.setBackground(b04);
            jwb.j(linearLayout4, b04, M8, null, hvbVar);
            bf0 bf0Var2 = new bf0(context);
            bf0Var2.setRoundRadius(pl.M(14.0f));
            pc0 pc0Var2 = new pc0((hvb) null);
            linearLayout4.addView(bf0Var2, j0f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            jwb.X(textView6, i7, hvbVar);
            if (j >= 0) {
                TLRPC.User X12 = kh7.s1(i).X1(Long.valueOf(j));
                pc0Var2.q(X12);
                bf0Var2.g(X12, pc0Var2);
                textView6.setText(bjc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                pc0Var2.p(M0);
                bf0Var2.g(M0, pc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, j0f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            jwb.s(imageView3, i2, hvbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, j0f.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, j0f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        jwb.X(textView7, i7, hvbVar);
        int M9 = pl.M(8.0f);
        int i13 = i4;
        int v0 = lvb.v0(i13, hvbVar);
        int v02 = lvb.v0(i13, hvbVar);
        int i14 = lvb.i6;
        int v = lvb.v(v02, lvb.v0(i14, hvbVar));
        fg0 i0 = lvb.i0(M9, M9, M9, M9, v0, v, v);
        fwb M10 = jwb.M(i13);
        fwb p = jwb.p(i13, i14);
        textView7.setBackground(i0);
        jwb.j(textView7, i0, M10, p, hvbVar);
        textView7.setPadding(pl.M(16.0f), pl.M(14.66f), pl.M(16.0f), pl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, j0f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        b61 b61Var = new b61(hvbVar, context, true);
        if (connectedbotstarref.revoked) {
            b61Var.i(ag6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new no2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ag6.M0(2131752459, null));
            b61Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(b61Var, j0f.o(-1, 48));
        ya6 ya6Var = new ya6(context, hvbVar);
        long j2 = connectedbotstarref.participants;
        ya6Var.setText(j2 <= 0 ? ag6.a0(null, null, 2131752457, bjc.r(X1)) : ag6.G((int) j2, "ChannelAffiliateProgramLinkOpened", bjc.r(X1)));
        ya6Var.setGravity(17);
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.B6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        i5.addView(ya6Var, j0f.t(-1, -2, 49, 14, 12, 14, 2));
        ly0 ly0Var2 = ly0Var;
        ly0Var2.N = i5;
        ed7 ed7Var = new ed7(connectedbotstarref, ly0Var2, hvbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new s91(ed7Var, b));
        }
        gh1 gh1Var = new gh1(connectedbotstarref, i, ly0Var2, context, j, hvbVar, ed7Var);
        ly0 ly0Var3 = ly0Var2;
        b61Var.setOnClickListener(gh1Var);
        ly0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            ju0.g(i).n();
            ju0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener gh1Var2 = new gh1(i, ly0Var3, hvbVar, linearLayout5, j, context, connectedbotstarref);
            ly0Var3 = ly0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(gh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new sc1((Object) ly0Var3, (Object) connectedbotstarref2, (byte) 1));
        ly0Var3.H(lvb.h5);
        e S = LaunchActivity.S();
        if (!pl.Q1() && S != null && !pl.u1(S)) {
            ly0Var3.U(S);
        }
        ly0Var3.show();
        return ly0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ArrayList arrayList, ahc ahcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) o0(getParentActivity());
        rfc rfcVar = new rfc(-2);
        rfcVar.c = tbVar;
        arrayList.add(rfcVar);
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, ag6.M0(2131752480, null), ag6.M0(2131752481, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, ag6.M0(2131752478, null), ag6.M0(2131752479, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, ag6.M0(2131752476, null), ag6.M0(2131752477, null)));
        arrayList.add(rfc.C(1, null));
        ju0 g = ju0.g(this.currentAccount);
        long j = this.S;
        gu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            cq1.p(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = kh1.b;
                rfc L = rfc.L(kh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(rfc.p(29));
                arrayList.add(rfc.p(29));
                arrayList.add(rfc.p(29));
            }
            arrayList.add(rfc.C(2, null));
        }
        hu0 e = ju0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = ag6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ag6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(ag6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(ag6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(ag6.M0(2131752445, null).concat("v"));
                }
                int i4 = mh1.b;
                rfc L2 = rfc.L(mh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = kh1.b;
                    rfc L3 = rfc.L(kh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(rfc.p(29));
                    arrayList.add(rfc.p(29));
                    arrayList.add(rfc.p(29));
                }
                arrayList.add(rfc.C(3, null));
            }
            no2 no2Var = new no2(R.drawable.arrow_more, 0);
            no2Var.f = true;
            no2Var.I = 0.6f;
            no2Var.J = 0.6f;
            spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ih1(this, i3, ju0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = mh1.b;
            rfc L22 = rfc.L(mh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.C(3, null));
        }
        arrayList.add(rfc.k(this.V));
    }

    public final /* synthetic */ void E0(Context context, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, qd qdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ju0 g = ju0.g(this.currentAccount);
            long j = this.S;
            gu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            kh7.s1(i).k4(connectedstarrefbots.users, false);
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
            rt7.f(i).k(rt7.P3, Long.valueOf(d.b));
            d.a();
            hu0 e = ju0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        qdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        qd qdVar = new qd(3, null, getParentActivity());
        qdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = kh7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new yl(this, qdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ag6.M0(2131748750, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(ag6.a0(null, null, 2131748749, bjc.r(user)));
        alertDialog$Builder.j(ag6.M0(2131748748, null), new g11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                ny5 K = ny5.K(this, view);
                K.l(R.drawable.msg_bot, ag6.M0(2131746382, null), new y31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, ag6.M0(2131752885, null), new y31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, ag6.M0(2131751719, null), new sv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new ed7(this, context, X1, connectedbotstarref, (byte) 23), ag6.M0(2131748748, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = pl.M(238.0f);
        byte b = 4;
        h82 h82Var = new h82(context, b);
        this.V = h82Var;
        jwb.h(lvb.i5, null, h82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        jw4 jw4Var = new jw4(context, 1, 3);
        this.U = jw4Var;
        jw4Var.setImportantForAccessibility(4);
        zv4 zv4Var = this.U.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, j0f.d(rt7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(ag6.M0(2131752439, null), pl.U2(ag6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new g11((Object) this, (Object) context, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = rt7.P3;
        long j = this.S;
        if (i != i3) {
            if (i == rt7.O3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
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
            ju0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // f55
    public final yd9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // f55
    public final k2b m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.P3);
        rt7.f(this.currentAccount).b(this, rt7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.P3);
        rt7.f(this.currentAccount).n(this, rt7.O3);
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jw4 jw4Var = this.U;
        if (jw4Var != null) {
            jw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // f55, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jw4 jw4Var = this.U;
        if (jw4Var != null) {
            jw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
