// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class u2b implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3b b;

    public /* synthetic */ u2b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        o3b o3bVar = this.b;
        switch (b) {
            case 0:
                g3b g3bVar = (g3b) obj;
                HashMap hashMap = o3bVar.H;
                byte b2 = g3bVar.e;
                int i = g3bVar.f;
                long j = g3bVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            break;
                        }
                    }
                } else {
                    HashMap hashMap3 = o3bVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                o3bVar.f = (LongSparseIntArray) obj;
                break;
            default:
                itd itdVar = (itd) obj;
                o3bVar.n = false;
                if (itdVar == null) {
                    o3bVar.p();
                    o3bVar.V();
                    break;
                } else {
                    o3bVar.a0(itdVar, false, true, false);
                    o3bVar.S(false);
                    o3bVar.S(true);
                    break;
                }
        }
    }
}
