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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mh1 extends e65 implements ss7 {
    public final long V;
    public FrameLayout W;
    public vv4 X;
    public b72 Y;
    public zb Z;

    public mh1(long j) {
        this.V = j;
        this.Q = true;
        this.P = pm.M(60.0f);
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
    public static void R0(Context context, int i, final wxc wxcVar, long j, wue wueVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        wf0 wf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (wxcVar == null || context == null) {
            return;
        }
        final sy0 g = dd8.g(1, wueVar, context, false);
        long[] jArr2 = {j};
        s8d b2 = gg7.w1(i).b2(Long.valueOf(wxcVar.bot_id));
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, g2i.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        wf0 wf0Var2 = new wf0(context);
        wf0Var2.setRoundRadius(pm.M(30.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(b2);
        wf0Var2.g(b2, nd0Var);
        u8i.a(wf0Var2);
        frameLayout2.addView(wf0Var2, g2i.e(60, 60, ws7.D1));
        if (zbi.c(wxcVar.daily_revenue_per_user)) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pm.M(10.0f);
            int i2 = ave.b5;
            ShapeDrawable Z = ave.Z(M, ave.u0(i2, wueVar));
            xve M2 = bwe.M(i2);
            frameLayout3.setBackground(Z);
            bwe.j(frameLayout3, Z, M2, null, wueVar);
            frameLayout3.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = pm.M(10.0f);
            int i3 = ave.dk;
            ShapeDrawable Z2 = ave.Z(M3, ave.u0(i3, wueVar));
            xve M4 = bwe.M(i3);
            textView2.setBackground(Z2);
            bwe.j(textView2, Z2, M4, null, wueVar);
            textView2.setTypeface(pm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) n2b.Q0(wxcVar.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(n2b.d1(sb.toString(), 0.75f, new fn2[1]));
            frameLayout3.addView(textView2, g2i.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView m = of4.m(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m.setScaleType(scaleType);
        m.setTranslationX(-pm.M(2.0825f));
        int i4 = ave.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(m, i4, wueVar, mode);
        frameLayout.addView(m, g2i.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, g2i.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        wf0 wf0Var3 = new wf0(context);
        wf0Var3.setRoundRadius(pm.M(30.0f));
        frameLayout4.addView(wf0Var3, g2i.e(60, 60, ws7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = pm.M(10.0f);
        int i5 = ave.b5;
        Drawable Z3 = ave.Z(M5, ave.u0(i5, wueVar));
        xve M6 = bwe.M(i5);
        frameLayout5.setBackground(Z3);
        bwe.j(frameLayout5, Z3, M6, null, wueVar);
        frameLayout5.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = pm.M(10.0f);
        int i6 = ave.xi;
        Drawable Z4 = ave.Z(M7, ave.u0(i6, wueVar));
        xve M8 = bwe.M(i6);
        textView3.setBackground(Z4);
        bwe.j(textView3, Z4, M8, null, wueVar);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(wxcVar.commission_permille)));
        fn2 fn2Var = new fn2(R.drawable.msg_link_1, 0);
        fn2Var.L = 0.65f;
        fn2Var.M = 0.65f;
        fn2Var.K = 0.7f;
        float M9 = pm.M(-2.0f);
        float M10 = pm.M(0.0f);
        fn2Var.r = M9;
        fn2Var.s = M10;
        spannableString.setSpan(fn2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, g2i.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = ave.A6;
        bwe.X(textView4, i7, wueVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(rf6.M0(2131752431, null));
        textView4.setTypeface(pm.o());
        j2.addView(textView4, g2i.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = pm.M(28.0f);
        int i8 = ave.U6;
        ShapeDrawable Z5 = ave.Z(M11, ave.u0(i8, wueVar));
        xve M12 = bwe.M(i8);
        linearLayout2.setBackground(Z5);
        bwe.j(linearLayout2, Z5, M12, null, wueVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        bwe.X(textView5, i7, wueVar);
        textView5.setText(rf6.a0(null, null, 2131752430, nth.k(i, wxcVar.bot_id)));
        linearLayout2.addView(textView5, g2i.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = ave.l5;
        bwe.s(imageView, i9, wueVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, g2i.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, g2i.t(-2, 28, 1, 4, 0, 4, 0));
        u8i.a(linearLayout2);
        TextView textView6 = new TextView(context);
        bwe.X(textView6, i7, wueVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        ws7.i(textView6);
        SpannableString spannableString2 = new SpannableString(n2b.Q0(wxcVar.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new xef(pm.o()), 0, spannableString2.length(), 33);
        textView6.setText(n2b.j1(false, rf6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l = dd8.l(j2, textView6, g2i.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        bwe.X(l, i7, wueVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        ws7.i(l);
        String r = iif.r(b2);
        String R0 = fc.R0(wxcVar.commission_permille);
        int i10 = wxcVar.duration_months;
        if (i10 <= 0) {
            G = rf6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = rf6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131752439, objArr)), l.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l, g2i.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    bwe.X(textView7, i7, wueVar);
                    textView7.setTextSize(1, 14.0f);
                    dd8.o(textView7, 17, null, 2131752423);
                    j2.addView(textView7, g2i.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = ave.Z(pm.M(28.0f), ave.u0(i8, wueVar));
                    xve M13 = bwe.M(i8);
                    linearLayout3.setBackground(Z6);
                    bwe.j(linearLayout3, Z6, M13, null, wueVar);
                    int M14 = pm.M(28.0f);
                    int u0 = ave.u0(i8, wueVar);
                    int u02 = ave.u0(i8, wueVar);
                    int i11 = ave.c6;
                    int s = ave.s(u02, ave.u0(i11, wueVar));
                    rq9 h0 = ave.h0(M14, M14, M14, M14, u0, s, s);
                    xve M15 = bwe.M(i8);
                    xve p = bwe.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    bwe.j(linearLayout3, h0, M15, p, wueVar);
                    wf0 wf0Var4 = new wf0(context);
                    wf0Var4.setRoundRadius(pm.M(14.0f));
                    linearLayout3.addView(wf0Var4, g2i.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    bwe.X(textView8, i7, wueVar);
                    linearLayout3.addView(textView8, g2i.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    bwe.s(imageView2, i9, wueVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, g2i.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, g2i.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    wf0Var = wf0Var4;
                    textView = textView8;
                } else {
                    wf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                k61 k61Var = new k61(wueVar, context, true);
                k61Var.i(rf6.M0(2131752445, null), false, true);
                j2.addView(k61Var, g2i.o(-1, 48));
                aa6 aa6Var = new aa6(context, wueVar);
                aa6Var.setText(pm.S2(rf6.M0(2131752444, null), -1, 0, new ch1(context, (byte) 0), null));
                aa6Var.setGravity(17);
                aa6Var.setTextSize(1, 12.0f);
                bwe.X(aa6Var, ave.v6, wueVar);
                bwe.G(aa6Var, ave.Rc, wueVar);
                j2.addView(aa6Var, g2i.t(-1, -2, 49, 14, 14, 14, 6));
                g.Q = j2;
                final byte b = 0;
                wf0Var2.setOnClickListener(new View.OnClickListener() { // from class: dh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        wxc wxcVar2 = wxcVar;
                        sy0 sy0Var = g;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    sy0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(wxcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    sy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", wxcVar2.bot_id);
                                    T2.presentFragment(new hh1(bundle, sy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                k61Var.setOnClickListener(new eh1(k61Var, jArr, i, wxcVar, g, j, z, context, wueVar, b2));
                g.setOnDismissListener(new j5((byte) 6));
                ua7 ua7Var = new ua7((Object) jArr, i, (Object) wf0Var3, (Object) wf0Var, (Object) textView, (byte) 7);
                ua7Var.run();
                if (linearLayout != null) {
                    qu0.g(i).n();
                    qu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new bg(i, g, wueVar, linearLayout4, jArr, ua7Var));
                }
                final byte b3 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: dh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        wxc wxcVar2 = wxcVar;
                        sy0 sy0Var = g;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    sy0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(wxcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    sy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", wxcVar2.bot_id);
                                    T2.presentFragment(new hh1(bundle, sy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                g.F(i5);
                g.show();
            }
            G = rf6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131752439, objArr2)), l.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l, g2i.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        k61 k61Var2 = new k61(wueVar, context, true);
        k61Var2.i(rf6.M0(2131752445, null), false, true);
        j2.addView(k61Var2, g2i.o(-1, 48));
        aa6 aa6Var2 = new aa6(context, wueVar);
        aa6Var2.setText(pm.S2(rf6.M0(2131752444, null), -1, 0, new ch1(context, (byte) 0), null));
        aa6Var2.setGravity(17);
        aa6Var2.setTextSize(1, 12.0f);
        bwe.X(aa6Var2, ave.v6, wueVar);
        bwe.G(aa6Var2, ave.Rc, wueVar);
        j2.addView(aa6Var2, g2i.t(-1, -2, 49, 14, 14, 14, 6));
        g.Q = j2;
        final byte b4 = 0;
        wf0Var2.setOnClickListener(new View.OnClickListener() { // from class: dh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                wxc wxcVar2 = wxcVar;
                sy0 sy0Var = g;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            sy0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(wxcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            sy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", wxcVar2.bot_id);
                            T2.presentFragment(new hh1(bundle, sy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        k61Var2.setOnClickListener(new eh1(k61Var2, jArr, i, wxcVar, g, j, z, context, wueVar, b2));
        g.setOnDismissListener(new j5((byte) 6));
        ua7 ua7Var2 = new ua7((Object) jArr, i, (Object) wf0Var3, (Object) wf0Var, (Object) textView, (byte) 7);
        ua7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: dh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                wxc wxcVar2 = wxcVar;
                sy0 sy0Var = g;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            sy0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(wxcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            sy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", wxcVar2.bot_id);
                            T2.presentFragment(new hh1(bundle, sy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        g.F(i5);
        g.show();
    }

    public static sy0 S0(Context context, int i, iub iubVar, long j, wue wueVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        sy0 sy0Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        iub iubVar2;
        if (iubVar == null || context == null) {
            return null;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        s8d b2 = gg7.w1(i).b2(Long.valueOf(iubVar.bot_id));
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = ave.I(pm.M(40.0f), ave.u0(iubVar.revoked ? ave.fk : ave.xi, wueVar));
        xve M = bwe.M(iubVar.revoked ? ave.fk : ave.xi);
        view.setBackground(I);
        bwe.j(view, I, M, null, wueVar);
        frameLayout.addView(view, g2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(iubVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(iubVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(iubVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, g2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (iubVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = pm.M(50.0f);
            int i5 = ave.b5;
            Drawable Z = ave.Z(M2, ave.u0(i5, wueVar));
            xve M3 = bwe.M(i5);
            frameLayout2.setBackground(Z);
            bwe.j(frameLayout2, Z, M3, null, wueVar);
            frameLayout.addView(frameLayout2, g2i.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = ave.Z(pm.M(9.5f), ave.u0(iubVar.revoked ? ave.fk : ave.dk, wueVar));
            xve M4 = bwe.M(iubVar.revoked ? ave.fk : ave.dk);
            textView.setBackground(Z2);
            bwe.j(textView, Z2, M4, null, wueVar);
            textView.setTextColor(-1);
            textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            fn2 fn2Var = new fn2(R.drawable.mini_reply_user, 0);
            fn2Var.L = 0.937f;
            fn2Var.M = 0.937f;
            float f = -pm.M(1.33f);
            float M5 = pm.M(1.0f);
            fn2Var.r = f;
            fn2Var.s = M5;
            fn2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(iubVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, g2i.d(-1, 19.0f, ws7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = ave.A6;
        bwe.X(textView2, i6, wueVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(rf6.M0(2131752419, null));
        textView2.setTypeface(pm.o());
        j2.addView(textView2, g2i.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = pm.M(28.0f);
        int i7 = ave.U6;
        ShapeDrawable Z3 = ave.Z(M6, ave.u0(i7, wueVar));
        xve M7 = bwe.M(i7);
        linearLayout3.setBackground(Z3);
        bwe.j(linearLayout3, Z3, M7, null, wueVar);
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(14.0f));
        nd0 nd0Var = new nd0((wue) null);
        linearLayout3.addView(wf0Var, g2i.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        bwe.X(textView3, i6, wueVar);
        textView3.setText(nth.k(i, iubVar.bot_id));
        nd0Var.p(b2);
        wf0Var.g(b2, nd0Var);
        linearLayout3.addView(textView3, g2i.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = ave.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView2, i8, wueVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, g2i.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, g2i.t(-2, 28, 1, 4, 0, 4, 0));
        u8i.a(linearLayout3);
        TextView textView4 = new TextView(context);
        bwe.X(textView4, i6, wueVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (iubVar.revoked) {
            textView4.setText(pm.X2(rf6.M0(2131752421, null)));
            sy0Var = g;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = iubVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = iif.r(b2);
                int i10 = iubVar.duration_months;
                sy0Var = g;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = rf6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = rf6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = rf6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                dd8.p(null, null, 2131752422, objArr, textView4);
            } else {
                sy0Var = g;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = iif.r(b2);
                int i11 = iubVar.duration_months;
                if (i11 <= 0) {
                    G = rf6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = rf6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = rf6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dd8.p(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, g2i.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (iubVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            bwe.X(textView5, i6, wueVar);
            textView5.setTextSize(1, 14.0f);
            dd8.o(textView5, 17, null, 2131752423);
            j2.addView(textView5, g2i.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = ave.Z(pm.M(28.0f), ave.u0(i7, wueVar));
            xve M8 = bwe.M(i7);
            linearLayout4.setBackground(Z4);
            bwe.j(linearLayout4, Z4, M8, null, wueVar);
            wf0 wf0Var2 = new wf0(context);
            wf0Var2.setRoundRadius(pm.M(14.0f));
            nd0 nd0Var2 = new nd0((wue) null);
            linearLayout4.addView(wf0Var2, g2i.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            bwe.X(textView6, i6, wueVar);
            if (j >= 0) {
                s8d b22 = gg7.w1(i).b2(Long.valueOf(j));
                nd0Var2.p(b22);
                wf0Var2.g(b22, nd0Var2);
                textView6.setText(iif.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                nd0Var2.o(O0);
                wf0Var2.g(O0, nd0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, g2i.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            bwe.s(imageView3, i2, wueVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, g2i.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, g2i.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        bwe.X(textView7, i6, wueVar);
        int M9 = pm.M(8.0f);
        int i12 = i4;
        int u0 = ave.u0(i12, wueVar);
        int u02 = ave.u0(i12, wueVar);
        int i13 = ave.c6;
        int s = ave.s(u02, ave.u0(i13, wueVar));
        rq9 h0 = ave.h0(M9, M9, M9, M9, u0, s, s);
        xve M10 = bwe.M(i12);
        xve p = bwe.p(i12, i13);
        textView7.setBackground(h0);
        bwe.j(textView7, h0, M10, p, wueVar);
        textView7.setPadding(pm.M(16.0f), pm.M(14.66f), pm.M(16.0f), pm.M(14.66f));
        String str = iubVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? iubVar.url : iubVar.url.substring(8));
        j2.addView(textView7, g2i.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        k61 k61Var = new k61(wueVar, context, true);
        if (iubVar.revoked) {
            k61Var.i(rf6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new fn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131752429, null));
            k61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(k61Var, g2i.o(-1, 48));
        aa6 aa6Var = new aa6(context, wueVar);
        long j3 = iubVar.participants;
        aa6Var.setText(j3 <= 0 ? rf6.a0(null, null, 2131752427, iif.r(b2)) : rf6.G((int) j3, "ChannelAffiliateProgramLinkOpened", iif.r(b2)));
        aa6Var.setGravity(17);
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        j2.addView(aa6Var, g2i.t(-1, -2, 49, 14, 12, 14, 2));
        sy0 sy0Var2 = sy0Var;
        sy0Var2.Q = j2;
        ic7 ic7Var = new ic7(iubVar, sy0Var2, wueVar, b2, (byte) 24);
        if (!iubVar.revoked) {
            textView7.setOnClickListener(new d81(ic7Var, b));
        }
        wg1 wg1Var = new wg1(iubVar, i, sy0Var2, context, j, wueVar, ic7Var);
        sy0 sy0Var3 = sy0Var2;
        k61Var.setOnClickListener(wg1Var);
        sy0Var3.setOnDismissListener(new j5((byte) 6));
        if (linearLayout2 != null) {
            qu0.g(i).n();
            qu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener wg1Var2 = new wg1(i, sy0Var3, wueVar, linearLayout5, j, context, iubVar);
            sy0Var3 = sy0Var3;
            iubVar2 = iubVar;
            linearLayout5.setOnClickListener(wg1Var2);
        } else {
            iubVar2 = iubVar;
        }
        linearLayout.setOnClickListener(new sc1((Object) sy0Var3, (Object) iubVar2, (byte) 1));
        sy0Var3.F(ave.b5);
        e T = LaunchActivity.T();
        if (!pm.S1() && T != null && !pm.w1(T)) {
            sy0Var3.U(T);
        }
        sy0Var3.show();
        return sy0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, kgf kgfVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) v0(getParentActivity());
        aff affVar = new aff(-2);
        affVar.c = wbVar;
        arrayList.add(affVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, rf6.M0(2131752450, null), rf6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, rf6.M0(2131752448, null), rf6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, rf6.M0(2131752446, null), rf6.M0(2131752447, null)));
        arrayList.add(aff.D(1, null));
        qu0 g = qu0.g(this.currentAccount);
        long j = this.V;
        nu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(aff.v(rf6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                iub iubVar = (iub) arrayList2.get(i);
                int i2 = ih1.b;
                aff M = aff.M(ih1.class);
                M.H = iubVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(aff.p(29));
                arrayList.add(aff.p(29));
                arrayList.add(aff.p(29));
            }
            arrayList.add(aff.D(2, null));
        }
        ou0 e = qu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = rf6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(rf6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(rf6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(rf6.M0(2131752415, null).concat("v"));
                }
                int i4 = kh1.b;
                aff M2 = aff.M(kh1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = ih1.b;
                    aff M3 = aff.M(ih1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(aff.p(29));
                    arrayList.add(aff.p(29));
                    arrayList.add(aff.p(29));
                }
                arrayList.add(aff.D(3, null));
            }
            fn2 fn2Var = new fn2(R.drawable.arrow_more, 0);
            fn2Var.f = true;
            fn2Var.L = 0.6f;
            fn2Var.M = 0.6f;
            spannableString.setSpan(fn2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new gh1(this, i3, qu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = kh1.b;
            aff M22 = aff.M(kh1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(aff.p(29));
            arrayList.add(aff.p(29));
            arrayList.add(aff.p(29));
            arrayList.add(aff.D(3, null));
        }
        arrayList.add(aff.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof wxc) {
                R0(context, this.currentAccount, (wxc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof iub) {
                S0(context, this.currentAccount, (iub) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, bf bfVar) {
        if (tLObject instanceof cqd) {
            cqd cqdVar = (cqd) tLObject;
            qu0 g = qu0.g(this.currentAccount);
            long j = this.V;
            nu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            gg7.w1(i).o4(cqdVar.users, false);
            for (int i2 = 0; i2 < cqdVar.connected_bots.size(); i2++) {
                iub iubVar = cqdVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((iub) arrayList.get(i3)).bot_id != iubVar.bot_id) {
                        i3++;
                    } else if (iubVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, iubVar);
                    }
                }
            }
            ws7.f(i).k(ws7.S3, Long.valueOf(d.b));
            d.a();
            ou0 e = qu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        bfVar.dismiss();
    }

    public final void O0(iub iubVar) {
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.r(200L);
        ghe gheVar = new ghe();
        gheVar.link = iubVar.url;
        gheVar.peer = gg7.w1(this.currentAccount).n1(this.V);
        gheVar.revoked = true;
        getConnectionsManager().sendRequest(gheVar, new ym(this, bfVar, (byte) 10));
    }

    public final void P0(Context context, s8d s8dVar, iub iubVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = rf6.M0(2131748643, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0(null, null, 2131748642, iif.r(s8dVar)));
        alertDialog$Builder.j(rf6.M0(2131748641, null), new o11((Object) this, (Object) iubVar, (byte) 8));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof iub) {
                iub iubVar = (iub) obj;
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(iubVar.bot_id));
                wx5 K = wx5.K(this, view);
                K.l(R.drawable.msg_bot, rf6.M0(2131746239, null), new p11(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, rf6.M0(2131752855, null), new p11(this, iubVar, (byte) 23), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, rf6.M0(2131751685, null), new zv0(this, iubVar, b2, (byte) 17), false);
                K.m(R.drawable.msg_leave, new ic7(this, context, b2, iubVar, (byte) 23), rf6.M0(2131748641, null), !iubVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = pm.M(238.0f);
        byte b = 4;
        b72 b72Var = new b72(context, b);
        this.Y = b72Var;
        bwe.h(ave.c5, null, b72Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        vv4 vv4Var = new vv4(context, 1, 3);
        this.X = vv4Var;
        vv4Var.setImportantForAccessibility(4);
        lv4 lv4Var = this.X.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, g2i.d(ws7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(rf6.M0(2131752409, null), pm.X2(rf6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new o11((Object) this, (Object) context, (byte) 9));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = ws7.S3;
        long j = this.V;
        if (i != i3) {
            if (i == ws7.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
            qu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.S3);
        ws7.f(this.currentAccount).b(this, ws7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.S3);
        ws7.f(this.currentAccount).n(this, ws7.R3);
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // e65
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // e65
    public final gya t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
