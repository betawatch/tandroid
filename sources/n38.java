// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n38 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ n38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                TextView textView = q38Var.q1;
                g16 I = g16.I(q38Var.c, q38Var.H0, textView);
                int[] iArr = q38.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new cm7((Object) q38Var, i2, (byte) 7), wi6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == q38Var.t1);
                }
                I.Y(5);
                q38Var.x0(textView, I, true);
                break;
            case 1:
                q38 q38Var2 = this.b;
                l61 l61Var = q38Var2.r1;
                if (l61Var.e0 && !l61Var.R) {
                    if (pk7.u1(q38Var2.a).y2()) {
                        i5.b(q38Var2.a);
                        break;
                    } else {
                        bm.x1(q38Var2.n1);
                        long j = q38Var2.s1;
                        int i3 = q38Var2.t1;
                        l61Var.setLoading(true);
                        int i4 = q38Var2.a;
                        String str = q38Var2.h1.slug;
                        wu7 wu7Var = new wu7(q38Var2, j, i3, (byte) 1);
                        HashMap hashMap = t28.a;
                        pia.B(i4);
                        long D = pia.D();
                        en7 a0 = en7.a0(i4);
                        a0.a.b(new le2(a0, D, str, j, i3, wu7Var));
                        break;
                    }
                }
                break;
            default:
                s4d.P0(q38Var.a, q38Var.H0, q38Var.getContext());
                break;
        }
    }
}
