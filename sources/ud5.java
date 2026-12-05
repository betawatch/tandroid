// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ud5 extends FrameLayout {
    public int a;
    public vf5 b;
    public ne5 c;
    public me2 d;
    public boolean e;
    public final boolean f;

    public ud5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public me2 getParticipant() {
        return this.d;
    }

    public ne5 getRenderer() {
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
            float f = nd5.q5 ? 3.0f : 2.0f;
            float M = (pl.q.x - (pl.M(14.0f) << 1)) + (nd5.q5 ? -pl.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((nd5.r5 ? M / 2.0f : M / f) + pl.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ne5 ne5Var) {
        this.c = ne5Var;
    }
}
