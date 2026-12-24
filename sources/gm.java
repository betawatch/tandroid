// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm b;

    public /* synthetic */ gm(qm qmVar, byte b) {
        this.a = b;
        this.b = qmVar;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        qm qmVar = this.b;
        switch (b) {
            case 0:
                qmVar.e = document;
                qmVar.i(false);
                break;
            default:
                qmVar.e = document;
                qmVar.i(false);
                break;
        }
    }
}
