// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s92 implements y72, ve, ys7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ s92(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // ys7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // y72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new cy8(messageMedia));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 1:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                qheVar.a(dfVar.h(i, true, true));
                break;
        }
    }
}
