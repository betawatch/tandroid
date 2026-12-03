// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bpb extends FrameLayout {
    public final dpb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public bpb(dpb dpbVar, View view, boolean z) {
        super(dpbVar.getContext());
        this.a = dpbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        }
        addView(view, sye.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        dpb dpbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = dpbVar.c;
            float f = dpbVar.h;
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
            path = dpbVar.b;
            path.rewind();
            RectF rectF = ol.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = dpbVar.b;
            path2.addRoundRect(rectF, dpbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = dpbVar.b;
                canvas2.drawPath(path4, dpbVar.d);
            }
            path3 = dpbVar.b;
            canvas2.drawPath(path3, dpbVar.e);
        } else {
            if (this.b) {
                float f5 = dpbVar.h;
                float f6 = dpbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, dpbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = dpbVar.h;
            float f8 = dpbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, dpbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
