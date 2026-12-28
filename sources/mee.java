// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mee extends TextView {
    public static final /* synthetic */ int d = 0;
    public final nee a;
    public boolean b;
    public boolean c;

    public mee(nee neeVar, String str) {
        super(neeVar.getContext());
        this.a = neeVar;
        wie wieVar = neeVar.a;
        setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        cke.X(this, aje.A6, wieVar);
        setTypeface(nm.o());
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
        nee neeVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = neeVar.c;
            float f = neeVar.h;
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
            path = neeVar.b;
            path.rewind();
            RectF rectF = nm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = neeVar.b;
            path2.addRoundRect(rectF, neeVar.c, Path.Direction.CW);
            path3 = neeVar.b;
            canvas2.drawPath(path3, neeVar.d);
            path4 = neeVar.b;
            canvas2.drawPath(path4, neeVar.e);
        } else {
            float f3 = neeVar.h;
            float f4 = neeVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, neeVar.d);
            float f5 = neeVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, neeVar.e);
        }
        super.onDraw(canvas2);
    }
}
