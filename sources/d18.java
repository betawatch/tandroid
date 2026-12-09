// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d18 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g18 b;

    public /* synthetic */ d18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                TextView textView = g18Var.q1;
                wz5 I = wz5.I(g18Var.c, g18Var.H0, textView);
                int[] iArr = g18.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new xh7((Object) g18Var, i2, (byte) 8), kh6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == g18Var.t1);
                }
                I.Y(5);
                g18Var.w0(textView, I, true);
                break;
            case 1:
                g18 g18Var2 = this.b;
                l61 l61Var = g18Var2.r1;
                if (l61Var.e0 && !l61Var.R) {
                    if (xi7.s1(g18Var2.a).x2()) {
                        i5.b(g18Var2.a);
                        break;
                    } else {
                        bm.w1(g18Var2.n1);
                        long j = g18Var2.s1;
                        int i3 = g18Var2.t1;
                        l61Var.setLoading(true);
                        int i4 = g18Var2.a;
                        String str = g18Var2.h1.slug;
                        dt7 dt7Var = new dt7(g18Var2, j, i3, (byte) 1);
                        HashMap hashMap = o08.a;
                        qfa.B(i4);
                        long D = qfa.D();
                        ml7 a0 = ml7.a0(i4);
                        a0.a.b(new he2(a0, D, str, j, i3, dt7Var));
                        break;
                    }
                }
                break;
            default:
                ozc.O0(g18Var.a, g18Var.H0, g18Var.getContext());
                break;
        }
    }
}
