// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e15 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ e15(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eh0 eh0Var = new eh0();
                eh0Var.a = true;
                eVar.showAsSheet((e) obj, eh0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.a3(l.longValue()), true);
                        break;
                    } else {
                        ul.e3(new hl6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
