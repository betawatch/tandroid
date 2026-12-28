// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sc9 extends cg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ tc9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sc9(tc9 tc9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = tc9Var;
    }

    @Override // cg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new rc9(this, (byte) 0);
            case 1:
                return new rc9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                tc9 tc9Var = this.L;
                sc9 sc9Var = tc9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !tc9Var.I) {
                    this.a.x().start();
                }
                if (tc9Var.s && !tc9Var.w && this.a.x() != null && this.a.x().w() && sc9Var.a.x() != null && sc9Var.a.x().q()) {
                    tc9Var.w = true;
                    sc9Var.a.x().J(0, false, true);
                    sc9Var.setVisibility(0);
                    Runnable runnable = tc9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.h3(new qy8(this, (byte) 18));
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
        tc9 tc9Var = this.L;
        switch (b) {
            case 0:
                vc9 vc9Var = tc9Var.T;
                if (!ep5.c(this, vc9Var)) {
                    super.invalidate();
                    vc9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!ep5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                tc9Var.T.invalidate();
                break;
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                cn cnVar = this.e;
                ImageReceiver imageReceiver = cnVar != null ? cnVar.k : this.a;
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
                if (!ep5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!ep5.c(this)) {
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
                vc9 vc9Var = this.L.T;
                if (!ep5.c(this, vc9Var)) {
                    super.invalidate(rect);
                    vc9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
