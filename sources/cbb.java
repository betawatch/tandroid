// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xbb b;

    public /* synthetic */ cbb(xbb xbbVar, byte b) {
        this.a = b;
        this.b = xbbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        xbb xbbVar = this.b;
        switch (b) {
            case 0:
                qbb qbbVar = (qbb) obj;
                HashMap hashMap = xbbVar.H;
                byte b2 = qbbVar.e;
                int i = qbbVar.f;
                long j = qbbVar.d;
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
                    HashMap hashMap3 = xbbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                xbbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                xbbVar.n = false;
                if (tL_stories_allStories == null) {
                    xbbVar.p();
                    xbbVar.V();
                    break;
                } else {
                    xbbVar.a0(tL_stories_allStories, false, true, false);
                    xbbVar.S(false);
                    xbbVar.S(true);
                    break;
                }
        }
    }
}
