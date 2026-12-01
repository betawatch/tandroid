// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class job extends TextView {
    public final kob a;
    public boolean b;
    public boolean c;

    public job(kob kobVar, String str) {
        super(kobVar.getContext());
        this.a = kobVar;
        ysb ysbVar = kobVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        aub.X(this, ctb.G6, ysbVar);
        setTypeface(gl.o());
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
        kob kobVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = kobVar.c;
            float f = kobVar.h;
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
            path = kobVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = kobVar.b;
            path2.addRoundRect(rectF, kobVar.c, Path.Direction.CW);
            path3 = kobVar.b;
            canvas2.drawPath(path3, kobVar.d);
            path4 = kobVar.b;
            canvas2.drawPath(path4, kobVar.e);
        } else {
            float f3 = kobVar.h;
            float f4 = kobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, kobVar.d);
            float f5 = kobVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, kobVar.e);
        }
        super.onDraw(canvas2);
    }
}
