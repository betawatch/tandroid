// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l36 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l46 b;

    public /* synthetic */ l36(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                if (!l46Var.t0) {
                    l46Var.y0(0);
                    break;
                } else {
                    l46Var.n0(null, true);
                    break;
                }
            case 1:
                int i = l46Var.G0;
                l46Var.y0(1);
                l46Var.postDelayed(new p36(l46Var, b3), 350L);
                z36 z36Var = new z36(l46Var, l46Var.getContext(), l46Var.q1);
                l46Var.A1 = z36Var;
                z36Var.u1 = new s36(l46Var);
                z36Var.E0(new d32(l46Var, (byte) 4));
                z36Var.setOnDismissListener(new u36(l46Var, z36Var, i, b2));
                z36Var.show();
                l46Var.k0(true);
                break;
            case 2:
                l46Var.a0();
                o8 o8Var = l46Var.r1;
                if (o8Var != null && o8Var.isShowing()) {
                    l46Var.r1.d(true);
                    break;
                }
                break;
            case 3:
                l46Var.h0();
                break;
            default:
                l46Var.y0(2);
                if (!(l46Var.s0 instanceof bub)) {
                    l46Var.Z(true);
                    break;
                }
                break;
        }
    }
}
