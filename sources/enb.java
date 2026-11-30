// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class enb extends TextView {
    public final fnb a;
    public boolean b;
    public boolean c;

    public enb(fnb fnbVar, String str) {
        super(fnbVar.getContext());
        this.a = fnbVar;
        trb trbVar = fnbVar.a;
        setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        vsb.X(this, xrb.G6, trbVar);
        setTypeface(hl.o());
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
        fnb fnbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = hl.M(10.0f);
            float[] fArr = fnbVar.c;
            float f = fnbVar.h;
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
            path = fnbVar.b;
            path.rewind();
            RectF rectF = hl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = fnbVar.b;
            path2.addRoundRect(rectF, fnbVar.c, Path.Direction.CW);
            path3 = fnbVar.b;
            canvas2.drawPath(path3, fnbVar.d);
            path4 = fnbVar.b;
            canvas2.drawPath(path4, fnbVar.e);
        } else {
            float f3 = fnbVar.h;
            float f4 = fnbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, fnbVar.d);
            float f5 = fnbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, fnbVar.e);
        }
        super.onDraw(canvas2);
    }
}
