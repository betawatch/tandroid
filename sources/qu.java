// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qu extends z7e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z7e, my0
    public final void a() {
        switch (this.a) {
            case 3:
                ((tpa) this.b).P1 = true;
                break;
        }
    }

    @Override // z7e, my0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                qyb qybVar = oVar.R0;
                if (qybVar == null || !qybVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((lb5) obj).m;
                break;
            case 2:
                z = ((cc5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
