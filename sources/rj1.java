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
import org.telegram.tlgen.TLMethod_payments_editConnectedStarRefBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rj1 extends hd5 implements f38 {
    public final long V;
    public FrameLayout W;
    public q25 X;
    public na2 Y;
    public zb Z;

    public rj1(long j) {
        this.V = j;
        this.Q = true;
        this.P = cn.M(60.0f);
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
    public static void R0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, h8c h8cVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        yg0 yg0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final i01 h = dg9.h(1, h8cVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, mgf.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var2 = new yg0(context);
        yg0Var2.setRoundRadius(cn.M(30.0f));
        le0 le0Var = new le0((h8c) null);
        le0Var.q(a2);
        yg0Var2.g(a2, le0Var);
        anf.a(yg0Var2);
        frameLayout2.addView(yg0Var2, mgf.e(60, 60, j38.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = cn.M(10.0f);
            int i2 = l8c.b5;
            ShapeDrawable Z = l8c.Z(M, l8c.u0(i2, h8cVar));
            j9c M2 = n9c.M(i2);
            frameLayout3.setBackground(Z);
            n9c.j(frameLayout3, Z, M2, null, h8cVar);
            frameLayout3.setPadding(cn.M(1.33f), cn.M(1.33f), cn.M(1.33f), cn.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = cn.M(10.0f);
            int i3 = l8c.dk;
            ShapeDrawable Z2 = l8c.Z(M3, l8c.u0(i3, h8cVar));
            j9c M4 = n9c.M(i3);
            textView2.setBackground(Z2);
            n9c.j(textView2, Z2, M4, null, h8cVar);
            textView2.setTypeface(cn.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(cn.M(5.33f), 0, cn.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) djb.Q0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(djb.c1(sb.toString(), 0.75f, new pr2[1]));
            frameLayout3.addView(textView2, mgf.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = rl4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-cn.M(2.0825f));
        int i4 = l8c.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(l, i4, h8cVar, mode);
        frameLayout.addView(l, mgf.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, mgf.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        yg0 yg0Var3 = new yg0(context);
        yg0Var3.setRoundRadius(cn.M(30.0f));
        frameLayout4.addView(yg0Var3, mgf.e(60, 60, j38.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = cn.M(10.0f);
        int i5 = l8c.b5;
        Drawable Z3 = l8c.Z(M5, l8c.u0(i5, h8cVar));
        j9c M6 = n9c.M(i5);
        frameLayout5.setBackground(Z3);
        n9c.j(frameLayout5, Z3, M6, null, h8cVar);
        frameLayout5.setPadding(cn.M(1.33f), cn.M(1.33f), cn.M(1.33f), cn.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = cn.M(10.0f);
        int i6 = l8c.xi;
        Drawable Z4 = l8c.Z(M7, l8c.u0(i6, h8cVar));
        j9c M8 = n9c.M(i6);
        textView3.setBackground(Z4);
        n9c.j(textView3, Z4, M8, null, h8cVar);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(cn.M(5.33f), 0, cn.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(starrefprogram.commission_permille)));
        pr2 pr2Var = new pr2(R.drawable.msg_link_1, 0);
        pr2Var.L = 0.65f;
        pr2Var.M = 0.65f;
        pr2Var.K = 0.7f;
        float M9 = cn.M(-2.0f);
        float M10 = cn.M(0.0f);
        pr2Var.r = M9;
        pr2Var.s = M10;
        spannableString.setSpan(pr2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, mgf.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = l8c.A6;
        n9c.X(textView4, i7, h8cVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(xo6.M0(2131752431, null));
        textView4.setTypeface(cn.o());
        j2.addView(textView4, mgf.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = cn.M(28.0f);
        int i8 = l8c.U6;
        ShapeDrawable Z5 = l8c.Z(M11, l8c.u0(i8, h8cVar));
        j9c M12 = n9c.M(i8);
        linearLayout2.setBackground(Z5);
        n9c.j(linearLayout2, Z5, M12, null, h8cVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        n9c.X(textView5, i7, h8cVar);
        textView5.setText(xo6.a0(null, null, 2131752430, km3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, mgf.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = l8c.l5;
        n9c.s(imageView, i9, h8cVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, mgf.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, mgf.t(-2, 28, 1, 4, 0, 4, 0));
        anf.a(linearLayout2);
        TextView textView6 = new TextView(context);
        n9c.X(textView6, i7, h8cVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        j38.i(textView6);
        SpannableString spannableString2 = new SpannableString(djb.Q0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new etc(cn.o()), 0, spannableString2.length(), 33);
        textView6.setText(djb.j1(false, xo6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = dg9.l(j2, textView6, mgf.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        n9c.X(l2, i7, h8cVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        j38.i(l2);
        String r = uwc.r(a2);
        String R0 = fc.R0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = xo6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = xo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(u24.m(cn.W2(xo6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, mgf.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    n9c.X(textView7, i7, h8cVar);
                    textView7.setTextSize(1, 14.0f);
                    dg9.q(textView7, 17, null, 2131752423);
                    j2.addView(textView7, mgf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = l8c.Z(cn.M(28.0f), l8c.u0(i8, h8cVar));
                    j9c M13 = n9c.M(i8);
                    linearLayout3.setBackground(Z6);
                    n9c.j(linearLayout3, Z6, M13, null, h8cVar);
                    int M14 = cn.M(28.0f);
                    int u0 = l8c.u0(i8, h8cVar);
                    int u02 = l8c.u0(i8, h8cVar);
                    int i11 = l8c.c6;
                    int s = l8c.s(u02, l8c.u0(i11, h8cVar));
                    l4a h0 = l8c.h0(M14, M14, M14, M14, u0, s, s);
                    j9c M15 = n9c.M(i8);
                    j9c p = n9c.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    n9c.j(linearLayout3, h0, M15, p, h8cVar);
                    yg0 yg0Var4 = new yg0(context);
                    yg0Var4.setRoundRadius(cn.M(14.0f));
                    linearLayout3.addView(yg0Var4, mgf.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    n9c.X(textView8, i7, h8cVar);
                    linearLayout3.addView(textView8, mgf.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    n9c.s(imageView2, i9, h8cVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, mgf.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, mgf.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    yg0Var = yg0Var4;
                    textView = textView8;
                } else {
                    yg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                f81 f81Var = new f81(h8cVar, context, true);
                f81Var.i(xo6.M0(2131752445, null), false, true);
                j2.addView(f81Var, mgf.o(-1, 48));
                vj6 vj6Var = new vj6(context, h8cVar);
                vj6Var.setText(cn.R2(xo6.M0(2131752444, null), -1, 0, new bj1(context, (byte) 0), null));
                vj6Var.setGravity(17);
                vj6Var.setTextSize(1, 12.0f);
                n9c.X(vj6Var, l8c.v6, h8cVar);
                n9c.G(vj6Var, l8c.Rc, h8cVar);
                j2.addView(vj6Var, mgf.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 0;
                yg0Var2.setOnClickListener(new View.OnClickListener() { // from class: cj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        i01 i01Var = h;
                        switch (b2) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    i01Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    i01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new mj1(bundle, i01Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                f81Var.setOnClickListener(new dj1(f81Var, jArr, i, starrefprogram, h, j, z, context, h8cVar, a2));
                h.setOnDismissListener(new h5((byte) 6));
                fl7 fl7Var = new fl7((Object) jArr, i, (Object) yg0Var3, (Object) yg0Var, (Object) textView, (byte) 7);
                fl7Var.run();
                if (linearLayout != null) {
                    gw0.g(i).n();
                    gw0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new xf(i, h, h8cVar, linearLayout4, jArr, fl7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: cj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        i01 i01Var = h;
                        switch (b22) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    i01Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    i01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new mj1(bundle, i01Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.H(i5);
                h.show();
            }
            G = xo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(u24.m(cn.W2(xo6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, mgf.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        f81 f81Var2 = new f81(h8cVar, context, true);
        f81Var2.i(xo6.M0(2131752445, null), false, true);
        j2.addView(f81Var2, mgf.o(-1, 48));
        vj6 vj6Var2 = new vj6(context, h8cVar);
        vj6Var2.setText(cn.R2(xo6.M0(2131752444, null), -1, 0, new bj1(context, (byte) 0), null));
        vj6Var2.setGravity(17);
        vj6Var2.setTextSize(1, 12.0f);
        n9c.X(vj6Var2, l8c.v6, h8cVar);
        n9c.G(vj6Var2, l8c.Rc, h8cVar);
        j2.addView(vj6Var2, mgf.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b3 = 0;
        yg0Var2.setOnClickListener(new View.OnClickListener() { // from class: cj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                i01 i01Var = h;
                switch (b22) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            i01Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            i01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new mj1(bundle, i01Var));
                            break;
                        }
                        break;
                }
            }
        });
        f81Var2.setOnClickListener(new dj1(f81Var2, jArr, i, starrefprogram, h, j, z, context, h8cVar, a2));
        h.setOnDismissListener(new h5((byte) 6));
        fl7 fl7Var2 = new fl7((Object) jArr, i, (Object) yg0Var3, (Object) yg0Var, (Object) textView, (byte) 7);
        fl7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: cj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                i01 i01Var = h;
                switch (b222) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            i01Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            i01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new mj1(bundle, i01Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.H(i5);
        h.show();
    }

    public static i01 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, h8c h8cVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        i01 i01Var;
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
        i01 h = dg9.h(1, h8cVar, context, false);
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = l8c.I(cn.M(40.0f), l8c.u0(connectedbotstarref.revoked ? l8c.fk : l8c.xi, h8cVar));
        j9c M = n9c.M(connectedbotstarref.revoked ? l8c.fk : l8c.xi);
        view.setBackground(I);
        n9c.j(view, I, M, null, h8cVar);
        frameLayout.addView(view, mgf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, mgf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = cn.M(50.0f);
            int i5 = l8c.b5;
            Drawable Z = l8c.Z(M2, l8c.u0(i5, h8cVar));
            j9c M3 = n9c.M(i5);
            frameLayout2.setBackground(Z);
            n9c.j(frameLayout2, Z, M3, null, h8cVar);
            frameLayout.addView(frameLayout2, mgf.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = l8c.Z(cn.M(9.5f), l8c.u0(connectedbotstarref.revoked ? l8c.fk : l8c.dk, h8cVar));
            j9c M4 = n9c.M(connectedbotstarref.revoked ? l8c.fk : l8c.dk);
            textView.setBackground(Z2);
            n9c.j(textView, Z2, M4, null, h8cVar);
            textView.setTextColor(-1);
            textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            pr2 pr2Var = new pr2(R.drawable.mini_reply_user, 0);
            pr2Var.L = 0.937f;
            pr2Var.M = 0.937f;
            float f = -cn.M(1.33f);
            float M5 = cn.M(1.0f);
            pr2Var.r = f;
            pr2Var.s = M5;
            pr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, mgf.d(-1, 19.0f, j38.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, mgf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = l8c.A6;
        n9c.X(textView2, i6, h8cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131752419, null));
        textView2.setTypeface(cn.o());
        j2.addView(textView2, mgf.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = cn.M(28.0f);
        int i7 = l8c.U6;
        ShapeDrawable Z3 = l8c.Z(M6, l8c.u0(i7, h8cVar));
        j9c M7 = n9c.M(i7);
        linearLayout3.setBackground(Z3);
        n9c.j(linearLayout3, Z3, M7, null, h8cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(14.0f));
        le0 le0Var = new le0((h8c) null);
        linearLayout3.addView(yg0Var, mgf.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        n9c.X(textView3, i6, h8cVar);
        textView3.setText(km3.k(i, connectedbotstarref.bot_id));
        le0Var.q(a2);
        yg0Var.g(a2, le0Var);
        linearLayout3.addView(textView3, mgf.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = l8c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView2, i8, h8cVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, mgf.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, mgf.t(-2, 28, 1, 4, 0, 4, 0));
        anf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        n9c.X(textView4, i6, h8cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cn.W2(xo6.M0(2131752421, null)));
            i01Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = uwc.r(a2);
                int i10 = connectedbotstarref.duration_months;
                i01Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = xo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = xo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = xo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                dg9.r(null, null, 2131752422, objArr, textView4);
            } else {
                i01Var = h;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = uwc.r(a2);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = xo6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = xo6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = xo6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dg9.r(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, mgf.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            n9c.X(textView5, i6, h8cVar);
            textView5.setTextSize(1, 14.0f);
            dg9.q(textView5, 17, null, 2131752423);
            j2.addView(textView5, mgf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = l8c.Z(cn.M(28.0f), l8c.u0(i7, h8cVar));
            j9c M8 = n9c.M(i7);
            linearLayout4.setBackground(Z4);
            n9c.j(linearLayout4, Z4, M8, null, h8cVar);
            yg0 yg0Var2 = new yg0(context);
            yg0Var2.setRoundRadius(cn.M(14.0f));
            le0 le0Var2 = new le0((h8c) null);
            linearLayout4.addView(yg0Var2, mgf.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            n9c.X(textView6, i6, h8cVar);
            if (j >= 0) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(j));
                le0Var2.q(a22);
                yg0Var2.g(a22, le0Var2);
                textView6.setText(uwc.r(a22));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                le0Var2.p(N0);
                yg0Var2.g(N0, le0Var2);
                textView6.setText(N0 == null ? "" : N0.title);
            }
            linearLayout4.addView(textView6, mgf.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            n9c.s(imageView3, i2, h8cVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, mgf.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, mgf.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        n9c.X(textView7, i6, h8cVar);
        int M9 = cn.M(8.0f);
        int i12 = i4;
        int u0 = l8c.u0(i12, h8cVar);
        int u02 = l8c.u0(i12, h8cVar);
        int i13 = l8c.c6;
        int s = l8c.s(u02, l8c.u0(i13, h8cVar));
        l4a h0 = l8c.h0(M9, M9, M9, M9, u0, s, s);
        j9c M10 = n9c.M(i12);
        j9c p = n9c.p(i12, i13);
        textView7.setBackground(h0);
        n9c.j(textView7, h0, M10, p, h8cVar);
        textView7.setPadding(cn.M(16.0f), cn.M(14.66f), cn.M(16.0f), cn.M(14.66f));
        String str = connectedbotstarref.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, mgf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        f81 f81Var = new f81(h8cVar, context, true);
        if (connectedbotstarref.revoked) {
            f81Var.i(xo6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new pr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131752429, null));
            f81Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(f81Var, mgf.o(-1, 48));
        vj6 vj6Var = new vj6(context, h8cVar);
        long j3 = connectedbotstarref.participants;
        vj6Var.setText(j3 <= 0 ? xo6.a0(null, null, 2131752427, uwc.r(a2)) : xo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", uwc.r(a2)));
        vj6Var.setGravity(17);
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.v6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        j2.addView(vj6Var, mgf.t(-1, -2, 49, 14, 12, 14, 2));
        i01 i01Var2 = i01Var;
        i01Var2.Q = j2;
        om7 om7Var = new om7(connectedbotstarref, i01Var2, h8cVar, a2, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new z91(om7Var, b));
        }
        jj1 jj1Var = new jj1(connectedbotstarref, i, i01Var2, context, j, h8cVar, om7Var);
        i01 i01Var3 = i01Var2;
        f81Var.setOnClickListener(jj1Var);
        i01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            gw0.g(i).n();
            gw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener jj1Var2 = new jj1(i, i01Var3, h8cVar, linearLayout5, j, context, connectedbotstarref);
            i01Var3 = i01Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(jj1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new ve1((Object) i01Var3, (Object) connectedbotstarref2, (byte) 1));
        i01Var3.H(l8c.b5);
        e T = LaunchActivity.T();
        if (!cn.S1() && T != null && !cn.w1(T)) {
            i01Var3.U(T);
        }
        i01Var3.show();
        return i01Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, suc sucVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) w0(getParentActivity());
        htc htcVar = new htc(-2);
        htcVar.c = wbVar;
        arrayList.add(htcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, xo6.M0(2131752450, null), xo6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, xo6.M0(2131752448, null), xo6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, xo6.M0(2131752446, null), xo6.M0(2131752447, null)));
        arrayList.add(htc.D(1, null));
        gw0 g = gw0.g(this.currentAccount);
        long j = this.V;
        dw0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(htc.v(xo6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = nj1.b;
                htc M = htc.M(nj1.class);
                M.H = connectedbotstarref;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(htc.p(29));
                arrayList.add(htc.p(29));
                arrayList.add(htc.p(29));
            }
            arrayList.add(htc.D(2, null));
        }
        ew0 e = gw0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = xo6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xo6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(xo6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(xo6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(xo6.M0(2131752415, null).concat("v"));
                }
                int i4 = pj1.b;
                htc M2 = htc.M(pj1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = nj1.b;
                    htc M3 = htc.M(nj1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(htc.p(29));
                    arrayList.add(htc.p(29));
                    arrayList.add(htc.p(29));
                }
                arrayList.add(htc.D(3, null));
            }
            pr2 pr2Var = new pr2(R.drawable.arrow_more, 0);
            pr2Var.f = true;
            pr2Var.L = 0.6f;
            pr2Var.M = 0.6f;
            spannableString.setSpan(pr2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new lj1(this, i3, gw0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = pj1.b;
            htc M22 = htc.M(pj1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(htc.p(29));
            arrayList.add(htc.p(29));
            arrayList.add(htc.p(29));
            arrayList.add(htc.D(3, null));
        }
        arrayList.add(htc.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                R0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                S0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, ef efVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            gw0 g = gw0.g(this.currentAccount);
            long j = this.V;
            dw0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            pq7.v1(i).o4(connectedstarrefbots.users, false);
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
            j38.f(i).k(j38.S3, Long.valueOf(d.b));
            d.a();
            ew0 e = gw0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        efVar.dismiss();
    }

    public final void O0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ef efVar = new ef(3, null, getParentActivity());
        efVar.r(200L);
        TLMethod_payments_editConnectedStarRefBot tLMethod_payments_editConnectedStarRefBot = new TLMethod_payments_editConnectedStarRefBot();
        tLMethod_payments_editConnectedStarRefBot.link = connectedbotstarref.url;
        tLMethod_payments_editConnectedStarRefBot.peer = pq7.v1(this.currentAccount).m1(this.V);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new ln(this, efVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = xo6.M0(2131748643, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0(null, null, 2131748642, uwc.r(user)));
        alertDialog$Builder.j(xo6.M0(2131748641, null), new g31((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(connectedbotstarref.bot_id));
                g76 K = g76.K(this, view);
                K.l(R.drawable.msg_bot, xo6.M0(2131746269, null), new h31(this, a2, (byte) 23), a2.bot_has_main_app);
                K.l(R.drawable.msg_bot, xo6.M0(2131752855, null), new h31(this, connectedbotstarref, (byte) 24), !a2.bot_has_main_app);
                K.b(R.drawable.msg_link2, xo6.M0(2131751685, null), new ky0(this, connectedbotstarref, a2, (byte) 16), false);
                K.m(R.drawable.msg_leave, new om7(this, context, a2, connectedbotstarref, (byte) 23), xo6.M0(2131748641, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = cn.M(238.0f);
        byte b = 4;
        na2 na2Var = new na2(context, b);
        this.Y = na2Var;
        n9c.h(l8c.c5, null, na2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        q25 q25Var = new q25(context, 1, 3);
        this.X = q25Var;
        q25Var.setImportantForAccessibility(4);
        g25 g25Var = this.X.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, mgf.d(j38.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(xo6.M0(2131752409, null), cn.W2(xo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new g31((Object) this, (Object) context, (byte) 8));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = j38.S3;
        long j = this.V;
        if (i != i3) {
            if (i == j38.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
            gw0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.S3);
        j38.f(this.currentAccount).b(this, j38.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.S3);
        j38.f(this.currentAccount).n(this, j38.R3);
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // hd5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // hd5
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // hd5
    public final teb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
