// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ek9 extends xf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ fk9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek9(fk9 fk9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = fk9Var;
    }

    @Override // xf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new dk9(this, (byte) 0);
            case 1:
                return new dk9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                fk9 fk9Var = this.L;
                ek9 ek9Var = fk9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !fk9Var.I) {
                    this.a.x().start();
                }
                if (fk9Var.s && !fk9Var.w && this.a.x() != null && this.a.x().w() && ek9Var.a.x() != null && ek9Var.a.x().q()) {
                    fk9Var.w = true;
                    ek9Var.a.x().J(0, false, true);
                    ek9Var.setVisibility(0);
                    Runnable runnable = fk9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cm.f3(new bb9(this, (byte) 10));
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
        fk9 fk9Var = this.L;
        switch (b) {
            case 0:
                hk9 hk9Var = fk9Var.T;
                if (!vt5.c(this, hk9Var)) {
                    super.invalidate();
                    hk9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!vt5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                fk9Var.T.invalidate();
                break;
        }
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                rm rmVar = this.e;
                ImageReceiver imageReceiver = rmVar != null ? rmVar.k : this.a;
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
                if (!vt5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!vt5.c(this)) {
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
                hk9 hk9Var = this.L.T;
                if (!vt5.c(this, hk9Var)) {
                    super.invalidate(rect);
                    hk9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
