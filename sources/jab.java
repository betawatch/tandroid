// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jab implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebb b;

    public /* synthetic */ jab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ebb ebbVar = this.b;
        switch (b) {
            case 0:
                xab xabVar = (xab) obj;
                HashMap hashMap = ebbVar.H;
                byte b2 = xabVar.e;
                int i = xabVar.f;
                long j = xabVar.d;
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
                    HashMap hashMap3 = ebbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                ebbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                ebbVar.n = false;
                if (tL_stories_allStories == null) {
                    ebbVar.p();
                    ebbVar.V();
                    break;
                } else {
                    ebbVar.a0(tL_stories_allStories, false, true, false);
                    ebbVar.S(false);
                    ebbVar.S(true);
                    break;
                }
        }
    }
}
