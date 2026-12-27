// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r0f {
    public static final Rect h = new Rect();
    public lu7 c;
    public h8a d;
    public final ab5 a = new ab5();
    public final za5 b = new za5();
    public final fa7 e = new fa7(new mvd((byte) 25));
    public final fa7 f = new fa7(new mvd((byte) 26));
    public final fa7 g = new fa7(new mvd((byte) 27));

    public final int a(va5 va5Var) {
        if (va5Var instanceof ab5) {
            return ((ab5) va5Var).b;
        }
        if (va5Var instanceof za5) {
            return ((Integer) this.f.F(((za5) va5Var).f)).intValue();
        }
        if (va5Var instanceof fb5) {
            return a(((fb5) va5Var).a);
        }
        return 0;
    }

    public final int b(va5 va5Var) {
        if (va5Var instanceof ab5) {
            return ((ab5) va5Var).b;
        }
        if (va5Var instanceof za5) {
            return ((Integer) this.g.F(((za5) va5Var).f)).intValue();
        }
        if (va5Var instanceof fb5) {
            return b(((fb5) va5Var).a);
        }
        return 0;
    }

    public final va5 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        ab5 ab5Var = this.a;
        if (z) {
            ab5Var.a(((ColorDrawable) drawable).getColor());
            return ab5Var;
        }
        boolean z2 = drawable instanceof lu7;
        ya5 ya5Var = za5.s;
        za5 za5Var = this.b;
        if (z2) {
            lu7 lu7Var = (lu7) drawable;
            if (lu7Var.s < 0) {
                ab5Var.a(-16777216);
                return ab5Var;
            }
            za5Var.b(lu7Var.h);
            if (this.c != lu7Var) {
                this.c = lu7Var;
                int i = c5b.W;
                this.d = new h8a((Object) lu7Var, (byte) 6);
            }
            ya5 ya5Var2 = this.d;
            if (ya5Var2 != null) {
                ya5Var = ya5Var2;
            }
            za5Var.d = ya5Var;
            return za5Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        fa7 fa7Var = this.e;
        if (z3) {
            za5Var.b((Bitmap) fa7Var.F(((BitmapDrawable) drawable).getBitmap()));
            za5Var.d = ya5Var;
            return za5Var;
        }
        if (drawable instanceof wb2) {
            return c(((wb2) drawable).c(false));
        }
        if (drawable != null) {
            Bitmap bitmap = za5Var.r;
            if (bitmap == null || bitmap.isRecycled() || za5Var.r.getWidth() != 120 || za5Var.r.getHeight() != 120) {
                za5Var.r = Bitmap.createBitmap(q28.E1, q28.E1, Bitmap.Config.ARGB_8888);
            } else {
                za5Var.r.eraseColor(0);
            }
            Canvas canvas = new Canvas(za5Var.r);
            canvas.scale(1.0f, 1.3333334f);
            Rect bounds = drawable.getBounds();
            Rect rect = h;
            rect.set(bounds);
            drawable.setBounds(0, 0, q28.E1, q28.p2);
            drawable.draw(canvas);
            drawable.setBounds(rect);
            za5Var.b(za5Var.r);
            za5Var.r = null;
            za5Var.b((Bitmap) fa7Var.F(za5Var.f));
            za5Var.d = ya5Var;
        }
        return za5Var;
    }
}
