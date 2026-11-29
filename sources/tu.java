// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tu extends wwd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wwd, hy0
    public final void w() {
        switch (this.a) {
            case 3:
                ((dha) this.b).T1 = true;
                break;
        }
    }

    @Override // wwd, hy0
    public final boolean x() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                cpb cpbVar = oVar.R0;
                if (cpbVar == null || !cpbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((o65) obj).m;
                break;
            case 2:
                z = ((f75) obj).d;
                break;
            default:
                return super.x();
        }
        return !z;
    }
}
