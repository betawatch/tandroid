// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class t21 extends c31 {
    private s21 button;
    private int childrenMeasuredWidth;
    ave resourcesProvider;
    public p31 timerView;
    private boolean wrapWidth;

    public t21(Context context, ave aveVar) {
        super(context, aveVar);
        this.resourcesProvider = aveVar;
    }

    public s21 getButton() {
        return this.button;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        s21 s21Var = this.button;
        if (s21Var != null && view != s21Var) {
            i2 = op1.h(12.0f, s21Var.getMeasuredWidth(), i2);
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

    public void setButton(s21 s21Var) {
        s21 s21Var2 = this.button;
        if (s21Var2 != null) {
            removeCallback(s21Var2);
            removeView(this.button);
        }
        this.button = s21Var;
        if (s21Var != null) {
            addCallback(s21Var);
            addView(s21Var, 0, f2i.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        p31 p31Var = new p31(getContext(), this.resourcesProvider);
        this.timerView = p31Var;
        p31Var.b = 5000L;
        addView(p31Var, f2i.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
