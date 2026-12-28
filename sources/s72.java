// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements y52, re, vl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;

    public /* synthetic */ s72(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override // vl7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // y52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new sp8(messageMedia));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 1:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                d8fVar.a(zeVar.h(i, true, true));
                break;
        }
    }
}
