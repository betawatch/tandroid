// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class job extends FrameLayout {
    public final lob a;
    public boolean b;
    public boolean c;
    public boolean d;

    public job(lob lobVar, View view, boolean z) {
        super(lobVar.getContext());
        this.a = lobVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        }
        addView(view, vxe.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        lob lobVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = lobVar.c;
            float f = lobVar.h;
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
            path = lobVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = lobVar.b;
            path2.addRoundRect(rectF, lobVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = lobVar.b;
                canvas2.drawPath(path4, lobVar.d);
            }
            path3 = lobVar.b;
            canvas2.drawPath(path3, lobVar.e);
        } else {
            if (this.b) {
                float f5 = lobVar.h;
                float f6 = lobVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, lobVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = lobVar.h;
            float f8 = lobVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, lobVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
