// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k89 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ e89(k89 k89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = k89Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        k89 k89Var = this.b;
        switch (b) {
            case 0:
                ws7.f(k89Var.b).d(new e89(k89Var, tLObject, (byte) 1));
                break;
            default:
                k89Var.b(tLObject);
                break;
        }
    }
}
