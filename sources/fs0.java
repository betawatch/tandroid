// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ fs0(f12 f12Var, byte b) {
        this.a = b;
        this.b = f12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t02 t02Var;
        x52 x52Var;
        byte b = this.a;
        boolean z = false;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                f12Var.hide();
                break;
            case 1:
                zu3 zu3Var = f12Var.k1 ? f12Var.b2 : f12Var.Q1;
                f12Var.Z0(zu3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(zu3Var.getText().toString().trim()));
                break;
            case 2:
                f12Var.s1(false);
                break;
            case 3:
                f12Var.s1(true);
                break;
            case 4:
                f12Var.v3 = false;
                f12Var.i1();
                break;
            case 5:
                f12Var.y = null;
                f12Var.H = (byte) 0;
                f12Var.d();
                break;
            case 6:
                f12 f12Var2 = this.b;
                fx1 fx1Var = f12Var2.p1;
                long i = fx1Var != null ? fx1Var.i() : 0L;
                j02 j02Var = f12Var2.U1;
                f12Var2.Z1 = i;
                j02Var.setEffect(i);
                t02 t02Var2 = f12Var2.K1;
                if (t02Var2 == f12Var2.s1 || t02Var2 == f12Var2.z1) {
                    z = f12Var2.R0(false, 0, 0, i, f12Var2.w0());
                } else if (!t02Var2.W(false, 0, 0, i, f12Var2.w0())) {
                    f12Var2.dismiss();
                }
                fx1 fx1Var2 = f12Var2.p1;
                if (fx1Var2 != null) {
                    fx1Var2.f(!z);
                    f12Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                f12Var.C2 = null;
                t02 t02Var3 = f12Var.K1;
                if (t02Var3 != f12Var.s1 && (t02Var = f12Var.L1) != (x52Var = f12Var.z1) && t02Var3 != t02Var && t02Var3 != x52Var) {
                    f12Var.d.removeView(t02Var3);
                }
                f12Var.K1.setVisibility(8);
                f12Var.K1.B();
                f12Var.L1.U();
                t02 t02Var4 = f12Var.L1;
                f12Var.K1 = t02Var4;
                f12Var.L1 = null;
                int[] iArr = f12Var.i3.b;
                iArr[0] = iArr[1];
                if (f12Var.D3 == null && f12Var.C3 != f12.j1(t02Var4)) {
                    f12Var.A(f12Var.K1);
                }
                f12Var.M0();
                f12Var.p1(f12Var.K1);
                f12Var.T0(f12Var.k1, false);
                f12Var.D(true);
                f12Var.U();
                f12Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                f12Var.q1(f12Var.K1, 0);
                break;
            default:
                f12Var.V(true);
                e eVar = f12Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
