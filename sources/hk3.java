// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hk3 extends View implements qrb {
    public final fm0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final lh3 f;

    public hk3(Context context) {
        super(context);
        this.a = new fm0(380L, this, v43.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new lh3(this, (byte) 9);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hl.e3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        hl.W1(f, rectF, rectF2, rectF3);
        float V1 = hl.V1(f, hl.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, V1, V1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(hl.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - hl.M(15.0f), hl.M(30.0f) + hl.M(12.0f), hl.M(30.0f) + r6);
    }

    @Override // qrb
    public final void updateColors() {
        this.b.setColor(xrb.w0(null, xrb.Yl, false));
        invalidate();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
