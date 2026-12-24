// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ uz7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uz7 c;
    public final /* synthetic */ uz7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(uz7 uz7Var, int i, uz7 uz7Var2, uz7 uz7Var3, int i2, int i3, int i4) {
        this.a = uz7Var;
        this.b = i;
        this.c = uz7Var2;
        this.d = uz7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uz7 uz7Var = this.a;
        int value = uz7Var.getValue();
        int i = this.b;
        uz7 uz7Var2 = this.c;
        uz7 uz7Var3 = this.d;
        if (value == i) {
            uz7Var2.setMinValue(1);
            try {
                uz7Var2.setMaxValue(YearMonth.of(2024, uz7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                zf4.g(e, true);
                uz7Var2.setMaxValue(31);
            }
            uz7Var3.setMinValue(0);
            uz7Var3.setMaxValue(11);
            return;
        }
        if (uz7Var.getValue() != this.e) {
            uz7Var2.setMinValue(1);
            try {
                uz7Var2.setMaxValue(YearMonth.of(uz7Var.getValue(), uz7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                zf4.g(e2, true);
                uz7Var2.setMaxValue(31);
            }
            uz7Var3.setMinValue(0);
            uz7Var3.setMaxValue(11);
            return;
        }
        uz7Var3.setMinValue(0);
        int i2 = this.f;
        uz7Var3.setMaxValue(i2);
        if (uz7Var3.getValue() == i2) {
            uz7Var2.setMinValue(1);
            uz7Var2.setMaxValue(this.h);
            return;
        }
        uz7Var2.setMinValue(1);
        try {
            uz7Var2.setMaxValue(YearMonth.of(uz7Var.getValue(), uz7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            zf4.g(e3, true);
            uz7Var2.setMaxValue(31);
        }
    }
}
