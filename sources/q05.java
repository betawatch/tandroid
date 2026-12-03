// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
