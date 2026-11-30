// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements w42, fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;

    public /* synthetic */ m62(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override // w42
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new rk8(messageMedia));
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 1:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                ngcVar.a(idVar.g(i, true, true));
                break;
        }
    }
}
