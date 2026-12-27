// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e85 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ e85(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // ege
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
                        an.h3(new i07((byte) 15));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    x2b.m0(eVar, new wd((byte) 10));
                    break;
                }
                break;
        }
    }
}
