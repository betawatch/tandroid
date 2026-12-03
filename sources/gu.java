// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gu extends l0e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l0e, gy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((zja) this.b).P1 = true;
                break;
        }
    }

    @Override // l0e, gy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                zrb zrbVar = oVar.R0;
                if (zrbVar == null || !zrbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((p85) obj).m;
                break;
            case 2:
                z = ((g95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
