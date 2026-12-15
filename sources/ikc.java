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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ikc extends vy0 {
    public final Drawable h1;
    public final hkc i1;
    public AnimatorSet j1;
    public final View k1;
    public final LinearLayout l1;
    public int m1;
    public final int[] n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikc(Context context, vi0 vi0Var) {
        super(context, false);
        final byte b = 0;
        this.n1 = new int[2];
        setCanceledOnTouchOutside(false);
        this.t0 = false;
        this.u0 = false;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.h1 = e;
        e.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.b5, false), PorterDuff.Mode.MULTIPLY));
        bib bibVar = new bib((byte) 7, context, this);
        bibVar.setWillNotDraw(false);
        this.b = bibVar;
        hkc hkcVar = new hkc(this, context);
        this.i1 = hkcVar;
        final byte b2 = 1;
        hkcVar.setFillViewport(true);
        hkcVar.setWillNotDraw(false);
        hkcVar.setClipToPadding(false);
        hkcVar.setVerticalScrollBarEnabled(false);
        bibVar.addView(hkcVar, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 130.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.l1 = linearLayout;
        linearLayout.setOrientation(1);
        hkcVar.addView(linearLayout, x2f.x(-1, -2, 51));
        TextView textView = new TextView(context);
        zs8.w(textView, 1, 20.0f);
        int i = vxb.d5;
        textView.setTextColor(vxb.v0(null, i, false));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(fi6.M0(2131754214, null));
        linearLayout.addView(textView, x2f.t(-2, -2, 49, 23, 16, 23, 0));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(vxb.v0(null, vxb.l5, false));
        textView2.setTextSize(1, 14.0f);
        textView2.setMovementMethod(new xl((byte) 0));
        int i2 = vxb.e5;
        textView2.setLinkTextColor(vxb.v0(null, i2, false));
        textView2.setText(fi6.a0(null, null, 2131754227, vi0Var.b, Integer.valueOf(vi0Var.a)));
        textView2.setGravity(49);
        linearLayout.addView(textView2, x2f.t(-2, -2, 49, 23, 0, 23, 5));
        String str = vi0Var.c;
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(getContext());
            textView3.setTextColor(vxb.v0(null, i, false));
            textView3.setTextSize(1, 14.0f);
            textView3.setMovementMethod(new xl((byte) 0));
            textView3.setLinkTextColor(vxb.v0(null, i2, false));
            textView3.setText(oy3.m(str, textView3.getPaint().getFontMetricsInt(), false, null, 0));
            ov7.i(textView3);
            textView3.setGravity(51);
            linearLayout.addView(textView3, x2f.t(-2, -2, 51, 23, 15, 23, 0));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams.bottomMargin = bm.M(130.0f);
        View view = new View(context);
        this.k1 = view;
        view.setBackgroundColor(vxb.v0(null, vxb.P5, false));
        view.setAlpha(0.0f);
        view.setTag(1);
        bibVar.addView(view, layoutParams);
        o61 o61Var = new o61(null, context, true);
        File g = a.a.g();
        if (g != null) {
            o61Var.i(fi6.a0(null, null, 2131754210, new Object[0]), false, true);
            o61Var.setOnClickListener(new yrb(this, g, (byte) 11));
        } else {
            o61Var.i(fi6.a0(null, null, 2131754212, new Object[0]), false, true);
            o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: gkc
                public final /* synthetic */ ikc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    ikc ikcVar = this.b;
                    switch (b3) {
                        case 0:
                            ((ApplicationLoaderImpl) a.a).getClass();
                            yi0.e().b(false);
                            ikcVar.dismiss();
                            break;
                        default:
                            ikcVar.dismiss();
                            break;
                    }
                }
            });
        }
        bibVar.addView(o61Var, x2f.d(-1, 48.0f, 87, 20.0f, 0.0f, 20.0f, 60.0f));
        o61 o61Var2 = new o61(null, context, false);
        o61Var2.i(fi6.M0(2131754209, null), false, true);
        o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gkc
            public final /* synthetic */ ikc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                ikc ikcVar = this.b;
                switch (b3) {
                    case 0:
                        ((ApplicationLoaderImpl) a.a).getClass();
                        yi0.e().b(false);
                        ikcVar.dismiss();
                        break;
                    default:
                        ikcVar.dismiss();
                        break;
                }
            }
        });
        bibVar.addView(o61Var2, x2f.d(-1, 48.0f, 87, 20.0f, 4.0f, 20.0f, 8.0f));
    }

    @Override // vy0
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
        this.j1.addListener(new eaa((byte) 12, this, z));
        this.j1.start();
    }

    public final void z0() {
        View childAt = this.l1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - bm.M(24.0f), 0);
        if (r0.getMeasuredHeight() + iArr[1] <= this.b.getTranslationY() + (this.c.getMeasuredHeight() - bm.M(113.0f))) {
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
