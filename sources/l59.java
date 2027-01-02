// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l59 extends vf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ m59 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l59(m59 m59Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = m59Var;
    }

    @Override // vf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new k59(this, (byte) 0);
            case 1:
                return new k59(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                m59 m59Var = this.L;
                l59 l59Var = m59Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !m59Var.I) {
                    this.a.x().start();
                }
                if (m59Var.s && !m59Var.w && this.a.x() != null && this.a.x().w() && l59Var.a.x() != null && l59Var.a.x().q()) {
                    m59Var.w = true;
                    l59Var.a.x().J(0, false, true);
                    l59Var.setVisibility(0);
                    Runnable runnable = m59Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pm.h3(new xs8(this, (byte) 16));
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
        m59 m59Var = this.L;
        switch (b) {
            case 0:
                o59 o59Var = m59Var.T;
                if (!ek5.c(this, o59Var)) {
                    super.invalidate();
                    o59Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!ek5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                m59Var.T.invalidate();
                break;
        }
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                en enVar = this.e;
                ImageReceiver imageReceiver = enVar != null ? enVar.k : this.a;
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
                if (!ek5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!ek5.c(this)) {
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
                o59 o59Var = this.L.T;
                if (!ek5.c(this, o59Var)) {
                    super.invalidate(rect);
                    o59Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
