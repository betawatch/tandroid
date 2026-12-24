// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q3c extends TextView {
    public final r3c a;
    public boolean b;
    public boolean c;

    public q3c(r3c r3cVar, String str) {
        super(r3cVar.getContext());
        this.a = r3cVar;
        h8c h8cVar = r3cVar.a;
        setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        n9c.X(this, l8c.A6, h8cVar);
        setTypeface(cn.o());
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
        r3c r3cVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = r3cVar.c;
            float f = r3cVar.h;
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
            path = r3cVar.b;
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = r3cVar.b;
            path2.addRoundRect(rectF, r3cVar.c, Path.Direction.CW);
            path3 = r3cVar.b;
            canvas2.drawPath(path3, r3cVar.d);
            path4 = r3cVar.b;
            canvas2.drawPath(path4, r3cVar.e);
        } else {
            float f3 = r3cVar.h;
            float f4 = r3cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, r3cVar.d);
            float f5 = r3cVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, r3cVar.e);
        }
        super.onDraw(canvas2);
    }
}
