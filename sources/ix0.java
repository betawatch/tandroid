// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ix0 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ ix0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // e6
    public final void b(int i) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        xx0Var.C0 = true;
                        xx0Var.m(true);
                        break;
                    }
                } else if (!xx0Var.H.A()) {
                    xx0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    xx0Var.v();
                    break;
                }
                break;
        }
    }
}
