// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dd9 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ ed9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd9(ed9 ed9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = ed9Var;
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new cd9(this, (byte) 0);
            case 1:
                return new cd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                ed9 ed9Var = this.I;
                dd9 dd9Var = ed9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !ed9Var.F) {
                    this.a.y().start();
                }
                if (ed9Var.s && !ed9Var.w && this.a.y() != null && this.a.y().w() && dd9Var.a.y() != null && dd9Var.a.y().q()) {
                    ed9Var.w = true;
                    dd9Var.a.y().J(0, false, true);
                    dd9Var.setVisibility(0);
                    Runnable runnable = ed9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new f49(this, (byte) 9));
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
        ed9 ed9Var = this.I;
        switch (b) {
            case 0:
                gd9 gd9Var = ed9Var.Q;
                if (!yo5.c(this, gd9Var)) {
                    super.invalidate();
                    gd9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!yo5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                ed9Var.Q.invalidate();
                break;
        }
    }

    @Override // mf0, android.view.View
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
                if (!yo5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!yo5.c(this)) {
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
                gd9 gd9Var = this.I.Q;
                if (!yo5.c(this, gd9Var)) {
                    super.invalidate(rect);
                    gd9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
