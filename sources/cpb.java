// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cpb extends FrameLayout {
    public final epb a;
    public boolean b;
    public boolean c;
    public boolean d;

    public cpb(epb epbVar, View view, boolean z) {
        super(epbVar.getContext());
        this.a = epbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        }
        addView(view, tye.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.c;
        epb epbVar = this.a;
        if (z || this.d) {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = epbVar.c;
            float f = epbVar.h;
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
            path = epbVar.b;
            path.rewind();
            RectF rectF = ol.P;
            rectF.set(f, f, getWidth() - f, ((this.d ? -1.0f : 1.0f) * f) + getHeight());
            path2 = epbVar.b;
            path2.addRoundRect(rectF, epbVar.c, Path.Direction.CW);
            if (this.b) {
                path4 = epbVar.b;
                canvas2.drawPath(path4, epbVar.d);
            }
            path3 = epbVar.b;
            canvas2.drawPath(path3, epbVar.e);
        } else {
            if (this.b) {
                float f5 = epbVar.h;
                float f6 = epbVar.h;
                canvas2 = canvas;
                canvas2.drawRect(f5, f5, getWidth() + f6, getHeight() + f6, epbVar.d);
            } else {
                canvas2 = canvas;
            }
            float f7 = epbVar.h;
            float f8 = epbVar.h;
            canvas2.drawRect(f7, f7, getWidth() - f8, getHeight() + f8, epbVar.e);
        }
        super.onDraw(canvas2);
    }

    public void setFilled(boolean z) {
        this.b = z;
    }
}
