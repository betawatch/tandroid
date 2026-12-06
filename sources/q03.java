// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q03 implements qd9 {
    public final /* synthetic */ nvb a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ t03 c;

    public q03(t03 t03Var, nvb nvbVar, Context context) {
        this.c = t03Var;
        this.a = nvbVar;
        this.b = context;
    }

    @Override // qd9
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        t03 t03Var = this.c;
        au4 au4Var = t03Var.Y1;
        HashMap hashMap = t03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) t03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            au4Var.c((ih5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = t03Var.d2;
            if (size >= i2) {
                f10.v(fg6.a0(null, null, 2131746787, Integer.valueOf(i2)), new h41(t03Var.e2, this.a), R.raw.info, 36);
                return;
            }
            ih5 ih5Var = new ih5(this.b, tL_help_country);
            ih5Var.setOnClickListener(new n03(t03Var, (byte) 4));
            au4Var.a(ih5Var);
            hashMap.put(tL_help_country.iso2, ih5Var);
            z = true;
        }
        if (view instanceof y9a) {
            ((y9a) view).c(z, true);
        }
        t03Var.U1.O(true);
        t03Var.V1.c(hashMap.size(), true);
    }
}
