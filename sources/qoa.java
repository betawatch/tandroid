// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qoa extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ qoa(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        if (r4.d(r9) == 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r4.getAdapter().d(r9) != 2) goto L33;
     */
    @Override // kq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ooa ooaVar = (ooa) obj;
                int i4 = ooaVar.s.J;
                of9 adapter = ooaVar.h.getAdapter();
                uqa uqaVar = (uqa) viewGroup;
                pqa pqaVar = uqaVar.n;
                npa npaVar = uqaVar.H;
                if (adapter != pqaVar) {
                    int D1 = uqaVar.D1(ooaVar.h.getAdapter());
                    roa roaVar = ooaVar.h;
                    if (D1 != -1) {
                        break;
                    } else if (roaVar.getAdapter() != npaVar) {
                        i4 = ooaVar.s.J;
                    } else if (ooaVar.h.getAdapter() == npaVar && uqaVar.i1[5].a.isEmpty()) {
                        i4 = ooaVar.s.J;
                    } else {
                        poa poaVar = ooaVar.s;
                        poaVar.z1();
                        i4 = poaVar.R.get(i);
                    }
                    return Math.min(i4, ooaVar.s.J);
                }
                break;
                break;
            case 1:
                r4f r4fVar = (r4f) obj;
                o4f o4fVar = ((t4f) viewGroup).j3;
                if (o4fVar == null) {
                    return r4fVar.J;
                }
                d3f G = o4fVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? r4fVar.J : i2;
            default:
                r4f r4fVar2 = (r4f) obj;
                o4f o4fVar2 = ((t4f) viewGroup).j3;
                if (o4fVar2 == null) {
                    return r4fVar2.J;
                }
                d3f G2 = o4fVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? r4fVar2.J : i3;
        }
    }
}
