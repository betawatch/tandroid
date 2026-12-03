// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly7 b;

    public /* synthetic */ hy7(ly7 ly7Var, byte b) {
        this.a = b;
        this.b = ly7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ly7 ly7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = ly7Var.q1;
                by5 I = by5.I(ly7Var.c, ly7Var.H0, textView);
                int[] iArr = ly7.v1;
                int i = 0;
                while (true) {
                    byte b2 = 5;
                    if (i >= 6) {
                        I.Y(5);
                        ly7Var.w0(textView, I, true);
                        break;
                    } else {
                        int i2 = iArr[i];
                        I.h(new mi7(ly7Var, i2, b2), of6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == ly7Var.t1);
                        i++;
                    }
                }
            case 1:
                ly7 ly7Var2 = this.b;
                a61 a61Var = ly7Var2.r1;
                if (a61Var.e0 && !a61Var.R) {
                    if (!yg7.s1(ly7Var2.a).w2()) {
                        ol.u1(ly7Var2.n1);
                        long j = ly7Var2.s1;
                        int i3 = ly7Var2.t1;
                        a61Var.setLoading(true);
                        int i4 = ly7Var2.a;
                        String str = ly7Var2.h1.slug;
                        jy7 jy7Var = new jy7(ly7Var2, j, i3, (byte) 0);
                        HashMap hashMap = sx7.a;
                        cda.B(i4);
                        long D = cda.D();
                        oj7 a0 = oj7.a0(i4);
                        a0.a.c(new xd2(a0, D, str, j, i3, jy7Var));
                        break;
                    } else {
                        i5.b(ly7Var2.a);
                        break;
                    }
                }
                break;
            default:
                xwc.O0(ly7Var.a, ly7Var.H0, ly7Var.getContext());
                break;
        }
    }
}
