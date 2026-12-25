// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j2c extends FrameLayout {
    public final l2c a;
    public boolean b;
    public boolean c;
    public boolean d;

    public j2c(l2c l2cVar, View view, boolean z) {
        super(l2cVar.getContext());
        this.a = l2cVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        }
        addView(view, eff.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        l2c l2cVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = l2cVar.c;
            float f = l2cVar.h;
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
            path = l2cVar.b;
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = l2cVar.b;
            path2.addRoundRect(rectF, l2cVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = l2cVar.b;
                canvas2.drawPath(path4, l2cVar.d);
            }
            path3 = l2cVar.b;
            canvas2.drawPath(path3, l2cVar.e);
        } else {
            if (this.b) {
                float f5 = l2cVar.h;
                float f6 = l2cVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, l2cVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = l2cVar.h;
            float f8 = l2cVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, l2cVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
