// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p05 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ p05(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // qic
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
                        ol.d3(new rk6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
