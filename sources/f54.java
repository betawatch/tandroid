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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f54 extends FrameLayout {
    public final stb a;
    public final TextView b;
    public final RadialProgressView c;
    public final o79 d;
    public boolean e;
    public int f;

    public f54(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        addView(radialProgressView, sye.c(-2.0f, -2));
        this.c = radialProgressView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
        linearLayout.setGravity(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        o79 o79Var = new o79(context);
        this.d = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.FIT_XY);
        o79Var.setImportantForAccessibility(2);
        o79Var.setVisibility(8);
        linearLayout.addView(o79Var, sye.t(es7.f2, es7.f2, 17, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.c7, stbVar);
        ep9.p(textView, 1, null, 2131747885);
        linearLayout.addView(textView, sye.r(-2, -2, 17));
        addView(linearLayout, sye.c(-2.0f, -2));
        pl.V3(textView, false, 2.0f, true, false);
        pl.V3(radialProgressView, false, 1.0f, true, false);
        setOnTouchListener(new e12((byte) 9));
    }

    public final void a(int i, int i2, int i3) {
        int i4 = i != 0 ? 0 : 8;
        o79 o79Var = this.d;
        o79Var.setVisibility(i4);
        if (i != 0) {
            o79Var.f(i, i2, i3, null);
            o79Var.d();
        }
    }

    public final void b() {
        pl.V3(this.b, false, 0.9f, true, true);
        pl.V3(this.c, true, 1.0f, true, true);
    }

    public final void c() {
        pl.V3(this.b, true, 0.9f, true, true);
        pl.V3(this.c, false, 1.0f, true, true);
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
                    measuredHeight = (pl.M(100.0f) - childAt.getMeasuredHeight()) / 2;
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
        if (op8.A(radialProgressView)) {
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
        uub.q(textView);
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
            uub.x(this, mutate, wtb.c7, this.a, PorterDuff.Mode.MULTIPLY);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(pl.M(1.0f));
    }
}
