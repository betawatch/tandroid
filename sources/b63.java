// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c63 b;

    public /* synthetic */ b63(c63 c63Var, byte b) {
        this.a = b;
        this.b = c63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
