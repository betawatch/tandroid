// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class re implements Runnable {
    public final /* synthetic */ ox7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ox7 c;
    public final /* synthetic */ ox7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ re(ox7 ox7Var, int i, ox7 ox7Var2, ox7 ox7Var3, int i2, int i3, int i4) {
        this.a = ox7Var;
        this.b = i;
        this.c = ox7Var2;
        this.d = ox7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ox7 ox7Var = this.a;
        int value = ox7Var.getValue();
        int i = this.b;
        ox7 ox7Var2 = this.c;
        ox7 ox7Var3 = this.d;
        if (value == i) {
            ox7Var2.setMinValue(1);
            try {
                ox7Var2.setMaxValue(YearMonth.of(2024, ox7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                lf4.g(e, true);
                ox7Var2.setMaxValue(31);
            }
            ox7Var3.setMinValue(0);
            ox7Var3.setMaxValue(11);
            return;
        }
        if (ox7Var.getValue() != this.e) {
            ox7Var2.setMinValue(1);
            try {
                ox7Var2.setMaxValue(YearMonth.of(ox7Var.getValue(), ox7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                lf4.g(e2, true);
                ox7Var2.setMaxValue(31);
            }
            ox7Var3.setMinValue(0);
            ox7Var3.setMaxValue(11);
            return;
        }
        ox7Var3.setMinValue(0);
        int i2 = this.f;
        ox7Var3.setMaxValue(i2);
        if (ox7Var3.getValue() == i2) {
            ox7Var2.setMinValue(1);
            ox7Var2.setMaxValue(this.h);
            return;
        }
        ox7Var2.setMinValue(1);
        try {
            ox7Var2.setMaxValue(YearMonth.of(ox7Var.getValue(), ox7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            lf4.g(e3, true);
            ox7Var2.setMaxValue(31);
        }
    }
}
