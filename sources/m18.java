// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m18 extends e08 {
    private Path o3;
    public final /* synthetic */ sgb p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m18(sgb sgbVar, Context context) {
        super(context);
        this.p3 = sgbVar;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = pl.P;
        rectF.set(pl.W1(r0.x1, barView.getLeft() - getLeft(), 0), pl.W1(r0.x1, barView.getTop() - getTop(), 0), pl.W1(r0.x1, barView.getRight() - getLeft(), getWidth()), pl.W1(r0.x1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, pl.M(32.0f), pl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
