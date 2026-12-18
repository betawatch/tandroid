// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ugc extends View {
    public final vgc a;
    public yvc b;
    public final xpa c;
    public View d;

    public ugc(int i, f6c f6cVar, Context context) {
        super(context);
        xpa xpaVar = new xpa(f6cVar);
        this.c = xpaVar;
        vgc vgcVar = new vgc(i, this, f6cVar, xpaVar, false);
        this.a = vgcVar;
        vgcVar.t = new stb(this, (byte) 21);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        j6c.G1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(ug7 ug7Var) {
        vgc vgcVar = this.a;
        vgcVar.e(ug7Var);
        if (isAttachedToWindow()) {
            vgcVar.a();
        }
    }

    public void setOnTopicClickListener(yvc yvcVar) {
        this.b = yvcVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
