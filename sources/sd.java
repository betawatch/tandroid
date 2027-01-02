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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sd extends Drawable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;
    public final Object d;

    public sd(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.c = new Paint();
                this.d = new int[]{-1, -2758925, -13805707, -13657655};
                break;
            default:
                Paint paint = new Paint(1);
                this.b = paint;
                this.c = new Rect();
                this.d = new Rect();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                paint.setColor(-16777216);
                break;
        }
    }

    public final void a() {
        ((un) this.d).f(true, 0.0f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Rect bounds = getBounds();
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(bounds);
                drawable.draw(canvas2);
                float f = ((un) obj2).f(false, 1.0f);
                float width = (bounds.width() * 0.352f) + bounds.left;
                float height = (bounds.height() * 0.248f) + bounds.top;
                float width2 = bounds.width() * 0.105f * ((float) (1.0d - Math.sin(pm.s(f, 0.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                float width3 = (bounds.width() * 0.215f) + bounds.left;
                float height2 = (bounds.height() * 0.43f) + bounds.top;
                float width4 = bounds.width() * 0.09f * ((float) (1.0d - Math.sin(pm.s(f, 1.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
                drawable2.draw(canvas2);
                drawable2.setBounds((int) (width3 - width4), (int) (height2 - width4), (int) (width3 + width4), (int) (height2 + width4));
                drawable2.draw(canvas2);
                break;
            case 1:
                Paint paint = (Paint) this.b;
                Rect rect = (Rect) obj2;
                if (!rect.isEmpty() && paint.getAlpha() != 0 && !pm.n0) {
                    canvas2.drawRect(rect, paint);
                    break;
                }
                break;
            case 2:
                Paint paint2 = (Paint) obj2;
                nb2 nb2Var = (nb2) this.b;
                int s = eve.s(eve.u0(eve.la, nb2Var.Dc), eve.q1(0.5f, eve.u0(eve.s6, nb2Var.Dc)));
                int[] iArr = (int[]) obj;
                if (s != iArr[0]) {
                    int alpha = paint2.getAlpha();
                    iArr[0] = s;
                    paint2.setColor(s);
                    paint2.setAlpha(alpha);
                }
                canvas2.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint2);
                break;
            case 3:
                int[] iArr2 = (int[]) obj2;
                Paint paint3 = (Paint) obj;
                byte[] bArr = (byte[]) this.b;
                if (bArr != null) {
                    if (bArr.length == 16) {
                        float floor = (float) Math.floor(Math.min(getBounds().width(), getBounds().height()) / 8.0f);
                        float f2 = 8.0f * floor;
                        float C = sr2.C(getBounds().width(), f2, 2.0f, 0.0f);
                        float C2 = sr2.C(getBounds().height(), f2, 2.0f, 0.0f);
                        int i = 0;
                        int i2 = 0;
                        while (i2 < 8) {
                            int i3 = 0;
                            while (i3 < 8) {
                                int i4 = i + 2;
                                paint3.setColor(iArr2[Math.abs((((byte[]) this.b)[i / 8] >> (i % 8)) & 3) % 4]);
                                float f3 = (i3 * floor) + C;
                                float f4 = i2 * floor;
                                canvas2.drawRect(f3, f4 + C2, f3 + floor, f4 + floor + C2, paint3);
                                i3++;
                                canvas2 = canvas;
                                i = i4;
                            }
                            i2++;
                            canvas2 = canvas;
                        }
                        break;
                    } else {
                        float floor2 = (float) Math.floor(Math.min(getBounds().width(), getBounds().height()) / 12.0f);
                        float f5 = 12.0f * floor2;
                        float C3 = sr2.C(getBounds().width(), f5, 2.0f, 0.0f);
                        float C4 = sr2.C(getBounds().height(), f5, 2.0f, 0.0f);
                        int i5 = 0;
                        int i6 = 0;
                        while (i6 < 12) {
                            int i7 = i5;
                            for (int i8 = 0; i8 < 12; i8++) {
                                paint3.setColor(iArr2[Math.abs((((byte[]) this.b)[i7 / 8] >> (i7 % 8)) & 3) % 4]);
                                float f6 = (i8 * floor2) + C3;
                                float f7 = i6 * floor2;
                                canvas.drawRect(f6, f7 + C4, f6 + floor2, f7 + floor2 + C4, paint3);
                                i7 += 2;
                            }
                            i6++;
                            i5 = i7;
                        }
                        break;
                    }
                }
                break;
            case 4:
                Rect rect2 = (Rect) obj;
                s sVar = (s) obj2;
                Paint paint4 = sVar.N2;
                bl4 bl4Var = sVar.N;
                if (sVar.D2 > 0.001f) {
                    paint4.setColor(-419441142);
                    ave aveVar = sVar.h;
                    paint4.setAlpha((int) ((1.0f - ((aveVar == null || !aveVar.a()) ? sVar.P2.getAlpha() : 0.0f)) * sVar.D2 * 230.0f));
                    canvas2.drawCircle(bl4Var.getWidth() / 2.0f, bl4Var.getHeight() / 2.0f, pm.O(0.5f) + ((Math.min(bl4Var.getWidth(), bl4Var.getHeight()) / 2.0f) - pm.O(3.0f)), paint4);
                    Drawable drawable3 = bl4Var.getDrawable();
                    if (drawable3 != null) {
                        int intrinsicWidth = drawable3.getIntrinsicWidth();
                        int intrinsicHeight = drawable3.getIntrinsicHeight();
                        rect2.set(drawable3.getBounds());
                        drawable3.setBounds((bl4Var.getWidth() - intrinsicWidth) / 2, (bl4Var.getHeight() - intrinsicHeight) / 2, (bl4Var.getWidth() + intrinsicWidth) / 2, (bl4Var.getHeight() + intrinsicHeight) / 2);
                        drawable3.setColorFilter((PorterDuffColorFilter) this.b);
                        drawable3.setAlpha((int) (sVar.D2 * 255.0f));
                        drawable3.draw(canvas2);
                        drawable3.setAlpha(jq7.d4);
                        drawable3.setColorFilter(bl4Var.getColorFilter());
                        drawable3.setBounds(rect2);
                        break;
                    }
                }
                break;
            default:
                int i9 = getBounds().left;
                int centerY = getBounds().centerY();
                RectF rectF = pm.P;
                float f8 = centerY;
                rectF.set(i9, f8 - (pm.M(18.33f) / 2.0f), getIntrinsicWidth() + i9, (pm.M(18.33f) / 2.0f) + f8);
                jn8 jn8Var = (jn8) obj2;
                jn8Var.e(rectF);
                canvas2.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), jn8Var.f);
                Drawable drawable4 = (Drawable) this.b;
                drawable4.setBounds(pm.M(3.33f) + i9, (int) (f8 - ((drawable4.getIntrinsicHeight() * 0.875f) / 2.0f)), (int) ((drawable4.getIntrinsicWidth() * 0.875f) + pm.M(3.33f) + i9), (int) tm6.f(drawable4.getIntrinsicHeight(), 0.875f, 2.0f, f8));
                drawable4.draw(canvas2);
                ((tre) obj).c((drawable4.getIntrinsicWidth() * 0.875f) + pm.M(3.66f) + i9, f8, 1.0f, -1, canvas2);
                break;
        }
    }

    public final void e(int i) {
        Rect rect = (Rect) this.c;
        if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == i) {
            return;
        }
        rect.set(0, 0, 0, i);
        onBoundsChange(getBounds());
        invalidateSelf();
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
            case 3:
                return pm.M(32.0f);
            case 5:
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
            case 3:
                return pm.M(32.0f);
            case 5:
                return (int) (((tre) this.c).j() + (((Drawable) this.b).getIntrinsicWidth() * 0.875f) + pm.M(9.66f));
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
            case 3:
                return 0;
            case 4:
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
        Object obj = this.c;
        switch (b) {
            case 0:
                ((Drawable) this.b).setAlpha(i);
                ((Drawable) obj).setAlpha(i);
                break;
            case 1:
                ((Paint) this.b).setAlpha(i);
                invalidateSelf();
                break;
            case 2:
                ((Paint) this.d).setAlpha(eve.q1(i / 255.0f, ((int[]) obj)[0]));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((Drawable) this.b).setColorFilter(colorFilter);
                ((Drawable) this.c).setColorFilter(colorFilter);
                break;
            case 1:
                ((Paint) this.b).setColorFilter(colorFilter);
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

    private final void d(int i) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    public sd(Context context) {
        this.a = (byte) 0;
        this.d = new un(new rd(this, (byte) 0), 1200L, q33.h, 0);
        this.b = b50.e(context, R.drawable.input_ai);
        this.c = b50.e(context, R.drawable.input_ai_star);
    }

    public sd(nb2 nb2Var, int[] iArr, Paint paint) {
        this.a = (byte) 2;
        this.b = nb2Var;
        this.c = iArr;
        this.d = paint;
    }

    public sd(int i, ave aveVar, Context context, boolean z) {
        this.a = (byte) 5;
        this.c = new tre(md6.G(i, z ? "BoostLevelPlus" : "BoostLevel", new Object[0]), 12.0f, pm.o());
        Drawable e = b50.e(context, R.drawable.mini_switch_lock);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.d = new jn8(eve.uk, eve.vk, -1, -1, aveVar);
    }

    public sd(s sVar) {
        this.a = (byte) 4;
        this.d = sVar;
        this.b = new PorterDuffColorFilter(-14013910, PorterDuff.Mode.SRC_IN);
        this.c = new Rect();
    }
}
