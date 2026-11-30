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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class adc extends nx0 {
    public final Drawable l1;
    public final zcc m1;
    public AnimatorSet n1;
    public final View o1;
    public final LinearLayout p1;
    public int q1;
    public final int[] r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adc(Context context, mh0 mh0Var) {
        super(context, false);
        final byte b = 0;
        this.r1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.v0 = false;
        this.w0 = false;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.l1 = e;
        e.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.h5, false), PorterDuff.Mode.MULTIPLY));
        wab wabVar = new wab((byte) 7, context, this);
        wabVar.setWillNotDraw(false);
        this.b = wabVar;
        zcc zccVar = new zcc(this, context);
        this.m1 = zccVar;
        final byte b2 = 1;
        zccVar.setFillViewport(true);
        zccVar.setWillNotDraw(false);
        zccVar.setClipToPadding(false);
        zccVar.setVerticalScrollBarEnabled(false);
        wabVar.addView(zccVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.p1 = linearLayout;
        linearLayout.setOrientation(1);
        zccVar.addView(linearLayout, que.x(-1, -2, 51));
        TextView textView = new TextView(context);
        km8.v(textView, 1, 20.0f);
        int i = pqb.j5;
        textView.setTextColor(pqb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(sc6.M0(2131754214, null));
        linearLayout.addView(textView, que.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(pqb.w0(null, pqb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new cl((byte) 0));
        int i2 = pqb.k5;
        textView2.setLinkTextColor(pqb.w0(null, i2, false));
        textView2.setText(sc6.a0(null, null, 2131754227, mh0Var.b, Integer.valueOf(mh0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, que.t(-2, -2, 49, 23, 0, 23, 5));
        String str = mh0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(pqb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new cl((byte) 0));
            textView3.setLinkTextColor(pqb.w0(null, i2, false));
            textView3.setText(yv3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            ep7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, que.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
        layoutParams.bottomMargin = gl.M(130.0f);
        View view = new View(context);
        this.o1 = view;
        view.setBackgroundColor(pqb.w0(null, pqb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        wabVar.addView(view, layoutParams);
        d51 d51Var = new d51(null, context, true);
        File g = a.a.g();
        if (g != null) {
            d51Var.i(sc6.a0(null, null, 2131754210, new Object[0]), false, true);
            d51Var.setOnClickListener(new slb(this, g, (byte) 9));
        } else {
            d51Var.i(sc6.a0(null, null, 2131754212, new Object[0]), false, true);
            d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: ycc
                public final /* synthetic */ adc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    adc adcVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            ph0.e().b(false);
                            adcVar.dismiss();
                            break;
                        default:
                            adcVar.dismiss();
                            break;
                    }
                }
            });
        }
        wabVar.addView(d51Var, que.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        d51 d51Var2 = new d51(null, context, false);
        d51Var2.i(sc6.M0(2131754209, null), false, true);
        d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ycc
            public final /* synthetic */ adc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                adc adcVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        ph0.e().b(false);
                        adcVar.dismiss();
                        break;
                    default:
                        adcVar.dismiss();
                        break;
                }
            }
        });
        wabVar.addView(d51Var2, que.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        Integer num;
        View view = this.o1;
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
        AnimatorSet animatorSet = this.n1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.n1.setDuration(150L);
        this.n1.addListener(new t3a((byte) 13, this, z));
        this.n1.start();
    }

    public final void F0() {
        View childAt = this.p1.getChildAt(0);
        int[] iArr = this.r1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - gl.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - gl.M(113.0f))) {
            E0(false);
        } else {
            E0(true);
        }
        if (this.q1 != max) {
            this.q1 = max;
            this.m1.invalidate();
        }
    }
}
