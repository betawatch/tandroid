// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qu extends k4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k4e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((qna) this.b).P1 = true;
                break;
        }
    }

    @Override // k4e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                yvb yvbVar = oVar.R0;
                if (yvbVar == null || !yvbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ya5) obj).m;
                break;
            case 2:
                z = ((qb5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
