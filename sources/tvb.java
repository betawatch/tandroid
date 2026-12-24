// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tvb extends FrameLayout {
    public final vvb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public tvb(vvb vvbVar, View view, boolean z) {
        super(vvbVar.getContext());
        this.a = vvbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        }
        addView(view, n6f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        vvb vvbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = vvbVar.c;
            float f = vvbVar.h;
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
            path = vvbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = vvbVar.b;
            path2.addRoundRect(rectF, vvbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = vvbVar.b;
                canvas2.drawPath(path4, vvbVar.d);
            }
            path3 = vvbVar.b;
            canvas2.drawPath(path3, vvbVar.e);
        } else {
            if (this.b) {
                float f5 = vvbVar.h;
                float f6 = vvbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, vvbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = vvbVar.h;
            float f8 = vvbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, vvbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
