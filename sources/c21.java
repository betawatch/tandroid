// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class c21 extends l21 {
    private b21 button;
    private int childrenMeasuredWidth;
    ysb resourcesProvider;
    public a31 timerView;
    private boolean wrapWidth;

    public c21(Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.resourcesProvider = ysbVar;
    }

    public b21 getButton() {
        return this.button;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        b21 b21Var = this.button;
        if (b21Var != null && view != b21Var) {
            i2 = m00.A(12.0f, b21Var.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
        if (view != this.button) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            this.childrenMeasuredWidth = Math.max(this.childrenMeasuredWidth, view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.childrenMeasuredWidth = 0;
        if (this.wrapWidth) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        }
        super.onMeasure(i, i2);
        if (this.button == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(this.button.getMeasuredWidth() + this.childrenMeasuredWidth, getMeasuredHeight());
    }

    public void setButton(b21 b21Var) {
        b21 b21Var2 = this.button;
        if (b21Var2 != null) {
            removeCallback(b21Var2);
            removeView(this.button);
        }
        this.button = b21Var;
        if (b21Var != null) {
            addCallback(b21Var);
            addView(b21Var, 0, uxe.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        a31 a31Var = new a31(getContext(), this.resourcesProvider);
        this.timerView = a31Var;
        a31Var.b = 5000L;
        addView(a31Var, uxe.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
