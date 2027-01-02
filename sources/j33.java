// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j33 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k33 b;

    public /* synthetic */ j33(k33 k33Var, byte b) {
        this.a = b;
        this.b = k33Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        k33 k33Var = this.b;
        switch (b) {
            case 0:
                if (k33Var.c < 1.0f) {
                    k33Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (k33Var.c > 0.0f) {
                    k33Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        k33 k33Var = this.b;
        switch (b) {
            case 0:
                if (k33Var.c < 1.0f) {
                    k33Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (k33Var.c > 0.0f) {
                    k33Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        k33 k33Var = this.b;
        switch (b) {
            case 0:
                if (k33Var.c < 1.0f) {
                    k33Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (k33Var.c > 0.0f) {
                    k33Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
