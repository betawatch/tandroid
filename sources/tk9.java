// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tk9 extends vg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ uk9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tk9(uk9 uk9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = uk9Var;
    }

    @Override // vg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new sk9(this, (byte) 0);
            case 1:
                return new sk9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                uk9 uk9Var = this.L;
                tk9 tk9Var = uk9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !uk9Var.I) {
                    this.a.x().start();
                }
                if (uk9Var.s && !uk9Var.w && this.a.x() != null && this.a.x().w() && tk9Var.a.x() != null && tk9Var.a.x().q()) {
                    uk9Var.w = true;
                    tk9Var.a.x().J(0, false, true);
                    tk9Var.setVisibility(0);
                    Runnable runnable = uk9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    an.h3(new e89(this, (byte) 15));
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
        uk9 uk9Var = this.L;
        switch (b) {
            case 0:
                wk9 wk9Var = uk9Var.T;
                if (!ru5.c(this, wk9Var)) {
                    super.invalidate();
                    wk9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!ru5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                uk9Var.T.invalidate();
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
                if (!ru5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!ru5.c(this)) {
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
                wk9 wk9Var = this.L.T;
                if (!ru5.c(this, wk9Var)) {
                    super.invalidate(rect);
                    wk9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
