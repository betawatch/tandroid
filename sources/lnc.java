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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lnc extends ry0 {
    public final Drawable h1;
    public final knc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lnc(Context context, vi0 vi0Var) {
        super(context, false);
        final byte b = 0;
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.b5, false), PorterDuff.Mode.MULTIPLY));
        lnb lnbVar = new lnb((byte) 6, context, this);
        lnbVar.setWillNotDraw(false);
        this.b = lnbVar;
        knc kncVar = new knc(this, context);
        this.i1 = kncVar;
        final byte b2 = 1;
        kncVar.setFillViewport(true);
        kncVar.setWillNotDraw(false);
        kncVar.setClipToPadding(false);
        kncVar.setVerticalScrollBarEnabled(false);
        lnbVar.addView(kncVar, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        kncVar.addView(linearLayout, o6f.x(-1, -2, 51));
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 20.0f);
        int i = p0c.d5;
        textView.setTextColor(p0c.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(wi6.M0(2131754214, null));
        linearLayout.addView(textView, o6f.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(p0c.v0(null, p0c.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new xl((byte) 0));
        int i2 = p0c.e5;
        textView2.setLinkTextColor(p0c.v0(null, i2, false));
        textView2.setText(wi6.a0(null, null, 2131754227, vi0Var.b, Integer.valueOf(vi0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, o6f.t(-2, -2, 49, 23, 0, 23, 5));
        String str = vi0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(p0c.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new xl((byte) 0));
            textView3.setLinkTextColor(p0c.v0(null, i2, false));
            textView3.setText(sy3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            xw7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, o6f.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1(), 83);
        layoutParams.bottomMargin = bm.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(p0c.v0(null, p0c.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        lnbVar.addView(view, layoutParams);
        l61 l61Var = new l61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            l61Var.i(wi6.a0(null, null, 2131754210, new Object[0]), false, true);
            l61Var.setOnClickListener(new sub(this, g, (byte) 11));
        } else {
            l61Var.i(wi6.a0(null, null, 2131754212, new Object[0]), false, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: jnc
                public final /* synthetic */ lnc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    lnc lncVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            yi0.e().b(false);
                            lncVar.dismiss();
                            break;
                        default:
                            lncVar.dismiss();
                            break;
                    }
                }
            });
        }
        lnbVar.addView(l61Var, o6f.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        l61 l61Var2 = new l61(null, context, false);
        l61Var2.i(wi6.M0(2131754209, null), false, true);
        l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jnc
            public final /* synthetic */ lnc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                lnc lncVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        yi0.e().b(false);
                        lncVar.dismiss();
                        break;
                    default:
                        lncVar.dismiss();
                        break;
                }
            }
        });
        lnbVar.addView(l61Var2, o6f.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        View childAt = this.l1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - bm.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - bm.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.m1 != max) {
            this.m1 = max;
            this.i1.invalidate();
        }
    }

    public final void z0(boolean z) {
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
        this.j1.addListener(new uma((byte) 11, this, z));
        this.j1.start();
    }
}
