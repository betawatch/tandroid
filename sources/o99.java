// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o99 extends af0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ p99 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o99(p99 p99Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = p99Var;
    }

    @Override // af0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new n99(this, (byte) 0);
            case 1:
                return new n99(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                p99 p99Var = this.I;
                o99 o99Var = p99Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !p99Var.F) {
                    this.a.y().start();
                }
                if (p99Var.s && !p99Var.w && this.a.y() != null && this.a.y().v() && o99Var.a.y() != null && o99Var.a.y().p()) {
                    p99Var.w = true;
                    o99Var.a.y().I(0, false, true);
                    o99Var.setVisibility(0);
                    Runnable runnable = p99Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ol.d3(new rj8(this, (byte) 29));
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
        p99 p99Var = this.I;
        switch (b) {
            case 0:
                r99 r99Var = p99Var.Q;
                if (!mm5.c(this, r99Var)) {
                    super.invalidate();
                    r99Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!mm5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                p99Var.Q.invalidate();
                break;
        }
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                dm dmVar = this.e;
                ImageReceiver imageReceiver = dmVar != null ? dmVar.k : this.a;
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
                if (!mm5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!mm5.c(this)) {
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
                r99 r99Var = this.I.Q;
                if (!mm5.c(this, r99Var)) {
                    super.invalidate(rect);
                    r99Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
