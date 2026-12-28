// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class cwf implements RequestTimeDelegate {
    public final /* synthetic */ ewf a;
    public final /* synthetic */ dwf b;

    public /* synthetic */ cwf(ewf ewfVar, dwf dwfVar) {
        this.a = ewfVar;
        this.b = dwfVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        nm.h3(new eoa((Object) this.a, (Object) this.b, j, (byte) 20));
    }
}
