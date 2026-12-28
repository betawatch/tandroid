// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d45 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ d45(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // d8f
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
                        nm.h3(new yt6((byte) 15));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    ysa.m0(eVar, new sd((byte) 10));
                    break;
                }
                break;
        }
    }
}
