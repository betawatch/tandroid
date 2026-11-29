// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e8b implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8b b;

    public /* synthetic */ e8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        z8b z8bVar = this.b;
        switch (b) {
            case 0:
                s8b s8bVar = (s8b) obj;
                HashMap hashMap = z8bVar.H;
                byte b2 = s8bVar.e;
                int i = s8bVar.f;
                long j = s8bVar.d;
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
                    HashMap hashMap3 = z8bVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                z8bVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                z8bVar.n = false;
                if (tL_stories_allStories == null) {
                    z8bVar.p();
                    z8bVar.V();
                    break;
                } else {
                    z8bVar.a0(tL_stories_allStories, false, true, false);
                    z8bVar.S(false);
                    z8bVar.S(true);
                    break;
                }
        }
    }
}
