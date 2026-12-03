// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ii8 extends View {
    public final Paint a;
    public final TextPaint b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final String h;
    public final String n;
    public int r;
    public final /* synthetic */ PhotoViewer s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setColor(-3289651);
        this.h = of6.M0(2131754732, "AccDescrVideoCompressLow");
        this.n = of6.M0(2131754733, "AccDescrVideoCompressHigh");
        setImportantForAccessibility(1);
        setFocusable(true);
        setAccessibilityDelegate(new jc6(this, (byte) 1));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s.f8 != 1) {
            this.f = (((getMeasuredWidth() - (this.c * this.s.f8)) - (((this.s.f8 << 1) - 2) * this.d)) - (this.e << 1)) / (this.s.f8 - 1);
        } else {
            this.f = ((getMeasuredWidth() - (this.c * this.s.f8)) - (this.d << 1)) - (this.e << 1);
        }
        int M = ol.M(6.0f) + (getMeasuredHeight() / 2);
        int i = 0;
        while (i < this.s.f8) {
            int i2 = this.e;
            int i3 = this.f + (this.d << 1);
            int i4 = this.c;
            int i5 = (i4 / 2) + ((i3 + i4) * i) + i2;
            int i6 = this.s.e8;
            Paint paint = this.a;
            if (i <= i6) {
                paint.setColor(-11292945);
            } else {
                paint.setColor(1728053247);
            }
            canvas.drawCircle(i5, M, i == this.s.e8 ? ol.M(6.0f) : this.c / 2, this.a);
            if (i != 0) {
                canvas.drawRect((i == this.s.e8 + 1 ? ol.O(2.0f) : 0.0f) + (((i5 - (this.c / 2)) - this.d) - this.f), M - ol.M(1.0f), (r4 + this.f) - (i == this.s.e8 ? ol.O(2.0f) : 0.0f), ol.M(2.0f) + M, this.a);
            }
            i++;
        }
        canvas.drawText(this.h, this.e, M - ol.M(16.0f), this.b);
        canvas.drawText(this.n, (getMeasuredWidth() - this.e) - this.b.measureText(this.n), M - ol.M(16.0f), this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = ol.M(8.0f);
        this.d = ol.M(2.0f);
        this.e = ol.M(18.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (motionEvent.getAction() == 0) {
            this.r = this.s.e8;
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        int i = 0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            while (true) {
                if (i >= this.s.f8) {
                    break;
                }
                int i2 = this.e;
                int i3 = this.f;
                int i4 = this.d;
                int i5 = this.c;
                int i6 = (((i4 << 1) + i3 + i5) * i) + i2;
                int i7 = i5 / 2;
                int i8 = i6 + i7;
                int i9 = (i3 / 2) + i7 + i4;
                if (x <= i8 - i9 || x >= i8 + i9) {
                    i++;
                } else if (this.s.e8 != i) {
                    this.s.e8 = i;
                    this.s.O();
                    invalidate();
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.s.e8 != this.r) {
                this.s.x1(1);
            }
            this.s.K6 = false;
            return true;
        }
        return true;
    }
}
