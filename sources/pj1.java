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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class pj1 extends ed5 implements r28 {
    public final long V;
    public FrameLayout W;
    public o25 X;
    public la2 Y;
    public zb Z;

    public pj1(long j) {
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
    public static void R0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, z6c z6cVar, boolean z) {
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
        final h01 h = hd9.h(1, z6cVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, eff.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var2 = new yg0(context);
        yg0Var2.setRoundRadius(cn.M(30.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.q(b2);
        yg0Var2.g(b2, le0Var);
        slf.a(yg0Var2);
        frameLayout2.addView(yg0Var2, eff.e(60, 60, v28.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = cn.M(10.0f);
            int i2 = d7c.b5;
            ShapeDrawable Z = d7c.Z(M, d7c.u0(i2, z6cVar));
            b8c M2 = f8c.M(i2);
            frameLayout3.setBackground(Z);
            f8c.j(frameLayout3, Z, M2, null, z6cVar);
            frameLayout3.setPadding(cn.M(1.33f), cn.M(1.33f), cn.M(1.33f), cn.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = cn.M(10.0f);
            int i3 = d7c.dk;
            ShapeDrawable Z2 = d7c.Z(M3, d7c.u0(i3, z6cVar));
            b8c M4 = f8c.M(i3);
            textView2.setBackground(Z2);
            f8c.j(textView2, Z2, M4, null, z6cVar);
            textView2.setTypeface(cn.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(cn.M(5.33f), 0, cn.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) eib.Q0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(eib.c1(sb.toString(), 0.75f, new nr2[1]));
            frameLayout3.addView(textView2, eff.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = pl4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-cn.M(2.0825f));
        int i4 = d7c.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(l, i4, z6cVar, mode);
        frameLayout.addView(l, eff.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, eff.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        yg0 yg0Var3 = new yg0(context);
        yg0Var3.setRoundRadius(cn.M(30.0f));
        frameLayout4.addView(yg0Var3, eff.e(60, 60, v28.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = cn.M(10.0f);
        int i5 = d7c.b5;
        Drawable Z3 = d7c.Z(M5, d7c.u0(i5, z6cVar));
        b8c M6 = f8c.M(i5);
        frameLayout5.setBackground(Z3);
        f8c.j(frameLayout5, Z3, M6, null, z6cVar);
        frameLayout5.setPadding(cn.M(1.33f), cn.M(1.33f), cn.M(1.33f), cn.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = cn.M(10.0f);
        int i6 = d7c.xi;
        Drawable Z4 = d7c.Z(M7, d7c.u0(i6, z6cVar));
        b8c M8 = f8c.M(i6);
        textView3.setBackground(Z4);
        f8c.j(textView3, Z4, M8, null, z6cVar);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(cn.M(5.33f), 0, cn.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(starrefprogram.commission_permille)));
        nr2 nr2Var = new nr2(R.drawable.msg_link_1, 0);
        nr2Var.L = 0.65f;
        nr2Var.M = 0.65f;
        nr2Var.K = 0.7f;
        float M9 = cn.M(-2.0f);
        float M10 = cn.M(0.0f);
        nr2Var.r = M9;
        nr2Var.s = M10;
        spannableString.setSpan(nr2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, eff.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, eff.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = d7c.A6;
        f8c.X(textView4, i7, z6cVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(uo6.M0(2131752431, null));
        textView4.setTypeface(cn.o());
        j2.addView(textView4, eff.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = cn.M(28.0f);
        int i8 = d7c.U6;
        ShapeDrawable Z5 = d7c.Z(M11, d7c.u0(i8, z6cVar));
        b8c M12 = f8c.M(i8);
        linearLayout2.setBackground(Z5);
        f8c.j(linearLayout2, Z5, M12, null, z6cVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        f8c.X(textView5, i7, z6cVar);
        textView5.setText(uo6.a0(null, null, 2131752430, im3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, eff.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = d7c.l5;
        f8c.s(imageView, i9, z6cVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, eff.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, eff.t(-2, 28, 1, 4, 0, 4, 0));
        slf.a(linearLayout2);
        TextView textView6 = new TextView(context);
        f8c.X(textView6, i7, z6cVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        v28.i(textView6);
        SpannableString spannableString2 = new SpannableString(eib.Q0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new vrc(cn.o()), 0, spannableString2.length(), 33);
        textView6.setText(eib.j1(false, uo6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = hd9.l(j2, textView6, eff.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        f8c.X(l2, i7, z6cVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        v28.i(l2);
        String r = lvc.r(b2);
        String R0 = fc.R0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = uo6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = uo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(s24.m(cn.W2(uo6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, eff.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    f8c.X(textView7, i7, z6cVar);
                    textView7.setTextSize(1, 14.0f);
                    hd9.p(textView7, 17, null, 2131752423);
                    j2.addView(textView7, eff.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = d7c.Z(cn.M(28.0f), d7c.u0(i8, z6cVar));
                    b8c M13 = f8c.M(i8);
                    linearLayout3.setBackground(Z6);
                    f8c.j(linearLayout3, Z6, M13, null, z6cVar);
                    int M14 = cn.M(28.0f);
                    int u0 = d7c.u0(i8, z6cVar);
                    int u02 = d7c.u0(i8, z6cVar);
                    int i11 = d7c.c6;
                    int s = d7c.s(u02, d7c.u0(i11, z6cVar));
                    k3a h0 = d7c.h0(M14, M14, M14, M14, u0, s, s);
                    b8c M15 = f8c.M(i8);
                    b8c p = f8c.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    f8c.j(linearLayout3, h0, M15, p, z6cVar);
                    yg0 yg0Var4 = new yg0(context);
                    yg0Var4.setRoundRadius(cn.M(14.0f));
                    linearLayout3.addView(yg0Var4, eff.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    f8c.X(textView8, i7, z6cVar);
                    linearLayout3.addView(textView8, eff.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    f8c.s(imageView2, i9, z6cVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, eff.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, eff.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    yg0Var = yg0Var4;
                    textView = textView8;
                } else {
                    yg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                d81 d81Var = new d81(z6cVar, context, true);
                d81Var.i(uo6.M0(2131752445, null), false, true);
                j2.addView(d81Var, eff.o(-1, 48));
                tj6 tj6Var = new tj6(context, z6cVar);
                tj6Var.setText(cn.R2(uo6.M0(2131752444, null), -1, 0, new zi1(context, (byte) 0), null));
                tj6Var.setGravity(17);
                tj6Var.setTextSize(1, 12.0f);
                f8c.X(tj6Var, d7c.v6, z6cVar);
                f8c.G(tj6Var, d7c.Rc, z6cVar);
                j2.addView(tj6Var, eff.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 0;
                yg0Var2.setOnClickListener(new View.OnClickListener() { // from class: aj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        h01 h01Var = h;
                        switch (b3) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    h01Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    h01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new kj1(bundle, h01Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                d81Var.setOnClickListener(new bj1(d81Var, jArr, i, starrefprogram, h, j, z, context, z6cVar, b2));
                h.setOnDismissListener(new h5((byte) 6));
                pk7 pk7Var = new pk7((Object) jArr, i, (Object) yg0Var3, (Object) yg0Var, (Object) textView, (byte) 7);
                pk7Var.run();
                if (linearLayout != null) {
                    fw0.g(i).n();
                    fw0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new xf(i, h, z6cVar, linearLayout4, jArr, pk7Var));
                }
                final byte b3 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: aj1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        h01 h01Var = h;
                        switch (b32) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    h01Var.dismiss();
                                    T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    h01Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new kj1(bundle, h01Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.H(i5);
                h.show();
            }
            G = uo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(s24.m(cn.W2(uo6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, eff.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        d81 d81Var2 = new d81(z6cVar, context, true);
        d81Var2.i(uo6.M0(2131752445, null), false, true);
        j2.addView(d81Var2, eff.o(-1, 48));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        tj6Var2.setText(cn.R2(uo6.M0(2131752444, null), -1, 0, new zi1(context, (byte) 0), null));
        tj6Var2.setGravity(17);
        tj6Var2.setTextSize(1, 12.0f);
        f8c.X(tj6Var2, d7c.v6, z6cVar);
        f8c.G(tj6Var2, d7c.Rc, z6cVar);
        j2.addView(tj6Var2, eff.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b4 = 0;
        yg0Var2.setOnClickListener(new View.OnClickListener() { // from class: aj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                h01 h01Var = h;
                switch (b32) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            h01Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            h01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new kj1(bundle, h01Var));
                            break;
                        }
                        break;
                }
            }
        });
        d81Var2.setOnClickListener(new bj1(d81Var2, jArr, i, starrefprogram, h, j, z, context, z6cVar, b2));
        h.setOnDismissListener(new h5((byte) 6));
        pk7 pk7Var2 = new pk7((Object) jArr, i, (Object) yg0Var3, (Object) yg0Var, (Object) textView, (byte) 7);
        pk7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: aj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b322 = b32;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                h01 h01Var = h;
                switch (b322) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            h01Var.dismiss();
                            T.presentFragment(ProfileActivity.m3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            h01Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new kj1(bundle, h01Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.H(i5);
        h.show();
    }

    public static h01 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, z6c z6cVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        h01 h01Var;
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
        h01 h = hd9.h(1, z6cVar, context, false);
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = d7c.I(cn.M(40.0f), d7c.u0(connectedbotstarref.revoked ? d7c.fk : d7c.xi, z6cVar));
        b8c M = f8c.M(connectedbotstarref.revoked ? d7c.fk : d7c.xi);
        view.setBackground(I);
        f8c.j(view, I, M, null, z6cVar);
        frameLayout.addView(view, eff.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, eff.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = cn.M(50.0f);
            int i5 = d7c.b5;
            Drawable Z = d7c.Z(M2, d7c.u0(i5, z6cVar));
            b8c M3 = f8c.M(i5);
            frameLayout2.setBackground(Z);
            f8c.j(frameLayout2, Z, M3, null, z6cVar);
            frameLayout.addView(frameLayout2, eff.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = d7c.Z(cn.M(9.5f), d7c.u0(connectedbotstarref.revoked ? d7c.fk : d7c.dk, z6cVar));
            b8c M4 = f8c.M(connectedbotstarref.revoked ? d7c.fk : d7c.dk);
            textView.setBackground(Z2);
            f8c.j(textView, Z2, M4, null, z6cVar);
            textView.setTextColor(-1);
            textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            nr2 nr2Var = new nr2(R.drawable.mini_reply_user, 0);
            nr2Var.L = 0.937f;
            nr2Var.M = 0.937f;
            float f = -cn.M(1.33f);
            float M5 = cn.M(1.0f);
            nr2Var.r = f;
            nr2Var.s = M5;
            nr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, eff.d(-1, 19.0f, v28.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, eff.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = d7c.A6;
        f8c.X(textView2, i6, z6cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131752419, null));
        textView2.setTypeface(cn.o());
        j2.addView(textView2, eff.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = cn.M(28.0f);
        int i7 = d7c.U6;
        ShapeDrawable Z3 = d7c.Z(M6, d7c.u0(i7, z6cVar));
        b8c M7 = f8c.M(i7);
        linearLayout3.setBackground(Z3);
        f8c.j(linearLayout3, Z3, M7, null, z6cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(14.0f));
        le0 le0Var = new le0((z6c) null);
        linearLayout3.addView(yg0Var, eff.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        f8c.X(textView3, i6, z6cVar);
        textView3.setText(im3.k(i, connectedbotstarref.bot_id));
        le0Var.q(b2);
        yg0Var.g(b2, le0Var);
        linearLayout3.addView(textView3, eff.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = d7c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView2, i8, z6cVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, eff.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, eff.t(-2, 28, 1, 4, 0, 4, 0));
        slf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        f8c.X(textView4, i6, z6cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cn.W2(uo6.M0(2131752421, null)));
            h01Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = lvc.r(b2);
                int i10 = connectedbotstarref.duration_months;
                h01Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = uo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = uo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = uo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                hd9.q(null, null, 2131752422, objArr, textView4);
            } else {
                h01Var = h;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = lvc.r(b2);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = uo6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = uo6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = uo6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                hd9.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, eff.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            f8c.X(textView5, i6, z6cVar);
            textView5.setTextSize(1, 14.0f);
            hd9.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, eff.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = d7c.Z(cn.M(28.0f), d7c.u0(i7, z6cVar));
            b8c M8 = f8c.M(i7);
            linearLayout4.setBackground(Z4);
            f8c.j(linearLayout4, Z4, M8, null, z6cVar);
            yg0 yg0Var2 = new yg0(context);
            yg0Var2.setRoundRadius(cn.M(14.0f));
            le0 le0Var2 = new le0((z6c) null);
            linearLayout4.addView(yg0Var2, eff.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            f8c.X(textView6, i6, z6cVar);
            if (j >= 0) {
                TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(j));
                le0Var2.q(b22);
                yg0Var2.g(b22, le0Var2);
                textView6.setText(lvc.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                le0Var2.p(O0);
                yg0Var2.g(O0, le0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, eff.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            f8c.s(imageView3, i2, z6cVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, eff.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, eff.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        f8c.X(textView7, i6, z6cVar);
        int M9 = cn.M(8.0f);
        int i12 = i4;
        int u0 = d7c.u0(i12, z6cVar);
        int u02 = d7c.u0(i12, z6cVar);
        int i13 = d7c.c6;
        int s = d7c.s(u02, d7c.u0(i13, z6cVar));
        k3a h0 = d7c.h0(M9, M9, M9, M9, u0, s, s);
        b8c M10 = f8c.M(i12);
        b8c p = f8c.p(i12, i13);
        textView7.setBackground(h0);
        f8c.j(textView7, h0, M10, p, z6cVar);
        textView7.setPadding(cn.M(16.0f), cn.M(14.66f), cn.M(16.0f), cn.M(14.66f));
        String str = connectedbotstarref.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, eff.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        d81 d81Var = new d81(z6cVar, context, true);
        if (connectedbotstarref.revoked) {
            d81Var.i(uo6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new nr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) uo6.M0(2131752429, null));
            d81Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(d81Var, eff.o(-1, 48));
        tj6 tj6Var = new tj6(context, z6cVar);
        long j3 = connectedbotstarref.participants;
        tj6Var.setText(j3 <= 0 ? uo6.a0(null, null, 2131752427, lvc.r(b2)) : uo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", lvc.r(b2)));
        tj6Var.setGravity(17);
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.v6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        j2.addView(tj6Var, eff.t(-1, -2, 49, 14, 12, 14, 2));
        h01 h01Var2 = h01Var;
        h01Var2.Q = j2;
        xl7 xl7Var = new xl7(connectedbotstarref, h01Var2, z6cVar, b2, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new x91(xl7Var, b));
        }
        hj1 hj1Var = new hj1(connectedbotstarref, i, h01Var2, context, j, z6cVar, xl7Var);
        h01 h01Var3 = h01Var2;
        d81Var.setOnClickListener(hj1Var);
        h01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            fw0.g(i).n();
            fw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener hj1Var2 = new hj1(i, h01Var3, z6cVar, linearLayout5, j, context, connectedbotstarref);
            h01Var3 = h01Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(hj1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new te1((Object) h01Var3, (Object) connectedbotstarref2, (byte) 1));
        h01Var3.H(d7c.b5);
        e T = LaunchActivity.T();
        if (!cn.S1() && T != null && !cn.w1(T)) {
            h01Var3.U(T);
        }
        h01Var3.show();
        return h01Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, jtc jtcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) w0(getParentActivity());
        yrc yrcVar = new yrc(-2);
        yrcVar.c = wbVar;
        arrayList.add(yrcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, uo6.M0(2131752450, null), uo6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, uo6.M0(2131752448, null), uo6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, uo6.M0(2131752446, null), uo6.M0(2131752447, null)));
        arrayList.add(yrc.D(1, null));
        fw0 g = fw0.g(this.currentAccount);
        long j = this.V;
        cw0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(yrc.v(uo6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = lj1.b;
                yrc M = yrc.M(lj1.class);
                M.H = connectedbotstarref;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(yrc.p(29));
                arrayList.add(yrc.p(29));
                arrayList.add(yrc.p(29));
            }
            arrayList.add(yrc.D(2, null));
        }
        dw0 e = fw0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = uo6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(uo6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(uo6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(uo6.M0(2131752415, null).concat("v"));
                }
                int i4 = nj1.b;
                yrc M2 = yrc.M(nj1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = lj1.b;
                    yrc M3 = yrc.M(lj1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(yrc.p(29));
                    arrayList.add(yrc.p(29));
                    arrayList.add(yrc.p(29));
                }
                arrayList.add(yrc.D(3, null));
            }
            nr2 nr2Var = new nr2(R.drawable.arrow_more, 0);
            nr2Var.f = true;
            nr2Var.L = 0.6f;
            nr2Var.M = 0.6f;
            spannableString.setSpan(nr2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new jj1(this, i3, fw0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = nj1.b;
            yrc M22 = yrc.M(nj1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(yrc.p(29));
            arrayList.add(yrc.p(29));
            arrayList.add(yrc.p(29));
            arrayList.add(yrc.D(3, null));
        }
        arrayList.add(yrc.k(this.Y));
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
            fw0 g = fw0.g(this.currentAccount);
            long j = this.V;
            cw0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            cq7.w1(i).p4(connectedstarrefbots.users, false);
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
            v28.f(i).k(v28.S3, Long.valueOf(d.b));
            d.a();
            dw0 e = fw0.g(this.currentAccount).e(j);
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
        tLMethod_payments_editConnectedStarRefBot.peer = cq7.w1(this.currentAccount).n1(this.V);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new ln(this, efVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = uo6.M0(2131748646, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0(null, null, 2131748645, lvc.r(user)));
        alertDialog$Builder.j(uo6.M0(2131748644, null), new e31((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(connectedbotstarref.bot_id));
                d76 K = d76.K(this, view);
                K.l(R.drawable.msg_bot, uo6.M0(2131746272, null), new f31(this, b2, (byte) 23), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, uo6.M0(2131752855, null), new f31(this, connectedbotstarref, (byte) 24), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, uo6.M0(2131751685, null), new jy0(this, connectedbotstarref, b2, (byte) 16), false);
                K.m(R.drawable.msg_leave, new xl7(this, context, b2, connectedbotstarref, (byte) 23), uo6.M0(2131748644, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = cn.M(238.0f);
        byte b = 4;
        la2 la2Var = new la2(context, b);
        this.Y = la2Var;
        f8c.h(d7c.c5, null, la2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        o25 o25Var = new o25(context, 1, 3);
        this.X = o25Var;
        o25Var.setImportantForAccessibility(4);
        e25 e25Var = this.X.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, eff.d(v28.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(uo6.M0(2131752409, null), cn.W2(uo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new e31((Object) this, (Object) context, (byte) 8));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.c.setItemAnimator(rh3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = v28.S3;
        long j = this.V;
        if (i != i3) {
            if (i == v28.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
            fw0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.S3);
        v28.f(this.currentAccount).b(this, v28.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.S3);
        v28.f(this.currentAccount).n(this, v28.R3);
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        o25 o25Var = this.X;
        if (o25Var != null) {
            o25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // ed5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o25 o25Var = this.X;
        if (o25Var != null) {
            o25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // ed5
    public final zn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // ed5
    public final udb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
