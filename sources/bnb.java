// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bnb implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vnb b;

    public /* synthetic */ bnb(vnb vnbVar, byte b) {
        this.a = b;
        this.b = vnbVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        vnb vnbVar = this.b;
        switch (b) {
            case 0:
                onb onbVar = (onb) obj;
                HashMap hashMap = vnbVar.H;
                byte b2 = onbVar.e;
                int i = onbVar.f;
                long j = onbVar.d;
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
                    HashMap hashMap3 = vnbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                vnbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                vnbVar.n = false;
                if (tL_stories_allStories == null) {
                    vnbVar.p();
                    vnbVar.V();
                    break;
                } else {
                    vnbVar.a0(tL_stories_allStories, false, true, false);
                    vnbVar.S(false);
                    vnbVar.S(true);
                    break;
                }
        }
    }
}
