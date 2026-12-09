// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l15 extends View {
    public final k15 a;

    public l15(Context context) {
        super(context);
        k15 k15Var = new k15();
        this.a = k15Var;
        k15Var.r = this;
        k15Var.d.p0(this);
    }

    public k15 getDrawable() {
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
        k15 k15Var = this.a;
        k15Var.d.K();
        bn.release((View) null, k15Var.q);
        k15Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        k15 k15Var = this.a;
        k15Var.setBounds(paddingLeft, paddingTop, width, height);
        k15Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        k15 k15Var = this.a;
        k15Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + k15Var.t, getPaddingBottom() + getPaddingTop() + k15Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        k15 k15Var = this.a;
        k15Var.m = charSequence;
        k15Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
