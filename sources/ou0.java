// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ou0 extends f38 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou0(byte b, Context context, Object obj) {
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
                ru0 ru0Var = (ru0) obj;
                wc wcVar = ru0Var.d0;
                if (wcVar != null && !wcVar.isFocusable()) {
                    ru0Var.d0.setFocusable(true);
                    ru0Var.d0.setFocusableInTouchMode(true);
                    int J1 = ru0Var.e.J1(1);
                    if (J1 >= 0 && J1 < ru0Var.e.j3.H.size()) {
                        ru0Var.e.I0();
                        ru0Var.e.E0(J1);
                    }
                    ru0Var.d0.requestFocus();
                }
                break;
            default:
                yk1 yk1Var = (yk1) obj;
                t4f t4fVar = yk1Var.a1;
                wc wcVar2 = yk1Var.R0;
                if (wcVar2 != null && !wcVar2.isFocusable()) {
                    wcVar2.setFocusable(true);
                    wcVar2.setFocusableInTouchMode(true);
                    int J12 = t4fVar.J1(3);
                    if (J12 >= 0 && J12 < t4fVar.j3.H.size()) {
                        t4fVar.I0();
                        t4fVar.E0(J12);
                    }
                    wcVar2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
