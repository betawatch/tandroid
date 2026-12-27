// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ jp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((mp) this.b).invalidateSelf();
                break;
            case 1:
                ((no0) this.b).invalidateSelf();
                break;
            case 2:
                ((kl2) this.b).invalidateSelf();
                break;
            case 3:
                ((qn2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((b95) this.b).c.invalidate();
                break;
            case 6:
                ((d95) this.b).c.invalidate();
                break;
            case 7:
                yn1 yn1Var = ((o89) this.b).g;
                if (yn1Var != null) {
                    yn1Var.invalidate();
                    break;
                }
                break;
            case 8:
                il9 il9Var = (il9) this.b;
                View view = il9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (il9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((xv9) this.b).b.invalidate();
                break;
            case 10:
                ((ega) this.b).b.run();
                break;
            case 11:
                ((vcb) this.b).h.invalidate();
                break;
            default:
                ((i5e) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((mp) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((no0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((kl2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((qn2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((b95) this.b).c.invalidate();
                break;
            case 6:
                ((d95) this.b).c.invalidate();
                break;
            case 8:
                View view = ((il9) this.b).V;
                if (view != null) {
                    view.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.a) {
            case 0:
                ((mp) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((no0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((kl2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((qn2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((b95) this.b).c.invalidate();
                break;
            case 6:
                ((d95) this.b).c.invalidate();
                break;
            case 8:
                View view = ((il9) this.b).V;
                if (view != null) {
                    view.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
        }
    }

    private final void a(Drawable drawable) {
    }

    private final void g(Drawable drawable, Runnable runnable) {
    }

    private final void h(Drawable drawable, Runnable runnable) {
    }

    private final void i(Drawable drawable, Runnable runnable) {
    }

    private final void j(Drawable drawable, Runnable runnable) {
    }

    private final void k(Drawable drawable, Runnable runnable) {
    }

    private final void b(Drawable drawable, Runnable runnable, long j) {
    }

    private final void c(Drawable drawable, Runnable runnable, long j) {
    }

    private final void d(Drawable drawable, Runnable runnable, long j) {
    }

    private final void e(Drawable drawable, Runnable runnable, long j) {
    }

    private final void f(Drawable drawable, Runnable runnable, long j) {
    }
}
