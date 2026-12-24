// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hq3 extends View implements e8c {
    public final fp0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final kg3 f;

    public hq3(Context context) {
        super(context);
        this.a = new fp0(380L, this, m93.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new kg3(this, (byte) 14);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.h3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        cn.Z1(f, rectF, rectF2, rectF3);
        float Y1 = cn.Y1(f, cn.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, Y1, Y1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(cn.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - cn.M(15.0f), cn.M(30.0f) + cn.M(12.0f), cn.M(30.0f) + r6);
    }

    @Override // e8c
    public final void updateColors() {
        this.b.setColor(l8c.v0(null, l8c.Ql, false));
        invalidate();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
