// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g98 b;

    public /* synthetic */ d98(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                TextView textView = g98Var.t1;
                d76 I = d76.I(g98Var.c, g98Var.K0, textView);
                int[] iArr = g98.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new pr7((Object) g98Var, i2, (byte) 7), uo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == g98Var.w1);
                }
                I.Y(5);
                g98Var.x0(textView, I, true);
                break;
            case 1:
                g98 g98Var2 = this.b;
                d81 d81Var = g98Var2.u1;
                if (d81Var.h0 && !d81Var.U) {
                    if (cq7.w1(g98Var2.a).B2()) {
                        i5.b(g98Var2.a);
                        break;
                    } else {
                        cn.x1(g98Var2.q1);
                        long j = g98Var2.v1;
                        int i3 = g98Var2.w1;
                        d81Var.setLoading(true);
                        int i4 = g98Var2.a;
                        String str = g98Var2.k1.slug;
                        s08 s08Var = new s08(g98Var2, j, i3, (byte) 1);
                        HashMap hashMap = j88.a;
                        epa.B(i4);
                        long D = epa.D();
                        qs7 a0 = qs7.a0(i4);
                        a0.a.b(new qg2(a0, D, str, j, i3, s08Var));
                        break;
                    }
                }
                break;
            default:
                ycd.Y0(g98Var.a, g98Var.K0, g98Var.getContext());
                break;
        }
    }
}
