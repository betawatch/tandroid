// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pm3 extends View implements zxb {
    public final on0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final xf3 f;

    public pm3(Context context) {
        super(context);
        this.a = new on0(380L, this, f73.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new xf3(this, (byte) 11);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.g3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        bm.Y1(f, rectF, rectF2, rectF3);
        float X1 = bm.X1(f, bm.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, X1, X1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(bm.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - bm.M(15.0f), bm.M(30.0f) + bm.M(12.0f), bm.M(30.0f) + r6);
    }

    @Override // zxb
    public final void updateColors() {
        this.b.setColor(gyb.v0(null, gyb.Ql, false));
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
