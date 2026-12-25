// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u2c extends j5b {
    public final z63 a0;
    public final /* synthetic */ s2c b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2c(Context context, s2c s2cVar) {
        super(context, null);
        this.b0 = s2cVar;
        this.a0 = new z63((byte) 13);
    }

    @Override // j5b
    public final boolean H() {
        return false;
    }

    @Override // j5b
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.d4, 31);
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
        s2c s2cVar = this.b0;
        s2cVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), s2cVar.getMeasuredHeight() + cn.M(24.0f));
    }
}
