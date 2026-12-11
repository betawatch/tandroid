// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nrb extends FrameLayout {
    public final qrb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public nrb(qrb qrbVar, View view, boolean z) {
        super(qrbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = qrbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        }
        addView(view, b1f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        qrb qrbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = am.M(10.0f);
            float[] fArr = qrbVar.c;
            float f = qrbVar.h;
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
            path = qrbVar.b;
            path.rewind();
            RectF rectF = am.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += qrbVar.f;
            }
            path2 = qrbVar.b;
            path2.addRoundRect(rectF, qrbVar.c, Path.Direction.CW);
            path3 = qrbVar.b;
            canvas2.drawPath(path3, qrbVar.e);
        } else {
            float f5 = qrbVar.h;
            float f6 = qrbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, qrbVar.e);
        }
        super.onDraw(canvas2);
    }
}
