// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class otb extends TextView {
    public final ptb a;
    public boolean b;
    public boolean c;

    public otb(ptb ptbVar, String str) {
        super(ptbVar.getContext());
        this.a = ptbVar;
        cyb cybVar = ptbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        izb.X(this, gyb.A6, cybVar);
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
        ptb ptbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ptbVar.c;
            float f = ptbVar.h;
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
            path = ptbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = ptbVar.b;
            path2.addRoundRect(rectF, ptbVar.c, Path.Direction.CW);
            path3 = ptbVar.b;
            canvas2.drawPath(path3, ptbVar.d);
            path4 = ptbVar.b;
            canvas2.drawPath(path4, ptbVar.e);
        } else {
            float f3 = ptbVar.h;
            float f4 = ptbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, ptbVar.d);
            float f5 = ptbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, ptbVar.e);
        }
        super.onDraw(canvas2);
    }
}
