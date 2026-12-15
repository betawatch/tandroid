// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class btb extends TextView {
    public final ctb a;
    public boolean b;
    public boolean c;

    public btb(ctb ctbVar, String str) {
        super(ctbVar.getContext());
        this.a = ctbVar;
        rxb rxbVar = ctbVar.a;
        setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        xyb.X(this, vxb.A6, rxbVar);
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
        ctb ctbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = bm.M(10.0f);
            float[] fArr = ctbVar.c;
            float f = ctbVar.h;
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
            path = ctbVar.b;
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = ctbVar.b;
            path2.addRoundRect(rectF, ctbVar.c, Path.Direction.CW);
            path3 = ctbVar.b;
            canvas2.drawPath(path3, ctbVar.d);
            path4 = ctbVar.b;
            canvas2.drawPath(path4, ctbVar.e);
        } else {
            float f3 = ctbVar.h;
            float f4 = ctbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, ctbVar.d);
            float f5 = ctbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, ctbVar.e);
        }
        super.onDraw(canvas2);
    }
}
