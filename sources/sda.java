// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sda extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;
    public final /* synthetic */ io3 c;

    public /* synthetic */ sda(io3 io3Var, bp3 bp3Var, byte b) {
        this.a = b;
        this.c = io3Var;
        this.b = bp3Var;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cm.w1(bp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    cm.w1(bp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    cm.w1(bp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    cm.w1(bp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ko3 ko3Var;
        int i3;
        bn9 bn9Var;
        byte b = this.a;
        io3 io3Var = this.c;
        switch (b) {
            case 0:
                io3Var.u0.W();
                io3Var.T();
                break;
            case 1:
                io3Var.B0.X();
                io3Var.T();
                break;
            case 2:
                wda wdaVar = io3Var.h0;
                ug6 ug6Var = io3Var.i0;
                int K0 = ug6Var.K0();
                int M0 = ug6Var.M0();
                int abs = Math.abs(ug6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((wdaVar.Y.a() != 0 && !wdaVar.b0) || !wdaVar.a0) && (M0 == b2 - 1 || ((ko3Var = wdaVar.Y) != null && ko3Var.a() != 0 && (i3 = wdaVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    wdaVar.P();
                }
                io3Var.T();
                break;
            default:
                yda ydaVar = io3Var.p0;
                if (ydaVar.e0 && !ydaVar.c0 && !TextUtils.isEmpty(ydaVar.h0) && (bn9Var = ydaVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < bn9Var.getChildCount()) {
                            if (!(bn9Var.getChildAt(i4) instanceof js4)) {
                                i4++;
                            } else if (ydaVar.e0 && !ydaVar.c0 && !TextUtils.isEmpty(ydaVar.h0)) {
                                ydaVar.W(true);
                            }
                        }
                    }
                }
                io3Var.T();
                break;
        }
    }
}
