// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q77 implements bn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bn
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new a27((z77) obj, document, (byte) 4));
                break;
            case 1:
                pm.h3(new s39((d49) obj, document));
                break;
            default:
                pm.h3(new jua(obj, (Object) document, (byte) 22));
                break;
        }
    }
}
