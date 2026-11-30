// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n69 extends de0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ o69 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n69(o69 o69Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = o69Var;
    }

    @Override // de0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new m69(this, (byte) 0);
            case 1:
                return new m69(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                o69 o69Var = this.I;
                n69 n69Var = o69Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !o69Var.F) {
                    this.a.y().start();
                }
                if (o69Var.s && !o69Var.w && this.a.y() != null && this.a.y().v() && n69Var.a.y() != null && n69Var.a.y().p()) {
                    o69Var.w = true;
                    n69Var.a.y().I(0, false, true);
                    n69Var.setVisibility(0);
                    Runnable runnable = o69Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.d3(new om8(this, (byte) 26));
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
        o69 o69Var = this.I;
        switch (b) {
            case 0:
                q69 q69Var = o69Var.Q;
                if (!qj5.c(this, q69Var)) {
                    super.invalidate();
                    q69Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!qj5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                o69Var.Q.invalidate();
                break;
        }
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                vl vlVar = this.e;
                ImageReceiver imageReceiver = vlVar != null ? vlVar.k : this.a;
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
                if (!qj5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!qj5.c(this)) {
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
                q69 q69Var = this.I.Q;
                if (!qj5.c(this, q69Var)) {
                    super.invalidate(rect);
                    q69Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
