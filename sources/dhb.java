// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dhb implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yhb b;

    public /* synthetic */ dhb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        yhb yhbVar = this.b;
        switch (b) {
            case 0:
                rhb rhbVar = (rhb) obj;
                HashMap hashMap = yhbVar.H;
                byte b2 = rhbVar.e;
                int i = rhbVar.f;
                long j = rhbVar.d;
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
                    HashMap hashMap3 = yhbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                yhbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                yhbVar.n = false;
                if (tL_stories_allStories == null) {
                    yhbVar.p();
                    yhbVar.V();
                    break;
                } else {
                    yhbVar.a0(tL_stories_allStories, false, true, false);
                    yhbVar.S(false);
                    yhbVar.S(true);
                    break;
                }
        }
    }
}
