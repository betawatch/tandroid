// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jqa extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ jqa(ViewGroup viewGroup, Object obj, byte b) {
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
                hqa hqaVar = (hqa) obj;
                int i4 = hqaVar.s.J;
                gh9 adapter = hqaVar.h.getAdapter();
                nsa nsaVar = (nsa) viewGroup;
                isa isaVar = nsaVar.n;
                gra graVar = nsaVar.H;
                if (adapter != isaVar) {
                    int D1 = nsaVar.D1(hqaVar.h.getAdapter());
                    kqa kqaVar = hqaVar.h;
                    if (D1 != -1) {
                        break;
                    } else if (kqaVar.getAdapter() != graVar) {
                        i4 = hqaVar.s.J;
                    } else if (hqaVar.h.getAdapter() == graVar && nsaVar.i1[5].a.isEmpty()) {
                        i4 = hqaVar.s.J;
                    } else {
                        iqa iqaVar = hqaVar.s;
                        iqaVar.z1();
                        i4 = iqaVar.R.get(i);
                    }
                    return Math.min(i4, hqaVar.s.J);
                }
                break;
                break;
            case 1:
                j8f j8fVar = (j8f) obj;
                f8f f8fVar = ((l8f) viewGroup).j3;
                if (f8fVar == null) {
                    return j8fVar.J;
                }
                v6f G = f8fVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? j8fVar.J : i2;
            default:
                j8f j8fVar2 = (j8f) obj;
                f8f f8fVar2 = ((l8f) viewGroup).j3;
                if (f8fVar2 == null) {
                    return j8fVar2.J;
                }
                v6f G2 = f8fVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? j8fVar2.J : i3;
        }
    }
}
