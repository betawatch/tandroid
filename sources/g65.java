// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g65 extends View {
    public final f65 a;

    public g65(Context context) {
        super(context);
        f65 f65Var = new f65();
        this.a = f65Var;
        f65Var.r = this;
        f65Var.d.o0(this);
    }

    public f65 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f65 f65Var = this.a;
        f65Var.d.J();
        cn.release((View) null, f65Var.q);
        f65Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        f65 f65Var = this.a;
        f65Var.setBounds(paddingLeft, paddingTop, width, height);
        f65Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        f65 f65Var = this.a;
        f65Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + f65Var.t, getPaddingBottom() + getPaddingTop() + f65Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        f65 f65Var = this.a;
        f65Var.m = charSequence;
        f65Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
