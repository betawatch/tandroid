// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements Runnable {
    public final /* synthetic */ fv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fv7 c;
    public final /* synthetic */ fv7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ fe(fv7 fv7Var, int i, fv7 fv7Var2, fv7 fv7Var3, int i2, int i3, int i4) {
        this.a = fv7Var;
        this.b = i;
        this.c = fv7Var2;
        this.d = fv7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fv7 fv7Var = this.a;
        int value = fv7Var.getValue();
        int i = this.b;
        fv7 fv7Var2 = this.c;
        fv7 fv7Var3 = this.d;
        if (value == i) {
            fv7Var2.setMinValue(1);
            try {
                fv7Var2.setMaxValue(YearMonth.of(2024, fv7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ve4.g(e, true);
                fv7Var2.setMaxValue(31);
            }
            fv7Var3.setMinValue(0);
            fv7Var3.setMaxValue(11);
            return;
        }
        if (fv7Var.getValue() != this.e) {
            fv7Var2.setMinValue(1);
            try {
                fv7Var2.setMaxValue(YearMonth.of(fv7Var.getValue(), fv7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ve4.g(e2, true);
                fv7Var2.setMaxValue(31);
            }
            fv7Var3.setMinValue(0);
            fv7Var3.setMaxValue(11);
            return;
        }
        fv7Var3.setMinValue(0);
        int i2 = this.f;
        fv7Var3.setMaxValue(i2);
        if (fv7Var3.getValue() == i2) {
            fv7Var2.setMinValue(1);
            fv7Var2.setMaxValue(this.h);
            return;
        }
        fv7Var2.setMinValue(1);
        try {
            fv7Var2.setMaxValue(YearMonth.of(fv7Var.getValue(), fv7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            ve4.g(e3, true);
            fv7Var2.setMaxValue(31);
        }
    }
}
