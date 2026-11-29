// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ko implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ko(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((no) this.b).invalidateSelf();
                break;
            case 1:
                ((rm0) this.b).invalidateSelf();
                break;
            case 2:
                ((li2) this.b).invalidateSelf();
                break;
            case 3:
                ((qk2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((wz4) this.b).c.invalidate();
                break;
            case 6:
                ((yz4) this.b).c.invalidate();
                break;
            case 7:
                dm1 dm1Var = ((vu8) this.b).g;
                if (dm1Var != null) {
                    dm1Var.invalidate();
                    break;
                }
                break;
            case 8:
                j79 j79Var = (j79) this.b;
                View view = j79Var.V;
                if (view != null) {
                    view.invalidate();
                    if (j79Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((ji9) this.b).b.invalidate();
                break;
            case 10:
                ((v1a) this.b).b.run();
                break;
            case 11:
                ((gxa) this.b).h.invalidate();
                break;
            default:
                ((u5c) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((no) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((rm0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((li2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((qk2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((wz4) this.b).c.invalidate();
                break;
            case 6:
                ((yz4) this.b).c.invalidate();
                break;
            case 8:
                View view = ((j79) this.b).V;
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
                ((no) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((rm0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((li2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((qk2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((wz4) this.b).c.invalidate();
                break;
            case 6:
                ((yz4) this.b).c.invalidate();
                break;
            case 8:
                View view = ((j79) this.b).V;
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
