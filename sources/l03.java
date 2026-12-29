// default package

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l03 implements qg9 {
    public final /* synthetic */ ule a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ o03 c;

    public l03(o03 o03Var, ule uleVar, Context context) {
        this.c = o03Var;
        this.a = uleVar;
        this.b = context;
    }

    @Override // qg9
    public final void f(int i, View view) {
        nbd nbdVar;
        o03 o03Var = this.c;
        nv4 nv4Var = o03Var.b2;
        HashMap hashMap = o03Var.d2;
        if (i == 0 || (nbdVar = (nbd) o03Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(nbdVar.iso2)) {
            nv4Var.c((rj5) hashMap.remove(nbdVar.iso2));
        } else {
            int size = hashMap.size();
            int i2 = o03Var.g2;
            if (size >= i2) {
                h50.w(fj6.a0(null, null, 2131746643, Integer.valueOf(i2)), new v41(o03Var.h2, this.a), R.raw.info, 36);
                return;
            }
            rj5 rj5Var = new rj5(this.b, nbdVar);
            rj5Var.setOnClickListener(new i03(o03Var, (byte) 4));
            nv4Var.a(rj5Var);
            hashMap.put(nbdVar.iso2, rj5Var);
            z = true;
        }
        if (view instanceof sca) {
            ((sca) view).c(z, true);
        }
        o03Var.X1.O(true);
        o03Var.Y1.c(hashMap.size(), true);
    }
}
