// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj1 b;

    public /* synthetic */ ii1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dj1 dj1Var = this.b;
        switch (b) {
            case 0:
                dj1Var.getClass();
                gu2.u(null, 2131752218, h41.b0(dj1Var), R.raw.done, 36);
                break;
            default:
                dj1Var.Y0();
                break;
        }
    }
}
