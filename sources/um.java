// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class um implements bn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en b;

    public /* synthetic */ um(en enVar, byte b) {
        this.a = b;
        this.b = enVar;
    }

    @Override // bn
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        en enVar = this.b;
        switch (b) {
            case 0:
                enVar.e = document;
                enVar.i(false);
                break;
            default:
                enVar.e = document;
                enVar.i(false);
                break;
        }
    }
}
