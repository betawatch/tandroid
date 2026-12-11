// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i25(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // xkc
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
                        am.f3(new km6((byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
