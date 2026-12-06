// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h05 extends View {
    public final g05 a;

    public h05(Context context) {
        super(context);
        g05 g05Var = new g05();
        this.a = g05Var;
        g05Var.r = this;
        g05Var.d.p0(this);
    }

    public g05 getDrawable() {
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
        g05 g05Var = this.a;
        g05Var.d.K();
        um.release((View) null, g05Var.q);
        g05Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        g05 g05Var = this.a;
        g05Var.setBounds(paddingLeft, paddingTop, width, height);
        g05Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        g05 g05Var = this.a;
        g05Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + g05Var.t, getPaddingBottom() + getPaddingTop() + g05Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        g05 g05Var = this.a;
        g05Var.m = charSequence;
        g05Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
