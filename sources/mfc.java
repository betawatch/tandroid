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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mfc extends yx0 {
    public final Drawable h1;
    public final lfc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfc(Context context, wh0 wh0Var) {
        super(context, false);
        final byte b = 0;
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.h5, false), PorterDuff.Mode.MULTIPLY));
        hdb hdbVar = new hdb((byte) 7, context, this);
        hdbVar.setWillNotDraw(false);
        this.b = hdbVar;
        lfc lfcVar = new lfc(this, context);
        this.i1 = lfcVar;
        final byte b2 = 1;
        lfcVar.setFillViewport(true);
        lfcVar.setWillNotDraw(false);
        lfcVar.setClipToPadding(false);
        lfcVar.setVerticalScrollBarEnabled(false);
        hdbVar.addView(lfcVar, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        lfcVar.addView(linearLayout, uxe.x(-1, -2, 51));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 20.0f);
        int i = ctb.j5;
        textView.setTextColor(ctb.w0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(ve6.M0(2131754214, null));
        linearLayout.addView(textView, uxe.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(ctb.w0(null, ctb.r5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new cl((byte) 0));
        int i2 = ctb.k5;
        textView2.setLinkTextColor(ctb.w0(null, i2, false));
        textView2.setText(ve6.a0(null, null, 2131754227, wh0Var.b, Integer.valueOf(wh0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, uxe.t(-2, -2, 49, 23, 0, 23, 5));
        String str = wh0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(ctb.w0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new cl((byte) 0));
            textView3.setLinkTextColor(ctb.w0(null, i2, false));
            textView3.setText(zw3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            nr7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, uxe.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
        layoutParams.bottomMargin = gl.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(ctb.w0(null, ctb.V5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        hdbVar.addView(view, layoutParams);
        o51 o51Var = new o51(null, context, true);
        File g = a.a.g();
        if (g != null) {
            o51Var.i(ve6.a0(null, null, 2131754210, new Object[0]), false, true);
            o51Var.setOnClickListener(new gnb(this, g, (byte) 10));
        } else {
            o51Var.i(ve6.a0(null, null, 2131754212, new Object[0]), false, true);
            o51Var.setOnClickListener(new View.OnClickListener(this) { // from class: kfc
                public final /* synthetic */ mfc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    mfc mfcVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            zh0.e().b(false);
                            mfcVar.dismiss();
                            break;
                        default:
                            mfcVar.dismiss();
                            break;
                    }
                }
            });
        }
        hdbVar.addView(o51Var, uxe.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        o51 o51Var2 = new o51(null, context, false);
        o51Var2.i(ve6.M0(2131754209, null), false, true);
        o51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kfc
            public final /* synthetic */ mfc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                mfc mfcVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        zh0.e().b(false);
                        mfcVar.dismiss();
                        break;
                    default:
                        mfcVar.dismiss();
                        break;
                }
            }
        });
        hdbVar.addView(o51Var2, uxe.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final void y0(boolean z) {
        Integer num;
        View view = this.k1;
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
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.j1.setDuration(150L);
        this.j1.addListener(new c6a((byte) 13, this, z));
        this.j1.start();
    }

    public final void z0() {
        View childAt = this.l1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - gl.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - gl.M(113.0f))) {
            y0(false);
        } else {
            y0(true);
        }
        if (this.m1 != max) {
            this.m1 = max;
            this.i1.invalidate();
        }
    }
}
