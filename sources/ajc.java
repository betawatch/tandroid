// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ajc extends View {
    public final bjc a;
    public kyc b;
    public final ora c;
    public View d;

    public ajc(int i, h8c h8cVar, Context context) {
        super(context);
        ora oraVar = new ora(h8cVar);
        this.c = oraVar;
        bjc bjcVar = new bjc(i, this, h8cVar, oraVar, false);
        this.a = bjcVar;
        bjcVar.t = new vub(this, (byte) 24);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l8c.H1(this, this.d, this.c);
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

    public void set(fi7 fi7Var) {
        bjc bjcVar = this.a;
        bjcVar.e(fi7Var);
        if (isAttachedToWindow()) {
            bjcVar.a();
        }
    }

    public void setOnTopicClickListener(kyc kycVar) {
        this.b = kycVar;
    }

    public void setServiceBackground(View view) {
        this.d = view;
    }
}
