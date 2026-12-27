// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class db6 extends tb8 {
    private Path r3;
    public final /* synthetic */ bt8 s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db6(bt8 bt8Var, Context context) {
        super(context);
        this.s3 = bt8Var;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = an.P;
        rectF.set(an.Y1(r0.s1, barView.getLeft() - getLeft(), 0), an.Y1(r0.s1, barView.getTop() - getTop(), 0), an.Y1(r0.s1, barView.getRight() - getLeft(), getWidth()), an.Y1(r0.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, an.M(32.0f), an.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
