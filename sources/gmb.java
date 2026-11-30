// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gmb extends jpa {
    public final zm3 g0;
    public final /* synthetic */ kqb h0;
    public final /* synthetic */ emb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(Context context, kqb kqbVar, emb embVar) {
        super(context, null);
        this.h0 = kqbVar;
        this.i0 = embVar;
        this.g0 = new zm3((byte) 7);
    }

    @Override // jpa
    public final boolean O() {
        return false;
    }

    @Override // jpa
    public final boolean P() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ep7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, gl.M(45.0f), getHeight());
        this.g0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // jpa
    public final kqb getResourceProvider() {
        return this.h0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30);
        emb embVar = this.i0;
        embVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), embVar.getMeasuredHeight() + gl.M(24.0f));
    }
}
