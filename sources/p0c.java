// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p0c extends TableLayout {
    public final /* synthetic */ f6c a;
    public final /* synthetic */ r0c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0c(r0c r0cVar, Context context, f6c f6cVar) {
        super(context);
        this.b = r0cVar;
        this.a = f6cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        r0c r0cVar = this.b;
        RectF rectF = r0cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = r0cVar.s;
        path.rewind();
        path2 = r0cVar.s;
        path2.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = r0cVar.r;
        paint.setColor(lq2.f(0.1f, j6c.u0(j6c.X6, this.a), -1));
        paint.setStrokeWidth(cm.M(1.0f));
        float height = getHeight() / (r0cVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = on6.a0;
        TextView textView = r0cVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(cm.M(2.0f));
        path3 = r0cVar.s;
        canvas.drawPath(path3, paint);
    }
}
