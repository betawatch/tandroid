// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mx0 extends ow0 {
    public final /* synthetic */ byte U0;
    public final /* synthetic */ Object V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx0(Object obj, Context context, stb stbVar, int i, byte b) {
        super(i, stbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override // ow0
    public final void B(boolean z, String str) {
        switch (this.U0) {
            case 0:
                ux0 ux0Var = (ux0) this.V0;
                Paint paint = ux0Var.R;
                if (z) {
                    ux0Var.j();
                    ux0Var.Z0.a(ux0Var.o() ? ux0Var.x0.e : mhc.r(zg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J))), str);
                    ux0Var.Z0.b(ol.B(paint.getColor()) <= 0.721f, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                    ux0Var.Y0 = str;
                }
                ow owVar = ux0Var.Z0;
                ux0Var.X0 = z;
                ol.U3(owVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // ow0
    public final void H(kw0 kw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                ux0 ux0Var = (ux0) obj;
                ux0Var.x.setWebView(kw0Var);
                us0 us0Var = ux0Var.D0;
                if (us0Var != null) {
                    us0Var.k = kw0Var;
                }
                ux0Var.o0.setWebView(kw0Var);
                ux0Var.K();
                break;
            default:
                ((r32) obj).U.setWebView(kw0Var);
                break;
        }
    }

    @Override // ow0
    public final void I(kw0 kw0Var) {
        switch (this.U0) {
            case 0:
                ux0 ux0Var = (ux0) this.V0;
                us0 us0Var = ux0Var.D0;
                if (us0Var != null && us0Var.k == kw0Var) {
                    us0Var.k = null;
                    us0Var.b();
                }
                ux0Var.o0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    r32 r32Var = (r32) this.V0;
                    if (!r32Var.c0) {
                        r32Var.c0 = true;
                        r32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
