// default package

import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class u9 implements c76 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r9 b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ zr2 d;

    public u9(zr2 zr2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = zr2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override // c76
    public final void b(f76 f76Var, v66 v66Var) {
        boolean equals = v66.ON_START.equals(v66Var);
        String str = this.a;
        zr2 zr2Var = this.d;
        if (!equals) {
            if (v66.ON_STOP.equals(v66Var)) {
                zr2Var.e.remove(str);
                return;
            } else {
                if (v66.ON_DESTROY.equals(v66Var)) {
                    zr2Var.e(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = zr2Var.e;
        Bundle bundle = zr2Var.g;
        HashMap hashMap2 = zr2Var.f;
        r9 r9Var = this.b;
        t9 t9Var = this.c;
        hashMap.put(str, new w9(r9Var, t9Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            r9Var.h(obj);
        }
        q9 q9Var = (q9) bundle.getParcelable(str);
        if (q9Var != null) {
            bundle.remove(str);
            r9Var.h(t9Var.a(q9Var.b, q9Var.a));
        }
    }
}
