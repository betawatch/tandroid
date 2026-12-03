// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    public /* synthetic */ tr0(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l22 l22Var;
        q72 q72Var;
        byte b = this.a;
        boolean z = false;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.hide();
                break;
            case 1:
                ow3 ow3Var = x22Var.h1 ? x22Var.Y1 : x22Var.N1;
                x22Var.Z0(ow3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(ow3Var.getText().toString().trim()));
                break;
            case 2:
                x22Var.s1(false);
                break;
            case 3:
                x22Var.s1(true);
                break;
            case 4:
                x22Var.s3 = false;
                x22Var.i1();
                break;
            case 5:
                x22Var.y = null;
                x22Var.E = (byte) 0;
                x22Var.d();
                break;
            case 6:
                x22 x22Var2 = this.b;
                ry1 ry1Var = x22Var2.m1;
                long i = ry1Var != null ? ry1Var.i() : 0L;
                z12 z12Var = x22Var2.R1;
                x22Var2.W1 = i;
                z12Var.setEffect(i);
                l22 l22Var2 = x22Var2.H1;
                if (l22Var2 == x22Var2.p1 || l22Var2 == x22Var2.w1) {
                    z = x22Var2.R0(false, 0, 0, i, x22Var2.w0());
                } else if (!l22Var2.W(false, 0, 0, i, x22Var2.w0())) {
                    x22Var2.dismiss();
                }
                ry1 ry1Var2 = x22Var2.m1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!z);
                    x22Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                x22Var.z2 = null;
                l22 l22Var3 = x22Var.H1;
                if (l22Var3 != x22Var.p1 && (l22Var = x22Var.I1) != (q72Var = x22Var.w1) && l22Var3 != l22Var && l22Var3 != q72Var) {
                    x22Var.d.removeView(l22Var3);
                }
                x22Var.H1.setVisibility(8);
                x22Var.H1.A();
                x22Var.I1.U();
                l22 l22Var4 = x22Var.I1;
                x22Var.H1 = l22Var4;
                x22Var.I1 = null;
                int[] iArr = x22Var.f3.b;
                iArr[0] = iArr[1];
                if (x22Var.A3 == null && x22Var.z3 != x22.j1(l22Var4)) {
                    x22Var.A(x22Var.H1);
                }
                x22Var.M0();
                x22Var.p1(x22Var.H1);
                x22Var.T0(x22Var.h1, false);
                x22Var.E(true);
                x22Var.V();
                x22Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                x22Var.q1(x22Var.H1, 0);
                break;
            default:
                x22Var.W(true);
                e eVar = x22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
