// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i2c extends FrameLayout {
    public final l2c a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public i2c(l2c l2cVar, View view, boolean z) {
        super(l2cVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        l2c l2cVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = l2cVar.c;
            float f = l2cVar.h;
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
            path = l2cVar.b;
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += l2cVar.f;
            }
            path2 = l2cVar.b;
            path2.addRoundRect(rectF, l2cVar.c, Path.Direction.CW);
            path3 = l2cVar.b;
            canvas2.drawPath(path3, l2cVar.e);
        } else {
            float f5 = l2cVar.h;
            float f6 = l2cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, l2cVar.e);
        }
        super.onDraw(canvas2);
    }
}
