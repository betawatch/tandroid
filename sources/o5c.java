// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class o5c extends View {
    public final p5c a;
    public fkc b;
    public final hvb c;
    public int d;

    public o5c(int i, hvb hvbVar, Context context) {
        super(context);
        this.c = hvbVar;
        p5c p5cVar = new p5c(i, this, hvbVar, false);
        this.a = p5cVar;
        p5cVar.s = new pub(this, (byte) 8);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hvb hvbVar = this.c;
        if (hvbVar != null) {
            hvbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            lvb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(e97 e97Var) {
        p5c p5cVar = this.a;
        p5cVar.e(e97Var);
        if (isAttachedToWindow()) {
            p5cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(fkc fkcVar) {
        this.b = fkcVar;
    }
}
