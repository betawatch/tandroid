// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
