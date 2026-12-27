// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mld extends TextView {
    public static final /* synthetic */ int d = 0;
    public final nld a;
    public boolean b;
    public boolean c;

    public mld(nld nldVar, String str) {
        super(nldVar.getContext());
        this.a = nldVar;
        bqd bqdVar = nldVar.a;
        setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        hrd.X(this, fqd.A6, bqdVar);
        setTypeface(an.o());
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
        nld nldVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = an.M(10.0f);
            float[] fArr = nldVar.c;
            float f = nldVar.h;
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
            path = nldVar.b;
            path.rewind();
            RectF rectF = an.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = nldVar.b;
            path2.addRoundRect(rectF, nldVar.c, Path.Direction.CW);
            path3 = nldVar.b;
            canvas2.drawPath(path3, nldVar.d);
            path4 = nldVar.b;
            canvas2.drawPath(path4, nldVar.e);
        } else {
            float f3 = nldVar.h;
            float f4 = nldVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, nldVar.d);
            float f5 = nldVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, nldVar.e);
        }
        super.onDraw(canvas2);
    }
}
