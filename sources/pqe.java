// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pqe extends FrameLayout {
    public final rqe a;
    public boolean b;
    public boolean c;
    public boolean d;

    public pqe(rqe rqeVar, View view, boolean z) {
        super(rqeVar.getContext());
        this.a = rqeVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        }
        addView(view, f2i.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        rqe rqeVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = pm.M(10.0f);
            float[] fArr = rqeVar.c;
            float f = rqeVar.h;
            boolean z2 = this.c;
            float f2 = z2 ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = z2 ? M : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.d;
            float f4 = z3 ? M : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = rqeVar.b;
            path.rewind();
            RectF rectF = pm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = rqeVar.b;
            path2.addRoundRect(rectF, rqeVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = rqeVar.b;
                canvas2.drawPath(path4, rqeVar.d);
            }
            path3 = rqeVar.b;
            canvas2.drawPath(path3, rqeVar.e);
        } else {
            if (this.b) {
                float f5 = rqeVar.h;
                float f6 = rqeVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, rqeVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = rqeVar.h;
            float f8 = rqeVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, rqeVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
