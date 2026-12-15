// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hy0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final fsc f;
    public final int h;
    public int n;
    public int r;

    public hy0(Context context, fsc fscVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = fscVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        bm.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((vxb.v0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(vxb.A0().o() ? -11184811 : -4473925);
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
                rectF.set(bm.M(11.0f) * i2, 0.0f, bm.M(5.0f) + r5, bm.M(5.0f));
                canvas.drawRoundRect(rectF, bm.M(2.5f), bm.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(vxb.v0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = bm.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, bm.M(5.0f) + M, bm.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (bm.M(11.0f) * this.b) + bm.M(5.0f) + M, bm.M(5.0f));
        } else {
            rectF.set(a37.z(1.0f, this.b, bm.M(11.0f), M), 0.0f, bm.M(5.0f) + M, bm.M(5.0f));
        }
        canvas.drawRoundRect(rectF, bm.M(2.5f), bm.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
