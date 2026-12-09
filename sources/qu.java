// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qu extends z2e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z2e, qy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((nma) this.b).P1 = true;
                break;
        }
    }

    @Override // z2e, qy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                pub pubVar = oVar.R0;
                if (pubVar == null || !pubVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ia5) obj).m;
                break;
            case 2:
                z = ((za5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
