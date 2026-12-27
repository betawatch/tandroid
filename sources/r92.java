// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r92 implements x72, ve, ks7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;

    public /* synthetic */ r92(ege egeVar, byte b) {
        this.a = b;
        this.b = egeVar;
    }

    @Override // ks7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // x72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new cx8(messageMedia));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ege egeVar = this.b;
        switch (b) {
            case 1:
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                egeVar.a(dfVar.h(i, true, true));
                break;
        }
    }
}
