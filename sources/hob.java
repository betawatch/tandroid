// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hob extends FrameLayout {
    public final kob a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public hob(kob kobVar, View view, boolean z) {
        super(kobVar.getContext());
        this.d = false;
        this.e = true;
        this.a = kobVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        }
        addView(view, uxe.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        kob kobVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = kobVar.c;
            float f = kobVar.h;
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
            path = kobVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += kobVar.f;
            }
            path2 = kobVar.b;
            path2.addRoundRect(rectF, kobVar.c, Path.Direction.CW);
            path3 = kobVar.b;
            canvas2.drawPath(path3, kobVar.e);
        } else {
            float f5 = kobVar.h;
            float f6 = kobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, kobVar.e);
        }
        super.onDraw(canvas2);
    }
}
