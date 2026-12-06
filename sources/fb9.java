// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fb9 extends gf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ gb9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fb9(gb9 gb9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = gb9Var;
    }

    @Override // gf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new eb9(this, (byte) 0);
            case 1:
                return new eb9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                gb9 gb9Var = this.I;
                fb9 fb9Var = gb9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !gb9Var.F) {
                    this.a.y().start();
                }
                if (gb9Var.s && !gb9Var.w && this.a.y() != null && this.a.y().w() && fb9Var.a.y() != null && fb9Var.a.y().q()) {
                    gb9Var.w = true;
                    fb9Var.a.y().J(0, false, true);
                    fb9Var.setVisibility(0);
                    Runnable runnable = gb9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ul.e3(new u79(this, (byte) 4));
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
        gb9 gb9Var = this.I;
        switch (b) {
            case 0:
                ib9 ib9Var = gb9Var.Q;
                if (!an5.c(this, ib9Var)) {
                    super.invalidate();
                    ib9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!an5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                gb9Var.Q.invalidate();
                break;
        }
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                jm jmVar = this.e;
                ImageReceiver imageReceiver = jmVar != null ? jmVar.k : this.a;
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
                if (!an5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!an5.c(this)) {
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
                ib9 ib9Var = this.I.Q;
                if (!an5.c(this, ib9Var)) {
                    super.invalidate(rect);
                    ib9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
