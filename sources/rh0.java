// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rh0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public qh0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(pqb.w0(null, i < this.e ? pqb.m5 : pqb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, gl.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(ck9.y(16.0f, b - 1, gl.M(32.0f) * b), gl.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = gl.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < gl.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                qh0 qh0Var = this.f;
                if (qh0Var != null) {
                    View view = ((em0) qh0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(sc6.M0(i < 4 ? 2131747973 : 2131745360, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += gl.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(qh0 qh0Var) {
        this.f = qh0Var;
    }
}
