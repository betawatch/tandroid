// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e45 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ e45(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                eVar.showAsSheet((e) obj, ai0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        break;
                    } else {
                        nm.h3(new ln6((byte) 19));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    rua.m0(eVar, new sd((byte) 10));
                    break;
                }
                break;
        }
    }
}
