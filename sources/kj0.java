// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public jj0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(ave.v0(null, i < this.e ? ave.g5 : ave.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, pm.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(dd8.x(16.0f, b - 1, pm.M(32.0f) * b), pm.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = pm.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < pm.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                jj0 jj0Var = this.f;
                if (jj0Var != null) {
                    View view = ((yn0) jj0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(rf6.M0(i < 4 ? 2131747786 : 2131745163, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += pm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(jj0 jj0Var) {
        this.f = jj0Var;
    }
}
