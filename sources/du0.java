// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class du0 extends m08 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du0(byte b, Context context, Object obj) {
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
                gu0 gu0Var = (gu0) obj;
                yc ycVar = gu0Var.d0;
                if (ycVar != null && !ycVar.isFocusable()) {
                    gu0Var.d0.setFocusable(true);
                    gu0Var.d0.setFocusableInTouchMode(true);
                    int J1 = gu0Var.e.J1(1);
                    if (J1 >= 0 && J1 < gu0Var.e.j3.H.size()) {
                        gu0Var.e.I0();
                        gu0Var.e.E0(J1);
                    }
                    gu0Var.d0.requestFocus();
                }
                break;
            default:
                gk1 gk1Var = (gk1) obj;
                pgf pgfVar = gk1Var.a1;
                yc ycVar2 = gk1Var.R0;
                if (ycVar2 != null && !ycVar2.isFocusable()) {
                    ycVar2.setFocusable(true);
                    ycVar2.setFocusableInTouchMode(true);
                    int J12 = pgfVar.J1(3);
                    if (J12 >= 0 && J12 < pgfVar.j3.H.size()) {
                        pgfVar.I0();
                        pgfVar.E0(J12);
                    }
                    ycVar2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
