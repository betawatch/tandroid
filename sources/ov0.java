// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ov0 extends y98 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov0(byte b, Context context, Object obj) {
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
                rv0 rv0Var = (rv0) obj;
                ad adVar = rv0Var.d0;
                if (adVar != null && !adVar.isFocusable()) {
                    rv0Var.d0.setFocusable(true);
                    rv0Var.d0.setFocusableInTouchMode(true);
                    int J1 = rv0Var.e.J1(1);
                    if (J1 >= 0 && J1 < rv0Var.e.j3.H.size()) {
                        rv0Var.e.I0();
                        rv0Var.e.E0(J1);
                    }
                    rv0Var.d0.requestFocus();
                }
                break;
            default:
                im1 im1Var = (im1) obj;
                qce qceVar = im1Var.a1;
                ad adVar2 = im1Var.R0;
                if (adVar2 != null && !adVar2.isFocusable()) {
                    adVar2.setFocusable(true);
                    adVar2.setFocusableInTouchMode(true);
                    int J12 = qceVar.J1(3);
                    if (J12 >= 0 && J12 < qceVar.j3.H.size()) {
                        qceVar.I0();
                        qceVar.E0(J12);
                    }
                    adVar2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
