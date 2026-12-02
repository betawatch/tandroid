// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class j53 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k53 b;

    public /* synthetic */ j53(k53 k53Var, byte b) {
        this.a = b;
        this.b = k53Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
