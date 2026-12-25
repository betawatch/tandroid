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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kuc extends h01 {
    public final Drawable k1;
    public final juc l1;
    public AnimatorSet m1;
    public final View n1;
    public final LinearLayout o1;
    public int p1;
    public final int[] q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kuc(Context context, hk0 hk0Var) {
        super(context, false);
        final byte b = 0;
        this.q1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.w0 = false;
        this.x0 = false;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.k1 = e;
        e.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.b5, false), PorterDuff.Mode.MULTIPLY));
        irb irbVar = new irb((byte) 7, context, this);
        irbVar.setWillNotDraw(false);
        this.b = irbVar;
        juc jucVar = new juc(this, context);
        this.l1 = jucVar;
        final byte b2 = 1;
        jucVar.setFillViewport(true);
        jucVar.setWillNotDraw(false);
        jucVar.setClipToPadding(false);
        jucVar.setVerticalScrollBarEnabled(false);
        irbVar.addView(jucVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.o1 = linearLayout;
        linearLayout.setOrientation(1);
        jucVar.addView(linearLayout, eff.x(-1, -2, 51));
        TextView textView = new TextView(context);
        k09.w(textView, 1, 20.0f);
        int i = d7c.d5;
        textView.setTextColor(d7c.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(uo6.M0(2131754182, null));
        linearLayout.addView(textView, eff.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(d7c.v0(null, d7c.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new ym((byte) 0));
        int i2 = d7c.e5;
        textView2.setLinkTextColor(d7c.v0(null, i2, false));
        textView2.setText(uo6.a0(null, null, 2131754195, hk0Var.b, Integer.valueOf(hk0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, eff.t(-2, -2, 49, 23, 0, 23, 5));
        String str = hk0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(d7c.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new ym((byte) 0));
            textView3.setLinkTextColor(d7c.v0(null, i2, false));
            textView3.setText(s24.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            v28.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, eff.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams.bottomMargin = cn.M(130.0f);
        View view = new View(context);
        this.n1 = view;
        view.setBackgroundColor(d7c.v0(null, d7c.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        irbVar.addView(view, layoutParams);
        d81 d81Var = new d81(null, context, true);
        File g = a.a.g();
        if (g != null) {
            d81Var.i(uo6.a0(null, null, 2131754178, new Object[0]), false, true);
            d81Var.setOnClickListener(new i1c(this, g, (byte) 11));
        } else {
            d81Var.i(uo6.a0(null, null, 2131754180, new Object[0]), false, true);
            d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: iuc
                public final /* synthetic */ kuc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    kuc kucVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            kk0.e().b(false);
                            kucVar.dismiss();
                            break;
                        default:
                            kucVar.dismiss();
                            break;
                    }
                }
            });
        }
        irbVar.addView(d81Var, eff.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        d81 d81Var2 = new d81(null, context, false);
        d81Var2.i(uo6.M0(2131754177, null), false, true);
        d81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: iuc
            public final /* synthetic */ kuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                kuc kucVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        kk0.e().b(false);
                        kucVar.dismiss();
                        break;
                    default:
                        kucVar.dismiss();
                        break;
                }
            }
        });
        irbVar.addView(d81Var2, eff.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void A0() {
        View childAt = this.o1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - cn.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - cn.M(113.0f))) {
            z0(false);
        } else {
            z0(true);
        }
        if (this.p1 != max) {
            this.p1 = max;
            this.l1.invalidate();
        }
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
        this.m1.addListener(new kta((byte) 11, this, z));
        this.m1.start();
    }
}
