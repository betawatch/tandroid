// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class p6c extends View {
    public final q6c a;
    public glc b;
    public final iwb c;
    public int d;

    public p6c(int i, iwb iwbVar, Context context) {
        super(context);
        this.c = iwbVar;
        q6c q6cVar = new q6c(i, this, iwbVar, false);
        this.a = q6cVar;
        q6cVar.s = new psb(this, (byte) 14);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        iwb iwbVar = this.c;
        if (iwbVar != null) {
            iwbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            nwb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(pa7 pa7Var) {
        q6c q6cVar = this.a;
        q6cVar.e(pa7Var);
        if (isAttachedToWindow()) {
            q6cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(glc glcVar) {
        this.b = glcVar;
    }
}
