// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d63 b;

    public /* synthetic */ c63(d63 d63Var, byte b) {
        this.a = b;
        this.b = d63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
