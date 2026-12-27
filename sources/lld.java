// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lld extends FrameLayout {
    public final nld a;
    public boolean b;
    public boolean c;
    public boolean d;

    public lld(nld nldVar, View view, boolean z) {
        super(nldVar.getContext());
        this.a = nldVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        }
        addView(view, hyg.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        nld nldVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = nldVar.c;
            float f = nldVar.h;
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
            path = nldVar.b;
            path.rewind();
            RectF rectF = an.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = nldVar.b;
            path2.addRoundRect(rectF, nldVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = nldVar.b;
                canvas2.drawPath(path4, nldVar.d);
            }
            path3 = nldVar.b;
            canvas2.drawPath(path3, nldVar.e);
        } else {
            if (this.b) {
                float f5 = nldVar.h;
                float f6 = nldVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, nldVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = nldVar.h;
            float f8 = nldVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, nldVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
