// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz4 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ uz4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                eVar.showAsSheet((e) obj, lg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.Q2(l.longValue()), true);
                        break;
                    } else {
                        gl.d3(new wj6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
