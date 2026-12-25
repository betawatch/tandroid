// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ t58 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t58 c;
    public final /* synthetic */ t58 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ uf(t58 t58Var, int i, t58 t58Var2, t58 t58Var3, int i2, int i3, int i4) {
        this.a = t58Var;
        this.b = i;
        this.c = t58Var2;
        this.d = t58Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t58 t58Var = this.a;
        int value = t58Var.getValue();
        int i = this.b;
        t58 t58Var2 = this.c;
        t58 t58Var3 = this.d;
        if (value == i) {
            t58Var2.setMinValue(1);
            try {
                t58Var2.setMaxValue(YearMonth.of(2024, t58Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                rk4.g(e, true);
                t58Var2.setMaxValue(31);
            }
            t58Var3.setMinValue(0);
            t58Var3.setMaxValue(11);
            return;
        }
        if (t58Var.getValue() != this.e) {
            t58Var2.setMinValue(1);
            try {
                t58Var2.setMaxValue(YearMonth.of(t58Var.getValue(), t58Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                rk4.g(e2, true);
                t58Var2.setMaxValue(31);
            }
            t58Var3.setMinValue(0);
            t58Var3.setMaxValue(11);
            return;
        }
        t58Var3.setMinValue(0);
        int i2 = this.f;
        t58Var3.setMaxValue(i2);
        if (t58Var3.getValue() == i2) {
            t58Var2.setMinValue(1);
            t58Var2.setMaxValue(this.h);
            return;
        }
        t58Var2.setMinValue(1);
        try {
            t58Var2.setMaxValue(YearMonth.of(t58Var.getValue(), t58Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            rk4.g(e3, true);
            t58Var2.setMaxValue(31);
        }
    }
}
