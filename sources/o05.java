// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o05 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ o05(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                yg0 yg0Var = new yg0();
                yg0Var.a = true;
                eVar.showAsSheet((e) obj, yg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.Q2(l.longValue()), true);
                        break;
                    } else {
                        ol.d3(new qk6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
