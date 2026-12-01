// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class h3c extends View {
    public final i3c a;
    public vhc b;
    public final atb c;
    public int d;

    public h3c(int i, atb atbVar, Context context) {
        super(context);
        this.c = atbVar;
        i3c i3cVar = new i3c(i, this, atbVar, false);
        this.a = i3cVar;
        i3cVar.s = new hxb(this, (byte) 4);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        atb atbVar = this.c;
        if (atbVar != null) {
            atbVar.c(0.0f, 0.0f, getMeasuredWidth(), this.d);
        } else {
            etb.q(0.0f, 0.0f, getMeasuredWidth(), this.d);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(33.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.d(motionEvent, false) || super.onTouchEvent(motionEvent);
    }

    public void set(z77 z77Var) {
        i3c i3cVar = this.a;
        i3cVar.e(z77Var);
        if (isAttachedToWindow()) {
            i3cVar.a();
        }
    }

    public void setBackgroundHeight(int i) {
        this.d = i;
    }

    public void setOnTopicClickListener(vhc vhcVar) {
        this.b = vhcVar;
    }
}
