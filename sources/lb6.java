// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lb6 extends xb8 {
    private Path r3;
    public final /* synthetic */ ft8 s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb6(ft8 ft8Var, Context context) {
        super(context);
        this.s3 = ft8Var;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = cn.P;
        rectF.set(cn.Y1(r0.s1, barView.getLeft() - getLeft(), 0), cn.Y1(r0.s1, barView.getTop() - getTop(), 0), cn.Y1(r0.s1, barView.getRight() - getLeft(), getWidth()), cn.Y1(r0.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, cn.M(32.0f), cn.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
