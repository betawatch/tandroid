// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d33 implements dn9 {
    public final /* synthetic */ bqd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ g33 c;

    public d33(g33 g33Var, bqd bqdVar, Context context) {
        this.c = g33Var;
        this.a = bqdVar;
        this.b = context;
    }

    @Override // dn9
    public final void e(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        g33 g33Var = this.c;
        lz4 lz4Var = g33Var.b2;
        HashMap hashMap = g33Var.d2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) g33Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            lz4Var.c((ap5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = g33Var.g2;
            if (size >= i2) {
                w50.w(oo6.a0(null, null, 2131746676, Integer.valueOf(i2)), new w51(g33Var.h2, this.a), R.raw.info, 36);
                return;
            }
            ap5 ap5Var = new ap5(this.b, tL_help_country);
            ap5Var.setOnClickListener(new a33(g33Var, (byte) 4));
            lz4Var.a(ap5Var);
            hashMap.put(tL_help_country.iso2, ap5Var);
            z = true;
        }
        if (view instanceof aka) {
            ((aka) view).c(z, true);
        }
        g33Var.X1.O(true);
        g33Var.Y1.c(hashMap.size(), true);
    }
}
