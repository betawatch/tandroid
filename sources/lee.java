// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lee extends FrameLayout {
    public final nee a;
    public boolean b;
    public boolean c;
    public boolean d;

    public lee(nee neeVar, View view, boolean z) {
        super(neeVar.getContext());
        this.a = neeVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        }
        addView(view, nqh.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        nee neeVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = neeVar.c;
            float f = neeVar.h;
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
            path = neeVar.b;
            path.rewind();
            RectF rectF = nm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = neeVar.b;
            path2.addRoundRect(rectF, neeVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = neeVar.b;
                canvas2.drawPath(path4, neeVar.d);
            }
            path3 = neeVar.b;
            canvas2.drawPath(path3, neeVar.e);
        } else {
            if (this.b) {
                float f5 = neeVar.h;
                float f6 = neeVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, neeVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = neeVar.h;
            float f8 = neeVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, neeVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
