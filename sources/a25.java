// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a25 extends View {
    public final z15 a;

    public a25(Context context) {
        super(context);
        z15 z15Var = new z15();
        this.a = z15Var;
        z15Var.r = this;
        z15Var.d.p0(this);
    }

    public z15 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z15 z15Var = this.a;
        z15Var.d.K();
        bn.release((View) null, z15Var.q);
        z15Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        z15 z15Var = this.a;
        z15Var.setBounds(paddingLeft, paddingTop, width, height);
        z15Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        z15 z15Var = this.a;
        z15Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + z15Var.t, getPaddingBottom() + getPaddingTop() + z15Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        z15 z15Var = this.a;
        z15Var.m = charSequence;
        z15Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
