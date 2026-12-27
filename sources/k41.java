// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class k41 extends t41 {
    private j41 button;
    private int childrenMeasuredWidth;
    bqd resourcesProvider;
    public i51 timerView;
    private boolean wrapWidth;

    public k41(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.resourcesProvider = bqdVar;
    }

    public j41 getButton() {
        return this.button;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        j41 j41Var = this.button;
        if (j41Var != null && view != j41Var) {
            i2 = wr1.h(12.0f, j41Var.getMeasuredWidth(), i2);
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

    public void setButton(j41 j41Var) {
        j41 j41Var2 = this.button;
        if (j41Var2 != null) {
            removeCallback(j41Var2);
            removeView(this.button);
        }
        this.button = j41Var;
        if (j41Var != null) {
            addCallback(j41Var);
            addView(j41Var, 0, hyg.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        i51 i51Var = new i51(getContext(), this.resourcesProvider);
        this.timerView = i51Var;
        i51Var.b = 5000L;
        addView(i51Var, hyg.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
