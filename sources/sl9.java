// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sl9 extends vg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ tl9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sl9(tl9 tl9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = tl9Var;
    }

    @Override // vg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new rl9(this, (byte) 0);
            case 1:
                return new rl9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                tl9 tl9Var = this.L;
                sl9 sl9Var = tl9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !tl9Var.I) {
                    this.a.x().start();
                }
                if (tl9Var.s && !tl9Var.w && this.a.x() != null && this.a.x().w() && sl9Var.a.x() != null && sl9Var.a.x().q()) {
                    tl9Var.w = true;
                    sl9Var.a.x().J(0, false, true);
                    sl9Var.setVisibility(0);
                    Runnable runnable = tl9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    an.h3(new d99(this, (byte) 15));
                }
                invalidate();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.K;
        tl9 tl9Var = this.L;
        switch (b) {
            case 0:
                vl9 vl9Var = tl9Var.T;
                if (!tu5.c(this, vl9Var)) {
                    super.invalidate();
                    vl9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!tu5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                tl9Var.T.invalidate();
                break;
        }
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                pn pnVar = this.e;
                ImageReceiver imageReceiver = pnVar != null ? pnVar.k : this.a;
                if (imageReceiver != null && imageReceiver.x() != null) {
                    imageReceiver.x().start();
                }
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.K) {
            case 0:
                if (!tu5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!tu5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            default:
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                vl9 vl9Var = this.L.T;
                if (!tu5.c(this, vl9Var)) {
                    super.invalidate(rect);
                    vl9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
