// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class fm5 extends FrameLayout {
    public int a;
    public fo5 b;
    public ym5 c;
    public gh2 d;
    public boolean e;
    public final boolean f;

    public fm5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public gh2 getParticipant() {
        return this.d;
    }

    public ym5 getRenderer() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f) {
            ((View) getParent()).getMeasuredWidth();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.F(), TLObject.FLAG_30));
        } else {
            float f = yl5.t5 ? 3.0f : 2.0f;
            float M = (cn.q.x - (cn.M(14.0f) << 1)) + (yl5.t5 ? -cn.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((yl5.u5 ? M / 2.0f : M / f) + cn.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ym5 ym5Var) {
        this.c = ym5Var;
    }
}
