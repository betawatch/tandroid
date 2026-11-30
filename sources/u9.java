// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u9 implements k56 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r9 b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ tq2 d;

    public u9(tq2 tq2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = tq2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override // k56
    public final void b(n56 n56Var, d56 d56Var) {
        boolean equals = d56.ON_START.equals(d56Var);
        String str = this.a;
        tq2 tq2Var = this.d;
        if (!equals) {
            if (d56.ON_STOP.equals(d56Var)) {
                tq2Var.e.remove(str);
                return;
            } else {
                if (d56.ON_DESTROY.equals(d56Var)) {
                    tq2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = tq2Var.e;
        Bundle bundle = tq2Var.g;
        HashMap hashMap2 = tq2Var.f;
        r9 r9Var = this.b;
        t9 t9Var = this.c;
        hashMap.put(str, new w9(r9Var, t9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            r9Var.k(obj);
        }
        q9 q9Var = (q9) bundle.getParcelable(str);
        if (q9Var != null) {
            bundle.remove(str);
            r9Var.k(t9Var.a(q9Var.b, q9Var.a));
        }
    }
}
