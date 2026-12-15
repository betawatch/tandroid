// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u18 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x18 b;

    public /* synthetic */ u18(x18 x18Var, byte b) {
        this.a = b;
        this.b = x18Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        x18 x18Var = this.b;
        switch (b) {
            case 0:
                TextView textView = x18Var.q1;
                q06 I = q06.I(x18Var.c, x18Var.H0, textView);
                int[] iArr = x18.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new gi7((Object) x18Var, i2, (byte) 8), fi6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == x18Var.t1);
                }
                I.Y(5);
                x18Var.w0(textView, I, true);
                break;
            case 1:
                x18 x18Var2 = this.b;
                o61 o61Var = x18Var2.r1;
                if (o61Var.e0 && !o61Var.R) {
                    if (ij7.s1(x18Var2.a).x2()) {
                        i5.b(x18Var2.a);
                        break;
                    } else {
                        bm.w1(x18Var2.n1);
                        long j = x18Var2.s1;
                        int i3 = x18Var2.t1;
                        o61Var.setLoading(true);
                        int i4 = x18Var2.a;
                        String str = x18Var2.h1.slug;
                        nt7 nt7Var = new nt7(x18Var2, j, i3, (byte) 1);
                        HashMap hashMap = a18.a;
                        nga.B(i4);
                        long D = nga.D();
                        wl7 a0 = wl7.a0(i4);
                        a0.a.b(new le2(a0, D, str, j, i3, nt7Var));
                        break;
                    }
                }
                break;
            default:
                z0d.P0(x18Var.a, x18Var.H0, x18Var.getContext());
                break;
        }
    }
}
