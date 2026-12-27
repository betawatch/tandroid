// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class umd extends FrameLayout {
    public final wmd a;
    public boolean b;
    public boolean c;
    public boolean d;

    public umd(wmd wmdVar, View view, boolean z) {
        super(wmdVar.getContext());
        this.a = wmdVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        }
        addView(view, tzg.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        wmd wmdVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = wmdVar.c;
            float f = wmdVar.h;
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
            path = wmdVar.b;
            path.rewind();
            RectF rectF = an.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = wmdVar.b;
            path2.addRoundRect(rectF, wmdVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = wmdVar.b;
                canvas2.drawPath(path4, wmdVar.d);
            }
            path3 = wmdVar.b;
            canvas2.drawPath(path3, wmdVar.e);
        } else {
            if (this.b) {
                float f5 = wmdVar.h;
                float f6 = wmdVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, wmdVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = wmdVar.h;
            float f8 = wmdVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, wmdVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
