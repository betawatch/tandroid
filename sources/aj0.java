// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public zi0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(eyb.v0(null, i < this.e ? eyb.g5 : eyb.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, bm.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(qs9.x(16.0f, b - 1, bm.M(32.0f) * b), bm.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = bm.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < bm.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                zi0 zi0Var = this.f;
                if (zi0Var != null) {
                    View view = ((nn0) zi0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(ii6.M0(i < 4 ? 2131747896 : 2131745274, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += bm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(zi0 zi0Var) {
        this.f = zi0Var;
    }
}
