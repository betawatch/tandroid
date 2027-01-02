// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q24 extends FrameLayout {
    public final ave a;
    public final TextView b;
    public final RadialProgressView c;
    public final p39 d;
    public boolean e;
    public int f;

    public q24(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        addView(radialProgressView, f2i.c(-2.0f, -2));
        this.c = radialProgressView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        linearLayout.setGravity(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        p39 p39Var = new p39(context);
        this.d = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.FIT_XY);
        p39Var.setImportantForAccessibility(2);
        p39Var.setVisibility(8);
        linearLayout.addView(p39Var, f2i.t(jq7.f2, jq7.f2, 17, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        fwe.X(textView, eve.W6, aveVar);
        s98.o(textView, 1, null, 2131747703);
        linearLayout.addView(textView, f2i.r(-2, -2, 17));
        addView(linearLayout, f2i.c(-2.0f, -2));
        pm.Y3(textView, false, 2.0f, true, false);
        pm.Y3(radialProgressView, false, 1.0f, true, false);
        setOnTouchListener(new a42((byte) 7));
    }

    public final void a(int i, int i2, int i3) {
        int i4 = i != 0 ? 0 : 8;
        p39 p39Var = this.d;
        p39Var.setVisibility(i4);
        if (i != 0) {
            p39Var.f(i, i2, i3, null);
            p39Var.d();
        }
    }

    public final void b() {
        pm.Y3(this.b, false, 0.9f, true, true);
        pm.Y3(this.c, true, 1.0f, true, true);
    }

    public final void c() {
        pm.Y3(this.b, true, 0.9f, true, true);
        pm.Y3(this.c, false, 1.0f, true, true);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int paddingTop;
        this.e = true;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = (i5 - childAt.getMeasuredWidth()) / 2;
                int i8 = this.f;
                if (i8 == 2) {
                    measuredHeight = (pm.M(100.0f) - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                } else if (i8 == 1) {
                    measuredHeight = ((i6 / 2) - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                } else {
                    measuredHeight = (i6 - childAt.getMeasuredHeight()) / 2;
                    paddingTop = getPaddingTop();
                }
                int i9 = paddingTop + measuredHeight;
                childAt.layout(measuredWidth, i9, childAt.getMeasuredWidth() + measuredWidth, childAt.getMeasuredHeight() + i9);
            }
        }
        this.e = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e) {
            return;
        }
        super.requestLayout();
    }

    public void setProgressBarColor(int i) {
        RadialProgressView radialProgressView = this.c;
        if (qm8.B(radialProgressView)) {
            radialProgressView.setProgressColor(i);
        }
    }

    public void setShowAtCenter(boolean z) {
        this.f = z ? 1 : 0;
    }

    public void setShowAtTop(boolean z) {
        this.f = z ? 2 : 0;
    }

    public void setText(String str) {
        this.b.setText(str);
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        fwe.q(textView);
        textView.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.b.setTextSize(1, i);
    }

    public void setTopImage(int i) {
        TextView textView = this.b;
        if (i == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (mutate != null) {
            fwe.x(this, mutate, eve.W6, this.a, PorterDuff.Mode.MULTIPLY);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(pm.M(1.0f));
    }
}
