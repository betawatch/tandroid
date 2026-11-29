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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nh1 extends e35 implements kp7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public w72 V;
    public wb W;

    public nh1(long j) {
        this.S = j;
        this.N = true;
        this.M = hm.L(60.0f);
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, wqb wqbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        df0 df0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final my0 h = mk9.h(1, wqbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, dve.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var2 = new df0(context);
        df0Var2.setRoundRadius(hm.L(30.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(Y1);
        df0Var2.g(Y1, rc0Var);
        s1f.a(df0Var2);
        frameLayout2.addView(df0Var2, dve.e(60, 60, op7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int L = hm.L(10.0f);
            int i2 = brb.h5;
            ShapeDrawable b0 = brb.b0(L, brb.v0(i2, wqbVar));
            wrb M = asb.M(i2);
            frameLayout3.setBackground(b0);
            asb.j(frameLayout3, b0, M, null, wqbVar);
            frameLayout3.setPadding(hm.L(1.33f), hm.L(1.33f), hm.L(1.33f), hm.L(1.33f));
            TextView textView2 = new TextView(context);
            int L2 = hm.L(10.0f);
            int i3 = brb.lk;
            ShapeDrawable b02 = brb.b0(L2, brb.v0(i3, wqbVar));
            wrb M2 = asb.M(i3);
            textView2.setBackground(b02);
            asb.j(textView2, b02, M2, null, wqbVar);
            textView2.setTypeface(hm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(hm.L(5.33f), 0, hm.L(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) h2b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(h2b.U0(sb.toString(), 0.75f, new do2[1]));
            frameLayout3.addView(textView2, dve.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = te4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-hm.L(2.0825f));
        int i4 = brb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(k, i4, wqbVar, mode);
        frameLayout.addView(k, dve.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, dve.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        df0 df0Var3 = new df0(context);
        df0Var3.setRoundRadius(hm.L(30.0f));
        frameLayout4.addView(df0Var3, dve.e(60, 60, op7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int L3 = hm.L(10.0f);
        int i5 = brb.h5;
        Drawable b03 = brb.b0(L3, brb.v0(i5, wqbVar));
        wrb M3 = asb.M(i5);
        frameLayout5.setBackground(b03);
        asb.j(frameLayout5, b03, M3, null, wqbVar);
        frameLayout5.setPadding(hm.L(1.33f), hm.L(1.33f), hm.L(1.33f), hm.L(1.33f));
        TextView textView3 = new TextView(context);
        int L4 = hm.L(10.0f);
        int i6 = brb.Fi;
        Drawable b04 = brb.b0(L4, brb.v0(i6, wqbVar));
        wrb M4 = asb.M(i6);
        textView3.setBackground(b04);
        asb.j(textView3, b04, M4, null, wqbVar);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(hm.L(5.33f), 0, hm.L(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) cc.J0(starrefprogram.commission_permille)));
        do2 do2Var = new do2(R.drawable.msg_link_1, 0);
        do2Var.I = 0.65f;
        do2Var.J = 0.65f;
        do2Var.H = 0.7f;
        float L5 = hm.L(-2.0f);
        float L6 = hm.L(0.0f);
        do2Var.r = L5;
        do2Var.s = L6;
        spannableString.setSpan(do2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, dve.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, dve.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = brb.G6;
        asb.X(textView4, i7, wqbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(nd6.M0(2131752437, null));
        textView4.setTypeface(hm.o());
        j2.addView(textView4, dve.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int L7 = hm.L(28.0f);
        int i8 = brb.a7;
        ShapeDrawable b05 = brb.b0(L7, brb.v0(i8, wqbVar));
        wrb M5 = asb.M(i8);
        linearLayout2.setBackground(b05);
        asb.j(linearLayout2, b05, M5, null, wqbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        asb.X(textView5, i7, wqbVar);
        textView5.setText(nd6.a0(null, null, 2131752436, fh3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, dve.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = brb.r5;
        asb.s(imageView, i9, wqbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, dve.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, dve.t(-2, 28, 1, 4, 0, 4, 0));
        s1f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        asb.X(textView6, i7, wqbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        op7.i(textView6);
        SpannableString spannableString2 = new SpannableString(h2b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new bbc(hm.o()), 0, spannableString2.length(), 33);
        textView6.setText(h2b.b1(false, nd6.V(null, null, 2131752446, spannableString2), 0.725f, null));
        TextView m = um8.m(j2, textView6, dve.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        asb.X(m, i7, wqbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        op7.i(m);
        String r = nec.r(Y1);
        String J0 = cc.J0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = nd6.M0(2131752444, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = nd6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(uw3.m(hm.S2(nd6.a0(null, null, 2131752445, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, dve.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    asb.X(textView7, i7, wqbVar);
                    textView7.setTextSize(1, 14.0f);
                    mk9.q(textView7, 17, null, 2131752429);
                    j2.addView(textView7, dve.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = brb.b0(hm.L(28.0f), brb.v0(i8, wqbVar));
                    wrb M6 = asb.M(i8);
                    linearLayout3.setBackground(b06);
                    asb.j(linearLayout3, b06, M6, null, wqbVar);
                    int L8 = hm.L(28.0f);
                    int v0 = brb.v0(i8, wqbVar);
                    int v02 = brb.v0(i8, wqbVar);
                    int i11 = brb.i6;
                    int v = brb.v(v02, brb.v0(i11, wqbVar));
                    hg0 i0 = brb.i0(L8, L8, L8, L8, v0, v, v);
                    wrb M7 = asb.M(i8);
                    wrb p = asb.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    asb.j(linearLayout3, i0, M7, p, wqbVar);
                    df0 df0Var4 = new df0(context);
                    df0Var4.setRoundRadius(hm.L(14.0f));
                    linearLayout3.addView(df0Var4, dve.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    asb.X(textView8, i7, wqbVar);
                    linearLayout3.addView(textView8, dve.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    asb.s(imageView2, i9, wqbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, dve.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, dve.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    df0Var = df0Var4;
                    textView = textView8;
                } else {
                    df0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                c61 c61Var = new c61(wqbVar, context, true);
                c61Var.i(nd6.M0(2131752451, null), false, true);
                j2.addView(c61Var, dve.o(-1, 48));
                n86 n86Var = new n86(context, wqbVar);
                n86Var.setText(hm.N2(nd6.M0(2131752450, null), -1, 0, new xg1(context, (byte) 0), null));
                n86Var.setGravity(17);
                n86Var.setTextSize(1, 12.0f);
                asb.X(n86Var, brb.B6, wqbVar);
                asb.G(n86Var, brb.Xc, wqbVar);
                j2.addView(n86Var, dve.t(-1, -2, 49, 14, 14, 14, 6));
                h.O = j2;
                final byte b = 0;
                df0Var2.setOnClickListener(new View.OnClickListener() { // from class: yg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        my0 my0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    my0Var.dismiss();
                                    S.presentFragment(ProfileActivity.S2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    my0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new ih1(bundle, my0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                c61Var.setOnClickListener(new zg1(c61Var, jArr, i, starrefprogram, h, j, z, context, wqbVar, Y1));
                h.setOnDismissListener(new h5((byte) 6));
                o97 o97Var = new o97((Object) jArr, i, (Object) df0Var3, (Object) df0Var, (Object) textView, (byte) 7);
                o97Var.run();
                if (linearLayout != null) {
                    ku0.g(i).n();
                    ku0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new bf(i, h, wqbVar, linearLayout4, jArr, o97Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: yg1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        my0 my0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    my0Var.dismiss();
                                    S.presentFragment(ProfileActivity.S2(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    my0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new ih1(bundle, my0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.L(i5);
                h.show();
            }
            G = nd6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(uw3.m(hm.S2(nd6.a0(null, null, 2131752445, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, dve.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        c61 c61Var2 = new c61(wqbVar, context, true);
        c61Var2.i(nd6.M0(2131752451, null), false, true);
        j2.addView(c61Var2, dve.o(-1, 48));
        n86 n86Var2 = new n86(context, wqbVar);
        n86Var2.setText(hm.N2(nd6.M0(2131752450, null), -1, 0, new xg1(context, (byte) 0), null));
        n86Var2.setGravity(17);
        n86Var2.setTextSize(1, 12.0f);
        asb.X(n86Var2, brb.B6, wqbVar);
        asb.G(n86Var2, brb.Xc, wqbVar);
        j2.addView(n86Var2, dve.t(-1, -2, 49, 14, 14, 14, 6));
        h.O = j2;
        final byte b3 = 0;
        df0Var2.setOnClickListener(new View.OnClickListener() { // from class: yg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                my0 my0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            my0Var.dismiss();
                            S.presentFragment(ProfileActivity.S2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            my0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new ih1(bundle, my0Var));
                            break;
                        }
                        break;
                }
            }
        });
        c61Var2.setOnClickListener(new zg1(c61Var2, jArr, i, starrefprogram, h, j, z, context, wqbVar, Y1));
        h.setOnDismissListener(new h5((byte) 6));
        o97 o97Var2 = new o97((Object) jArr, i, (Object) df0Var3, (Object) df0Var, (Object) textView, (byte) 7);
        o97Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: yg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                my0 my0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            my0Var.dismiss();
                            S.presentFragment(ProfileActivity.S2(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            my0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new ih1(bundle, my0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.L(i5);
        h.show();
    }

    public static my0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, wqb wqbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        my0 my0Var;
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
        my0 h = mk9.h(1, wqbVar, context, false);
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = brb.K(hm.L(40.0f), brb.v0(connectedbotstarref.revoked ? brb.nk : brb.Fi, wqbVar));
        wrb M = asb.M(connectedbotstarref.revoked ? brb.nk : brb.Fi);
        view.setBackground(K);
        asb.j(view, K, M, null, wqbVar);
        frameLayout.addView(view, dve.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, dve.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int L = hm.L(50.0f);
            int i5 = brb.h5;
            Drawable b0 = brb.b0(L, brb.v0(i5, wqbVar));
            wrb M2 = asb.M(i5);
            frameLayout2.setBackground(b0);
            asb.j(frameLayout2, b0, M2, null, wqbVar);
            frameLayout.addView(frameLayout2, dve.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(hm.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = brb.b0(hm.L(9.5f), brb.v0(connectedbotstarref.revoked ? brb.nk : brb.lk, wqbVar));
            wrb M3 = asb.M(connectedbotstarref.revoked ? brb.nk : brb.lk);
            textView.setBackground(b02);
            asb.j(textView, b02, M3, null, wqbVar);
            textView.setTextColor(-1);
            textView.setPadding(hm.L(6.66f), 0, hm.L(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            do2 do2Var = new do2(R.drawable.mini_reply_user, 0);
            do2Var.I = 0.937f;
            do2Var.J = 0.937f;
            float f = -hm.L(1.33f);
            float L2 = hm.L(1.0f);
            do2Var.r = f;
            do2Var.s = L2;
            do2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, dve.d(-1, 19.0f, op7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, dve.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = brb.G6;
        asb.X(textView2, i6, wqbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131752425, null));
        textView2.setTypeface(hm.o());
        j2.addView(textView2, dve.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int L3 = hm.L(28.0f);
        int i7 = brb.a7;
        ShapeDrawable b03 = brb.b0(L3, brb.v0(i7, wqbVar));
        wrb M4 = asb.M(i7);
        linearLayout3.setBackground(b03);
        asb.j(linearLayout3, b03, M4, null, wqbVar);
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(14.0f));
        rc0 rc0Var = new rc0((wqb) null);
        linearLayout3.addView(df0Var, dve.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        asb.X(textView3, i6, wqbVar);
        textView3.setText(fh3.k(i, connectedbotstarref.bot_id));
        rc0Var.q(Y1);
        df0Var.g(Y1, rc0Var);
        linearLayout3.addView(textView3, dve.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = brb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView2, i8, wqbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, dve.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, dve.t(-2, 28, 1, 4, 0, 4, 0));
        s1f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        asb.X(textView4, i6, wqbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(hm.S2(nd6.M0(2131752427, null)));
            my0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = cc.J0(i9);
                String r = nec.r(Y1);
                int i10 = connectedbotstarref.duration_months;
                my0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = nd6.M0(2131752444, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = nd6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = nd6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                mk9.r(null, null, 2131752428, objArr, textView4);
            } else {
                my0Var = h;
                i2 = i8;
                String J02 = cc.J0(i9);
                String r2 = nec.r(Y1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = nd6.M0(2131752444, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = nd6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = nd6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                mk9.r(null, null, 2131752426, objArr2, textView4);
            }
        }
        j2.addView(textView4, dve.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            asb.X(textView5, i6, wqbVar);
            textView5.setTextSize(1, 14.0f);
            mk9.q(textView5, 17, null, 2131752429);
            j2.addView(textView5, dve.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = brb.b0(hm.L(28.0f), brb.v0(i7, wqbVar));
            wrb M5 = asb.M(i7);
            linearLayout4.setBackground(b04);
            asb.j(linearLayout4, b04, M5, null, wqbVar);
            df0 df0Var2 = new df0(context);
            df0Var2.setRoundRadius(hm.L(14.0f));
            rc0 rc0Var2 = new rc0((wqb) null);
            linearLayout4.addView(df0Var2, dve.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            asb.X(textView6, i6, wqbVar);
            if (j >= 0) {
                TLRPC.User Y12 = ye7.t1(i).Y1(Long.valueOf(j));
                rc0Var2.q(Y12);
                df0Var2.g(Y12, rc0Var2);
                textView6.setText(nec.r(Y12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                rc0Var2.p(N0);
                df0Var2.g(N0, rc0Var2);
                textView6.setText(N0 == null ? "" : N0.title);
            }
            linearLayout4.addView(textView6, dve.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            asb.s(imageView3, i2, wqbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, dve.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, dve.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        asb.X(textView7, i6, wqbVar);
        int L4 = hm.L(8.0f);
        int i12 = i4;
        int v0 = brb.v0(i12, wqbVar);
        int v02 = brb.v0(i12, wqbVar);
        int i13 = brb.i6;
        int v = brb.v(v02, brb.v0(i13, wqbVar));
        hg0 i0 = brb.i0(L4, L4, L4, L4, v0, v, v);
        wrb M6 = asb.M(i12);
        wrb p = asb.p(i12, i13);
        textView7.setBackground(i0);
        asb.j(textView7, i0, M6, p, wqbVar);
        textView7.setPadding(hm.L(16.0f), hm.L(14.66f), hm.L(16.0f), hm.L(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, dve.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        c61 c61Var = new c61(wqbVar, context, true);
        if (connectedbotstarref.revoked) {
            c61Var.i(nd6.M0(2131752430, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new do2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131752435, null));
            c61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(c61Var, dve.o(-1, 48));
        n86 n86Var = new n86(context, wqbVar);
        long j3 = connectedbotstarref.participants;
        n86Var.setText(j3 <= 0 ? nd6.a0(null, null, 2131752433, nec.r(Y1)) : nd6.G((int) j3, "ChannelAffiliateProgramLinkOpened", nec.r(Y1)));
        n86Var.setGravity(17);
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.B6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        j2.addView(n86Var, dve.t(-1, -2, 49, 14, 12, 14, 2));
        my0 my0Var2 = my0Var;
        my0Var2.O = j2;
        rb7 rb7Var = new rb7(connectedbotstarref, my0Var2, wqbVar, Y1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new l81(rb7Var, (byte) 7));
        }
        fh1 fh1Var = new fh1(connectedbotstarref, i, my0Var2, context, j, wqbVar, rb7Var);
        my0 my0Var3 = my0Var2;
        c61Var.setOnClickListener(fh1Var);
        my0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            ku0.g(i).n();
            ku0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener fh1Var2 = new fh1(i, my0Var3, wqbVar, linearLayout5, j, context, connectedbotstarref);
            my0Var3 = my0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(fh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new tc1((Object) my0Var3, (Object) connectedbotstarref2, (byte) 1));
        my0Var3.L(brb.h5);
        e S = LaunchActivity.S();
        if (!hm.O1() && S != null && !hm.s1(S)) {
            my0Var3.Y(S);
        }
        my0Var3.show();
        return my0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0198 A[LOOP:0: B:20:0x0192->B:22:0x0198, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ArrayList arrayList, ncc nccVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) o0(getParentActivity());
        ebc ebcVar = new ebc(-2);
        ebcVar.c = tbVar;
        arrayList.add(ebcVar);
        arrayList.add(ac.i(R.drawable.menu_feature_reliable, nd6.M0(2131752456, null), nd6.M0(2131752457, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_transparent, nd6.M0(2131752454, null), nd6.M0(2131752455, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_simple, nd6.M0(2131752452, null), nd6.M0(2131752453, null)));
        arrayList.add(ebc.B(1, null));
        ku0 g = ku0.g(this.currentAccount);
        long j = this.S;
        hu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            bq1.o(2131752424, null, arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = jh1.b;
                ebc K = ebc.K(jh1.class);
                K.H = connectedbotstarref;
                K.s = true;
                arrayList.add(K);
            }
            if (!d.d || d.g) {
                arrayList.add(ebc.p(29));
                arrayList.add(ebc.p(29));
                arrayList.add(ebc.p(29));
            }
            arrayList.add(ebc.B(2, null));
        }
        iu0 e = ku0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = nd6.M0(2131752423, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) nd6.M0(2131752422, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(nd6.M0(2131752420, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(nd6.M0(2131752419, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(nd6.M0(2131752421, null).concat("v"));
                }
                int i4 = lh1.b;
                ebc K2 = ebc.K(lh1.class);
                K2.m = M0;
                K2.n = spannableStringBuilder;
                arrayList.add(K2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = jh1.b;
                    ebc K3 = ebc.K(jh1.class);
                    K3.H = obj;
                    K3.s = true;
                    arrayList.add(K3);
                }
                if (e.d || e.h) {
                    arrayList.add(ebc.p(29));
                    arrayList.add(ebc.p(29));
                    arrayList.add(ebc.p(29));
                }
                arrayList.add(ebc.B(3, null));
            }
            do2 do2Var = new do2(R.drawable.arrow_more, 0);
            do2Var.f = true;
            do2Var.I = 0.6f;
            do2Var.J = 0.6f;
            spannableString.setSpan(do2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new hh1(this, i3, ku0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = lh1.b;
            ebc K22 = ebc.K(lh1.class);
            K22.m = M0;
            K22.n = spannableStringBuilder;
            arrayList.add(K22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.B(3, null));
        }
        arrayList.add(ebc.k(this.V));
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

    public final void F0(TLObject tLObject, ie ieVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            ku0 g = ku0.g(this.currentAccount);
            long j = this.S;
            hu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            ye7.t1(i).k4(connectedstarrefbots.users, false);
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
            op7.f(i).k(op7.N3, Long.valueOf(d.b));
            d.a();
            iu0 e = ku0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        ieVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ie ieVar = new ie(3, null, getParentActivity());
        ieVar.q(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = ye7.t1(this.currentAccount).k1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new qm(this, ieVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = nd6.M0(2131748729, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131748728, nec.r(user)));
        alertDialog$Builder.j(nd6.M0(2131748727, null), new h11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        wb wbVar = this.W;
        if (wbVar != null) {
            Object obj = wbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(connectedbotstarref.bot_id));
                bw5 I = bw5.I(this, view);
                I.k(R.drawable.msg_bot, nd6.M0(2131746403, null), new z31(this, Y1, (byte) 21), Y1.bot_has_main_app);
                I.k(R.drawable.msg_bot, nd6.M0(2131752861, null), new z31(this, connectedbotstarref, (byte) 22), !Y1.bot_has_main_app);
                I.b(R.drawable.msg_link2, nd6.M0(2131751695, null), new tv0(this, connectedbotstarref, Y1, (byte) 17), false);
                I.l(R.drawable.msg_leave, new rb7(this, context, Y1, connectedbotstarref, (byte) 23), nd6.M0(2131748727, null), !connectedbotstarref.revoked, true);
                I.W(5);
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = hm.L(238.0f);
        byte b = 4;
        w72 w72Var = new w72(context, b);
        this.V = w72Var;
        asb.h(brb.i5, null, w72Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        ku4Var.setImportantForAccessibility(4);
        au4 au4Var = this.U.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, dve.d(op7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(nd6.M0(2131752415, null), hm.S2(nd6.M0(2131752416, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new h11((Object) this, (Object) context, (byte) 8));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setOnScrollListener(new y(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb wbVar;
        int i3 = op7.N3;
        long j = this.S;
        if (i != i3) {
            if (i == op7.M3 && ((Long) objArr[0]).longValue() == j && (wbVar = this.W) != null) {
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
            ku0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // e35
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = wbVar;
        return wbVar;
    }

    @Override // e35
    public final zxa m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 1);
        vbVar.c();
        return vbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.N3);
        op7.f(this.currentAccount).b(this, op7.M3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.N3);
        op7.f(this.currentAccount).n(this, op7.M3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
