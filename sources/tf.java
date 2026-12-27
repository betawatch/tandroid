// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ o58 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ o58 c;
    public final /* synthetic */ o58 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ tf(o58 o58Var, int i, o58 o58Var2, o58 o58Var3, int i2, int i3, int i4) {
        this.a = o58Var;
        this.b = i;
        this.c = o58Var2;
        this.d = o58Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o58 o58Var = this.a;
        int value = o58Var.getValue();
        int i = this.b;
        o58 o58Var2 = this.c;
        o58 o58Var3 = this.d;
        if (value == i) {
            o58Var2.setMinValue(1);
            try {
                o58Var2.setMaxValue(YearMonth.of(2024, o58Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                lk4.g(e, true);
                o58Var2.setMaxValue(31);
            }
            o58Var3.setMinValue(0);
            o58Var3.setMaxValue(11);
            return;
        }
        if (o58Var.getValue() != this.e) {
            o58Var2.setMinValue(1);
            try {
                o58Var2.setMaxValue(YearMonth.of(o58Var.getValue(), o58Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                lk4.g(e2, true);
                o58Var2.setMaxValue(31);
            }
            o58Var3.setMinValue(0);
            o58Var3.setMaxValue(11);
            return;
        }
        o58Var3.setMinValue(0);
        int i2 = this.f;
        o58Var3.setMaxValue(i2);
        if (o58Var3.getValue() == i2) {
            o58Var2.setMinValue(1);
            o58Var2.setMaxValue(this.h);
            return;
        }
        o58Var2.setMinValue(1);
        try {
            o58Var2.setMaxValue(YearMonth.of(o58Var.getValue(), o58Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            lk4.g(e3, true);
            o58Var2.setMaxValue(31);
        }
    }
}
