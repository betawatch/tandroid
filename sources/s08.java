// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s08 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v08 b;

    public /* synthetic */ s08(v08 v08Var, byte b) {
        this.a = b;
        this.b = v08Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                TextView textView = v08Var.q1;
                uz5 I = uz5.I(v08Var.c, v08Var.H0, textView);
                int[] iArr = v08.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new jh7((Object) v08Var, i2, (byte) 8), jh6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == v08Var.t1);
                }
                I.Y(5);
                v08Var.w0(textView, I, true);
                break;
            case 1:
                v08 v08Var2 = this.b;
                l61 l61Var = v08Var2.r1;
                if (l61Var.e0 && !l61Var.R) {
                    if (li7.s1(v08Var2.a).x2()) {
                        i5.b(v08Var2.a);
                        break;
                    } else {
                        am.w1(v08Var2.n1);
                        long j = v08Var2.s1;
                        int i3 = v08Var2.t1;
                        l61Var.setLoading(true);
                        int i4 = v08Var2.a;
                        String str = v08Var2.h1.slug;
                        qs7 qs7Var = new qs7(v08Var2, j, i3, (byte) 1);
                        HashMap hashMap = b08.a;
                        ifa.B(i4);
                        long D = ifa.D();
                        zk7 a0 = zk7.a0(i4);
                        a0.a.b(new fe2(a0, D, str, j, i3, qs7Var));
                        break;
                    }
                }
                break;
            default:
                hzc.P0(v08Var.a, v08Var.H0, v08Var.getContext());
                break;
        }
    }
}
