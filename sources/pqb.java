// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pqb extends FrameLayout {
    public final rqb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public pqb(rqb rqbVar, View view, boolean z) {
        super(rqbVar.getContext());
        this.a = rqbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        }
        addView(view, j0f.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        rqb rqbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = rqbVar.c;
            float f = rqbVar.h;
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
            path = rqbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = rqbVar.b;
            path2.addRoundRect(rectF, rqbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = rqbVar.b;
                canvas2.drawPath(path4, rqbVar.d);
            }
            path3 = rqbVar.b;
            canvas2.drawPath(path3, rqbVar.e);
        } else {
            if (this.b) {
                float f5 = rqbVar.h;
                float f6 = rqbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, rqbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = rqbVar.h;
            float f8 = rqbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, rqbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
