// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy4 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ dy4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                eVar.showAsSheet((e) obj, bg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.P2(l.longValue()), true);
                        break;
                    } else {
                        gl.d3(new uh6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
