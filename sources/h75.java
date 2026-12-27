// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h75 extends View {
    public final g75 a;

    public h75(Context context) {
        super(context);
        g75 g75Var = new g75();
        this.a = g75Var;
        g75Var.r = this;
        g75Var.d.o0(this);
    }

    public g75 getDrawable() {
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
        g75 g75Var = this.a;
        g75Var.d.J();
        ao.release((View) null, g75Var.q);
        g75Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        g75 g75Var = this.a;
        g75Var.setBounds(paddingLeft, paddingTop, width, height);
        g75Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        g75 g75Var = this.a;
        g75Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + g75Var.t, getPaddingBottom() + getPaddingTop() + g75Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        g75 g75Var = this.a;
        g75Var.m = charSequence;
        g75Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
