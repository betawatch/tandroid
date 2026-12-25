// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class qhc extends View {
    public final rhc a;
    public cxc b;
    public final oqa c;
    public View d;

    public qhc(int i, z6c z6cVar, Context context) {
        super(context);
        oqa oqaVar = new oqa(z6cVar);
        this.c = oqaVar;
        rhc rhcVar = new rhc(i, this, z6cVar, oqaVar, false);
        this.a = rhcVar;
        rhcVar.t = new tsb(this, (byte) 26);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        d7c.H1(this, this.d, this.c);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(qh7 qh7Var) {
        rhc rhcVar = this.a;
        rhcVar.e(qh7Var);
        if (isAttachedToWindow()) {
            rhcVar.a();
        }
    }

    public void setOnTopicClickListener(cxc cxcVar) {
        this.b = cxcVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
