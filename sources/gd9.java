// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gd9 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ hd9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd9(hd9 hd9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = hd9Var;
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new fd9(this, (byte) 0);
            case 1:
                return new fd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                hd9 hd9Var = this.I;
                gd9 gd9Var = hd9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !hd9Var.F) {
                    this.a.y().start();
                }
                if (hd9Var.s && !hd9Var.w && this.a.y() != null && this.a.y().w() && gd9Var.a.y() != null && gd9Var.a.y().q()) {
                    hd9Var.w = true;
                    gd9Var.a.y().J(0, false, true);
                    gd9Var.setVisibility(0);
                    Runnable runnable = hd9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new i49(this, (byte) 9));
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
        hd9 hd9Var = this.I;
        switch (b) {
            case 0:
                jd9 jd9Var = hd9Var.Q;
                if (!ap5.c(this, jd9Var)) {
                    super.invalidate();
                    jd9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!ap5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                hd9Var.Q.invalidate();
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
                if (!ap5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!ap5.c(this)) {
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
                jd9 jd9Var = this.I.Q;
                if (!ap5.c(this, jd9Var)) {
                    super.invalidate(rect);
                    jd9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
