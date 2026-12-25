// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k33 implements in9 {
    public final /* synthetic */ z6c a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ n33 c;

    public k33(n33 n33Var, z6c z6cVar, Context context) {
        this.c = n33Var;
        this.a = z6cVar;
        this.b = context;
    }

    @Override // in9
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        n33 n33Var = this.c;
        qz4 qz4Var = n33Var.b2;
        HashMap hashMap = n33Var.d2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) n33Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            qz4Var.c((hp5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = n33Var.g2;
            if (size >= i2) {
                y50.w(uo6.a0(null, null, 2131746676, Integer.valueOf(i2)), new b61(n33Var.h2, this.a), R.raw.info, 36);
                return;
            }
            hp5 hp5Var = new hp5(this.b, tL_help_country);
            hp5Var.setOnClickListener(new h33(n33Var, (byte) 4));
            qz4Var.a(hp5Var);
            hashMap.put(tL_help_country.iso2, hp5Var);
            z = true;
        }
        if (view instanceof hka) {
            ((hka) view).c(z, true);
        }
        n33Var.X1.O(true);
        n33Var.Y1.c(hashMap.size(), true);
    }
}
