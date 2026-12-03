// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bob extends TableLayout {
    public final /* synthetic */ rtb a;
    public final /* synthetic */ dob b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bob(dob dobVar, Context context, rtb rtbVar) {
        super(context);
        this.b = dobVar;
        this.a = rtbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        dob dobVar = this.b;
        RectF rectF = dobVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = dobVar.s;
        path.rewind();
        path2 = dobVar.s;
        path2.addRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = dobVar.r;
        paint.setColor(lo2.f(0.1f, wtb.v0(wtb.d7, this.a), -1));
        paint.setStrokeWidth(ol.M(1.0f));
        float height = getHeight() / (dobVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = of6.a0;
        TextView textView = dobVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(ol.M(2.0f));
        path3 = dobVar.s;
        canvas.drawPath(path3, paint);
    }
}
