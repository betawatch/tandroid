// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea8 b;

    public /* synthetic */ ba8(ea8 ea8Var, byte b) {
        this.a = b;
        this.b = ea8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ea8 ea8Var = this.b;
        switch (b) {
            case 0:
                TextView textView = ea8Var.t1;
                g76 I = g76.I(ea8Var.c, ea8Var.K0, textView);
                int[] iArr = ea8.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new ds7((Object) ea8Var, i2, (byte) 7), xo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == ea8Var.w1);
                }
                I.Y(5);
                ea8Var.x0(textView, I, true);
                break;
            case 1:
                ea8 ea8Var2 = this.b;
                f81 f81Var = ea8Var2.u1;
                if (f81Var.h0 && !f81Var.U) {
                    if (pq7.v1(ea8Var2.a).A2()) {
                        i5.b(ea8Var2.a);
                        break;
                    } else {
                        cn.x1(ea8Var2.q1);
                        long j = ea8Var2.v1;
                        int i3 = ea8Var2.w1;
                        f81Var.setLoading(true);
                        int i4 = ea8Var2.a;
                        String str = ea8Var2.k1.slug;
                        g18 g18Var = new g18(ea8Var2, j, i3, (byte) 1);
                        HashMap hashMap = g98.a;
                        eqa.B(i4);
                        long D = eqa.D();
                        et7 a0 = et7.a0(i4);
                        a0.a.b(new sg2(a0, D, str, j, i3, g18Var));
                        break;
                    }
                }
                break;
            default:
                ied.W0(ea8Var.a, ea8Var.K0, ea8Var.getContext());
                break;
        }
    }
}
