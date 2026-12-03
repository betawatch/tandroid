// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
