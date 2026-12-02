// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class de4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ de4(qe4 qe4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = qe4Var;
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
                qe4 qe4Var = (qe4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                gg4 gg4Var = z ? (gg4) qe4Var.n.get(str) : (gg4) qe4Var.h.get(str);
                if (gg4Var != null) {
                    Utilities.d.c(new k40((Object) gg4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    qe4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                xbb xbbVar = (xbb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                xbbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = xbbVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    xbbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            icb icbVar = xbbVar.k;
                            icbVar.b.a.c(new hcb(icbVar, peerStories, b));
                        }
                    }
                    es7.f(xbbVar.a).k(es7.y5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ de4(xbb xbbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = xbbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
