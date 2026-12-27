// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qv extends i0g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i0g, yz0
    public final void a() {
        switch (this.a) {
            case 3:
                ((bwa) this.b).S1 = true;
                break;
        }
    }

    @Override // i0g, yz0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                hod hodVar = oVar.U0;
                if (hodVar == null || !hodVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((rg5) obj).m;
                break;
            case 2:
                z = ((hh5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
