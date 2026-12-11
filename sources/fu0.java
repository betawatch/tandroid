// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fu0 extends r18 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu0(byte b, Context context, Object obj) {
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
                ju0 ju0Var = (ju0) obj;
                gu0 gu0Var = ju0Var.a0;
                if (gu0Var != null && !gu0Var.isFocusable()) {
                    ju0Var.a0.setFocusable(true);
                    ju0Var.a0.setFocusableInTouchMode(true);
                    int H1 = ju0Var.e.H1(1);
                    if (H1 >= 0 && H1 < ju0Var.e.h3.E.size()) {
                        ju0Var.e.G0();
                        ju0Var.e.C0(H1);
                    }
                    ju0Var.a0.requestFocus();
                }
                break;
            default:
                sk1 sk1Var = (sk1) obj;
                whc whcVar = sk1Var.X0;
                gu0 gu0Var2 = sk1Var.O0;
                if (gu0Var2 != null && !gu0Var2.isFocusable()) {
                    gu0Var2.setFocusable(true);
                    gu0Var2.setFocusableInTouchMode(true);
                    int H12 = whcVar.H1(3);
                    if (H12 >= 0 && H12 < whcVar.h3.E.size()) {
                        whcVar.G0();
                        whcVar.C0(H12);
                    }
                    gu0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
