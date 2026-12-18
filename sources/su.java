// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class su extends vfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ su(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vfe, ez0
    public final void a() {
        switch (this.a) {
            case 3:
                ((tva) this.b).S1 = true;
                break;
        }
    }

    @Override // vfe, ez0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                k4c k4cVar = oVar.U0;
                if (k4cVar == null || !k4cVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((sf5) obj).m;
                break;
            case 2:
                z = ((lg5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
