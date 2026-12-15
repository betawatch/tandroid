// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class stb extends mwa {
    public final lp3 U;
    public final /* synthetic */ qtb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public stb(Context context, qtb qtbVar) {
        super(context, null);
        this.V = qtbVar;
        this.U = new lp3((byte) 8);
    }

    @Override // mwa
    public final boolean H() {
        return false;
    }

    @Override // mwa
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.V) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), rv7.d4, 31);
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
        qtb qtbVar = this.V;
        qtbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), qtbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
