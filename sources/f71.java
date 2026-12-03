// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x71 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ n71 d;

    public /* synthetic */ f71(x71 x71Var, p pVar, n71 n71Var, byte b) {
        this.a = b;
        this.b = x71Var;
        this.c = pVar;
        this.d = n71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new f71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.g0(this.c, this.d);
                break;
        }
    }
}
