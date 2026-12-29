// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ty2 extends View implements rle {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    public int d;
    public long e;
    public int f;
    public int h;
    public int n;
    public int r;

    public ty2(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new RectF();
        this.d = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(nm.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeWidth(nm.M(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        if (i == 0) {
            this.f = yle.v7;
            this.h = yle.w7;
        } else if (i == 1) {
            this.f = yle.x7;
            this.h = yle.y7;
        } else if (i == 2) {
            this.f = yle.z7;
            this.h = yle.A7;
        } else if (i == 3) {
            this.f = yle.B7;
            this.h = yle.C7;
        }
        updateColors();
    }

    public final void a(int i, int i2) {
        this.f = -1;
        this.h = -1;
        this.n = i;
        this.r = i2;
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = System.currentTimeMillis();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getVisibility() != 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.e;
        this.e = currentTimeMillis;
        this.d = (int) (((j * 360) / 1000.0f) + this.d);
        int measuredWidth = (getMeasuredWidth() / 2) - nm.M(9.0f);
        int measuredHeight = (getMeasuredHeight() / 2) - nm.M(9.0f);
        float f = measuredWidth;
        float f2 = measuredHeight;
        float M = nm.M(18.0f) + measuredWidth;
        float M2 = nm.M(18.0f) + measuredHeight;
        RectF rectF = this.c;
        rectF.set(f, f2, M, M2);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, nm.M(9.0f), this.a);
        canvas.drawArc(rectF, this.d - 90, 90.0f, false, this.b);
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.e = System.currentTimeMillis();
        invalidate();
    }

    @Override // rle
    public final void updateColors() {
        int i = this.f;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor(yle.v0(null, i, false));
        } else {
            paint.setColor(this.n);
        }
        int i2 = this.h;
        Paint paint2 = this.b;
        if (i2 >= 0) {
            paint2.setColor(yle.v0(null, i2, false));
        } else {
            paint2.setColor(this.r);
        }
        invalidate();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
