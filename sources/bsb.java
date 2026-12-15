// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bsb extends TableLayout {
    public final /* synthetic */ rxb a;
    public final /* synthetic */ dsb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsb(dsb dsbVar, Context context, rxb rxbVar) {
        super(context);
        this.b = dsbVar;
        this.a = rxbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        dsb dsbVar = this.b;
        RectF rectF = dsbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = dsbVar.s;
        path.rewind();
        path2 = dsbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = dsbVar.r;
        paint.setColor(hp2.f(0.1f, vxb.u0(vxb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (dsbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = fi6.a0;
        TextView textView = dsbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = dsbVar.s;
        canvas.drawPath(path3, paint);
    }
}
