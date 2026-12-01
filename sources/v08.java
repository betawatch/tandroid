// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v08 extends nz7 {
    private Path o3;
    public final /* synthetic */ yfb p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v08(yfb yfbVar, Context context) {
        super(context);
        this.p3 = yfbVar;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(r0.t1, barView.getLeft() - getLeft(), 0), gl.V1(r0.t1, barView.getTop() - getTop(), 0), gl.V1(r0.t1, barView.getRight() - getLeft(), getWidth()), gl.V1(r0.t1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
