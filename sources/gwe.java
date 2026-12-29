// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gwe extends View {
    public final hwe a;
    public ubf b;
    public final xia c;
    public View d;

    public gwe(int i, ule uleVar, Context context) {
        super(context);
        xia xiaVar = new xia(uleVar);
        this.c = xiaVar;
        hwe hweVar = new hwe(i, this, uleVar, xiaVar, false);
        this.a = hweVar;
        hweVar.t = new vib(this, (byte) 29);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        yle.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(dc7 dc7Var) {
        hwe hweVar = this.a;
        hweVar.e(dc7Var);
        if (isAttachedToWindow()) {
            hweVar.a();
        }
    }

    public void setOnTopicClickListener(ubf ubfVar) {
        this.b = ubfVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
