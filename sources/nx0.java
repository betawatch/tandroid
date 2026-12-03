// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nx0 extends pw0 {
    public final /* synthetic */ byte U0;
    public final /* synthetic */ Object V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx0(Object obj, Context context, stb stbVar, int i, byte b) {
        super(i, stbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override // pw0
    public final void B(boolean z, String str) {
        switch (this.U0) {
            case 0:
                vx0 vx0Var = (vx0) this.V0;
                Paint paint = vx0Var.R;
                if (z) {
                    vx0Var.j();
                    vx0Var.Z0.a(vx0Var.o() ? vx0Var.x0.e : mhc.r(ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J))), str);
                    vx0Var.Z0.b(pl.B(paint.getColor()) <= 0.721f, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                    vx0Var.Y0 = str;
                }
                pw pwVar = vx0Var.Z0;
                vx0Var.X0 = z;
                pl.V3(pwVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // pw0
    public final void H(lw0 lw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                vx0 vx0Var = (vx0) obj;
                vx0Var.x.setWebView(lw0Var);
                vs0 vs0Var = vx0Var.D0;
                if (vs0Var != null) {
                    vs0Var.k = lw0Var;
                }
                vx0Var.o0.setWebView(lw0Var);
                vx0Var.K();
                break;
            default:
                ((s32) obj).U.setWebView(lw0Var);
                break;
        }
    }

    @Override // pw0
    public final void I(lw0 lw0Var) {
        switch (this.U0) {
            case 0:
                vx0 vx0Var = (vx0) this.V0;
                vs0 vs0Var = vx0Var.D0;
                if (vs0Var != null && vs0Var.k == lw0Var) {
                    vs0Var.k = null;
                    vs0Var.b();
                }
                vx0Var.o0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    s32 s32Var = (s32) this.V0;
                    if (!s32Var.c0) {
                        s32Var.c0 = true;
                        s32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
