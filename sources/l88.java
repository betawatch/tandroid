// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o88 b;

    public /* synthetic */ l88(o88 o88Var, byte b) {
        this.a = b;
        this.b = o88Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o88 o88Var = this.b;
        switch (b) {
            case 0:
                TextView textView = o88Var.t1;
                y56 I = y56.I(o88Var.c, o88Var.K0, textView);
                int[] iArr = o88.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new do7((Object) o88Var, i2, (byte) 8), on6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == o88Var.w1);
                }
                I.Y(5);
                o88Var.v0(textView, I, true);
                break;
            case 1:
                o88 o88Var2 = this.b;
                f71 f71Var = o88Var2.u1;
                if (f71Var.h0 && !f71Var.U) {
                    if (ep7.s1(o88Var2.a).x2()) {
                        i5.b(o88Var2.a);
                        break;
                    } else {
                        cm.w1(o88Var2.q1);
                        long j = o88Var2.v1;
                        int i3 = o88Var2.w1;
                        f71Var.setLoading(true);
                        int i4 = o88Var2.a;
                        String str = o88Var2.k1.slug;
                        tz7 tz7Var = new tz7(o88Var2, j, i3, (byte) 1);
                        HashMap hashMap = r78.a;
                        noa.B(i4);
                        long D = noa.D();
                        sr7 a0 = sr7.a0(i4);
                        a0.a.b(new of2(a0, D, str, j, i3, tz7Var));
                        break;
                    }
                }
                break;
            default:
                vbd.W0(o88Var.a, o88Var.K0, o88Var.getContext());
                break;
        }
    }
}
