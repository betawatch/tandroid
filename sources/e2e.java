// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class e2e extends View {
    public final f2e a;
    public qhe b;
    public final gra c;
    public View d;

    public e2e(int i, krd krdVar, Context context) {
        super(context);
        gra graVar = new gra(krdVar);
        this.c = graVar;
        f2e f2eVar = new f2e(i, this, krdVar, graVar, false);
        this.a = f2eVar;
        f2eVar.t = new oub(this, (byte) 24);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ord.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(vh7 vh7Var) {
        f2e f2eVar = this.a;
        f2eVar.e(vh7Var);
        if (isAttachedToWindow()) {
            f2eVar.a();
        }
    }

    public void setOnTopicClickListener(qhe qheVar) {
        this.b = qheVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
