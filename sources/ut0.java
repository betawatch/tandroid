// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ut0 extends hz7 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ut0(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                yt0 yt0Var = (yt0) obj;
                vt0 vt0Var = yt0Var.a0;
                if (vt0Var != null && !vt0Var.isFocusable()) {
                    yt0Var.a0.setFocusable(true);
                    yt0Var.a0.setFocusableInTouchMode(true);
                    int H1 = yt0Var.e.H1(1);
                    if (H1 >= 0 && H1 < yt0Var.e.g3.E.size()) {
                        yt0Var.e.G0();
                        yt0Var.e.C0(H1);
                    }
                    yt0Var.a0.requestFocus();
                }
                break;
            default:
                jk1 jk1Var = (jk1) obj;
                pfc pfcVar = jk1Var.X0;
                vt0 vt0Var2 = jk1Var.O0;
                if (vt0Var2 != null && !vt0Var2.isFocusable()) {
                    vt0Var2.setFocusable(true);
                    vt0Var2.setFocusableInTouchMode(true);
                    int H12 = pfcVar.H1(3);
                    if (H12 >= 0 && H12 < pfcVar.g3.E.size()) {
                        pfcVar.G0();
                        pfcVar.C0(H12);
                    }
                    vt0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
