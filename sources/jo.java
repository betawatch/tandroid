// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jo implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ jo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((mo) this.b).invalidateSelf();
                break;
            case 1:
                ((zm0) this.b).invalidateSelf();
                break;
            case 2:
                ((cj2) this.b).invalidateSelf();
                break;
            case 3:
                ((hl2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((g35) this.b).c.invalidate();
                break;
            case 6:
                ((i35) this.b).c.invalidate();
                break;
            case 7:
                pm1 pm1Var = ((p09) this.b).g;
                if (pm1Var != null) {
                    pm1Var.invalidate();
                    break;
                }
                break;
            case 8:
                zc9 zc9Var = (zc9) this.b;
                View view = zc9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (zc9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((mn9) this.b).b.invalidate();
                break;
            case 10:
                ((z6a) this.b).b.run();
                break;
            case 11:
                ((v2b) this.b).h.invalidate();
                break;
            default:
                ((fbc) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((mo) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((zm0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((cj2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((hl2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((g35) this.b).c.invalidate();
                break;
            case 6:
                ((i35) this.b).c.invalidate();
                break;
            case 8:
                View view = ((zc9) this.b).V;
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
                ((mo) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((zm0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((cj2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((hl2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((g35) this.b).c.invalidate();
                break;
            case 6:
                ((i35) this.b).c.invalidate();
                break;
            case 8:
                View view = ((zc9) this.b).V;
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
