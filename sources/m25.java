// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class m25 extends View {
    public final l25 a;

    public m25(Context context) {
        super(context);
        l25 l25Var = new l25();
        this.a = l25Var;
        l25Var.r = this;
        l25Var.d.n0(this);
    }

    public l25 getDrawable() {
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
        l25 l25Var = this.a;
        l25Var.d.J();
        bn.release((View) null, l25Var.q);
        l25Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        l25 l25Var = this.a;
        l25Var.setBounds(paddingLeft, paddingTop, width, height);
        l25Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        l25 l25Var = this.a;
        l25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + l25Var.t, getPaddingBottom() + getPaddingTop() + l25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        l25 l25Var = this.a;
        l25Var.m = charSequence;
        l25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
