// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oi0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public ni0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(wtb.w0(null, i < this.e ? wtb.m5 : wtb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, ol.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(cn9.y(16.0f, b - 1, ol.M(32.0f) * b), ol.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = ol.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < ol.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                ni0 ni0Var = this.f;
                if (ni0Var != null) {
                    View view = ((bn0) ni0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(of6.M0(i < 4 ? 2131747968 : 2131745355, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += ol.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(ni0 ni0Var) {
        this.f = ni0Var;
    }
}
