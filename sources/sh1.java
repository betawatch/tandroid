// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi1 b;

    public /* synthetic */ sh1(mi1 mi1Var, byte b) {
        this.a = b;
        this.b = mi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi1 mi1Var = this.b;
        switch (b) {
            case 0:
                mi1Var.getClass();
                sr2.u(null, 2131752184, d41.b0(mi1Var), R.raw.done, 36);
                break;
            default:
                mi1Var.g1();
                break;
        }
    }
}
