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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oh1 extends w45 implements as7 {
    public final long S;
    public FrameLayout T;
    public aw4 U;
    public h82 V;
    public wb W;

    public oh1(long j) {
        this.S = j;
        this.N = true;
        this.M = ol.M(60.0f);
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
        af0 af0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final ky0 h = dn9.h(1, stbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, tye.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        af0 af0Var2 = new af0(context);
        af0Var2.setRoundRadius(ol.M(30.0f));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(X1);
        af0Var2.g(X1, oc0Var);
        e5f.a(af0Var2);
        frameLayout2.addView(af0Var2, tye.e(60, 60, es7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = ol.M(10.0f);
            int i2 = xtb.h5;
            ShapeDrawable b0 = xtb.b0(M, xtb.v0(i2, stbVar));
            rub M2 = vub.M(i2);
            frameLayout3.setBackground(b0);
            vub.j(frameLayout3, b0, M2, null, stbVar);
            frameLayout3.setPadding(ol.M(1.33f), ol.M(1.33f), ol.M(1.33f), ol.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = ol.M(10.0f);
            int i3 = xtb.lk;
            ShapeDrawable b02 = xtb.b0(M3, xtb.v0(i3, stbVar));
            rub M4 = vub.M(i3);
            textView2.setBackground(b02);
            vub.j(textView2, b02, M4, null, stbVar);
            textView2.setTypeface(ol.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(ol.M(5.33f), 0, ol.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) f5b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(f5b.U0(sb.toString(), 0.75f, new mo2[1]));
            frameLayout3.addView(textView2, tye.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, tye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = jg4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-ol.M(2.0825f));
        int i4 = xtb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(k, i4, stbVar, mode);
        frameLayout.addView(k, tye.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, tye.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        af0 af0Var3 = new af0(context);
        af0Var3.setRoundRadius(ol.M(30.0f));
        frameLayout4.addView(af0Var3, tye.e(60, 60, es7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = ol.M(10.0f);
        int i5 = xtb.h5;
        Drawable b03 = xtb.b0(M5, xtb.v0(i5, stbVar));
        rub M6 = vub.M(i5);
        frameLayout5.setBackground(b03);
        vub.j(frameLayout5, b03, M6, null, stbVar);
        frameLayout5.setPadding(ol.M(1.33f), ol.M(1.33f), ol.M(1.33f), ol.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = ol.M(10.0f);
        int i6 = xtb.Fi;
        Drawable b04 = xtb.b0(M7, xtb.v0(i6, stbVar));
        rub M8 = vub.M(i6);
        textView3.setBackground(b04);
        vub.j(textView3, b04, M8, null, stbVar);
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(ol.M(5.33f), 0, ol.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) cc.J0(starrefprogram.commission_permille)));
        mo2 mo2Var = new mo2(R.drawable.msg_link_1, 0);
        mo2Var.I = 0.65f;
        mo2Var.J = 0.65f;
        mo2Var.H = 0.7f;
        float M9 = ol.M(-2.0f);
        float M10 = ol.M(0.0f);
        mo2Var.r = M9;
        mo2Var.s = M10;
        spannableString.setSpan(mo2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, tye.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, tye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = xtb.G6;
        vub.X(textView4, i7, stbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(pf6.M0(2131752461, null));
        textView4.setTypeface(ol.o());
        j2.addView(textView4, tye.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = ol.M(28.0f);
        int i8 = xtb.a7;
        ShapeDrawable b05 = xtb.b0(M11, xtb.v0(i8, stbVar));
        rub M12 = vub.M(i8);
        linearLayout2.setBackground(b05);
        vub.j(linearLayout2, b05, M12, null, stbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        vub.X(textView5, i7, stbVar);
        textView5.setText(pf6.a0(null, null, 2131752460, uh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, tye.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = xtb.r5;
        vub.s(imageView, i9, stbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, tye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, tye.t(-2, 28, 1, 4, 0, 4, 0));
        e5f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        vub.X(textView6, i7, stbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        es7.i(textView6);
        SpannableString spannableString2 = new SpannableString(f5b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new zdc(ol.o()), 0, spannableString2.length(), 33);
        textView6.setText(f5b.b1(false, pf6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = op8.m(j2, textView6, tye.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        vub.X(m, i7, stbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        es7.i(m);
        String r = mhc.r(X1);
        String J0 = cc.J0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = pf6.M0(2131752468, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = pf6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(sx3.m(ol.T2(pf6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, tye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    vub.X(textView7, i7, stbVar);
                    textView7.setTextSize(1, 14.0f);
                    dn9.q(textView7, 17, null, 2131752453);
                    j2.addView(textView7, tye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = xtb.b0(ol.M(28.0f), xtb.v0(i8, stbVar));
                    rub M13 = vub.M(i8);
                    linearLayout3.setBackground(b06);
                    vub.j(linearLayout3, b06, M13, null, stbVar);
                    int M14 = ol.M(28.0f);
                    int v0 = xtb.v0(i8, stbVar);
                    int v02 = xtb.v0(i8, stbVar);
                    int i11 = xtb.i6;
                    int v = xtb.v(v02, xtb.v0(i11, stbVar));
                    eg0 i0 = xtb.i0(M14, M14, M14, M14, v0, v, v);
                    rub M15 = vub.M(i8);
                    rub p = vub.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    vub.j(linearLayout3, i0, M15, p, stbVar);
                    af0 af0Var4 = new af0(context);
                    af0Var4.setRoundRadius(ol.M(14.0f));
                    linearLayout3.addView(af0Var4, tye.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    vub.X(textView8, i7, stbVar);
                    linearLayout3.addView(textView8, tye.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    vub.s(imageView2, i9, stbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, tye.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, tye.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    af0Var = af0Var4;
                    textView = textView8;
                } else {
                    af0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                a61 a61Var = new a61(stbVar, context, true);
                a61Var.i(pf6.M0(2131752475, null), false, true);
                j2.addView(a61Var, tye.o(-1, 48));
                na6 na6Var = new na6(context, stbVar);
                na6Var.setText(ol.O2(pf6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
                na6Var.setGravity(17);
                na6Var.setTextSize(1, 12.0f);
                vub.X(na6Var, xtb.B6, stbVar);
                vub.G(na6Var, xtb.Xc, stbVar);
                j2.addView(na6Var, tye.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = j2;
                final byte b = 0;
                af0Var2.setOnClickListener(new View.OnClickListener() { // from class: zg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ky0 ky0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    ky0Var.dismiss();
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    ky0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new jh1(bundle, ky0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                a61Var.setOnClickListener(new ah1(a61Var, jArr, i, starrefprogram, h, j, z, context, stbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                ob7 ob7Var = new ob7((Object) jArr, i, (Object) af0Var3, (Object) af0Var, (Object) textView, (byte) 7);
                ob7Var.run();
                if (linearLayout != null) {
                    iu0.g(i).n();
                    iu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ie(i, h, stbVar, linearLayout4, jArr, ob7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: zg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ky0 ky0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    ky0Var.dismiss();
                                    S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    ky0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new jh1(bundle, ky0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.I(i5);
                h.show();
            }
            G = pf6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(sx3.m(ol.T2(pf6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, tye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        a61 a61Var2 = new a61(stbVar, context, true);
        a61Var2.i(pf6.M0(2131752475, null), false, true);
        j2.addView(a61Var2, tye.o(-1, 48));
        na6 na6Var2 = new na6(context, stbVar);
        na6Var2.setText(ol.O2(pf6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
        na6Var2.setGravity(17);
        na6Var2.setTextSize(1, 12.0f);
        vub.X(na6Var2, xtb.B6, stbVar);
        vub.G(na6Var2, xtb.Xc, stbVar);
        j2.addView(na6Var2, tye.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = j2;
        final byte b3 = 0;
        af0Var2.setOnClickListener(new View.OnClickListener() { // from class: zg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ky0 ky0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            ky0Var.dismiss();
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ky0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new jh1(bundle, ky0Var));
                            break;
                        }
                        break;
                }
            }
        });
        a61Var2.setOnClickListener(new ah1(a61Var2, jArr, i, starrefprogram, h, j, z, context, stbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        ob7 ob7Var2 = new ob7((Object) jArr, i, (Object) af0Var3, (Object) af0Var, (Object) textView, (byte) 7);
        ob7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: zg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ky0 ky0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            ky0Var.dismiss();
                            S.presentFragment(ProfileActivity.Q2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ky0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new jh1(bundle, ky0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.I(i5);
        h.show();
    }

    public static ky0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, stb stbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ky0 ky0Var;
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
        ky0 h = dn9.h(1, stbVar, context, false);
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = xtb.K(ol.M(40.0f), xtb.v0(connectedbotstarref.revoked ? xtb.nk : xtb.Fi, stbVar));
        rub M = vub.M(connectedbotstarref.revoked ? xtb.nk : xtb.Fi);
        view.setBackground(K);
        vub.j(view, K, M, null, stbVar);
        frameLayout.addView(view, tye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, tye.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = ol.M(50.0f);
            int i5 = xtb.h5;
            Drawable b0 = xtb.b0(M2, xtb.v0(i5, stbVar));
            rub M3 = vub.M(i5);
            frameLayout2.setBackground(b0);
            vub.j(frameLayout2, b0, M3, null, stbVar);
            frameLayout.addView(frameLayout2, tye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = xtb.b0(ol.M(9.5f), xtb.v0(connectedbotstarref.revoked ? xtb.nk : xtb.lk, stbVar));
            rub M4 = vub.M(connectedbotstarref.revoked ? xtb.nk : xtb.lk);
            textView.setBackground(b02);
            vub.j(textView, b02, M4, null, stbVar);
            textView.setTextColor(-1);
            textView.setPadding(ol.M(6.66f), 0, ol.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            mo2 mo2Var = new mo2(R.drawable.mini_reply_user, 0);
            mo2Var.I = 0.937f;
            mo2Var.J = 0.937f;
            float f = -ol.M(1.33f);
            float M5 = ol.M(1.0f);
            mo2Var.r = f;
            mo2Var.s = M5;
            mo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, tye.d(-1, 19.0f, es7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = xtb.G6;
        vub.X(textView2, i6, stbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131752449, null));
        textView2.setTypeface(ol.o());
        j2.addView(textView2, tye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = ol.M(28.0f);
        int i7 = xtb.a7;
        ShapeDrawable b03 = xtb.b0(M6, xtb.v0(i7, stbVar));
        rub M7 = vub.M(i7);
        linearLayout3.setBackground(b03);
        vub.j(linearLayout3, b03, M7, null, stbVar);
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(14.0f));
        oc0 oc0Var = new oc0((stb) null);
        linearLayout3.addView(af0Var, tye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        vub.X(textView3, i6, stbVar);
        textView3.setText(uh3.k(i, connectedbotstarref.bot_id));
        oc0Var.q(X1);
        af0Var.g(X1, oc0Var);
        linearLayout3.addView(textView3, tye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = xtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView2, i8, stbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, tye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, tye.t(-2, 28, 1, 4, 0, 4, 0));
        e5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        vub.X(textView4, i6, stbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ol.T2(pf6.M0(2131752451, null)));
            ky0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = cc.J0(i9);
                String r = mhc.r(X1);
                int i10 = connectedbotstarref.duration_months;
                ky0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = pf6.M0(2131752468, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = pf6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = pf6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                dn9.r(null, null, 2131752452, objArr, textView4);
            } else {
                ky0Var = h;
                i2 = i8;
                String J02 = cc.J0(i9);
                String r2 = mhc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = pf6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = pf6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = pf6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dn9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, tye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            vub.X(textView5, i6, stbVar);
            textView5.setTextSize(1, 14.0f);
            dn9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, tye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = xtb.b0(ol.M(28.0f), xtb.v0(i7, stbVar));
            rub M8 = vub.M(i7);
            linearLayout4.setBackground(b04);
            vub.j(linearLayout4, b04, M8, null, stbVar);
            af0 af0Var2 = new af0(context);
            af0Var2.setRoundRadius(ol.M(14.0f));
            oc0 oc0Var2 = new oc0((stb) null);
            linearLayout4.addView(af0Var2, tye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            vub.X(textView6, i6, stbVar);
            if (j >= 0) {
                TLRPC.User X12 = zg7.s1(i).X1(Long.valueOf(j));
                oc0Var2.q(X12);
                af0Var2.g(X12, oc0Var2);
                textView6.setText(mhc.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                oc0Var2.p(M0);
                af0Var2.g(M0, oc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, tye.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            vub.s(imageView3, i2, stbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, tye.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, tye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        vub.X(textView7, i6, stbVar);
        int M9 = ol.M(8.0f);
        int i12 = i4;
        int v0 = xtb.v0(i12, stbVar);
        int v02 = xtb.v0(i12, stbVar);
        int i13 = xtb.i6;
        int v = xtb.v(v02, xtb.v0(i13, stbVar));
        eg0 i0 = xtb.i0(M9, M9, M9, M9, v0, v, v);
        rub M10 = vub.M(i12);
        rub p = vub.p(i12, i13);
        textView7.setBackground(i0);
        vub.j(textView7, i0, M10, p, stbVar);
        textView7.setPadding(ol.M(16.0f), ol.M(14.66f), ol.M(16.0f), ol.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, tye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        a61 a61Var = new a61(stbVar, context, true);
        if (connectedbotstarref.revoked) {
            a61Var.i(pf6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) pf6.M0(2131752459, null));
            a61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(a61Var, tye.o(-1, 48));
        na6 na6Var = new na6(context, stbVar);
        long j3 = connectedbotstarref.participants;
        na6Var.setText(j3 <= 0 ? pf6.a0(null, null, 2131752457, mhc.r(X1)) : pf6.G((int) j3, "ChannelAffiliateProgramLinkOpened", mhc.r(X1)));
        na6Var.setGravity(17);
        na6Var.setTextSize(1, 12.0f);
        vub.X(na6Var, xtb.B6, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        j2.addView(na6Var, tye.t(-1, -2, 49, 14, 12, 14, 2));
        ky0 ky0Var2 = ky0Var;
        ky0Var2.N = j2;
        rd7 rd7Var = new rd7(connectedbotstarref, ky0Var2, stbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new r91(rd7Var, b));
        }
        gh1 gh1Var = new gh1(connectedbotstarref, i, ky0Var2, context, j, stbVar, rd7Var);
        ky0 ky0Var3 = ky0Var2;
        a61Var.setOnClickListener(gh1Var);
        ky0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            iu0.g(i).n();
            iu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener gh1Var2 = new gh1(i, ky0Var3, stbVar, linearLayout5, j, context, connectedbotstarref);
            ky0Var3 = ky0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(gh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new rc1((Object) ky0Var3, (Object) connectedbotstarref2, (byte) 1));
        ky0Var3.I(xtb.h5);
        e S = LaunchActivity.S();
        if (!ol.P1() && S != null && !ol.t1(S)) {
            ky0Var3.U(S);
        }
        ky0Var3.show();
        return ky0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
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
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, pf6.M0(2131752480, null), pf6.M0(2131752481, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, pf6.M0(2131752478, null), pf6.M0(2131752479, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, pf6.M0(2131752476, null), pf6.M0(2131752477, null)));
        arrayList.add(cec.C(1, null));
        iu0 g = iu0.g(this.currentAccount);
        long j = this.S;
        fu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            cq1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = kh1.b;
                cec L = cec.L(kh1.class);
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
        gu0 e = iu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = pf6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) pf6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(pf6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(pf6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(pf6.M0(2131752445, null).concat("v"));
                }
                int i4 = mh1.b;
                cec L2 = cec.L(mh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = kh1.b;
                    cec L3 = cec.L(kh1.class);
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
            mo2 mo2Var = new mo2(R.drawable.arrow_more, 0);
            mo2Var.f = true;
            mo2Var.I = 0.6f;
            mo2Var.J = 0.6f;
            spannableString.setSpan(mo2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ih1(this, i3, iu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = mh1.b;
            cec L22 = cec.L(mh1.class);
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

    public final void F0(TLObject tLObject, pd pdVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            iu0 g = iu0.g(this.currentAccount);
            long j = this.S;
            fu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            zg7.s1(i).i4(connectedstarrefbots.users, false);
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
            gu0 e = iu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        pdVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        pd pdVar = new pd(3, null, getParentActivity());
        pdVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = zg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new xl(this, pdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = pf6.M0(2131748750, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.a0(null, null, 2131748749, mhc.r(user)));
        alertDialog$Builder.j(pf6.M0(2131748748, null), new f11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                cy5 K = cy5.K(this, view);
                K.l(R.drawable.msg_bot, pf6.M0(2131746422, null), new x31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, pf6.M0(2131752885, null), new x31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, pf6.M0(2131751719, null), new rv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new rd7(this, context, X1, connectedbotstarref, (byte) 23), pf6.M0(2131748748, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = ol.M(238.0f);
        byte b = 4;
        h82 h82Var = new h82(context, b);
        this.V = h82Var;
        vub.h(xtb.i5, null, h82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        aw4 aw4Var = new aw4(context, 1, 3);
        this.U = aw4Var;
        aw4Var.setImportantForAccessibility(4);
        qv4 qv4Var = this.U.b;
        qv4Var.z = xtb.Wk;
        qv4Var.A = xtb.Xk;
        qv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, tye.d(es7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(pf6.M0(2131752439, null), ol.T2(pf6.M0(2131752440, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new f11((Object) this, (Object) context, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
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
            iu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // w45
    public final sc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // w45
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

    @Override // w45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
