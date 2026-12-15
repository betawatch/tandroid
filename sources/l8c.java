// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class l8c extends View {
    public final m8c a;
    public zmc b;
    public final yha c;
    public int d;

    public l8c(int i, ayb aybVar, Context context) {
        super(context);
        yha yhaVar = new yha(aybVar);
        this.c = yhaVar;
        m8c m8cVar = new m8c(i, this, aybVar, yhaVar, false);
        this.a = m8cVar;
        m8cVar.t = new fub(this, (byte) 15);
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

    public void set(bb7 bb7Var) {
        m8c m8cVar = this.a;
        m8cVar.e(bb7Var);
        if (isAttachedToWindow()) {
            m8cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(zmc zmcVar) {
        this.b = zmcVar;
    }
}
