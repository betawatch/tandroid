// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kaf extends Drawable {
    public int a = ws7.d4;
    public final /* synthetic */ Paint b;
    public final /* synthetic */ int c;
    public final /* synthetic */ maf d;

    public kaf(maf mafVar, Paint paint, int i) {
        this.d = mafVar;
        this.b = paint;
        this.c = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i = ave.A8;
        paf pafVar = this.d.r;
        String[] strArr = paf.d2;
        int q1 = ave.q1(this.a / 255.0f, ave.u0(i, pafVar.K0));
        Paint paint = this.b;
        paint.setColor(q1);
        Rect bounds = getBounds();
        int M = pm.M(8.0f);
        float f = bounds.left + M;
        float f2 = bounds.top + M;
        float f3 = bounds.right - M;
        float f4 = bounds.bottom - M;
        float f5 = this.c;
        canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
