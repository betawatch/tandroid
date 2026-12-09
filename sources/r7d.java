// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r7d implements RequestTimeDelegate {
    public final /* synthetic */ t7d a;
    public final /* synthetic */ s7d b;

    public /* synthetic */ r7d(t7d t7dVar, s7d s7dVar) {
        this.a = t7dVar;
        this.b = s7dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new ydb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
