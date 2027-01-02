// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ii2 extends NestedScrollView {
    public final /* synthetic */ byte c0;
    public boolean d0;
    public final /* synthetic */ ny0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii2(ny0 ny0Var, Context context, byte b) {
        super(context);
        this.c0 = b;
        this.e0 = ny0Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.c0) {
            case 0:
                ki2 ki2Var = (ki2) this.e0;
                int scrollY = (int) ((getScrollY() + (ki2Var.p1 - ki2Var.u0)) - getTranslationY());
                Drawable drawable = ki2Var.k1;
                drawable.setBounds(0, scrollY, getMeasuredWidth(), pm.M(19.0f) + ki2Var.m1.getMeasuredHeight() + scrollY + ki2Var.u0);
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                ki2 ki2Var = (ki2) this.e0;
                if (motionEvent.getAction() == 0 && ki2Var.p1 != 0 && motionEvent.getY() < ki2Var.p1) {
                    ki2Var.dismiss();
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.c0;
        ny0 ny0Var = this.e0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((ki2) ny0Var).z0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ((jhf) ny0Var).A0();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0036, code lost:
    
        if (r2 < (pm.M(90.0f) + (r10 / 2))) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        byte b = this.c0;
        ny0 ny0Var = this.e0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i2);
                ki2 ki2Var = (ki2) ny0Var;
                measureChildWithMargins(ki2Var.m1, i, 0, i2, 0);
                int measuredHeight = ki2Var.m1.getMeasuredHeight();
                int i3 = (size / 5) * 3;
                int i4 = size - i3;
                if (!ki2Var.o1 && measuredHeight - i4 >= pm.M(90.0f)) {
                    if (measuredHeight >= pm.M(90.0f) + (size / 2)) {
                        int M = pm.M(108.0f) + (measuredHeight / 2);
                        if (i4 < M) {
                            i3 = size - M;
                        }
                        if (getPaddingTop() != i3) {
                            this.d0 = true;
                            setPadding(0, i3, 0, 0);
                            this.d0 = false;
                        }
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                        break;
                    }
                }
                i3 = size - measuredHeight;
                if (getPaddingTop() != i3) {
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            default:
                int size2 = View.MeasureSpec.getSize(i2);
                LinearLayout linearLayout = ((jhf) ny0Var).o1;
                measureChildWithMargins(linearLayout, i, 0, i2, 0);
                int measuredHeight2 = linearLayout.getMeasuredHeight();
                int i5 = (size2 / 5) << 1;
                if (measuredHeight2 - (size2 - i5) >= pm.M(90.0f)) {
                    break;
                }
                i5 = size2 - measuredHeight2;
                if (i5 < 0) {
                    i5 = 0;
                }
                if (getPaddingTop() != i5) {
                    this.d0 = true;
                    setPadding(0, i5, 0, 0);
                    this.d0 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        byte b = this.c0;
        ny0 ny0Var = this.e0;
        switch (b) {
            case 0:
                super.onScrollChanged(i, i2, i3, i4);
                ((ki2) ny0Var).z0();
                break;
            default:
                super.onScrollChanged(i, i2, i3, i4);
                ((jhf) ny0Var).A0();
                break;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return !((ki2) this.e0).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.c0) {
            case 0:
                if (!this.d0) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.d0) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.c0) {
            case 0:
                super.setTranslationY(f);
                ((ki2) this.e0).z0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }
}
