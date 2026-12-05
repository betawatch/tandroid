// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q6d implements RequestTimeDelegate {
    public final /* synthetic */ s6d a;
    public final /* synthetic */ r6d b;

    public /* synthetic */ q6d(s6d s6dVar, r6d r6dVar) {
        this.a = s6dVar;
        this.b = r6dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        pl.e3(new tcb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
