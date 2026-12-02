// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class st extends mzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ st(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mzd, tx0
    public final void a() {
        switch (this.a) {
            case 3:
                ((jja) this.b).P1 = true;
                break;
        }
    }

    @Override // mzd, tx0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                grb grbVar = oVar.R0;
                if (grbVar == null || !grbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((t75) obj).m;
                break;
            case 2:
                z = ((k85) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
