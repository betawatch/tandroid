// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sz4 extends View {
    public final rz4 a;

    public sz4(Context context) {
        super(context);
        rz4 rz4Var = new rz4();
        this.a = rz4Var;
        rz4Var.r = this;
        rz4Var.d.p0(this);
    }

    public rz4 getDrawable() {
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
        rz4 rz4Var = this.a;
        rz4Var.d.K();
        om.release((View) null, rz4Var.q);
        rz4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        rz4 rz4Var = this.a;
        rz4Var.setBounds(paddingLeft, paddingTop, width, height);
        rz4Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        rz4 rz4Var = this.a;
        rz4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + rz4Var.t, getPaddingBottom() + getPaddingTop() + rz4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        rz4 rz4Var = this.a;
        rz4Var.m = charSequence;
        rz4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
