// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u9 implements c56 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r9 b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ pr2 d;

    public u9(pr2 pr2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = pr2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        boolean equals = v46.ON_START.equals(v46Var);
        String str = this.a;
        pr2 pr2Var = this.d;
        if (!equals) {
            if (v46.ON_STOP.equals(v46Var)) {
                pr2Var.e.remove(str);
                return;
            } else {
                if (v46.ON_DESTROY.equals(v46Var)) {
                    pr2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = pr2Var.e;
        Bundle bundle = pr2Var.g;
        HashMap hashMap2 = pr2Var.f;
        r9 r9Var = this.b;
        t9 t9Var = this.c;
        hashMap.put(str, new w9(r9Var, t9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            r9Var.c(obj);
        }
        q9 q9Var = (q9) bundle.getParcelable(str);
        if (q9Var != null) {
            bundle.remove(str);
            r9Var.c(t9Var.a(q9Var.b, q9Var.a));
        }
    }
}
