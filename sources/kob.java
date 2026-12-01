// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kob extends TextView {
    public final lob a;
    public boolean b;
    public boolean c;

    public kob(lob lobVar, String str) {
        super(lobVar.getContext());
        this.a = lobVar;
        atb atbVar = lobVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        cub.X(this, etb.G6, atbVar);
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
        lob lobVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = lobVar.c;
            float f = lobVar.h;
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
            path = lobVar.b;
            path.rewind();
            RectF rectF = gl.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = lobVar.b;
            path2.addRoundRect(rectF, lobVar.c, Path.Direction.CW);
            path3 = lobVar.b;
            canvas2.drawPath(path3, lobVar.d);
            path4 = lobVar.b;
            canvas2.drawPath(path4, lobVar.e);
        } else {
            float f3 = lobVar.h;
            float f4 = lobVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, lobVar.d);
            float f5 = lobVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, lobVar.e);
        }
        super.onDraw(canvas2);
    }
}
