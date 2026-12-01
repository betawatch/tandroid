// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hd4 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hd4(ud4 ud4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = ud4Var;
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
                ud4 ud4Var = (ud4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                kf4 kf4Var = z ? (kf4) ud4Var.n.get(str) : (kf4) ud4Var.h.get(str);
                if (kf4Var != null) {
                    Utilities.d.c(new x30((Object) kf4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    ud4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                ebb ebbVar = (ebb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                ebbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = ebbVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    ebbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            qbb qbbVar = ebbVar.k;
                            qbbVar.b.a.c(new obb(qbbVar, peerStories, b));
                        }
                    }
                    or7.f(ebbVar.a).k(or7.y5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hd4(ebb ebbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = ebbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
