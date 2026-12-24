// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k85 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ k85(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                eVar.showAsSheet((e) obj, wi0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        break;
                    } else {
                        cn.g3(new hz6((byte) 16));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    e4b.l0(eVar, new wd((byte) 10));
                    break;
                }
                break;
        }
    }
}
