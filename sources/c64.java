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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c64 extends FrameLayout {
    public final ayb a;
    public final TextView b;
    public final RadialProgressView c;
    public final hb9 d;
    public boolean e;
    public int f;

    public c64(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        addView(radialProgressView, j3f.c(-2.0f, -2));
        this.c = radialProgressView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        linearLayout.setGravity(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        hb9 hb9Var = new hb9(context);
        this.d = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.FIT_XY);
        hb9Var.setImportantForAccessibility(2);
        hb9Var.setVisibility(8);
        linearLayout.addView(hb9Var, j3f.t(sv7.f2, sv7.f2, 17, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        gzb.X(textView, eyb.W6, aybVar);
        qs9.p(textView, 1, null, 2131747813);
        linearLayout.addView(textView, j3f.r(-2, -2, 17));
        addView(linearLayout, j3f.c(-2.0f, -2));
        bm.W3(textView, false, 2.0f, true, false);
        bm.W3(radialProgressView, false, 1.0f, true, false);
        setOnTouchListener(new y52((byte) 7));
    }

    public final void a(int i, int i2, int i3) {
        int i4 = i != 0 ? 0 : 8;
        hb9 hb9Var = this.d;
        hb9Var.setVisibility(i4);
        if (i != 0) {
            hb9Var.f(i, i2, i3, null);
            hb9Var.d();
        }
    }

    public final void b() {
        bm.W3(this.b, false, 0.9f, true, true);
        bm.W3(this.c, true, 1.0f, true, true);
    }

    public final void c() {
        bm.W3(this.b, true, 0.9f, true, true);
        bm.W3(this.c, false, 1.0f, true, true);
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
                    measuredHeight = (bm.M(100.0f) - childAt.getMeasuredHeight()) / 2;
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
        if (dt8.B(radialProgressView)) {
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
        gzb.q(textView);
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
            gzb.x(this, mutate, eyb.W6, this.a, PorterDuff.Mode.MULTIPLY);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(bm.M(1.0f));
    }
}
