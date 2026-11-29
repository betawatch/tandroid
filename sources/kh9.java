// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kh9 extends nz0 {
    public final LinearLayout S1;
    public final do2 T1;
    public final n86 U1;
    public ncc V1;

    public kh9(Context context, boolean z, wqb wqbVar, y0 y0Var) {
        super(context, null, false, false, wqbVar);
        wqb wqbVar2;
        J();
        this.u1 = 0.2f;
        final byte b = 1;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = brb.Fi;
        paint.setColor(brb.v0(i, wqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        t49Var.setScaleType(scaleType);
        t49Var.setImageResource(R.drawable.large_ads_info);
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = brb.K(hm.L(80.0f), brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        t49Var.setBackground(K);
        asb.j(t49Var, K, M, null, wqbVar);
        frameLayout.addView(t49Var, dve.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView.setContentDescription(nd6.M0(2131754834, null));
            imageView.setScaleType(scaleType);
            asb.s(imageView, brb.r5, null, PorterDuff.Mode.SRC_ATOP);
            int i2 = brb.i6;
            hg0 f0 = brb.f0(brb.w0(null, i2, false), 1, -1);
            wrb M2 = asb.M(i2);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, M2, null);
            wqbVar2 = wqbVar;
            imageView.setOnClickListener(new ch((Object) this, (Object) y0Var, (Object) wqbVar, (Object) imageView, (byte) 16));
            frameLayout.addView(imageView, dve.d(24, 24.0f, 53, 12.0f, 14.0f, 14.0f, 12.0f));
        } else {
            wqbVar2 = wqbVar;
        }
        linearLayout.addView(frameLayout, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131754939, null));
        textView.setTypeface(hm.o());
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar2);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        TextView m = um8.m(linearLayout, textView, dve.t(-2, -2, 1, 22, 14, 22, 0), context);
        m.setText(nd6.M0(2131745739, null));
        asb.X(m, i3, wqbVar2);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        linearLayout.addView(m, dve.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new xt8(this, context, R.drawable.menu_privacy, nd6.M0(z ? 2131745735 : 2131745736, null), nd6.M0(z ? 2131745737 : 2131745738, null)), dve.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        linearLayout.addView(new xt8(this, context, R.drawable.menu_feature_split, nd6.M0(z ? 2131745731 : 2131745732, null), nd6.M0(z ? 2131745733 : 2131745734, null)), dve.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        String a0 = nd6.a0(null, null, z ? 2131745729 : 2131745730, Integer.valueOf(ye7.t1(aec.t0).m4.b2.f()));
        int i4 = brb.Xc;
        linearLayout.addView(new xt8(this, context, R.drawable.menu_feature_noads, nd6.M0(2131745728, null), hm.N2(a0, i4, 0, new Runnable(this) { // from class: jh9
            public final /* synthetic */ kh9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                kh9 kh9Var = this.b;
                switch (b3) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                            kh9Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        kh9Var.dismiss();
                        m11.u(kh9Var.getContext(), nd6.M0(2131746313, null));
                        break;
                }
            }
        }, null)), dve.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        asb.h(brb.d7, wqbVar2, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(hm.L(24.0f), hm.L(20.0f), hm.L(24.0f), hm.L(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(nd6.M0(z ? 2131745723 : 2131745724, null));
        textView2.setTypeface(hm.o());
        asb.X(textView2, i3, wqbVar2);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        linearLayout.addView(textView2, dve.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder S2 = hm.S2(nd6.M0(z ? 2131745726 : 2131745727, null));
        SpannableStringBuilder N2 = hm.N2(nd6.M0(2131745725, null), i4, 0, new Runnable(this) { // from class: jh9
            public final /* synthetic */ kh9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                kh9 kh9Var = this.b;
                switch (b3) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
                            kh9Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        kh9Var.dismiss();
                        m11.u(kh9Var.getContext(), nd6.M0(2131746313, null));
                        break;
                }
            }
        }, null);
        SpannableString spannableString = new SpannableString(">");
        do2 do2Var = new do2(R.drawable.attach_arrow_right, 0);
        this.T1 = do2Var;
        do2Var.y = brb.w0(null, i4, false);
        do2Var.I = 0.7f;
        do2Var.J = 0.7f;
        do2Var.F = hm.L(12.0f);
        do2Var.s = 1.0f;
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder G2 = hm.G2(hm.G2(S2, N2, "%1$s"), spannableString, ">");
        n86 n86Var = new n86(context, null);
        this.U1 = n86Var;
        n86Var.setText(G2);
        asb.X(n86Var, i3, wqbVar2);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(1);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        linearLayout.addView(n86Var, dve.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView3 = new TextView(context);
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView3, brb.Ji, wqbVar2);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 14.0f);
        textView3.setText(nd6.M0(2131745740, null));
        hg0 e = sqb.e(brb.v0(i, wqbVar2), 6.0f);
        wrb M3 = asb.M(i);
        wrb e2 = asb.e(i);
        textView3.setBackground(e);
        asb.j(textView3, e, M3, e2, wqbVar2);
        textView3.setOnClickListener(new uo8(this, (byte) 11));
        linearLayout.addView(textView3, dve.t(-1, 48, 0, 14, 22, 14, 14));
        this.V1.O(false);
    }

    public static kh9 Z0(Context context, e eVar, boolean z, wqb wqbVar, y0 y0Var) {
        kh9 kh9Var = new kh9(context, z, wqbVar, y0Var);
        if (eVar == null) {
            kh9Var.show();
            return kh9Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(kh9Var);
        }
        return kh9Var;
    }

    public static void a1(zv1 zv1Var, wqb wqbVar, Context context) {
        Z0(context, zv1Var, false, wqbVar, null);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new tl8(this, (byte) 10), this.J0);
        this.V1 = nccVar;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131754939, null);
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            do2 do2Var = this.T1;
            if (do2Var != null) {
                do2Var.y = brb.w0(null, brb.Xc, false);
                n86 n86Var = this.U1;
                if (n86Var != null) {
                    n86Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
