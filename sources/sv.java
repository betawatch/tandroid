// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sv extends dhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dhe, c01
    public final void a() {
        switch (this.a) {
            case 3:
                ((jwa) this.b).S1 = true;
                break;
        }
    }

    @Override // dhe, c01
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                f5c f5cVar = oVar.U0;
                if (f5cVar == null || !f5cVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((xg5) obj).m;
                break;
            case 2:
                z = ((oh5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
