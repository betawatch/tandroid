// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f13 implements of9 {
    public final /* synthetic */ rxb a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ i13 c;

    public f13(i13 i13Var, rxb rxbVar, Context context) {
        this.c = i13Var;
        this.a = rxbVar;
        this.b = context;
    }

    @Override // of9
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        i13 i13Var = this.c;
        qu4 qu4Var = i13Var.Y1;
        HashMap hashMap = i13Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) i13Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            qu4Var.c((gj5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = i13Var.d2;
            if (size >= i2) {
                o40.w(fi6.a0(null, null, 2131746754, Integer.valueOf(i2)), new m41(i13Var.e2, this.a), R.raw.info, 36);
                return;
            }
            gj5 gj5Var = new gj5(this.b, tL_help_country);
            gj5Var.setOnClickListener(new c13(i13Var, (byte) 4));
            qu4Var.a(gj5Var);
            hashMap.put(tL_help_country.iso2, gj5Var);
            z = true;
        }
        if (view instanceof qba) {
            ((qba) view).c(z, true);
        }
        i13Var.U1.O(true);
        i13Var.V1.c(hashMap.size(), true);
    }
}
