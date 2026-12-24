// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a4c extends i6b {
    public final b73 a0;
    public final /* synthetic */ y3c b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4c(Context context, y3c y3cVar) {
        super(context, null);
        this.b0 = y3cVar;
        this.a0 = new b73((byte) 13);
    }

    @Override // i6b
    public final boolean H() {
        return false;
    }

    @Override // i6b
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, cn.M(45.0f), getHeight());
        this.a0.l(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.q.x, TLObject.FLAG_30);
        y3c y3cVar = this.b0;
        y3cVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), y3cVar.getMeasuredHeight() + cn.M(24.0f));
    }
}
