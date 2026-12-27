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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mde extends d01 {
    public final Drawable k1;
    public final lde l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mde(Context context, ek0 ek0Var) {
        super(context, false);
        final byte b = 0;
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.b5, false), PorterDuff.Mode.MULTIPLY));
        brb brbVar = new brb((byte) 7, context, this);
        brbVar.setWillNotDraw(false);
        this.b = brbVar;
        lde ldeVar = new lde(this, context);
        this.l1 = ldeVar;
        final byte b2 = 1;
        ldeVar.setFillViewport(true);
        ldeVar.setWillNotDraw(false);
        ldeVar.setClipToPadding(false);
        ldeVar.setVerticalScrollBarEnabled(false);
        brbVar.addView(ldeVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        ldeVar.addView(linearLayout, hyg.x(-1, -2, 51));
        TextView textView = new TextView(context);
        g09.w(textView, 1, 20.0f);
        int i = fqd.d5;
        textView.setTextColor(fqd.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(oo6.M0(2131754182, null));
        linearLayout.addView(textView, hyg.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(fqd.v0(null, fqd.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new wm((byte) 0));
        int i2 = fqd.e5;
        textView2.setLinkTextColor(fqd.v0(null, i2, false));
        textView2.setText(oo6.a0(null, null, 2131754195, ek0Var.b, Integer.valueOf(ek0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, hyg.t(-2, -2, 49, 23, 0, 23, 5));
        String str = ek0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(fqd.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new wm((byte) 0));
            textView3.setLinkTextColor(fqd.v0(null, i2, false));
            textView3.setText(o24.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            q28.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, hyg.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams.bottomMargin = an.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(fqd.v0(null, fqd.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        brbVar.addView(view, layoutParams);
        y71 y71Var = new y71(null, context, true);
        File g = a.a.g();
        if (g != null) {
            y71Var.i(oo6.a0(null, null, 2131754178, new Object[0]), false, true);
            y71Var.setOnClickListener(new kkd(this, g, (byte) 11));
        } else {
            y71Var.i(oo6.a0(null, null, 2131754180, new Object[0]), false, true);
            y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: kde
                public final /* synthetic */ mde b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    mde mdeVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            hk0.e().b(false);
                            mdeVar.dismiss();
                            break;
                        default:
                            mdeVar.dismiss();
                            break;
                    }
                }
            });
        }
        brbVar.addView(y71Var, hyg.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        y71 y71Var2 = new y71(null, context, false);
        y71Var2.i(oo6.M0(2131754177, null), false, true);
        y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kde
            public final /* synthetic */ mde b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                mde mdeVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        hk0.e().b(false);
                        mdeVar.dismiss();
                        break;
                    default:
                        mdeVar.dismiss();
                        break;
                }
            }
        });
        brbVar.addView(y71Var2, hyg.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    public final void A0() {
        View childAt = this.o1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - an.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - an.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
    }

    @Override // d01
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
        this.m1.addListener(new tya((byte) 10, this, z));
        this.m1.start();
    }
}
