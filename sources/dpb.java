// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dpb extends TextView {
    public final epb a;
    public boolean b;
    public boolean c;

    public dpb(epb epbVar, String str) {
        super(epbVar.getContext());
        this.a = epbVar;
        stb stbVar = epbVar.a;
        setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        uub.X(this, wtb.G6, stbVar);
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
        epb epbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = pl.M(10.0f);
            float[] fArr = epbVar.c;
            float f = epbVar.h;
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
            path = epbVar.b;
            path.rewind();
            RectF rectF = pl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = epbVar.b;
            path2.addRoundRect(rectF, epbVar.c, Path.Direction.CW);
            path3 = epbVar.b;
            canvas2.drawPath(path3, epbVar.d);
            path4 = epbVar.b;
            canvas2.drawPath(path4, epbVar.e);
        } else {
            float f3 = epbVar.h;
            float f4 = epbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, epbVar.d);
            float f5 = epbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, epbVar.e);
        }
        super.onDraw(canvas2);
    }
}
