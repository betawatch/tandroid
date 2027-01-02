// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uz5 extends sy7 {
    private Path r3;
    public final /* synthetic */ ue8 s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz5(ue8 ue8Var, Context context) {
        super(context);
        this.s3 = ue8Var;
        this.r3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.s3.getBarView();
        RectF rectF = pm.P;
        rectF.set(pm.Y1(r0.s1, barView.getLeft() - getLeft(), 0), pm.Y1(r0.s1, barView.getTop() - getTop(), 0), pm.Y1(r0.s1, barView.getRight() - getLeft(), getWidth()), pm.Y1(r0.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, pm.M(32.0f), pm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
