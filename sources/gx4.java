// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gx4 extends View {
    public final fx4 a;

    public gx4(Context context) {
        super(context);
        fx4 fx4Var = new fx4();
        this.a = fx4Var;
        fx4Var.r = this;
        fx4Var.d.p0(this);
    }

    public fx4 getDrawable() {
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
        fx4 fx4Var = this.a;
        fx4Var.d.K();
        gm.release((View) null, fx4Var.q);
        fx4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        fx4 fx4Var = this.a;
        fx4Var.setBounds(paddingLeft, paddingTop, width, height);
        fx4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        fx4 fx4Var = this.a;
        fx4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + fx4Var.t, getPaddingBottom() + getPaddingTop() + fx4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        fx4 fx4Var = this.a;
        fx4Var.m = charSequence;
        fx4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
