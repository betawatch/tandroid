// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c75 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ c75(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                vh0 vh0Var = new vh0();
                vh0Var.a = true;
                eVar.showAsSheet((e) obj, vh0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.i3(l.longValue()), true);
                        break;
                    } else {
                        cm.f3(new us6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
