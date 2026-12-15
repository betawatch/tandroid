// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jtb extends FrameLayout {
    public final mtb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public jtb(mtb mtbVar, View view, boolean z) {
        super(mtbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = mtbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, j3f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        mtb mtbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = mtbVar.c;
            float f = mtbVar.h;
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
            path = mtbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += mtbVar.f;
            }
            path2 = mtbVar.b;
            path2.addRoundRect(rectF, mtbVar.c, Path.Direction.CW);
            path3 = mtbVar.b;
            canvas2.drawPath(path3, mtbVar.e);
        } else {
            float f5 = mtbVar.h;
            float f6 = mtbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, mtbVar.e);
        }
        super.onDraw(canvas2);
    }
}
