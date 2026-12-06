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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uh1 extends l55 implements ut7 {
    public final long S;
    public FrameLayout T;
    public ow4 U;
    public m82 V;
    public yb W;

    public uh1(long j) {
        this.S = j;
        this.N = true;
        this.M = ul.M(60.0f);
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, nvb nvbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        gf0 gf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final qy0 h = to9.h(1, nvbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, n0f.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        gf0 gf0Var2 = new gf0(context);
        gf0Var2.setRoundRadius(ul.M(30.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(X1);
        gf0Var2.g(X1, uc0Var);
        b7f.a(gf0Var2);
        frameLayout2.addView(gf0Var2, n0f.e(60, 60, yt7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = ul.M(10.0f);
            int i2 = svb.h5;
            ShapeDrawable b0 = svb.b0(M, svb.w0(i2, nvbVar));
            mwb M2 = qwb.M(i2);
            frameLayout3.setBackground(b0);
            qwb.j(frameLayout3, b0, M2, null, nvbVar);
            frameLayout3.setPadding(ul.M(1.33f), ul.M(1.33f), ul.M(1.33f), ul.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = ul.M(10.0f);
            int i3 = svb.jk;
            ShapeDrawable b02 = svb.b0(M3, svb.w0(i3, nvbVar));
            mwb M4 = qwb.M(i3);
            textView2.setBackground(b02);
            qwb.j(textView2, b02, M4, null, nvbVar);
            textView2.setTypeface(ul.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(ul.M(5.33f), 0, ul.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) c7b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(c7b.U0(sb.toString(), 0.75f, new ro2[1]));
            frameLayout3.addView(textView2, n0f.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = xg4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-ul.M(2.0825f));
        int i4 = svb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(k, i4, nvbVar, mode);
        frameLayout.addView(k, n0f.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, n0f.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        gf0 gf0Var3 = new gf0(context);
        gf0Var3.setRoundRadius(ul.M(30.0f));
        frameLayout4.addView(gf0Var3, n0f.e(60, 60, yt7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = ul.M(10.0f);
        int i5 = svb.h5;
        Drawable b03 = svb.b0(M5, svb.w0(i5, nvbVar));
        mwb M6 = qwb.M(i5);
        frameLayout5.setBackground(b03);
        qwb.j(frameLayout5, b03, M6, null, nvbVar);
        frameLayout5.setPadding(ul.M(1.33f), ul.M(1.33f), ul.M(1.33f), ul.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = ul.M(10.0f);
        int i6 = svb.Di;
        Drawable b04 = svb.b0(M7, svb.w0(i6, nvbVar));
        mwb M8 = qwb.M(i6);
        textView3.setBackground(b04);
        qwb.j(textView3, b04, M8, null, nvbVar);
        textView3.setTypeface(ul.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(ul.M(5.33f), 0, ul.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) ec.J0(starrefprogram.commission_permille)));
        ro2 ro2Var = new ro2(R.drawable.msg_link_1, 0);
        ro2Var.I = 0.65f;
        ro2Var.J = 0.65f;
        ro2Var.H = 0.7f;
        float M9 = ul.M(-2.0f);
        float M10 = ul.M(0.0f);
        ro2Var.r = M9;
        ro2Var.s = M10;
        spannableString.setSpan(ro2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, n0f.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = svb.G6;
        qwb.X(textView4, i7, nvbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(fg6.M0(2131752462, null));
        textView4.setTypeface(ul.o());
        j2.addView(textView4, n0f.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = ul.M(28.0f);
        int i8 = svb.a7;
        ShapeDrawable b05 = svb.b0(M11, svb.w0(i8, nvbVar));
        mwb M12 = qwb.M(i8);
        linearLayout2.setBackground(b05);
        qwb.j(linearLayout2, b05, M12, null, nvbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        qwb.X(textView5, i7, nvbVar);
        textView5.setText(fg6.a0(null, null, 2131752461, ai3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, n0f.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = svb.r5;
        qwb.s(imageView, i9, nvbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, n0f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, n0f.t(-2, 28, 1, 4, 0, 4, 0));
        b7f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        qwb.X(textView6, i7, nvbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        yt7.i(textView6);
        SpannableString spannableString2 = new SpannableString(c7b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new vfc(ul.o()), 0, spannableString2.length(), 33);
        textView6.setText(c7b.b1(false, fg6.V(null, null, 2131752471, spannableString2), 0.725f, null));
        TextView m = er8.m(j2, textView6, n0f.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        qwb.X(m, i7, nvbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        yt7.i(m);
        String r = ijc.r(X1);
        String J0 = ec.J0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = fg6.M0(2131752469, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = fg6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(yx3.m(ul.U2(fg6.a0(null, null, 2131752470, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, n0f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    qwb.X(textView7, i7, nvbVar);
                    textView7.setTextSize(1, 14.0f);
                    to9.q(textView7, 17, null, 2131752454);
                    j2.addView(textView7, n0f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = svb.b0(ul.M(28.0f), svb.w0(i8, nvbVar));
                    mwb M13 = qwb.M(i8);
                    linearLayout3.setBackground(b06);
                    qwb.j(linearLayout3, b06, M13, null, nvbVar);
                    int M14 = ul.M(28.0f);
                    int w0 = svb.w0(i8, nvbVar);
                    int w02 = svb.w0(i8, nvbVar);
                    int i11 = svb.i6;
                    int v = svb.v(w02, svb.w0(i11, nvbVar));
                    kg0 i0 = svb.i0(M14, M14, M14, M14, w0, v, v);
                    mwb M15 = qwb.M(i8);
                    mwb p = qwb.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    qwb.j(linearLayout3, i0, M15, p, nvbVar);
                    gf0 gf0Var4 = new gf0(context);
                    gf0Var4.setRoundRadius(ul.M(14.0f));
                    linearLayout3.addView(gf0Var4, n0f.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    qwb.X(textView8, i7, nvbVar);
                    linearLayout3.addView(textView8, n0f.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    qwb.s(imageView2, i9, nvbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, n0f.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, n0f.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    gf0Var = gf0Var4;
                    textView = textView8;
                } else {
                    gf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                g61 g61Var = new g61(nvbVar, context, true);
                g61Var.i(fg6.M0(2131752476, null), false, true);
                j2.addView(g61Var, n0f.o(-1, 48));
                db6 db6Var = new db6(context, nvbVar);
                db6Var.setText(ul.P2(fg6.M0(2131752475, null), -1, 0, new eh1(context, (byte) 0), null));
                db6Var.setGravity(17);
                db6Var.setTextSize(1, 12.0f);
                qwb.X(db6Var, svb.B6, nvbVar);
                qwb.G(db6Var, svb.Xc, nvbVar);
                j2.addView(db6Var, n0f.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = j2;
                final byte b = 0;
                gf0Var2.setOnClickListener(new View.OnClickListener() { // from class: fh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        qy0 qy0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    qy0Var.dismiss();
                                    S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    qy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new ph1(bundle, qy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                g61Var.setOnClickListener(new gh1(g61Var, jArr, i, starrefprogram, h, j, z, context, nvbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                hc7 hc7Var = new hc7((Object) jArr, i, (Object) gf0Var3, (Object) gf0Var, (Object) textView, (byte) 7);
                hc7Var.run();
                if (linearLayout != null) {
                    ou0.g(i).n();
                    ou0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new pe(i, h, nvbVar, linearLayout4, jArr, hc7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: fh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        qy0 qy0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    qy0Var.dismiss();
                                    S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    qy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new ph1(bundle, qy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.H(i5);
                h.show();
            }
            G = fg6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(yx3.m(ul.U2(fg6.a0(null, null, 2131752470, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, n0f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        g61 g61Var2 = new g61(nvbVar, context, true);
        g61Var2.i(fg6.M0(2131752476, null), false, true);
        j2.addView(g61Var2, n0f.o(-1, 48));
        db6 db6Var2 = new db6(context, nvbVar);
        db6Var2.setText(ul.P2(fg6.M0(2131752475, null), -1, 0, new eh1(context, (byte) 0), null));
        db6Var2.setGravity(17);
        db6Var2.setTextSize(1, 12.0f);
        qwb.X(db6Var2, svb.B6, nvbVar);
        qwb.G(db6Var2, svb.Xc, nvbVar);
        j2.addView(db6Var2, n0f.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = j2;
        final byte b3 = 0;
        gf0Var2.setOnClickListener(new View.OnClickListener() { // from class: fh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                qy0 qy0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            qy0Var.dismiss();
                            S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            qy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new ph1(bundle, qy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        g61Var2.setOnClickListener(new gh1(g61Var2, jArr, i, starrefprogram, h, j, z, context, nvbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        hc7 hc7Var2 = new hc7((Object) jArr, i, (Object) gf0Var3, (Object) gf0Var, (Object) textView, (byte) 7);
        hc7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: fh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                qy0 qy0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            qy0Var.dismiss();
                            S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            qy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new ph1(bundle, qy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.H(i5);
        h.show();
    }

    public static qy0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, nvb nvbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        qy0 qy0Var;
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
        qy0 h = to9.h(1, nvbVar, context, false);
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = svb.K(ul.M(40.0f), svb.w0(connectedbotstarref.revoked ? svb.lk : svb.Di, nvbVar));
        mwb M = qwb.M(connectedbotstarref.revoked ? svb.lk : svb.Di);
        view.setBackground(K);
        qwb.j(view, K, M, null, nvbVar);
        frameLayout.addView(view, n0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, n0f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = ul.M(50.0f);
            int i5 = svb.h5;
            Drawable b0 = svb.b0(M2, svb.w0(i5, nvbVar));
            mwb M3 = qwb.M(i5);
            frameLayout2.setBackground(b0);
            qwb.j(frameLayout2, b0, M3, null, nvbVar);
            frameLayout.addView(frameLayout2, n0f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ul.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = svb.b0(ul.M(9.5f), svb.w0(connectedbotstarref.revoked ? svb.lk : svb.jk, nvbVar));
            mwb M4 = qwb.M(connectedbotstarref.revoked ? svb.lk : svb.jk);
            textView.setBackground(b02);
            qwb.j(textView, b02, M4, null, nvbVar);
            textView.setTextColor(-1);
            textView.setPadding(ul.M(6.66f), 0, ul.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            ro2 ro2Var = new ro2(R.drawable.mini_reply_user, 0);
            ro2Var.I = 0.937f;
            ro2Var.J = 0.937f;
            float f = -ul.M(1.33f);
            float M5 = ul.M(1.0f);
            ro2Var.r = f;
            ro2Var.s = M5;
            ro2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, n0f.d(-1, 19.0f, yt7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = svb.G6;
        qwb.X(textView2, i6, nvbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(fg6.M0(2131752450, null));
        textView2.setTypeface(ul.o());
        j2.addView(textView2, n0f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = ul.M(28.0f);
        int i7 = svb.a7;
        ShapeDrawable b03 = svb.b0(M6, svb.w0(i7, nvbVar));
        mwb M7 = qwb.M(i7);
        linearLayout3.setBackground(b03);
        qwb.j(linearLayout3, b03, M7, null, nvbVar);
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(14.0f));
        uc0 uc0Var = new uc0((nvb) null);
        linearLayout3.addView(gf0Var, n0f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        qwb.X(textView3, i6, nvbVar);
        textView3.setText(ai3.k(i, connectedbotstarref.bot_id));
        uc0Var.q(X1);
        gf0Var.g(X1, uc0Var);
        linearLayout3.addView(textView3, n0f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = svb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView2, i8, nvbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, n0f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, n0f.t(-2, 28, 1, 4, 0, 4, 0));
        b7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        qwb.X(textView4, i6, nvbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ul.U2(fg6.M0(2131752452, null)));
            qy0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = ec.J0(i9);
                String r = ijc.r(X1);
                int i10 = connectedbotstarref.duration_months;
                qy0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = fg6.M0(2131752469, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = fg6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = fg6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                to9.r(null, null, 2131752453, objArr, textView4);
            } else {
                qy0Var = h;
                i2 = i8;
                String J02 = ec.J0(i9);
                String r2 = ijc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = fg6.M0(2131752469, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = fg6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = fg6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                to9.r(null, null, 2131752451, objArr2, textView4);
            }
        }
        j2.addView(textView4, n0f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            qwb.X(textView5, i6, nvbVar);
            textView5.setTextSize(1, 14.0f);
            to9.q(textView5, 17, null, 2131752454);
            j2.addView(textView5, n0f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = svb.b0(ul.M(28.0f), svb.w0(i7, nvbVar));
            mwb M8 = qwb.M(i7);
            linearLayout4.setBackground(b04);
            qwb.j(linearLayout4, b04, M8, null, nvbVar);
            gf0 gf0Var2 = new gf0(context);
            gf0Var2.setRoundRadius(ul.M(14.0f));
            uc0 uc0Var2 = new uc0((nvb) null);
            linearLayout4.addView(gf0Var2, n0f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            qwb.X(textView6, i6, nvbVar);
            if (j >= 0) {
                TLRPC.User X12 = qh7.s1(i).X1(Long.valueOf(j));
                uc0Var2.q(X12);
                gf0Var2.g(X12, uc0Var2);
                textView6.setText(ijc.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                uc0Var2.p(M0);
                gf0Var2.g(M0, uc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, n0f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            qwb.s(imageView3, i2, nvbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, n0f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, n0f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        qwb.X(textView7, i6, nvbVar);
        int M9 = ul.M(8.0f);
        int i12 = i4;
        int w0 = svb.w0(i12, nvbVar);
        int w02 = svb.w0(i12, nvbVar);
        int i13 = svb.i6;
        int v = svb.v(w02, svb.w0(i13, nvbVar));
        kg0 i0 = svb.i0(M9, M9, M9, M9, w0, v, v);
        mwb M10 = qwb.M(i12);
        mwb p = qwb.p(i12, i13);
        textView7.setBackground(i0);
        qwb.j(textView7, i0, M10, p, nvbVar);
        textView7.setPadding(ul.M(16.0f), ul.M(14.66f), ul.M(16.0f), ul.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, n0f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        g61 g61Var = new g61(nvbVar, context, true);
        if (connectedbotstarref.revoked) {
            g61Var.i(fg6.M0(2131752455, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new ro2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fg6.M0(2131752460, null));
            g61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(g61Var, n0f.o(-1, 48));
        db6 db6Var = new db6(context, nvbVar);
        long j3 = connectedbotstarref.participants;
        db6Var.setText(j3 <= 0 ? fg6.a0(null, null, 2131752458, ijc.r(X1)) : fg6.G((int) j3, "ChannelAffiliateProgramLinkOpened", ijc.r(X1)));
        db6Var.setGravity(17);
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.B6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        j2.addView(db6Var, n0f.t(-1, -2, 49, 14, 12, 14, 2));
        qy0 qy0Var2 = qy0Var;
        qy0Var2.N = j2;
        ie7 ie7Var = new ie7(connectedbotstarref, qy0Var2, nvbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new x91(ie7Var, b));
        }
        mh1 mh1Var = new mh1(connectedbotstarref, i, qy0Var2, context, j, nvbVar, ie7Var);
        qy0 qy0Var3 = qy0Var2;
        g61Var.setOnClickListener(mh1Var);
        qy0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            ou0.g(i).n();
            ou0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener mh1Var2 = new mh1(i, qy0Var3, nvbVar, linearLayout5, j, context, connectedbotstarref);
            qy0Var3 = qy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(mh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new xc1((Object) qy0Var3, (Object) connectedbotstarref2, (byte) 1));
        qy0Var3.H(svb.h5);
        e S = LaunchActivity.S();
        if (!ul.Q1() && S != null && !ul.u1(S)) {
            qy0Var3.U(S);
        }
        qy0Var3.show();
        return qy0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ArrayList arrayList, hhc hhcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        vb vbVar = (vb) o0(getParentActivity());
        yfc yfcVar = new yfc(-2);
        yfcVar.c = vbVar;
        arrayList.add(yfcVar);
        arrayList.add(cc.i(R.drawable.menu_feature_reliable, fg6.M0(2131752481, null), fg6.M0(2131752482, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_transparent, fg6.M0(2131752479, null), fg6.M0(2131752480, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_simple, fg6.M0(2131752477, null), fg6.M0(2131752478, null)));
        arrayList.add(yfc.C(1, null));
        ou0 g = ou0.g(this.currentAccount);
        long j = this.S;
        lu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(yfc.v(fg6.M0(2131752449, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = qh1.b;
                yfc L = yfc.L(qh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(yfc.p(29));
                arrayList.add(yfc.p(29));
                arrayList.add(yfc.p(29));
            }
            arrayList.add(yfc.C(2, null));
        }
        mu0 e = ou0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = fg6.M0(2131752448, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fg6.M0(2131752447, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(fg6.M0(2131752445, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(fg6.M0(2131752444, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(fg6.M0(2131752446, null).concat("v"));
                }
                int i4 = sh1.b;
                yfc L2 = yfc.L(sh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = qh1.b;
                    yfc L3 = yfc.L(qh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(yfc.p(29));
                    arrayList.add(yfc.p(29));
                    arrayList.add(yfc.p(29));
                }
                arrayList.add(yfc.C(3, null));
            }
            ro2 ro2Var = new ro2(R.drawable.arrow_more, 0);
            ro2Var.f = true;
            ro2Var.I = 0.6f;
            ro2Var.J = 0.6f;
            spannableString.setSpan(ro2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new oh1(this, i3, ou0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = sh1.b;
            yfc L22 = yfc.L(sh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(yfc.p(29));
            arrayList.add(yfc.p(29));
            arrayList.add(yfc.p(29));
            arrayList.add(yfc.C(3, null));
        }
        arrayList.add(yfc.k(this.V));
    }

    public final /* synthetic */ void E0(Context context, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, wd wdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ou0 g = ou0.g(this.currentAccount);
            long j = this.S;
            lu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            qh7.s1(i).k4(connectedstarrefbots.users, false);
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
            yt7.f(i).k(yt7.P3, Long.valueOf(d.b));
            d.a();
            mu0 e = ou0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        wdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        wd wdVar = new wd(3, null, getParentActivity());
        wdVar.t(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = qh7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new dm(this, wdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = fg6.M0(2131748751, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0(null, null, 2131748750, ijc.r(user)));
        alertDialog$Builder.j(fg6.M0(2131748749, null), new l11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                sy5 K = sy5.K(this, view);
                K.l(R.drawable.msg_bot, fg6.M0(2131746383, null), new d41(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, fg6.M0(2131752886, null), new d41(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, fg6.M0(2131751720, null), new xv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new ie7(this, context, X1, connectedbotstarref, (byte) 23), fg6.M0(2131748749, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = ul.M(238.0f);
        byte b = 4;
        m82 m82Var = new m82(context, b);
        this.V = m82Var;
        qwb.h(svb.i5, null, m82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ow4 ow4Var = new ow4(context, 1, 3);
        this.U = ow4Var;
        ow4Var.setImportantForAccessibility(4);
        ew4 ew4Var = this.U.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, n0f.d(yt7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(fg6.M0(2131752440, null), ul.U2(fg6.M0(2131752441, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new l11((Object) this, (Object) context, (byte) 8));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb ybVar;
        int i3 = yt7.P3;
        long j = this.S;
        if (i != i3) {
            if (i == yt7.O3 && ((Long) objArr[0]).longValue() == j && (ybVar = this.W) != null) {
                ybVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            yb ybVar2 = this.W;
            if (ybVar2 != null) {
                ybVar2.O(true);
            }
            ou0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // l55
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = ybVar;
        return ybVar;
    }

    @Override // l55
    public final t2b m0() {
        xb xbVar = new xb(getParentActivity(), (byte) 1);
        xbVar.c();
        return xbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.P3);
        yt7.f(this.currentAccount).b(this, yt7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.P3);
        yt7.f(this.currentAccount).n(this, yt7.O3);
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
