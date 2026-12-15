// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qu extends y4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y4e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((wna) this.b).P1 = true;
                break;
        }
    }

    @Override // y4e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                jwb jwbVar = oVar.R0;
                if (jwbVar == null || !jwbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((eb5) obj).m;
                break;
            case 2:
                z = ((wb5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
