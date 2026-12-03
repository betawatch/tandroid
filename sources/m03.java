// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m03 implements ac9 {
    public final /* synthetic */ stb a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ p03 c;

    public m03(p03 p03Var, stb stbVar, Context context) {
        this.c = p03Var;
        this.a = stbVar;
        this.b = context;
    }

    @Override // ac9
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        p03 p03Var = this.c;
        ot4 ot4Var = p03Var.Y1;
        HashMap hashMap = p03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) p03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            ot4Var.c((vg5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = p03Var.d2;
            if (size >= i2) {
                a10.v(qf6.a0(null, null, 2131746826, Integer.valueOf(i2)), new c41(p03Var.e2, this.a), R.raw.info, 36);
                return;
            }
            vg5 vg5Var = new vg5(this.b, tL_help_country);
            vg5Var.setOnClickListener(new j03(p03Var, (byte) 4));
            ot4Var.a(vg5Var);
            hashMap.put(tL_help_country.iso2, vg5Var);
            z = true;
        }
        if (view instanceof g8a) {
            ((g8a) view).c(z, true);
        }
        p03Var.U1.O(true);
        p03Var.V1.c(hashMap.size(), true);
    }
}
