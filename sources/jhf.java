// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jhf extends ny0 {
    public final Drawable k1;
    public final ii2 l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhf(Context context, ej0 ej0Var) {
        super(context, false);
        final byte b = 0;
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = b50.e(context, R.drawable.sheet_shadow_round);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.b5, false), PorterDuff.Mode.MULTIPLY));
        nia niaVar = new nia((byte) 13, context, this);
        niaVar.setWillNotDraw(false);
        this.b = niaVar;
        final byte b2 = 1;
        ii2 ii2Var = new ii2(this, context, b2);
        this.l1 = ii2Var;
        ii2Var.setFillViewport(true);
        ii2Var.setWillNotDraw(false);
        ii2Var.setClipToPadding(false);
        ii2Var.setVerticalScrollBarEnabled(false);
        niaVar.addView(ii2Var, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        ii2Var.addView(linearLayout, f2i.x(-1, -2, 51));
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 20.0f);
        int i = eve.d5;
        textView.setTextColor(eve.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(md6.M0(2131754182, null));
        linearLayout.addView(textView, f2i.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(eve.v0(null, eve.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new lm((byte) 0));
        int i2 = eve.e5;
        textView2.setLinkTextColor(eve.v0(null, i2, false));
        textView2.setText(md6.a0(null, null, 2131754195, ej0Var.b, Integer.valueOf(ej0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, f2i.t(-2, -2, 49, 23, 0, 23, 5));
        String str = ej0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(eve.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new lm((byte) 0));
            textView3.setLinkTextColor(eve.v0(null, i2, false));
            textView3.setText(lw3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            jq7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, f2i.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams.bottomMargin = pm.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(eve.v0(null, eve.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        niaVar.addView(view, layoutParams);
        e61 e61Var = new e61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            e61Var.i(md6.a0(null, null, 2131754178, new Object[0]), false, true);
            e61Var.setOnClickListener(new ppe(this, g, (byte) 10));
        } else {
            e61Var.i(md6.a0(null, null, 2131754180, new Object[0]), false, true);
            e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ihf
                public final /* synthetic */ jhf b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    jhf jhfVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            hj0.e().b(false);
                            jhfVar.dismiss();
                            break;
                        default:
                            jhfVar.dismiss();
                            break;
                    }
                }
            });
        }
        niaVar.addView(e61Var, f2i.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        e61 e61Var2 = new e61(null, context, false);
        e61Var2.i(md6.M0(2131754177, null), false, true);
        e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ihf
            public final /* synthetic */ jhf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                jhf jhfVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        hj0.e().b(false);
                        jhfVar.dismiss();
                        break;
                    default:
                        jhfVar.dismiss();
                        break;
                }
            }
        });
        niaVar.addView(e61Var2, f2i.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void A0() {
        View childAt = this.o1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - pm.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - pm.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        Integer num;
        View view = this.n1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.m1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.m1.setDuration(150L);
        this.m1.addListener(new qfa(this, z, (byte) 10));
        this.m1.start();
    }
}
