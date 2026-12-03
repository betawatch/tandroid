// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oma extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ oma(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // kp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ona onaVar = (ona) obj;
                sc9 adapter = onaVar.n.getAdapter();
                uoa uoaVar = (uoa) viewGroup;
                ooa ooaVar = uoaVar.L;
                if (adapter == ooaVar) {
                    if (ooaVar.d(i) == 2) {
                        return onaVar.r.J;
                    }
                    return 1;
                }
                if (uoaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((roa) adapter).getClass();
                return 1;
            case 1:
                ofc ofcVar = (ofc) obj;
                lfc lfcVar = ((qfc) viewGroup).g3;
                if (lfcVar == null) {
                    return ofcVar.J;
                }
                cec G = lfcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? ofcVar.J : i2;
            default:
                ofc ofcVar2 = (ofc) obj;
                lfc lfcVar2 = ((qfc) viewGroup).g3;
                if (lfcVar2 == null) {
                    return ofcVar2.J;
                }
                cec G2 = lfcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? ofcVar2.J : i3;
        }
    }
}
