// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u63 b;

    public /* synthetic */ t63(u63 u63Var, byte b) {
        this.a = b;
        this.b = u63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
