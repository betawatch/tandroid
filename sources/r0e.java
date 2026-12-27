// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class r0e extends View {
    public final s0e a;
    public ege b;
    public final hqa c;
    public View d;

    public r0e(int i, bqd bqdVar, Context context) {
        super(context);
        hqa hqaVar = new hqa(bqdVar);
        this.c = hqaVar;
        s0e s0eVar = new s0e(i, this, bqdVar, hqaVar, false);
        this.a = s0eVar;
        s0eVar.t = new ptb(this, (byte) 24);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        fqd.H1(this, this.d, this.c);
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

    public void set(hh7 hh7Var) {
        s0e s0eVar = this.a;
        s0eVar.e(hh7Var);
        if (isAttachedToWindow()) {
            s0eVar.a();
        }
    }

    public void setOnTopicClickListener(ege egeVar) {
        this.b = egeVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
