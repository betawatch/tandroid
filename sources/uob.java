// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uob extends vra {
    public final vn3 m0;
    public final /* synthetic */ ysb n0;
    public final /* synthetic */ sob o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uob(Context context, ysb ysbVar, sob sobVar) {
        super(context, null);
        this.n0 = ysbVar;
        this.o0 = sobVar;
        this.m0 = new vn3((byte) 8);
    }

    @Override // vra
    public final boolean O() {
        return false;
    }

    @Override // vra
    public final boolean P() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.o0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), nr7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, gl.M(45.0f), getHeight());
        this.m0.s(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // vra
    public final ysb getResourceProvider() {
        return this.n0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30);
        sob sobVar = this.o0;
        sobVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), sobVar.getMeasuredHeight() + gl.M(24.0f));
    }
}
