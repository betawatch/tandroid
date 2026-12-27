// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kld extends FrameLayout {
    public final nld a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public kld(nld nldVar, View view, boolean z) {
        super(nldVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        nld nldVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = nldVar.c;
            float f = nldVar.h;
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
            path = nldVar.b;
            path.rewind();
            RectF rectF = an.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += nldVar.f;
            }
            path2 = nldVar.b;
            path2.addRoundRect(rectF, nldVar.c, Path.Direction.CW);
            path3 = nldVar.b;
            canvas2.drawPath(path3, nldVar.e);
        } else {
            float f5 = nldVar.h;
            float f6 = nldVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, nldVar.e);
        }
        super.onDraw(canvas2);
    }
}
