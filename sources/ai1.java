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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ai1 extends y85 implements uv7 {
    public final long V;
    public FrameLayout W;
    public ky4 X;
    public g82 Y;
    public xb Z;

    public ai1(long j) {
        this.V = j;
        this.Q = true;
        this.P = nm.M(60.0f);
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
    public static void R0(Context context, int i, final kqc kqcVar, long j, wie wieVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        cg0 cg0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (kqcVar == null || context == null) {
            return;
        }
        final dz0 h = g59.h(1, wieVar, context, false);
        long[] jArr2 = {j};
        qzc b2 = gj7.w1(i).b2(Long.valueOf(kqcVar.bot_id));
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, nqh.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var2 = new cg0(context);
        cg0Var2.setRoundRadius(nm.M(30.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(b2);
        cg0Var2.g(b2, sd0Var);
        cxh.a(cg0Var2);
        frameLayout2.addView(cg0Var2, nqh.e(60, 60, yv7.D1));
        if (kqcVar.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = nm.M(10.0f);
            int i2 = aje.b5;
            ShapeDrawable Z = aje.Z(M, aje.u0(i2, wieVar));
            yje M2 = cke.M(i2);
            frameLayout3.setBackground(Z);
            cke.j(frameLayout3, Z, M2, null, wieVar);
            frameLayout3.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = nm.M(10.0f);
            int i3 = aje.dk;
            ShapeDrawable Z2 = aje.Z(M3, aje.u0(i3, wieVar));
            yje M4 = cke.M(i3);
            textView2.setBackground(Z2);
            cke.j(textView2, Z2, M4, null, wieVar);
            textView2.setTypeface(nm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) s7b.Q0(kqcVar.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(s7b.c1(sb.toString(), 0.75f, new so2[1]));
            frameLayout3.addView(textView2, nqh.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = rh4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-nm.M(2.0825f));
        int i4 = aje.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(l, i4, wieVar, mode);
        frameLayout.addView(l, nqh.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, nqh.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        cg0 cg0Var3 = new cg0(context);
        cg0Var3.setRoundRadius(nm.M(30.0f));
        frameLayout4.addView(cg0Var3, nqh.e(60, 60, yv7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = nm.M(10.0f);
        int i5 = aje.b5;
        Drawable Z3 = aje.Z(M5, aje.u0(i5, wieVar));
        yje M6 = cke.M(i5);
        frameLayout5.setBackground(Z3);
        cke.j(frameLayout5, Z3, M6, null, wieVar);
        frameLayout5.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = nm.M(10.0f);
        int i6 = aje.xi;
        Drawable Z4 = aje.Z(M7, aje.u0(i6, wieVar));
        yje M8 = cke.M(i6);
        textView3.setBackground(Z4);
        cke.j(textView3, Z4, M8, null, wieVar);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) dc.R0(kqcVar.commission_permille)));
        so2 so2Var = new so2(R.drawable.msg_link_1, 0);
        so2Var.L = 0.65f;
        so2Var.M = 0.65f;
        so2Var.K = 0.7f;
        float M9 = nm.M(-2.0f);
        float M10 = nm.M(0.0f);
        so2Var.r = M9;
        so2Var.s = M10;
        spannableString.setSpan(so2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, nqh.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = aje.A6;
        cke.X(textView4, i7, wieVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(ki6.M0(2131752431, null));
        textView4.setTypeface(nm.o());
        j2.addView(textView4, nqh.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = nm.M(28.0f);
        int i8 = aje.U6;
        ShapeDrawable Z5 = aje.Z(M11, aje.u0(i8, wieVar));
        yje M12 = cke.M(i8);
        linearLayout2.setBackground(Z5);
        cke.j(linearLayout2, Z5, M12, null, wieVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        cke.X(textView5, i7, wieVar);
        textView5.setText(ki6.a0(null, null, 2131752430, fj3.k(i, kqcVar.bot_id)));
        linearLayout2.addView(textView5, nqh.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = aje.l5;
        cke.s(imageView, i9, wieVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, nqh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, nqh.t(-2, 28, 1, 4, 0, 4, 0));
        cxh.a(linearLayout2);
        TextView textView6 = new TextView(context);
        cke.X(textView6, i7, wieVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        yv7.i(textView6);
        SpannableString spannableString2 = new SpannableString(s7b.Q0(kqcVar.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new a3f(nm.o()), 0, spannableString2.length(), 33);
        textView6.setText(s7b.j1(false, ki6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = g59.l(j2, textView6, nqh.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        cke.X(l2, i7, wieVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        yv7.i(l2);
        String r = n6f.r(b2);
        String R0 = dc.R0(kqcVar.commission_permille);
        int i10 = kqcVar.duration_months;
        if (i10 <= 0) {
            G = ki6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = ki6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, nqh.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    cke.X(textView7, i7, wieVar);
                    textView7.setTextSize(1, 14.0f);
                    g59.p(textView7, 17, null, 2131752423);
                    j2.addView(textView7, nqh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = aje.Z(nm.M(28.0f), aje.u0(i8, wieVar));
                    yje M13 = cke.M(i8);
                    linearLayout3.setBackground(Z6);
                    cke.j(linearLayout3, Z6, M13, null, wieVar);
                    int M14 = nm.M(28.0f);
                    int u0 = aje.u0(i8, wieVar);
                    int u02 = aje.u0(i8, wieVar);
                    int i11 = aje.c6;
                    int s = aje.s(u02, aje.u0(i11, wieVar));
                    wu9 h0 = aje.h0(M14, M14, M14, M14, u0, s, s);
                    yje M15 = cke.M(i8);
                    yje p = cke.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    cke.j(linearLayout3, h0, M15, p, wieVar);
                    cg0 cg0Var4 = new cg0(context);
                    cg0Var4.setRoundRadius(nm.M(14.0f));
                    linearLayout3.addView(cg0Var4, nqh.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    cke.X(textView8, i7, wieVar);
                    linearLayout3.addView(textView8, nqh.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    cke.s(imageView2, i9, wieVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, nqh.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, nqh.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    cg0Var = cg0Var4;
                    textView = textView8;
                } else {
                    cg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                v61 v61Var = new v61(wieVar, context, true);
                v61Var.i(ki6.M0(2131752445, null), false, true);
                j2.addView(v61Var, nqh.o(-1, 48));
                kd6 kd6Var = new kd6(context, wieVar);
                kd6Var.setText(nm.S2(ki6.M0(2131752444, null), -1, 0, new qh1(context, (byte) 0), null));
                kd6Var.setGravity(17);
                kd6Var.setTextSize(1, 12.0f);
                cke.X(kd6Var, aje.v6, wieVar);
                cke.G(kd6Var, aje.Rc, wieVar);
                j2.addView(kd6Var, nqh.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 0;
                cg0Var2.setOnClickListener(new View.OnClickListener() { // from class: rh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        kqc kqcVar2 = kqcVar;
                        dz0 dz0Var = h;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    dz0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(kqcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    dz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", kqcVar2.bot_id);
                                    T2.presentFragment(new vh1(bundle, dz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                v61Var.setOnClickListener(new sh1(v61Var, jArr, i, kqcVar, h, j, z, context, wieVar, b2));
                h.setOnDismissListener(new h5((byte) 6));
                qd7 qd7Var = new qd7((Object) jArr, i, (Object) cg0Var3, (Object) cg0Var, (Object) textView, (byte) 7);
                qd7Var.run();
                if (linearLayout != null) {
                    bv0.g(i).n();
                    bv0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new zf(i, h, wieVar, linearLayout4, jArr, qd7Var));
                }
                final byte b3 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: rh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        kqc kqcVar2 = kqcVar;
                        dz0 dz0Var = h;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    dz0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(kqcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    dz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", kqcVar2.bot_id);
                                    T2.presentFragment(new vh1(bundle, dz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.F(i5);
                h.show();
            }
            G = ki6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, nqh.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        v61 v61Var2 = new v61(wieVar, context, true);
        v61Var2.i(ki6.M0(2131752445, null), false, true);
        j2.addView(v61Var2, nqh.o(-1, 48));
        kd6 kd6Var2 = new kd6(context, wieVar);
        kd6Var2.setText(nm.S2(ki6.M0(2131752444, null), -1, 0, new qh1(context, (byte) 0), null));
        kd6Var2.setGravity(17);
        kd6Var2.setTextSize(1, 12.0f);
        cke.X(kd6Var2, aje.v6, wieVar);
        cke.G(kd6Var2, aje.Rc, wieVar);
        j2.addView(kd6Var2, nqh.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b4 = 0;
        cg0Var2.setOnClickListener(new View.OnClickListener() { // from class: rh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                kqc kqcVar2 = kqcVar;
                dz0 dz0Var = h;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            dz0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(kqcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            dz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", kqcVar2.bot_id);
                            T2.presentFragment(new vh1(bundle, dz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        v61Var2.setOnClickListener(new sh1(v61Var2, jArr, i, kqcVar, h, j, z, context, wieVar, b2));
        h.setOnDismissListener(new h5((byte) 6));
        qd7 qd7Var2 = new qd7((Object) jArr, i, (Object) cg0Var3, (Object) cg0Var, (Object) textView, (byte) 7);
        qd7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: rh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                kqc kqcVar2 = kqcVar;
                dz0 dz0Var = h;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            dz0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(kqcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            dz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", kqcVar2.bot_id);
                            T2.presentFragment(new vh1(bundle, dz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.F(i5);
        h.show();
    }

    public static dz0 S0(Context context, int i, qxb qxbVar, long j, wie wieVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        dz0 dz0Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        qxb qxbVar2;
        if (qxbVar == null || context == null) {
            return null;
        }
        dz0 h = g59.h(1, wieVar, context, false);
        qzc b2 = gj7.w1(i).b2(Long.valueOf(qxbVar.bot_id));
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = aje.I(nm.M(40.0f), aje.u0(qxbVar.revoked ? aje.fk : aje.xi, wieVar));
        yje M = cke.M(qxbVar.revoked ? aje.fk : aje.xi);
        view.setBackground(I);
        cke.j(view, I, M, null, wieVar);
        frameLayout.addView(view, nqh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(qxbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(qxbVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(qxbVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, nqh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (qxbVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = nm.M(50.0f);
            int i5 = aje.b5;
            Drawable Z = aje.Z(M2, aje.u0(i5, wieVar));
            yje M3 = cke.M(i5);
            frameLayout2.setBackground(Z);
            cke.j(frameLayout2, Z, M3, null, wieVar);
            frameLayout.addView(frameLayout2, nqh.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = aje.Z(nm.M(9.5f), aje.u0(qxbVar.revoked ? aje.fk : aje.dk, wieVar));
            yje M4 = cke.M(qxbVar.revoked ? aje.fk : aje.dk);
            textView.setBackground(Z2);
            cke.j(textView, Z2, M4, null, wieVar);
            textView.setTextColor(-1);
            textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            so2 so2Var = new so2(R.drawable.mini_reply_user, 0);
            so2Var.L = 0.937f;
            so2Var.M = 0.937f;
            float f = -nm.M(1.33f);
            float M5 = nm.M(1.0f);
            so2Var.r = f;
            so2Var.s = M5;
            so2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(qxbVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, nqh.d(-1, 19.0f, yv7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = aje.A6;
        cke.X(textView2, i6, wieVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131752419, null));
        textView2.setTypeface(nm.o());
        j2.addView(textView2, nqh.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = nm.M(28.0f);
        int i7 = aje.U6;
        ShapeDrawable Z3 = aje.Z(M6, aje.u0(i7, wieVar));
        yje M7 = cke.M(i7);
        linearLayout3.setBackground(Z3);
        cke.j(linearLayout3, Z3, M7, null, wieVar);
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(14.0f));
        sd0 sd0Var = new sd0((wie) null);
        linearLayout3.addView(cg0Var, nqh.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        cke.X(textView3, i6, wieVar);
        textView3.setText(fj3.k(i, qxbVar.bot_id));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout3.addView(textView3, nqh.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = aje.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView2, i8, wieVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, nqh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, nqh.t(-2, 28, 1, 4, 0, 4, 0));
        cxh.a(linearLayout3);
        TextView textView4 = new TextView(context);
        cke.X(textView4, i6, wieVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (qxbVar.revoked) {
            textView4.setText(nm.X2(ki6.M0(2131752421, null)));
            dz0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = qxbVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = dc.R0(i9);
                String r = n6f.r(b2);
                int i10 = qxbVar.duration_months;
                dz0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = ki6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = ki6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = ki6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                g59.q(null, null, 2131752422, objArr, textView4);
            } else {
                dz0Var = h;
                i2 = i8;
                String R02 = dc.R0(i9);
                String r2 = n6f.r(b2);
                int i11 = qxbVar.duration_months;
                if (i11 <= 0) {
                    G = ki6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = ki6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = ki6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                g59.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, nqh.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (qxbVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            cke.X(textView5, i6, wieVar);
            textView5.setTextSize(1, 14.0f);
            g59.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, nqh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = aje.Z(nm.M(28.0f), aje.u0(i7, wieVar));
            yje M8 = cke.M(i7);
            linearLayout4.setBackground(Z4);
            cke.j(linearLayout4, Z4, M8, null, wieVar);
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(14.0f));
            sd0 sd0Var2 = new sd0((wie) null);
            linearLayout4.addView(cg0Var2, nqh.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            cke.X(textView6, i6, wieVar);
            if (j >= 0) {
                qzc b22 = gj7.w1(i).b2(Long.valueOf(j));
                sd0Var2.p(b22);
                cg0Var2.g(b22, sd0Var2);
                textView6.setText(n6f.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                sd0Var2.o(O0);
                cg0Var2.g(O0, sd0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, nqh.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            cke.s(imageView3, i2, wieVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, nqh.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, nqh.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        cke.X(textView7, i6, wieVar);
        int M9 = nm.M(8.0f);
        int i12 = i4;
        int u0 = aje.u0(i12, wieVar);
        int u02 = aje.u0(i12, wieVar);
        int i13 = aje.c6;
        int s = aje.s(u02, aje.u0(i13, wieVar));
        wu9 h0 = aje.h0(M9, M9, M9, M9, u0, s, s);
        yje M10 = cke.M(i12);
        yje p = cke.p(i12, i13);
        textView7.setBackground(h0);
        cke.j(textView7, h0, M10, p, wieVar);
        textView7.setPadding(nm.M(16.0f), nm.M(14.66f), nm.M(16.0f), nm.M(14.66f));
        String str = qxbVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? qxbVar.url : qxbVar.url.substring(8));
        j2.addView(textView7, nqh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        v61 v61Var = new v61(wieVar, context, true);
        if (qxbVar.revoked) {
            v61Var.i(ki6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new so2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131752429, null));
            v61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(v61Var, nqh.o(-1, 48));
        kd6 kd6Var = new kd6(context, wieVar);
        long j3 = qxbVar.participants;
        kd6Var.setText(j3 <= 0 ? ki6.a0(null, null, 2131752427, n6f.r(b2)) : ki6.G((int) j3, "ChannelAffiliateProgramLinkOpened", n6f.r(b2)));
        kd6Var.setGravity(17);
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.v6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        j2.addView(kd6Var, nqh.t(-1, -2, 49, 14, 12, 14, 2));
        dz0 dz0Var2 = dz0Var;
        dz0Var2.Q = j2;
        cf7 cf7Var = new cf7(qxbVar, dz0Var2, wieVar, b2, (byte) 24);
        if (!qxbVar.revoked) {
            textView7.setOnClickListener(new o81(cf7Var, b));
        }
        kh1 kh1Var = new kh1(qxbVar, i, dz0Var2, context, j, wieVar, cf7Var);
        dz0 dz0Var3 = dz0Var2;
        v61Var.setOnClickListener(kh1Var);
        dz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bv0.g(i).n();
            bv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener kh1Var2 = new kh1(i, dz0Var3, wieVar, linearLayout5, j, context, qxbVar);
            dz0Var3 = dz0Var3;
            qxbVar2 = qxbVar;
            linearLayout5.setOnClickListener(kh1Var2);
        } else {
            qxbVar2 = qxbVar;
        }
        linearLayout.setOnClickListener(new gd1((Object) dz0Var3, (Object) qxbVar2, (byte) 1));
        dz0Var3.F(aje.b5);
        e T = LaunchActivity.T();
        if (!nm.S1() && T != null && !nm.w1(T)) {
            dz0Var3.U(T);
        }
        dz0Var3.show();
        return dz0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, o4f o4fVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        ub ubVar = (ub) w0(getParentActivity());
        d3f d3fVar = new d3f(-2);
        d3fVar.c = ubVar;
        arrayList.add(d3fVar);
        arrayList.add(bc.i(R.drawable.menu_feature_reliable, ki6.M0(2131752450, null), ki6.M0(2131752451, null)));
        arrayList.add(bc.i(R.drawable.menu_feature_transparent, ki6.M0(2131752448, null), ki6.M0(2131752449, null)));
        arrayList.add(bc.i(R.drawable.menu_feature_simple, ki6.M0(2131752446, null), ki6.M0(2131752447, null)));
        arrayList.add(d3f.D(1, null));
        bv0 g = bv0.g(this.currentAccount);
        long j = this.V;
        yu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(d3f.v(ki6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                qxb qxbVar = (qxb) arrayList2.get(i);
                int i2 = wh1.b;
                d3f M = d3f.M(wh1.class);
                M.H = qxbVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(d3f.p(29));
                arrayList.add(d3f.p(29));
                arrayList.add(d3f.p(29));
            }
            arrayList.add(d3f.D(2, null));
        }
        zu0 e = bv0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = ki6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(ki6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(ki6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(ki6.M0(2131752415, null).concat("v"));
                }
                int i4 = yh1.b;
                d3f M2 = d3f.M(yh1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = wh1.b;
                    d3f M3 = d3f.M(wh1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(d3f.p(29));
                    arrayList.add(d3f.p(29));
                    arrayList.add(d3f.p(29));
                }
                arrayList.add(d3f.D(3, null));
            }
            so2 so2Var = new so2(R.drawable.arrow_more, 0);
            so2Var.f = true;
            so2Var.L = 0.6f;
            so2Var.M = 0.6f;
            spannableString.setSpan(so2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new uh1(this, i3, bv0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = yh1.b;
            d3f M22 = d3f.M(yh1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.D(3, null));
        }
        arrayList.add(d3f.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof kqc) {
                R0(context, this.currentAccount, (kqc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof qxb) {
                S0(context, this.currentAccount, (qxb) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ze zeVar) {
        if (tLObject instanceof ted) {
            ted tedVar = (ted) tLObject;
            bv0 g = bv0.g(this.currentAccount);
            long j = this.V;
            yu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            gj7.w1(i).q4(tedVar.users, false);
            for (int i2 = 0; i2 < tedVar.connected_bots.size(); i2++) {
                qxb qxbVar = tedVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((qxb) arrayList.get(i3)).bot_id != qxbVar.bot_id) {
                        i3++;
                    } else if (qxbVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, qxbVar);
                    }
                }
            }
            yv7.f(i).k(yv7.S3, Long.valueOf(d.b));
            d.a();
            zu0 e = bv0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        zeVar.dismiss();
    }

    public final void O0(qxb qxbVar) {
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.r(200L);
        i5e i5eVar = new i5e();
        i5eVar.link = qxbVar.url;
        i5eVar.peer = gj7.w1(this.currentAccount).n1(this.V);
        i5eVar.revoked = true;
        getConnectionsManager().sendRequest(i5eVar, new wm(this, zeVar, (byte) 10));
    }

    public final void P0(Context context, qzc qzcVar, qxb qxbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = ki6.M0(2131748646, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0(null, null, 2131748645, n6f.r(qzcVar)));
        alertDialog$Builder.j(ki6.M0(2131748644, null), new y11((Object) this, (Object) qxbVar, (byte) 8));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof qxb) {
                qxb qxbVar = (qxb) obj;
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(qxbVar.bot_id));
                g16 K = g16.K(this, view);
                K.l(R.drawable.msg_bot, ki6.M0(2131746272, null), new z11(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, ki6.M0(2131752855, null), new z11(this, qxbVar, (byte) 23), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, ki6.M0(2131751685, null), new fx0(this, qxbVar, b2, (byte) 16), false);
                K.m(R.drawable.msg_leave, new cf7(this, context, b2, qxbVar, (byte) 23), ki6.M0(2131748644, null), !qxbVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = nm.M(238.0f);
        byte b = 4;
        g82 g82Var = new g82(context, b);
        this.Y = g82Var;
        cke.h(aje.c5, null, g82Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        ky4 ky4Var = new ky4(context, 1, 3);
        this.X = ky4Var;
        ky4Var.setImportantForAccessibility(4);
        ay4 ay4Var = this.X.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, nqh.d(yv7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(ki6.M0(2131752409, null), nm.X2(ki6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new y11((Object) this, (Object) context, (byte) 9));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xb xbVar;
        int i3 = yv7.S3;
        long j = this.V;
        if (i != i3) {
            if (i == yv7.R3 && ((Long) objArr[0]).longValue() == j && (xbVar = this.Z) != null) {
                xbVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            xb xbVar2 = this.Z;
            if (xbVar2 != null) {
                xbVar2.O(true);
            }
            bv0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.S3);
        yv7.f(this.currentAccount).b(this, yv7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.S3);
        yv7.f(this.currentAccount).n(this, yv7.R3);
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // y85
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = xbVar;
        return xbVar;
    }

    @Override // y85
    public final j3b u0() {
        wb wbVar = new wb(getParentActivity(), (byte) 1);
        wbVar.c();
        return wbVar;
    }
}
