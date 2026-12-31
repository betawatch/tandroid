// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m43 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n43 b;

    public /* synthetic */ m43(n43 n43Var, byte b) {
        this.a = b;
        this.b = n43Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
