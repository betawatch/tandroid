// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f93 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g93 b;

    public /* synthetic */ f93(g93 g93Var, byte b) {
        this.a = b;
        this.b = g93Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
