// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class srb extends FrameLayout {
    public final urb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public srb(urb urbVar, View view, boolean z) {
        super(urbVar.getContext());
        this.a = urbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, k1f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        urb urbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = urbVar.c;
            float f = urbVar.h;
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
            path = urbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = urbVar.b;
            path2.addRoundRect(rectF, urbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = urbVar.b;
                canvas2.drawPath(path4, urbVar.d);
            }
            path3 = urbVar.b;
            canvas2.drawPath(path3, urbVar.e);
        } else {
            if (this.b) {
                float f5 = urbVar.h;
                float f6 = urbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, urbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = urbVar.h;
            float f8 = urbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, urbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
