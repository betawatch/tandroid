// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p3c extends FrameLayout {
    public final r3c a;
    public boolean b;
    public boolean c;
    public boolean d;

    public p3c(r3c r3cVar, View view, boolean z) {
        super(r3cVar.getContext());
        this.a = r3cVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        }
        addView(view, mgf.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        r3c r3cVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = r3cVar.c;
            float f = r3cVar.h;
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
            path = r3cVar.b;
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = r3cVar.b;
            path2.addRoundRect(rectF, r3cVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = r3cVar.b;
                canvas2.drawPath(path4, r3cVar.d);
            }
            path3 = r3cVar.b;
            canvas2.drawPath(path3, r3cVar.e);
        } else {
            if (this.b) {
                float f5 = r3cVar.h;
                float f6 = r3cVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, r3cVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = r3cVar.h;
            float f8 = r3cVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, r3cVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
