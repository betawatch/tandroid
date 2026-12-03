// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p26 extends e08 {
    private Path o3;
    public final /* synthetic */ kh8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p26(kh8 kh8Var, Context context) {
        super(context);
        this.p3 = kh8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = pl.P;
        rectF.set(pl.W1(r0.H1, barView.getLeft() - getLeft(), 0), pl.W1(r0.H1, barView.getTop() - getTop(), 0), pl.W1(r0.H1, barView.getRight() - getLeft(), getWidth()), pl.W1(r0.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, pl.M(32.0f), pl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
