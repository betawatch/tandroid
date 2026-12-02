// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
