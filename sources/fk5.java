// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fk5 extends Drawable {
    public final /* synthetic */ byte a;
    public final Object b;

    public fk5(Context context) {
        this.a = (byte) 3;
        this.b = new Drawable[]{r4, context.getResources().getDrawable(R.drawable.verified_check).mutate()};
        Drawable e = a10.e(context, R.drawable.verified_area);
        e.setColorFilter(new PorterDuffColorFilter(-9063442, PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                canvas.save();
                gk5 gk5Var = (gk5) obj;
                canvas.drawPath(gk5Var.F0, gk5Var.c0);
                canvas.restore();
                break;
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) obj;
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
                canvas.translate(0.0f, pl.M(1.0f));
                vx0 vx0Var = (vx0) obj;
                vx0Var.N0.setBounds(getBounds());
                vx0Var.N0.draw(canvas);
                canvas.restore();
                break;
            case 3:
                Drawable[] drawableArr = (Drawable[]) obj;
                for (int i = 0; i < drawableArr.length; i++) {
                    drawableArr[i].setBounds(getBounds());
                    drawableArr[i].draw(canvas);
                }
                break;
            case 4:
                gq8 gq8Var = (gq8) obj;
                Rect bounds = getBounds();
                gq8Var.d(bounds.left, 0.0f, bounds.top, bounds.right, 0.0f, bounds.bottom);
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, gq8Var.f);
                break;
            case 5:
                canvas.save();
                px3 px3Var = (px3) obj;
                if (px3Var.getBounds() != null) {
                    canvas.scale(0.8333333f, 0.8333333f, px3Var.getBounds().centerX(), px3Var.getBounds().centerY());
                }
                px3Var.draw(canvas);
                canvas.restore();
                break;
            case 6:
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                ((dhb) obj).draw(canvas);
                canvas.restore();
                break;
            case 7:
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                imageReceiver.j0(getBounds());
                imageReceiver.h(canvas, null);
                break;
            default:
                ((nqb) obj).c(getBounds().centerX() - (((nqb) obj).c / 2.0f), getBounds().centerY(), 1.0f, wtb.w0(null, wtb.G6, false), canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return pl.M(20.0f);
            case 3:
                return ((Drawable[]) this.b)[0].getIntrinsicHeight();
            case 4:
            case 5:
            default:
                return super.getIntrinsicHeight();
            case 6:
                return ((dhb) this.b).getHeight();
            case 7:
                return pl.M(30.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return pl.M(20.0f);
            case 3:
                return ((Drawable[]) this.b)[0].getIntrinsicWidth();
            case 4:
            case 5:
            default:
                return super.getIntrinsicWidth();
            case 6:
                return ((dhb) this.b).getWidth();
            case 7:
                return pl.M(30.0f);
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
            case 3:
            case 4:
                return -2;
            case 5:
                return ((px3) this.b).getOpacity();
            case 6:
            case 7:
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((vx0) obj).N0.setAlpha(i);
                break;
            case 3:
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = (Drawable[]) obj;
                    if (i2 >= drawableArr.length) {
                        break;
                    } else {
                        drawableArr[i2].setAlpha(i);
                        i2++;
                    }
                }
            case 5:
                ((px3) obj).setAlpha(i);
                break;
            case 7:
                ((ImageReceiver) obj).setAlpha(i / 255.0f);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        switch (this.a) {
            case 5:
                ((px3) this.b).setBounds(rect);
                break;
            default:
                super.setBounds(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((vx0) obj).N0.setColorFilter(colorFilter);
                break;
            case 5:
                ((px3) obj).setColorFilter(colorFilter);
                break;
            case 7:
                ((ImageReceiver) obj).p1 = colorFilter;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                ((px3) this.b).setBounds(i, i2, i3, i4);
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

    private final void f(ColorFilter colorFilter) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(ColorFilter colorFilter) {
    }

    private final void j(ColorFilter colorFilter) {
    }

    private final void k(ColorFilter colorFilter) {
    }

    public fk5(ActionBarContainer actionBarContainer) {
        this.a = (byte) 1;
        this.b = actionBarContainer;
    }

    public /* synthetic */ fk5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fk5(String str) {
        this.a = (byte) 8;
        this.b = new nqb(str.substring(0, !str.isEmpty() ? 1 : 0), 14.0f, pl.o());
    }
}
