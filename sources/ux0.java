// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ux0 extends ww0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux0(Object obj, Context context, wue wueVar, int i, byte b) {
        super(i, wueVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // ww0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                cy0 cy0Var = (cy0) this.Y0;
                Paint paint = cy0Var.U;
                if (z) {
                    cy0Var.j();
                    cy0Var.c1.a(cy0Var.o() ? cy0Var.A0.e : iif.r(gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M))), str);
                    cy0Var.c1.b(pm.B(paint.getColor()) <= 0.721f, false);
                    cy0Var.c1.setBackgroundColor(paint.getColor());
                    cy0Var.b1 = str;
                }
                hx hxVar = cy0Var.c1;
                cy0Var.a1 = z;
                pm.Y3(hxVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // ww0
    public final void H(sw0 sw0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                cy0Var.x.setWebView(sw0Var);
                ft0 ft0Var = cy0Var.G0;
                if (ft0Var != null) {
                    ft0Var.k = sw0Var;
                }
                cy0Var.r0.setWebView(sw0Var);
                cy0Var.K();
                break;
            default:
                ((m22) obj).a0.setWebView(sw0Var);
                break;
        }
    }

    @Override // ww0
    public final void I(sw0 sw0Var) {
        switch (this.X0) {
            case 0:
                cy0 cy0Var = (cy0) this.Y0;
                ft0 ft0Var = cy0Var.G0;
                if (ft0Var != null && ft0Var.k == sw0Var) {
                    ft0Var.k = null;
                    ft0Var.b();
                }
                cy0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    m22 m22Var = (m22) this.Y0;
                    if (!m22Var.f0) {
                        m22Var.f0 = true;
                        m22Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
