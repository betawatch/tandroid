// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gfb implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bgb b;

    public /* synthetic */ gfb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = (ufb) obj;
                HashMap hashMap = bgbVar.H;
                byte b2 = ufbVar.e;
                int i = ufbVar.f;
                long j = ufbVar.d;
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
                    HashMap hashMap3 = bgbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                bgbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                bgbVar.n = false;
                if (tL_stories_allStories == null) {
                    bgbVar.p();
                    bgbVar.V();
                    break;
                } else {
                    bgbVar.a0(tL_stories_allStories, false, true, false);
                    bgbVar.S(false);
                    bgbVar.S(true);
                    break;
                }
        }
    }
}
