// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class npb extends osa {
    public final no3 q0;
    public final /* synthetic */ rtb r0;
    public final /* synthetic */ lpb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npb(Context context, rtb rtbVar, lpb lpbVar) {
        super(context, null);
        this.r0 = rtbVar;
        this.s0 = lpbVar;
        this.q0 = new no3((byte) 8);
    }

    @Override // osa
    public final boolean P() {
        return false;
    }

    @Override // osa
    public final boolean Q() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.s0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ds7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, ol.M(45.0f), getHeight());
        this.q0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // osa
    public final rtb getResourceProvider() {
        return this.r0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.q.x, TLObject.FLAG_30);
        lpb lpbVar = this.s0;
        lpbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), lpbVar.getMeasuredHeight() + ol.M(24.0f));
    }
}
