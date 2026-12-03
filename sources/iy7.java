// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my7 b;

    public /* synthetic */ iy7(my7 my7Var, byte b) {
        this.a = b;
        this.b = my7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        my7 my7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = my7Var.q1;
                dy5 I = dy5.I(my7Var.c, my7Var.H0, textView);
                int[] iArr = my7.v1;
                int i = 0;
                while (true) {
                    byte b2 = 5;
                    if (i >= 6) {
                        I.Y(5);
                        my7Var.w0(textView, I, true);
                        break;
                    } else {
                        int i2 = iArr[i];
                        I.h(new oi7(my7Var, i2, b2), qf6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == my7Var.t1);
                        i++;
                    }
                }
            case 1:
                my7 my7Var2 = this.b;
                b61 b61Var = my7Var2.r1;
                if (b61Var.e0 && !b61Var.R) {
                    if (!ah7.s1(my7Var2.a).x2()) {
                        pl.v1(my7Var2.n1);
                        long j = my7Var2.s1;
                        int i3 = my7Var2.t1;
                        b61Var.setLoading(true);
                        int i4 = my7Var2.a;
                        String str = my7Var2.h1.slug;
                        ky7 ky7Var = new ky7(my7Var2, j, i3, (byte) 0);
                        HashMap hashMap = tx7.a;
                        dda.B(i4);
                        long D = dda.D();
                        pj7 a0 = pj7.a0(i4);
                        a0.a.b(new yd2(a0, D, str, j, i3, ky7Var));
                        break;
                    } else {
                        i5.b(my7Var2.a);
                        break;
                    }
                }
                break;
            default:
                ywc.O0(my7Var.a, my7Var.H0, my7Var.getContext());
                break;
        }
    }
}
