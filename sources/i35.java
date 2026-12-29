// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i35 extends View {
    public final h35 a;

    public i35(Context context) {
        super(context);
        h35 h35Var = new h35();
        this.a = h35Var;
        h35Var.r = this;
        h35Var.d.n0(this);
    }

    public h35 getDrawable() {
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
        h35 h35Var = this.a;
        h35Var.d.J();
        nn.release((View) null, h35Var.q);
        h35Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        h35 h35Var = this.a;
        h35Var.setBounds(paddingLeft, paddingTop, width, height);
        h35Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        h35 h35Var = this.a;
        h35Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + h35Var.t, getPaddingBottom() + getPaddingTop() + h35Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        h35 h35Var = this.a;
        h35Var.m = charSequence;
        h35Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
