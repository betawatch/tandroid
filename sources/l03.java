// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l03 implements zb9 {
    public final /* synthetic */ rtb a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ o03 c;

    public l03(o03 o03Var, rtb rtbVar, Context context) {
        this.c = o03Var;
        this.a = rtbVar;
        this.b = context;
    }

    @Override // zb9
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        o03 o03Var = this.c;
        mt4 mt4Var = o03Var.Y1;
        HashMap hashMap = o03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) o03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            mt4Var.c((tg5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = o03Var.d2;
            if (size >= i2) {
                z00.v(of6.a0(null, null, 2131746826, Integer.valueOf(i2)), new b41(o03Var.e2, this.a), R.raw.info, 36);
                return;
            }
            tg5 tg5Var = new tg5(this.b, tL_help_country);
            tg5Var.setOnClickListener(new i03(o03Var, (byte) 4));
            mt4Var.a(tg5Var);
            hashMap.put(tL_help_country.iso2, tg5Var);
            z = true;
        }
        if (view instanceof f8a) {
            ((f8a) view).c(z, true);
        }
        o03Var.U1.O(true);
        o03Var.V1.c(hashMap.size(), true);
    }
}
