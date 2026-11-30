// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o43 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p43 b;

    public /* synthetic */ o43(p43 p43Var, byte b) {
        this.a = b;
        this.b = p43Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
