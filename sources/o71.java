// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ w71 d;

    public /* synthetic */ o71(h81 h81Var, p pVar, w71 w71Var, byte b) {
        this.a = b;
        this.b = h81Var;
        this.c = pVar;
        this.d = w71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new o71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.n0(this.c, this.d);
                break;
        }
    }
}
