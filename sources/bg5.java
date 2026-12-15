// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class bg5 extends FrameLayout {
    public int a;
    public ci5 b;
    public vg5 c;
    public af2 d;
    public boolean e;
    public final boolean f;

    public bg5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public af2 getParticipant() {
        return this.d;
    }

    public vg5 getRenderer() {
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
            float f = uf5.q5 ? 3.0f : 2.0f;
            float M = (bm.q.x - (bm.M(14.0f) << 1)) + (uf5.q5 ? -bm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((uf5.r5 ? M / 2.0f : M / f) + bm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(vg5 vg5Var) {
        this.c = vg5Var;
    }
}
