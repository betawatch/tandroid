// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ u46(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                if (!u56Var.x0) {
                    u56Var.y0(0);
                    break;
                } else {
                    u56Var.n0(null, true);
                    break;
                }
            case 1:
                int i = u56Var.K0;
                u56Var.y0(1);
                u56Var.postDelayed(new y46(u56Var, b3), 350L);
                j56 j56Var = new j56(u56Var, u56Var.getContext(), u56Var.v1);
                u56Var.F1 = j56Var;
                j56Var.x1 = new b56(u56Var);
                j56Var.F0(new y22(u56Var, (byte) 4));
                j56Var.setOnDismissListener(new d56(u56Var, j56Var, i, b2));
                j56Var.show();
                u56Var.k0(true);
                break;
            case 2:
                u56Var.a0();
                m8 m8Var = u56Var.w1;
                if (m8Var != null && m8Var.isShowing()) {
                    u56Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                u56Var.h0();
                break;
            default:
                u56Var.y0(2);
                if (!(u56Var.w0 instanceof pje)) {
                    u56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
