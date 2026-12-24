// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ge9(pe9 pe9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pe9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pe9 pe9Var = this.b;
        switch (b) {
            case 0:
                xw7.f(pe9Var.b).d(new ge9(pe9Var, tLObject, (byte) 1));
                break;
            default:
                pe9Var.b(tLObject);
                break;
        }
    }
}
