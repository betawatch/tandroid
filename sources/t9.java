// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class t9 implements i66 {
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

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        boolean equals = b66.ON_START.equals(b66Var);
        String str = this.a;
        mr2 mr2Var = this.d;
        if (!equals) {
            if (b66.ON_STOP.equals(b66Var)) {
                mr2Var.e.remove(str);
                return;
            } else {
                if (b66.ON_DESTROY.equals(b66Var)) {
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
