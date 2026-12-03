// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e63 b;

    public /* synthetic */ d63(e63 e63Var, byte b) {
        this.a = b;
        this.b = e63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
