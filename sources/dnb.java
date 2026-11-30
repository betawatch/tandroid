// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dnb extends FrameLayout {
    public final fnb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public dnb(fnb fnbVar, View view, boolean z) {
        super(fnbVar.getContext());
        this.a = fnbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        }
        addView(view, rwe.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        fnb fnbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = hl.M(10.0f);
            float[] fArr = fnbVar.c;
            float f = fnbVar.h;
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
            path = fnbVar.b;
            path.rewind();
            RectF rectF = hl.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = fnbVar.b;
            path2.addRoundRect(rectF, fnbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = fnbVar.b;
                canvas2.drawPath(path4, fnbVar.d);
            }
            path3 = fnbVar.b;
            canvas2.drawPath(path3, fnbVar.e);
        } else {
            if (this.b) {
                float f5 = fnbVar.h;
                float f6 = fnbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, fnbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = fnbVar.h;
            float f8 = fnbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, fnbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
