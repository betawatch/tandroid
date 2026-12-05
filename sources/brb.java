// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class brb extends bua {
    public final oo3 q0;
    public final /* synthetic */ hvb r0;
    public final /* synthetic */ zqb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brb(Context context, hvb hvbVar, zqb zqbVar) {
        super(context, null);
        this.r0 = hvbVar;
        this.s0 = zqbVar;
        this.q0 = new oo3((byte) 8);
    }

    @Override // bua
    public final boolean P() {
        return false;
    }

    @Override // bua
    public final boolean Q() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.s0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), rt7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, pl.M(45.0f), getHeight());
        this.q0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // bua
    public final hvb getResourceProvider() {
        return this.r0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.q.x, TLObject.FLAG_30);
        zqb zqbVar = this.s0;
        zqbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), zqbVar.getMeasuredHeight() + pl.M(24.0f));
    }
}
