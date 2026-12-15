// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hd9 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ id9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd9(id9 id9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = id9Var;
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new gd9(this, (byte) 0);
            case 1:
                return new gd9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                id9 id9Var = this.I;
                hd9 hd9Var = id9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !id9Var.F) {
                    this.a.y().start();
                }
                if (id9Var.s && !id9Var.w && this.a.y() != null && this.a.y().w() && hd9Var.a.y() != null && hd9Var.a.y().q()) {
                    id9Var.w = true;
                    hd9Var.a.y().J(0, false, true);
                    hd9Var.setVisibility(0);
                    Runnable runnable = id9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new j49(this, (byte) 9));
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
        id9 id9Var = this.I;
        switch (b) {
            case 0:
                kd9 kd9Var = id9Var.Q;
                if (!bp5.c(this, kd9Var)) {
                    super.invalidate();
                    kd9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!bp5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                id9Var.Q.invalidate();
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
                if (!bp5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!bp5.c(this)) {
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
                kd9 kd9Var = this.I.Q;
                if (!bp5.c(this, kd9Var)) {
                    super.invalidate(rect);
                    kd9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
