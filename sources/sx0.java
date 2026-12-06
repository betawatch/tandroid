// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sx0 extends uw0 {
    public final /* synthetic */ byte U0;
    public final /* synthetic */ Object V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx0(Object obj, Context context, nvb nvbVar, int i, byte b) {
        super(i, nvbVar, context, true);
        this.U0 = b;
        this.V0 = obj;
    }

    @Override // uw0
    public final void B(boolean z, String str) {
        switch (this.U0) {
            case 0:
                ay0 ay0Var = (ay0) this.V0;
                Paint paint = ay0Var.R;
                if (z) {
                    ay0Var.j();
                    ay0Var.Z0.a(ay0Var.o() ? ay0Var.x0.e : ijc.r(qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J))), str);
                    ay0Var.Z0.b(ul.B(paint.getColor()) <= 0.721f, false);
                    ay0Var.Z0.setBackgroundColor(paint.getColor());
                    ay0Var.Y0 = str;
                }
                uw uwVar = ay0Var.Z0;
                ay0Var.X0 = z;
                ul.V3(uwVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // uw0
    public final void H(qw0 qw0Var) {
        byte b = this.U0;
        Object obj = this.V0;
        switch (b) {
            case 0:
                ay0 ay0Var = (ay0) obj;
                ay0Var.x.setWebView(qw0Var);
                at0 at0Var = ay0Var.D0;
                if (at0Var != null) {
                    at0Var.k = qw0Var;
                }
                ay0Var.o0.setWebView(qw0Var);
                ay0Var.K();
                break;
            default:
                ((w32) obj).U.setWebView(qw0Var);
                break;
        }
    }

    @Override // uw0
    public final void I(qw0 qw0Var) {
        switch (this.U0) {
            case 0:
                ay0 ay0Var = (ay0) this.V0;
                at0 at0Var = ay0Var.D0;
                if (at0Var != null && at0Var.k == qw0Var) {
                    at0Var.k = null;
                    at0Var.b();
                }
                ay0Var.o0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.U0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    w32 w32Var = (w32) this.V0;
                    if (!w32Var.c0) {
                        w32Var.c0 = true;
                        w32Var.J.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
