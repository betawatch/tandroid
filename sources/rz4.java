// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rz4 extends View {
    public final qz4 a;

    public rz4(Context context) {
        super(context);
        qz4 qz4Var = new qz4();
        this.a = qz4Var;
        qz4Var.r = this;
        qz4Var.d.p0(this);
    }

    public qz4 getDrawable() {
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
        qz4 qz4Var = this.a;
        qz4Var.d.K();
        om.release((View) null, qz4Var.q);
        qz4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        qz4 qz4Var = this.a;
        qz4Var.setBounds(paddingLeft, paddingTop, width, height);
        qz4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        qz4 qz4Var = this.a;
        qz4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + qz4Var.t, getPaddingBottom() + getPaddingTop() + qz4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        qz4 qz4Var = this.a;
        qz4Var.m = charSequence;
        qz4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
