// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class smb extends rpa {
    public final wn3 m0;
    public final /* synthetic */ wqb n0;
    public final /* synthetic */ qmb o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public smb(Context context, wqb wqbVar, qmb qmbVar) {
        super(context, null);
        this.n0 = wqbVar;
        this.o0 = qmbVar;
        this.m0 = new wn3((byte) 8);
    }

    @Override // rpa
    public final boolean O() {
        return false;
    }

    @Override // rpa
    public final boolean P() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.o0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, hm.L(45.0f), getHeight());
        this.m0.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // rpa
    public final wqb getResourceProvider() {
        return this.n0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.q.x, TLObject.FLAG_30);
        qmb qmbVar = this.o0;
        qmbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), qmbVar.getMeasuredHeight() + hm.L(24.0f));
    }
}
