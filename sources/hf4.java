// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hf4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hf4(uf4 uf4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = uf4Var;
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
                uf4 uf4Var = (uf4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                lh4 lh4Var = z ? (lh4) uf4Var.n.get(str) : (lh4) uf4Var.h.get(str);
                if (lh4Var != null) {
                    Utilities.d.b(new w40((Object) lh4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    uf4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                yhb yhbVar = (yhb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                yhbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = yhbVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    yhbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            jib jibVar = yhbVar.k;
                            jibVar.b.a.b(new iib(jibVar, peerStories, b));
                        }
                    }
                    xw7.f(yhbVar.a).k(xw7.D5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hf4(yhb yhbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = yhbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
