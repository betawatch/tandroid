// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v25 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ v25(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                eVar.showAsSheet((e) obj, kh0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.b3(l.longValue()), true);
                        break;
                    } else {
                        bm.f3(new in6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
