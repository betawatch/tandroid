// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fy0 extends hx0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(Object obj, Context context, wie wieVar, int i, byte b) {
        super(i, wieVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // hx0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                ny0 ny0Var = (ny0) this.Y0;
                Paint paint = ny0Var.U;
                if (z) {
                    ny0Var.i();
                    ny0Var.c1.a(ny0Var.o() ? ny0Var.A0.e : n6f.r(gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M))), str);
                    ny0Var.c1.b(nm.B(paint.getColor()) <= 0.721f, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                    ny0Var.b1 = str;
                }
                lx lxVar = ny0Var.c1;
                ny0Var.a1 = z;
                nm.Y3(lxVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // hx0
    public final void H(cx0 cx0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                ny0 ny0Var = (ny0) obj;
                ny0Var.x.setWebView(cx0Var);
                qt0 qt0Var = ny0Var.G0;
                if (qt0Var != null) {
                    qt0Var.k = cx0Var;
                }
                ny0Var.r0.setWebView(cx0Var);
                ny0Var.K();
                break;
            default:
                ((p32) obj).a0.setWebView(cx0Var);
                break;
        }
    }

    @Override // hx0
    public final void I(cx0 cx0Var) {
        switch (this.X0) {
            case 0:
                ny0 ny0Var = (ny0) this.Y0;
                qt0 qt0Var = ny0Var.G0;
                if (qt0Var != null && qt0Var.k == cx0Var) {
                    qt0Var.k = null;
                    qt0Var.b();
                }
                ny0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    p32 p32Var = (p32) this.Y0;
                    if (!p32Var.f0) {
                        p32Var.f0 = true;
                        p32Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
