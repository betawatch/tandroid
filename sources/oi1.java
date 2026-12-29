// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;

    public /* synthetic */ oi1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.getClass();
                eu2.v(null, 2131752184, v41.b0(kj1Var), R.raw.done, 36);
                break;
            default:
                kj1Var.g1();
                break;
        }
    }
}
