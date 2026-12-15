// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jd9 extends mf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ kd9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd9(kd9 kd9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = kd9Var;
    }

    @Override // mf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 0:
                return new id9(this, (byte) 0);
            case 1:
                return new id9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                kd9 kd9Var = this.I;
                jd9 jd9Var = kd9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !kd9Var.F) {
                    this.a.y().start();
                }
                if (kd9Var.s && !kd9Var.w && this.a.y() != null && this.a.y().w() && jd9Var.a.y() != null && jd9Var.a.y().q()) {
                    kd9Var.w = true;
                    jd9Var.a.y().J(0, false, true);
                    jd9Var.setVisibility(0);
                    Runnable runnable = kd9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.f3(new j49(this, (byte) 10));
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
        kd9 kd9Var = this.I;
        switch (b) {
            case 0:
                md9 md9Var = kd9Var.Q;
                if (!dp5.c(this, md9Var)) {
                    super.invalidate();
                    md9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!dp5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                kd9Var.Q.invalidate();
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
                if (!dp5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!dp5.c(this)) {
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
                md9 md9Var = this.I.Q;
                if (!dp5.c(this, md9Var)) {
                    super.invalidate(rect);
                    md9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
