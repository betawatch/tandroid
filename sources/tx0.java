// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tx0 extends vw0 {
    public final /* synthetic */ byte U0;
    public final /* synthetic */ Object V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx0(Object obj, Context context, k0c k0cVar, int i, byte b) {
        super(i, k0cVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override // vw0
    public final void B(boolean z, String str) {
        switch (this.U0) {
            case 0:
                by0 by0Var = (by0) this.V0;
                Paint paint = by0Var.R;
                if (z) {
                    by0Var.j();
                    by0Var.Z0.a(by0Var.o() ? by0Var.x0.e : moc.r(pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J))), str);
                    by0Var.Z0.b(bm.B(paint.getColor()) <= 0.721f, false);
                    by0Var.Z0.setBackgroundColor(paint.getColor());
                    by0Var.Y0 = str;
                }
                zw zwVar = by0Var.Z0;
                by0Var.X0 = z;
                bm.X3(zwVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // vw0
    public final void H(qw0 qw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                by0 by0Var = (by0) obj;
                by0Var.x.setWebView(qw0Var);
                bt0 bt0Var = by0Var.D0;
                if (bt0Var != null) {
                    bt0Var.k = qw0Var;
                }
                by0Var.o0.setWebView(qw0Var);
                by0Var.K();
                break;
            default:
                ((p32) obj).U.setWebView(qw0Var);
                break;
        }
    }

    @Override // vw0
    public final void I(qw0 qw0Var) {
        switch (this.U0) {
            case 0:
                by0 by0Var = (by0) this.V0;
                bt0 bt0Var = by0Var.D0;
                if (bt0Var != null && bt0Var.k == qw0Var) {
                    bt0Var.k = null;
                    bt0Var.b();
                }
                by0Var.o0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    p32 p32Var = (p32) this.V0;
                    if (!p32Var.c0) {
                        p32Var.c0 = true;
                        p32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
