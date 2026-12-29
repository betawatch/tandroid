// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public pj0 f;

    public int getRating() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.c;
        int i = 0;
        while (i < this.d) {
            paint.setColor(yle.v0(null, i < this.e ? yle.g5 : yle.n5, false));
            canvas.drawBitmap(i < this.e ? this.a : this.b, nm.M(48.0f) * i, 0.0f, paint);
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(y69.x(16.0f, b - 1, nm.M(32.0f) * b), nm.M(32.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float M = nm.M(-8.0f);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (motionEvent.getX() > M && motionEvent.getX() < nm.M(48.0f) + M && this.e != (i = i2 + 1)) {
                this.e = i;
                pj0 pj0Var = this.f;
                if (pj0Var != null) {
                    View view = ((eo0) pj0Var).a;
                    view.setEnabled(i > 0);
                    ((TextView) view).setText(fj6.M0(i < 4 ? 2131747786 : 2131745163, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += nm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(pj0 pj0Var) {
        this.f = pj0Var;
    }
}
