// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b83 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c83 b;

    public /* synthetic */ b83(c83 c83Var, byte b) {
        this.a = b;
        this.b = c83Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
