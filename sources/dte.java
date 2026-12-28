// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dte extends View {
    public final ete a;
    public d8f b;
    public final dha c;
    public View d;

    public dte(int i, wie wieVar, Context context) {
        super(context);
        dha dhaVar = new dha(wieVar);
        this.c = dhaVar;
        ete eteVar = new ete(i, this, wieVar, dhaVar, false);
        this.a = eteVar;
        eteVar.t = new ghb(this, (byte) 27);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        aje.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(xa7 xa7Var) {
        ete eteVar = this.a;
        eteVar.e(xa7Var);
        if (isAttachedToWindow()) {
            eteVar.a();
        }
    }

    public void setOnTopicClickListener(d8f d8fVar) {
        this.b = d8fVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
