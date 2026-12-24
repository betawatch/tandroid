// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ef9 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ ff9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ef9(ff9 ff9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = ff9Var;
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new df9(this, (byte) 0);
            case 1:
                return new df9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                ff9 ff9Var = this.I;
                ef9 ef9Var = ff9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !ff9Var.F) {
                    this.a.x().start();
                }
                if (ff9Var.s && !ff9Var.w && this.a.x() != null && this.a.x().w() && ef9Var.a.x() != null && ef9Var.a.x().q()) {
                    ff9Var.w = true;
                    ef9Var.a.x().J(0, false, true);
                    ef9Var.setVisibility(0);
                    Runnable runnable = ff9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.g3(new j69(this, (byte) 8));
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
        ff9 ff9Var = this.I;
        switch (b) {
            case 0:
                hf9 hf9Var = ff9Var.Q;
                if (!op5.c(this, hf9Var)) {
                    super.invalidate();
                    hf9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!op5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                ff9Var.Q.invalidate();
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
        switch (this.H) {
            case 0:
                if (!op5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!op5.c(this)) {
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
                hf9 hf9Var = this.I.Q;
                if (!op5.c(this, hf9Var)) {
                    super.invalidate(rect);
                    hf9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
