// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz4 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ qz4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                th0 th0Var = new th0();
                th0Var.a = true;
                eVar.showAsSheet((e) obj, th0Var);
                break;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        break;
                    } else {
                        pm.h3(new ph6((byte) 19));
                        break;
                    }
                }
                break;
            default:
                if (((Integer) obj).intValue() == 1) {
                    eja.k0(eVar, new ud((byte) 10));
                    break;
                }
                break;
        }
    }
}
