// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ us0(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r32 r32Var;
        y82 y82Var;
        byte b = this.a;
        boolean z = false;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.hide();
                break;
            case 1:
                yz3 yz3Var = d42Var.k1 ? d42Var.b2 : d42Var.Q1;
                d42Var.Z0(yz3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(yz3Var.getText().toString().trim()));
                break;
            case 2:
                d42Var.s1(false);
                break;
            case 3:
                d42Var.s1(true);
                break;
            case 4:
                d42Var.v3 = false;
                d42Var.i1();
                break;
            case 5:
                d42Var.y = null;
                d42Var.H = (byte) 0;
                d42Var.d();
                break;
            case 6:
                d42 d42Var2 = this.b;
                vz1 vz1Var = d42Var2.p1;
                long i = vz1Var != null ? vz1Var.i() : 0L;
                f32 f32Var = d42Var2.U1;
                d42Var2.Z1 = i;
                f32Var.setEffect(i);
                r32 r32Var2 = d42Var2.K1;
                if (r32Var2 == d42Var2.s1 || r32Var2 == d42Var2.z1) {
                    z = d42Var2.R0(false, 0, 0, i, d42Var2.v0());
                } else if (!r32Var2.W(false, 0, 0, i, d42Var2.v0())) {
                    d42Var2.dismiss();
                }
                vz1 vz1Var2 = d42Var2.p1;
                if (vz1Var2 != null) {
                    vz1Var2.f(!z);
                    d42Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                d42Var.C2 = null;
                r32 r32Var3 = d42Var.K1;
                if (r32Var3 != d42Var.s1 && (r32Var = d42Var.L1) != (y82Var = d42Var.z1) && r32Var3 != r32Var && r32Var3 != y82Var) {
                    d42Var.d.removeView(r32Var3);
                }
                d42Var.K1.setVisibility(8);
                d42Var.K1.B();
                d42Var.L1.U();
                r32 r32Var4 = d42Var.L1;
                d42Var.K1 = r32Var4;
                d42Var.L1 = null;
                int[] iArr = d42Var.i3.b;
                iArr[0] = iArr[1];
                if (d42Var.D3 == null && d42Var.C3 != d42.j1(r32Var4)) {
                    d42Var.A(d42Var.K1);
                }
                d42Var.M0();
                d42Var.p1(d42Var.K1);
                d42Var.T0(d42Var.k1, false);
                d42Var.D(true);
                d42Var.U();
                d42Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                d42Var.q1(d42Var.K1, 0);
                break;
            default:
                d42Var.V(true);
                e eVar = d42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
