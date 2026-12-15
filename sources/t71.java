// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ b81 d;

    public /* synthetic */ t71(l81 l81Var, p pVar, b81 b81Var, byte b) {
        this.a = b;
        this.b = l81Var;
        this.c = pVar;
        this.d = b81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new t71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.h0(this.c, this.d);
                break;
        }
    }
}
