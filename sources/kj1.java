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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kj1 extends ad5 implements m28 {
    public final long V;
    public FrameLayout W;
    public j25 X;
    public fa2 Y;
    public zb Z;

    public kj1(long j) {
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
    public static void R0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, bqd bqdVar, boolean z) {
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
        final d01 h = dd9.h(1, bqdVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = dd9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, hyg.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var2 = new vg0(context);
        vg0Var2.setRoundRadius(an.M(30.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.q(b2);
        vg0Var2.g(b2, je0Var);
        y4h.a(vg0Var2);
        frameLayout2.addView(vg0Var2, hyg.e(60, 60, q28.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = an.M(10.0f);
            int i2 = fqd.b5;
            ShapeDrawable Z = fqd.Z(M, fqd.u0(i2, bqdVar));
            drd M2 = hrd.M(i2);
            frameLayout3.setBackground(Z);
            hrd.j(frameLayout3, Z, M2, null, bqdVar);
            frameLayout3.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = an.M(10.0f);
            int i3 = fqd.dk;
            ShapeDrawable Z2 = fqd.Z(M3, fqd.u0(i3, bqdVar));
            drd M4 = hrd.M(i3);
            textView2.setBackground(Z2);
            hrd.j(textView2, Z2, M4, null, bqdVar);
            textView2.setTypeface(an.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) xhb.Q0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(xhb.c1(sb.toString(), 0.75f, new gr2[1]));
            frameLayout3.addView(textView2, hyg.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView l = jl4.l(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l.setScaleType(scaleType);
        l.setTranslationX(-an.M(2.0825f));
        int i4 = fqd.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(l, i4, bqdVar, mode);
        frameLayout.addView(l, hyg.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, hyg.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        vg0 vg0Var3 = new vg0(context);
        vg0Var3.setRoundRadius(an.M(30.0f));
        frameLayout4.addView(vg0Var3, hyg.e(60, 60, q28.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = an.M(10.0f);
        int i5 = fqd.b5;
        Drawable Z3 = fqd.Z(M5, fqd.u0(i5, bqdVar));
        drd M6 = hrd.M(i5);
        frameLayout5.setBackground(Z3);
        hrd.j(frameLayout5, Z3, M6, null, bqdVar);
        frameLayout5.setPadding(an.M(1.33f), an.M(1.33f), an.M(1.33f), an.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = an.M(10.0f);
        int i6 = fqd.xi;
        Drawable Z4 = fqd.Z(M7, fqd.u0(i6, bqdVar));
        drd M8 = hrd.M(i6);
        textView3.setBackground(Z4);
        hrd.j(textView3, Z4, M8, null, bqdVar);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(an.M(5.33f), 0, an.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.R0(starrefprogram.commission_permille)));
        gr2 gr2Var = new gr2(R.drawable.msg_link_1, 0);
        gr2Var.L = 0.65f;
        gr2Var.M = 0.65f;
        gr2Var.K = 0.7f;
        float M9 = an.M(-2.0f);
        float M10 = an.M(0.0f);
        gr2Var.r = M9;
        gr2Var.s = M10;
        spannableString.setSpan(gr2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, hyg.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, hyg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = fqd.A6;
        hrd.X(textView4, i7, bqdVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(oo6.M0(2131752431, null));
        textView4.setTypeface(an.o());
        j2.addView(textView4, hyg.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = an.M(28.0f);
        int i8 = fqd.U6;
        ShapeDrawable Z5 = fqd.Z(M11, fqd.u0(i8, bqdVar));
        drd M12 = hrd.M(i8);
        linearLayout2.setBackground(Z5);
        hrd.j(linearLayout2, Z5, M12, null, bqdVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        hrd.X(textView5, i7, bqdVar);
        textView5.setText(oo6.a0(null, null, 2131752430, cm3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, hyg.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = fqd.l5;
        hrd.s(imageView, i9, bqdVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, hyg.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, hyg.t(-2, 28, 1, 4, 0, 4, 0));
        y4h.a(linearLayout2);
        TextView textView6 = new TextView(context);
        hrd.X(textView6, i7, bqdVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        q28.i(textView6);
        SpannableString spannableString2 = new SpannableString(xhb.Q0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new wae(an.o()), 0, spannableString2.length(), 33);
        textView6.setText(xhb.j1(false, oo6.V(null, null, 2131752440, spannableString2), 0.725f, null));
        TextView l2 = dd9.l(j2, textView6, hyg.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        hrd.X(l2, i7, bqdVar);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        q28.i(l2);
        String r = nee.r(b2);
        String R0 = fc.R0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = oo6.M0(2131752438, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = oo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = R0;
                objArr[2] = G;
                l2.setText(o24.m(an.X2(oo6.a0(null, null, 2131752439, objArr)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(l2, hyg.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    hrd.X(textView7, i7, bqdVar);
                    textView7.setTextSize(1, 14.0f);
                    dd9.p(textView7, 17, null, 2131752423);
                    j2.addView(textView7, hyg.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = fqd.Z(an.M(28.0f), fqd.u0(i8, bqdVar));
                    drd M13 = hrd.M(i8);
                    linearLayout3.setBackground(Z6);
                    hrd.j(linearLayout3, Z6, M13, null, bqdVar);
                    int M14 = an.M(28.0f);
                    int u0 = fqd.u0(i8, bqdVar);
                    int u02 = fqd.u0(i8, bqdVar);
                    int i11 = fqd.c6;
                    int s = fqd.s(u02, fqd.u0(i11, bqdVar));
                    f3a h0 = fqd.h0(M14, M14, M14, M14, u0, s, s);
                    drd M15 = hrd.M(i8);
                    drd p = hrd.p(i8, i11);
                    linearLayout3.setBackground(h0);
                    hrd.j(linearLayout3, h0, M15, p, bqdVar);
                    vg0 vg0Var4 = new vg0(context);
                    vg0Var4.setRoundRadius(an.M(14.0f));
                    linearLayout3.addView(vg0Var4, hyg.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    hrd.X(textView8, i7, bqdVar);
                    linearLayout3.addView(textView8, hyg.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    hrd.s(imageView2, i9, bqdVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, hyg.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, hyg.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    vg0Var = vg0Var4;
                    textView = textView8;
                } else {
                    vg0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                y71 y71Var = new y71(bqdVar, context, true);
                y71Var.i(oo6.M0(2131752445, null), false, true);
                j2.addView(y71Var, hyg.o(-1, 48));
                nj6 nj6Var = new nj6(context, bqdVar);
                nj6Var.setText(an.S2(oo6.M0(2131752444, null), -1, 0, new bj1(context, (byte) 0), null));
                nj6Var.setGravity(17);
                nj6Var.setTextSize(1, 12.0f);
                hrd.X(nj6Var, fqd.v6, bqdVar);
                hrd.G(nj6Var, fqd.Rc, bqdVar);
                j2.addView(nj6Var, hyg.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                final byte b = 1;
                vg0Var2.setOnClickListener(new View.OnClickListener() { // from class: ui1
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
                                    T.presentFragment(new fj1(bundle, d01Var));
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
                y71Var.setOnClickListener(new cj1(y71Var, jArr, i, starrefprogram, h, j, z, context, bqdVar, b2));
                h.setOnDismissListener(new h5((byte) 6));
                ek7 ek7Var = new ek7((Object) jArr, i, (Object) vg0Var3, (Object) vg0Var, (Object) textView, (byte) 7);
                ek7Var.run();
                if (linearLayout != null) {
                    bw0.g(i).n();
                    bw0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new wf(i, h, bqdVar, linearLayout4, jArr, ek7Var));
                }
                final byte b3 = 0;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ui1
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
                                    T.presentFragment(new fj1(bundle, d01Var));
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
            G = oo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = R0;
        objArr2[2] = G;
        l2.setText(o24.m(an.X2(oo6.a0(null, null, 2131752439, objArr2)), l2.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(l2, hyg.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        y71 y71Var2 = new y71(bqdVar, context, true);
        y71Var2.i(oo6.M0(2131752445, null), false, true);
        j2.addView(y71Var2, hyg.o(-1, 48));
        nj6 nj6Var2 = new nj6(context, bqdVar);
        nj6Var2.setText(an.S2(oo6.M0(2131752444, null), -1, 0, new bj1(context, (byte) 0), null));
        nj6Var2.setGravity(17);
        nj6Var2.setTextSize(1, 12.0f);
        hrd.X(nj6Var2, fqd.v6, bqdVar);
        hrd.G(nj6Var2, fqd.Rc, bqdVar);
        j2.addView(nj6Var2, hyg.t(-1, -2, 49, 14, 14, 14, 6));
        h.Q = j2;
        final byte b4 = 1;
        vg0Var2.setOnClickListener(new View.OnClickListener() { // from class: ui1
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
                            T.presentFragment(new fj1(bundle, d01Var));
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
        y71Var2.setOnClickListener(new cj1(y71Var2, jArr, i, starrefprogram, h, j, z, context, bqdVar, b2));
        h.setOnDismissListener(new h5((byte) 6));
        ek7 ek7Var2 = new ek7((Object) jArr, i, (Object) vg0Var3, (Object) vg0Var, (Object) textView, (byte) 7);
        ek7Var2.run();
        if (linearLayout != null) {
        }
        final byte b32 = 0;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: ui1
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
                            T.presentFragment(new fj1(bundle, d01Var));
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

    public static d01 S0(Context context, int i, c1c c1cVar, long j, bqd bqdVar) {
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
        c1c c1cVar2;
        if (c1cVar == null || context == null) {
            return null;
        }
        d01 h = dd9.h(1, bqdVar, context, false);
        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(c1cVar.bot_id));
        LinearLayout j2 = dd9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = fqd.I(an.M(40.0f), fqd.u0(c1cVar.revoked ? fqd.fk : fqd.xi, bqdVar));
        drd M = hrd.M(c1cVar.revoked ? fqd.fk : fqd.xi);
        view.setBackground(I);
        hrd.j(view, I, M, null, bqdVar);
        frameLayout.addView(view, hyg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(c1cVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(c1cVar.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(c1cVar.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, hyg.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (c1cVar.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = an.M(50.0f);
            int i5 = fqd.b5;
            Drawable Z = fqd.Z(M2, fqd.u0(i5, bqdVar));
            drd M3 = hrd.M(i5);
            frameLayout2.setBackground(Z);
            hrd.j(frameLayout2, Z, M3, null, bqdVar);
            frameLayout.addView(frameLayout2, hyg.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = fqd.Z(an.M(9.5f), fqd.u0(c1cVar.revoked ? fqd.fk : fqd.dk, bqdVar));
            drd M4 = hrd.M(c1cVar.revoked ? fqd.fk : fqd.dk);
            textView.setBackground(Z2);
            hrd.j(textView, Z2, M4, null, bqdVar);
            textView.setTextColor(-1);
            textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            gr2 gr2Var = new gr2(R.drawable.mini_reply_user, 0);
            gr2Var.L = 0.937f;
            gr2Var.M = 0.937f;
            float f = -an.M(1.33f);
            float M5 = an.M(1.0f);
            gr2Var.r = f;
            gr2Var.s = M5;
            gr2Var.K = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(c1cVar.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, hyg.d(-1, 19.0f, q28.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, hyg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = fqd.A6;
        hrd.X(textView2, i6, bqdVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(oo6.M0(2131752419, null));
        textView2.setTypeface(an.o());
        j2.addView(textView2, hyg.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = an.M(28.0f);
        int i7 = fqd.U6;
        ShapeDrawable Z3 = fqd.Z(M6, fqd.u0(i7, bqdVar));
        drd M7 = hrd.M(i7);
        linearLayout3.setBackground(Z3);
        hrd.j(linearLayout3, Z3, M7, null, bqdVar);
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(14.0f));
        je0 je0Var = new je0((bqd) null);
        linearLayout3.addView(vg0Var, hyg.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        hrd.X(textView3, i6, bqdVar);
        textView3.setText(cm3.k(i, c1cVar.bot_id));
        je0Var.q(b2);
        vg0Var.g(b2, je0Var);
        linearLayout3.addView(textView3, hyg.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = fqd.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView2, i8, bqdVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, hyg.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, hyg.t(-2, 28, 1, 4, 0, 4, 0));
        y4h.a(linearLayout3);
        TextView textView4 = new TextView(context);
        hrd.X(textView4, i6, bqdVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (c1cVar.revoked) {
            textView4.setText(an.X2(oo6.M0(2131752421, null)));
            d01Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = c1cVar.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String R0 = fc.R0(i9);
                String r = nee.r(b2);
                int i10 = c1cVar.duration_months;
                d01Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = oo6.M0(2131752438, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = oo6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = oo6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = R0;
                objArr[1] = r;
                objArr[2] = G2;
                dd9.q(null, null, 2131752422, objArr, textView4);
            } else {
                d01Var = h;
                i2 = i8;
                String R02 = fc.R0(i9);
                String r2 = nee.r(b2);
                int i11 = c1cVar.duration_months;
                if (i11 <= 0) {
                    G = oo6.M0(2131752438, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = oo6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = oo6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = R02;
                objArr2[1] = r2;
                objArr2[2] = G;
                dd9.q(null, null, 2131752420, objArr2, textView4);
            }
        }
        j2.addView(textView4, hyg.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (c1cVar.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            hrd.X(textView5, i6, bqdVar);
            textView5.setTextSize(1, 14.0f);
            dd9.p(textView5, 17, null, 2131752423);
            j2.addView(textView5, hyg.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = fqd.Z(an.M(28.0f), fqd.u0(i7, bqdVar));
            drd M8 = hrd.M(i7);
            linearLayout4.setBackground(Z4);
            hrd.j(linearLayout4, Z4, M8, null, bqdVar);
            vg0 vg0Var2 = new vg0(context);
            vg0Var2.setRoundRadius(an.M(14.0f));
            je0 je0Var2 = new je0((bqd) null);
            linearLayout4.addView(vg0Var2, hyg.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            hrd.X(textView6, i6, bqdVar);
            if (j >= 0) {
                TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(j));
                je0Var2.q(b22);
                vg0Var2.g(b22, je0Var2);
                textView6.setText(nee.r(b22));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                je0Var2.p(O0);
                vg0Var2.g(O0, je0Var2);
                textView6.setText(O0 == null ? "" : O0.title);
            }
            linearLayout4.addView(textView6, hyg.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            hrd.s(imageView3, i2, bqdVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, hyg.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, hyg.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        hrd.X(textView7, i6, bqdVar);
        int M9 = an.M(8.0f);
        int i12 = i4;
        int u0 = fqd.u0(i12, bqdVar);
        int u02 = fqd.u0(i12, bqdVar);
        int i13 = fqd.c6;
        int s = fqd.s(u02, fqd.u0(i13, bqdVar));
        f3a h0 = fqd.h0(M9, M9, M9, M9, u0, s, s);
        drd M10 = hrd.M(i12);
        drd p = hrd.p(i12, i13);
        textView7.setBackground(h0);
        hrd.j(textView7, h0, M10, p, bqdVar);
        textView7.setPadding(an.M(16.0f), an.M(14.66f), an.M(16.0f), an.M(14.66f));
        String str = c1cVar.url;
        byte b = 8;
        textView7.setText((str == null || !str.startsWith("https://")) ? c1cVar.url : c1cVar.url.substring(8));
        j2.addView(textView7, hyg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        y71 y71Var = new y71(bqdVar, context, true);
        if (c1cVar.revoked) {
            y71Var.i(oo6.M0(2131752424, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new gr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) oo6.M0(2131752429, null));
            y71Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(y71Var, hyg.o(-1, 48));
        nj6 nj6Var = new nj6(context, bqdVar);
        long j3 = c1cVar.participants;
        nj6Var.setText(j3 <= 0 ? oo6.a0(null, null, 2131752427, nee.r(b2)) : oo6.G((int) j3, "ChannelAffiliateProgramLinkOpened", nee.r(b2)));
        nj6Var.setGravity(17);
        nj6Var.setTextSize(1, 12.0f);
        hrd.X(nj6Var, fqd.v6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        j2.addView(nj6Var, hyg.t(-1, -2, 49, 14, 12, 14, 2));
        d01 d01Var2 = d01Var;
        d01Var2.Q = j2;
        ol7 ol7Var = new ol7(c1cVar, d01Var2, bqdVar, b2, (byte) 23);
        if (!c1cVar.revoked) {
            textView7.setOnClickListener(new s91(ol7Var, b));
        }
        vi1 vi1Var = new vi1(c1cVar, i, d01Var2, context, j, bqdVar, ol7Var);
        d01 d01Var3 = d01Var2;
        y71Var.setOnClickListener(vi1Var);
        d01Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            bw0.g(i).n();
            bw0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener vi1Var2 = new vi1(i, d01Var3, bqdVar, linearLayout5, j, context, c1cVar);
            d01Var3 = d01Var3;
            c1cVar2 = c1cVar;
            linearLayout5.setOnClickListener(vi1Var2);
        } else {
            c1cVar2 = c1cVar;
        }
        linearLayout.setOnClickListener(new oe1((Object) d01Var3, (Object) c1cVar2, (byte) 1));
        d01Var3.G(fqd.b5);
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
    public final void L0(ArrayList arrayList, kce kceVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) w0(getParentActivity());
        zae zaeVar = new zae(-2);
        zaeVar.c = wbVar;
        arrayList.add(zaeVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, oo6.M0(2131752450, null), oo6.M0(2131752451, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, oo6.M0(2131752448, null), oo6.M0(2131752449, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, oo6.M0(2131752446, null), oo6.M0(2131752447, null)));
        arrayList.add(zae.D(1, null));
        bw0 g = bw0.g(this.currentAccount);
        long j = this.V;
        yv0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(zae.v(oo6.M0(2131752418, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                c1c c1cVar = (c1c) arrayList2.get(i);
                int i2 = gj1.b;
                zae M = zae.M(gj1.class);
                M.H = c1cVar;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(zae.p(29));
                arrayList.add(zae.p(29));
                arrayList.add(zae.p(29));
            }
            arrayList.add(zae.D(2, null));
        }
        zv0 e = bw0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = oo6.M0(2131752417, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) oo6.M0(2131752416, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(oo6.M0(2131752414, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(oo6.M0(2131752413, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(oo6.M0(2131752415, null).concat("v"));
                }
                int i4 = ij1.b;
                zae M2 = zae.M(ij1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = gj1.b;
                    zae M3 = zae.M(gj1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(zae.p(29));
                    arrayList.add(zae.p(29));
                    arrayList.add(zae.p(29));
                }
                arrayList.add(zae.D(3, null));
            }
            gr2 gr2Var = new gr2(R.drawable.arrow_more, 0);
            gr2Var.f = true;
            gr2Var.L = 0.6f;
            gr2Var.M = 0.6f;
            spannableString.setSpan(gr2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new ej1(this, i3, bw0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = ij1.b;
            zae M22 = zae.M(ij1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(zae.p(29));
            arrayList.add(zae.p(29));
            arrayList.add(zae.p(29));
            arrayList.add(zae.D(3, null));
        }
        arrayList.add(zae.k(this.Y));
    }

    public final /* synthetic */ void M0(Context context, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                R0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.V, this.resourceProvider, false);
            } else if (obj instanceof c1c) {
                S0(context, this.currentAccount, (c1c) obj, this.V, this.resourceProvider);
            }
        }
    }

    public final void N0(TLObject tLObject, df dfVar) {
        if (tLObject instanceof tmc) {
            tmc tmcVar = (tmc) tLObject;
            bw0 g = bw0.g(this.currentAccount);
            long j = this.V;
            yv0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            wp7.w1(i).q4(tmcVar.users, false);
            for (int i2 = 0; i2 < tmcVar.connected_bots.size(); i2++) {
                c1c c1cVar = tmcVar.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((c1c) arrayList.get(i3)).bot_id != c1cVar.bot_id) {
                        i3++;
                    } else if (c1cVar.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, c1cVar);
                    }
                }
            }
            q28.f(i).k(q28.S3, Long.valueOf(d.b));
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

    public final void O0(c1c c1cVar) {
        df dfVar = new df(3, null, getParentActivity());
        dfVar.r(200L);
        acd acdVar = new acd();
        acdVar.link = c1cVar.url;
        acdVar.peer = wp7.w1(this.currentAccount).n1(this.V);
        acdVar.revoked = true;
        getConnectionsManager().sendRequest(acdVar, new jn(this, dfVar, (byte) 10));
    }

    public final void P0(Context context, TLRPC.User user, c1c c1cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = oo6.M0(2131748646, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.a0(null, null, 2131748645, nee.r(user)));
        alertDialog$Builder.j(oo6.M0(2131748644, null), new z21((Object) this, (Object) c1cVar, (byte) 9));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean Q0(Context context, View view, int i) {
        zb zbVar = this.Z;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof c1c) {
                c1c c1cVar = (c1c) obj;
                TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(c1cVar.bot_id));
                w66 K = w66.K(this, view);
                K.l(R.drawable.msg_bot, oo6.M0(2131746272, null), new a31(this, b2, (byte) 23), b2.bot_has_main_app);
                K.l(R.drawable.msg_bot, oo6.M0(2131752855, null), new a31(this, c1cVar, (byte) 24), !b2.bot_has_main_app);
                K.b(R.drawable.msg_link2, oo6.M0(2131751685, null), new fy0(this, c1cVar, b2, (byte) 17), false);
                K.m(R.drawable.msg_leave, new ol7(this, context, b2, c1cVar, (byte) 24), oo6.M0(2131748644, null), !c1cVar.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.K = false;
        this.I = an.M(238.0f);
        byte b = 4;
        fa2 fa2Var = new fa2(context, b);
        this.Y = fa2Var;
        hrd.h(fqd.c5, null, fa2Var);
        super.createView(context);
        this.W = new FrameLayout(context);
        j25 j25Var = new j25(context, 1, 3);
        this.X = j25Var;
        j25Var.setImportantForAccessibility(4);
        z15 z15Var = this.X.b;
        z15Var.z = fqd.Ok;
        z15Var.A = fqd.Pk;
        z15Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, hyg.d(q28.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(oo6.M0(2131752409, null), an.X2(oo6.M0(2131752410, null)), this.W, null);
        this.c.setOnItemClickListener(new k0(this, context, b));
        this.c.setOnItemLongClickListener(new z21((Object) this, (Object) context, (byte) 8));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.c.setItemAnimator(kh3Var);
        this.c.setOnScrollListener(new x(this, (byte) 15));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = q28.S3;
        long j = this.V;
        if (i != i3) {
            if (i == q28.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.Z) != null) {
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
        q28.f(this.currentAccount).b(this, q28.S3);
        q28.f(this.currentAccount).b(this, q28.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.S3);
        q28.f(this.currentAccount).n(this, q28.R3);
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        j25 j25Var = this.X;
        if (j25Var != null) {
            j25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j25 j25Var = this.X;
        if (j25Var != null) {
            j25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // ad5
    public final un9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.Z = zbVar;
        return zbVar;
    }

    @Override // ad5
    public final odb u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }
}
