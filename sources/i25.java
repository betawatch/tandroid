// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i25(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                jh0 jh0Var = new jh0();
                jh0Var.a = true;
                eVar.showAsSheet((e) obj, jh0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.a3(l.longValue()), true);
                        break;
                    } else {
                        bm.f3(new lm6((byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
