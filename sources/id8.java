// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class id8 extends xb8 {
    private Path r3;
    public final /* synthetic */ xub s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id8(xub xubVar, Context context) {
        super(context);
        this.s3 = xubVar;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = cn.P;
        rectF.set(cn.Y1(r0.j1, barView.getLeft() - getLeft(), 0), cn.Y1(r0.j1, barView.getTop() - getTop(), 0), cn.Y1(r0.j1, barView.getRight() - getLeft(), getWidth()), cn.Y1(r0.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, cn.M(32.0f), cn.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
