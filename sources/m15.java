// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m15 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ m15(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                uh0 uh0Var = new uh0();
                uh0Var.a = true;
                eVar.showAsSheet((e) obj, uh0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        break;
                    } else {
                        pm.h3(new uj6((byte) 19));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    aoa.l0(eVar, new ud((byte) 10));
                    break;
                }
                break;
        }
    }
}
