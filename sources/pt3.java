// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class pt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt3 b;

    public /* synthetic */ pt3(vt3 vt3Var, byte b) {
        this.a = b;
        this.b = vt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                vt3Var.b();
                break;
            case 1:
                vt3Var.e = false;
                st3 st3Var = vt3Var.s;
                if (st3Var != null) {
                    st3Var.a(true);
                    vt3Var.s = null;
                }
                ut3 ut3Var = vt3Var.n;
                if (ut3Var != null) {
                    ut3Var.a();
                }
                vt3Var.c = false;
                vt3Var.d();
                break;
            default:
                if (vt3Var.c && vt3Var.r != null) {
                    vt3Var.n.b(R.raw.error, 3500, fj6.N0("VideoConvertFail"));
                    vt3Var.c = false;
                    vt3Var.d();
                    break;
                }
                break;
        }
    }
}
