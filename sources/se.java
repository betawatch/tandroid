// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ py7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ py7 c;
    public final /* synthetic */ py7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(py7 py7Var, int i, py7 py7Var2, py7 py7Var3, int i2, int i3, int i4) {
        this.a = py7Var;
        this.b = i;
        this.c = py7Var2;
        this.d = py7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        py7 py7Var = this.a;
        int value = py7Var.getValue();
        int i = this.b;
        py7 py7Var2 = this.c;
        py7 py7Var3 = this.d;
        if (value == i) {
            py7Var2.setMinValue(1);
            try {
                py7Var2.setMaxValue(YearMonth.of(2024, py7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                cg4.g(e, true);
                py7Var2.setMaxValue(31);
            }
            py7Var3.setMinValue(0);
            py7Var3.setMaxValue(11);
            return;
        }
        if (py7Var.getValue() != this.e) {
            py7Var2.setMinValue(1);
            try {
                py7Var2.setMaxValue(YearMonth.of(py7Var.getValue(), py7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                cg4.g(e2, true);
                py7Var2.setMaxValue(31);
            }
            py7Var3.setMinValue(0);
            py7Var3.setMaxValue(11);
            return;
        }
        py7Var3.setMinValue(0);
        int i2 = this.f;
        py7Var3.setMaxValue(i2);
        if (py7Var3.getValue() == i2) {
            py7Var2.setMinValue(1);
            py7Var2.setMaxValue(this.h);
            return;
        }
        py7Var2.setMinValue(1);
        try {
            py7Var2.setMaxValue(YearMonth.of(py7Var.getValue(), py7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            cg4.g(e3, true);
            py7Var2.setMaxValue(31);
        }
    }
}
