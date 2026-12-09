// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n63 b;

    public /* synthetic */ m63(n63 n63Var, byte b) {
        this.a = b;
        this.b = n63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
