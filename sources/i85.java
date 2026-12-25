// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i85 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i85(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // cxc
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
                        cn.g3(new sy6((byte) 16));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    e3b.l0(eVar, new wd((byte) 10));
                    break;
                }
                break;
        }
    }
}
