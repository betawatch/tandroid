// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class sg5 extends FrameLayout {
    public int a;
    public li5 b;
    public lh5 c;
    public oe2 d;
    public boolean e;
    public final boolean f;

    public sg5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public oe2 getParticipant() {
        return this.d;
    }

    public lh5 getRenderer() {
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
            float f = mg5.t5 ? 3.0f : 2.0f;
            float M = (nm.q.x - (nm.M(14.0f) << 1)) + (mg5.t5 ? -nm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((mg5.u5 ? M / 2.0f : M / f) + nm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(lh5 lh5Var) {
        this.c = lh5Var;
    }
}
