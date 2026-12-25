// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mk0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public lk0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(d7c.v0(null, i < this.e ? d7c.g5 : d7c.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, cn.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(hd9.x(16.0f, b - 1, cn.M(32.0f) * b), cn.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = cn.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < cn.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                lk0 lk0Var = this.f;
                if (lk0Var != null) {
                    View view = ((dp0) lk0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(uo6.M0(i < 4 ? 2131747819 : 2131745196, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += cn.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(lk0 lk0Var) {
        this.f = lk0Var;
    }
}
