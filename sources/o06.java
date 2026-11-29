// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o06 extends nx7 {
    private Path o3;
    public final /* synthetic */ re8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o06(re8 re8Var, Context context) {
        super(context);
        this.p3 = re8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = hm.P;
        rectF.set(hm.U1(r0.D1, barView.getLeft() - getLeft(), 0), hm.U1(r0.D1, barView.getTop() - getTop(), 0), hm.U1(r0.D1, barView.getRight() - getLeft(), getWidth()), hm.U1(r0.D1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, hm.L(32.0f), hm.L(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
