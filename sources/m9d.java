// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class m9d implements RequestTimeDelegate {
    public final /* synthetic */ o9d a;
    public final /* synthetic */ n9d b;

    public /* synthetic */ m9d(o9d o9dVar, n9d n9dVar) {
        this.a = o9dVar;
        this.b = n9dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new ifb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
