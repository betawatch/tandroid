// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qv extends s1g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s1g, yz0
    public final void a() {
        switch (this.a) {
            case 3:
                ((bxa) this.b).S1 = true;
                break;
        }
    }

    @Override // s1g, yz0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                qpd qpdVar = oVar.U0;
                if (qpdVar == null || !qpdVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((tg5) obj).m;
                break;
            case 2:
                z = ((jh5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
