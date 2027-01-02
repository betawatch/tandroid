// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qw9 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ mj3 c;

    public /* synthetic */ qw9(mj3 mj3Var, dk3 dk3Var, byte b) {
        this.a = b;
        this.c = mj3Var;
        this.b = dk3Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pm.x1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    pm.x1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    pm.x1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pm.x1(dk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ki3 ki3Var;
        int i3;
        a89 a89Var;
        byte b = this.a;
        mj3 mj3Var = this.c;
        switch (b) {
            case 0:
                mj3Var.u0.W();
                mj3Var.T();
                break;
            case 1:
                mj3Var.B0.X();
                mj3Var.T();
                break;
            case 2:
                uw9 uw9Var = mj3Var.h0;
                h66 h66Var = mj3Var.i0;
                int K0 = h66Var.K0();
                int M0 = h66Var.M0();
                int abs = Math.abs(h66Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((uw9Var.Y.a() != 0 && !uw9Var.b0) || !uw9Var.a0) && (M0 == b2 - 1 || ((ki3Var = uw9Var.Y) != null && ki3Var.a() != 0 && (i3 = uw9Var.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    uw9Var.P();
                }
                mj3Var.T();
                break;
            default:
                ww9 ww9Var = mj3Var.p0;
                if (ww9Var.e0 && !ww9Var.c0 && !TextUtils.isEmpty(ww9Var.h0) && (a89Var = ww9Var.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < a89Var.getChildCount()) {
                            if (!(a89Var.getChildAt(i4) instanceof fl4)) {
                                i4++;
                            } else if (ww9Var.e0 && !ww9Var.c0 && !TextUtils.isEmpty(ww9Var.h0)) {
                                ww9Var.W(true);
                            }
                        }
                    }
                }
                mj3Var.T();
                break;
        }
    }
}
