// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rob implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ npb b;

    public /* synthetic */ rob(npb npbVar, byte b) {
        this.a = b;
        this.b = npbVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        npb npbVar = this.b;
        switch (b) {
            case 0:
                fpb fpbVar = (fpb) obj;
                HashMap hashMap = npbVar.H;
                byte b2 = fpbVar.e;
                int i = fpbVar.f;
                long j = fpbVar.d;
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
                    HashMap hashMap3 = npbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                npbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                npbVar.n = false;
                if (tL_stories_allStories == null) {
                    npbVar.p();
                    npbVar.V();
                    break;
                } else {
                    npbVar.a0(tL_stories_allStories, false, true, false);
                    npbVar.S(false);
                    npbVar.S(true);
                    break;
                }
        }
    }
}
