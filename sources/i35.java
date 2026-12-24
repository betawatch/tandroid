// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i35 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i35(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                eVar.showAsSheet((e) obj, kh0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.d3(l.longValue()), true);
                        break;
                    } else {
                        bm.g3(new ft6((byte) 16));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    mwa.e0(eVar, new vc((byte) 10));
                    break;
                }
                break;
        }
    }
}
