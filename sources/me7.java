// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class me7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ me7(ah7 ah7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = updates;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new me7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.Z3(this.c, this.d);
                break;
        }
    }
}
