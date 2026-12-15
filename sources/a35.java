// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a35 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ a35(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // cnc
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
                        bm.f3(new nn6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
