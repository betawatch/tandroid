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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gh1 extends i45 implements fq7 {
    public final long V;
    public FrameLayout W;
    public bu4 X;
    public m62 Y;
    public zb Z;

    public gh1(long j) {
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
    public static void R0(Context context, int i, final zxc zxcVar, long j, ave aveVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        vf0 vf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (zxcVar == null || context == null) {
            return;
        }
        final ny0 g = s98.g(1, aveVar, context, false);
        long[] jArr2 = {j};
        w8d b2 = rd7.w1(i).b2(Long.valueOf(zxcVar.bot_id));
        LinearLayout j2 = s98.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, f2i.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        vf0 vf0Var2 = new vf0(context);
        vf0Var2.setRoundRadius(pm.M(30.0f));
        md0 md0Var = new md0((ave) null);
        md0Var.p(b2);
        vf0Var2.h(b2, md0Var);
        bai.a(vf0Var2);
        frameLayout2.addView(vf0Var2, f2i.e(60, 60, jq7.D1));
        if (xci.c(zxcVar.daily_revenue_per_user)) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pm.M(10.0f);
            int i2 = eve.b5;
            ShapeDrawable Z = eve.Z(M, eve.u0(i2, aveVar));
            bwe M2 = fwe.M(i2);
            frameLayout3.setBackground(Z);
            fwe.j(frameLayout3, Z, M2, null, aveVar);
            frameLayout3.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = pm.M(10.0f);
            int i3 = eve.dk;
            ShapeDrawable Z2 = eve.Z(M3, eve.u0(i3, aveVar));
            bwe M4 = fwe.M(i3);
            textView2.setBackground(Z2);
            fwe.j(textView2, Z2, M4, null, aveVar);
            textView2.setTypeface(pm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) oxa.Q0(zxcVar.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(oxa.d1(sb.toString(), 0.75f, new jm2[1]));
            frameLayout3.addView(textView2, f2i.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView m = vd4.m(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m.setScaleType(scaleType);
        m.setTranslationX(-pm.M(2.0825f));
        int i4 = eve.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(m, i4, aveVar, mode);
        frameLayout.addView(m, f2i.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, f2i.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        vf0 vf0Var3 = new vf0(context);
        vf0Var3.setRoundRadius(pm.M(30.0f));
        frameLayout4.addView(vf0Var3, f2i.e(60, 60, jq7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = pm.M(10.0f);
        int i5 = eve.b5;
        Drawable Z3 = eve.Z(M5, eve.u0(i5, aveVar));
        bwe M6 = fwe.M(i5);
        frameLayout5.setBackground(Z3);
        fwe.j(frameLayout5, Z3, M6, null, aveVar);
        frameLayout5.setPadding(pm.M(1.33f), pm.M(1.33f), pm.M(1.33f), pm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = pm.M(10.0f);
        int i6 = eve.xi;
        Drawable Z4 = eve.Z(M7, eve.u0(i6, aveVar));
        bwe M8 = fwe.M(i6);
        textView3.setBackground(Z4);
        fwe.j(textView3, Z4, M8, null, aveVar);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(pm.M(5.33f), 0, pm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(zxcVar.commission_permille)));
        jm2 jm2Var = new jm2(R.drawable.msg_link_1, 0);
        jm2Var.L = 0.65f;
        jm2Var.M = 0.65f;
        jm2Var.K = 0.7f;
        float M9 = pm.M(-2.0f);
        float M10 = pm.M(0.0f);
        jm2Var.r = M9;
        jm2Var.s = M10;
        spannableString.setSpan(jm2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, f2i.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, f2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = eve.A6;
        fwe.X(textView4, i7, aveVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(md6.M0(2131752431, null));
        textView4.setTypeface(pm.o());
        j2.addView(textView4, f2i.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = pm.M(28.0f);
        int i8 = eve.U6;
        ShapeDrawable Z5 = eve.Z(M11, eve.u0(i8, aveVar));
        bwe M12 = fwe.M(i8);
        linearLayout2.setBackground(Z5);
        fwe.j(linearLayout2, Z5, M12, null, aveVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        fwe.X(textView5, i7, aveVar);
        textView5.setText(md6.a0(null, null, 2131752430, pth.k(i, zxcVar.bot_id)));
        linearLayout2.addView(textView5, f2i.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = eve.l5;
        fwe.s(imageView, i9, aveVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, f2i.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, f2i.t(-2, 28, 1, 4, 0, 4, 0));
        bai.a(linearLayout2);
        TextView textView6 = new TextView(context);
        fwe.X(textView6, i7, aveVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        jq7.i(textView6);
        SpannableString spannableString2 = new SpannableString(oxa.Q0(zxcVar.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new wef(pm.o()), 0, spannableString2.length(), 33);
        textView6.setText(oxa.j1(false, md6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView i10 = dja.i(j2, textView6, f2i.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        fwe.X(i10, i7, aveVar);
        i10.setTextSize(1, 14.0f);
        i10.setGravity(17);
        jq7.i(i10);
        String r = hif.r(b2);
        String R0 = fc.R0(zxcVar.commission_permille);
        int i11 = zxcVar.duration_months;
        if (i11 <= 0) {
            G = md6.M0(2131752438, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = md6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                i10.setText(lw3.m(pm.X2(md6.a0(null, null, 2131752439, objArr)), i10.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(i10, f2i.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    fwe.X(textView7, i7, aveVar);
                    textView7.setTextSize(1, 14.0f);
                    s98.o(textView7, 17, null, 2131752423);
                    j2.addView(textView7, f2i.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = eve.Z(pm.M(28.0f), eve.u0(i8, aveVar));
                    bwe M13 = fwe.M(i8);
                    linearLayout3.setBackground(Z6);
                    fwe.j(linearLayout3, Z6, M13, null, aveVar);
                    int M14 = pm.M(28.0f);
                    int u0 = eve.u0(i8, aveVar);
                    int u02 = eve.u0(i8, aveVar);
                    int i12 = eve.c6;
                    int s = eve.s(u02, eve.u0(i12, aveVar));
                    km9 h0 = eve.h0(M14, M14, M14, M14, u0, s, s);
                    bwe M15 = fwe.M(i8);
                    bwe p = fwe.p(i8, i12);
                    linearLayout3.setBackground(h0);
                    fwe.j(linearLayout3, h0, M15, p, aveVar);
                    vf0 vf0Var4 = new vf0(context);
                    vf0Var4.setRoundRadius(pm.M(14.0f));
                    linearLayout3.addView(vf0Var4, f2i.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    fwe.X(textView8, i7, aveVar);
                    linearLayout3.addView(textView8, f2i.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    fwe.s(imageView2, i9, aveVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, f2i.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, f2i.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    vf0Var = vf0Var4;
                    textView = textView8;
                } else {
                    vf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                e61 e61Var = new e61(aveVar, context, true);
                e61Var.i(md6.M0(2131752445, null), false, true);
                j2.addView(e61Var, f2i.o(-1, 48));
                x76 x76Var = new x76(context, aveVar);
                x76Var.setText(pm.S2(md6.M0(2131752444, null), -1, 0, new wg1(context, (byte) 0), null));
                x76Var.setGravity(17);
                x76Var.setTextSize(1, 12.0f);
                fwe.X(x76Var, eve.v6, aveVar);
                fwe.G(x76Var, eve.Rc, aveVar);
                j2.addView(x76Var, f2i.t(-1, -2, 49, 14, 14, 14, 6));
                g.Q = j2;
                final byte b = 0;
                vf0Var2.setOnClickListener(new View.OnClickListener() { // from class: xg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        zxc zxcVar2 = zxcVar;
                        ny0 ny0Var = g;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ny0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(zxcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    ny0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", zxcVar2.bot_id);
                                    T2.presentFragment(new bh1(bundle, ny0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                e61Var.setOnClickListener(new yg1(e61Var, jArr, i, zxcVar, g, j, z, context, aveVar, b2));
                g.setOnDismissListener(new j5((byte) 6));
                h87 h87Var = new h87((Object) jArr, i, (Object) vf0Var3, (Object) vf0Var, (Object) textView, (byte) 7);
                h87Var.run();
                if (linearLayout != null) {
                    nu0.g(i).n();
                    nu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new bg(i, g, aveVar, linearLayout4, jArr, h87Var));
                }
                final byte b3 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: xg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        zxc zxcVar2 = zxcVar;
                        ny0 ny0Var = g;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ny0Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(zxcVar2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    ny0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", zxcVar2.bot_id);
                                    T2.presentFragment(new bh1(bundle, ny0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                g.G(i5);
                g.show();
            }
            G = md6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        i10.setText(lw3.m(pm.X2(md6.a0(null, null, 2131752439, objArr2)), i10.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(i10, f2i.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        e61 e61Var2 = new e61(aveVar, context, true);
        e61Var2.i(md6.M0(2131752445, null), false, true);
        j2.addView(e61Var2, f2i.o(-1, 48));
        x76 x76Var2 = new x76(context, aveVar);
        x76Var2.setText(pm.S2(md6.M0(2131752444, null), -1, 0, new wg1(context, (byte) 0), null));
        x76Var2.setGravity(17);
        x76Var2.setTextSize(1, 12.0f);
        fwe.X(x76Var2, eve.v6, aveVar);
        fwe.G(x76Var2, eve.Rc, aveVar);
        j2.addView(x76Var2, f2i.t(-1, -2, 49, 14, 14, 14, 6));
        g.Q = j2;
        final byte b4 = 0;
        vf0Var2.setOnClickListener(new View.OnClickListener() { // from class: xg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                zxc zxcVar2 = zxcVar;
                ny0 ny0Var = g;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ny0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(zxcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            ny0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", zxcVar2.bot_id);
                            T2.presentFragment(new bh1(bundle, ny0Var));
                            break;
                        }
                        break;
                }
            }
        });
        e61Var2.setOnClickListener(new yg1(e61Var2, jArr, i, zxcVar, g, j, z, context, aveVar, b2));
        g.setOnDismissListener(new j5((byte) 6));
        h87 h87Var2 = new h87((Object) jArr, i, (Object) vf0Var3, (Object) vf0Var, (Object) textView, (byte) 7);
        h87Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: xg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                zxc zxcVar2 = zxcVar;
                ny0 ny0Var = g;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ny0Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(zxcVar2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            ny0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", zxcVar2.bot_id);
                            T2.presentFragment(new bh1(bundle, ny0Var));
                            break;
                        }
                        break;
                }
            }
        });
        g.G(i5);
        g.show();
    }

    public static ny0 S0(Context context, int i, opb opbVar, long j, ave aveVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ny0 ny0Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        opb opbVar2;
        if (opbVar == null || context == null) {
            return null;
        }
        ny0 g = s98.g(1, aveVar, context, false);
        w8d b2 = rd7.w1(i).b2(Long.valueOf(opbVar.bot_id));
        LinearLayout j2 = s98.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = eve.I(pm.M(40.0f), eve.u0(opbVar.revoked ? eve.fk : eve.xi, aveVar));
        bwe M = fwe.M(opbVar.revoked ? eve.fk : eve.xi);
        view.setBackground(I);
        fwe.j(view, I, M, null, aveVar);
        frameLayout.addView(view, f2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(opbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(opbVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(opbVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, f2i.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (opbVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = pm.M(50.0f);
            int i5 = eve.b5;
            Drawable Z = eve.Z(M2, eve.u0(i5, aveVar));
            bwe M3 = fwe.M(i5);
            frameLayout2.setBackground(Z);
            fwe.j(frameLayout2, Z, M3, null, aveVar);
            frameLayout.addView(frameLayout2, f2i.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(pm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = eve.Z(pm.M(9.5f), eve.u0(opbVar.revoked ? eve.fk : eve.dk, aveVar));
            bwe M4 = fwe.M(opbVar.revoked ? eve.fk : eve.dk);
            textView.setBackground(Z2);
            fwe.j(textView, Z2, M4, null, aveVar);
            textView.setTextColor(-1);
            textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            jm2 jm2Var = new jm2(R.drawable.mini_reply_user, 0);
            jm2Var.L = 0.937f;
            jm2Var.M = 0.937f;
            float f = -pm.M(1.33f);
            float M5 = pm.M(1.0f);
            jm2Var.r = f;
            jm2Var.s = M5;
            jm2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(opbVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, f2i.d(-1, 19.0f, jq7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, f2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = eve.A6;
        fwe.X(textView2, i6, aveVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(md6.M0(2131752419, null));
        textView2.setTypeface(pm.o());
        j2.addView(textView2, f2i.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = pm.M(28.0f);
        int i7 = eve.U6;
        ShapeDrawable Z3 = eve.Z(M6, eve.u0(i7, aveVar));
        bwe M7 = fwe.M(i7);
        linearLayout3.setBackground(Z3);
        fwe.j(linearLayout3, Z3, M7, null, aveVar);
        vf0 vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(14.0f));
        md0 md0Var = new md0((ave) null);
        linearLayout3.addView(vf0Var, f2i.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        fwe.X(textView3, i6, aveVar);
        textView3.setText(pth.k(i, opbVar.bot_id));
        md0Var.p(b2);
        vf0Var.h(b2, md0Var);
        linearLayout3.addView(textView3, f2i.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = eve.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView2, i8, aveVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, f2i.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, f2i.t(-2, 28, 1, 4, 0, 4, 0));
        bai.a(linearLayout3);
        TextView textView4 = new TextView(context);
        fwe.X(textView4, i6, aveVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (opbVar.revoked) {
            textView4.setText(pm.X2(md6.M0(2131752421, null)));
            ny0Var = g;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = opbVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = hif.r(b2);
                int i10 = opbVar.duration_months;
                ny0Var = g;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = md6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = md6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = md6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                s98.p(null, null, 2131752422, objArr, textView4);
            } else {
                ny0Var = g;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = hif.r(b2);
                int i11 = opbVar.duration_months;
                if (i11 <= 0) {
                    G = md6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = md6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = md6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                s98.p(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, f2i.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (opbVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            fwe.X(textView5, i6, aveVar);
            textView5.setTextSize(1, 14.0f);
            s98.o(textView5, 17, null, 2131752423);
            j2.addView(textView5, f2i.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = eve.Z(pm.M(28.0f), eve.u0(i7, aveVar));
            bwe M8 = fwe.M(i7);
            linearLayout4.setBackground(Z4);
            fwe.j(linearLayout4, Z4, M8, null, aveVar);
            vf0 vf0Var2 = new vf0(context);
            vf0Var2.setRoundRadius(pm.M(14.0f));
            md0 md0Var2 = new md0((ave) null);
            linearLayout4.addView(vf0Var2, f2i.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            fwe.X(textView6, i6, aveVar);
            if (j >= 0) {
                w8d b22 = rd7.w1(i).b2(Long.valueOf(j));
                md0Var2.p(b22);
                vf0Var2.h(b22, md0Var2);
                textView6.setText(hif.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                md0Var2.o(O0);
                vf0Var2.h(O0, md0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, f2i.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            fwe.s(imageView3, i2, aveVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, f2i.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, f2i.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        fwe.X(textView7, i6, aveVar);
        int M9 = pm.M(8.0f);
        int i12 = i4;
        int u0 = eve.u0(i12, aveVar);
        int u02 = eve.u0(i12, aveVar);
        int i13 = eve.c6;
        int s = eve.s(u02, eve.u0(i13, aveVar));
        km9 h0 = eve.h0(M9, M9, M9, M9, u0, s, s);
        bwe M10 = fwe.M(i12);
        bwe p = fwe.p(i12, i13);
        textView7.setBackground(h0);
        fwe.j(textView7, h0, M10, p, aveVar);
        textView7.setPadding(pm.M(16.0f), pm.M(14.66f), pm.M(16.0f), pm.M(14.66f));
        String str = opbVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? opbVar.url : opbVar.url.substring(8));
        j2.addView(textView7, f2i.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        e61 e61Var = new e61(aveVar, context, true);
        if (opbVar.revoked) {
            e61Var.i(md6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new jm2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) md6.M0(2131752429, null));
            e61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(e61Var, f2i.o(-1, 48));
        x76 x76Var = new x76(context, aveVar);
        long j3 = opbVar.participants;
        x76Var.setText(j3 <= 0 ? md6.a0(null, null, 2131752427, hif.r(b2)) : md6.G((int) j3, "ChannelAffiliateProgramLinkOpened", hif.r(b2)));
        x76Var.setGravity(17);
        x76Var.setTextSize(1, 12.0f);
        fwe.X(x76Var, eve.v6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        j2.addView(x76Var, f2i.t(-1, -2, 49, 14, 12, 14, 2));
        ny0 ny0Var2 = ny0Var;
        ny0Var2.Q = j2;
        v97 v97Var = new v97(opbVar, ny0Var2, aveVar, b2, (byte) 24);
        if (!opbVar.revoked) {
            textView7.setOnClickListener(new x71(v97Var, b));
        }
        qg1 qg1Var = new qg1(opbVar, i, ny0Var2, context, j, aveVar, v97Var);
        ny0 ny0Var3 = ny0Var2;
        e61Var.setOnClickListener(qg1Var);
        ny0Var3.setOnDismissListener(new j5((byte) 6));
        if (linearLayout2 != null) {
            nu0.g(i).n();
            nu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener qg1Var2 = new qg1(i, ny0Var3, aveVar, linearLayout5, j, context, opbVar);
            ny0Var3 = ny0Var3;
            opbVar2 = opbVar;
            linearLayout5.setOnClickListener(qg1Var2);
        } else {
            opbVar2 = opbVar;
        }
        linearLayout.setOnClickListener(new mc1((Object) ny0Var3, (Object) opbVar2, (byte) 1));
        ny0Var3.G(eve.b5);
        e T = LaunchActivity.T();
        if (!pm.S1() && T != null && !pm.w1(T)) {
            ny0Var3.U(T);
        }
        ny0Var3.show();
        return ny0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, jgf jgfVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) w0(getParentActivity());
        zef zefVar = new zef(-2);
        zefVar.c = wbVar;
        arrayList.add(zefVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, md6.M0(2131752450, null), md6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, md6.M0(2131752448, null), md6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, md6.M0(2131752446, null), md6.M0(2131752447, null)));
        arrayList.add(zef.D(1, null));
        nu0 g = nu0.g(this.currentAccount);
        long j = this.V;
        ku0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(zef.v(md6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                opb opbVar = (opb) arrayList2.get(i);
                int i2 = ch1.b;
                zef M = zef.M(ch1.class);
                M.H = opbVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(zef.p(29));
                arrayList.add(zef.p(29));
                arrayList.add(zef.p(29));
            }
            arrayList.add(zef.D(2, null));
        }
        lu0 e = nu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = md6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) md6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(md6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(md6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(md6.M0(2131752415, null).concat("v"));
                }
                int i4 = eh1.b;
                zef M2 = zef.M(eh1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = ch1.b;
                    zef M3 = zef.M(ch1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(zef.p(29));
                    arrayList.add(zef.p(29));
                    arrayList.add(zef.p(29));
                }
                arrayList.add(zef.D(3, null));
            }
            jm2 jm2Var = new jm2(R.drawable.arrow_more, 0);
            jm2Var.f = true;
            jm2Var.L = 0.6f;
            jm2Var.M = 0.6f;
            spannableString.setSpan(jm2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ah1(this, i3, nu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = eh1.b;
            zef M22 = zef.M(eh1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(zef.p(29));
            arrayList.add(zef.p(29));
            arrayList.add(zef.p(29));
            arrayList.add(zef.D(3, null));
        }
        arrayList.add(zef.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof zxc) {
                R0(context, this.currentAccount, (zxc) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof opb) {
                S0(context, this.currentAccount, (opb) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, bf bfVar) {
        if (tLObject instanceof hqd) {
            hqd hqdVar = (hqd) tLObject;
            nu0 g = nu0.g(this.currentAccount);
            long j = this.V;
            ku0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            rd7.w1(i).o4(hqdVar.users, false);
            for (int i2 = 0; i2 < hqdVar.connected_bots.size(); i2++) {
                opb opbVar = hqdVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((opb) arrayList.get(i3)).bot_id != opbVar.bot_id) {
                        i3++;
                    } else if (opbVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, opbVar);
                    }
                }
            }
            jq7.f(i).k(jq7.S3, Long.valueOf(d.b));
            d.a();
            lu0 e = nu0.g(this.currentAccount).e(j);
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

    public final void O0(opb opbVar) {
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.r(200L);
        ohe oheVar = new ohe();
        oheVar.link = opbVar.url;
        oheVar.peer = rd7.w1(this.currentAccount).n1(this.V);
        oheVar.revoked = true;
        getConnectionsManager().sendRequest(oheVar, new ym(this, bfVar, (byte) 10));
    }

    public final void P0(Context context, w8d w8dVar, opb opbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = md6.M0(2131748643, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.a0(null, null, 2131748642, hif.r(w8dVar)));
        alertDialog$Builder.j(md6.M0(2131748641, null), new j11((Object) this, (Object) opbVar, (byte) 8));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof opb) {
                opb opbVar = (opb) obj;
                w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(opbVar.bot_id));
                uv5 K = uv5.K(this, view);
                K.l(R.drawable.msg_bot, md6.M0(2131746239, null), new k11(this, b2, (byte) 24), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, md6.M0(2131752855, null), new k11(this, opbVar, (byte) 23), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, md6.M0(2131751685, null), new vv0(this, opbVar, b2, (byte) 17), false);
                K.m(R.drawable.msg_leave, new v97(this, context, b2, opbVar, (byte) 23), md6.M0(2131748641, null), !opbVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = pm.M(238.0f);
        byte b = 4;
        m62 m62Var = new m62(context, b);
        this.Y = m62Var;
        fwe.h(eve.c5, null, m62Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        bu4 bu4Var = new bu4(context, 1, 3);
        this.X = bu4Var;
        bu4Var.setImportantForAccessibility(4);
        rt4 rt4Var = this.X.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, f2i.d(jq7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(md6.M0(2131752409, null), pm.X2(md6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new j11((Object) this, (Object) context, (byte) 9));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.c.setItemAnimator(wb3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = jq7.S3;
        long j = this.V;
        if (i != i3) {
            if (i == jq7.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
            nu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.S3);
        jq7.f(this.currentAccount).b(this, jq7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.S3);
        jq7.f(this.currentAccount).n(this, jq7.R3);
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bu4 bu4Var = this.X;
        if (bu4Var != null) {
            bu4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bu4 bu4Var = this.X;
        if (bu4Var != null) {
            bu4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // i45
    public final d89 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // i45
    public final ita u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
