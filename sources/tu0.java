// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tu0 extends l98 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu0(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 0:
                xu0 xu0Var = (xu0) obj;
                uu0 uu0Var = xu0Var.d0;
                if (uu0Var != null && !uu0Var.isFocusable()) {
                    xu0Var.d0.setFocusable(true);
                    xu0Var.d0.setFocusableInTouchMode(true);
                    int H1 = xu0Var.e.H1(1);
                    if (H1 >= 0 && H1 < xu0Var.e.k3.H.size()) {
                        xu0Var.e.I0();
                        xu0Var.e.E0(H1);
                    }
                    xu0Var.d0.requestFocus();
                }
                break;
            default:
                rl1 rl1Var = (rl1) obj;
                qsc qscVar = rl1Var.a1;
                uu0 uu0Var2 = rl1Var.R0;
                if (uu0Var2 != null && !uu0Var2.isFocusable()) {
                    uu0Var2.setFocusable(true);
                    uu0Var2.setFocusableInTouchMode(true);
                    int H12 = qscVar.H1(3);
                    if (H12 >= 0 && H12 < qscVar.k3.H.size()) {
                        qscVar.I0();
                        qscVar.E0(H12);
                    }
                    uu0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
