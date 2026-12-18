// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n1c extends FrameLayout {
    public final q1c a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public n1c(q1c q1cVar, View view, boolean z) {
        super(q1cVar.getContext());
        this.d = false;
        this.e = true;
        this.a = q1cVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        }
        addView(view, zdf.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        q1c q1cVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = cm.M(10.0f);
            float[] fArr = q1cVar.c;
            float f = q1cVar.h;
            boolean z2 = this.b;
            float f2 = (z2 && this.d) ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = (z2 && this.e) ? M : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.c;
            float f4 = (z3 && this.e) ? M : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3 || !this.d) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = q1cVar.b;
            path.rewind();
            RectF rectF = cm.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += q1cVar.f;
            }
            path2 = q1cVar.b;
            path2.addRoundRect(rectF, q1cVar.c, Path.Direction.CW);
            path3 = q1cVar.b;
            canvas2.drawPath(path3, q1cVar.e);
        } else {
            float f5 = q1cVar.h;
            float f6 = q1cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, q1cVar.e);
        }
        super.onDraw(canvas2);
    }
}
