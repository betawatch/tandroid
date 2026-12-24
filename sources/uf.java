// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ h68 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ h68 c;
    public final /* synthetic */ h68 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ uf(h68 h68Var, int i, h68 h68Var2, h68 h68Var3, int i2, int i3, int i4) {
        this.a = h68Var;
        this.b = i;
        this.c = h68Var2;
        this.d = h68Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h68 h68Var = this.a;
        int value = h68Var.getValue();
        int i = this.b;
        h68 h68Var2 = this.c;
        h68 h68Var3 = this.d;
        if (value == i) {
            h68Var2.setMinValue(1);
            try {
                h68Var2.setMaxValue(YearMonth.of(2024, h68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                tk4.g(e, true);
                h68Var2.setMaxValue(31);
            }
            h68Var3.setMinValue(0);
            h68Var3.setMaxValue(11);
            return;
        }
        if (h68Var.getValue() != this.e) {
            h68Var2.setMinValue(1);
            try {
                h68Var2.setMaxValue(YearMonth.of(h68Var.getValue(), h68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                tk4.g(e2, true);
                h68Var2.setMaxValue(31);
            }
            h68Var3.setMinValue(0);
            h68Var3.setMaxValue(11);
            return;
        }
        h68Var3.setMinValue(0);
        int i2 = this.f;
        h68Var3.setMaxValue(i2);
        if (h68Var3.getValue() == i2) {
            h68Var2.setMinValue(1);
            h68Var2.setMaxValue(this.h);
            return;
        }
        h68Var2.setMinValue(1);
        try {
            h68Var2.setMaxValue(YearMonth.of(h68Var.getValue(), h68Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            tk4.g(e3, true);
            h68Var2.setMaxValue(31);
        }
    }
}
