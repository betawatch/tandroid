// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class r11 extends a21 {
    private q11 button;
    private int childrenMeasuredWidth;
    trb resourcesProvider;
    public p21 timerView;
    private boolean wrapWidth;

    public r11(Context context, trb trbVar) {
        super(context, trbVar);
        this.resourcesProvider = trbVar;
    }

    public q11 getButton() {
        return this.button;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        q11 q11Var = this.button;
        if (q11Var != null && view != q11Var) {
            i2 = b00.A(12.0f, q11Var.getMeasuredWidth(), i2);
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

    public void setButton(q11 q11Var) {
        q11 q11Var2 = this.button;
        if (q11Var2 != null) {
            removeCallback(q11Var2);
            removeView(this.button);
        }
        this.button = q11Var;
        if (q11Var != null) {
            addCallback(q11Var);
            addView(q11Var, 0, rwe.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        p21 p21Var = new p21(getContext(), this.resourcesProvider);
        this.timerView = p21Var;
        p21Var.b = 5000L;
        addView(p21Var, rwe.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
