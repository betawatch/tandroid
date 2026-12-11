// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm implements mm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm b;

    public /* synthetic */ fm(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override // mm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.e = document;
                pmVar.i(false);
                break;
            default:
                pmVar.e = document;
                pmVar.i(false);
                break;
        }
    }
}
