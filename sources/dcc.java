// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dcc extends xxa {
    public final wo3 V;
    public final /* synthetic */ gcc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcc(gcc gccVar, Context context) {
        super(context);
        this.W = gccVar;
        this.V = new wo3((byte) 8);
    }

    @Override // xxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = am.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ru7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        bya.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = am.P;
        rectF.set((getWidth() - M) - am.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
