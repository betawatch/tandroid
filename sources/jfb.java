// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ egb b;

    public /* synthetic */ jfb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        egb egbVar = this.b;
        switch (b) {
            case 0:
                xfb xfbVar = (xfb) obj;
                HashMap hashMap = egbVar.H;
                byte b2 = xfbVar.e;
                int i = xfbVar.f;
                long j = xfbVar.d;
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
                    HashMap hashMap3 = egbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                egbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                egbVar.n = false;
                if (tL_stories_allStories == null) {
                    egbVar.p();
                    egbVar.V();
                    break;
                } else {
                    egbVar.a0(tL_stories_allStories, false, true, false);
                    egbVar.S(false);
                    egbVar.S(true);
                    break;
                }
        }
    }
}
