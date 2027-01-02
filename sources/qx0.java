// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qx0 extends sw0 {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ Object Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx0(Object obj, Context context, ave aveVar, int i, byte b) {
        super(i, aveVar, context, true);
        this.X0 = b;
        this.Y0 = obj;
    }

    @Override // sw0
    public final void B(boolean z, String str) {
        switch (this.X0) {
            case 0:
                xx0 xx0Var = (xx0) this.Y0;
                Paint paint = xx0Var.U;
                if (z) {
                    xx0Var.j();
                    xx0Var.c1.a(xx0Var.o() ? xx0Var.A0.e : hif.r(rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M))), str);
                    xx0Var.c1.b(pm.B(paint.getColor()) <= 0.721f, false);
                    xx0Var.c1.setBackgroundColor(paint.getColor());
                    xx0Var.b1 = str;
                }
                hx hxVar = xx0Var.c1;
                xx0Var.a1 = z;
                pm.Y3(hxVar, z, 1.0f, true, false);
                invalidate();
                break;
        }
    }

    @Override // sw0
    public final void H(ow0 ow0Var) {
        byte b = this.X0;
        Object obj = this.Y0;
        switch (b) {
            case 0:
                xx0 xx0Var = (xx0) obj;
                xx0Var.x.setWebView(ow0Var);
                ct0 ct0Var = xx0Var.G0;
                if (ct0Var != null) {
                    ct0Var.k = ow0Var;
                }
                xx0Var.r0.setWebView(ow0Var);
                xx0Var.K();
                break;
            default:
                ((z12) obj).a0.setWebView(ow0Var);
                break;
        }
    }

    @Override // sw0
    public final void I(ow0 ow0Var) {
        switch (this.X0) {
            case 0:
                xx0 xx0Var = (xx0) this.Y0;
                ct0 ct0Var = xx0Var.G0;
                if (ct0Var != null && ct0Var.k == ow0Var) {
                    ct0Var.k = null;
                    ct0Var.b();
                }
                xx0Var.r0.setWebView(null);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.X0) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    z12 z12Var = (z12) this.Y0;
                    if (!z12Var.f0) {
                        z12Var.f0 = true;
                        z12Var.M.O();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
