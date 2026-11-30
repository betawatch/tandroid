// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oz9 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ kj3 c;

    public /* synthetic */ oz9(kj3 kj3Var, dk3 dk3Var, byte b) {
        this.a = b;
        this.c = kj3Var;
        this.b = dk3Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    gl.u1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    gl.u1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gl.u1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mj3 mj3Var;
        int i3;
        l99 l99Var;
        byte b = this.a;
        kj3 kj3Var = this.c;
        switch (b) {
            case 0:
                kj3Var.r0.W();
                kj3Var.U();
                break;
            case 1:
                kj3Var.y0.X();
                kj3Var.U();
                break;
            case 2:
                sz9 sz9Var = kj3Var.e0;
                a66 a66Var = kj3Var.f0;
                int K0 = a66Var.K0();
                int M0 = a66Var.M0();
                int abs = Math.abs(a66Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((sz9Var.V.a() != 0 && !sz9Var.Y) || !sz9Var.X) && (M0 == b2 - 1 || ((mj3Var = sz9Var.V) != null && mj3Var.a() != 0 && (i3 = sz9Var.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    sz9Var.P();
                }
                kj3Var.U();
                break;
            default:
                uz9 uz9Var = kj3Var.m0;
                if (uz9Var.b0 && !uz9Var.Z && !TextUtils.isEmpty(uz9Var.e0) && (l99Var = uz9Var.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < l99Var.getChildCount()) {
                            if (!(l99Var.getChildAt(i4) instanceof pl4)) {
                                i4++;
                            } else if (uz9Var.b0 && !uz9Var.Z && !TextUtils.isEmpty(uz9Var.e0)) {
                                uz9Var.W(true);
                            }
                        }
                    }
                }
                kj3Var.U();
                break;
        }
    }
}
