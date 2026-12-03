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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uz9 extends Drawable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Paint c;
    public final Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public uz9(View view, View view2, int i, Paint paint) {
        this.a = (byte) 1;
        this.e = view;
        this.f = view2;
        this.b = i;
        this.c = paint;
        this.d = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Paint paint = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                da6 da6Var = (da6) obj3;
                if (this.b > 0) {
                    RectF rectF = ol.P;
                    rectF.set(getBounds());
                    float f = rectF.left;
                    CornerPathEffect cornerPathEffect = da6.w;
                    rectF.left = f - (ol.M(5.0f) / 2.0f);
                    canvas.save();
                    canvas.saveLayerAlpha(rectF, this.b, 31);
                    int[] iArr = (int[]) obj2;
                    canvas.translate(iArr[0], iArr[1]);
                    canvas.drawPath(da6Var, paint);
                    canvas.clipPath(da6Var);
                    ((StaticLayout) obj).draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                Rect bounds = getBounds();
                RectF rectF2 = (RectF) obj3;
                rectF2.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                xtb.s((View) obj2, (View) obj, null);
                float f2 = this.b;
                if (paint == null) {
                    paint = xtb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF2, f2, f2, paint);
                if (xtb.b1()) {
                    canvas.drawRoundRect(rectF2, f2, f2, xtb.T0("paintChatActionBackgroundDarken"));
                    break;
                }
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

    public uz9(da6 da6Var, int[] iArr, Paint paint, StaticLayout staticLayout) {
        this.a = (byte) 0;
        this.d = da6Var;
        this.e = iArr;
        this.c = paint;
        this.f = staticLayout;
        this.b = es7.d4;
    }

    private final void a(int i) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
