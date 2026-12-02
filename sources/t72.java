// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements a62, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;

    public /* synthetic */ t72(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new mm8(messageMedia));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                qicVar.a(pdVar.g(i, true, true));
                break;
        }
    }
}
