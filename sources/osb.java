// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class osb extends TableLayout {
    public final /* synthetic */ cyb a;
    public final /* synthetic */ qsb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osb(qsb qsbVar, Context context, cyb cybVar) {
        super(context);
        this.b = qsbVar;
        this.a = cybVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        qsb qsbVar = this.b;
        RectF rectF = qsbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = qsbVar.s;
        path.rewind();
        path2 = qsbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = qsbVar.r;
        paint.setColor(hp2.f(0.1f, gyb.u0(gyb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (qsbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ki6.a0;
        TextView textView = qsbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = qsbVar.s;
        canvas.drawPath(path3, paint);
    }
}
