// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b63 b;

    public /* synthetic */ a63(b63 b63Var, byte b) {
        this.a = b;
        this.b = b63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
