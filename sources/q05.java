// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q05 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ q05(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                eVar.showAsSheet((e) obj, zg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.Q2(l.longValue()), true);
                        break;
                    } else {
                        pl.e3(new sk6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
