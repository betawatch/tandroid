// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements a62, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;

    public /* synthetic */ t72(pic picVar, byte b) {
        this.a = b;
        this.b = picVar;
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new lm8(messageMedia));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        pic picVar = this.b;
        switch (b) {
            case 1:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                picVar.a(pdVar.g(i, true, true));
                break;
        }
    }
}
