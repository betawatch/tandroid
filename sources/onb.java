// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class onb extends rqa {
    public final cn3 m0;
    public final /* synthetic */ trb n0;
    public final /* synthetic */ mnb o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public onb(Context context, trb trbVar, mnb mnbVar) {
        super(context, null);
        this.n0 = trbVar;
        this.o0 = mnbVar;
        this.m0 = new cn3((byte) 8);
    }

    @Override // rqa
    public final boolean O() {
        return false;
    }

    @Override // rqa
    public final boolean P() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.o0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), lq7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, hl.M(45.0f), getHeight());
        this.m0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // rqa
    public final trb getResourceProvider() {
        return this.n0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.q.x, TLObject.FLAG_30);
        mnb mnbVar = this.o0;
        mnbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), mnbVar.getMeasuredHeight() + hl.M(24.0f));
    }
}
