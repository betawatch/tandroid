// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class oa5 extends FrameLayout {
    public int a;
    public qc5 b;
    public hb5 c;
    public ed2 d;
    public boolean e;
    public final boolean f;

    public oa5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public ed2 getParticipant() {
        return this.d;
    }

    public hb5 getRenderer() {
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
            float f = ha5.u5 ? 3.0f : 2.0f;
            float M = (gl.q.x - (gl.M(14.0f) << 1)) + (ha5.u5 ? -gl.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((ha5.v5 ? M / 2.0f : M / f) + gl.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(hb5 hb5Var) {
        this.c = hb5Var;
    }
}
