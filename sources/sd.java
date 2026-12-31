// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sd extends Drawable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sd(int i, wue wueVar, Context context, boolean z) {
        this.a = (byte) 4;
        this.c = new ore(rf6.G(i, z ? "BoostLevelPlus" : "BoostLevel", new Object[0]), 12.0f, pm.o());
        Drawable e = c50.e(context, R.drawable.mini_switch_lock);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.d = new jq8(ave.uk, ave.vk, -1, -1, wueVar);
    }

    public final void a() {
        ((un) this.d).f(true, 0.0f);
        invalidateSelf();
    }

    public final void d(int i) {
        Rect rect = (Rect) this.c;
        if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == i) {
            return;
        }
        rect.set(0, 0, 0, i);
        onBoundsChange(getBounds());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                Drawable drawable = (Drawable) obj2;
                drawable.setBounds(getBounds());
                drawable.draw(canvas);
                float f = ((un) obj3).f(false, 1.0f);
                float width = (r0.width() * 0.352f) + r0.left;
                float height = (r0.height() * 0.248f) + r0.top;
                float width2 = r0.width() * 0.105f * ((float) (1.0d - Math.sin(pm.s(f, 0.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                float width3 = (r0.width() * 0.215f) + r0.left;
                float height2 = (r0.height() * 0.43f) + r0.top;
                float width4 = r0.width() * 0.09f * ((float) (1.0d - Math.sin(pm.s(f, 1.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
                drawable2.draw(canvas);
                drawable2.setBounds((int) (width3 - width4), (int) (height2 - width4), (int) (width3 + width4), (int) (height2 + width4));
                drawable2.draw(canvas);
                break;
            case 1:
                Paint paint = (Paint) obj2;
                Rect rect = (Rect) obj3;
                if (!rect.isEmpty() && paint.getAlpha() != 0 && !pm.n0) {
                    canvas.drawRect(rect, paint);
                    break;
                }
                break;
            case 2:
                Paint paint2 = (Paint) obj3;
                hc2 hc2Var = (hc2) obj2;
                int s = ave.s(ave.u0(ave.la, hc2Var.Dc), ave.q1(0.5f, ave.u0(ave.s6, hc2Var.Dc)));
                int[] iArr = (int[]) obj;
                if (s != iArr[0]) {
                    int alpha = paint2.getAlpha();
                    iArr[0] = s;
                    paint2.setColor(s);
                    paint2.setAlpha(alpha);
                }
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint2);
                break;
            case 3:
                Rect rect2 = (Rect) obj;
                s sVar = (s) obj3;
                Paint paint3 = sVar.N2;
                vm4 vm4Var = sVar.N;
                if (sVar.D2 > 0.001f) {
                    paint3.setColor(-419441142);
                    wue wueVar = sVar.h;
                    paint3.setAlpha((int) ((1.0f - ((wueVar == null || !wueVar.a()) ? sVar.P2.getAlpha() : 0.0f)) * sVar.D2 * 230.0f));
                    canvas.drawCircle(vm4Var.getWidth() / 2.0f, vm4Var.getHeight() / 2.0f, pm.O(0.5f) + ((Math.min(vm4Var.getWidth(), vm4Var.getHeight()) / 2.0f) - pm.O(3.0f)), paint3);
                    Drawable drawable3 = vm4Var.getDrawable();
                    if (drawable3 != null) {
                        int intrinsicWidth = drawable3.getIntrinsicWidth();
                        int intrinsicHeight = drawable3.getIntrinsicHeight();
                        rect2.set(drawable3.getBounds());
                        drawable3.setBounds((vm4Var.getWidth() - intrinsicWidth) / 2, (vm4Var.getHeight() - intrinsicHeight) / 2, (vm4Var.getWidth() + intrinsicWidth) / 2, (vm4Var.getHeight() + intrinsicHeight) / 2);
                        drawable3.setColorFilter((PorterDuffColorFilter) obj2);
                        drawable3.setAlpha((int) (sVar.D2 * 255.0f));
                        drawable3.draw(canvas);
                        drawable3.setAlpha(ws7.d4);
                        drawable3.setColorFilter(vm4Var.getColorFilter());
                        drawable3.setBounds(rect2);
                        break;
                    }
                }
                break;
            default:
                int i = getBounds().left;
                int centerY = getBounds().centerY();
                RectF rectF = pm.P;
                float f2 = centerY;
                rectF.set(i, f2 - (pm.M(18.33f) / 2.0f), getIntrinsicWidth() + i, (pm.M(18.33f) / 2.0f) + f2);
                jq8 jq8Var = (jq8) obj3;
                jq8Var.e(rectF);
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), jq8Var.f);
                Drawable drawable4 = (Drawable) obj2;
                drawable4.setBounds(pm.M(3.33f) + i, (int) (f2 - ((drawable4.getIntrinsicHeight() * 0.875f) / 2.0f)), (int) ((drawable4.getIntrinsicWidth() * 0.875f) + pm.M(3.33f) + i), (int) zo6.e(drawable4.getIntrinsicHeight(), 0.875f, 2.0f, f2));
                drawable4.draw(canvas);
                ((ore) obj).c(pm.M(3.66f) + i + (drawable4.getIntrinsicWidth() * 0.875f), f2, 1.0f, -1, canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.a) {
            case 1:
                return ((Paint) this.b).getAlpha();
            default:
                return super.getAlpha();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return ((Drawable) this.b).getIntrinsicHeight();
            case 4:
                return pm.M(18.33f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return ((Drawable) this.b).getIntrinsicWidth();
            case 4:
                return (int) (((ore) this.c).j() + (((Drawable) this.b).getIntrinsicWidth() * 0.875f) + pm.M(9.66f));
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 2:
            default:
                return -2;
            case 1:
                return 0;
            case 3:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 1:
                super.onBoundsChange(rect);
                Rect rect2 = (Rect) this.d;
                rect2.set(rect);
                int i = rect2.left;
                Rect rect3 = (Rect) this.c;
                rect2.left = Math.max(0, rect3.left) + i;
                rect2.top = Math.max(0, rect3.top) + rect2.top;
                rect2.right -= Math.max(0, rect3.right);
                rect2.bottom -= Math.max(0, rect3.bottom);
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Drawable) obj).setAlpha(i);
                ((Drawable) obj2).setAlpha(i);
                break;
            case 1:
                ((Paint) obj).setAlpha(i);
                invalidateSelf();
                break;
            case 2:
                ((Paint) this.d).setAlpha(ave.q1(i / 255.0f, ((int[]) obj2)[0]));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((Drawable) obj).setColorFilter(colorFilter);
                ((Drawable) this.c).setColorFilter(colorFilter);
                break;
            case 1:
                ((Paint) obj).setColorFilter(colorFilter);
                break;
            case 2:
                ((Paint) this.d).setColorFilter(colorFilter);
                break;
        }
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void e(ColorFilter colorFilter) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    public sd() {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Rect();
        this.d = new Rect();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(-16777216);
    }

    public sd(hc2 hc2Var, int[] iArr, Paint paint) {
        this.a = (byte) 2;
        this.b = hc2Var;
        this.c = iArr;
        this.d = paint;
    }

    public sd(Context context) {
        this.a = (byte) 0;
        this.d = new un(new rd(this, (byte) 0), 1200L, t43.h, 0);
        this.b = c50.e(context, R.drawable.input_ai);
        this.c = c50.e(context, R.drawable.input_ai_star);
    }

    public sd(s sVar) {
        this.a = (byte) 3;
        this.d = sVar;
        this.b = new PorterDuffColorFilter(-14013910, PorterDuff.Mode.SRC_IN);
        this.c = new Rect();
    }
}
