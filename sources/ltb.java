// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ltb extends jwa {
    public final jp3 U;
    public final /* synthetic */ jtb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltb(Context context, jtb jtbVar) {
        super(context, null);
        this.V = jtbVar;
        this.U = new jp3((byte) 8);
    }

    @Override // jwa
    public final boolean H() {
        return false;
    }

    @Override // jwa
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.V) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, bm.M(45.0f), getHeight());
        this.U.q(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30);
        jtb jtbVar = this.V;
        jtbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), jtbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
