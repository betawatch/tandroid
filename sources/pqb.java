// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pqb extends TableLayout {
    public final /* synthetic */ ewb a;
    public final /* synthetic */ rqb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqb(rqb rqbVar, Context context, ewb ewbVar) {
        super(context);
        this.b = rqbVar;
        this.a = ewbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        rqb rqbVar = this.b;
        RectF rectF = rqbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = rqbVar.s;
        path.rewind();
        path2 = rqbVar.s;
        path2.addRoundRect(rectF, am.M(6.0f), am.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = rqbVar.r;
        paint.setColor(vo2.f(0.1f, jwb.w0(jwb.d7, this.a), -1));
        paint.setStrokeWidth(am.M(1.0f));
        float height = getHeight() / (rqbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = jh6.a0;
        TextView textView = rqbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(am.M(2.0f));
        path3 = rqbVar.s;
        canvas.drawPath(path3, paint);
    }
}
