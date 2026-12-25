// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d93 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e93 b;

    public /* synthetic */ d93(e93 e93Var, byte b) {
        this.a = b;
        this.b = e93Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
