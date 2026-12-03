// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ d30(f30 f30Var, String str, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f30 f30Var = this.b;
                String str = this.c;
                f30Var.f = null;
                pl.e3(new d30(f30Var, str, (byte) 1));
                break;
            default:
                f30 f30Var2 = this.b;
                String str2 = this.c;
                f30Var2.getClass();
                Utilities.g.b(new e30(f30Var2, str2, new ArrayList(f30Var2.n.m2)));
                break;
        }
    }
}
