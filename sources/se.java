// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ oy7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ oy7 c;
    public final /* synthetic */ oy7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(oy7 oy7Var, int i, oy7 oy7Var2, oy7 oy7Var3, int i2, int i3, int i4) {
        this.a = oy7Var;
        this.b = i;
        this.c = oy7Var2;
        this.d = oy7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oy7 oy7Var = this.a;
        int value = oy7Var.getValue();
        int i = this.b;
        oy7 oy7Var2 = this.c;
        oy7 oy7Var3 = this.d;
        if (value == i) {
            oy7Var2.setMinValue(1);
            try {
                oy7Var2.setMaxValue(YearMonth.of(2024, oy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                bg4.g(e, true);
                oy7Var2.setMaxValue(31);
            }
            oy7Var3.setMinValue(0);
            oy7Var3.setMaxValue(11);
            return;
        }
        if (oy7Var.getValue() != this.e) {
            oy7Var2.setMinValue(1);
            try {
                oy7Var2.setMaxValue(YearMonth.of(oy7Var.getValue(), oy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                bg4.g(e2, true);
                oy7Var2.setMaxValue(31);
            }
            oy7Var3.setMinValue(0);
            oy7Var3.setMaxValue(11);
            return;
        }
        oy7Var3.setMinValue(0);
        int i2 = this.f;
        oy7Var3.setMaxValue(i2);
        if (oy7Var3.getValue() == i2) {
            oy7Var2.setMinValue(1);
            oy7Var2.setMaxValue(this.h);
            return;
        }
        oy7Var2.setMinValue(1);
        try {
            oy7Var2.setMaxValue(YearMonth.of(oy7Var.getValue(), oy7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            bg4.g(e3, true);
            oy7Var2.setMaxValue(31);
        }
    }
}
