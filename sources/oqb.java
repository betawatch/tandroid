// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oqb extends FrameLayout {
    public final rqb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public oqb(rqb rqbVar, View view, boolean z) {
        super(rqbVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        rqb rqbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = rqbVar.c;
            float f = rqbVar.h;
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
            path = rqbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += rqbVar.f;
            }
            path2 = rqbVar.b;
            path2.addRoundRect(rectF, rqbVar.c, Path.Direction.CW);
            path3 = rqbVar.b;
            canvas2.drawPath(path3, rqbVar.e);
        } else {
            float f5 = rqbVar.h;
            float f6 = rqbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, rqbVar.e);
        }
        super.onDraw(canvas2);
    }
}
