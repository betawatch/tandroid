// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class st extends lzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ st(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lzd, tx0
    public final void a() {
        switch (this.a) {
            case 3:
                ((ija) this.b).P1 = true;
                break;
        }
    }

    @Override // lzd, tx0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                erb erbVar = oVar.R0;
                if (erbVar == null || !erbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((u75) obj).m;
                break;
            case 2:
                z = ((l85) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
