// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public lj0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(j6c.v0(null, i < this.e ? j6c.g5 : j6c.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, cm.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(le9.y(16.0f, b - 1, cm.M(32.0f) * b), cm.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = cm.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < cm.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                lj0 lj0Var = this.f;
                if (lj0Var != null) {
                    View view = ((eo0) lj0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(on6.M0(i < 4 ? 2131747860 : 2131745238, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += cm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(lj0 lj0Var) {
        this.f = lj0Var;
    }
}
