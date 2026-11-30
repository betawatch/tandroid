// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ja7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ja7(ef7 ef7Var, TLRPC.Updates updates, boolean z, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = updates;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Y3(this.c, this.d);
                break;
            default:
                Utilities.d.c(new ja7(this.b, this.c, this.d, (byte) 0));
                break;
        }
    }
}
