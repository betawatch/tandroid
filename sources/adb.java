// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class adb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdb b;

    public /* synthetic */ adb(vdb vdbVar, byte b) {
        this.a = b;
        this.b = vdbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                odb odbVar = (odb) obj;
                HashMap hashMap = vdbVar.H;
                byte b2 = odbVar.e;
                int i = odbVar.f;
                long j = odbVar.d;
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
                    HashMap hashMap3 = vdbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                vdbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                vdbVar.n = false;
                if (tL_stories_allStories == null) {
                    vdbVar.p();
                    vdbVar.V();
                    break;
                } else {
                    vdbVar.a0(tL_stories_allStories, false, true, false);
                    vdbVar.S(false);
                    vdbVar.S(true);
                    break;
                }
        }
    }
}
