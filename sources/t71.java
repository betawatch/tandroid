// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
