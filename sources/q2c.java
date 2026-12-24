// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q2c extends TableLayout {
    public final /* synthetic */ h8c a;
    public final /* synthetic */ s2c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2c(s2c s2cVar, Context context, h8c h8cVar) {
        super(context);
        this.b = s2cVar;
        this.a = h8cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        s2c s2cVar = this.b;
        RectF rectF = s2cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = s2cVar.s;
        path.rewind();
        path2 = s2cVar.s;
        path2.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = s2cVar.r;
        paint.setColor(or2.f(0.1f, l8c.u0(l8c.X6, this.a), -1));
        paint.setStrokeWidth(cn.M(1.0f));
        float height = getHeight() / (s2cVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = xo6.a0;
        TextView textView = s2cVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(cn.M(2.0f));
        path3 = s2cVar.s;
        canvas.drawPath(path3, paint);
    }
}
