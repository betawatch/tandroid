// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kz0 extends my0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kz0(Object obj, Context context, h8c h8cVar, int i, byte b) {
        super(i, h8cVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // my0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                sz0 sz0Var = (sz0) this.Y0;
                Paint paint = sz0Var.U;
                if (z) {
                    sz0Var.j();
                    sz0Var.c1.a(sz0Var.o() ? sz0Var.A0.e : uwc.r(pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M))), str);
                    sz0Var.c1.b(cn.B(paint.getColor()) <= 0.721f, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                    sz0Var.b1 = str;
                }
                cy cyVar = sz0Var.c1;
                sz0Var.a1 = z;
                cn.X3(cyVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // my0
    public final void H(hy0 hy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) obj;
                sz0Var.x.setWebView(hy0Var);
                tu0 tu0Var = sz0Var.G0;
                if (tu0Var != null) {
                    tu0Var.k = hy0Var;
                }
                sz0Var.r0.setWebView(hy0Var);
                sz0Var.K();
                break;
            default:
                ((u52) obj).a0.setWebView(hy0Var);
                break;
        }
    }

    @Override // my0
    public final void I(hy0 hy0Var) {
        switch (this.X0) {
            case 0:
                sz0 sz0Var = (sz0) this.Y0;
                tu0 tu0Var = sz0Var.G0;
                if (tu0Var != null && tu0Var.k == hy0Var) {
                    tu0Var.k = null;
                    tu0Var.b();
                }
                sz0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    u52 u52Var = (u52) this.Y0;
                    if (!u52Var.f0) {
                        u52Var.f0 = true;
                        u52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
