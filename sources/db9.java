// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class db9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ db9(mb9 mb9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mb9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        mb9 mb9Var = this.b;
        switch (b) {
            case 0:
                ru7.f(mb9Var.b).d(new db9(mb9Var, tLObject, (byte) 1));
                break;
            default:
                mb9Var.b(tLObject);
                break;
        }
    }
}
