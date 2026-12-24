// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al1 b;

    public /* synthetic */ fk1(al1 al1Var, byte b) {
        this.a = b;
        this.b = al1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        al1 al1Var = this.b;
        switch (b) {
            case 0:
                al1Var.getClass();
                ax2.v(null, 2131752184, d61.b0(al1Var), R.raw.done, 36);
                break;
            default:
                al1Var.g1();
                break;
        }
    }
}
