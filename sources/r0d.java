// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r0d {
    public static final Rect f = new Rect();
    public final e25 a = new e25();
    public final d25 b = new d25();
    public final v07 c = new v07(new kic((byte) 6));
    public final v07 d = new v07(new kic((byte) 7));
    public final v07 e = new v07(new kic((byte) 8));

    public final int a(c25 c25Var) {
        if (c25Var instanceof e25) {
            return ((e25) c25Var).b;
        }
        if (c25Var instanceof d25) {
            return ((Integer) this.d.I(((d25) c25Var).d)).intValue();
        }
        if (c25Var instanceof i25) {
            return a(((i25) c25Var).a);
        }
        return 0;
    }

    public final int b(c25 c25Var) {
        if (c25Var instanceof e25) {
            return ((e25) c25Var).b;
        }
        if (c25Var instanceof d25) {
            return ((Integer) this.e.I(((d25) c25Var).d)).intValue();
        }
        if (c25Var instanceof i25) {
            return b(((i25) c25Var).a);
        }
        return 0;
    }

    public final c25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        e25 e25Var = this.a;
        if (z) {
            e25Var.a(((ColorDrawable) drawable).getColor());
            return e25Var;
        }
        boolean z2 = drawable instanceof tk7;
        d25 d25Var = this.b;
        if (z2) {
            tk7 tk7Var = (tk7) drawable;
            if (tk7Var.q < 0) {
                e25Var.a(-16777216);
                return e25Var;
            }
            d25Var.a(tk7Var.k);
            return d25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        v07 v07Var = this.c;
        if (z3) {
            d25Var.a((Bitmap) v07Var.I(((BitmapDrawable) drawable).getBitmap()));
            return d25Var;
        }
        if (drawable instanceof h92) {
            return c(((h92) drawable).c(false));
        }
        if (drawable != null) {
            Bitmap bitmap = d25Var.f;
            if (bitmap == null || bitmap.isRecycled() || d25Var.f.getWidth() != 120 || d25Var.f.getHeight() != 120) {
                d25Var.f = Bitmap.createBitmap(nr7.E1, nr7.E1, Bitmap.Config.ARGB_8888);
            } else {
                d25Var.f.eraseColor(0);
            }
            Canvas canvas = new Canvas(d25Var.f);
            canvas.scale(1.0f, 1.3333334f);
            Rect bounds = drawable.getBounds();
            Rect rect = f;
            rect.set(bounds);
            drawable.setBounds(0, 0, nr7.E1, nr7.p2);
            drawable.draw(canvas);
            drawable.setBounds(rect);
            d25Var.a(d25Var.f);
            d25Var.f = null;
            d25Var.a((Bitmap) v07Var.I(d25Var.d));
        }
        return d25Var;
    }
}
