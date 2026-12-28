// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class idb implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ deb b;

    public /* synthetic */ idb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        deb debVar = this.b;
        switch (b) {
            case 0:
                wdb wdbVar = (wdb) obj;
                HashMap hashMap = debVar.H;
                byte b2 = wdbVar.e;
                int i = wdbVar.f;
                long j = wdbVar.d;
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
                    HashMap hashMap3 = debVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                debVar.f = (LongSparseIntArray) obj;
                break;
            default:
                phd phdVar = (phd) obj;
                debVar.n = false;
                if (phdVar == null) {
                    debVar.p();
                    debVar.V();
                    break;
                } else {
                    debVar.a0(phdVar, false, true, false);
                    debVar.S(false);
                    debVar.S(true);
                    break;
                }
        }
    }
}
