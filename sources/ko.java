// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ((an0) this.b).invalidateSelf();
                break;
            case 2:
                ((oj2) this.b).invalidateSelf();
                break;
            case 3:
                ((tl2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((x35) this.b).c.invalidate();
                break;
            case 6:
                ((z35) this.b).c.invalidate();
                break;
            case 7:
                lm1 lm1Var = ((n19) this.b).g;
                if (lm1Var != null) {
                    lm1Var.invalidate();
                    break;
                }
                break;
            case 8:
                yd9 yd9Var = (yd9) this.b;
                View view = yd9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (yd9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((oo9) this.b).b.invalidate();
                break;
            case 10:
                ((d8a) this.b).b.run();
                break;
            case 11:
                ((i4b) this.b).h.invalidate();
                break;
            default:
                ((ddc) this.b).invalidateSelf();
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
                ((an0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((oj2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((tl2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((x35) this.b).c.invalidate();
                break;
            case 6:
                ((z35) this.b).c.invalidate();
                break;
            case 8:
                View view = ((yd9) this.b).V;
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
                ((an0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((oj2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((tl2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((x35) this.b).c.invalidate();
                break;
            case 6:
                ((z35) this.b).c.invalidate();
                break;
            case 8:
                View view = ((yd9) this.b).V;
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
