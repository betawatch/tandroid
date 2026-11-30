// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e9b implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9b b;

    public /* synthetic */ e9b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                s9b s9bVar = (s9b) obj;
                HashMap hashMap = z9bVar.H;
                byte b2 = s9bVar.e;
                int i = s9bVar.f;
                long j = s9bVar.d;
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
                    HashMap hashMap3 = z9bVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                z9bVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                z9bVar.n = false;
                if (tL_stories_allStories == null) {
                    z9bVar.p();
                    z9bVar.V();
                    break;
                } else {
                    z9bVar.a0(tL_stories_allStories, false, true, false);
                    z9bVar.S(false);
                    z9bVar.S(true);
                    break;
                }
        }
    }
}
