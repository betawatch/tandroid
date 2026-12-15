// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c25 extends View {
    public final b25 a;

    public c25(Context context) {
        super(context);
        b25 b25Var = new b25();
        this.a = b25Var;
        b25Var.r = this;
        b25Var.d.p0(this);
    }

    public b25 getDrawable() {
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
        b25 b25Var = this.a;
        b25Var.d.K();
        bn.release((View) null, b25Var.q);
        b25Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        b25 b25Var = this.a;
        b25Var.setBounds(paddingLeft, paddingTop, width, height);
        b25Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        b25 b25Var = this.a;
        b25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + b25Var.t, getPaddingBottom() + getPaddingTop() + b25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        b25 b25Var = this.a;
        b25Var.m = charSequence;
        b25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
