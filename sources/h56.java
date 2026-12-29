// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h56 extends s58 {
    private Path r3;
    public final /* synthetic */ jm8 s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h56(jm8 jm8Var, Context context) {
        super(context);
        this.s3 = jm8Var;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = nm.P;
        rectF.set(nm.Y1(r0.s1, barView.getLeft() - getLeft(), 0), nm.Y1(r0.s1, barView.getTop() - getTop(), 0), nm.Y1(r0.s1, barView.getRight() - getLeft(), getWidth()), nm.Y1(r0.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, nm.M(32.0f), nm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
