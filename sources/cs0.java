// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;

    public /* synthetic */ cs0(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i22 i22Var;
        q72 q72Var;
        byte b = this.a;
        boolean z = false;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.hide();
                break;
            case 1:
                nx3 nx3Var = u22Var.h1 ? u22Var.Y1 : u22Var.N1;
                u22Var.Z0(nx3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(nx3Var.getText().toString().trim()));
                break;
            case 2:
                u22Var.s1(false);
                break;
            case 3:
                u22Var.s1(true);
                break;
            case 4:
                u22Var.s3 = false;
                u22Var.i1();
                break;
            case 5:
                u22Var.y = null;
                u22Var.E = (byte) 0;
                u22Var.d();
                break;
            case 6:
                u22 u22Var2 = this.b;
                py1 py1Var = u22Var2.m1;
                long i = py1Var != null ? py1Var.i() : 0L;
                w12 w12Var = u22Var2.R1;
                u22Var2.W1 = i;
                w12Var.setEffect(i);
                i22 i22Var2 = u22Var2.H1;
                if (i22Var2 == u22Var2.p1 || i22Var2 == u22Var2.w1) {
                    z = u22Var2.R0(false, 0, 0, i, u22Var2.w0());
                } else if (!i22Var2.W(false, 0, 0, i, u22Var2.w0())) {
                    u22Var2.dismiss();
                }
                py1 py1Var2 = u22Var2.m1;
                if (py1Var2 != null) {
                    py1Var2.f(!z);
                    u22Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                u22Var.z2 = null;
                i22 i22Var3 = u22Var.H1;
                if (i22Var3 != u22Var.p1 && (i22Var = u22Var.I1) != (q72Var = u22Var.w1) && i22Var3 != i22Var && i22Var3 != q72Var) {
                    u22Var.d.removeView(i22Var3);
                }
                u22Var.H1.setVisibility(8);
                u22Var.H1.C();
                u22Var.I1.U();
                i22 i22Var4 = u22Var.I1;
                u22Var.H1 = i22Var4;
                u22Var.I1 = null;
                int[] iArr = u22Var.f3.b;
                iArr[0] = iArr[1];
                if (u22Var.A3 == null && u22Var.z3 != u22.j1(i22Var4)) {
                    u22Var.B(u22Var.H1);
                }
                u22Var.M0();
                u22Var.p1(u22Var.H1);
                u22Var.T0(u22Var.h1, false);
                u22Var.E(true);
                u22Var.U();
                u22Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                u22Var.q1(u22Var.H1, 0);
                break;
            default:
                u22Var.V(true);
                e eVar = u22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
