// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class md5 extends FrameLayout {
    public int a;
    public of5 b;
    public ge5 c;
    public ne2 d;
    public boolean e;
    public final boolean f;

    public md5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        return this.b != null ? r0.F() : getMeasuredHeight();
    }

    public ne2 getParticipant() {
        return this.d;
    }

    public ge5 getRenderer() {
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
            float f = fd5.q5 ? 3.0f : 2.0f;
            float M = (pl.q.x - (pl.M(14.0f) << 1)) + (fd5.q5 ? -pl.M(90.0f) : 0);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) ((fd5.r5 ? M / 2.0f : M / f) + pl.M(4.0f)), TLObject.FLAG_30));
        }
    }

    public void setRenderer(ge5 ge5Var) {
        this.c = ge5Var;
    }
}
