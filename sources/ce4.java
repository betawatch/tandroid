// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ce4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ce4(pe4 pe4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = pe4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pe4 pe4Var = (pe4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                fg4 fg4Var = z ? (fg4) pe4Var.n.get(str) : (fg4) pe4Var.h.get(str);
                if (fg4Var != null) {
                    Utilities.d.c(new k40((Object) fg4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    pe4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                wbb wbbVar = (wbb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                wbbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = wbbVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    wbbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            hcb hcbVar = wbbVar.k;
                            hcbVar.b.a.c(new gcb(hcbVar, peerStories, b));
                        }
                    }
                    ds7.f(wbbVar.a).k(ds7.y5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ce4(wbb wbbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = wbbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
