// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cp3 extends View implements c6c {
    public final fo0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final pi3 f;

    public cp3(Context context) {
        super(context);
        this.a = new fo0(380L, this, i83.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new pi3((Object) this, (byte) 12);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm.g3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        cm.Y1(f, rectF, rectF2, rectF3);
        float X1 = cm.X1(f, cm.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, X1, X1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(cm.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - cm.M(15.0f), cm.M(30.0f) + cm.M(12.0f), cm.M(30.0f) + r6);
    }

    @Override // c6c
    public final void updateColors() {
        this.b.setColor(j6c.v0(null, j6c.Ql, false));
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
