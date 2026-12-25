// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rs5 extends Drawable {
    public static Paint c;
    public final /* synthetic */ byte a;
    public Object b;

    public rs5(Context context) {
        this.a = (byte) 4;
        this.b = new Drawable[]{r4, context.getResources().getDrawable(R.drawable.verified_check).mutate()};
        Drawable e = y50.e(context, R.drawable.verified_area);
        e.setColorFilter(new PorterDuffColorFilter(-9063442, PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                canvas.save();
                ss5 ss5Var = (ss5) this.b;
                canvas.drawPath(ss5Var.I0, ss5Var.f0);
                canvas.restore();
                break;
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.b;
                if (actionBarContainer.h) {
                    Drawable drawable = actionBarContainer.f;
                    if (drawable != null) {
                        drawable.draw(canvas);
                        break;
                    }
                } else {
                    Drawable drawable2 = actionBarContainer.d;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.e;
                    if (drawable3 != null && actionBarContainer.n) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                canvas.translate(0.0f, cn.M(1.0f));
                rz0 rz0Var = (rz0) this.b;
                rz0Var.Q0.setBounds(getBounds());
                rz0Var.Q0.draw(canvas);
                canvas.restore();
                break;
            case 3:
                Rect bounds = getBounds();
                g65 g65Var = (g65) this.b;
                g65Var.t0.setBounds(bounds.left, bounds.top + g65Var.Q1, bounds.right, bounds.bottom);
                g65Var.t0.draw(canvas);
                break;
            case 4:
                Drawable[] drawableArr = (Drawable[]) this.b;
                for (int i = 0; i < drawableArr.length; i++) {
                    drawableArr[i].setBounds(getBounds());
                    drawableArr[i].draw(canvas);
                }
                break;
            case 5:
                d19 d19Var = (d19) this.b;
                Rect bounds2 = getBounds();
                d19Var.d(bounds2.left, 0.0f, bounds2.top, bounds2.right, 0.0f, bounds2.bottom);
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, d19Var.f);
                break;
            case 6:
                canvas.save();
                o24 o24Var = (o24) this.b;
                if (o24Var.getBounds() != null) {
                    canvas.scale(0.8333333f, 0.8333333f, o24Var.getBounds().centerX(), o24Var.getBounds().centerY());
                }
                o24Var.draw(canvas);
                canvas.restore();
                break;
            case 7:
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                ((jub) this.b).draw(canvas);
                canvas.restore();
                break;
            case 8:
                ImageReceiver imageReceiver = (ImageReceiver) this.b;
                imageReceiver.i0(getBounds());
                imageReceiver.g(canvas);
                break;
            case 9:
                Rect bounds3 = getBounds();
                canvas.drawCircle(bounds3.centerX(), bounds3.centerY(), Math.max(bounds3.width(), bounds3.height()) / 2, (Paint) this.b);
                break;
            default:
                ((t3c) this.b).c(getBounds().centerX() - (((t3c) this.b).c / 2.0f), getBounds().centerY(), 1.0f, d7c.v0(null, d7c.A6, false), canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return cn.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicHeight();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicHeight();
            case 7:
                return ((jub) this.b).getHeight();
            case 8:
                return cn.M(30.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return cn.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicWidth();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicWidth();
            case 7:
                return ((jub) this.b).getWidth();
            case 8:
                return cn.M(30.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -2;
            case 1:
                return 0;
            case 2:
                return -2;
            case 3:
                return -3;
            case 4:
            case 5:
                return -2;
            case 6:
                return ((o24) this.b).getOpacity();
            case 7:
            case 8:
            case 9:
            default:
                return -2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        switch (this.a) {
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.b;
                if (!actionBarContainer.h) {
                    Drawable drawable = actionBarContainer.d;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                        break;
                    }
                } else if (actionBarContainer.f != null) {
                    actionBarContainer.d.getOutline(outline);
                    break;
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 2:
                ((rz0) this.b).Q0.setAlpha(i);
                break;
            case 4:
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = (Drawable[]) this.b;
                    if (i2 >= drawableArr.length) {
                        break;
                    } else {
                        drawableArr[i2].setAlpha(i);
                        i2++;
                    }
                }
            case 6:
                ((o24) this.b).setAlpha(i);
                break;
            case 8:
                ((ImageReceiver) this.b).setAlpha(i / 255.0f);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        switch (this.a) {
            case 6:
                ((o24) this.b).setBounds(rect);
                break;
            default:
                super.setBounds(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 2:
                ((rz0) this.b).Q0.setColorFilter(colorFilter);
                break;
            case 6:
                ((o24) this.b).setColorFilter(colorFilter);
                break;
            case 8:
                ((ImageReceiver) this.b).r1 = colorFilter;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                ((o24) this.b).setBounds(i, i2, i3, i4);
                break;
            default:
                super.setBounds(i, i2, i3, i4);
                break;
        }
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void g(int i) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(ColorFilter colorFilter) {
    }

    private final void j(ColorFilter colorFilter) {
    }

    private final void k(ColorFilter colorFilter) {
    }

    private final void l(ColorFilter colorFilter) {
    }

    private final void m(ColorFilter colorFilter) {
    }

    private final void n(ColorFilter colorFilter) {
    }

    private final void o(ColorFilter colorFilter) {
    }

    public /* synthetic */ rs5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public rs5(ActionBarContainer actionBarContainer) {
        this.a = (byte) 1;
        this.b = actionBarContainer;
    }

    public /* synthetic */ rs5() {
        this.a = (byte) 9;
    }

    public rs5(String str) {
        this.a = (byte) 10;
        this.b = new t3c(str.substring(0, !str.isEmpty() ? 1 : 0), 14.0f, cn.o());
    }
}
