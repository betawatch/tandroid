// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements w42, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;

    public /* synthetic */ l62(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override // w42
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new ij8(messageMedia));
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 1:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                gfcVar.a(hdVar.g(i, true, true));
                break;
        }
    }
}
