// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tz4 extends View {
    public final sz4 a;

    public tz4(Context context) {
        super(context);
        sz4 sz4Var = new sz4();
        this.a = sz4Var;
        sz4Var.r = this;
        sz4Var.d.p0(this);
    }

    public sz4 getDrawable() {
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
        sz4 sz4Var = this.a;
        sz4Var.d.K();
        pm.release((View) null, sz4Var.q);
        sz4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        sz4 sz4Var = this.a;
        sz4Var.setBounds(paddingLeft, paddingTop, width, height);
        sz4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        sz4 sz4Var = this.a;
        sz4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + sz4Var.t, getPaddingBottom() + getPaddingTop() + sz4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        sz4 sz4Var = this.a;
        sz4Var.m = charSequence;
        sz4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
