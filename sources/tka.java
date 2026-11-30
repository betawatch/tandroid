// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tka extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ tka(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // yo
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                tla tlaVar = (tla) obj;
                xa9 adapter = tlaVar.n.getAdapter();
                yma ymaVar = (yma) viewGroup;
                sma smaVar = ymaVar.L;
                if (adapter == smaVar) {
                    if (smaVar.d(i) == 2) {
                        return tlaVar.r.J;
                    }
                    return 1;
                }
                if (ymaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((vma) adapter).getClass();
                return 1;
            case 1:
                mdc mdcVar = (mdc) obj;
                jdc jdcVar = ((odc) viewGroup).g3;
                if (jdcVar == null) {
                    return mdcVar.J;
                }
                acc G = jdcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? mdcVar.J : i2;
            default:
                mdc mdcVar2 = (mdc) obj;
                jdc jdcVar2 = ((odc) viewGroup).g3;
                if (jdcVar2 == null) {
                    return mdcVar2.J;
                }
                acc G2 = jdcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? mdcVar2.J : i3;
        }
    }
}
