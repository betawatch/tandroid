// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f85 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ f85(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                eVar.showAsSheet((e) obj, ti0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        break;
                    } else {
                        an.h3(new w07((byte) 15));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    w3b.m0(eVar, new wd((byte) 10));
                    break;
                }
                break;
        }
    }
}
