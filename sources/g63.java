// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h63 b;

    public /* synthetic */ g63(h63 h63Var, byte b) {
        this.a = b;
        this.b = h63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
