// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class r28 extends i18 {
    private Path r3;
    public final /* synthetic */ sdb s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r28(sdb sdbVar, Context context) {
        super(context);
        this.s3 = sdbVar;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = pm.P;
        rectF.set(pm.Y1(r0.j1, barView.getLeft() - getLeft(), 0), pm.Y1(r0.j1, barView.getTop() - getTop(), 0), pm.Y1(r0.j1, barView.getRight() - getLeft(), getWidth()), pm.Y1(r0.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, pm.M(32.0f), pm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
