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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lj1 extends bd5 implements a38 {
    public final long V;
    public FrameLayout W;
    public k25 X;
    public ga2 Y;
    public zb Z;

    public lj1(long j) {
        this.V = j;
        this.Q = true;
        this.P = an.M(60.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0569  */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v36 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void R0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, krd krdVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        vg0 vg0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final d01 h = de9.h(1, krdVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, tzg.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var2 = new vg0(context);
        vg0Var2.setRoundRadius(an.M(30.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.q(b2);
        vg0Var2.g(b2, je0Var);
        m6h.a(vg0Var2);
        frameLayout2.addView(vg0Var2, tzg.e(60, 60, e38.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = an.M(10.0f);
            int i2 = ord.b5;
            ShapeDrawable Z = ord.Z(M, ord.u0(i2, krdVar));
            msd M2 = qsd.M(i2);
            frameLayout3.setBackground(Z);
            qsd.j(frameLayout3, Z, M2, null, krdVar);
            frameLayout3.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = an.M(10.0f);
            int i3 = ord.dk;
            ShapeDrawable Z2 = ord.Z(M3, ord.u0(i3, krdVar));
            msd M4 = qsd.M(i3);
            textView2.setBackground(Z2);
            qsd.j(textView2, Z2, M4, null, krdVar);
            textView2.setTypeface(an.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) wib.Q0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(wib.c1(sb.toString(), 0.75f, new hr2[1]));
            frameLayout3.addView(textView2, tzg.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = kl4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-an.M(2.0825f));
        int i4 = ord.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(l, i4, krdVar, mode);
        frameLayout.addView(l, tzg.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, tzg.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        vg0 vg0Var3 = new vg0(context);
        vg0Var3.setRoundRadius(an.M(30.0f));
        frameLayout4.addView(vg0Var3, tzg.e(60, 60, e38.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = an.M(10.0f);
        int i5 = ord.b5;
        Drawable Z3 = ord.Z(M5, ord.u0(i5, krdVar));
        msd M6 = qsd.M(i5);
        frameLayout5.setBackground(Z3);
        qsd.j(frameLayout5, Z3, M6, null, krdVar);
        frameLayout5.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = an.M(10.0f);
        int i6 = ord.xi;
        Drawable Z4 = ord.Z(M7, ord.u0(i6, krdVar));
        msd M8 = qsd.M(i6);
        textView3.setBackground(Z4);
        qsd.j(textView3, Z4, M8, null, krdVar);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(starrefprogram.commission_permille)));
        hr2 hr2Var = new hr2(R.drawable.msg_link_1, 0);
        hr2Var.L = 0.65f;
        hr2Var.M = 0.65f;
        hr2Var.K = 0.7f;
        float M9 = an.M(-2.0f);
        float M10 = an.M(0.0f);
        hr2Var.r = M9;
        hr2Var.s = M10;
        spannableString.setSpan(hr2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, tzg.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, tzg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = ord.A6;
        qsd.X(textView4, i7, krdVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(qo6.M0(2131752431, null));
        textView4.setTypeface(an.o());
        j2.addView(textView4, tzg.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = an.M(28.0f);
        int i8 = ord.U6;
        ShapeDrawable Z5 = ord.Z(M11, ord.u0(i8, krdVar));
        msd M12 = qsd.M(i8);
        linearLayout2.setBackground(Z5);
        qsd.j(linearLayout2, Z5, M12, null, krdVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        qsd.X(textView5, i7, krdVar);
        textView5.setText(qo6.a0(null, null, 2131752430, dm3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, tzg.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = ord.l5;
        qsd.s(imageView, i9, krdVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, tzg.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, tzg.t(-2, 28, 1, 4, 0, 4, 0));
        m6h.a(linearLayout2);
        TextView textView6 = new TextView(context);
        qsd.X(textView6, i7, krdVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        e38.i(textView6);
        SpannableString spannableString2 = new SpannableString(wib.Q0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new ice(an.o()), 0, spannableString2.length(), 33);
        textView6.setText(wib.j1(false, qo6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = de9.l(j2, textView6, tzg.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        qsd.X(l2, i7, krdVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        e38.i(l2);
        String r = zfe.r(b2);
        String R0 = fc.R0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = qo6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = qo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(p24.m(an.X2(qo6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, tzg.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    qsd.X(textView7, i7, krdVar);
                    textView7.setTextSize(1, 14.0f);
                    de9.p(textView7, 17, null, 2131752423);
                    j2.addView(textView7, tzg.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = ord.Z(an.M(28.0f), ord.u0(i8, krdVar));
                    msd M13 = qsd.M(i8);
                    linearLayout3.setBackground(Z6);
                    qsd.j(linearLayout3, Z6, M13, null, krdVar);
                    int M14 = an.M(28.0f);
                    int u0 = ord.u0(i8, krdVar);
                    int u02 = ord.u0(i8, krdVar);
                    int i11 = ord.c6;
                    int s = ord.s(u02, ord.u0(i11, krdVar));
                    e4a h0 = ord.h0(M14, M14, M14, M14, u0, s, s);
                    msd M15 = qsd.M(i8);
                    msd p = qsd.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    qsd.j(linearLayout3, h0, M15, p, krdVar);
                    vg0 vg0Var4 = new vg0(context);
                    vg0Var4.setRoundRadius(an.M(14.0f));
                    linearLayout3.addView(vg0Var4, tzg.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    qsd.X(textView8, i7, krdVar);
                    linearLayout3.addView(textView8, tzg.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    qsd.s(imageView2, i9, krdVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, tzg.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, tzg.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    vg0Var = vg0Var4;
                    textView = textView8;
                } else {
                    vg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                z71 z71Var = new z71(krdVar, context, true);
                z71Var.i(qo6.M0(2131752445, null), false, true);
                j2.addView(z71Var, tzg.o(-1, 48));
                pj6 pj6Var = new pj6(context, krdVar);
                pj6Var.setText(an.S2(qo6.M0(2131752444, null), -1, 0, new cj1(context, (byte) 0), null));
                pj6Var.setGravity(17);
                pj6Var.setTextSize(1, 12.0f);
                qsd.X(pj6Var, ord.v6, krdVar);
                qsd.G(pj6Var, ord.Rc, krdVar);
                j2.addView(pj6Var, tzg.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 1;
                vg0Var2.setOnClickListener(new View.OnClickListener() { // from class: vi1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        d01 d01Var = h;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    d01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T.presentFragment(new gj1(bundle, d01Var));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    d01Var.dismiss();
                                    T2.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                        }
                    }
                });
                z71Var.setOnClickListener(new dj1(z71Var, jArr, i, starrefprogram, h, j, z, context, krdVar, b2));
                h.setOnDismissListener(new h5((byte) 6));
                tk7 tk7Var = new tk7((Object) jArr, i, (Object) vg0Var3, (Object) vg0Var, (Object) textView, (byte) 7);
                tk7Var.run();
                if (linearLayout != null) {
                    bw0.g(i).n();
                    bw0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new wf(i, h, krdVar, linearLayout4, jArr, tk7Var));
                }
                final byte b3 = 0;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: vi1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        d01 d01Var = h;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    d01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T.presentFragment(new gj1(bundle, d01Var));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    d01Var.dismiss();
                                    T2.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.G(i5);
                h.show();
            }
            G = qo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(p24.m(an.X2(qo6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, tzg.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        z71 z71Var2 = new z71(krdVar, context, true);
        z71Var2.i(qo6.M0(2131752445, null), false, true);
        j2.addView(z71Var2, tzg.o(-1, 48));
        pj6 pj6Var2 = new pj6(context, krdVar);
        pj6Var2.setText(an.S2(qo6.M0(2131752444, null), -1, 0, new cj1(context, (byte) 0), null));
        pj6Var2.setGravity(17);
        pj6Var2.setTextSize(1, 12.0f);
        qsd.X(pj6Var2, ord.v6, krdVar);
        qsd.G(pj6Var2, ord.Rc, krdVar);
        j2.addView(pj6Var2, tzg.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b4 = 1;
        vg0Var2.setOnClickListener(new View.OnClickListener() { // from class: vi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                d01 d01Var = h;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            d01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T.presentFragment(new gj1(bundle, d01Var));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            d01Var.dismiss();
                            T2.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                }
            }
        });
        z71Var2.setOnClickListener(new dj1(z71Var2, jArr, i, starrefprogram, h, j, z, context, krdVar, b2));
        h.setOnDismissListener(new h5((byte) 6));
        tk7 tk7Var2 = new tk7((Object) jArr, i, (Object) vg0Var3, (Object) vg0Var, (Object) textView, (byte) 7);
        tk7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 0;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: vi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                d01 d01Var = h;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            d01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T.presentFragment(new gj1(bundle, d01Var));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            d01Var.dismiss();
                            T2.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                }
            }
        });
        h.G(i5);
        h.show();
    }

    public static d01 S0(Context context, int i, j2c j2cVar, long j, krd krdVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        d01 d01Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        j2c j2cVar2;
        if (j2cVar == null || context == null) {
            return null;
        }
        d01 h = de9.h(1, krdVar, context, false);
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j2cVar.bot_id));
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = ord.I(an.M(40.0f), ord.u0(j2cVar.revoked ? ord.fk : ord.xi, krdVar));
        msd M = qsd.M(j2cVar.revoked ? ord.fk : ord.xi);
        view.setBackground(I);
        qsd.j(view, I, M, null, krdVar);
        frameLayout.addView(view, tzg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(j2cVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(j2cVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(j2cVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, tzg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (j2cVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = an.M(50.0f);
            int i5 = ord.b5;
            Drawable Z = ord.Z(M2, ord.u0(i5, krdVar));
            msd M3 = qsd.M(i5);
            frameLayout2.setBackground(Z);
            qsd.j(frameLayout2, Z, M3, null, krdVar);
            frameLayout.addView(frameLayout2, tzg.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = ord.Z(an.M(9.5f), ord.u0(j2cVar.revoked ? ord.fk : ord.dk, krdVar));
            msd M4 = qsd.M(j2cVar.revoked ? ord.fk : ord.dk);
            textView.setBackground(Z2);
            qsd.j(textView, Z2, M4, null, krdVar);
            textView.setTextColor(-1);
            textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            hr2 hr2Var = new hr2(R.drawable.mini_reply_user, 0);
            hr2Var.L = 0.937f;
            hr2Var.M = 0.937f;
            float f = -an.M(1.33f);
            float M5 = an.M(1.0f);
            hr2Var.r = f;
            hr2Var.s = M5;
            hr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(j2cVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, tzg.d(-1, 19.0f, e38.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, tzg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = ord.A6;
        qsd.X(textView2, i6, krdVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(qo6.M0(2131752419, null));
        textView2.setTypeface(an.o());
        j2.addView(textView2, tzg.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = an.M(28.0f);
        int i7 = ord.U6;
        ShapeDrawable Z3 = ord.Z(M6, ord.u0(i7, krdVar));
        msd M7 = qsd.M(i7);
        linearLayout3.setBackground(Z3);
        qsd.j(linearLayout3, Z3, M7, null, krdVar);
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(14.0f));
        je0 je0Var = new je0((krd) null);
        linearLayout3.addView(vg0Var, tzg.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        qsd.X(textView3, i6, krdVar);
        textView3.setText(dm3.k(i, j2cVar.bot_id));
        je0Var.q(b2);
        vg0Var.g(b2, je0Var);
        linearLayout3.addView(textView3, tzg.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = ord.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView2, i8, krdVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, tzg.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, tzg.t(-2, 28, 1, 4, 0, 4, 0));
        m6h.a(linearLayout3);
        TextView textView4 = new TextView(context);
        qsd.X(textView4, i6, krdVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (j2cVar.revoked) {
            textView4.setText(an.X2(qo6.M0(2131752421, null)));
            d01Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = j2cVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = zfe.r(b2);
                int i10 = j2cVar.duration_months;
                d01Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = qo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = qo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = qo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                de9.q(null, null, 2131752422, objArr, textView4);
            } else {
                d01Var = h;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = zfe.r(b2);
                int i11 = j2cVar.duration_months;
                if (i11 <= 0) {
                    G = qo6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = qo6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = qo6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                de9.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, tzg.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (j2cVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            qsd.X(textView5, i6, krdVar);
            textView5.setTextSize(1, 14.0f);
            de9.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, tzg.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = ord.Z(an.M(28.0f), ord.u0(i7, krdVar));
            msd M8 = qsd.M(i7);
            linearLayout4.setBackground(Z4);
            qsd.j(linearLayout4, Z4, M8, null, krdVar);
            vg0 vg0Var2 = new vg0(context);
            vg0Var2.setRoundRadius(an.M(14.0f));
            je0 je0Var2 = new je0((krd) null);
            linearLayout4.addView(vg0Var2, tzg.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            qsd.X(textView6, i6, krdVar);
            if (j >= 0) {
                TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(j));
                je0Var2.q(b22);
                vg0Var2.g(b22, je0Var2);
                textView6.setText(zfe.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                je0Var2.p(O0);
                vg0Var2.g(O0, je0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, tzg.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            qsd.s(imageView3, i2, krdVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, tzg.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, tzg.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        qsd.X(textView7, i6, krdVar);
        int M9 = an.M(8.0f);
        int i12 = i4;
        int u0 = ord.u0(i12, krdVar);
        int u02 = ord.u0(i12, krdVar);
        int i13 = ord.c6;
        int s = ord.s(u02, ord.u0(i13, krdVar));
        e4a h0 = ord.h0(M9, M9, M9, M9, u0, s, s);
        msd M10 = qsd.M(i12);
        msd p = qsd.p(i12, i13);
        textView7.setBackground(h0);
        qsd.j(textView7, h0, M10, p, krdVar);
        textView7.setPadding(an.M(16.0f), an.M(14.66f), an.M(16.0f), an.M(14.66f));
        String str = j2cVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? j2cVar.url : j2cVar.url.substring(8));
        j2.addView(textView7, tzg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        z71 z71Var = new z71(krdVar, context, true);
        if (j2cVar.revoked) {
            z71Var.i(qo6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new hr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qo6.M0(2131752429, null));
            z71Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(z71Var, tzg.o(-1, 48));
        pj6 pj6Var = new pj6(context, krdVar);
        long j3 = j2cVar.participants;
        pj6Var.setText(j3 <= 0 ? qo6.a0(null, null, 2131752427, zfe.r(b2)) : qo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", zfe.r(b2)));
        pj6Var.setGravity(17);
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.v6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        j2.addView(pj6Var, tzg.t(-1, -2, 49, 14, 12, 14, 2));
        d01 d01Var2 = d01Var;
        d01Var2.Q = j2;
        dm7 dm7Var = new dm7(j2cVar, d01Var2, krdVar, b2, (byte) 23);
        if (!j2cVar.revoked) {
            textView7.setOnClickListener(new t91(dm7Var, b));
        }
        wi1 wi1Var = new wi1(j2cVar, i, d01Var2, context, j, krdVar, dm7Var);
        d01 d01Var3 = d01Var2;
        z71Var.setOnClickListener(wi1Var);
        d01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bw0.g(i).n();
            bw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener wi1Var2 = new wi1(i, d01Var3, krdVar, linearLayout5, j, context, j2cVar);
            d01Var3 = d01Var3;
            j2cVar2 = j2cVar;
            linearLayout5.setOnClickListener(wi1Var2);
        } else {
            j2cVar2 = j2cVar;
        }
        linearLayout.setOnClickListener(new pe1((Object) d01Var3, (Object) j2cVar2, (byte) 1));
        d01Var3.G(ord.b5);
        e T = LaunchActivity.T();
        if (!an.S1() && T != null && !an.w1(T)) {
            d01Var3.U(T);
        }
        d01Var3.show();
        return d01Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, wde wdeVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) w0(getParentActivity());
        lce lceVar = new lce(-2);
        lceVar.c = wbVar;
        arrayList.add(lceVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, qo6.M0(2131752450, null), qo6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, qo6.M0(2131752448, null), qo6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, qo6.M0(2131752446, null), qo6.M0(2131752447, null)));
        arrayList.add(lce.D(1, null));
        bw0 g = bw0.g(this.currentAccount);
        long j = this.V;
        yv0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(lce.v(qo6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                j2c j2cVar = (j2c) arrayList2.get(i);
                int i2 = hj1.b;
                lce M = lce.M(hj1.class);
                M.H = j2cVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(lce.p(29));
                arrayList.add(lce.p(29));
                arrayList.add(lce.p(29));
            }
            arrayList.add(lce.D(2, null));
        }
        zv0 e = bw0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = qo6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(qo6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(qo6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(qo6.M0(2131752415, null).concat("v"));
                }
                int i4 = jj1.b;
                lce M2 = lce.M(jj1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = hj1.b;
                    lce M3 = lce.M(hj1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(lce.p(29));
                    arrayList.add(lce.p(29));
                    arrayList.add(lce.p(29));
                }
                arrayList.add(lce.D(3, null));
            }
            hr2 hr2Var = new hr2(R.drawable.arrow_more, 0);
            hr2Var.f = true;
            hr2Var.L = 0.6f;
            hr2Var.M = 0.6f;
            spannableString.setSpan(hr2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new fj1(this, i3, bw0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = jj1.b;
            lce M22 = lce.M(jj1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            arrayList.add(lce.D(3, null));
        }
        arrayList.add(lce.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                R0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof j2c) {
                S0(context, this.currentAccount, (j2c) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, df dfVar) {
        if (tLObject instanceof boc) {
            boc bocVar = (boc) tLObject;
            bw0 g = bw0.g(this.currentAccount);
            long j = this.V;
            yv0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            kq7.w1(i).q4(bocVar.users, false);
            for (int i2 = 0; i2 < bocVar.connected_bots.size(); i2++) {
                j2c j2cVar = bocVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((j2c) arrayList.get(i3)).bot_id != j2cVar.bot_id) {
                        i3++;
                    } else if (j2cVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, j2cVar);
                    }
                }
            }
            e38.f(i).k(e38.S3, Long.valueOf(d.b));
            d.a();
            zv0 e = bw0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        dfVar.dismiss();
    }

    public final void O0(j2c j2cVar) {
        df dfVar = new df(3, null, getParentActivity());
        dfVar.r(200L);
        kdd kddVar = new kdd();
        kddVar.link = j2cVar.url;
        kddVar.peer = kq7.w1(this.currentAccount).n1(this.V);
        kddVar.revoked = true;
        getConnectionsManager().sendRequest(kddVar, new jn(this, dfVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, j2c j2cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = qo6.M0(2131748646, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0(null, null, 2131748645, zfe.r(user)));
        alertDialog$Builder.j(qo6.M0(2131748644, null), new a31((Object) this, (Object) j2cVar, (byte) 9));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof j2c) {
                j2c j2cVar = (j2c) obj;
                TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(j2cVar.bot_id));
                y66 K = y66.K(this, view);
                K.l(R.drawable.msg_bot, qo6.M0(2131746272, null), new b31(this, b2, (byte) 23), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, qo6.M0(2131752855, null), new b31(this, j2cVar, (byte) 24), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, qo6.M0(2131751685, null), new fy0(this, j2cVar, b2, (byte) 17), false);
                K.m(R.drawable.msg_leave, new dm7(this, context, b2, j2cVar, (byte) 24), qo6.M0(2131748644, null), !j2cVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = an.M(238.0f);
        byte b = 4;
        ga2 ga2Var = new ga2(context, b);
        this.Y = ga2Var;
        qsd.h(ord.c5, null, ga2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        k25 k25Var = new k25(context, 1, 3);
        this.X = k25Var;
        k25Var.setImportantForAccessibility(4);
        a25 a25Var = this.X.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, tzg.d(e38.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(qo6.M0(2131752409, null), an.X2(qo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new a31((Object) this, (Object) context, (byte) 8));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = e38.S3;
        long j = this.V;
        if (i != i3) {
            if (i == e38.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
                zbVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            zb zbVar2 = this.Z;
            if (zbVar2 != null) {
                zbVar2.O(true);
            }
            bw0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.S3);
        e38.f(this.currentAccount).b(this, e38.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.S3);
        e38.f(this.currentAccount).n(this, e38.R3);
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // bd5
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // bd5
    public final neb u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
