// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class t9 implements h66 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r9 b;
    public final /* synthetic */ s9 c;
    public final /* synthetic */ mr2 d;

    public t9(mr2 mr2Var, String str, r9 r9Var, s9 s9Var) {
        this.d = mr2Var;
        this.a = str;
        this.b = r9Var;
        this.c = s9Var;
    }

    @Override // h66
    public final void b(k66 k66Var, a66 a66Var) {
        boolean equals = a66.ON_START.equals(a66Var);
        String str = this.a;
        mr2 mr2Var = this.d;
        if (!equals) {
            if (a66.ON_STOP.equals(a66Var)) {
                mr2Var.e.remove(str);
                return;
            } else {
                if (a66.ON_DESTROY.equals(a66Var)) {
                    mr2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = mr2Var.e;
        Bundle bundle = mr2Var.g;
        HashMap hashMap2 = mr2Var.f;
        r9 r9Var = this.b;
        s9 s9Var = this.c;
        hashMap.put(str, new v9(r9Var, s9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            r9Var.k(obj);
        }
        q9 q9Var = (q9) bundle.getParcelable(str);
        if (q9Var != null) {
            bundle.remove(str);
            r9Var.k(s9Var.a(q9Var.b, q9Var.a));
        }
    }
}
