// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class acb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ yx1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ acb(meb mebVar, yx1 yx1Var, long j, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = yx1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yx1 yx1Var = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                w51 I = d61.b0(yx1Var).I(R.raw.forward, xo6.M0(2131749764, null), cn.W2(xo6.a0(null, null, 2131749765, mebVar.r1(), km3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                w51 I2 = d61.b0(yx1Var).I(R.raw.forward, xo6.M0(2131749764, null), cn.W2(xo6.a0(null, null, 2131749765, mebVar.r1(), km3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
