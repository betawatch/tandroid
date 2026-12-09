// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kc9 extends lf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ lc9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc9(lc9 lc9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = lc9Var;
    }

    @Override // lf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new jc9(this, (byte) 0);
            case 1:
                return new jc9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                lc9 lc9Var = this.I;
                kc9 kc9Var = lc9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !lc9Var.F) {
                    this.a.y().start();
                }
                if (lc9Var.s && !lc9Var.w && this.a.y() != null && this.a.y().w() && kc9Var.a.y() != null && kc9Var.a.y().q()) {
                    lc9Var.w = true;
                    kc9Var.a.y().J(0, false, true);
                    kc9Var.setVisibility(0);
                    Runnable runnable = lc9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new o39(this, (byte) 9));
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
        byte b = this.H;
        lc9 lc9Var = this.I;
        switch (b) {
            case 0:
                nc9 nc9Var = lc9Var.Q;
                if (!eo5.c(this, nc9Var)) {
                    super.invalidate();
                    nc9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!eo5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                lc9Var.Q.invalidate();
                break;
        }
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                qm qmVar = this.e;
                ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
                if (imageReceiver != null && imageReceiver.y() != null) {
                    imageReceiver.y().start();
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
        switch (this.H) {
            case 0:
                if (!eo5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!eo5.c(this)) {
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
        switch (this.H) {
            case 0:
                nc9 nc9Var = this.I.Q;
                if (!eo5.c(this, nc9Var)) {
                    super.invalidate(rect);
                    nc9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
