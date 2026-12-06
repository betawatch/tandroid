// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class irb extends kua {
    public final uo3 T;
    public final /* synthetic */ grb U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irb(Context context, grb grbVar) {
        super(context, null);
        this.U = grbVar;
        this.T = new uo3((byte) 8);
    }

    @Override // kua
    public final boolean H() {
        return false;
    }

    @Override // kua
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.U) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, ul.M(45.0f), getHeight());
        this.T.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.q.x, TLObject.FLAG_30);
        grb grbVar = this.U;
        grbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), grbVar.getMeasuredHeight() + ul.M(24.0f));
    }
}
