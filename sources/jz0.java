// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jz0 extends ly0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz0(Object obj, Context context, z6c z6cVar, int i, byte b) {
        super(i, z6cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // ly0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                rz0 rz0Var = (rz0) this.Y0;
                Paint paint = rz0Var.U;
                if (z) {
                    rz0Var.j();
                    rz0Var.c1.a(rz0Var.o() ? rz0Var.A0.e : lvc.r(cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M))), str);
                    rz0Var.c1.b(cn.B(paint.getColor()) <= 0.721f, false);
                    rz0Var.c1.setBackgroundColor(paint.getColor());
                    rz0Var.b1 = str;
                }
                cy cyVar = rz0Var.c1;
                rz0Var.a1 = z;
                cn.X3(cyVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // ly0
    public final void H(gy0 gy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) obj;
                rz0Var.x.setWebView(gy0Var);
                su0 su0Var = rz0Var.G0;
                if (su0Var != null) {
                    su0Var.k = gy0Var;
                }
                rz0Var.r0.setWebView(gy0Var);
                rz0Var.K();
                break;
            default:
                ((s52) obj).a0.setWebView(gy0Var);
                break;
        }
    }

    @Override // ly0
    public final void I(gy0 gy0Var) {
        switch (this.X0) {
            case 0:
                rz0 rz0Var = (rz0) this.Y0;
                su0 su0Var = rz0Var.G0;
                if (su0Var != null && su0Var.k == gy0Var) {
                    su0Var.k = null;
                    su0Var.b();
                }
                rz0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    s52 s52Var = (s52) this.Y0;
                    if (!s52Var.f0) {
                        s52Var.f0 = true;
                        s52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
