// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class r1d implements RequestTimeDelegate {
    public final /* synthetic */ t1d a;
    public final /* synthetic */ s1d b;

    public /* synthetic */ r1d(t1d t1dVar, s1d s1dVar) {
        this.a = t1dVar;
        this.b = s1dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        hm.c3(new g8b((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
