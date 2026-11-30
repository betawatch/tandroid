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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pg1 extends j25 implements ap7 {
    public final long S;
    public FrameLayout T;
    public fu4 U;
    public z62 V;
    public vb W;

    public pg1(long j) {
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
    public static void I0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, kqb kqbVar, boolean z) {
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
        final nx0 h = ck9.h(1, kqbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, que.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var2 = new de0(context);
        de0Var2.setRoundRadius(gl.M(30.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(X1);
        de0Var2.g(X1, rb0Var);
        g1f.a(de0Var2);
        frameLayout2.addView(de0Var2, que.e(60, 60, ep7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = gl.M(10.0f);
            int i2 = pqb.h5;
            ShapeDrawable b0 = pqb.b0(M, pqb.v0(i2, kqbVar));
            jrb M2 = nrb.M(i2);
            frameLayout3.setBackground(b0);
            nrb.j(frameLayout3, b0, M2, null, kqbVar);
            frameLayout3.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = gl.M(10.0f);
            int i3 = pqb.lk;
            ShapeDrawable b02 = pqb.b0(M3, pqb.v0(i3, kqbVar));
            jrb M4 = nrb.M(i3);
            textView2.setBackground(b02);
            nrb.j(textView2, b02, M4, null, kqbVar);
            textView2.setTypeface(gl.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) b2b.H0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(b2b.T0(sb.toString(), 0.75f, new fn2[1]));
            frameLayout3.addView(textView2, que.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = me4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-gl.M(2.0825f));
        int i4 = pqb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(k, i4, kqbVar, mode);
        frameLayout.addView(k, que.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, que.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        de0 de0Var3 = new de0(context);
        de0Var3.setRoundRadius(gl.M(30.0f));
        frameLayout4.addView(de0Var3, que.e(60, 60, ep7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = gl.M(10.0f);
        int i5 = pqb.h5;
        Drawable b03 = pqb.b0(M5, pqb.v0(i5, kqbVar));
        jrb M6 = nrb.M(i5);
        frameLayout5.setBackground(b03);
        nrb.j(frameLayout5, b03, M6, null, kqbVar);
        frameLayout5.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = gl.M(10.0f);
        int i6 = pqb.Fi;
        Drawable b04 = pqb.b0(M7, pqb.v0(i6, kqbVar));
        jrb M8 = nrb.M(i6);
        textView3.setBackground(b04);
        nrb.j(textView3, b04, M8, null, kqbVar);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) bc.I0(starrefprogram.commission_permille)));
        fn2 fn2Var = new fn2(R.drawable.msg_link_1, 0);
        fn2Var.I = 0.65f;
        fn2Var.J = 0.65f;
        fn2Var.H = 0.7f;
        float M9 = gl.M(-2.0f);
        float M10 = gl.M(0.0f);
        fn2Var.r = M9;
        fn2Var.s = M10;
        spannableString.setSpan(fn2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, que.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, que.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = pqb.G6;
        nrb.X(textView4, i7, kqbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(sc6.M0(2131752461, null));
        textView4.setTypeface(gl.o());
        j2.addView(textView4, que.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = gl.M(28.0f);
        int i8 = pqb.a7;
        ShapeDrawable b05 = pqb.b0(M11, pqb.v0(i8, kqbVar));
        jrb M12 = nrb.M(i8);
        linearLayout2.setBackground(b05);
        nrb.j(linearLayout2, b05, M12, null, kqbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        nrb.X(textView5, i7, kqbVar);
        textView5.setText(sc6.a0(null, null, 2131752460, fg3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, que.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = pqb.r5;
        nrb.s(imageView, i9, kqbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, que.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, que.t(-2, 28, 1, 4, 0, 4, 0));
        g1f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        nrb.X(textView6, i7, kqbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        ep7.i(textView6);
        SpannableString spannableString2 = new SpannableString(b2b.H0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new qac(gl.o()), 0, spannableString2.length(), 33);
        textView6.setText(b2b.a1(false, sc6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = km8.m(j2, textView6, que.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        nrb.X(m, i7, kqbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        ep7.i(m);
        String r = cec.r(X1);
        String I0 = bc.I0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = sc6.M0(2131752468, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = sc6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = I0;
                objArr[2] = G;
                m.setText(yv3.m(gl.T2(sc6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, que.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    nrb.X(textView7, i7, kqbVar);
                    textView7.setTextSize(1, 14.0f);
                    ck9.q(textView7, 17, null, 2131752453);
                    j2.addView(textView7, que.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = pqb.b0(gl.M(28.0f), pqb.v0(i8, kqbVar));
                    jrb M13 = nrb.M(i8);
                    linearLayout3.setBackground(b06);
                    nrb.j(linearLayout3, b06, M13, null, kqbVar);
                    int M14 = gl.M(28.0f);
                    int v0 = pqb.v0(i8, kqbVar);
                    int v02 = pqb.v0(i8, kqbVar);
                    int i11 = pqb.i6;
                    int v = pqb.v(v02, pqb.v0(i11, kqbVar));
                    hf0 i0 = pqb.i0(M14, M14, M14, M14, v0, v, v);
                    jrb M15 = nrb.M(i8);
                    jrb p = nrb.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    nrb.j(linearLayout3, i0, M15, p, kqbVar);
                    de0 de0Var4 = new de0(context);
                    de0Var4.setRoundRadius(gl.M(14.0f));
                    linearLayout3.addView(de0Var4, que.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    nrb.X(textView8, i7, kqbVar);
                    linearLayout3.addView(textView8, que.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    nrb.s(imageView2, i9, kqbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, que.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, que.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    de0Var = de0Var4;
                    textView = textView8;
                } else {
                    de0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                d51 d51Var = new d51(kqbVar, context, true);
                d51Var.i(sc6.M0(2131752475, null), false, true);
                j2.addView(d51Var, que.o(-1, 48));
                s76 s76Var = new s76(context, kqbVar);
                s76Var.setText(gl.O2(sc6.M0(2131752474, null), -1, 0, new zf1(context, (byte) 0), null));
                s76Var.setGravity(17);
                s76Var.setTextSize(1, 12.0f);
                nrb.X(s76Var, pqb.B6, kqbVar);
                nrb.G(s76Var, pqb.Xc, kqbVar);
                j2.addView(s76Var, que.t(-1, -2, 49, 14, 14, 14, 6));
                h.O = j2;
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
                d51Var.setOnClickListener(new bg1(d51Var, jArr, i, starrefprogram, h, j, z, context, kqbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                s87 s87Var = new s87((Object) jArr, i, (Object) de0Var3, (Object) de0Var, (Object) textView, (byte) 7);
                s87Var.run();
                if (linearLayout != null) {
                    kt0.g(i).n();
                    kt0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ae(i, h, kqbVar, linearLayout4, jArr, s87Var));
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
                h.L(i5);
                h.show();
            }
            G = sc6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = I0;
        objArr2[2] = G;
        m.setText(yv3.m(gl.T2(sc6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, que.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        d51 d51Var2 = new d51(kqbVar, context, true);
        d51Var2.i(sc6.M0(2131752475, null), false, true);
        j2.addView(d51Var2, que.o(-1, 48));
        s76 s76Var2 = new s76(context, kqbVar);
        s76Var2.setText(gl.O2(sc6.M0(2131752474, null), -1, 0, new zf1(context, (byte) 0), null));
        s76Var2.setGravity(17);
        s76Var2.setTextSize(1, 12.0f);
        nrb.X(s76Var2, pqb.B6, kqbVar);
        nrb.G(s76Var2, pqb.Xc, kqbVar);
        j2.addView(s76Var2, que.t(-1, -2, 49, 14, 14, 14, 6));
        h.O = j2;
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
        d51Var2.setOnClickListener(new bg1(d51Var2, jArr, i, starrefprogram, h, j, z, context, kqbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        s87 s87Var2 = new s87((Object) jArr, i, (Object) de0Var3, (Object) de0Var, (Object) textView, (byte) 7);
        s87Var2.run();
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
        h.L(i5);
        h.show();
    }

    public static nx0 J0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, kqb kqbVar) {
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
        nx0 h = ck9.h(1, kqbVar, context, false);
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = pqb.K(gl.M(40.0f), pqb.v0(connectedbotstarref.revoked ? pqb.nk : pqb.Fi, kqbVar));
        jrb M = nrb.M(connectedbotstarref.revoked ? pqb.nk : pqb.Fi);
        view.setBackground(K);
        nrb.j(view, K, M, null, kqbVar);
        frameLayout.addView(view, que.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, que.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = gl.M(50.0f);
            int i5 = pqb.h5;
            Drawable b0 = pqb.b0(M2, pqb.v0(i5, kqbVar));
            jrb M3 = nrb.M(i5);
            frameLayout2.setBackground(b0);
            nrb.j(frameLayout2, b0, M3, null, kqbVar);
            frameLayout.addView(frameLayout2, que.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = pqb.b0(gl.M(9.5f), pqb.v0(connectedbotstarref.revoked ? pqb.nk : pqb.lk, kqbVar));
            jrb M4 = nrb.M(connectedbotstarref.revoked ? pqb.nk : pqb.lk);
            textView.setBackground(b02);
            nrb.j(textView, b02, M4, null, kqbVar);
            textView.setTextColor(-1);
            textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            fn2 fn2Var = new fn2(R.drawable.mini_reply_user, 0);
            fn2Var.I = 0.937f;
            fn2Var.J = 0.937f;
            float f = -gl.M(1.33f);
            float M5 = gl.M(1.0f);
            fn2Var.r = f;
            fn2Var.s = M5;
            fn2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, que.d(-1, 19.0f, ep7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, que.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = pqb.G6;
        nrb.X(textView2, i6, kqbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131752449, null));
        textView2.setTypeface(gl.o());
        j2.addView(textView2, que.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = gl.M(28.0f);
        int i7 = pqb.a7;
        ShapeDrawable b03 = pqb.b0(M6, pqb.v0(i7, kqbVar));
        jrb M7 = nrb.M(i7);
        linearLayout3.setBackground(b03);
        nrb.j(linearLayout3, b03, M7, null, kqbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(14.0f));
        rb0 rb0Var = new rb0((kqb) null);
        linearLayout3.addView(de0Var, que.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        nrb.X(textView3, i6, kqbVar);
        textView3.setText(fg3.k(i, connectedbotstarref.bot_id));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout3.addView(textView3, que.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = pqb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView2, i8, kqbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, que.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, que.t(-2, 28, 1, 4, 0, 4, 0));
        g1f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        nrb.X(textView4, i6, kqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(gl.T2(sc6.M0(2131752451, null)));
            nx0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String I0 = bc.I0(i9);
                String r = cec.r(X1);
                int i10 = connectedbotstarref.duration_months;
                nx0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = sc6.M0(2131752468, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = sc6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = sc6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = I0;
                objArr[1] = r;
                objArr[2] = G2;
                ck9.r(null, null, 2131752452, objArr, textView4);
            } else {
                nx0Var = h;
                i2 = i8;
                String I02 = bc.I0(i9);
                String r2 = cec.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = sc6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = sc6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = sc6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = I02;
                objArr2[1] = r2;
                objArr2[2] = G;
                ck9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, que.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            nrb.X(textView5, i6, kqbVar);
            textView5.setTextSize(1, 14.0f);
            ck9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, que.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = pqb.b0(gl.M(28.0f), pqb.v0(i7, kqbVar));
            jrb M8 = nrb.M(i7);
            linearLayout4.setBackground(b04);
            nrb.j(linearLayout4, b04, M8, null, kqbVar);
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(gl.M(14.0f));
            rb0 rb0Var2 = new rb0((kqb) null);
            linearLayout4.addView(de0Var2, que.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            nrb.X(textView6, i6, kqbVar);
            if (j >= 0) {
                TLRPC.User X12 = ce7.s1(i).X1(Long.valueOf(j));
                rb0Var2.q(X12);
                de0Var2.g(X12, rb0Var2);
                textView6.setText(cec.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                rb0Var2.p(M0);
                de0Var2.g(M0, rb0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, que.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            nrb.s(imageView3, i2, kqbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, que.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, que.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        nrb.X(textView7, i6, kqbVar);
        int M9 = gl.M(8.0f);
        int i12 = i4;
        int v0 = pqb.v0(i12, kqbVar);
        int v02 = pqb.v0(i12, kqbVar);
        int i13 = pqb.i6;
        int v = pqb.v(v02, pqb.v0(i13, kqbVar));
        hf0 i0 = pqb.i0(M9, M9, M9, M9, v0, v, v);
        jrb M10 = nrb.M(i12);
        jrb p = nrb.p(i12, i13);
        textView7.setBackground(i0);
        nrb.j(textView7, i0, M10, p, kqbVar);
        textView7.setPadding(gl.M(16.0f), gl.M(14.66f), gl.M(16.0f), gl.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, que.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d51 d51Var = new d51(kqbVar, context, true);
        if (connectedbotstarref.revoked) {
            d51Var.i(sc6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new fn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131752459, null));
            d51Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(d51Var, que.o(-1, 48));
        s76 s76Var = new s76(context, kqbVar);
        long j3 = connectedbotstarref.participants;
        s76Var.setText(j3 <= 0 ? sc6.a0(null, null, 2131752457, cec.r(X1)) : sc6.G((int) j3, "ChannelAffiliateProgramLinkOpened", cec.r(X1)));
        s76Var.setGravity(17);
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.B6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        j2.addView(s76Var, que.t(-1, -2, 49, 14, 12, 14, 2));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = j2;
        va7 va7Var = new va7(connectedbotstarref, nx0Var2, kqbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new t81(va7Var, b));
        }
        hg1 hg1Var = new hg1(connectedbotstarref, i, nx0Var2, context, j, kqbVar, va7Var);
        nx0 nx0Var3 = nx0Var2;
        d51Var.setOnClickListener(hg1Var);
        nx0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            kt0.g(i).n();
            kt0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener hg1Var2 = new hg1(i, nx0Var3, kqbVar, linearLayout5, j, context, connectedbotstarref);
            nx0Var3 = nx0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hg1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ub1((Object) nx0Var3, (Object) connectedbotstarref2, (byte) 1));
        nx0Var3.L(pqb.h5);
        e S = LaunchActivity.S();
        if (!gl.P1() && S != null && !gl.t1(S)) {
            nx0Var3.X(S);
        }
        nx0Var3.show();
        return nx0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(ArrayList arrayList, ccc cccVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        sb sbVar = (sb) m0(getParentActivity());
        tac tacVar = new tac(-2);
        tacVar.c = sbVar;
        arrayList.add(tacVar);
        arrayList.add(zb.i(R.drawable.menu_feature_reliable, sc6.M0(2131752480, null), sc6.M0(2131752481, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_transparent, sc6.M0(2131752478, null), sc6.M0(2131752479, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_simple, sc6.M0(2131752476, null), sc6.M0(2131752477, null)));
        arrayList.add(tac.B(1, null));
        kt0 g = kt0.g(this.currentAccount);
        long j = this.S;
        ht0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            dp1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = lg1.b;
                tac K = tac.K(lg1.class);
                K.H = connectedbotstarref;
                K.s = true;
                arrayList.add(K);
            }
            if (!d.d || d.g) {
                arrayList.add(tac.p(29));
                arrayList.add(tac.p(29));
                arrayList.add(tac.p(29));
            }
            arrayList.add(tac.B(2, null));
        }
        it0 e = kt0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = sc6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(sc6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(sc6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(sc6.M0(2131752445, null).concat("v"));
                }
                int i4 = ng1.b;
                tac K2 = tac.K(ng1.class);
                K2.m = M0;
                K2.n = spannableStringBuilder;
                arrayList.add(K2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = lg1.b;
                    tac K3 = tac.K(lg1.class);
                    K3.H = obj;
                    K3.s = true;
                    arrayList.add(K3);
                }
                if (e.d || e.h) {
                    arrayList.add(tac.p(29));
                    arrayList.add(tac.p(29));
                    arrayList.add(tac.p(29));
                }
                arrayList.add(tac.B(3, null));
            }
            fn2 fn2Var = new fn2(R.drawable.arrow_more, 0);
            fn2Var.f = true;
            fn2Var.I = 0.6f;
            fn2Var.J = 0.6f;
            spannableString.setSpan(fn2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new jg1(this, i3, kt0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = ng1.b;
            tac K22 = tac.K(ng1.class);
            K22.m = M0;
            K22.n = spannableStringBuilder;
            arrayList.add(K22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            arrayList.add(tac.B(3, null));
        }
        arrayList.add(tac.k(this.V));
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
            kt0 g = kt0.g(this.currentAccount);
            long j = this.S;
            ht0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ce7.s1(i).j4(connectedstarrefbots.users, false);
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
            ep7.f(i).k(ep7.O3, Long.valueOf(d.b));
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
        hdVar.dismiss();
    }

    public final void F0(TL_payments.connectedBotStarRef connectedbotstarref) {
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ce7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new pl(this, hdVar, (byte) 10));
    }

    public final void G0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = sc6.M0(2131748753, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.a0(null, null, 2131748752, cec.r(user)));
        alertDialog$Builder.j(sc6.M0(2131748751, null), new i01((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean H0(Context context, View view, int i) {
        vb vbVar = this.W;
        if (vbVar != null) {
            Object obj = vbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                gv5 K = gv5.K(this, view);
                K.l(R.drawable.msg_bot, sc6.M0(2131746427, null), new a31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, sc6.M0(2131752885, null), new a31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, sc6.M0(2131751719, null), new tu0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new va7(this, context, X1, connectedbotstarref, (byte) 23), sc6.M0(2131748751, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = gl.M(238.0f);
        byte b = 4;
        z62 z62Var = new z62(context, b);
        this.V = z62Var;
        nrb.h(pqb.i5, null, z62Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        fu4 fu4Var = new fu4(context, 1, 3);
        this.U = fu4Var;
        fu4Var.setImportantForAccessibility(4);
        vt4 vt4Var = this.U.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, que.d(ep7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        h0(sc6.M0(2131752439, null), gl.T2(sc6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new i01((Object) this, (Object) context, (byte) 8));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb vbVar;
        int i3 = ep7.O3;
        long j = this.S;
        if (i != i3) {
            if (i == ep7.N3 && ((Long) objArr[0]).longValue() == j && (vbVar = this.W) != null) {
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
            kt0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // j25
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = vbVar;
        return vbVar;
    }

    @Override // j25
    public final sxa k0() {
        ub ubVar = new ub(getParentActivity(), (byte) 1);
        ubVar.c();
        return ubVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.O3);
        ep7.f(this.currentAccount).b(this, ep7.N3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.O3);
        ep7.f(this.currentAccount).n(this, ep7.N3);
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
