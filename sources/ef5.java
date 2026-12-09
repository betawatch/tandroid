// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ef5 extends FrameLayout {
    public int a;
    public fh5 b;
    public yf5 c;
    public ve2 d;
    public boolean e;
    public final boolean f;

    public ef5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public ve2 getParticipant() {
        return this.d;
    }

    public yf5 getRenderer() {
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
            float f = xe5.q5 ? 3.0f : 2.0f;
            float M = (bm.q.x - (bm.M(14.0f) << 1)) + (xe5.q5 ? -bm.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((xe5.r5 ? M / 2.0f : M / f) + bm.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(yf5 yf5Var) {
        this.c = yf5Var;
    }
}
