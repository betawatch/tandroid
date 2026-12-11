// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s97 implements mm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                am.f3(new jn6(obj, (Object) document, (byte) 22));
                break;
            case 1:
                am.f3(new s69((c79) obj, document));
                break;
            default:
                am.f3(new zpa(obj, (Object) document, (byte) 27));
                break;
        }
    }
}
