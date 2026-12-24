// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u72 implements a62, vd, cn7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;

    public /* synthetic */ u72(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override // cn7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new tr8(messageMedia));
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        cqc cqcVar = this.b;
        switch (b) {
            case 1:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                cqcVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
