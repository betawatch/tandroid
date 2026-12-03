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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ph1 extends x45 implements as7 {
    public final long S;
    public FrameLayout T;
    public bw4 U;
    public i82 V;
    public wb W;

    public ph1(long j) {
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, stb stbVar, boolean z) {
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
        final ly0 g = ep9.g(1, stbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, sye.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var2 = new bf0(context);
        bf0Var2.setRoundRadius(pl.M(30.0f));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(X1);
        bf0Var2.g(X1, pc0Var);
        d5f.a(bf0Var2);
        frameLayout2.addView(bf0Var2, sye.e(60, 60, es7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pl.M(10.0f);
            int i3 = wtb.h5;
            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i3, stbVar));
            qub M2 = uub.M(i3);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, stbVar);
            frameLayout3.setPadding(pl.M(1.33f), pl.M(1.33f), pl.M(1.33f), pl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = pl.M(10.0f);
            int i4 = wtb.lk;
            ShapeDrawable b02 = wtb.b0(M3, wtb.v0(i4, stbVar));
            qub M4 = uub.M(i4);
            textView2.setBackground(b02);
            uub.j(textView2, b02, M4, null, stbVar);
            textView2.setTypeface(pl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(pl.M(5.33f), 0, pl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) f5b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(f5b.U0(sb.toString(), 0.75f, new no2[1]));
            frameLayout3.addView(textView2, sye.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = en4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-pl.M(2.0825f));
        int i5 = wtb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(k, i5, stbVar, mode);
        frameLayout.addView(k, sye.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, sye.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        bf0 bf0Var3 = new bf0(context);
        bf0Var3.setRoundRadius(pl.M(30.0f));
        frameLayout4.addView(bf0Var3, sye.e(60, 60, es7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = pl.M(10.0f);
        int i6 = wtb.h5;
        Drawable b03 = wtb.b0(M5, wtb.v0(i6, stbVar));
        qub M6 = uub.M(i6);
        frameLayout5.setBackground(b03);
        uub.j(frameLayout5, b03, M6, null, stbVar);
        frameLayout5.setPadding(pl.M(1.33f), pl.M(1.33f), pl.M(1.33f), pl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = pl.M(10.0f);
        int i7 = wtb.Fi;
        Drawable b04 = wtb.b0(M7, wtb.v0(i7, stbVar));
        qub M8 = uub.M(i7);
        textView3.setBackground(b04);
        uub.j(textView3, b04, M8, null, stbVar);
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
        frameLayout5.addView(textView3, sye.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = wtb.G6;
        uub.X(textView4, i8, stbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(qf6.M0(2131752461, null));
        textView4.setTypeface(pl.o());
        i2.addView(textView4, sye.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = pl.M(28.0f);
        int i9 = wtb.a7;
        ShapeDrawable b05 = wtb.b0(M11, wtb.v0(i9, stbVar));
        qub M12 = uub.M(i9);
        linearLayout2.setBackground(b05);
        uub.j(linearLayout2, b05, M12, null, stbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        uub.X(textView5, i8, stbVar);
        textView5.setText(qf6.a0(null, null, 2131752460, vh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, sye.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = wtb.r5;
        uub.s(imageView, i10, stbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, sye.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        uub.X(textView6, i8, stbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        es7.i(textView6);
        SpannableString spannableString2 = new SpannableString(f5b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new zdc(pl.o()), 0, spannableString2.length(), 33);
        textView6.setText(f5b.b1(false, qf6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = op8.m(i2, textView6, sye.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        uub.X(m, i8, stbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        es7.i(m);
        String r = mhc.r(X1);
        String J0 = cc.J0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = qf6.M0(2131752468, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = qf6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(tx3.m(pl.U2(qf6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(m, sye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    uub.X(textView7, i8, stbVar);
                    textView7.setTextSize(1, 14.0f);
                    ep9.p(textView7, 17, null, 2131752453);
                    i2.addView(textView7, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = wtb.b0(pl.M(28.0f), wtb.v0(i9, stbVar));
                    qub M13 = uub.M(i9);
                    linearLayout3.setBackground(b06);
                    uub.j(linearLayout3, b06, M13, null, stbVar);
                    int M14 = pl.M(28.0f);
                    int v0 = wtb.v0(i9, stbVar);
                    int v02 = wtb.v0(i9, stbVar);
                    int i12 = wtb.i6;
                    int v = wtb.v(v02, wtb.v0(i12, stbVar));
                    fg0 i0 = wtb.i0(M14, M14, M14, M14, v0, v, v);
                    qub M15 = uub.M(i9);
                    qub p = uub.p(i9, i12);
                    linearLayout3.setBackground(i0);
                    uub.j(linearLayout3, i0, M15, p, stbVar);
                    bf0 bf0Var4 = new bf0(context);
                    bf0Var4.setRoundRadius(pl.M(14.0f));
                    linearLayout3.addView(bf0Var4, sye.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    uub.X(textView8, i8, stbVar);
                    linearLayout3.addView(textView8, sye.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    uub.s(imageView2, i10, stbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, sye.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    bf0Var = bf0Var4;
                    textView = textView8;
                } else {
                    bf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                b61 b61Var = new b61(stbVar, context, true);
                b61Var.i(qf6.M0(2131752475, null), false, true);
                i2.addView(b61Var, sye.o(-1, 48));
                oa6 oa6Var = new oa6(context, stbVar);
                oa6Var.setText(pl.P2(qf6.M0(2131752474, null), -1, 0, new zg1(context, (byte) 0), null));
                oa6Var.setGravity(17);
                oa6Var.setTextSize(1, 12.0f);
                uub.X(oa6Var, wtb.B6, stbVar);
                uub.G(oa6Var, wtb.Xc, stbVar);
                i2.addView(oa6Var, sye.t(-1, -2, 49, 14, 14, 14, 6));
                g.N = i2;
                final byte b = 0;
                bf0Var2.setOnClickListener(new View.OnClickListener() { // from class: ah1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ly0 ly0Var = g;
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
                                    S2.presentFragment(new kh1(bundle, ly0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                b61Var.setOnClickListener(new bh1(b61Var, jArr, i, starrefprogram, g, j, z, context, stbVar, X1));
                g.setOnDismissListener(new h5((byte) 6));
                ob7 ob7Var = new ob7((Object) jArr, i, (Object) bf0Var3, (Object) bf0Var, (Object) textView, (byte) 7);
                ob7Var.run();
                if (linearLayout != null) {
                    ju0.g(i).n();
                    ju0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new je(i, g, stbVar, linearLayout4, jArr, ob7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ah1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ly0 ly0Var = g;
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
                                    S2.presentFragment(new kh1(bundle, ly0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                g.I(i6);
                g.show();
            }
            G = qf6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(tx3.m(pl.U2(qf6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(m, sye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        b61 b61Var2 = new b61(stbVar, context, true);
        b61Var2.i(qf6.M0(2131752475, null), false, true);
        i2.addView(b61Var2, sye.o(-1, 48));
        oa6 oa6Var2 = new oa6(context, stbVar);
        oa6Var2.setText(pl.P2(qf6.M0(2131752474, null), -1, 0, new zg1(context, (byte) 0), null));
        oa6Var2.setGravity(17);
        oa6Var2.setTextSize(1, 12.0f);
        uub.X(oa6Var2, wtb.B6, stbVar);
        uub.G(oa6Var2, wtb.Xc, stbVar);
        i2.addView(oa6Var2, sye.t(-1, -2, 49, 14, 14, 14, 6));
        g.N = i2;
        final byte b3 = 0;
        bf0Var2.setOnClickListener(new View.OnClickListener() { // from class: ah1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ly0 ly0Var = g;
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
                            S2.presentFragment(new kh1(bundle, ly0Var));
                            break;
                        }
                        break;
                }
            }
        });
        b61Var2.setOnClickListener(new bh1(b61Var2, jArr, i, starrefprogram, g, j, z, context, stbVar, X1));
        g.setOnDismissListener(new h5((byte) 6));
        ob7 ob7Var2 = new ob7((Object) jArr, i, (Object) bf0Var3, (Object) bf0Var, (Object) textView, (byte) 7);
        ob7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ah1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ly0 ly0Var = g;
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
                            S2.presentFragment(new kh1(bundle, ly0Var));
                            break;
                        }
                        break;
                }
            }
        });
        g.I(i6);
        g.show();
    }

    public static ly0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, stb stbVar) {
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
        ly0 g = ep9.g(1, stbVar, context, false);
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = ep9.i(context, 1);
        i5.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = wtb.K(pl.M(40.0f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.Fi, stbVar));
        qub M = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.Fi);
        view.setBackground(K);
        uub.j(view, K, M, null, stbVar);
        frameLayout.addView(view, sye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, sye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = pl.M(50.0f);
            int i6 = wtb.h5;
            Drawable b0 = wtb.b0(M2, wtb.v0(i6, stbVar));
            qub M3 = uub.M(i6);
            frameLayout2.setBackground(b0);
            uub.j(frameLayout2, b0, M3, null, stbVar);
            frameLayout.addView(frameLayout2, sye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = wtb.b0(pl.M(9.5f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.lk, stbVar));
            qub M4 = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.lk);
            textView.setBackground(b02);
            uub.j(textView, b02, M4, null, stbVar);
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
            frameLayout2.addView(textView, sye.d(-1, 19.0f, es7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = wtb.G6;
        uub.X(textView2, i7, stbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(qf6.M0(2131752449, null));
        textView2.setTypeface(pl.o());
        i5.addView(textView2, sye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = pl.M(28.0f);
        int i8 = wtb.a7;
        ShapeDrawable b03 = wtb.b0(M6, wtb.v0(i8, stbVar));
        qub M7 = uub.M(i8);
        linearLayout3.setBackground(b03);
        uub.j(linearLayout3, b03, M7, null, stbVar);
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(14.0f));
        pc0 pc0Var = new pc0((stb) null);
        linearLayout3.addView(bf0Var, sye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        uub.X(textView3, i7, stbVar);
        textView3.setText(vh3.k(i, connectedbotstarref.bot_id));
        pc0Var.q(X1);
        bf0Var.g(X1, pc0Var);
        linearLayout3.addView(textView3, sye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = wtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i9, stbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        uub.X(textView4, i7, stbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(pl.U2(qf6.M0(2131752451, null)));
            ly0Var = g;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = cc.J0(i10);
                String r = mhc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                ly0Var = g;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = qf6.M0(2131752468, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = qf6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = qf6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                ep9.q(null, null, 2131752452, objArr, textView4);
            } else {
                ly0Var = g;
                i2 = i9;
                String J02 = cc.J0(i10);
                String r2 = mhc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = qf6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = qf6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = qf6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                ep9.q(null, null, 2131752450, objArr2, textView4);
            }
        }
        i5.addView(textView4, sye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            uub.X(textView5, i7, stbVar);
            textView5.setTextSize(1, 14.0f);
            ep9.p(textView5, 17, null, 2131752453);
            i5.addView(textView5, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = wtb.b0(pl.M(28.0f), wtb.v0(i8, stbVar));
            qub M8 = uub.M(i8);
            linearLayout4.setBackground(b04);
            uub.j(linearLayout4, b04, M8, null, stbVar);
            bf0 bf0Var2 = new bf0(context);
            bf0Var2.setRoundRadius(pl.M(14.0f));
            pc0 pc0Var2 = new pc0((stb) null);
            linearLayout4.addView(bf0Var2, sye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            uub.X(textView6, i7, stbVar);
            if (j >= 0) {
                TLRPC.User X12 = ah7.s1(i).X1(Long.valueOf(j));
                pc0Var2.q(X12);
                bf0Var2.g(X12, pc0Var2);
                textView6.setText(mhc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
                pc0Var2.p(M0);
                bf0Var2.g(M0, pc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, sye.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            uub.s(imageView3, i2, stbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, sye.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, sye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        uub.X(textView7, i7, stbVar);
        int M9 = pl.M(8.0f);
        int i13 = i4;
        int v0 = wtb.v0(i13, stbVar);
        int v02 = wtb.v0(i13, stbVar);
        int i14 = wtb.i6;
        int v = wtb.v(v02, wtb.v0(i14, stbVar));
        fg0 i0 = wtb.i0(M9, M9, M9, M9, v0, v, v);
        qub M10 = uub.M(i13);
        qub p = uub.p(i13, i14);
        textView7.setBackground(i0);
        uub.j(textView7, i0, M10, p, stbVar);
        textView7.setPadding(pl.M(16.0f), pl.M(14.66f), pl.M(16.0f), pl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        b61 b61Var = new b61(stbVar, context, true);
        if (connectedbotstarref.revoked) {
            b61Var.i(qf6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new no2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131752459, null));
            b61Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(b61Var, sye.o(-1, 48));
        oa6 oa6Var = new oa6(context, stbVar);
        long j2 = connectedbotstarref.participants;
        oa6Var.setText(j2 <= 0 ? qf6.a0(null, null, 2131752457, mhc.r(X1)) : qf6.G((int) j2, "ChannelAffiliateProgramLinkOpened", mhc.r(X1)));
        oa6Var.setGravity(17);
        oa6Var.setTextSize(1, 12.0f);
        uub.X(oa6Var, wtb.B6, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        i5.addView(oa6Var, sye.t(-1, -2, 49, 14, 12, 14, 2));
        ly0 ly0Var2 = ly0Var;
        ly0Var2.N = i5;
        dd7 dd7Var = new dd7(connectedbotstarref, ly0Var2, stbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new s91(dd7Var, b));
        }
        hh1 hh1Var = new hh1(connectedbotstarref, i, ly0Var2, context, j, stbVar, dd7Var);
        ly0 ly0Var3 = ly0Var2;
        b61Var.setOnClickListener(hh1Var);
        ly0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            ju0.g(i).n();
            ju0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener hh1Var2 = new hh1(i, ly0Var3, stbVar, linearLayout5, j, context, connectedbotstarref);
            ly0Var3 = ly0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new sc1((Object) ly0Var3, (Object) connectedbotstarref2, (byte) 1));
        ly0Var3.I(wtb.h5);
        e S = LaunchActivity.S();
        if (!pl.Q1() && S != null && !pl.u1(S)) {
            ly0Var3.U(S);
        }
        ly0Var3.show();
        return ly0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ArrayList arrayList, lfc lfcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) o0(getParentActivity());
        cec cecVar = new cec(-2);
        cecVar.c = tbVar;
        arrayList.add(cecVar);
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, qf6.M0(2131752480, null), qf6.M0(2131752481, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, qf6.M0(2131752478, null), qf6.M0(2131752479, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, qf6.M0(2131752476, null), qf6.M0(2131752477, null)));
        arrayList.add(cec.C(1, null));
        ju0 g = ju0.g(this.currentAccount);
        long j = this.S;
        gu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(cec.v(qf6.M0(2131752448, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = lh1.b;
                cec L = cec.L(lh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(cec.p(29));
                arrayList.add(cec.p(29));
                arrayList.add(cec.p(29));
            }
            arrayList.add(cec.C(2, null));
        }
        hu0 e = ju0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = qf6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qf6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(qf6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(qf6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(qf6.M0(2131752445, null).concat("v"));
                }
                int i4 = nh1.b;
                cec L2 = cec.L(nh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = lh1.b;
                    cec L3 = cec.L(lh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(cec.p(29));
                    arrayList.add(cec.p(29));
                    arrayList.add(cec.p(29));
                }
                arrayList.add(cec.C(3, null));
            }
            no2 no2Var = new no2(R.drawable.arrow_more, 0);
            no2Var.f = true;
            no2Var.I = 0.6f;
            no2Var.J = 0.6f;
            spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new jh1(this, i3, ju0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = nh1.b;
            cec L22 = cec.L(nh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(cec.p(29));
            arrayList.add(cec.p(29));
            arrayList.add(cec.p(29));
            arrayList.add(cec.C(3, null));
        }
        arrayList.add(cec.k(this.V));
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
            ah7.s1(i).k4(connectedstarrefbots.users, false);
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
            es7.f(i).k(es7.N3, Long.valueOf(d.b));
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
        editconnectedstarrefbot.peer = ah7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new yl(this, qdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = qf6.M0(2131748750, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.a0(null, null, 2131748749, mhc.r(user)));
        alertDialog$Builder.j(qf6.M0(2131748748, null), new g11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                dy5 K = dy5.K(this, view);
                K.l(R.drawable.msg_bot, qf6.M0(2131746422, null), new y31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, qf6.M0(2131752885, null), new y31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, qf6.M0(2131751719, null), new sv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new dd7(this, context, X1, connectedbotstarref, (byte) 23), qf6.M0(2131748748, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // x45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = pl.M(238.0f);
        byte b = 4;
        i82 i82Var = new i82(context, b);
        this.V = i82Var;
        uub.h(wtb.i5, null, i82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        bw4 bw4Var = new bw4(context, 1, 3);
        this.U = bw4Var;
        bw4Var.setImportantForAccessibility(4);
        rv4 rv4Var = this.U.b;
        rv4Var.z = wtb.Wk;
        rv4Var.A = wtb.Xk;
        rv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, sye.d(es7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(qf6.M0(2131752439, null), pl.U2(qf6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new g11((Object) this, (Object) context, (byte) 8));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.c.setItemAnimator(zd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = es7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == es7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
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

    @Override // x45
    public final sc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // x45
    public final x0b m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.N3);
        es7.f(this.currentAccount).b(this, es7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.N3);
        es7.f(this.currentAccount).n(this, es7.M3);
    }

    @Override // x45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bw4 bw4Var = this.U;
        if (bw4Var != null) {
            bw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // x45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bw4 bw4Var = this.U;
        if (bw4Var != null) {
            bw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
