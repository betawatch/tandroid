// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sl3 extends View implements otb {
    public final cn0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final bf3 f;

    public sl3(Context context) {
        super(context);
        this.a = new cn0(380L, this, j63.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new bf3(this, (byte) 11);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ol.e3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        ol.W1(f, rectF, rectF2, rectF3);
        float V1 = ol.V1(f, ol.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, V1, V1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(ol.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - ol.M(15.0f), ol.M(30.0f) + ol.M(12.0f), ol.M(30.0f) + r6);
    }

    @Override // otb
    public final void updateColors() {
        this.b.setColor(wtb.w0(null, wtb.Yl, false));
        invalidate();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
