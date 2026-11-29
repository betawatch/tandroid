// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i72 implements s52, fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;

    public /* synthetic */ i72(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override // s52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new sj8(messageMedia));
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 1:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                rfcVar.a(ieVar.g(i, true, true));
                break;
        }
    }
}
