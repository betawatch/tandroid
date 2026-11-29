// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class da7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ da7(ye7 ye7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = updates;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Z3(this.c, this.d);
                break;
            default:
                Utilities.d.c(new da7(this.b, this.c, this.d, (byte) 0));
                break;
        }
    }
}
