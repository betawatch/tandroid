// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rrb extends FrameLayout {
    public final urb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public rrb(urb urbVar, View view, boolean z) {
        super(urbVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        urb urbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = urbVar.c;
            float f = urbVar.h;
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
            path = urbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += urbVar.f;
            }
            path2 = urbVar.b;
            path2.addRoundRect(rectF, urbVar.c, Path.Direction.CW);
            path3 = urbVar.b;
            canvas2.drawPath(path3, urbVar.e);
        } else {
            float f5 = urbVar.h;
            float f6 = urbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, urbVar.e);
        }
        super.onDraw(canvas2);
    }
}
