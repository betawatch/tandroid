// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l71 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ b71 d;

    public /* synthetic */ t61(l71 l71Var, p pVar, b71 b71Var, byte b) {
        this.a = b;
        this.b = l71Var;
        this.c = pVar;
        this.d = b71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new t61(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.g0(this.c, this.d);
                break;
        }
    }
}
