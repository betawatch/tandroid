// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mq1 extends cl0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ cv1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mq1(cv1 cv1Var, kqb kqbVar, int i, byte b) {
        super(i, kqbVar);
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
                if (!awd.d(i, cv1Var.Ca)) {
                    return en2.o(cv1Var.getThemedColor(pqb.Je), ep7.d4);
                }
                av1 av1Var = cv1Var.Ca;
                if (av1Var == null || av1Var.a()) {
                    a();
                    return this.d;
                }
                a();
                return en2.o(this.d, ep7.s3);
            case 1:
                return cv1Var.x.Q1();
            default:
                i2 = ((e) cv1Var).currentAccount;
                if (!awd.d(i2, cv1Var.Ca)) {
                    return en2.o(cv1Var.getThemedColor(pqb.d6), ep7.d4);
                }
                av1 av1Var2 = cv1Var.Ca;
                if (av1Var2 == null || av1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return en2.o(this.d, ep7.s3);
        }
    }

    @Override // cl0, bl0
    public final int X() {
        av1 av1Var;
        switch (this.s) {
            case 0:
                int X = super.X();
                if (X == 0 || (av1Var = this.w.Ca) == null || !av1Var.a()) {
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
