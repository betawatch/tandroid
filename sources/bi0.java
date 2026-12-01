// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bi0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public ai0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(etb.w0(null, i < this.e ? etb.m5 : etb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, gl.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(nm9.y(16.0f, b - 1, gl.M(32.0f) * b), gl.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = gl.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < gl.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                ai0 ai0Var = this.f;
                if (ai0Var != null) {
                    View view = ((pm0) ai0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(ue6.M0(i < 4 ? 2131747971 : 2131745358, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += gl.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(ai0 ai0Var) {
        this.f = ai0Var;
    }
}
