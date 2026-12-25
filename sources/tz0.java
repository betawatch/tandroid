// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tz0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final y3d f;
    public final int h;
    public int n;
    public int r;

    public tz0(Context context, y3d y3dVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = y3dVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        cn.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((d7c.v0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(d7c.B0().o() ? -11184811 : -4473925);
        }
        this.d = this.f.getCurrentItem();
        int i2 = 0;
        while (true) {
            int i3 = this.h;
            rectF = this.e;
            if (i2 >= i3) {
                break;
            }
            if (i2 != this.d) {
                rectF.set(cn.M(11.0f) * i2, 0.0f, cn.M(5.0f) + r5, cn.M(5.0f));
                canvas.drawRoundRect(rectF, cn.M(2.5f), cn.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(d7c.v0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = cn.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, cn.M(5.0f) + M, cn.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (cn.M(11.0f) * this.b) + cn.M(5.0f) + M, cn.M(5.0f));
        } else {
            rectF.set(hd9.d(1.0f, this.b, cn.M(11.0f), M), 0.0f, cn.M(5.0f) + M, cn.M(5.0f));
        }
        canvas.drawRoundRect(rectF, cn.M(2.5f), cn.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
