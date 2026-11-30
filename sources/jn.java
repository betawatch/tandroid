// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jn implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ jn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((mn) this.b).invalidateSelf();
                break;
            case 1:
                ((rl0) this.b).invalidateSelf();
                break;
            case 2:
                ((nh2) this.b).invalidateSelf();
                break;
            case 3:
                ((sj2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((vz4) this.b).c.invalidate();
                break;
            case 6:
                ((xz4) this.b).c.invalidate();
                break;
            case 7:
                fl1 fl1Var = ((vv8) this.b).g;
                if (fl1Var != null) {
                    fl1Var.invalidate();
                    break;
                }
                break;
            case 8:
                i89 i89Var = (i89) this.b;
                View view = i89Var.V;
                if (view != null) {
                    view.invalidate();
                    if (i89Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((hj9) this.b).b.invalidate();
                break;
            case 10:
                ((u2a) this.b).b.run();
                break;
            case 11:
                ((gya) this.b).h.invalidate();
                break;
            default:
                ((r6c) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((mn) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((rl0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((nh2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((sj2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((vz4) this.b).c.invalidate();
                break;
            case 6:
                ((xz4) this.b).c.invalidate();
                break;
            case 8:
                View view = ((i89) this.b).V;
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
                ((mn) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((rl0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((nh2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((sj2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((vz4) this.b).c.invalidate();
                break;
            case 6:
                ((xz4) this.b).c.invalidate();
                break;
            case 8:
                View view = ((i89) this.b).V;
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
