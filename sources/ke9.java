// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ke9 extends cg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ le9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ke9(le9 le9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = le9Var;
    }

    @Override // cg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new je9(this, (byte) 0);
            case 1:
                return new je9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                le9 le9Var = this.L;
                ke9 ke9Var = le9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !le9Var.I) {
                    this.a.x().start();
                }
                if (le9Var.s && !le9Var.w && this.a.x() != null && this.a.x().w() && ke9Var.a.x() != null && ke9Var.a.x().q()) {
                    le9Var.w = true;
                    ke9Var.a.x().J(0, false, true);
                    ke9Var.setVisibility(0);
                    Runnable runnable = le9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.h3(new gz8(this, (byte) 20));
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
        le9 le9Var = this.L;
        switch (b) {
            case 0:
                ne9 ne9Var = le9Var.T;
                if (!gp5.c(this, ne9Var)) {
                    super.invalidate();
                    ne9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!gp5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                le9Var.T.invalidate();
                break;
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                cn cnVar = this.e;
                ImageReceiver imageReceiver = cnVar != null ? cnVar.k : this.a;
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
                if (!gp5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!gp5.c(this)) {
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
                ne9 ne9Var = this.L.T;
                if (!gp5.c(this, ne9Var)) {
                    super.invalidate(rect);
                    ne9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
