// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q9d implements RequestTimeDelegate {
    public final /* synthetic */ s9d a;
    public final /* synthetic */ r9d b;

    public /* synthetic */ q9d(s9d s9dVar, r9d r9dVar) {
        this.a = s9dVar;
        this.b = r9dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new lfb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
