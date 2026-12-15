// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d25 extends View {
    public final c25 a;

    public d25(Context context) {
        super(context);
        c25 c25Var = new c25();
        this.a = c25Var;
        c25Var.r = this;
        c25Var.d.p0(this);
    }

    public c25 getDrawable() {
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
        c25 c25Var = this.a;
        c25Var.d.K();
        bn.release((View) null, c25Var.q);
        c25Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        c25 c25Var = this.a;
        c25Var.setBounds(paddingLeft, paddingTop, width, height);
        c25Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        c25 c25Var = this.a;
        c25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + c25Var.t, getPaddingBottom() + getPaddingTop() + c25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        c25 c25Var = this.a;
        c25Var.m = charSequence;
        c25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
