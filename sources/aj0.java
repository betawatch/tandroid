// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            paint.setColor(jwb.x0(null, i < this.e ? jwb.m5 : jwb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, am.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(gp9.y(16.0f, b - 1, am.M(32.0f) * b), am.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = am.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < am.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                zi0 zi0Var = this.f;
                if (zi0Var != null) {
                    View view = ((nn0) zi0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(jh6.M0(i < 4 ? 2131747912 : 2131745290, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += am.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(zi0 zi0Var) {
        this.f = zi0Var;
    }
}
