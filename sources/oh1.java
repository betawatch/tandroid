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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oh1 extends v45 implements zr7 {
    public final long S;
    public FrameLayout T;
    public zv4 U;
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, rtb rtbVar, boolean z) {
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
        final ky0 h = cn9.h(1, rtbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, sye.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        af0 af0Var2 = new af0(context);
        af0Var2.setRoundRadius(ol.M(30.0f));
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.q(X1);
        af0Var2.g(X1, oc0Var);
        d5f.a(af0Var2);
        frameLayout2.addView(af0Var2, sye.e(60, 60, ds7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = ol.M(10.0f);
            int i2 = wtb.h5;
            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, rtbVar));
            qub M2 = uub.M(i2);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, rtbVar);
            frameLayout3.setPadding(ol.M(1.33f), ol.M(1.33f), ol.M(1.33f), ol.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = ol.M(10.0f);
            int i3 = wtb.lk;
            ShapeDrawable b02 = wtb.b0(M3, wtb.v0(i3, rtbVar));
            qub M4 = uub.M(i3);
            textView2.setBackground(b02);
            uub.j(textView2, b02, M4, null, rtbVar);
            textView2.setTypeface(ol.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(ol.M(5.33f), 0, ol.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) e5b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(e5b.U0(sb.toString(), 0.75f, new mo2[1]));
            frameLayout3.addView(textView2, sye.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = ig4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-ol.M(2.0825f));
        int i4 = wtb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(k, i4, rtbVar, mode);
        frameLayout.addView(k, sye.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, sye.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        af0 af0Var3 = new af0(context);
        af0Var3.setRoundRadius(ol.M(30.0f));
        frameLayout4.addView(af0Var3, sye.e(60, 60, ds7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = ol.M(10.0f);
        int i5 = wtb.h5;
        Drawable b03 = wtb.b0(M5, wtb.v0(i5, rtbVar));
        qub M6 = uub.M(i5);
        frameLayout5.setBackground(b03);
        uub.j(frameLayout5, b03, M6, null, rtbVar);
        frameLayout5.setPadding(ol.M(1.33f), ol.M(1.33f), ol.M(1.33f), ol.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = ol.M(10.0f);
        int i6 = wtb.Fi;
        Drawable b04 = wtb.b0(M7, wtb.v0(i6, rtbVar));
        qub M8 = uub.M(i6);
        textView3.setBackground(b04);
        uub.j(textView3, b04, M8, null, rtbVar);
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
        frameLayout5.addView(textView3, sye.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = wtb.G6;
        uub.X(textView4, i7, rtbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(of6.M0(2131752461, null));
        textView4.setTypeface(ol.o());
        j2.addView(textView4, sye.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = ol.M(28.0f);
        int i8 = wtb.a7;
        ShapeDrawable b05 = wtb.b0(M11, wtb.v0(i8, rtbVar));
        qub M12 = uub.M(i8);
        linearLayout2.setBackground(b05);
        uub.j(linearLayout2, b05, M12, null, rtbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        uub.X(textView5, i7, rtbVar);
        textView5.setText(of6.a0(null, null, 2131752460, uh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, sye.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = wtb.r5;
        uub.s(imageView, i9, rtbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, sye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        uub.X(textView6, i7, rtbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        ds7.i(textView6);
        SpannableString spannableString2 = new SpannableString(e5b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new ydc(ol.o()), 0, spannableString2.length(), 33);
        textView6.setText(e5b.b1(false, of6.V(null, null, 2131752470, spannableString2), 0.725f, null));
        TextView m = np8.m(j2, textView6, sye.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        uub.X(m, i7, rtbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        ds7.i(m);
        String r = lhc.r(X1);
        String J0 = cc.J0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = of6.M0(2131752468, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = of6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(sx3.m(ol.T2(of6.a0(null, null, 2131752469, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, sye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    uub.X(textView7, i7, rtbVar);
                    textView7.setTextSize(1, 14.0f);
                    cn9.q(textView7, 17, null, 2131752453);
                    j2.addView(textView7, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = wtb.b0(ol.M(28.0f), wtb.v0(i8, rtbVar));
                    qub M13 = uub.M(i8);
                    linearLayout3.setBackground(b06);
                    uub.j(linearLayout3, b06, M13, null, rtbVar);
                    int M14 = ol.M(28.0f);
                    int v0 = wtb.v0(i8, rtbVar);
                    int v02 = wtb.v0(i8, rtbVar);
                    int i11 = wtb.i6;
                    int v = wtb.v(v02, wtb.v0(i11, rtbVar));
                    eg0 i0 = wtb.i0(M14, M14, M14, M14, v0, v, v);
                    qub M15 = uub.M(i8);
                    qub p = uub.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    uub.j(linearLayout3, i0, M15, p, rtbVar);
                    af0 af0Var4 = new af0(context);
                    af0Var4.setRoundRadius(ol.M(14.0f));
                    linearLayout3.addView(af0Var4, sye.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    uub.X(textView8, i7, rtbVar);
                    linearLayout3.addView(textView8, sye.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    uub.s(imageView2, i9, rtbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, sye.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    af0Var = af0Var4;
                    textView = textView8;
                } else {
                    af0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                a61 a61Var = new a61(rtbVar, context, true);
                a61Var.i(of6.M0(2131752475, null), false, true);
                j2.addView(a61Var, sye.o(-1, 48));
                ma6 ma6Var = new ma6(context, rtbVar);
                ma6Var.setText(ol.O2(of6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
                ma6Var.setGravity(17);
                ma6Var.setTextSize(1, 12.0f);
                uub.X(ma6Var, wtb.B6, rtbVar);
                uub.G(ma6Var, wtb.Xc, rtbVar);
                j2.addView(ma6Var, sye.t(-1, -2, 49, 14, 14, 14, 6));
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
                a61Var.setOnClickListener(new ah1(a61Var, jArr, i, starrefprogram, h, j, z, context, rtbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                nb7 nb7Var = new nb7((Object) jArr, i, (Object) af0Var3, (Object) af0Var, (Object) textView, (byte) 7);
                nb7Var.run();
                if (linearLayout != null) {
                    iu0.g(i).n();
                    iu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ie(i, h, rtbVar, linearLayout4, jArr, nb7Var));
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
            G = of6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(sx3.m(ol.T2(of6.a0(null, null, 2131752469, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, sye.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        a61 a61Var2 = new a61(rtbVar, context, true);
        a61Var2.i(of6.M0(2131752475, null), false, true);
        j2.addView(a61Var2, sye.o(-1, 48));
        ma6 ma6Var2 = new ma6(context, rtbVar);
        ma6Var2.setText(ol.O2(of6.M0(2131752474, null), -1, 0, new yg1(context, (byte) 0), null));
        ma6Var2.setGravity(17);
        ma6Var2.setTextSize(1, 12.0f);
        uub.X(ma6Var2, wtb.B6, rtbVar);
        uub.G(ma6Var2, wtb.Xc, rtbVar);
        j2.addView(ma6Var2, sye.t(-1, -2, 49, 14, 14, 14, 6));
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
        a61Var2.setOnClickListener(new ah1(a61Var2, jArr, i, starrefprogram, h, j, z, context, rtbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        nb7 nb7Var2 = new nb7((Object) jArr, i, (Object) af0Var3, (Object) af0Var, (Object) textView, (byte) 7);
        nb7Var2.run();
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

    public static ky0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, rtb rtbVar) {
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
        ky0 h = cn9.h(1, rtbVar, context, false);
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = wtb.K(ol.M(40.0f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.Fi, rtbVar));
        qub M = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.Fi);
        view.setBackground(K);
        uub.j(view, K, M, null, rtbVar);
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
            int M2 = ol.M(50.0f);
            int i5 = wtb.h5;
            Drawable b0 = wtb.b0(M2, wtb.v0(i5, rtbVar));
            qub M3 = uub.M(i5);
            frameLayout2.setBackground(b0);
            uub.j(frameLayout2, b0, M3, null, rtbVar);
            frameLayout.addView(frameLayout2, sye.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = wtb.b0(ol.M(9.5f), wtb.v0(connectedbotstarref.revoked ? wtb.nk : wtb.lk, rtbVar));
            qub M4 = uub.M(connectedbotstarref.revoked ? wtb.nk : wtb.lk);
            textView.setBackground(b02);
            uub.j(textView, b02, M4, null, rtbVar);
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
            frameLayout2.addView(textView, sye.d(-1, 19.0f, ds7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = wtb.G6;
        uub.X(textView2, i6, rtbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131752449, null));
        textView2.setTypeface(ol.o());
        j2.addView(textView2, sye.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = ol.M(28.0f);
        int i7 = wtb.a7;
        ShapeDrawable b03 = wtb.b0(M6, wtb.v0(i7, rtbVar));
        qub M7 = uub.M(i7);
        linearLayout3.setBackground(b03);
        uub.j(linearLayout3, b03, M7, null, rtbVar);
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(14.0f));
        oc0 oc0Var = new oc0((rtb) null);
        linearLayout3.addView(af0Var, sye.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        uub.X(textView3, i6, rtbVar);
        textView3.setText(uh3.k(i, connectedbotstarref.bot_id));
        oc0Var.q(X1);
        af0Var.g(X1, oc0Var);
        linearLayout3.addView(textView3, sye.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = wtb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i8, rtbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, sye.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, sye.t(-2, 28, 1, 4, 0, 4, 0));
        d5f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        uub.X(textView4, i6, rtbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(ol.T2(of6.M0(2131752451, null)));
            ky0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = cc.J0(i9);
                String r = lhc.r(X1);
                int i10 = connectedbotstarref.duration_months;
                ky0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = of6.M0(2131752468, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = of6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = of6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                cn9.r(null, null, 2131752452, objArr, textView4);
            } else {
                ky0Var = h;
                i2 = i8;
                String J02 = cc.J0(i9);
                String r2 = lhc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = of6.M0(2131752468, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = of6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = of6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                cn9.r(null, null, 2131752450, objArr2, textView4);
            }
        }
        j2.addView(textView4, sye.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            uub.X(textView5, i6, rtbVar);
            textView5.setTextSize(1, 14.0f);
            cn9.q(textView5, 17, null, 2131752453);
            j2.addView(textView5, sye.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = wtb.b0(ol.M(28.0f), wtb.v0(i7, rtbVar));
            qub M8 = uub.M(i7);
            linearLayout4.setBackground(b04);
            uub.j(linearLayout4, b04, M8, null, rtbVar);
            af0 af0Var2 = new af0(context);
            af0Var2.setRoundRadius(ol.M(14.0f));
            oc0 oc0Var2 = new oc0((rtb) null);
            linearLayout4.addView(af0Var2, sye.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            uub.X(textView6, i6, rtbVar);
            if (j >= 0) {
                TLRPC.User X12 = yg7.s1(i).X1(Long.valueOf(j));
                oc0Var2.q(X12);
                af0Var2.g(X12, oc0Var2);
                textView6.setText(lhc.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
                oc0Var2.p(M0);
                af0Var2.g(M0, oc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, sye.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            uub.s(imageView3, i2, rtbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, sye.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, sye.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        uub.X(textView7, i6, rtbVar);
        int M9 = ol.M(8.0f);
        int i12 = i4;
        int v0 = wtb.v0(i12, rtbVar);
        int v02 = wtb.v0(i12, rtbVar);
        int i13 = wtb.i6;
        int v = wtb.v(v02, wtb.v0(i13, rtbVar));
        eg0 i0 = wtb.i0(M9, M9, M9, M9, v0, v, v);
        qub M10 = uub.M(i12);
        qub p = uub.p(i12, i13);
        textView7.setBackground(i0);
        uub.j(textView7, i0, M10, p, rtbVar);
        textView7.setPadding(ol.M(16.0f), ol.M(14.66f), ol.M(16.0f), ol.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        a61 a61Var = new a61(rtbVar, context, true);
        if (connectedbotstarref.revoked) {
            a61Var.i(of6.M0(2131752454, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) of6.M0(2131752459, null));
            a61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(a61Var, sye.o(-1, 48));
        ma6 ma6Var = new ma6(context, rtbVar);
        long j3 = connectedbotstarref.participants;
        ma6Var.setText(j3 <= 0 ? of6.a0(null, null, 2131752457, lhc.r(X1)) : of6.G((int) j3, "ChannelAffiliateProgramLinkOpened", lhc.r(X1)));
        ma6Var.setGravity(17);
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.B6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        j2.addView(ma6Var, sye.t(-1, -2, 49, 14, 12, 14, 2));
        ky0 ky0Var2 = ky0Var;
        ky0Var2.N = j2;
        qd7 qd7Var = new qd7(connectedbotstarref, ky0Var2, rtbVar, X1, (byte) 24);
        byte b = 6;
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new r91(qd7Var, b));
        }
        gh1 gh1Var = new gh1(connectedbotstarref, i, ky0Var2, context, j, rtbVar, qd7Var);
        ky0 ky0Var3 = ky0Var2;
        a61Var.setOnClickListener(gh1Var);
        ky0Var3.setOnDismissListener(new h5(b));
        if (linearLayout2 != null) {
            iu0.g(i).n();
            iu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener gh1Var2 = new gh1(i, ky0Var3, rtbVar, linearLayout5, j, context, connectedbotstarref);
            ky0Var3 = ky0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(gh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new rc1((Object) ky0Var3, (Object) connectedbotstarref2, (byte) 1));
        ky0Var3.I(wtb.h5);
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
    public final void D0(ArrayList arrayList, kfc kfcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) o0(getParentActivity());
        bec becVar = new bec(-2);
        becVar.c = tbVar;
        arrayList.add(becVar);
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, of6.M0(2131752480, null), of6.M0(2131752481, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, of6.M0(2131752478, null), of6.M0(2131752479, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, of6.M0(2131752476, null), of6.M0(2131752477, null)));
        arrayList.add(bec.C(1, null));
        iu0 g = iu0.g(this.currentAccount);
        long j = this.S;
        fu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            cq1.o(2131752448, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = kh1.b;
                bec L = bec.L(kh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(bec.p(29));
                arrayList.add(bec.p(29));
                arrayList.add(bec.p(29));
            }
            arrayList.add(bec.C(2, null));
        }
        gu0 e = iu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = of6.M0(2131752447, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) of6.M0(2131752446, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(of6.M0(2131752444, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(of6.M0(2131752443, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(of6.M0(2131752445, null).concat("v"));
                }
                int i4 = mh1.b;
                bec L2 = bec.L(mh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = kh1.b;
                    bec L3 = bec.L(kh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(bec.p(29));
                    arrayList.add(bec.p(29));
                    arrayList.add(bec.p(29));
                }
                arrayList.add(bec.C(3, null));
            }
            mo2 mo2Var = new mo2(R.drawable.arrow_more, 0);
            mo2Var.f = true;
            mo2Var.I = 0.6f;
            mo2Var.J = 0.6f;
            spannableString.setSpan(mo2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ih1(this, i3, iu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = mh1.b;
            bec L22 = bec.L(mh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            arrayList.add(bec.C(3, null));
        }
        arrayList.add(bec.k(this.V));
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
            yg7.s1(i).i4(connectedstarrefbots.users, false);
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
            ds7.f(i).k(ds7.N3, Long.valueOf(d.b));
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
        editconnectedstarrefbot.peer = yg7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new xl(this, pdVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = of6.M0(2131748750, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(of6.a0(null, null, 2131748749, lhc.r(user)));
        alertDialog$Builder.j(of6.M0(2131748748, null), new f11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                by5 K = by5.K(this, view);
                K.l(R.drawable.msg_bot, of6.M0(2131746422, null), new x31(this, X1, (byte) 20), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, of6.M0(2131752885, null), new x31(this, connectedbotstarref, (byte) 21), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, of6.M0(2131751719, null), new rv0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new qd7(this, context, X1, connectedbotstarref, (byte) 23), of6.M0(2131748748, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = ol.M(238.0f);
        byte b = 4;
        h82 h82Var = new h82(context, b);
        this.V = h82Var;
        uub.h(wtb.i5, null, h82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        zv4 zv4Var = new zv4(context, 1, 3);
        this.U = zv4Var;
        zv4Var.setImportantForAccessibility(4);
        pv4 pv4Var = this.U.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, sye.d(ds7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(of6.M0(2131752439, null), ol.T2(of6.M0(2131752440, null)), this.T, null);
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = ds7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == ds7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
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

    @Override // v45
    public final rc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // v45
    public final w0b m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.N3);
        ds7.f(this.currentAccount).b(this, ds7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.N3);
        ds7.f(this.currentAccount).n(this, ds7.M3);
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zv4 zv4Var = this.U;
        if (zv4Var != null) {
            zv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // v45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        zv4 zv4Var = this.U;
        if (zv4Var != null) {
            zv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
