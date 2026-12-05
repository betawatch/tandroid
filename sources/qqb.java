// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qqb extends TextView {
    public final rqb a;
    public boolean b;
    public boolean c;

    public qqb(rqb rqbVar, String str) {
        super(rqbVar.getContext());
        this.a = rqbVar;
        hvb hvbVar = rqbVar.a;
        setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        jwb.X(this, lvb.G6, hvbVar);
        setTypeface(pl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.b;
        rqb rqbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = rqbVar.c;
            float f = rqbVar.h;
            float f2 = this.b ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = rqbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = rqbVar.b;
            path2.addRoundRect(rectF, rqbVar.c, Path.Direction.CW);
            path3 = rqbVar.b;
            canvas2.drawPath(path3, rqbVar.d);
            path4 = rqbVar.b;
            canvas2.drawPath(path4, rqbVar.e);
        } else {
            float f3 = rqbVar.h;
            float f4 = rqbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, rqbVar.d);
            float f5 = rqbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, rqbVar.e);
        }
        super.onDraw(canvas2);
    }
}
