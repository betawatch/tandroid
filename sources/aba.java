// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aba extends Drawable {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public aba(View view, View view2, xpa xpaVar, int i) {
        this.a = (byte) 1;
        this.d = view;
        this.e = view2;
        this.f = xpaVar;
        this.b = i;
        this.c = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ci6 ci6Var = (ci6) obj4;
                if (this.b > 0) {
                    RectF rectF = cm.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = ci6.w;
                    rectF.left = f - (cm.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj3;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(ci6Var, (Paint) obj2);
                    canvas.clipPath(ci6Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj4;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                xpa xpaVar = (xpa) obj;
                j6c.G1((View) obj3, (View) obj2, xpaVar);
                float f2 = this.b;
                canvas.drawRoundRect(rectF2, f2, f2, xpaVar.b(1.0f, 1));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b = i;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    public aba(ci6 ci6Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.c = ci6Var;
        this.d = iArr;
        this.e = paint;
        this.f = staticLayout;
        this.b = v18.d4;
    }

    private final void a(int i) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
