// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fu extends l0e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l0e, fy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((yja) this.b).P1 = true;
                break;
        }
    }

    @Override // l0e, fy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                yrb yrbVar = oVar.R0;
                if (yrbVar == null || !yrbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((n85) obj).m;
                break;
            case 2:
                z = ((e95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
