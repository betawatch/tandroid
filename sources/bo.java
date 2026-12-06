// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bo implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ bo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((fo) this.b).invalidateSelf();
                break;
            case 1:
                ((um0) this.b).invalidateSelf();
                break;
            case 2:
                ((yi2) this.b).invalidateSelf();
                break;
            case 3:
                ((dl2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((b25) this.b).c.invalidate();
                break;
            case 6:
                ((d25) this.b).c.invalidate();
                break;
            case 7:
                km1 km1Var = ((hz8) this.b).g;
                if (km1Var != null) {
                    km1Var.invalidate();
                    break;
                }
                break;
            case 8:
                ub9 ub9Var = (ub9) this.b;
                View view = ub9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (ub9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((sm9) this.b).b.invalidate();
                break;
            case 10:
                ((f6a) this.b).b.run();
                break;
            case 11:
                ((a2b) this.b).h.invalidate();
                break;
            default:
                ((lac) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((fo) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((um0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((yi2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((dl2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((b25) this.b).c.invalidate();
                break;
            case 6:
                ((d25) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ub9) this.b).V;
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
                ((fo) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((um0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((yi2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((dl2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((b25) this.b).c.invalidate();
                break;
            case 6:
                ((d25) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ub9) this.b).V;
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
