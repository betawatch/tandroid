// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ly0 extends nx0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ly0(Object obj, Context context, f6c f6cVar, int i, byte b) {
        super(i, f6cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // nx0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                ty0 ty0Var = (ty0) this.Y0;
                Paint paint = ty0Var.U;
                if (z) {
                    ty0Var.j();
                    ty0Var.c1.a(ty0Var.o() ? ty0Var.A0.e : muc.r(ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M))), str);
                    ty0Var.c1.b(cm.B(paint.getColor()) <= 0.721f, false);
                    ty0Var.c1.setBackgroundColor(paint.getColor());
                    ty0Var.b1 = str;
                }
                bx bxVar = ty0Var.c1;
                ty0Var.a1 = z;
                cm.W3(bxVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // nx0
    public final void H(ix0 ix0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                ty0 ty0Var = (ty0) obj;
                ty0Var.x.setWebView(ix0Var);
                tt0 tt0Var = ty0Var.G0;
                if (tt0Var != null) {
                    tt0Var.k = ix0Var;
                }
                ty0Var.r0.setWebView(ix0Var);
                ty0Var.K();
                break;
            default:
                ((x42) obj).a0.setWebView(ix0Var);
                break;
        }
    }

    @Override // nx0
    public final void I(ix0 ix0Var) {
        switch (this.X0) {
            case 0:
                ty0 ty0Var = (ty0) this.Y0;
                tt0 tt0Var = ty0Var.G0;
                if (tt0Var != null && tt0Var.k == ix0Var) {
                    tt0Var.k = null;
                    tt0Var.b();
                }
                ty0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    x42 x42Var = (x42) this.Y0;
                    if (!x42Var.f0) {
                        x42Var.f0 = true;
                        x42Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
