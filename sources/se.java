// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ ly7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ly7 c;
    public final /* synthetic */ ly7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(ly7 ly7Var, int i, ly7 ly7Var2, ly7 ly7Var3, int i2, int i3, int i4) {
        this.a = ly7Var;
        this.b = i;
        this.c = ly7Var2;
        this.d = ly7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ly7 ly7Var = this.a;
        int value = ly7Var.getValue();
        int i = this.b;
        ly7 ly7Var2 = this.c;
        ly7 ly7Var3 = this.d;
        if (value == i) {
            ly7Var2.setMinValue(1);
            try {
                ly7Var2.setMaxValue(YearMonth.of(2024, ly7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                zf4.g(e, true);
                ly7Var2.setMaxValue(31);
            }
            ly7Var3.setMinValue(0);
            ly7Var3.setMaxValue(11);
            return;
        }
        if (ly7Var.getValue() != this.e) {
            ly7Var2.setMinValue(1);
            try {
                ly7Var2.setMaxValue(YearMonth.of(ly7Var.getValue(), ly7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                zf4.g(e2, true);
                ly7Var2.setMaxValue(31);
            }
            ly7Var3.setMinValue(0);
            ly7Var3.setMaxValue(11);
            return;
        }
        ly7Var3.setMinValue(0);
        int i2 = this.f;
        ly7Var3.setMaxValue(i2);
        if (ly7Var3.getValue() == i2) {
            ly7Var2.setMinValue(1);
            ly7Var2.setMaxValue(this.h);
            return;
        }
        ly7Var2.setMinValue(1);
        try {
            ly7Var2.setMaxValue(YearMonth.of(ly7Var.getValue(), ly7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            zf4.g(e3, true);
            ly7Var2.setMaxValue(31);
        }
    }
}
