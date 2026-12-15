// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f25 extends View {
    public final e25 a;

    public f25(Context context) {
        super(context);
        e25 e25Var = new e25();
        this.a = e25Var;
        e25Var.r = this;
        e25Var.d.p0(this);
    }

    public e25 getDrawable() {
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
        e25 e25Var = this.a;
        e25Var.d.K();
        bn.release((View) null, e25Var.q);
        e25Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        e25 e25Var = this.a;
        e25Var.setBounds(paddingLeft, paddingTop, width, height);
        e25Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        e25 e25Var = this.a;
        e25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + e25Var.t, getPaddingBottom() + getPaddingTop() + e25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        e25 e25Var = this.a;
        e25Var.m = charSequence;
        e25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
