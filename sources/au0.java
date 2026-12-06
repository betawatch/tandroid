// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class au0 extends x08 {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au0(byte b, Context context, Object obj) {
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
                eu0 eu0Var = (eu0) obj;
                bu0 bu0Var = eu0Var.a0;
                if (bu0Var != null && !bu0Var.isFocusable()) {
                    eu0Var.a0.setFocusable(true);
                    eu0Var.a0.setFocusableInTouchMode(true);
                    int H1 = eu0Var.e.H1(1);
                    if (H1 >= 0 && H1 < eu0Var.e.h3.E.size()) {
                        eu0Var.e.G0();
                        eu0Var.e.C0(H1);
                    }
                    eu0Var.a0.requestFocus();
                }
                break;
            default:
                pk1 pk1Var = (pk1) obj;
                mhc mhcVar = pk1Var.X0;
                bu0 bu0Var2 = pk1Var.O0;
                if (bu0Var2 != null && !bu0Var2.isFocusable()) {
                    bu0Var2.setFocusable(true);
                    bu0Var2.setFocusableInTouchMode(true);
                    int H12 = mhcVar.H1(3);
                    if (H12 >= 0 && H12 < mhcVar.h3.E.size()) {
                        mhcVar.G0();
                        mhcVar.C0(H12);
                    }
                    bu0Var2.requestFocus();
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
