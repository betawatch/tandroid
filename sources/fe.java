// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements Runnable {
    public final /* synthetic */ pw7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pw7 c;
    public final /* synthetic */ pw7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ fe(pw7 pw7Var, int i, pw7 pw7Var2, pw7 pw7Var3, int i2, int i3, int i4) {
        this.a = pw7Var;
        this.b = i;
        this.c = pw7Var2;
        this.d = pw7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pw7 pw7Var = this.a;
        int value = pw7Var.getValue();
        int i = this.b;
        pw7 pw7Var2 = this.c;
        pw7 pw7Var3 = this.d;
        if (value == i) {
            pw7Var2.setMinValue(1);
            try {
                pw7Var2.setMaxValue(YearMonth.of(2024, pw7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ef4.g(e, true);
                pw7Var2.setMaxValue(31);
            }
            pw7Var3.setMinValue(0);
            pw7Var3.setMaxValue(11);
            return;
        }
        if (pw7Var.getValue() != this.e) {
            pw7Var2.setMinValue(1);
            try {
                pw7Var2.setMaxValue(YearMonth.of(pw7Var.getValue(), pw7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ef4.g(e2, true);
                pw7Var2.setMaxValue(31);
            }
            pw7Var3.setMinValue(0);
            pw7Var3.setMaxValue(11);
            return;
        }
        pw7Var3.setMinValue(0);
        int i2 = this.f;
        pw7Var3.setMaxValue(i2);
        if (pw7Var3.getValue() == i2) {
            pw7Var2.setMinValue(1);
            pw7Var2.setMaxValue(this.h);
            return;
        }
        pw7Var2.setMinValue(1);
        try {
            pw7Var2.setMaxValue(YearMonth.of(pw7Var.getValue(), pw7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            ef4.g(e3, true);
            pw7Var2.setMaxValue(31);
        }
    }
}
