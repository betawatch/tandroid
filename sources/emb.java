// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class emb extends FrameLayout {
    public final hmb a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public emb(hmb hmbVar, View view, boolean z) {
        super(hmbVar.getContext());
        this.d = false;
        this.e = true;
        this.a = hmbVar;
        setWillNotDraw(false);
        if (!z) {
            setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        }
        addView(view, dve.c(-1.0f, -1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        boolean z = this.b;
        hmb hmbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float L = hm.L(10.0f);
            float[] fArr = hmbVar.c;
            float f = hmbVar.h;
            boolean z2 = this.b;
            float f2 = (z2 && this.d) ? L : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            float f3 = (z2 && this.e) ? L : 0.0f;
            fArr[3] = f3;
            fArr[2] = f3;
            boolean z3 = this.c;
            float f4 = (z3 && this.e) ? L : 0.0f;
            fArr[5] = f4;
            fArr[4] = f4;
            if (!z3 || !this.d) {
                L = 0.0f;
            }
            fArr[7] = L;
            fArr[6] = L;
            path = hmbVar.b;
            path.rewind();
            RectF rectF = hm.P;
            rectF.set(f, f, getWidth() - f, ((this.c ? -1.0f : 1.0f) * f) + getHeight());
            if (!this.e) {
                rectF.right += hmbVar.f;
            }
            path2 = hmbVar.b;
            path2.addRoundRect(rectF, hmbVar.c, Path.Direction.CW);
            path3 = hmbVar.b;
            canvas2.drawPath(path3, hmbVar.e);
        } else {
            float f5 = hmbVar.h;
            float f6 = hmbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f5, f5, getWidth() - f6, getHeight() + f6, hmbVar.e);
        }
        super.onDraw(canvas2);
    }
}
