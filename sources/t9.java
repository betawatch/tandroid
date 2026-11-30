// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t9 implements h46 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r9 b;
    public final /* synthetic */ s9 c;
    public final /* synthetic */ sq2 d;

    public t9(sq2 sq2Var, String str, r9 r9Var, s9 s9Var) {
        this.d = sq2Var;
        this.a = str;
        this.b = r9Var;
        this.c = s9Var;
    }

    @Override // h46
    public final void b(k46 k46Var, a46 a46Var) {
        boolean equals = a46.ON_START.equals(a46Var);
        String str = this.a;
        sq2 sq2Var = this.d;
        if (!equals) {
            if (a46.ON_STOP.equals(a46Var)) {
                sq2Var.e.remove(str);
                return;
            } else {
                if (a46.ON_DESTROY.equals(a46Var)) {
                    sq2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = sq2Var.e;
        Bundle bundle = sq2Var.g;
        HashMap hashMap2 = sq2Var.f;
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
