// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class opb extends psa {
    public final no3 q0;
    public final /* synthetic */ stb r0;
    public final /* synthetic */ mpb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opb(Context context, stb stbVar, mpb mpbVar) {
        super(context, null);
        this.r0 = stbVar;
        this.s0 = mpbVar;
        this.q0 = new no3((byte) 8);
    }

    @Override // psa
    public final boolean P() {
        return false;
    }

    @Override // psa
    public final boolean Q() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.s0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, ol.M(45.0f), getHeight());
        this.q0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // psa
    public final stb getResourceProvider() {
        return this.r0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.q.x, TLObject.FLAG_30);
        mpb mpbVar = this.s0;
        mpbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), mpbVar.getMeasuredHeight() + ol.M(24.0f));
    }
}
