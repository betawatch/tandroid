// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qu extends u4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u4e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((tna) this.b).P1 = true;
                break;
        }
    }

    @Override // u4e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                fwb fwbVar = oVar.R0;
                if (fwbVar == null || !fwbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ab5) obj).m;
                break;
            case 2:
                z = ((sb5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
