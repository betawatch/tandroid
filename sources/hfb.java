// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hfb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cgb b;

    public /* synthetic */ hfb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        cgb cgbVar = this.b;
        switch (b) {
            case 0:
                vfb vfbVar = (vfb) obj;
                HashMap hashMap = cgbVar.H;
                byte b2 = vfbVar.e;
                int i = vfbVar.f;
                long j = vfbVar.d;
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
                    HashMap hashMap3 = cgbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                cgbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                cgbVar.n = false;
                if (tL_stories_allStories == null) {
                    cgbVar.p();
                    cgbVar.V();
                    break;
                } else {
                    cgbVar.a0(tL_stories_allStories, false, true, false);
                    cgbVar.S(false);
                    cgbVar.S(true);
                    break;
                }
        }
    }
}
