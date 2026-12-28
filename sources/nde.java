// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nde extends TableLayout {
    public final /* synthetic */ wie a;
    public final /* synthetic */ pde b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nde(pde pdeVar, Context context, wie wieVar) {
        super(context);
        this.b = pdeVar;
        this.a = wieVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        pde pdeVar = this.b;
        RectF rectF = pdeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = pdeVar.s;
        path.rewind();
        path2 = pdeVar.s;
        path2.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = pdeVar.r;
        paint.setColor(ro2.f(0.1f, aje.u0(aje.X6, this.a), -1));
        paint.setStrokeWidth(nm.M(1.0f));
        float height = getHeight() / (pdeVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ki6.a0;
        TextView textView = pdeVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(nm.M(2.0f));
        path3 = pdeVar.s;
        canvas.drawPath(path3, paint);
    }
}
