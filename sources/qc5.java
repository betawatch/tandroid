// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class qc5 extends FrameLayout {
    public int a;
    public se5 b;
    public kd5 c;
    public zd2 d;
    public boolean e;
    public final boolean f;

    public qc5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public zd2 getParticipant() {
        return this.d;
    }

    public kd5 getRenderer() {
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

    public void setRenderer(kd5 kd5Var) {
        this.c = kd5Var;
    }
}
