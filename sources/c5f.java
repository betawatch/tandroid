// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c5f extends View {
    public final d5f a;
    public yjf b;
    public final qca c;
    public View d;

    public c5f(int i, wue wueVar, Context context) {
        super(context);
        qca qcaVar = new qca(wueVar);
        this.c = qcaVar;
        d5f d5fVar = new d5f(i, this, wueVar, qcaVar, false);
        this.a = d5fVar;
        d5fVar.t = new ocb(this, (byte) 26);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ave.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(z77 z77Var) {
        d5f d5fVar = this.a;
        d5fVar.e(z77Var);
        if (isAttachedToWindow()) {
            d5fVar.a();
        }
    }

    public void setOnTopicClickListener(yjf yjfVar) {
        this.b = yjfVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
