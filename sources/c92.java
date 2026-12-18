// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c92 implements i72, wd, qr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;

    public /* synthetic */ c92(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override // qr7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // i72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new uw8(messageMedia));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 1:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                yvcVar.a(eeVar.h(i, true, true));
                break;
        }
    }
}
