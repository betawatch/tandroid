// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class by4 extends View {
    public final ay4 a;

    public by4(Context context) {
        super(context);
        ay4 ay4Var = new ay4();
        this.a = ay4Var;
        ay4Var.r = this;
        ay4Var.d.p0(this);
    }

    public ay4 getDrawable() {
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
        ay4 ay4Var = this.a;
        ay4Var.d.K();
        hm.release((View) null, ay4Var.q);
        ay4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        ay4 ay4Var = this.a;
        ay4Var.setBounds(paddingLeft, paddingTop, width, height);
        ay4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        ay4 ay4Var = this.a;
        ay4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + ay4Var.t, getPaddingBottom() + getPaddingTop() + ay4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        ay4 ay4Var = this.a;
        ay4Var.m = charSequence;
        ay4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
