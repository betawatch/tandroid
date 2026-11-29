// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nc4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nc4(ad4 ad4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = ad4Var;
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
                ad4 ad4Var = (ad4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                qe4 qe4Var = z ? (qe4) ad4Var.n.get(str) : (qe4) ad4Var.h.get(str);
                if (qe4Var != null) {
                    Utilities.d.c(new n40((Object) qe4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    ad4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                z8b z8bVar = (z8b) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                z8bVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = z8bVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    z8bVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            l9b l9bVar = z8bVar.k;
                            l9bVar.b.a.c(new k9b(l9bVar, peerStories, b));
                        }
                    }
                    op7.f(z8bVar.a).k(op7.y5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nc4(z8b z8bVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = z8bVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
