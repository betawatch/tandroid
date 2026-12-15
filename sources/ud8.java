// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ud8 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ ud8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.getClass();
                hf8Var.l3 = ((Long) obj).longValue();
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.Q(true);
                    hf8Var.C1.H2();
                }
                hf8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    hf8Var.j3 = tL_premium_boostsStatus;
                    oj7.s1(hf8Var.d2).G0().b(hf8Var.c1, tL_premium_boostsStatus, new o85(hf8Var, tL_premium_boostsStatus, (byte) 21));
                    break;
                } else {
                    smb smbVar = hf8Var.k0;
                    if (smbVar != null) {
                        smbVar.k1 = false;
                        smbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
