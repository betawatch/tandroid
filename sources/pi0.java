// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pi0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public oi0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(wtb.w0(null, i < this.e ? wtb.m5 : wtb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, pl.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(ep9.x(16.0f, b - 1, pl.M(32.0f) * b), pl.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = pl.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < pl.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                oi0 oi0Var = this.f;
                if (oi0Var != null) {
                    View view = ((cn0) oi0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(qf6.M0(i < 4 ? 2131747968 : 2131745353, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += pl.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(oi0 oi0Var) {
        this.f = oi0Var;
    }
}
