// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ c68 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c68 c;
    public final /* synthetic */ c68 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ tf(c68 c68Var, int i, c68 c68Var2, c68 c68Var3, int i2, int i3, int i4) {
        this.a = c68Var;
        this.b = i;
        this.c = c68Var2;
        this.d = c68Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c68 c68Var = this.a;
        int value = c68Var.getValue();
        int i = this.b;
        c68 c68Var2 = this.c;
        c68 c68Var3 = this.d;
        if (value == i) {
            c68Var2.setMinValue(1);
            try {
                c68Var2.setMaxValue(YearMonth.of(2024, c68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                mk4.g(e, true);
                c68Var2.setMaxValue(31);
            }
            c68Var3.setMinValue(0);
            c68Var3.setMaxValue(11);
            return;
        }
        if (c68Var.getValue() != this.e) {
            c68Var2.setMinValue(1);
            try {
                c68Var2.setMaxValue(YearMonth.of(c68Var.getValue(), c68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                mk4.g(e2, true);
                c68Var2.setMaxValue(31);
            }
            c68Var3.setMinValue(0);
            c68Var3.setMaxValue(11);
            return;
        }
        c68Var3.setMinValue(0);
        int i2 = this.f;
        c68Var3.setMaxValue(i2);
        if (c68Var3.getValue() == i2) {
            c68Var2.setMinValue(1);
            c68Var2.setMaxValue(this.h);
            return;
        }
        c68Var2.setMinValue(1);
        try {
            c68Var2.setMaxValue(YearMonth.of(c68Var.getValue(), c68Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            mk4.g(e3, true);
            c68Var2.setMaxValue(31);
        }
    }
}
