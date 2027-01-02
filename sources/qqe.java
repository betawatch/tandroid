// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qqe extends TextView {
    public static final /* synthetic */ int d = 0;
    public final rqe a;
    public boolean b;
    public boolean c;

    public qqe(rqe rqeVar, String str) {
        super(rqeVar.getContext());
        this.a = rqeVar;
        ave aveVar = rqeVar.a;
        setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        fwe.X(this, eve.A6, aveVar);
        setTypeface(pm.o());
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
        rqe rqeVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = pm.M(10.0f);
            float[] fArr = rqeVar.c;
            float f = rqeVar.h;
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
            path = rqeVar.b;
            path.rewind();
            RectF rectF = pm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = rqeVar.b;
            path2.addRoundRect(rectF, rqeVar.c, Path.Direction.CW);
            path3 = rqeVar.b;
            canvas2.drawPath(path3, rqeVar.d);
            path4 = rqeVar.b;
            canvas2.drawPath(path4, rqeVar.e);
        } else {
            float f3 = rqeVar.h;
            float f4 = rqeVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, rqeVar.d);
            float f5 = rqeVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, rqeVar.e);
        }
        super.onDraw(canvas2);
    }
}
