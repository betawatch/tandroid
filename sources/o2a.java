// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o2a extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;
    public final /* synthetic */ zk3 c;

    public /* synthetic */ o2a(zk3 zk3Var, sl3 sl3Var, byte b) {
        this.a = b;
        this.c = zk3Var;
        this.b = sl3Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bl3 bl3Var;
        int i3;
        mc9 mc9Var;
        byte b = this.a;
        zk3 zk3Var = this.c;
        switch (b) {
            case 0:
                zk3Var.r0.W();
                zk3Var.S();
                break;
            case 1:
                zk3Var.y0.X();
                zk3Var.S();
                break;
            case 2:
                s2a s2aVar = zk3Var.e0;
                w86 w86Var = zk3Var.f0;
                int K0 = w86Var.K0();
                int M0 = w86Var.M0();
                int abs = Math.abs(w86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((s2aVar.V.a() != 0 && !s2aVar.Y) || !s2aVar.X) && (M0 == b2 - 1 || ((bl3Var = s2aVar.V) != null && bl3Var.a() != 0 && (i3 = s2aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    s2aVar.P();
                }
                zk3Var.S();
                break;
            default:
                u2a u2aVar = zk3Var.m0;
                if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0) && (mc9Var = u2aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < mc9Var.getChildCount()) {
                            if (!(mc9Var.getChildAt(i4) instanceof mn4)) {
                                i4++;
                            } else if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0)) {
                                u2aVar.W(true);
                            }
                        }
                    }
                }
                zk3Var.S();
                break;
        }
    }
}
