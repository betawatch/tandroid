// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tz5 extends cx7 {
    private Path o3;
    public final /* synthetic */ he8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5(he8 he8Var, Context context) {
        super(context);
        this.p3 = he8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(r0.x1, barView.getLeft() - getLeft(), 0), gl.V1(r0.x1, barView.getTop() - getTop(), 0), gl.V1(r0.x1, barView.getRight() - getLeft(), getWidth()), gl.V1(r0.x1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
