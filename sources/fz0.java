// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fz0 extends hy0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fz0(Object obj, Context context, bqd bqdVar, int i, byte b) {
        super(i, bqdVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // hy0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                nz0 nz0Var = (nz0) this.Y0;
                Paint paint = nz0Var.U;
                if (z) {
                    nz0Var.j();
                    nz0Var.c1.a(nz0Var.o() ? nz0Var.A0.e : nee.r(wp7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M))), str);
                    nz0Var.c1.b(an.B(paint.getColor()) <= 0.721f, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                    nz0Var.b1 = str;
                }
                zx zxVar = nz0Var.c1;
                nz0Var.a1 = z;
                an.Y3(zxVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // hy0
    public final void H(cy0 cy0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                nz0 nz0Var = (nz0) obj;
                nz0Var.x.setWebView(cy0Var);
                ou0 ou0Var = nz0Var.G0;
                if (ou0Var != null) {
                    ou0Var.k = cy0Var;
                }
                nz0Var.r0.setWebView(cy0Var);
                nz0Var.K();
                break;
            default:
                ((m52) obj).a0.setWebView(cy0Var);
                break;
        }
    }

    @Override // hy0
    public final void I(cy0 cy0Var) {
        switch (this.X0) {
            case 0:
                nz0 nz0Var = (nz0) this.Y0;
                ou0 ou0Var = nz0Var.G0;
                if (ou0Var != null && ou0Var.k == cy0Var) {
                    ou0Var.k = null;
                    ou0Var.b();
                }
                nz0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    m52 m52Var = (m52) this.Y0;
                    if (!m52Var.f0) {
                        m52Var.f0 = true;
                        m52Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
