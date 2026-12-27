// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class snb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nob b;

    public /* synthetic */ snb(nob nobVar, byte b) {
        this.a = b;
        this.b = nobVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        nob nobVar = this.b;
        switch (b) {
            case 0:
                gob gobVar = (gob) obj;
                HashMap hashMap = nobVar.H;
                byte b2 = gobVar.e;
                int i = gobVar.f;
                long j = gobVar.d;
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
                    HashMap hashMap3 = nobVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                nobVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                nobVar.n = false;
                if (tL_stories_allStories == null) {
                    nobVar.p();
                    nobVar.V();
                    break;
                } else {
                    nobVar.a0(tL_stories_allStories, false, true, false);
                    nobVar.S(false);
                    nobVar.S(true);
                    break;
                }
        }
    }
}
