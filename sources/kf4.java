// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kf4 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ kf4(xf4 xf4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = xf4Var;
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
                xf4 xf4Var = (xf4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                oh4 oh4Var = z ? (oh4) xf4Var.n.get(str) : (oh4) xf4Var.h.get(str);
                if (oh4Var != null) {
                    Utilities.d.b(new w40((Object) oh4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    xf4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                cgb cgbVar = (cgb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                cgbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = cgbVar.x(j4);
                }
                if (peerStories != null) {
                    byte b = 0;
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    cgbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            ngb ngbVar = cgbVar.k;
                            ngbVar.b.a.b(new mgb(ngbVar, peerStories, b));
                        }
                    }
                    sv7.f(cgbVar.a).k(sv7.A5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kf4(cgb cgbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = cgbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
