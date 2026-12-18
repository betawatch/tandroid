// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p1c extends TextView {
    public final q1c a;
    public boolean b;
    public boolean c;

    public p1c(q1c q1cVar, String str) {
        super(q1cVar.getContext());
        this.a = q1cVar;
        f6c f6cVar = q1cVar.a;
        setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        m7c.X(this, j6c.A6, f6cVar);
        setTypeface(cm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.b;
        q1c q1cVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = cm.M(10.0f);
            float[] fArr = q1cVar.c;
            float f = q1cVar.h;
            float f2 = this.b ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = q1cVar.b;
            path.rewind();
            RectF rectF = cm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = q1cVar.b;
            path2.addRoundRect(rectF, q1cVar.c, Path.Direction.CW);
            path3 = q1cVar.b;
            canvas2.drawPath(path3, q1cVar.d);
            path4 = q1cVar.b;
            canvas2.drawPath(path4, q1cVar.e);
        } else {
            float f3 = q1cVar.h;
            float f4 = q1cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, q1cVar.d);
            float f5 = q1cVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, q1cVar.e);
        }
        super.onDraw(canvas2);
    }
}
