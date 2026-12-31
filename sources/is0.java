// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class is0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ is0(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g12 g12Var;
        k62 k62Var;
        byte b = this.a;
        boolean z = false;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.hide();
                break;
            case 1:
                jw3 jw3Var = s12Var.k1 ? s12Var.b2 : s12Var.Q1;
                s12Var.Z0(jw3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(jw3Var.getText().toString().trim()));
                break;
            case 2:
                s12Var.s1(false);
                break;
            case 3:
                s12Var.s1(true);
                break;
            case 4:
                s12Var.v3 = false;
                s12Var.i1();
                break;
            case 5:
                s12Var.y = null;
                s12Var.H = (byte) 0;
                s12Var.d();
                break;
            case 6:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.p1;
                long i = rx1Var != null ? rx1Var.i() : 0L;
                w02 w02Var = s12Var2.U1;
                s12Var2.Z1 = i;
                w02Var.setEffect(i);
                g12 g12Var2 = s12Var2.K1;
                if (g12Var2 == s12Var2.s1 || g12Var2 == s12Var2.z1) {
                    z = s12Var2.R0(false, 0, 0, i, s12Var2.v0());
                } else if (!g12Var2.W(false, 0, 0, i, s12Var2.v0())) {
                    s12Var2.dismiss();
                }
                rx1 rx1Var2 = s12Var2.p1;
                if (rx1Var2 != null) {
                    rx1Var2.f(!z);
                    s12Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                s12Var.C2 = null;
                g12 g12Var3 = s12Var.K1;
                if (g12Var3 != s12Var.s1 && (g12Var = s12Var.L1) != (k62Var = s12Var.z1) && g12Var3 != g12Var && g12Var3 != k62Var) {
                    s12Var.d.removeView(g12Var3);
                }
                s12Var.K1.setVisibility(8);
                s12Var.K1.B();
                s12Var.L1.U();
                g12 g12Var4 = s12Var.L1;
                s12Var.K1 = g12Var4;
                s12Var.L1 = null;
                int[] iArr = s12Var.i3.b;
                iArr[0] = iArr[1];
                if (s12Var.D3 == null && s12Var.C3 != s12.j1(g12Var4)) {
                    s12Var.A(s12Var.K1);
                }
                s12Var.M0();
                s12Var.p1(s12Var.K1);
                s12Var.T0(s12Var.k1, false);
                s12Var.D(true);
                s12Var.U();
                s12Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                s12Var.q1(s12Var.K1, 0);
                break;
            default:
                s12Var.V(true);
                e eVar = s12Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
