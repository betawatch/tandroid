// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny8 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz8 b;

    public /* synthetic */ ny8(fz8 fz8Var, byte b) {
        this.a = b;
        this.b = fz8Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        fz8 fz8Var = this.b;
        switch (b) {
            case 0:
                fz8Var.f(true);
                trf trfVar = fz8Var.n;
                int i = ((kxc) obj).collection_id;
                trfVar.f(i, fz8Var.e.f(i) + 1);
                e eVar = fz8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                fz8Var.r();
                break;
            default:
                fz8Var.e.b(new ny8(fz8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
