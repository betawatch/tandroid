// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ui0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public ti0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(svb.x0(null, i < this.e ? svb.m5 : svb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, ul.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(to9.y(16.0f, b - 1, ul.M(32.0f) * b), ul.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = ul.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < ul.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                ti0 ti0Var = this.f;
                if (ti0Var != null) {
                    View view = ((hn0) ti0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(fg6.M0(i < 4 ? 2131747929 : 2131745313, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += ul.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(ti0 ti0Var) {
        this.f = ti0Var;
    }
}
