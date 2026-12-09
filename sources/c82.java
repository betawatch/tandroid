// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c82 implements j62, vd, kl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;

    public /* synthetic */ c82(glc glcVar, byte b) {
        this.a = b;
        this.b = glcVar;
    }

    @Override // kl7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // j62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hp8(messageMedia));
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        glc glcVar = this.b;
        switch (b) {
            case 1:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                glcVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
