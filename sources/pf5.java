// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pf5 extends nz0 {
    public final /* synthetic */ byte R1 = 2;
    public final LinearLayout S1;
    public jgf T1;

    public pf5(Activity activity, ave aveVar, hf9 hf9Var) {
        super((Context) activity, (e) null, false, false, aveVar);
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = eve.xi;
        paint.setColor(eve.u0(i, aveVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        p39 p39Var = new p39(getContext());
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.setImageResource(R.drawable.large_ads_info);
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = eve.I(pm.M(80.0f), eve.u0(i, aveVar));
        bwe M = fwe.M(i);
        p39Var.setBackground(I);
        fwe.j(p39Var, I, M, null, aveVar);
        frameLayout.addView(p39Var, f2i.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(md6.M0(2131745354, null));
        textView.setTypeface(pm.o());
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, f2i.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(md6.M0(2131745355, null));
        fwe.X(textView2, i2, aveVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, f2i.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new eg8(this, activity, R.drawable.menu_privacy, md6.M0(2131745362, null), (CharSequence) md6.M0(2131745363, null)), f2i.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = yhf.h(this.a).p();
        linearLayout.addView(new eg8(this, activity, R.drawable.menu_feature_noads, md6.M0(2131745359, null), (CharSequence) pm.I2(pm.S2(md6.M0(p ? 2131745360 : 2131745361, null), -1, 0, new pq6((Object) this, p, (Object) hf9Var, (byte) 23), null), true)), f2i.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        fwe.h(eve.X6, aveVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(pm.M(24.0f), pm.M(20.0f), pm.M(24.0f), pm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(md6.M0(2131745356, null));
        textView3.setTypeface(pm.o());
        fwe.X(textView3, i2, aveVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, f2i.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = pm.L2(pm.X2(md6.M0(2131745357, null)), pm.I2(pm.S2(md6.M0(2131745358, null), -1, 0, new vf9(this, (byte) 19), null), true), "%1$s");
        x76 x76Var = new x76(activity, null);
        x76Var.setText(L2);
        fwe.X(x76Var, i2, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(1);
        x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(x76Var, f2i.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(textView4, eve.Bi, aveVar);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(md6.M0(2131745353, null));
        km9 e = wue.e(eve.u0(i, aveVar), 24.0f);
        bwe M2 = fwe.M(i);
        bwe e2 = fwe.e(i);
        textView4.setBackground(e);
        fwe.j(textView4, e, M2, e2, aveVar);
        textView4.setOnClickListener(new cl8(this, (byte) 20));
        linearLayout.addView(textView4, f2i.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static ct8 U0(Activity activity, TLObject tLObject, int i) {
        ct8 ct8Var = new ct8(activity);
        ct8Var.setRoundRadius(i / 2);
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        ct8Var.setImageDrawable(md0Var);
        ct8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return ct8Var;
    }

    public static pf5 V0(Context context, e eVar, ave aveVar, x0 x0Var) {
        pf5 pf5Var = new pf5(context, aveVar, x0Var);
        if (eVar == null) {
            pf5Var.show();
            return pf5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(pf5Var);
        }
        return pf5Var;
    }

    public static void W0(ku1 ku1Var, ave aveVar, Context context) {
        V0(context, ku1Var, aveVar, null);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        switch (this.R1) {
            case 0:
                jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new zu4((Object) this, (byte) 10), this.K0);
                this.T1 = jgfVar;
                jgfVar.r = false;
                return jgfVar;
            case 1:
                jgf jgfVar2 = new jgf(a89Var, getContext(), this.a, 0, true, new uk8(this, (byte) 12), this.K0);
                this.T1 = jgfVar2;
                return jgfVar2;
            default:
                jgf jgfVar3 = new jgf(a89Var, getContext(), this.a, 0, true, new uk8(this, (byte) 17), this.K0);
                this.T1 = jgfVar3;
                return jgfVar3;
        }
    }

    @Override // nz0
    public final CharSequence F0() {
        switch (this.R1) {
        }
        return md6.M0(2131754939, null);
    }

    public pf5(Activity activity, ave aveVar, w8d w8dVar, TLObject tLObject, zc2 zc2Var) {
        super(activity, null, false, false, 1, aveVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        ct8 U0 = U0(activity, w8dVar, pm.M(60.0f));
        ct8 U02 = U0(activity, tLObject, pm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        fwe.s(imageView, eve.t6, aveVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, f2i.o(60, 60));
        linearLayout2.addView(imageView, f2i.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, f2i.o(60, 60));
        frameLayout.addView(linearLayout2, f2i.e(-2, -2, 17));
        linearLayout.addView(frameLayout, f2i.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(md6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = eve.A6;
        fwe.X(textView, i, aveVar);
        linearLayout.addView(textView, f2i.t(-1, -2, 17, 20, 0, 20, 6));
        String t = pth.t(w8dVar);
        String t2 = pth.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        s98.p(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, i, aveVar);
        textView2.setLineSpacing(pm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, f2i.t(-1, -2, 17, 24, 0, 24, 29));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.f();
        e61Var.i(md6.a0(null, null, 2131749010, t2), false, true);
        e61Var.setOnClickListener(new sf3(this, zc2Var, (byte) 28));
        linearLayout.addView(e61Var, f2i.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        e61 e61Var2 = new e61(aveVar, activity, true);
        e61Var2.f();
        e61Var2.e();
        e61Var2.i(md6.a0(null, null, 2131749013, t), false, true);
        e61Var2.setOnClickListener(new gz4(this, (byte) 13));
        linearLayout.addView(e61Var2, f2i.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        a89 a89Var = this.m1;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf5(Context context, ave aveVar, x0 x0Var) {
        super(context, (e) null, false, false, aveVar);
        ave aveVar2;
        final byte b = 1;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new l56(context, context), f2i.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        fwe.s(imageView, eve.g6, null, PorterDuff.Mode.SRC_IN);
        int i = eve.c6;
        imageView.setBackground(eve.d0(eve.u0(i, aveVar), 1, -1));
        imageView.setContentDescription(md6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: cf9
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pf5 pf5Var = this.b;
                switch (b3) {
                    case 0:
                        pf5Var.dismiss();
                        break;
                    default:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746149, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, f2i.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(md6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            fwe.s(imageView2, eve.l5, null, PorterDuff.Mode.SRC_ATOP);
            km9 d0 = eve.d0(eve.v0(null, i, false), 1, -1);
            bwe M = fwe.M(i);
            imageView2.setBackground(d0);
            fwe.j(imageView2, d0, null, M, null);
            aveVar2 = aveVar;
            imageView2.setOnClickListener(new xh((Object) this, (Object) x0Var, (Object) aveVar, (Object) imageView2, (byte) 17));
            frameLayout.addView(imageView2, f2i.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            aveVar2 = aveVar;
        }
        linearLayout.addView(frameLayout, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, jq7.q1));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131754335, null));
        textView.setTypeface(pm.o());
        fwe.X(textView, eve.A6, aveVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, f2i.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = md6.M0(2131754337, null);
        int i2 = eve.k6;
        linearLayout.addView(new eg8(this, context, R.drawable.ads_info_lock, md6.M0(2131754336, null), pm.S2(M0, i2, 0, new Runnable(this) { // from class: df9
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                pf5 pf5Var = this.b;
                switch (b3) {
                    case 0:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746314, null));
                        break;
                    default:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746149, null));
                        break;
                }
            }
        }, null)), f2i.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new eg8(this, context, R.drawable.ads_info_target, md6.M0(2131754338, null), md6.M0(2131754339, null)), f2i.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new eg8(this, context, R.drawable.ads_info_rocket, md6.M0(2131754340, null), pm.S2(md6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: df9
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                pf5 pf5Var = this.b;
                switch (b3) {
                    case 0:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746314, null));
                        break;
                    default:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746149, null));
                        break;
                }
            }
        }, null)), f2i.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ef9 ef9Var = new ef9(context, aveVar2, fArr);
        e61 g = dja.g(24, aveVar2, context, true);
        g.i(md6.M0(2131754342, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) { // from class: cf9
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pf5 pf5Var = this.b;
                switch (b3) {
                    case 0:
                        pf5Var.dismiss();
                        break;
                    default:
                        pf5Var.dismiss();
                        i4h.u(pf5Var.getContext(), md6.M0(2131746149, null));
                        break;
                }
            }
        });
        ef9Var.addView(g, f2i.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        ef9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(ef9Var, f2i.e(-1, 84, 87));
        a89 a89Var = this.m1;
        a89Var.setPadding(a89Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), pm.M(76.0f));
        this.m1.setClipToPadding(false);
        byte b3 = 8;
        qv8 qv8Var = new qv8(this, fArr, ef9Var, b3);
        this.m1.l(new d67(qv8Var, (byte) 20));
        this.m1.addOnLayoutChangeListener(new fl1(qv8Var, b3));
        this.T1.O(false);
    }
}
