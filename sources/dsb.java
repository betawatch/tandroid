// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dsb extends hva {
    public final xo3 T;
    public final /* synthetic */ bsb U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsb(Context context, bsb bsbVar) {
        super(context, null);
        this.U = bsbVar;
        this.T = new xo3((byte) 8);
    }

    @Override // hva
    public final boolean H() {
        return false;
    }

    @Override // hva
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.U) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), dv7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, bm.M(45.0f), getHeight());
        this.T.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30);
        bsb bsbVar = this.U;
        bsbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bsbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
