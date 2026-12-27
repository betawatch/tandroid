// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jk0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public ik0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(ord.v0(null, i < this.e ? ord.g5 : ord.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, an.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(de9.x(16.0f, b - 1, an.M(32.0f) * b), an.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = an.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < an.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                ik0 ik0Var = this.f;
                if (ik0Var != null) {
                    View view = ((ap0) ik0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(qo6.M0(i < 4 ? 2131747819 : 2131745196, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += an.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(ik0 ik0Var) {
        this.f = ik0Var;
    }
}
