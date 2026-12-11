// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class prb extends TextView {
    public final qrb a;
    public boolean b;
    public boolean c;

    public prb(qrb qrbVar, String str) {
        super(qrbVar.getContext());
        this.a = qrbVar;
        ewb ewbVar = qrbVar.a;
        setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        hxb.X(this, jwb.G6, ewbVar);
        setTypeface(am.o());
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
        qrb qrbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = am.M(10.0f);
            float[] fArr = qrbVar.c;
            float f = qrbVar.h;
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
            path = qrbVar.b;
            path.rewind();
            RectF rectF = am.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = qrbVar.b;
            path2.addRoundRect(rectF, qrbVar.c, Path.Direction.CW);
            path3 = qrbVar.b;
            canvas2.drawPath(path3, qrbVar.d);
            path4 = qrbVar.b;
            canvas2.drawPath(path4, qrbVar.e);
        } else {
            float f3 = qrbVar.h;
            float f4 = qrbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, qrbVar.d);
            float f5 = qrbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, qrbVar.e);
        }
        super.onDraw(canvas2);
    }
}
