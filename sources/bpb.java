// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bpb extends FrameLayout {
    public final epb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public bpb(epb epbVar, View view, boolean z) {
        super(epbVar.getContext());
        this.d = false;
        this.e = true;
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
        boolean z = this.b;
        epb epbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = ol.M(10.0f);
            float[] fArr = epbVar.c;
            float f = epbVar.h;
            boolean z2 = this.b;
            float f2 = (z2 && this.d) ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = (z2 && this.e) ? M : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.c;
            float f4 = (z3 && this.e) ? M : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3 || !this.d) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = epbVar.b;
            path.rewind();
            RectF rectF = ol.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += epbVar.f;
            }
            path2 = epbVar.b;
            path2.addRoundRect(rectF, epbVar.c, Path.Direction.CW);
            path3 = epbVar.b;
            canvas2.drawPath(path3, epbVar.e);
        } else {
            float f5 = epbVar.h;
            float f6 = epbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, epbVar.e);
        }
        super.onDraw(canvas2);
    }
}
