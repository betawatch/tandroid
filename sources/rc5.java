// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class rc5 extends FrameLayout {
    public int a;
    public te5 b;
    public ld5 c;
    public zd2 d;
    public boolean e;
    public final boolean f;

    public rc5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public zd2 getParticipant() {
        return this.d;
    }

    public ld5 getRenderer() {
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
            float f = jc5.q5 ? 3.0f : 2.0f;
            float M = (gl.q.x - (gl.M(14.0f) << 1)) + (jc5.q5 ? -gl.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((jc5.r5 ? M / 2.0f : M / f) + gl.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ld5 ld5Var) {
        this.c = ld5Var;
    }
}
