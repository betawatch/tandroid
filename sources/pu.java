// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pu extends s2e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s2e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((gma) this.b).P1 = true;
                break;
        }
    }

    @Override // s2e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                lub lubVar = oVar.R0;
                if (lubVar == null || !lubVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ha5) obj).m;
                break;
            case 2:
                z = ((ya5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
