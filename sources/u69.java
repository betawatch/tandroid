// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u69 extends df0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ v69 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u69(v69 v69Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = v69Var;
    }

    @Override // df0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new t69(this, (byte) 0);
            case 1:
                return new t69(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                v69 v69Var = this.I;
                u69 u69Var = v69Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !v69Var.F) {
                    this.a.y().start();
                }
                if (v69Var.s && !v69Var.w && this.a.y() != null && this.a.y().v() && u69Var.a.y() != null && u69Var.a.y().p()) {
                    v69Var.w = true;
                    u69Var.a.y().I(0, false, true);
                    u69Var.setVisibility(0);
                    Runnable runnable = v69Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hm.c3(new aj8(this, (byte) 27));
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
        v69 v69Var = this.I;
        switch (b) {
            case 0:
                x69 x69Var = v69Var.Q;
                if (!lk5.c(this, x69Var)) {
                    super.invalidate();
                    x69Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!lk5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                v69Var.Q.invalidate();
                break;
        }
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                wm wmVar = this.e;
                ImageReceiver imageReceiver = wmVar != null ? wmVar.k : this.a;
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
                if (!lk5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!lk5.c(this)) {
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
                x69 x69Var = this.I.Q;
                if (!lk5.c(this, x69Var)) {
                    super.invalidate(rect);
                    x69Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
