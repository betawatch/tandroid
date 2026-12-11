// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qdb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ qdb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                feb febVar = (feb) obj;
                HashMap hashMap = mebVar.H;
                byte b2 = febVar.e;
                int i = febVar.f;
                long j = febVar.d;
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
                    HashMap hashMap3 = mebVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                mebVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                mebVar.n = false;
                if (tL_stories_allStories == null) {
                    mebVar.p();
                    mebVar.V();
                    break;
                } else {
                    mebVar.a0(tL_stories_allStories, false, true, false);
                    mebVar.S(false);
                    mebVar.S(true);
                    break;
                }
        }
    }
}
