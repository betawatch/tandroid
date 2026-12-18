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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class or5 extends Drawable {
    public static Paint c;
    public final /* synthetic */ byte a;
    public Object b;

    public or5(Context context) {
        this.a = (byte) 4;
        this.b = new Drawable[]{r4, context.getResources().getDrawable(R.drawable.verified_check).mutate()};
        Drawable e = y40.e(context, R.drawable.verified_area);
        e.setColorFilter(new PorterDuffColorFilter(-9063442, PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                canvas.save();
                pr5 pr5Var = (pr5) this.b;
                canvas.drawPath(pr5Var.I0, pr5Var.f0);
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
                canvas.translate(0.0f, cm.M(1.0f));
                ty0 ty0Var = (ty0) this.b;
                ty0Var.Q0.setBounds(getBounds());
                ty0Var.Q0.draw(canvas);
                canvas.restore();
                break;
            case 3:
                Rect bounds = getBounds();
                c55 c55Var = (c55) this.b;
                c55Var.t0.setBounds(bounds.left, bounds.top + c55Var.L1, bounds.right, bounds.bottom);
                c55Var.t0.draw(canvas);
                break;
            case 4:
                Drawable[] drawableArr = (Drawable[]) this.b;
                for (int i = 0; i < drawableArr.length; i++) {
                    drawableArr[i].setBounds(getBounds());
                    drawableArr[i].draw(canvas);
                }
                break;
            case 5:
                p09 p09Var = (p09) this.b;
                Rect bounds2 = getBounds();
                p09Var.d(bounds2.left, 0.0f, bounds2.top, bounds2.right, 0.0f, bounds2.bottom);
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, p09Var.f);
                break;
            case 6:
                canvas.save();
                i14 i14Var = (i14) this.b;
                if (i14Var.getBounds() != null) {
                    canvas.scale(0.8333333f, 0.8333333f, i14Var.getBounds().centerX(), i14Var.getBounds().centerY());
                }
                i14Var.draw(canvas);
                canvas.restore();
                break;
            case 7:
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                ((gtb) this.b).draw(canvas);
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
                ((y2c) this.b).c(getBounds().centerX() - (((y2c) this.b).c / 2.0f), getBounds().centerY(), 1.0f, j6c.v0(null, j6c.A6, false), canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return cm.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicHeight();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicHeight();
            case 7:
                return ((gtb) this.b).getHeight();
            case 8:
                return cm.M(30.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return cm.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicWidth();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicWidth();
            case 7:
                return ((gtb) this.b).getWidth();
            case 8:
                return cm.M(30.0f);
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
                return ((i14) this.b).getOpacity();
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
                ((ty0) this.b).Q0.setAlpha(i);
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
                ((i14) this.b).setAlpha(i);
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
                ((i14) this.b).setBounds(rect);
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
                ((ty0) this.b).Q0.setColorFilter(colorFilter);
                break;
            case 6:
                ((i14) this.b).setColorFilter(colorFilter);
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
                ((i14) this.b).setBounds(i, i2, i3, i4);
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

    public /* synthetic */ or5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public or5(ActionBarContainer actionBarContainer) {
        this.a = (byte) 1;
        this.b = actionBarContainer;
    }

    public /* synthetic */ or5() {
        this.a = (byte) 9;
    }

    public or5(String str) {
        this.a = (byte) 10;
        this.b = new y2c(str.substring(0, !str.isEmpty() ? 1 : 0), 14.0f, cm.o());
    }
}
