// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k2c extends TextView {
    public static final /* synthetic */ int d = 0;
    public final l2c a;
    public boolean b;
    public boolean c;

    public k2c(l2c l2cVar, String str) {
        super(l2cVar.getContext());
        this.a = l2cVar;
        z6c z6cVar = l2cVar.a;
        setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        f8c.X(this, d7c.A6, z6cVar);
        setTypeface(cn.o());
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
        l2c l2cVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = cn.M(10.0f);
            float[] fArr = l2cVar.c;
            float f = l2cVar.h;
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
            path = l2cVar.b;
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = l2cVar.b;
            path2.addRoundRect(rectF, l2cVar.c, Path.Direction.CW);
            path3 = l2cVar.b;
            canvas2.drawPath(path3, l2cVar.d);
            path4 = l2cVar.b;
            canvas2.drawPath(path4, l2cVar.e);
        } else {
            float f3 = l2cVar.h;
            float f4 = l2cVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, l2cVar.d);
            float f5 = l2cVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, l2cVar.e);
        }
        super.onDraw(canvas2);
    }
}
