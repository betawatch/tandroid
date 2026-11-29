// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k53 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l53 b;

    public /* synthetic */ k53(l53 l53Var, byte b) {
        this.a = b;
        this.b = l53Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
