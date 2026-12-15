// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class c8c extends View {
    public final d8c a;
    public qmc b;
    public final uha c;
    public int d;

    public c8c(int i, rxb rxbVar, Context context) {
        super(context);
        uha uhaVar = new uha(rxbVar);
        this.c = uhaVar;
        d8c d8cVar = new d8c(i, this, rxbVar, uhaVar, false);
        this.a = d8cVar;
        d8cVar.t = new vtb(this, (byte) 15);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.c.c(getMeasuredWidth(), this.d, 0.0f, 0.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(xa7 xa7Var) {
        d8c d8cVar = this.a;
        d8cVar.e(xa7Var);
        if (isAttachedToWindow()) {
            d8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(qmc qmcVar) {
        this.b = qmcVar;
    }
}
