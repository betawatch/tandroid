// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cv extends fwg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fwg, yy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((noa) this.b).S1 = true;
                break;
        }
    }

    @Override // fwg, yy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                yje yjeVar = lVar.U0;
                if (yjeVar == null || !yjeVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((rc5) obj).m;
                break;
            case 2:
                z = ((hd5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
