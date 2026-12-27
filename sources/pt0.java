// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ pt0(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42 h42Var;
        o92 o92Var;
        byte b = this.a;
        boolean z = false;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.hide();
                break;
            case 1:
                b14 b14Var = t42Var.k1 ? t42Var.b2 : t42Var.Q1;
                t42Var.Z0(b14Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(b14Var.getText().toString().trim()));
                break;
            case 2:
                t42Var.s1(false);
                break;
            case 3:
                t42Var.s1(true);
                break;
            case 4:
                t42Var.v3 = false;
                t42Var.i1();
                break;
            case 5:
                t42Var.y = null;
                t42Var.H = (byte) 0;
                t42Var.d();
                break;
            case 6:
                t42 t42Var2 = this.b;
                m02 m02Var = t42Var2.p1;
                long i = m02Var != null ? m02Var.i() : 0L;
                v32 v32Var = t42Var2.U1;
                t42Var2.Z1 = i;
                v32Var.setEffect(i);
                h42 h42Var2 = t42Var2.K1;
                if (h42Var2 == t42Var2.s1 || h42Var2 == t42Var2.z1) {
                    z = t42Var2.R0(false, 0, 0, i, t42Var2.w0());
                } else if (!h42Var2.W(false, 0, 0, i, t42Var2.w0())) {
                    t42Var2.dismiss();
                }
                m02 m02Var2 = t42Var2.p1;
                if (m02Var2 != null) {
                    m02Var2.f(!z);
                    t42Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                t42Var.C2 = null;
                h42 h42Var3 = t42Var.K1;
                if (h42Var3 != t42Var.s1 && (h42Var = t42Var.L1) != (o92Var = t42Var.z1) && h42Var3 != h42Var && h42Var3 != o92Var) {
                    t42Var.d.removeView(h42Var3);
                }
                t42Var.K1.setVisibility(8);
                t42Var.K1.B();
                t42Var.L1.U();
                h42 h42Var4 = t42Var.L1;
                t42Var.K1 = h42Var4;
                t42Var.L1 = null;
                int[] iArr = t42Var.i3.b;
                iArr[0] = iArr[1];
                if (t42Var.D3 == null && t42Var.C3 != t42.j1(h42Var4)) {
                    t42Var.A(t42Var.K1);
                }
                t42Var.M0();
                t42Var.p1(t42Var.K1);
                t42Var.T0(t42Var.k1, false);
                t42Var.D(true);
                t42Var.U();
                t42Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                t42Var.q1(t42Var.K1, 0);
                break;
            default:
                t42Var.V(true);
                e eVar = t42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
