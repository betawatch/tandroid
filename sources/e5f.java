// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class e5f extends View {
    public final f5f a;
    public xjf b;
    public final d8a c;
    public View d;

    public e5f(int i, ave aveVar, Context context) {
        super(context);
        d8a d8aVar = new d8a(aveVar);
        this.c = d8aVar;
        f5f f5fVar = new f5f(i, this, aveVar, d8aVar, false);
        this.a = f5fVar;
        f5fVar.t = new x7b(this, (byte) 25);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        eve.H1(this, this.d, this.c);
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

    public void set(n57 n57Var) {
        f5f f5fVar = this.a;
        f5fVar.e(n57Var);
        if (isAttachedToWindow()) {
            f5fVar.a();
        }
    }

    public void setOnTopicClickListener(xjf xjfVar) {
        this.b = xjfVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
