// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba1 b;
    public final /* synthetic */ o c;
    public final /* synthetic */ q91 d;

    public /* synthetic */ i91(ba1 ba1Var, o oVar, q91 q91Var, byte b) {
        this.a = b;
        this.b = ba1Var;
        this.c = oVar;
        this.d = q91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new i91(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.n0(this.c, this.d);
                break;
        }
    }
}
