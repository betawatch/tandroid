// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv7 b;

    public /* synthetic */ gv7(kv7 kv7Var, byte b) {
        this.a = b;
        this.b = kv7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kv7 kv7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = kv7Var.u1;
                gv5 I = gv5.I(kv7Var.c, kv7Var.J0, textView);
                int[] iArr = kv7.z1;
                int i = 0;
                while (true) {
                    byte b2 = 5;
                    if (i >= 6) {
                        I.Y(5);
                        kv7Var.C0(textView, I, true);
                        break;
                    } else {
                        int i2 = iArr[i];
                        I.h(new vf7(kv7Var, i2, b2), sc6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == kv7Var.x1);
                        i++;
                    }
                }
            case 1:
                kv7 kv7Var2 = this.b;
                d51 d51Var = kv7Var2.v1;
                if (d51Var.e0 && !d51Var.R) {
                    if (!ce7.s1(kv7Var2.a).x2()) {
                        gl.u1(kv7Var2.r1);
                        long j = kv7Var2.w1;
                        int i3 = kv7Var2.x1;
                        d51Var.setLoading(true);
                        int i4 = kv7Var2.a;
                        String str = kv7Var2.l1.slug;
                        iv7 iv7Var = new iv7(kv7Var2, j, i3, (byte) 0);
                        HashMap hashMap = qu7.a;
                        eaa.B(i4);
                        long D = eaa.D();
                        rg7 a0 = rg7.a0(i4);
                        a0.a.c(new qc2(a0, D, str, j, i3, iv7Var));
                        break;
                    } else {
                        i5.b(kv7Var2.a);
                        break;
                    }
                }
                break;
            default:
                otc.K0(kv7Var.a, kv7Var.J0, kv7Var.getContext());
                break;
        }
    }
}
