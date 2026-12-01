// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class inb extends TableLayout {
    public final /* synthetic */ ysb a;
    public final /* synthetic */ knb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public inb(knb knbVar, Context context, ysb ysbVar) {
        super(context);
        this.b = knbVar;
        this.a = ysbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        knb knbVar = this.b;
        RectF rectF = knbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = knbVar.s;
        path.rewind();
        path2 = knbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = knbVar.r;
        paint.setColor(yn2.f(0.1f, ctb.v0(ctb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight() / (knbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ve6.a0;
        TextView textView = knbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = knbVar.s;
        canvas.drawPath(path3, paint);
    }
}
