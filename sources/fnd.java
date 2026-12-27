// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fnd extends b6b {
    public final t63 a0;
    public final /* synthetic */ dnd b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnd(Context context, dnd dndVar) {
        super(context, null);
        this.b0 = dndVar;
        this.a0 = new t63((byte) 13);
    }

    @Override // b6b
    public final boolean H() {
        return false;
    }

    @Override // b6b
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), e38.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, an.M(45.0f), getHeight());
        this.a0.l(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30);
        dnd dndVar = this.b0;
        dndVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), dndVar.getMeasuredHeight() + an.M(24.0f));
    }
}
