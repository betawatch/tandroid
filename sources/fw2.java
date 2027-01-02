// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fw2 extends View implements xue {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    public int d;
    public long e;
    public int f;
    public int h;
    public int n;
    public int r;

    public fw2(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new RectF();
        this.d = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeWidth(pm.M(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        if (i == 0) {
            this.f = eve.v7;
            this.h = eve.w7;
        } else if (i == 1) {
            this.f = eve.x7;
            this.h = eve.y7;
        } else if (i == 2) {
            this.f = eve.z7;
            this.h = eve.A7;
        } else if (i == 3) {
            this.f = eve.B7;
            this.h = eve.C7;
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
        int measuredWidth = (getMeasuredWidth() / 2) - pm.M(9.0f);
        int measuredHeight = (getMeasuredHeight() / 2) - pm.M(9.0f);
        float f = measuredWidth;
        float f2 = measuredHeight;
        float M = pm.M(18.0f) + measuredWidth;
        float M2 = pm.M(18.0f) + measuredHeight;
        RectF rectF = this.c;
        rectF.set(f, f2, M, M2);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, pm.M(9.0f), this.a);
        canvas.drawArc(rectF, this.d - 90, 90.0f, false, this.b);
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.e = System.currentTimeMillis();
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        int i = this.f;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor(eve.v0(null, i, false));
        } else {
            paint.setColor(this.n);
        }
        int i2 = this.h;
        Paint paint2 = this.b;
        if (i2 >= 0) {
            paint2.setColor(eve.v0(null, i2, false));
        } else {
            paint2.setColor(this.r);
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
