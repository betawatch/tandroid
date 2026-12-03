// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p99 extends bf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ q99 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p99(q99 q99Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = q99Var;
    }

    @Override // bf0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new o99(this, (byte) 0);
            case 1:
                return new o99(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                q99 q99Var = this.I;
                p99 p99Var = q99Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !q99Var.F) {
                    this.a.y().start();
                }
                if (q99Var.s && !q99Var.w && this.a.y() != null && this.a.y().w() && p99Var.a.y() != null && p99Var.a.y().q()) {
                    q99Var.w = true;
                    byte b = 0;
                    p99Var.a.y().J(0, false, true);
                    p99Var.setVisibility(0);
                    Runnable runnable = q99Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.e3(new n99(this, b));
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
        q99 q99Var = this.I;
        switch (b) {
            case 0:
                s99 s99Var = q99Var.Q;
                if (!nm5.c(this, s99Var)) {
                    super.invalidate();
                    s99Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!nm5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                q99Var.Q.invalidate();
                break;
        }
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                em emVar = this.e;
                ImageReceiver imageReceiver = emVar != null ? emVar.k : this.a;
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
                if (!nm5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!nm5.c(this)) {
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
                s99 s99Var = this.I.Q;
                if (!nm5.c(this, s99Var)) {
                    super.invalidate(rect);
                    s99Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
