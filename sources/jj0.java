// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public ij0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(eve.v0(null, i < this.e ? eve.g5 : eve.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, pm.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(s98.w(16.0f, b - 1, pm.M(32.0f) * b), pm.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = pm.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < pm.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                ij0 ij0Var = this.f;
                if (ij0Var != null) {
                    View view = ((vn0) ij0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(md6.M0(i < 4 ? 2131747786 : 2131745163, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += pm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(ij0 ij0Var) {
        this.f = ij0Var;
    }
}
