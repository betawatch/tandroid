// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ltb extends TextView {
    public final mtb a;
    public boolean b;
    public boolean c;

    public ltb(mtb mtbVar, String str) {
        super(mtbVar.getContext());
        this.a = mtbVar;
        ayb aybVar = mtbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        gzb.X(this, eyb.A6, aybVar);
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
        mtb mtbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = mtbVar.c;
            float f = mtbVar.h;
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
            path = mtbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = mtbVar.b;
            path2.addRoundRect(rectF, mtbVar.c, Path.Direction.CW);
            path3 = mtbVar.b;
            canvas2.drawPath(path3, mtbVar.d);
            path4 = mtbVar.b;
            canvas2.drawPath(path4, mtbVar.e);
        } else {
            float f3 = mtbVar.h;
            float f4 = mtbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, mtbVar.d);
            float f5 = mtbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, mtbVar.e);
        }
        super.onDraw(canvas2);
    }
}
