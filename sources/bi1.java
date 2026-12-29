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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bi1 extends z85 implements ax7 {
    public final long V;
    public FrameLayout W;
    public ly4 X;
    public h82 Y;
    public xb Z;

    public bi1(long j) {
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
    public static void R0(Context context, int i, final ctc ctcVar, long j, ule uleVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        cg0 cg0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (ctcVar == null || context == null) {
            return;
        }
        final dz0 h = y69.h(1, uleVar, context, false);
        long[] jArr2 = {j};
        k2d b2 = mk7.w1(i).b2(Long.valueOf(ctcVar.bot_id));
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, euh.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var2 = new cg0(context);
        cg0Var2.setRoundRadius(nm.M(30.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(b2);
        cg0Var2.g(b2, sd0Var);
        u0i.a(cg0Var2);
        frameLayout2.addView(cg0Var2, euh.e(60, 60, ex7.D1));
        if (ctcVar.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = nm.M(10.0f);
            int i2 = yle.b5;
            ShapeDrawable Z = yle.Z(M, yle.u0(i2, uleVar));
            wme M2 = ane.M(i2);
            frameLayout3.setBackground(Z);
            ane.j(frameLayout3, Z, M2, null, uleVar);
            frameLayout3.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = nm.M(10.0f);
            int i3 = yle.dk;
            ShapeDrawable Z2 = yle.Z(M3, yle.u0(i3, uleVar));
            wme M4 = ane.M(i3);
            textView2.setBackground(Z2);
            ane.j(textView2, Z2, M4, null, uleVar);
            textView2.setTypeface(nm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) l9b.Q0(ctcVar.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(l9b.c1(sb.toString(), 0.75f, new to2[1]));
            frameLayout3.addView(textView2, euh.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = sh4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-nm.M(2.0825f));
        int i4 = yle.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(l, i4, uleVar, mode);
        frameLayout.addView(l, euh.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, euh.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        cg0 cg0Var3 = new cg0(context);
        cg0Var3.setRoundRadius(nm.M(30.0f));
        frameLayout4.addView(cg0Var3, euh.e(60, 60, ex7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = nm.M(10.0f);
        int i5 = yle.b5;
        Drawable Z3 = yle.Z(M5, yle.u0(i5, uleVar));
        wme M6 = ane.M(i5);
        frameLayout5.setBackground(Z3);
        ane.j(frameLayout5, Z3, M6, null, uleVar);
        frameLayout5.setPadding(nm.M(1.33f), nm.M(1.33f), nm.M(1.33f), nm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = nm.M(10.0f);
        int i6 = yle.xi;
        Drawable Z4 = yle.Z(M7, yle.u0(i6, uleVar));
        wme M8 = ane.M(i6);
        textView3.setBackground(Z4);
        ane.j(textView3, Z4, M8, null, uleVar);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(nm.M(5.33f), 0, nm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) dc.R0(ctcVar.commission_permille)));
        to2 to2Var = new to2(R.drawable.msg_link_1, 0);
        to2Var.L = 0.65f;
        to2Var.M = 0.65f;
        to2Var.K = 0.7f;
        float M9 = nm.M(-2.0f);
        float M10 = nm.M(0.0f);
        to2Var.r = M9;
        to2Var.s = M10;
        spannableString.setSpan(to2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, euh.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, euh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = yle.A6;
        ane.X(textView4, i7, uleVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(fj6.M0(2131752431, null));
        textView4.setTypeface(nm.o());
        j2.addView(textView4, euh.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = nm.M(28.0f);
        int i8 = yle.U6;
        ShapeDrawable Z5 = yle.Z(M11, yle.u0(i8, uleVar));
        wme M12 = ane.M(i8);
        linearLayout2.setBackground(Z5);
        ane.j(linearLayout2, Z5, M12, null, uleVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        ane.X(textView5, i7, uleVar);
        textView5.setText(fj6.a0(null, null, 2131752430, gj3.k(i, ctcVar.bot_id)));
        linearLayout2.addView(textView5, euh.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = yle.l5;
        ane.s(imageView, i9, uleVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, euh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, euh.t(-2, 28, 1, 4, 0, 4, 0));
        u0i.a(linearLayout2);
        TextView textView6 = new TextView(context);
        ane.X(textView6, i7, uleVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        ex7.i(textView6);
        SpannableString spannableString2 = new SpannableString(l9b.Q0(ctcVar.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new s6f(nm.o()), 0, spannableString2.length(), 33);
        textView6.setText(l9b.j1(false, fj6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = y69.l(j2, textView6, euh.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        ane.X(l2, i7, uleVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        ex7.i(l2);
        String r = faf.r(b2);
        String R0 = dc.R0(ctcVar.commission_permille);
        int i10 = ctcVar.duration_months;
        if (i10 <= 0) {
            G = fj6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = fj6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, euh.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    ane.X(textView7, i7, uleVar);
                    textView7.setTextSize(1, 14.0f);
                    y69.p(textView7, 17, null, 2131752423);
                    j2.addView(textView7, euh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = yle.Z(nm.M(28.0f), yle.u0(i8, uleVar));
                    wme M13 = ane.M(i8);
                    linearLayout3.setBackground(Z6);
                    ane.j(linearLayout3, Z6, M13, null, uleVar);
                    int M14 = nm.M(28.0f);
                    int u0 = yle.u0(i8, uleVar);
                    int u02 = yle.u0(i8, uleVar);
                    int i11 = yle.c6;
                    int s = yle.s(u02, yle.u0(i11, uleVar));
                    qw9 h0 = yle.h0(M14, M14, M14, M14, u0, s, s);
                    wme M15 = ane.M(i8);
                    wme p = ane.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    ane.j(linearLayout3, h0, M15, p, uleVar);
                    cg0 cg0Var4 = new cg0(context);
                    cg0Var4.setRoundRadius(nm.M(14.0f));
                    linearLayout3.addView(cg0Var4, euh.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    ane.X(textView8, i7, uleVar);
                    linearLayout3.addView(textView8, euh.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    ane.s(imageView2, i9, uleVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, euh.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, euh.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    cg0Var = cg0Var4;
                    textView = textView8;
                } else {
                    cg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                w61 w61Var = new w61(uleVar, context, true);
                w61Var.i(fj6.M0(2131752445, null), false, true);
                j2.addView(w61Var, euh.o(-1, 48));
                od6 od6Var = new od6(context, uleVar);
                od6Var.setText(nm.S2(fj6.M0(2131752444, null), -1, 0, new rh1(context, (byte) 0), null));
                od6Var.setGravity(17);
                od6Var.setTextSize(1, 12.0f);
                ane.X(od6Var, yle.v6, uleVar);
                ane.G(od6Var, yle.Rc, uleVar);
                j2.addView(od6Var, euh.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 0;
                cg0Var2.setOnClickListener(new View.OnClickListener() { // from class: sh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ctc ctcVar2 = ctcVar;
                        dz0 dz0Var = h;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    dz0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(ctcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    dz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", ctcVar2.bot_id);
                                    T2.presentFragment(new wh1(bundle, dz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                w61Var.setOnClickListener(new th1(w61Var, jArr, i, ctcVar, h, j, z, context, uleVar, b2));
                h.setOnDismissListener(new h5((byte) 6));
                xe7 xe7Var = new xe7((Object) jArr, i, (Object) cg0Var3, (Object) cg0Var, (Object) textView, (byte) 7);
                xe7Var.run();
                if (linearLayout != null) {
                    bv0.g(i).n();
                    bv0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new zf(i, h, uleVar, linearLayout4, jArr, xe7Var));
                }
                final byte b3 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: sh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        ctc ctcVar2 = ctcVar;
                        dz0 dz0Var = h;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    dz0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(ctcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    dz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", ctcVar2.bot_id);
                                    T2.presentFragment(new wh1(bundle, dz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.F(i5);
                h.show();
            }
            G = fj6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, euh.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        w61 w61Var2 = new w61(uleVar, context, true);
        w61Var2.i(fj6.M0(2131752445, null), false, true);
        j2.addView(w61Var2, euh.o(-1, 48));
        od6 od6Var2 = new od6(context, uleVar);
        od6Var2.setText(nm.S2(fj6.M0(2131752444, null), -1, 0, new rh1(context, (byte) 0), null));
        od6Var2.setGravity(17);
        od6Var2.setTextSize(1, 12.0f);
        ane.X(od6Var2, yle.v6, uleVar);
        ane.G(od6Var2, yle.Rc, uleVar);
        j2.addView(od6Var2, euh.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b4 = 0;
        cg0Var2.setOnClickListener(new View.OnClickListener() { // from class: sh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ctc ctcVar2 = ctcVar;
                dz0 dz0Var = h;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            dz0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(ctcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            dz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", ctcVar2.bot_id);
                            T2.presentFragment(new wh1(bundle, dz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        w61Var2.setOnClickListener(new th1(w61Var2, jArr, i, ctcVar, h, j, z, context, uleVar, b2));
        h.setOnDismissListener(new h5((byte) 6));
        xe7 xe7Var2 = new xe7((Object) jArr, i, (Object) cg0Var3, (Object) cg0Var, (Object) textView, (byte) 7);
        xe7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: sh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                ctc ctcVar2 = ctcVar;
                dz0 dz0Var = h;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            dz0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(ctcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            dz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", ctcVar2.bot_id);
                            T2.presentFragment(new wh1(bundle, dz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.F(i5);
        h.show();
    }

    public static dz0 S0(Context context, int i, yzb yzbVar, long j, ule uleVar) {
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
        yzb yzbVar2;
        if (yzbVar == null || context == null) {
            return null;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        k2d b2 = mk7.w1(i).b2(Long.valueOf(yzbVar.bot_id));
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = yle.I(nm.M(40.0f), yle.u0(yzbVar.revoked ? yle.fk : yle.xi, uleVar));
        wme M = ane.M(yzbVar.revoked ? yle.fk : yle.xi);
        view.setBackground(I);
        ane.j(view, I, M, null, uleVar);
        frameLayout.addView(view, euh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(yzbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(yzbVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(yzbVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, euh.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (yzbVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = nm.M(50.0f);
            int i5 = yle.b5;
            Drawable Z = yle.Z(M2, yle.u0(i5, uleVar));
            wme M3 = ane.M(i5);
            frameLayout2.setBackground(Z);
            ane.j(frameLayout2, Z, M3, null, uleVar);
            frameLayout.addView(frameLayout2, euh.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = yle.Z(nm.M(9.5f), yle.u0(yzbVar.revoked ? yle.fk : yle.dk, uleVar));
            wme M4 = ane.M(yzbVar.revoked ? yle.fk : yle.dk);
            textView.setBackground(Z2);
            ane.j(textView, Z2, M4, null, uleVar);
            textView.setTextColor(-1);
            textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            to2 to2Var = new to2(R.drawable.mini_reply_user, 0);
            to2Var.L = 0.937f;
            to2Var.M = 0.937f;
            float f = -nm.M(1.33f);
            float M5 = nm.M(1.0f);
            to2Var.r = f;
            to2Var.s = M5;
            to2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(yzbVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, euh.d(-1, 19.0f, ex7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, euh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = yle.A6;
        ane.X(textView2, i6, uleVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(fj6.M0(2131752419, null));
        textView2.setTypeface(nm.o());
        j2.addView(textView2, euh.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = nm.M(28.0f);
        int i7 = yle.U6;
        ShapeDrawable Z3 = yle.Z(M6, yle.u0(i7, uleVar));
        wme M7 = ane.M(i7);
        linearLayout3.setBackground(Z3);
        ane.j(linearLayout3, Z3, M7, null, uleVar);
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(14.0f));
        sd0 sd0Var = new sd0((ule) null);
        linearLayout3.addView(cg0Var, euh.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        ane.X(textView3, i6, uleVar);
        textView3.setText(gj3.k(i, yzbVar.bot_id));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout3.addView(textView3, euh.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = yle.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView2, i8, uleVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, euh.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, euh.t(-2, 28, 1, 4, 0, 4, 0));
        u0i.a(linearLayout3);
        TextView textView4 = new TextView(context);
        ane.X(textView4, i6, uleVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (yzbVar.revoked) {
            textView4.setText(nm.X2(fj6.M0(2131752421, null)));
            dz0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = yzbVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = dc.R0(i9);
                String r = faf.r(b2);
                int i10 = yzbVar.duration_months;
                dz0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = fj6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = fj6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = fj6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                y69.q(null, null, 2131752422, objArr, textView4);
            } else {
                dz0Var = h;
                i2 = i8;
                String R02 = dc.R0(i9);
                String r2 = faf.r(b2);
                int i11 = yzbVar.duration_months;
                if (i11 <= 0) {
                    G = fj6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = fj6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = fj6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                y69.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, euh.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (yzbVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            ane.X(textView5, i6, uleVar);
            textView5.setTextSize(1, 14.0f);
            y69.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, euh.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = yle.Z(nm.M(28.0f), yle.u0(i7, uleVar));
            wme M8 = ane.M(i7);
            linearLayout4.setBackground(Z4);
            ane.j(linearLayout4, Z4, M8, null, uleVar);
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(14.0f));
            sd0 sd0Var2 = new sd0((ule) null);
            linearLayout4.addView(cg0Var2, euh.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            ane.X(textView6, i6, uleVar);
            if (j >= 0) {
                k2d b22 = mk7.w1(i).b2(Long.valueOf(j));
                sd0Var2.p(b22);
                cg0Var2.g(b22, sd0Var2);
                textView6.setText(faf.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                sd0Var2.o(O0);
                cg0Var2.g(O0, sd0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, euh.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            ane.s(imageView3, i2, uleVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, euh.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, euh.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        ane.X(textView7, i6, uleVar);
        int M9 = nm.M(8.0f);
        int i12 = i4;
        int u0 = yle.u0(i12, uleVar);
        int u02 = yle.u0(i12, uleVar);
        int i13 = yle.c6;
        int s = yle.s(u02, yle.u0(i13, uleVar));
        qw9 h0 = yle.h0(M9, M9, M9, M9, u0, s, s);
        wme M10 = ane.M(i12);
        wme p = ane.p(i12, i13);
        textView7.setBackground(h0);
        ane.j(textView7, h0, M10, p, uleVar);
        textView7.setPadding(nm.M(16.0f), nm.M(14.66f), nm.M(16.0f), nm.M(14.66f));
        String str = yzbVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? yzbVar.url : yzbVar.url.substring(8));
        j2.addView(textView7, euh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        w61 w61Var = new w61(uleVar, context, true);
        if (yzbVar.revoked) {
            w61Var.i(fj6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new to2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131752429, null));
            w61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(w61Var, euh.o(-1, 48));
        od6 od6Var = new od6(context, uleVar);
        long j3 = yzbVar.participants;
        od6Var.setText(j3 <= 0 ? fj6.a0(null, null, 2131752427, faf.r(b2)) : fj6.G((int) j3, "ChannelAffiliateProgramLinkOpened", faf.r(b2)));
        od6Var.setGravity(17);
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.v6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        j2.addView(od6Var, euh.t(-1, -2, 49, 14, 12, 14, 2));
        dz0 dz0Var2 = dz0Var;
        dz0Var2.Q = j2;
        jg7 jg7Var = new jg7(yzbVar, dz0Var2, uleVar, b2, (byte) 24);
        if (!yzbVar.revoked) {
            textView7.setOnClickListener(new p81(jg7Var, b));
        }
        lh1 lh1Var = new lh1(yzbVar, i, dz0Var2, context, j, uleVar, jg7Var);
        dz0 dz0Var3 = dz0Var2;
        w61Var.setOnClickListener(lh1Var);
        dz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bv0.g(i).n();
            bv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener lh1Var2 = new lh1(i, dz0Var3, uleVar, linearLayout5, j, context, yzbVar);
            dz0Var3 = dz0Var3;
            yzbVar2 = yzbVar;
            linearLayout5.setOnClickListener(lh1Var2);
        } else {
            yzbVar2 = yzbVar;
        }
        linearLayout.setOnClickListener(new hd1((Object) dz0Var3, (Object) yzbVar2, (byte) 1));
        dz0Var3.F(yle.b5);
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
    public final void L0(ArrayList arrayList, f8f f8fVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        ub ubVar = (ub) w0(getParentActivity());
        v6f v6fVar = new v6f(-2);
        v6fVar.c = ubVar;
        arrayList.add(v6fVar);
        arrayList.add(bc.i(R.drawable.menu_feature_reliable, fj6.M0(2131752450, null), fj6.M0(2131752451, null)));
        arrayList.add(bc.i(R.drawable.menu_feature_transparent, fj6.M0(2131752448, null), fj6.M0(2131752449, null)));
        arrayList.add(bc.i(R.drawable.menu_feature_simple, fj6.M0(2131752446, null), fj6.M0(2131752447, null)));
        arrayList.add(v6f.D(1, null));
        bv0 g = bv0.g(this.currentAccount);
        long j = this.V;
        yu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(v6f.v(fj6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                yzb yzbVar = (yzb) arrayList2.get(i);
                int i2 = xh1.b;
                v6f M = v6f.M(xh1.class);
                M.H = yzbVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(v6f.p(29));
                arrayList.add(v6f.p(29));
                arrayList.add(v6f.p(29));
            }
            arrayList.add(v6f.D(2, null));
        }
        zu0 e = bv0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = fj6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(fj6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(fj6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(fj6.M0(2131752415, null).concat("v"));
                }
                int i4 = zh1.b;
                v6f M2 = v6f.M(zh1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = xh1.b;
                    v6f M3 = v6f.M(xh1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(v6f.p(29));
                    arrayList.add(v6f.p(29));
                    arrayList.add(v6f.p(29));
                }
                arrayList.add(v6f.D(3, null));
            }
            to2 to2Var = new to2(R.drawable.arrow_more, 0);
            to2Var.f = true;
            to2Var.L = 0.6f;
            to2Var.M = 0.6f;
            spannableString.setSpan(to2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new vh1(this, i3, bv0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = zh1.b;
            v6f M22 = v6f.M(zh1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(v6f.p(29));
            arrayList.add(v6f.p(29));
            arrayList.add(v6f.p(29));
            arrayList.add(v6f.D(3, null));
        }
        arrayList.add(v6f.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof ctc) {
                R0(context, this.currentAccount, (ctc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof yzb) {
                S0(context, this.currentAccount, (yzb) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ze zeVar) {
        if (tLObject instanceof nhd) {
            nhd nhdVar = (nhd) tLObject;
            bv0 g = bv0.g(this.currentAccount);
            long j = this.V;
            yu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            mk7.w1(i).o4(nhdVar.users, false);
            for (int i2 = 0; i2 < nhdVar.connected_bots.size(); i2++) {
                yzb yzbVar = nhdVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((yzb) arrayList.get(i3)).bot_id != yzbVar.bot_id) {
                        i3++;
                    } else if (yzbVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, yzbVar);
                    }
                }
            }
            ex7.f(i).k(ex7.S3, Long.valueOf(d.b));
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

    public final void O0(yzb yzbVar) {
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.r(200L);
        f8e f8eVar = new f8e();
        f8eVar.link = yzbVar.url;
        f8eVar.peer = mk7.w1(this.currentAccount).n1(this.V);
        f8eVar.revoked = true;
        getConnectionsManager().sendRequest(f8eVar, new wm(this, zeVar, (byte) 10));
    }

    public final void P0(Context context, k2d k2dVar, yzb yzbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = fj6.M0(2131748643, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.a0(null, null, 2131748642, faf.r(k2dVar)));
        alertDialog$Builder.j(fj6.M0(2131748641, null), new z11((Object) this, (Object) yzbVar, (byte) 8));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        xb xbVar = this.Z;
        if (xbVar != null) {
            Object obj = xbVar.G(i).H;
            if (obj instanceof yzb) {
                yzb yzbVar = (yzb) obj;
                k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(yzbVar.bot_id));
                h16 K = h16.K(this, view);
                K.l(R.drawable.msg_bot, fj6.M0(2131746239, null), new a21(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, fj6.M0(2131752855, null), new a21(this, yzbVar, (byte) 23), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, fj6.M0(2131751685, null), new kw0(this, yzbVar, b2, (byte) 17), false);
                K.m(R.drawable.msg_leave, new jg7(this, context, b2, yzbVar, (byte) 23), fj6.M0(2131748641, null), !yzbVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = nm.M(238.0f);
        byte b = 4;
        h82 h82Var = new h82(context, b);
        this.Y = h82Var;
        ane.h(yle.c5, null, h82Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        ly4 ly4Var = new ly4(context, 1, 3);
        this.X = ly4Var;
        ly4Var.setImportantForAccessibility(4);
        by4 by4Var = this.X.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, euh.d(ex7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(fj6.M0(2131752409, null), nm.X2(fj6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new z11((Object) this, (Object) context, (byte) 9));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xb xbVar;
        int i3 = ex7.S3;
        long j = this.V;
        if (i != i3) {
            if (i == ex7.R3 && ((Long) objArr[0]).longValue() == j && (xbVar = this.Z) != null) {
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
        ex7.f(this.currentAccount).b(this, ex7.S3);
        ex7.f(this.currentAccount).b(this, ex7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.S3);
        ex7.f(this.currentAccount).n(this, ex7.R3);
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // z85, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // z85
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = xbVar;
        return xbVar;
    }

    @Override // z85
    public final c5b u0() {
        wb wbVar = new wb(getParentActivity(), (byte) 1);
        wbVar.c();
        return wbVar;
    }
}
