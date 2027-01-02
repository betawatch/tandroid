// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hfa extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ hfa(ViewGroup viewGroup, Object obj, byte b) {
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
    @Override // mq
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
                ffa ffaVar = (ffa) obj;
                int i4 = ffaVar.s.J;
                d89 adapter = ffaVar.h.getAdapter();
                yga ygaVar = (yga) viewGroup;
                uga ugaVar = ygaVar.n;
                aaa aaaVar = ygaVar.H;
                if (adapter != ugaVar) {
                    int D1 = ygaVar.D1(ffaVar.h.getAdapter());
                    ifa ifaVar = ffaVar.h;
                    if (D1 != -1) {
                        break;
                    } else if (ifaVar.getAdapter() != aaaVar) {
                        i4 = ffaVar.s.J;
                    } else if (ffaVar.h.getAdapter() == aaaVar && ygaVar.i1[5].a.isEmpty()) {
                        i4 = ffaVar.s.J;
                    } else {
                        gfa gfaVar = ffaVar.s;
                        gfaVar.z1();
                        i4 = gfaVar.R.get(i);
                    }
                    return Math.min(i4, ffaVar.s.J);
                }
                break;
                break;
            case 1:
                mgf mgfVar = (mgf) obj;
                jgf jgfVar = ((ogf) viewGroup).j3;
                if (jgfVar == null) {
                    return mgfVar.J;
                }
                zef G = jgfVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? mgfVar.J : i2;
            default:
                mgf mgfVar2 = (mgf) obj;
                jgf jgfVar2 = ((ogf) viewGroup).j3;
                if (jgfVar2 == null) {
                    return mgfVar2.J;
                }
                zef G2 = jgfVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? mgfVar2.J : i3;
        }
    }
}
