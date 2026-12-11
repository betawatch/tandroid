// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class orb extends FrameLayout {
    public final qrb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public orb(qrb qrbVar, View view, boolean z) {
        super(qrbVar.getContext());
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
        Path path4;
        boolean z = this.c;
        qrb qrbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = am.M(10.0f);
            float[] fArr = qrbVar.c;
            float f = qrbVar.h;
            boolean z2 = this.c;
            float f2 = z2 ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = z2 ? M : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.d;
            float f4 = z3 ? M : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = qrbVar.b;
            path.rewind();
            RectF rectF = am.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = qrbVar.b;
            path2.addRoundRect(rectF, qrbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = qrbVar.b;
                canvas2.drawPath(path4, qrbVar.d);
            }
            path3 = qrbVar.b;
            canvas2.drawPath(path3, qrbVar.e);
        } else {
            if (this.b) {
                float f5 = qrbVar.h;
                float f6 = qrbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, qrbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = qrbVar.h;
            float f8 = qrbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, qrbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
