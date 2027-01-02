// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class au0 extends wx7 {
    public final /* synthetic */ byte P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au0(byte b, Context context, Object obj) {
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
                du0 du0Var = (du0) obj;
                yc ycVar = du0Var.d0;
                if (ycVar != null && !ycVar.isFocusable()) {
                    du0Var.d0.setFocusable(true);
                    du0Var.d0.setFocusableInTouchMode(true);
                    int J1 = du0Var.e.J1(1);
                    if (J1 >= 0 && J1 < du0Var.e.j3.H.size()) {
                        du0Var.e.I0();
                        du0Var.e.E0(J1);
                    }
                    du0Var.d0.requestFocus();
                }
                break;
            default:
                zj1 zj1Var = (zj1) obj;
                ogf ogfVar = zj1Var.a1;
                yc ycVar2 = zj1Var.R0;
                if (ycVar2 != null && !ycVar2.isFocusable()) {
                    ycVar2.setFocusable(true);
                    ycVar2.setFocusableInTouchMode(true);
                    int J12 = ogfVar.J1(3);
                    if (J12 >= 0 && J12 < ogfVar.j3.H.size()) {
                        ogfVar.I0();
                        ogfVar.E0(J12);
                    }
                    ycVar2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
