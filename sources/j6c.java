// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class j6c extends View {
    public final k6c a;
    public xkc b;
    public final ewb c;
    public int d;

    public j6c(int i, ewb ewbVar, Context context) {
        super(context);
        this.c = ewbVar;
        k6c k6cVar = new k6c(i, this, ewbVar, false);
        this.a = k6cVar;
        k6cVar.s = new hub(this, (byte) 12);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ewb ewbVar = this.c;
        if (ewbVar != null) {
            ewbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            jwb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(ca7 ca7Var) {
        k6c k6cVar = this.a;
        k6cVar.e(ca7Var);
        if (isAttachedToWindow()) {
            k6cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(xkc xkcVar) {
        this.b = xkcVar;
    }
}
