// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tt extends fyd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fyd, ix0
    public final void w() {
        switch (this.a) {
            case 3:
                ((dia) this.b).T1 = true;
                break;
        }
    }

    @Override // fyd, ix0
    public final boolean x() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                ypb ypbVar = oVar.R0;
                if (ypbVar == null || !ypbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((w65) obj).m;
                break;
            case 2:
                z = ((n75) obj).d;
                break;
            default:
                return super.x();
        }
        return !z;
    }
}
