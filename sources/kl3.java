// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kl3 extends View implements tue {
    public final zn0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final qb3 f;

    public kl3(Context context) {
        super(context);
        this.a = new zn0(380L, this, t43.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new qb3((Object) this, (byte) 15);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.i3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        pm.Z1(f, rectF, rectF2, rectF3);
        float Y1 = pm.Y1(f, pm.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, Y1, Y1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(pm.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - pm.M(15.0f), pm.M(30.0f) + pm.M(12.0f), pm.M(30.0f) + r6);
    }

    @Override // tue
    public final void updateColors() {
        this.b.setColor(ave.v0(null, ave.Ql, false));
        invalidate();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
