// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gu extends b2e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b2e, gy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((fla) this.b).P1 = true;
                break;
        }
    }

    @Override // b2e, gy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                mtb mtbVar = oVar.R0;
                if (mtbVar == null || !mtbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((x85) obj).m;
                break;
            case 2:
                z = ((o95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
