// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class f3c extends View {
    public final g3c a;
    public shc b;
    public final ysb c;
    public int d;

    public f3c(int i, ysb ysbVar, Context context) {
        super(context);
        this.c = ysbVar;
        g3c g3cVar = new g3c(i, this, ysbVar, false);
        this.a = g3cVar;
        g3cVar.s = new ixb(this, (byte) 2);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            ysbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            ctb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
        }
        this.a.c(canvas, getWidth(), 0.0f, 0.0f, 0.75f, 1.0f, true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(a87 a87Var) {
        g3c g3cVar = this.a;
        g3cVar.e(a87Var);
        if (isAttachedToWindow()) {
            g3cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(shc shcVar) {
        this.b = shcVar;
    }
}
