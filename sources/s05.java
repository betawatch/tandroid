// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s05 extends View {
    public final r05 a;

    public s05(Context context) {
        super(context);
        r05 r05Var = new r05();
        this.a = r05Var;
        r05Var.r = this;
        r05Var.d.n0(this);
    }

    public r05 getDrawable() {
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
        r05 r05Var = this.a;
        r05Var.d.J();
        pn.release((View) null, r05Var.q);
        r05Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        r05 r05Var = this.a;
        r05Var.setBounds(paddingLeft, paddingTop, width, height);
        r05Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        r05 r05Var = this.a;
        r05Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + r05Var.t, getPaddingBottom() + getPaddingTop() + r05Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        r05 r05Var = this.a;
        r05Var.m = charSequence;
        r05Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
