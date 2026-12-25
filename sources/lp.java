// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lp implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ lp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((op) this.b).invalidateSelf();
                break;
            case 1:
                ((qo0) this.b).invalidateSelf();
                break;
            case 2:
                ((sl2) this.b).invalidateSelf();
                break;
            case 3:
                ((xn2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((g95) this.b).c.invalidate();
                break;
            case 6:
                ((i95) this.b).c.invalidate();
                break;
            case 7:
                do1 do1Var = ((s89) this.b).g;
                if (do1Var != null) {
                    do1Var.invalidate();
                    break;
                }
                break;
            case 8:
                nl9 nl9Var = (nl9) this.b;
                View view = nl9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (nl9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((dw9) this.b).b.invalidate();
                break;
            case 10:
                ((lga) this.b).b.run();
                break;
            case 11:
                ((bdb) this.b).h.invalidate();
                break;
            default:
                ((imc) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((op) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((qo0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((sl2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((xn2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((g95) this.b).c.invalidate();
                break;
            case 6:
                ((i95) this.b).c.invalidate();
                break;
            case 8:
                View view = ((nl9) this.b).V;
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
                ((op) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((qo0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((sl2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((xn2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((g95) this.b).c.invalidate();
                break;
            case 6:
                ((i95) this.b).c.invalidate();
                break;
            case 8:
                View view = ((nl9) this.b).V;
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
