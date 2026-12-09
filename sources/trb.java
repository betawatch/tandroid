// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class trb extends TextView {
    public final urb a;
    public boolean b;
    public boolean c;

    public trb(urb urbVar, String str) {
        super(urbVar.getContext());
        this.a = urbVar;
        iwb iwbVar = urbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        lxb.X(this, nwb.G6, iwbVar);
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
        urb urbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = urbVar.c;
            float f = urbVar.h;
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
            path = urbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = urbVar.b;
            path2.addRoundRect(rectF, urbVar.c, Path.Direction.CW);
            path3 = urbVar.b;
            canvas2.drawPath(path3, urbVar.d);
            path4 = urbVar.b;
            canvas2.drawPath(path4, urbVar.e);
        } else {
            float f3 = urbVar.h;
            float f4 = urbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, urbVar.d);
            float f5 = urbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, urbVar.e);
        }
        super.onDraw(canvas2);
    }
}
