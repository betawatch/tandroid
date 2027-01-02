// default package

import android.content.Context;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rhf implements aj2, eq2, kt3 {
    public /* synthetic */ rhf(Context context) {
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        return new e54(ll2Var.e(kh7.class));
    }

    @Override // aj2
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // kt3
    public final ke0 b(Context context, String str, jt3 jt3Var) {
        ke0 ke0Var = new ke0();
        int a = jt3Var.a(context, str, true);
        ke0Var.b = a;
        if (a != 0) {
            ke0Var.c = 1;
            return ke0Var;
        }
        int b = jt3Var.b(context, str);
        ke0Var.a = b;
        if (b != 0) {
            ke0Var.c = -1;
        }
        return ke0Var;
    }
}
