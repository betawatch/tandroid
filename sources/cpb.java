// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cpb extends TextView {
    public final dpb a;
    public boolean b;
    public boolean c;

    public cpb(dpb dpbVar, String str) {
        super(dpbVar.getContext());
        this.a = dpbVar;
        rtb rtbVar = dpbVar.a;
        setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        uub.X(this, wtb.G6, rtbVar);
        setTypeface(ol.o());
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
        dpb dpbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = dpbVar.c;
            float f = dpbVar.h;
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
            path = dpbVar.b;
            path.rewind();
            RectF rectF = ol.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = dpbVar.b;
            path2.addRoundRect(rectF, dpbVar.c, Path.Direction.CW);
            path3 = dpbVar.b;
            canvas2.drawPath(path3, dpbVar.d);
            path4 = dpbVar.b;
            canvas2.drawPath(path4, dpbVar.e);
        } else {
            float f3 = dpbVar.h;
            float f4 = dpbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, dpbVar.d);
            float f5 = dpbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, dpbVar.e);
        }
        super.onDraw(canvas2);
    }
}
