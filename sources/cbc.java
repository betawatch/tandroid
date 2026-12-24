// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class cbc extends View {
    public final dbc a;
    public cqc b;
    public final wja c;
    public View d;

    public cbc(int i, k0c k0cVar, Context context) {
        super(context);
        wja wjaVar = new wja(k0cVar);
        this.c = wjaVar;
        dbc dbcVar = new dbc(i, this, k0cVar, wjaVar, false);
        this.a = dbcVar;
        dbcVar.t = new eyb(this, (byte) 13);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        p0c.G1(this, this.d, this.c);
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

    public void set(fc7 fc7Var) {
        dbc dbcVar = this.a;
        dbcVar.e(fc7Var);
        if (isAttachedToWindow()) {
            dbcVar.a();
        }
    }

    public void setOnTopicClickListener(cqc cqcVar) {
        this.b = cqcVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
