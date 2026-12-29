// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements z52, re, an7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;

    public /* synthetic */ t72(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override // an7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // z52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new kr8(messageMedia));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 1:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                ubfVar.a(zeVar.h(i, true, true));
                break;
        }
    }
}
