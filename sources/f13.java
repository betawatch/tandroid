// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f13 implements sf9 {
    public final /* synthetic */ ayb a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ i13 c;

    public f13(i13 i13Var, ayb aybVar, Context context) {
        this.c = i13Var;
        this.a = aybVar;
        this.b = context;
    }

    @Override // sf9
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        i13 i13Var = this.c;
        tu4 tu4Var = i13Var.Y1;
        HashMap hashMap = i13Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) i13Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            tu4Var.c((jj5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = i13Var.d2;
            if (size >= i2) {
                o40.w(ii6.a0(null, null, 2131746754, Integer.valueOf(i2)), new m41(i13Var.e2, this.a), R.raw.info, 36);
                return;
            }
            jj5 jj5Var = new jj5(this.b, tL_help_country);
            jj5Var.setOnClickListener(new c13(i13Var, (byte) 4));
            tu4Var.a(jj5Var);
            hashMap.put(tL_help_country.iso2, jj5Var);
            z = true;
        }
        if (view instanceof uba) {
            ((uba) view).c(z, true);
        }
        i13Var.U1.O(true);
        i13Var.V1.c(hashMap.size(), true);
    }
}
