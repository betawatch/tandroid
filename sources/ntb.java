// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ntb extends FrameLayout {
    public final ptb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public ntb(ptb ptbVar, View view, boolean z) {
        super(ptbVar.getContext());
        this.a = ptbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, l3f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        ptb ptbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ptbVar.c;
            float f = ptbVar.h;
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
            path = ptbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = ptbVar.b;
            path2.addRoundRect(rectF, ptbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = ptbVar.b;
                canvas2.drawPath(path4, ptbVar.d);
            }
            path3 = ptbVar.b;
            canvas2.drawPath(path3, ptbVar.e);
        } else {
            if (this.b) {
                float f5 = ptbVar.h;
                float f6 = ptbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, ptbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = ptbVar.h;
            float f8 = ptbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, ptbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
