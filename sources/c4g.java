// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c4g {
    public static final Rect h = new Rect();
    public gi7 c;
    public cla d;
    public final k25 a = new k25();
    public final j25 b = new j25();
    public final yy6 e = new yy6(new o7f((byte) 27));
    public final yy6 f = new yy6(new o7f((byte) 28));
    public final yy6 g = new yy6(new o7f((byte) 29));

    public final int a(f25 f25Var) {
        if (f25Var instanceof k25) {
            return ((k25) f25Var).b;
        }
        if (f25Var instanceof j25) {
            return ((Integer) this.f.G(((j25) f25Var).f)).intValue();
        }
        if (f25Var instanceof p25) {
            return a(((p25) f25Var).a);
        }
        return 0;
    }

    public final int b(f25 f25Var) {
        if (f25Var instanceof k25) {
            return ((k25) f25Var).b;
        }
        if (f25Var instanceof j25) {
            return ((Integer) this.g.G(((j25) f25Var).f)).intValue();
        }
        if (f25Var instanceof p25) {
            return b(((p25) f25Var).a);
        }
        return 0;
    }

    public final f25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        k25 k25Var = this.a;
        if (z) {
            k25Var.a(((ColorDrawable) drawable).getColor());
            return k25Var;
        }
        boolean z2 = drawable instanceof gi7;
        i25 i25Var = j25.s;
        byte b = 0;
        j25 j25Var = this.b;
        if (z2) {
            gi7 gi7Var = (gi7) drawable;
            if (gi7Var.s < 0) {
                k25Var.a(-16777216);
                return k25Var;
            }
            j25Var.b(gi7Var.h);
            if (this.c != gi7Var) {
                this.c = gi7Var;
                int i = gla.W;
                this.d = new cla(gi7Var, b);
            }
            i25 i25Var2 = this.d;
            if (i25Var2 != null) {
                i25Var = i25Var2;
            }
            j25Var.d = i25Var;
            return j25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        yy6 yy6Var = this.e;
        if (z3) {
            j25Var.b((Bitmap) yy6Var.G(((BitmapDrawable) drawable).getBitmap()));
            j25Var.d = i25Var;
            return j25Var;
        }
        if (drawable instanceof y72) {
            return c(((y72) drawable).c(false));
        }
        if (drawable != null) {
            Bitmap bitmap = j25Var.r;
            if (bitmap == null || bitmap.isRecycled() || j25Var.r.getWidth() != 120 || j25Var.r.getHeight() != 120) {
                j25Var.r = Bitmap.createBitmap(jq7.E1, jq7.E1, Bitmap.Config.ARGB_8888);
            } else {
                j25Var.r.eraseColor(0);
            }
            Canvas canvas = new Canvas(j25Var.r);
            canvas.scale(1.0f, 1.3333334f);
            Rect bounds = drawable.getBounds();
            Rect rect = h;
            rect.set(bounds);
            drawable.setBounds(0, 0, jq7.E1, jq7.p2);
            drawable.draw(canvas);
            drawable.setBounds(rect);
            j25Var.b(j25Var.r);
            j25Var.r = null;
            j25Var.b((Bitmap) yy6Var.G(j25Var.f));
            j25Var.d = i25Var;
        }
        return j25Var;
    }
}
