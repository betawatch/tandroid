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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ti1 extends yb5 implements r18 {
    public final long V;
    public FrameLayout W;
    public m15 X;
    public q92 Y;
    public zb Z;

    public ti1(long j) {
        this.V = j;
        this.Q = true;
        this.P = cm.M(60.0f);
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
    public static void R0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, f6c f6cVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        xf0 xf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final jz0 i2 = le9.i(1, f6cVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, zdf.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        xf0 xf0Var2 = new xf0(context);
        xf0Var2.setRoundRadius(cm.M(30.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(X1);
        xf0Var2.g(X1, ld0Var);
        nkf.a(xf0Var2);
        frameLayout2.addView(xf0Var2, zdf.e(60, 60, v18.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = cm.M(10.0f);
            int i3 = j6c.b5;
            ShapeDrawable Y = j6c.Y(M, j6c.u0(i3, f6cVar));
            i7c M2 = m7c.M(i3);
            frameLayout3.setBackground(Y);
            m7c.j(frameLayout3, Y, M2, null, f6cVar);
            frameLayout3.setPadding(cm.M(1.33f), cm.M(1.33f), cm.M(1.33f), cm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = cm.M(10.0f);
            int i4 = j6c.dk;
            ShapeDrawable Y2 = j6c.Y(M3, j6c.u0(i4, f6cVar));
            i7c M4 = m7c.M(i4);
            textView2.setBackground(Y2);
            m7c.j(textView2, Y2, M4, null, f6cVar);
            textView2.setTypeface(cm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(cm.M(5.33f), 0, cm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) fhb.Q0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(fhb.c1(sb.toString(), 0.75f, new mq2[1]));
            frameLayout3.addView(textView2, zdf.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = nk4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-cm.M(2.0825f));
        int i5 = j6c.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(l, i5, f6cVar, mode);
        frameLayout.addView(l, zdf.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, zdf.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        xf0 xf0Var3 = new xf0(context);
        xf0Var3.setRoundRadius(cm.M(30.0f));
        frameLayout4.addView(xf0Var3, zdf.e(60, 60, v18.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = cm.M(10.0f);
        int i6 = j6c.b5;
        Drawable Y3 = j6c.Y(M5, j6c.u0(i6, f6cVar));
        i7c M6 = m7c.M(i6);
        frameLayout5.setBackground(Y3);
        m7c.j(frameLayout5, Y3, M6, null, f6cVar);
        frameLayout5.setPadding(cm.M(1.33f), cm.M(1.33f), cm.M(1.33f), cm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = cm.M(10.0f);
        int i7 = j6c.xi;
        Drawable Y4 = j6c.Y(M7, j6c.u0(i7, f6cVar));
        i7c M8 = m7c.M(i7);
        textView3.setBackground(Y4);
        m7c.j(textView3, Y4, M8, null, f6cVar);
        textView3.setTypeface(cm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(cm.M(5.33f), 0, cm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(starrefprogram.commission_permille)));
        mq2 mq2Var = new mq2(R.drawable.msg_link_1, 0);
        mq2Var.L = 0.65f;
        mq2Var.M = 0.65f;
        mq2Var.K = 0.7f;
        float M9 = cm.M(-2.0f);
        float M10 = cm.M(0.0f);
        mq2Var.r = M9;
        mq2Var.s = M10;
        spannableString.setSpan(mq2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, zdf.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        k.addView(frameLayout, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = j6c.A6;
        m7c.X(textView4, i8, f6cVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(on6.M0(2131752463, null));
        textView4.setTypeface(cm.o());
        k.addView(textView4, zdf.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = cm.M(28.0f);
        int i9 = j6c.U6;
        ShapeDrawable Y5 = j6c.Y(M11, j6c.u0(i9, f6cVar));
        i7c M12 = m7c.M(i9);
        linearLayout2.setBackground(Y5);
        m7c.j(linearLayout2, Y5, M12, null, f6cVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        m7c.X(textView5, i8, f6cVar);
        textView5.setText(on6.a0(null, null, 2131752462, gl3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, zdf.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = j6c.l5;
        m7c.s(imageView, i10, f6cVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, zdf.t(-2, -2, 16, 5, 0, 8, 0));
        k.addView(linearLayout2, zdf.t(-2, 28, 1, 4, 0, 4, 0));
        nkf.a(linearLayout2);
        TextView textView6 = new TextView(context);
        m7c.X(textView6, i8, f6cVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        v18.i(textView6);
        SpannableString spannableString2 = new SpannableString(fhb.Q0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new wqc(cm.o()), 0, spannableString2.length(), 33);
        textView6.setText(fhb.j1(false, on6.V(null, null, 2131752472, spannableString2), 0.725f, null));
        TextView m = wz8.m(k, textView6, zdf.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        m7c.X(m, i8, f6cVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        v18.i(m);
        String r = muc.r(X1);
        String R0 = fc.R0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = on6.M0(2131752470, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = on6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                m.setText(m14.m(cm.V2(on6.a0(null, null, 2131752471, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                k.addView(m, zdf.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    m7c.X(textView7, i8, f6cVar);
                    textView7.setTextSize(1, 14.0f);
                    le9.q(textView7, 17, null, 2131752455);
                    k.addView(textView7, zdf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Y6 = j6c.Y(cm.M(28.0f), j6c.u0(i9, f6cVar));
                    i7c M13 = m7c.M(i9);
                    linearLayout3.setBackground(Y6);
                    m7c.j(linearLayout3, Y6, M13, null, f6cVar);
                    int M14 = cm.M(28.0f);
                    int u0 = j6c.u0(i9, f6cVar);
                    int u02 = j6c.u0(i9, f6cVar);
                    int i12 = j6c.c6;
                    int s = j6c.s(u02, j6c.u0(i12, f6cVar));
                    w2a g0 = j6c.g0(M14, M14, M14, M14, u0, s, s);
                    i7c M15 = m7c.M(i9);
                    i7c p = m7c.p(i9, i12);
                    linearLayout3.setBackground(g0);
                    m7c.j(linearLayout3, g0, M15, p, f6cVar);
                    xf0 xf0Var4 = new xf0(context);
                    xf0Var4.setRoundRadius(cm.M(14.0f));
                    linearLayout3.addView(xf0Var4, zdf.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    m7c.X(textView8, i8, f6cVar);
                    linearLayout3.addView(textView8, zdf.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    m7c.s(imageView2, i10, f6cVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, zdf.t(-2, -2, 16, 2, 0, 5, 0));
                    k.addView(linearLayout3, zdf.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    xf0Var = xf0Var4;
                    textView = textView8;
                } else {
                    xf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                f71 f71Var = new f71(f6cVar, context, true);
                f71Var.i(on6.M0(2131752477, null), false, true);
                k.addView(f71Var, zdf.o(-1, 48));
                mi6 mi6Var = new mi6(context, f6cVar);
                mi6Var.setText(cm.Q2(on6.M0(2131752476, null), -1, 0, new di1(context, (byte) 0), null));
                mi6Var.setGravity(17);
                mi6Var.setTextSize(1, 12.0f);
                m7c.X(mi6Var, j6c.v6, f6cVar);
                m7c.G(mi6Var, j6c.Rc, f6cVar);
                k.addView(mi6Var, zdf.t(-1, -2, 49, 14, 14, 14, 6));
                i2.Q = k;
                final byte b = 0;
                xf0Var2.setOnClickListener(new View.OnClickListener() { // from class: ei1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        jz0 jz0Var = i2;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    jz0Var.dismiss();
                                    S.presentFragment(ProfileActivity.i3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    jz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new oi1(bundle, jz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                f71Var.setOnClickListener(new fi1(f71Var, jArr, i, starrefprogram, i2, j, z, context, f6cVar, X1));
                i2.setOnDismissListener(new h5((byte) 6));
                tj7 tj7Var = new tj7((Object) jArr, i, (Object) xf0Var3, (Object) xf0Var, (Object) textView, (byte) 7);
                tj7Var.run();
                if (linearLayout != null) {
                    hv0.g(i).n();
                    hv0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new we(i, i2, f6cVar, linearLayout4, jArr, tj7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ei1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        jz0 jz0Var = i2;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    jz0Var.dismiss();
                                    S.presentFragment(ProfileActivity.i3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    jz0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new oi1(bundle, jz0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                i2.G(i6);
                i2.show();
            }
            G = on6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        m.setText(m14.m(cm.V2(on6.a0(null, null, 2131752471, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        k.addView(m, zdf.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        f71 f71Var2 = new f71(f6cVar, context, true);
        f71Var2.i(on6.M0(2131752477, null), false, true);
        k.addView(f71Var2, zdf.o(-1, 48));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        mi6Var2.setText(cm.Q2(on6.M0(2131752476, null), -1, 0, new di1(context, (byte) 0), null));
        mi6Var2.setGravity(17);
        mi6Var2.setTextSize(1, 12.0f);
        m7c.X(mi6Var2, j6c.v6, f6cVar);
        m7c.G(mi6Var2, j6c.Rc, f6cVar);
        k.addView(mi6Var2, zdf.t(-1, -2, 49, 14, 14, 14, 6));
        i2.Q = k;
        final byte b3 = 0;
        xf0Var2.setOnClickListener(new View.OnClickListener() { // from class: ei1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                jz0 jz0Var = i2;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            jz0Var.dismiss();
                            S.presentFragment(ProfileActivity.i3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            jz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new oi1(bundle, jz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        f71Var2.setOnClickListener(new fi1(f71Var2, jArr, i, starrefprogram, i2, j, z, context, f6cVar, X1));
        i2.setOnDismissListener(new h5((byte) 6));
        tj7 tj7Var2 = new tj7((Object) jArr, i, (Object) xf0Var3, (Object) xf0Var, (Object) textView, (byte) 7);
        tj7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ei1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                jz0 jz0Var = i2;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            jz0Var.dismiss();
                            S.presentFragment(ProfileActivity.i3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            jz0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new oi1(bundle, jz0Var));
                            break;
                        }
                        break;
                }
            }
        });
        i2.G(i6);
        i2.show();
    }

    public static jz0 S0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, f6c f6cVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        jz0 jz0Var;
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
        jz0 i5 = le9.i(1, f6cVar, context, false);
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable H = j6c.H(cm.M(40.0f), j6c.u0(connectedbotstarref.revoked ? j6c.fk : j6c.xi, f6cVar));
        i7c M = m7c.M(connectedbotstarref.revoked ? j6c.fk : j6c.xi);
        view.setBackground(H);
        m7c.j(view, H, M, null, f6cVar);
        frameLayout.addView(view, zdf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, zdf.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = cm.M(50.0f);
            int i6 = j6c.b5;
            Drawable Y = j6c.Y(M2, j6c.u0(i6, f6cVar));
            i7c M3 = m7c.M(i6);
            frameLayout2.setBackground(Y);
            m7c.j(frameLayout2, Y, M3, null, f6cVar);
            frameLayout.addView(frameLayout2, zdf.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(cm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Y2 = j6c.Y(cm.M(9.5f), j6c.u0(connectedbotstarref.revoked ? j6c.fk : j6c.dk, f6cVar));
            i7c M4 = m7c.M(connectedbotstarref.revoked ? j6c.fk : j6c.dk);
            textView.setBackground(Y2);
            m7c.j(textView, Y2, M4, null, f6cVar);
            textView.setTextColor(-1);
            textView.setPadding(cm.M(6.66f), 0, cm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            mq2 mq2Var = new mq2(R.drawable.mini_reply_user, 0);
            mq2Var.L = 0.937f;
            mq2Var.M = 0.937f;
            float f = -cm.M(1.33f);
            float M5 = cm.M(1.0f);
            mq2Var.r = f;
            mq2Var.s = M5;
            mq2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, zdf.d(-1, 19.0f, v18.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        k.addView(frameLayout, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = j6c.A6;
        m7c.X(textView2, i7, f6cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131752451, null));
        textView2.setTypeface(cm.o());
        k.addView(textView2, zdf.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = cm.M(28.0f);
        int i8 = j6c.U6;
        ShapeDrawable Y3 = j6c.Y(M6, j6c.u0(i8, f6cVar));
        i7c M7 = m7c.M(i8);
        linearLayout3.setBackground(Y3);
        m7c.j(linearLayout3, Y3, M7, null, f6cVar);
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(14.0f));
        ld0 ld0Var = new ld0((f6c) null);
        linearLayout3.addView(xf0Var, zdf.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        m7c.X(textView3, i7, f6cVar);
        textView3.setText(gl3.k(i, connectedbotstarref.bot_id));
        ld0Var.q(X1);
        xf0Var.g(X1, ld0Var);
        linearLayout3.addView(textView3, zdf.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = j6c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView2, i9, f6cVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, zdf.t(-2, -2, 16, 5, 0, 8, 0));
        k.addView(linearLayout3, zdf.t(-2, 28, 1, 4, 0, 4, 0));
        nkf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        m7c.X(textView4, i7, f6cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(cm.V2(on6.M0(2131752453, null)));
            jz0Var = i5;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i10);
                String r = muc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                jz0Var = i5;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = on6.M0(2131752470, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = on6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = on6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                le9.r(null, null, 2131752454, objArr, textView4);
            } else {
                jz0Var = i5;
                i2 = i9;
                String R02 = fc.R0(i10);
                String r2 = muc.r(X1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = on6.M0(2131752470, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = on6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = on6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                le9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        k.addView(textView4, zdf.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            m7c.X(textView5, i7, f6cVar);
            textView5.setTextSize(1, 14.0f);
            le9.q(textView5, 17, null, 2131752455);
            k.addView(textView5, zdf.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Y4 = j6c.Y(cm.M(28.0f), j6c.u0(i8, f6cVar));
            i7c M8 = m7c.M(i8);
            linearLayout4.setBackground(Y4);
            m7c.j(linearLayout4, Y4, M8, null, f6cVar);
            xf0 xf0Var2 = new xf0(context);
            xf0Var2.setRoundRadius(cm.M(14.0f));
            ld0 ld0Var2 = new ld0((f6c) null);
            linearLayout4.addView(xf0Var2, zdf.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            m7c.X(textView6, i7, f6cVar);
            if (j >= 0) {
                TLRPC.User X12 = ep7.s1(i).X1(Long.valueOf(j));
                ld0Var2.q(X12);
                xf0Var2.g(X12, ld0Var2);
                textView6.setText(muc.r(X12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                ld0Var2.p(M0);
                xf0Var2.g(M0, ld0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, zdf.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            m7c.s(imageView3, i2, f6cVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, zdf.t(-2, -2, 16, 2, 0, 5, 0));
            k.addView(linearLayout4, zdf.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        m7c.X(textView7, i7, f6cVar);
        int M9 = cm.M(8.0f);
        int i13 = i4;
        int u0 = j6c.u0(i13, f6cVar);
        int u02 = j6c.u0(i13, f6cVar);
        int i14 = j6c.c6;
        int s = j6c.s(u02, j6c.u0(i14, f6cVar));
        w2a g0 = j6c.g0(M9, M9, M9, M9, u0, s, s);
        i7c M10 = m7c.M(i13);
        i7c p = m7c.p(i13, i14);
        textView7.setBackground(g0);
        m7c.j(textView7, g0, M10, p, f6cVar);
        textView7.setPadding(cm.M(16.0f), cm.M(14.66f), cm.M(16.0f), cm.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        k.addView(textView7, zdf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        f71 f71Var = new f71(f6cVar, context, true);
        if (connectedbotstarref.revoked) {
            f71Var.i(on6.M0(2131752456, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new mq2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131752461, null));
            f71Var.i(spannableStringBuilder2, false, true);
        }
        k.addView(f71Var, zdf.o(-1, 48));
        mi6 mi6Var = new mi6(context, f6cVar);
        long j2 = connectedbotstarref.participants;
        mi6Var.setText(j2 <= 0 ? on6.a0(null, null, 2131752459, muc.r(X1)) : on6.G((int) j2, "ChannelAffiliateProgramLinkOpened", muc.r(X1)));
        mi6Var.setGravity(17);
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.v6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        k.addView(mi6Var, zdf.t(-1, -2, 49, 14, 12, 14, 2));
        jz0 jz0Var2 = jz0Var;
        jz0Var2.Q = k;
        tl7 tl7Var = new tl7(connectedbotstarref, jz0Var2, f6cVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new o91(tl7Var, (byte) 7));
        }
        li1 li1Var = new li1(connectedbotstarref, i, jz0Var2, context, j, f6cVar, tl7Var);
        jz0 jz0Var3 = jz0Var2;
        f71Var.setOnClickListener(li1Var);
        jz0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            hv0.g(i).n();
            hv0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener li1Var2 = new li1(i, jz0Var3, f6cVar, linearLayout5, j, context, connectedbotstarref);
            jz0Var3 = jz0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(li1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new wd1((Object) jz0Var3, (Object) connectedbotstarref2, (byte) 1));
        jz0Var3.G(j6c.b5);
        e S = LaunchActivity.S();
        if (!cm.R1() && S != null && !cm.v1(S)) {
            jz0Var3.T(S);
        }
        jz0Var3.show();
        return jz0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(ArrayList arrayList, ksc kscVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) v0(getParentActivity());
        zqc zqcVar = new zqc(-2);
        zqcVar.c = wbVar;
        arrayList.add(zqcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, on6.M0(2131752482, null), on6.M0(2131752483, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, on6.M0(2131752480, null), on6.M0(2131752481, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, on6.M0(2131752478, null), on6.M0(2131752479, null)));
        arrayList.add(zqc.D(1, null));
        hv0 g = hv0.g(this.currentAccount);
        long j = this.V;
        ev0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(zqc.v(on6.M0(2131752450, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = pi1.b;
                zqc M = zqc.M(pi1.class);
                M.H = connectedbotstarref;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(zqc.p(29));
                arrayList.add(zqc.p(29));
                arrayList.add(zqc.p(29));
            }
            arrayList.add(zqc.D(2, null));
        }
        fv0 e = hv0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = on6.M0(2131752449, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) on6.M0(2131752448, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(on6.M0(2131752446, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(on6.M0(2131752445, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(on6.M0(2131752447, null).concat("v"));
                }
                int i4 = ri1.b;
                zqc M2 = zqc.M(ri1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = pi1.b;
                    zqc M3 = zqc.M(pi1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(zqc.p(29));
                    arrayList.add(zqc.p(29));
                    arrayList.add(zqc.p(29));
                }
                arrayList.add(zqc.D(3, null));
            }
            mq2 mq2Var = new mq2(R.drawable.arrow_more, 0);
            mq2Var.f = true;
            mq2Var.L = 0.6f;
            mq2Var.M = 0.6f;
            spannableString.setSpan(mq2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ni1(this, i3, hv0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = ri1.b;
            zqc M22 = zqc.M(ri1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(zqc.p(29));
            arrayList.add(zqc.p(29));
            arrayList.add(zqc.p(29));
            arrayList.add(zqc.D(3, null));
        }
        arrayList.add(zqc.k(this.Y));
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

    public final void N0(TLObject tLObject, ee eeVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            hv0 g = hv0.g(this.currentAccount);
            long j = this.V;
            ev0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ep7.s1(i).k4(connectedstarrefbots.users, false);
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
            v18.f(i).k(v18.P3, Long.valueOf(d.b));
            d.a();
            fv0 e = hv0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.Z.O(true);
        }
        eeVar.dismiss();
    }

    public final void O0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ee eeVar = new ee(3, null, getParentActivity());
        eeVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ep7.s1(this.currentAccount).j1(this.V);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new lm(this, eeVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = on6.M0(2131748689, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0(null, null, 2131748688, muc.r(user)));
        alertDialog$Builder.j(on6.M0(2131748687, null), new g21((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                y56 K = y56.K(this, view);
                K.l(R.drawable.msg_bot, on6.M0(2131746314, null), new m21(this, X1, (byte) 22), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, on6.M0(2131752887, null), new m21(this, connectedbotstarref, (byte) 23), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, on6.M0(2131751721, null), new lx0(this, connectedbotstarref, X1, (byte) 16), false);
                K.m(R.drawable.msg_leave, new tl7(this, context, X1, connectedbotstarref, (byte) 23), on6.M0(2131748687, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = cm.M(238.0f);
        byte b = 4;
        q92 q92Var = new q92(context, b);
        this.Y = q92Var;
        m7c.h(j6c.c5, null, q92Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        m15 m15Var = new m15(context, 1, 3);
        this.X = m15Var;
        m15Var.setImportantForAccessibility(4);
        b15 b15Var = this.X.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, zdf.d(v18.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(on6.M0(2131752441, null), cm.V2(on6.M0(2131752442, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new g21((Object) this, (Object) context, (byte) 8));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setOnScrollListener(new x(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = v18.P3;
        long j = this.V;
        if (i != i3) {
            if (i == v18.O3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
            hv0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.P3);
        v18.f(this.currentAccount).b(this, v18.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.P3);
        v18.f(this.currentAccount).n(this, v18.O3);
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // yb5
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // yb5
    public final wcb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
