// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tt extends fwd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fwd, ix0
    public final void x() {
        switch (this.a) {
            case 3:
                ((xga) this.b).T1 = true;
                break;
        }
    }

    @Override // fwd, ix0
    public final boolean y() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                qob qobVar = oVar.R0;
                if (qobVar == null || !qobVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((t55) obj).m;
                break;
            case 2:
                z = ((k65) obj).d;
                break;
            default:
                return super.y();
        }
        return !z;
    }
}
