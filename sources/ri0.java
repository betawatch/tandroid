// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ri0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public qi0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(brb.w0(null, i < this.e ? brb.m5 : brb.t5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, hm.L(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(mk9.y(16.0f, b - 1, hm.L(32.0f) * b), hm.L(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float L = hm.L(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > L && motionEvent.getX() < hm.L(48.0f) + L && this.e != (i = i2 + 1)) {
                this.e = i;
                qi0 qi0Var = this.f;
                if (qi0Var != null) {
                    View view = ((en0) qi0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(nd6.M0(i < 4 ? 2131747949 : 2131745336, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            L += hm.L(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(qi0 qi0Var) {
        this.f = qi0Var;
    }
}
