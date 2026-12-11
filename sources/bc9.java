// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bc9 extends lf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ cc9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc9(cc9 cc9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = cc9Var;
    }

    @Override // lf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new ac9(this, (byte) 0);
            case 1:
                return new ac9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                cc9 cc9Var = this.I;
                bc9 bc9Var = cc9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !cc9Var.F) {
                    this.a.y().start();
                }
                if (cc9Var.s && !cc9Var.w && this.a.y() != null && this.a.y().w() && bc9Var.a.y() != null && bc9Var.a.y().q()) {
                    cc9Var.w = true;
                    bc9Var.a.y().J(0, false, true);
                    bc9Var.setVisibility(0);
                    Runnable runnable = cc9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    am.f3(new b59(this, (byte) 7));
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
        cc9 cc9Var = this.I;
        switch (b) {
            case 0:
                ec9 ec9Var = cc9Var.Q;
                if (!do5.c(this, ec9Var)) {
                    super.invalidate();
                    ec9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!do5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                cc9Var.Q.invalidate();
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
                pm pmVar = this.e;
                ImageReceiver imageReceiver = pmVar != null ? pmVar.k : this.a;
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
                if (!do5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!do5.c(this)) {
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
                ec9 ec9Var = this.I.Q;
                if (!do5.c(this, ec9Var)) {
                    super.invalidate(rect);
                    ec9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
