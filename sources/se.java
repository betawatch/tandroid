// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ by7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ by7 c;
    public final /* synthetic */ by7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(by7 by7Var, int i, by7 by7Var2, by7 by7Var3, int i2, int i3, int i4) {
        this.a = by7Var;
        this.b = i;
        this.c = by7Var2;
        this.d = by7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        by7 by7Var = this.a;
        int value = by7Var.getValue();
        int i = this.b;
        by7 by7Var2 = this.c;
        by7 by7Var3 = this.d;
        if (value == i) {
            by7Var2.setMinValue(1);
            try {
                by7Var2.setMaxValue(YearMonth.of(2024, by7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                mf4.g(e, true);
                by7Var2.setMaxValue(31);
            }
            by7Var3.setMinValue(0);
            by7Var3.setMaxValue(11);
            return;
        }
        if (by7Var.getValue() != this.e) {
            by7Var2.setMinValue(1);
            try {
                by7Var2.setMaxValue(YearMonth.of(by7Var.getValue(), by7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                mf4.g(e2, true);
                by7Var2.setMaxValue(31);
            }
            by7Var3.setMinValue(0);
            by7Var3.setMaxValue(11);
            return;
        }
        by7Var3.setMinValue(0);
        int i2 = this.f;
        by7Var3.setMaxValue(i2);
        if (by7Var3.getValue() == i2) {
            by7Var2.setMinValue(1);
            by7Var2.setMaxValue(this.h);
            return;
        }
        by7Var2.setMinValue(1);
        try {
            by7Var2.setMaxValue(YearMonth.of(by7Var.getValue(), by7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            mf4.g(e3, true);
            by7Var2.setMaxValue(31);
        }
    }
}
