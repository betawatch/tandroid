// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iob extends FrameLayout {
    public final lob a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public iob(lob lobVar, View view, boolean z) {
        super(lobVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        lob lobVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = lobVar.c;
            float f = lobVar.h;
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
            path = lobVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += lobVar.f;
            }
            path2 = lobVar.b;
            path2.addRoundRect(rectF, lobVar.c, Path.Direction.CW);
            path3 = lobVar.b;
            canvas2.drawPath(path3, lobVar.e);
        } else {
            float f5 = lobVar.h;
            float f6 = lobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, lobVar.e);
        }
        super.onDraw(canvas2);
    }
}
