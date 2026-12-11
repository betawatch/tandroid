// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l63 b;

    public /* synthetic */ k63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
