// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class a4c extends View {
    public final b4c a;
    public qic b;
    public final stb c;
    public int d;

    public a4c(int i, stb stbVar, Context context) {
        super(context);
        this.c = stbVar;
        b4c b4cVar = new b4c(i, this, stbVar, false);
        this.a = b4cVar;
        b4cVar.s = new dyb(this, (byte) 2);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        stb stbVar = this.c;
        if (stbVar != null) {
            stbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            xtb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(t87 t87Var) {
        b4c b4cVar = this.a;
        b4cVar.e(t87Var);
        if (isAttachedToWindow()) {
            b4cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(qic qicVar) {
        this.b = qicVar;
    }
}
