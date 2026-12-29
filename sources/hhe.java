// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hhe extends FrameLayout {
    public final jhe a;
    public boolean b;
    public boolean c;
    public boolean d;

    public hhe(jhe jheVar, View view, boolean z) {
        super(jheVar.getContext());
        this.a = jheVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        }
        addView(view, euh.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        jhe jheVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = jheVar.c;
            float f = jheVar.h;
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
            path = jheVar.b;
            path.rewind();
            RectF rectF = nm.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = jheVar.b;
            path2.addRoundRect(rectF, jheVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = jheVar.b;
                canvas2.drawPath(path4, jheVar.d);
            }
            path3 = jheVar.b;
            canvas2.drawPath(path3, jheVar.e);
        } else {
            if (this.b) {
                float f5 = jheVar.h;
                float f6 = jheVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, jheVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = jheVar.h;
            float f8 = jheVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, jheVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
