// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mq1 extends cl0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ cv1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mq1(cv1 cv1Var, trb trbVar, int i, byte b) {
        super(i, trbVar);
        this.s = b;
        this.w = cv1Var;
    }

    @Override // cl0, bl0
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        cv1 cv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) cv1Var).currentAccount;
                if (!cyd.d(i, cv1Var.Da)) {
                    return fn2.o(cv1Var.getThemedColor(xrb.Je), lq7.d4);
                }
                av1 av1Var = cv1Var.Da;
                if (av1Var == null || av1Var.a()) {
                    a();
                    return this.d;
                }
                a();
                return fn2.o(this.d, lq7.s3);
            case 1:
                return cv1Var.x.Q1();
            default:
                i2 = ((e) cv1Var).currentAccount;
                if (!cyd.d(i2, cv1Var.Da)) {
                    return fn2.o(cv1Var.getThemedColor(xrb.d6), lq7.d4);
                }
                av1 av1Var2 = cv1Var.Da;
                if (av1Var2 == null || av1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return fn2.o(this.d, lq7.s3);
        }
    }

    @Override // cl0, bl0
    public final int X() {
        av1 av1Var;
        switch (this.s) {
            case 0:
                int X = super.X();
                if (X == 0 || (av1Var = this.w.Da) == null || !av1Var.a()) {
                    return X;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.X();
        }
    }

    @Override // cl0, bl0
    public final int x0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.x0();
        }
    }
}
