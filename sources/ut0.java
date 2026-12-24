// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ ut0(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o42 o42Var;
        v92 v92Var;
        byte b = this.a;
        boolean z = false;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.hide();
                break;
            case 1:
                g14 g14Var = a52Var.k1 ? a52Var.b2 : a52Var.Q1;
                a52Var.Z0(g14Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(g14Var.getText().toString().trim()));
                break;
            case 2:
                a52Var.s1(false);
                break;
            case 3:
                a52Var.s1(true);
                break;
            case 4:
                a52Var.v3 = false;
                a52Var.i1();
                break;
            case 5:
                a52Var.y = null;
                a52Var.H = (byte) 0;
                a52Var.d();
                break;
            case 6:
                a52 a52Var2 = this.b;
                t02 t02Var = a52Var2.p1;
                long i = t02Var != null ? t02Var.i() : 0L;
                c42 c42Var = a52Var2.U1;
                a52Var2.Z1 = i;
                c42Var.setEffect(i);
                o42 o42Var2 = a52Var2.K1;
                if (o42Var2 == a52Var2.s1 || o42Var2 == a52Var2.z1) {
                    z = a52Var2.R0(false, 0, 0, i, a52Var2.w0());
                } else if (!o42Var2.W(false, 0, 0, i, a52Var2.w0())) {
                    a52Var2.dismiss();
                }
                t02 t02Var2 = a52Var2.p1;
                if (t02Var2 != null) {
                    t02Var2.f(!z);
                    a52Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                a52Var.C2 = null;
                o42 o42Var3 = a52Var.K1;
                if (o42Var3 != a52Var.s1 && (o42Var = a52Var.L1) != (v92Var = a52Var.z1) && o42Var3 != o42Var && o42Var3 != v92Var) {
                    a52Var.d.removeView(o42Var3);
                }
                a52Var.K1.setVisibility(8);
                a52Var.K1.C();
                a52Var.L1.U();
                o42 o42Var4 = a52Var.L1;
                a52Var.K1 = o42Var4;
                a52Var.L1 = null;
                int[] iArr = a52Var.i3.b;
                iArr[0] = iArr[1];
                if (a52Var.D3 == null && a52Var.C3 != a52.j1(o42Var4)) {
                    a52Var.B(a52Var.K1);
                }
                a52Var.M0();
                a52Var.p1(a52Var.K1);
                a52Var.T0(a52Var.k1, false);
                a52Var.E(true);
                a52Var.U();
                a52Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                a52Var.q1(a52Var.K1, 0);
                break;
            default:
                a52Var.V(true);
                e eVar = a52Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
