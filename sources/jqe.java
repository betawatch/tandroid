// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jqe extends FrameLayout {
    public final mqe a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public jqe(mqe mqeVar, View view, boolean z) {
        super(mqeVar.getContext());
        this.d = false;
        this.e = true;
        this.a = mqeVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        }
        addView(view, g2i.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        mqe mqeVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = pm.M(10.0f);
            float[] fArr = mqeVar.c;
            float f = mqeVar.h;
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
            path = mqeVar.b;
            path.rewind();
            RectF rectF = pm.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += mqeVar.f;
            }
            path2 = mqeVar.b;
            path2.addRoundRect(rectF, mqeVar.c, Path.Direction.CW);
            path3 = mqeVar.b;
            canvas2.drawPath(path3, mqeVar.e);
        } else {
            float f5 = mqeVar.h;
            float f6 = mqeVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, mqeVar.e);
        }
        super.onDraw(canvas2);
    }
}
