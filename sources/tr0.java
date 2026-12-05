// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ tr0(w22 w22Var, byte b) {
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
                pw3 pw3Var = w22Var.h1 ? w22Var.Y1 : w22Var.N1;
                w22Var.Z0(pw3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(pw3Var.getText().toString().trim()));
                break;
            case 2:
                w22Var.s1(false);
                break;
            case 3:
                w22Var.s1(true);
                break;
            case 4:
                w22Var.s3 = false;
                w22Var.i1();
                break;
            case 5:
                w22Var.y = null;
                w22Var.E = (byte) 0;
                w22Var.d();
                break;
            case 6:
                w22 w22Var2 = this.b;
                qy1 qy1Var = w22Var2.m1;
                long i = qy1Var != null ? qy1Var.i() : 0L;
                y12 y12Var = w22Var2.R1;
                w22Var2.W1 = i;
                y12Var.setEffect(i);
                k22 k22Var2 = w22Var2.H1;
                if (k22Var2 == w22Var2.p1 || k22Var2 == w22Var2.w1) {
                    z = w22Var2.R0(false, 0, 0, i, w22Var2.w0());
                } else if (!k22Var2.W(false, 0, 0, i, w22Var2.w0())) {
                    w22Var2.dismiss();
                }
                qy1 qy1Var2 = w22Var2.m1;
                if (qy1Var2 != null) {
                    qy1Var2.f(!z);
                    w22Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                w22Var.z2 = null;
                k22 k22Var3 = w22Var.H1;
                if (k22Var3 != w22Var.p1 && (k22Var = w22Var.I1) != (p72Var = w22Var.w1) && k22Var3 != k22Var && k22Var3 != p72Var) {
                    w22Var.d.removeView(k22Var3);
                }
                w22Var.H1.setVisibility(8);
                w22Var.H1.B();
                w22Var.I1.U();
                k22 k22Var4 = w22Var.I1;
                w22Var.H1 = k22Var4;
                w22Var.I1 = null;
                int[] iArr = w22Var.f3.b;
                iArr[0] = iArr[1];
                if (w22Var.A3 == null && w22Var.z3 != w22.j1(k22Var4)) {
                    w22Var.B(w22Var.H1);
                }
                w22Var.M0();
                w22Var.p1(w22Var.H1);
                w22Var.T0(w22Var.h1, false);
                w22Var.E(true);
                w22Var.V();
                w22Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                w22Var.q1(w22Var.H1, 0);
                break;
            default:
                w22Var.W(true);
                e eVar = w22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
