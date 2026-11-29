// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class q21 extends z21 {
    private p21 button;
    private int childrenMeasuredWidth;
    wqb resourcesProvider;
    public o31 timerView;
    private boolean wrapWidth;

    public q21(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.resourcesProvider = wqbVar;
    }

    public p21 getButton() {
        return this.button;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        p21 p21Var = this.button;
        if (p21Var != null && view != p21Var) {
            i2 = b10.A(12.0f, p21Var.getMeasuredWidth(), i2);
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

    public void setButton(p21 p21Var) {
        p21 p21Var2 = this.button;
        if (p21Var2 != null) {
            removeCallback(p21Var2);
            removeView(this.button);
        }
        this.button = p21Var;
        if (p21Var != null) {
            addCallback(p21Var);
            addView(p21Var, 0, dve.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        o31 o31Var = new o31(getContext(), this.resourcesProvider);
        this.timerView = o31Var;
        o31Var.b = 5000L;
        addView(o31Var, dve.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
