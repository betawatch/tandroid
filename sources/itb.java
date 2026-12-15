// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class itb extends TextView {
    public final jtb a;
    public boolean b;
    public boolean c;

    public itb(jtb jtbVar, String str) {
        super(jtbVar.getContext());
        this.a = jtbVar;
        yxb yxbVar = jtbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        ezb.X(this, cyb.A6, yxbVar);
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
        jtb jtbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = jtbVar.c;
            float f = jtbVar.h;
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
            path = jtbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = jtbVar.b;
            path2.addRoundRect(rectF, jtbVar.c, Path.Direction.CW);
            path3 = jtbVar.b;
            canvas2.drawPath(path3, jtbVar.d);
            path4 = jtbVar.b;
            canvas2.drawPath(path4, jtbVar.e);
        } else {
            float f3 = jtbVar.h;
            float f4 = jtbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, jtbVar.d);
            float f5 = jtbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, jtbVar.e);
        }
        super.onDraw(canvas2);
    }
}
