// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ rs0(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k22 k22Var;
        p72 p72Var;
        byte b = this.a;
        boolean z = false;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.hide();
                break;
            case 1:
                ay3 ay3Var = w22Var.k1 ? w22Var.b2 : w22Var.Q1;
                w22Var.Z0(ay3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(ay3Var.getText().toString().trim()));
                break;
            case 2:
                w22Var.s1(false);
                break;
            case 3:
                w22Var.s1(true);
                break;
            case 4:
                w22Var.v3 = false;
                w22Var.i1();
                break;
            case 5:
                w22Var.y = null;
                w22Var.H = (byte) 0;
                w22Var.d();
                break;
            case 6:
                w22 w22Var2 = this.b;
                sy1 sy1Var = w22Var2.p1;
                long i = sy1Var != null ? sy1Var.i() : 0L;
                a22 a22Var = w22Var2.U1;
                w22Var2.Z1 = i;
                a22Var.setEffect(i);
                k22 k22Var2 = w22Var2.K1;
                if (k22Var2 == w22Var2.s1 || k22Var2 == w22Var2.z1) {
                    z = w22Var2.R0(false, 0, 0, i, w22Var2.w0());
                } else if (!k22Var2.X(false, 0, 0, i, w22Var2.w0())) {
                    w22Var2.dismiss();
                }
                sy1 sy1Var2 = w22Var2.p1;
                if (sy1Var2 != null) {
                    sy1Var2.f(!z);
                    w22Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                w22Var.C2 = null;
                k22 k22Var3 = w22Var.K1;
                if (k22Var3 != w22Var.s1 && (k22Var = w22Var.L1) != (p72Var = w22Var.z1) && k22Var3 != k22Var && k22Var3 != p72Var) {
                    w22Var.d.removeView(k22Var3);
                }
                w22Var.K1.setVisibility(8);
                w22Var.K1.B();
                w22Var.L1.U();
                k22 k22Var4 = w22Var.L1;
                w22Var.K1 = k22Var4;
                w22Var.L1 = null;
                int[] iArr = w22Var.i3.b;
                iArr[0] = iArr[1];
                if (w22Var.D3 == null && w22Var.C3 != w22.j1(k22Var4)) {
                    w22Var.A(w22Var.K1);
                }
                w22Var.M0();
                w22Var.p1(w22Var.K1);
                w22Var.T0(w22Var.k1, false);
                w22Var.D(true);
                w22Var.U();
                w22Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                w22Var.q1(w22Var.K1, 0);
                break;
            default:
                w22Var.W(true);
                e eVar = w22Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
