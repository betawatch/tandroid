// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t79 extends de0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ u79 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t79(u79 u79Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = u79Var;
    }

    @Override // de0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new s79(this, (byte) 0);
            case 1:
                return new s79(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                u79 u79Var = this.I;
                t79 t79Var = u79Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !u79Var.F) {
                    this.a.y().start();
                }
                if (u79Var.s && !u79Var.w && this.a.y() != null && this.a.y().v() && t79Var.a.y() != null && t79Var.a.y().p()) {
                    u79Var.w = true;
                    t79Var.a.y().I(0, false, true);
                    t79Var.setVisibility(0);
                    Runnable runnable = u79Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hl.d3(new hk8(this, (byte) 26));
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
        u79 u79Var = this.I;
        switch (b) {
            case 0:
                w79 w79Var = u79Var.Q;
                if (!uk5.c(this, w79Var)) {
                    super.invalidate();
                    w79Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!uk5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                u79Var.Q.invalidate();
                break;
        }
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                wl wlVar = this.e;
                ImageReceiver imageReceiver = wlVar != null ? wlVar.k : this.a;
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
                if (!uk5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!uk5.c(this)) {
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
                w79 w79Var = this.I.Q;
                if (!uk5.c(this, w79Var)) {
                    super.invalidate(rect);
                    w79Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
