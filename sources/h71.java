// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ p71 d;

    public /* synthetic */ h71(z71 z71Var, p pVar, p71 p71Var, byte b) {
        this.a = b;
        this.b = z71Var;
        this.c = pVar;
        this.d = p71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new h71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.g0(this.c, this.d);
                break;
        }
    }
}
