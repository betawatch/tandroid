// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uvb extends TextView {
    public final vvb a;
    public boolean b;
    public boolean c;

    public uvb(vvb vvbVar, String str) {
        super(vvbVar.getContext());
        this.a = vvbVar;
        k0c k0cVar = vvbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        r1c.X(this, p0c.A6, k0cVar);
        setTypeface(bm.o());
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
        vvb vvbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = vvbVar.c;
            float f = vvbVar.h;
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
            path = vvbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = vvbVar.b;
            path2.addRoundRect(rectF, vvbVar.c, Path.Direction.CW);
            path3 = vvbVar.b;
            canvas2.drawPath(path3, vvbVar.d);
            path4 = vvbVar.b;
            canvas2.drawPath(path4, vvbVar.e);
        } else {
            float f3 = vvbVar.h;
            float f4 = vvbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, vvbVar.d);
            float f5 = vvbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, vvbVar.e);
        }
        super.onDraw(canvas2);
    }
}
