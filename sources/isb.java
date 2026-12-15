// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class isb extends TableLayout {
    public final /* synthetic */ yxb a;
    public final /* synthetic */ ksb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isb(ksb ksbVar, Context context, yxb yxbVar) {
        super(context);
        this.b = ksbVar;
        this.a = yxbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        ksb ksbVar = this.b;
        RectF rectF = ksbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = ksbVar.s;
        path.rewind();
        path2 = ksbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = ksbVar.r;
        paint.setColor(hp2.f(0.1f, cyb.u0(cyb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (ksbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = hi6.a0;
        TextView textView = ksbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = ksbVar.s;
        canvas.drawPath(path3, paint);
    }
}
