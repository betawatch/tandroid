// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fu extends m0e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m0e, fy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((zja) this.b).P1 = true;
                break;
        }
    }

    @Override // m0e, fy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                zrb zrbVar = oVar.R0;
                if (zrbVar == null || !zrbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((o85) obj).m;
                break;
            case 2:
                z = ((f95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
