// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ukb extends TableLayout {
    public final /* synthetic */ kqb a;
    public final /* synthetic */ wkb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ukb(wkb wkbVar, Context context, kqb kqbVar) {
        super(context);
        this.b = wkbVar;
        this.a = kqbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        wkb wkbVar = this.b;
        RectF rectF = wkbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = wkbVar.s;
        path.rewind();
        path2 = wkbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = wkbVar.r;
        paint.setColor(en2.f(0.1f, pqb.v0(pqb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight() / (wkbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = sc6.a0;
        TextView textView = wkbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = wkbVar.s;
        canvas.drawPath(path3, paint);
    }
}
