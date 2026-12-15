// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qu extends w4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w4e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((una) this.b).P1 = true;
                break;
        }
    }

    @Override // w4e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                hwb hwbVar = oVar.R0;
                if (hwbVar == null || !hwbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((bb5) obj).m;
                break;
            case 2:
                z = ((tb5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
