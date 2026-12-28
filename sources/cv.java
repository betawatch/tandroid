// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cv extends lsg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lsg, yy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((rma) this.b).S1 = true;
                break;
        }
    }

    @Override // lsg, yy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                che cheVar = lVar.U0;
                if (cheVar == null || !cheVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((pc5) obj).m;
                break;
            case 2:
                z = ((fd5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
