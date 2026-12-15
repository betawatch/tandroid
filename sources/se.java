// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ ry7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ry7 c;
    public final /* synthetic */ ry7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ se(ry7 ry7Var, int i, ry7 ry7Var2, ry7 ry7Var3, int i2, int i3, int i4) {
        this.a = ry7Var;
        this.b = i;
        this.c = ry7Var2;
        this.d = ry7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ry7 ry7Var = this.a;
        int value = ry7Var.getValue();
        int i = this.b;
        ry7 ry7Var2 = this.c;
        ry7 ry7Var3 = this.d;
        if (value == i) {
            ry7Var2.setMinValue(1);
            try {
                ry7Var2.setMaxValue(YearMonth.of(2024, ry7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                cg4.g(e, true);
                ry7Var2.setMaxValue(31);
            }
            ry7Var3.setMinValue(0);
            ry7Var3.setMaxValue(11);
            return;
        }
        if (ry7Var.getValue() != this.e) {
            ry7Var2.setMinValue(1);
            try {
                ry7Var2.setMaxValue(YearMonth.of(ry7Var.getValue(), ry7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                cg4.g(e2, true);
                ry7Var2.setMaxValue(31);
            }
            ry7Var3.setMinValue(0);
            ry7Var3.setMaxValue(11);
            return;
        }
        ry7Var3.setMinValue(0);
        int i2 = this.f;
        ry7Var3.setMaxValue(i2);
        if (ry7Var3.getValue() == i2) {
            ry7Var2.setMinValue(1);
            ry7Var2.setMaxValue(this.h);
            return;
        }
        ry7Var2.setMinValue(1);
        try {
            ry7Var2.setMaxValue(YearMonth.of(ry7Var.getValue(), ry7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            cg4.g(e3, true);
            ry7Var2.setMaxValue(31);
        }
    }
}
