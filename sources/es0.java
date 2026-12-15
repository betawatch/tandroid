// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ es0(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p22 p22Var;
        v72 v72Var;
        byte b = this.a;
        boolean z = false;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.hide();
                break;
            case 1:
                jx3 jx3Var = b32Var.h1 ? b32Var.Y1 : b32Var.N1;
                b32Var.Z0(jx3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(jx3Var.getText().toString().trim()));
                break;
            case 2:
                b32Var.s1(false);
                break;
            case 3:
                b32Var.s1(true);
                break;
            case 4:
                b32Var.s3 = false;
                b32Var.i1();
                break;
            case 5:
                b32Var.y = null;
                b32Var.E = (byte) 0;
                b32Var.d();
                break;
            case 6:
                b32 b32Var2 = this.b;
                wy1 wy1Var = b32Var2.m1;
                long i = wy1Var != null ? wy1Var.i() : 0L;
                d22 d22Var = b32Var2.R1;
                b32Var2.W1 = i;
                d22Var.setEffect(i);
                p22 p22Var2 = b32Var2.H1;
                if (p22Var2 == b32Var2.p1 || p22Var2 == b32Var2.w1) {
                    z = b32Var2.R0(false, 0, 0, i, b32Var2.w0());
                } else if (!p22Var2.X(false, 0, 0, i, b32Var2.w0())) {
                    b32Var2.dismiss();
                }
                wy1 wy1Var2 = b32Var2.m1;
                if (wy1Var2 != null) {
                    wy1Var2.f(!z);
                    b32Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                b32Var.z2 = null;
                p22 p22Var3 = b32Var.H1;
                if (p22Var3 != b32Var.p1 && (p22Var = b32Var.I1) != (v72Var = b32Var.w1) && p22Var3 != p22Var && p22Var3 != v72Var) {
                    b32Var.d.removeView(p22Var3);
                }
                b32Var.H1.setVisibility(8);
                b32Var.H1.C();
                b32Var.I1.V();
                p22 p22Var4 = b32Var.I1;
                b32Var.H1 = p22Var4;
                b32Var.I1 = null;
                int[] iArr = b32Var.f3.b;
                iArr[0] = iArr[1];
                if (b32Var.A3 == null && b32Var.z3 != b32.j1(p22Var4)) {
                    b32Var.B(b32Var.H1);
                }
                b32Var.M0();
                b32Var.p1(b32Var.H1);
                b32Var.T0(b32Var.h1, false);
                b32Var.E(true);
                b32Var.V();
                b32Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                b32Var.q1(b32Var.H1, 0);
                break;
            default:
                b32Var.W(true);
                e eVar = b32Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
