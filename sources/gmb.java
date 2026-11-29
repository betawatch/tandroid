// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gmb extends TextView {
    public final hmb a;
    public boolean b;
    public boolean c;

    public gmb(hmb hmbVar, String str) {
        super(hmbVar.getContext());
        this.a = hmbVar;
        wqb wqbVar = hmbVar.a;
        setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        asb.X(this, brb.G6, wqbVar);
        setTypeface(hm.o());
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
        hmb hmbVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float L = hm.L(10.0f);
            float[] fArr = hmbVar.c;
            float f = hmbVar.h;
            float f2 = this.b ? L : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                L = 0.0f;
            }
            fArr[7] = L;
            fArr[6] = L;
            path = hmbVar.b;
            path.rewind();
            RectF rectF = hm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = hmbVar.b;
            path2.addRoundRect(rectF, hmbVar.c, Path.Direction.CW);
            path3 = hmbVar.b;
            canvas2.drawPath(path3, hmbVar.d);
            path4 = hmbVar.b;
            canvas2.drawPath(path4, hmbVar.e);
        } else {
            float f3 = hmbVar.h;
            float f4 = hmbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, hmbVar.d);
            float f5 = hmbVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, hmbVar.e);
        }
        super.onDraw(canvas2);
    }
}
